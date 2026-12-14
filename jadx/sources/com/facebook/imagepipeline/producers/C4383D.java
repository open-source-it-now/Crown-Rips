package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import p098I1.AbstractC0922i;
import p182P1.InterfaceC1897b;
import p194Q1.AbstractC2064f;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4383D extends AbstractC4413d {

    /* JADX INFO: renamed from: a */
    private int f17710a;

    /* JADX INFO: renamed from: b */
    private String f17711b;

    /* JADX INFO: renamed from: c */
    private final Map f17712c;

    /* JADX INFO: renamed from: d */
    private final ExecutorService f17713d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1897b f17714e;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f17715a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4401U.a f17716b;

        a(c cVar, InterfaceC4401U.a aVar) {
            this.f17715a = cVar;
            this.f17716b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C4383D.this.m19489j(this.f17715a, this.f17716b);
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.D$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Future f17718a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4401U.a f17719b;

        b(Future future, InterfaceC4401U.a aVar) {
            this.f17718a = future;
            this.f17719b = aVar;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            if (this.f17718a.cancel(false)) {
                this.f17719b.mo19604a();
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.D$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends AbstractC4382C {

        /* JADX INFO: renamed from: f */
        private long f17721f;

        /* JADX INFO: renamed from: g */
        private long f17722g;

        /* JADX INFO: renamed from: h */
        private long f17723h;

        public c(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
            super(interfaceC4433n, interfaceC4410b0);
        }
    }

    public C4383D(int i10) {
        this(null, null, RealtimeSinceBootClock.get());
        this.f17710a = i10;
    }

    /* JADX INFO: renamed from: g */
    private HttpURLConnection m19482g(Uri uri, int i10) throws IOException {
        HttpURLConnection httpURLConnectionM19486o = m19486o(uri);
        String str = this.f17711b;
        if (str != null) {
            httpURLConnectionM19486o.setRequestProperty("User-Agent", str);
        }
        Map map = this.f17712c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionM19486o.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnectionM19486o.setConnectTimeout(this.f17710a);
        int responseCode = httpURLConnectionM19486o.getResponseCode();
        if (m19485m(responseCode)) {
            return httpURLConnectionM19486o;
        }
        if (!m19484l(responseCode)) {
            httpURLConnectionM19486o.disconnect();
            throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
        }
        String headerField = httpURLConnectionM19486o.getHeaderField("Location");
        httpURLConnectionM19486o.disconnect();
        Uri uri2 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i10 <= 0 || uri2 == null || AbstractC0922i.m3489a(uri2.getScheme(), scheme)) {
            throw new IOException(i10 == 0 ? m19483h("URL %s follows too many redirects", uri.toString()) : m19483h("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        return m19482g(uri2, i10 - 1);
    }

    /* JADX INFO: renamed from: h */
    private static String m19483h(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    /* JADX INFO: renamed from: l */
    private static boolean m19484l(int i10) {
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: m */
    private static boolean m19485m(int i10) {
        return i10 >= 200 && i10 < 300;
    }

    /* JADX INFO: renamed from: o */
    static HttpURLConnection m19486o(Uri uri) {
        return (HttpURLConnection) AbstractC2064f.m7947p(uri).openConnection();
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c mo3526e(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        return new c(interfaceC4433n, interfaceC4410b0);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo3525d(c cVar, InterfaceC4401U.a aVar) {
        cVar.f17721f = this.f17714e.now();
        cVar.m19473b().mo19654i(new b(this.f17713d.submit(new a(cVar, aVar)), aVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045  */
    /* JADX WARN: Code duplicated, block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    void m19489j(c cVar, InterfaceC4401U.a aVar) throws Throwable {
        HttpURLConnection httpURLConnectionM19482g;
        InputStream inputStream = null;
        try {
            httpURLConnectionM19482g = m19482g(cVar.m19478g(), 5);
            try {
                try {
                    cVar.f17722g = this.f17714e.now();
                    if (httpURLConnectionM19482g != null) {
                        inputStream = httpURLConnectionM19482g.getInputStream();
                        aVar.mo19605b(inputStream, -1);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (httpURLConnectionM19482g == null) {
                        return;
                    }
                } catch (IOException e10) {
                    e = e10;
                    aVar.onFailure(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (httpURLConnectionM19482g == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                if (httpURLConnectionM19482g != null) {
                    throw th;
                }
                httpURLConnectionM19482g.disconnect();
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            httpURLConnectionM19482g = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionM19482g = null;
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnectionM19482g != null) {
                throw th;
            }
            httpURLConnectionM19482g.disconnect();
            throw th;
        }
        httpURLConnectionM19482g.disconnect();
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Map mo3524c(c cVar, int i10) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(cVar.f17722g - cVar.f17721f));
        map.put("fetch_time", Long.toString(cVar.f17723h - cVar.f17722g));
        map.put("total_time", Long.toString(cVar.f17723h - cVar.f17721f));
        map.put("image_size", Integer.toString(i10));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4401U
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo3523a(c cVar, int i10) {
        cVar.f17723h = this.f17714e.now();
    }

    C4383D(String str, Map map, InterfaceC1897b interfaceC1897b) {
        this.f17713d = Executors.newFixedThreadPool(3);
        this.f17714e = interfaceC1897b;
        this.f17712c = map;
        this.f17711b = str;
    }
}
