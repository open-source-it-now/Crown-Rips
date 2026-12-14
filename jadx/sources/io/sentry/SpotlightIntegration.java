package io.sentry;

import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7708y;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class SpotlightIntegration implements InterfaceC7527p0, C7725w3.b, Closeable {

    /* JADX INFO: renamed from: a */
    private C7725w3 f27746a;

    /* JADX INFO: renamed from: b */
    private ILogger f27747b = C6981N0.m30595e();

    /* JADX INFO: renamed from: c */
    private InterfaceC7405d0 f27748c = C7047a1.m30834f();

    /* JADX INFO: renamed from: h */
    private void m30673h(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: j */
    private HttpURLConnection m30674j(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
        httpURLConnection.setReadTimeout(1000);
        httpURLConnection.setConnectTimeout(1000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m30675p(C7580q2 c7580q2) {
        try {
            if (this.f27746a == null) {
                throw new IllegalArgumentException("SentryOptions are required to send envelopes.");
            }
            HttpURLConnection httpURLConnectionM30674j = m30674j(m30677o());
            try {
                OutputStream outputStream = httpURLConnectionM30674j.getOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    try {
                        this.f27746a.getSerializer().mo30264b(c7580q2, gZIPOutputStream);
                        gZIPOutputStream.close();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        this.f27747b.mo30530c(EnumC7422f3.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM30674j.getResponseCode()));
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
                    this.f27747b.mo30529b(EnumC7422f3.ERROR, "An exception occurred while submitting the envelope to the Sentry server.", th5);
                    this.f27747b.mo30530c(EnumC7422f3.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM30674j.getResponseCode()));
                } finally {
                    this.f27747b.mo30530c(EnumC7422f3.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM30674j.getResponseCode()));
                    m30673h(httpURLConnectionM30674j);
                }
            }
        } catch (Exception e10) {
            this.f27747b.mo30529b(EnumC7422f3.ERROR, "An exception occurred while creating the connection to spotlight.", e10);
        }
    }

    @Override // io.sentry.C7725w3.b
    /* JADX INFO: renamed from: c */
    public void mo30676c(final C7580q2 c7580q2, C6950H c6950h) {
        try {
            this.f27748c.submit(new Runnable() { // from class: io.sentry.Y3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27804a.m30675p(c7580q2);
                }
            });
        } catch (RejectedExecutionException e10) {
            this.f27747b.mo30529b(EnumC7422f3.WARNING, "Spotlight envelope submission rejected.", e10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27748c.mo30824a(0L);
        C7725w3 c7725w3 = this.f27746a;
        if (c7725w3 == null || c7725w3.getBeforeEnvelopeCallback() != this) {
            return;
        }
        this.f27746a.setBeforeEnvelopeCallback(null);
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        this.f27746a = c7725w3;
        this.f27747b = c7725w3.getLogger();
        if (c7725w3.getBeforeEnvelopeCallback() != null || !c7725w3.isEnableSpotlight()) {
            this.f27747b.mo30530c(EnumC7422f3.DEBUG, "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.", new Object[0]);
            return;
        }
        this.f27748c = new C7043Z2(c7725w3);
        c7725w3.setBeforeEnvelopeCallback(this);
        this.f27747b.mo30530c(EnumC7422f3.DEBUG, "SpotlightIntegration enabled.", new Object[0]);
        AbstractC7691n.m33412a("Spotlight");
    }

    /* JADX INFO: renamed from: o */
    public String m30677o() {
        C7725w3 c7725w3 = this.f27746a;
        if (c7725w3 == null || c7725w3.getSpotlightConnectionUrl() == null) {
            return AbstractC7708y.m33461a() ? "http://10.0.2.2:8969/stream" : "http://localhost:8969/stream";
        }
        return this.f27746a.getSpotlightConnectionUrl();
    }
}
