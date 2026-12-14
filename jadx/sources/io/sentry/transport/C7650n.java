package io.sentry.transport;

import io.sentry.C6922B1;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: io.sentry.transport.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7650n {

    /* JADX INFO: renamed from: e */
    private static final Charset f29797e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final Proxy f29798a;

    /* JADX INFO: renamed from: b */
    private final C6922B1 f29799b;

    /* JADX INFO: renamed from: c */
    private final C7725w3 f29800c;

    /* JADX INFO: renamed from: d */
    private final C7662z f29801d;

    public C7650n(C7725w3 c7725w3, C6922B1 c6922b1, C7662z c7662z) {
        this(c7725w3, c6922b1, C7648l.m33292a(), c7662z);
    }

    /* JADX INFO: renamed from: a */
    private void m33295a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: b */
    private HttpURLConnection m33296b() throws IOException {
        HttpURLConnection httpURLConnectionM33301e = m33301e();
        for (Map.Entry entry : this.f29799b.m30252a().entrySet()) {
            httpURLConnectionM33301e.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnectionM33301e.setRequestMethod("POST");
        httpURLConnectionM33301e.setDoOutput(true);
        httpURLConnectionM33301e.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnectionM33301e.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnectionM33301e.setRequestProperty("Accept", "application/json");
        httpURLConnectionM33301e.setRequestProperty("Connection", "close");
        httpURLConnectionM33301e.setConnectTimeout(this.f29800c.getConnectionTimeoutMillis());
        httpURLConnectionM33301e.setReadTimeout(this.f29800c.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = this.f29800c.getSslSocketFactory();
        if ((httpURLConnectionM33301e instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnectionM33301e).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnectionM33301e.connect();
        return httpURLConnectionM33301e;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private String m33297c(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f29797e));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    boolean z10 = true;
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!z10) {
                            sb2.append("\n");
                        }
                        sb2.append(line);
                        z10 = false;
                        if (errorStream != null) {
                            try {
                                errorStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                    String string = sb2.toString();
                    bufferedReader.close();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                    return string;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (errorStream != null) {
                    errorStream.close();
                }
                throw th4;
            }
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m33298d(int i10) {
        return i10 == 200;
    }

    /* JADX INFO: renamed from: f */
    private AbstractC7636B m33299f(HttpURLConnection httpURLConnection) {
        try {
            int responseCode = httpURLConnection.getResponseCode();
            m33303i(httpURLConnection, responseCode);
            if (m33298d(responseCode)) {
                this.f29800c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Envelope sent successfully.", new Object[0]);
                return AbstractC7636B.m33264e();
            }
            ILogger logger = this.f29800c.getLogger();
            EnumC7422f3 enumC7422f3 = EnumC7422f3.ERROR;
            logger.mo30530c(enumC7422f3, "Request failed, API returned %s", Integer.valueOf(responseCode));
            if (this.f29800c.isDebug()) {
                this.f29800c.getLogger().mo30530c(enumC7422f3, "%s", m33297c(httpURLConnection));
            }
            return AbstractC7636B.m33263b(responseCode);
        } catch (IOException e10) {
            this.f29800c.getLogger().mo30528a(EnumC7422f3.ERROR, e10, "Error reading and logging the response stream", new Object[0]);
            return AbstractC7636B.m33262a();
        } finally {
            m33295a(httpURLConnection);
        }
    }

    /* JADX INFO: renamed from: g */
    private Proxy m33300g(C7725w3.m mVar) {
        if (mVar == null) {
            return null;
        }
        String strM33628c = mVar.m33628c();
        String strM33626a = mVar.m33626a();
        if (strM33628c == null || strM33626a == null) {
            return null;
        }
        try {
            return new Proxy(mVar.m33629d() != null ? mVar.m33629d() : Proxy.Type.HTTP, new InetSocketAddress(strM33626a, Integer.parseInt(strM33628c)));
        } catch (NumberFormatException e10) {
            this.f29800c.getLogger().mo30528a(EnumC7422f3.ERROR, e10, "Failed to parse Sentry Proxy port: " + mVar.m33628c() + ". Proxy is ignored", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    HttpURLConnection m33301e() {
        return (HttpURLConnection) (this.f29798a == null ? this.f29799b.m30253b().openConnection() : this.f29799b.m30253b().openConnection(this.f29798a));
    }

    /* JADX INFO: renamed from: h */
    public AbstractC7636B m33302h(C7580q2 c7580q2) throws IOException {
        AbstractC7636B abstractC7636BM33299f;
        this.f29800c.getSocketTagger().mo30995b();
        HttpURLConnection httpURLConnectionM33296b = m33296b();
        try {
            OutputStream outputStream = httpURLConnectionM33296b.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f29800c.getSerializer().mo30264b(c7580q2, gZIPOutputStream);
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                this.f29800c.getLogger().mo30528a(EnumC7422f3.ERROR, th5, "An exception occurred while submitting the envelope to the Sentry server.", new Object[0]);
            } finally {
                m33299f(httpURLConnectionM33296b);
                this.f29800c.getSocketTagger().mo30994a();
            }
        }
        return abstractC7636BM33299f;
    }

    /* JADX INFO: renamed from: i */
    public void m33303i(HttpURLConnection httpURLConnection, int i10) {
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        this.f29801d.m33324f1(httpURLConnection.getHeaderField("X-Sentry-Rate-Limits"), headerField, i10);
    }

    C7650n(C7725w3 c7725w3, C6922B1 c6922b1, C7648l c7648l, C7662z c7662z) {
        this.f29799b = c6922b1;
        this.f29800c = c7725w3;
        this.f29801d = c7662z;
        Proxy proxyM33300g = m33300g(c7725w3.getProxy());
        this.f29798a = proxyM33300g;
        if (proxyM33300g == null || c7725w3.getProxy() == null) {
            return;
        }
        String strM33630e = c7725w3.getProxy().m33630e();
        String strM33627b = c7725w3.getProxy().m33627b();
        if (strM33630e == null || strM33627b == null) {
            return;
        }
        c7648l.m33293b(new C7657u(strM33630e, strM33627b));
    }
}
