package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.io.InputStream;
import java.util.Map;
import okhttp3.internal.http2.Http2;
import p134L1.AbstractC1299k;
import p134L1.InterfaceC1289a;
import p134L1.InterfaceC1297i;
import p135L2.C1302b;
import p146M1.AbstractC1460a;
import p183P2.InterfaceC1904e;
import p207R2.C2141k;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4400T implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    protected final InterfaceC1297i f17810a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1289a f17811b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4401U f17812c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.T$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC4401U.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4382C f17813a;

        a(AbstractC4382C abstractC4382C) {
            this.f17813a = abstractC4382C;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4401U.a
        /* JADX INFO: renamed from: a */
        public void mo19604a() {
            C4400T.this.m19597k(this.f17813a);
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4401U.a
        /* JADX INFO: renamed from: b */
        public void mo19605b(InputStream inputStream, int i10) throws Throwable {
            if (C2918b.m11442d()) {
                C2918b.m11439a("NetworkFetcher->onResponse");
            }
            C4400T.this.m19603m(this.f17813a, inputStream, i10);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4401U.a
        public void onFailure(Throwable th) {
            C4400T.this.m19598l(this.f17813a, th);
        }
    }

    public C4400T(InterfaceC1297i interfaceC1297i, InterfaceC1289a interfaceC1289a, InterfaceC4401U interfaceC4401U) {
        this.f17810a = interfaceC1297i;
        this.f17811b = interfaceC1289a;
        this.f17812c = interfaceC4401U;
    }

    /* JADX INFO: renamed from: e */
    protected static float m19594e(int i10, int i11) {
        return i11 > 0 ? i10 / i11 : 1.0f - ((float) Math.exp(((double) (-i10)) / 50000.0d));
    }

    /* JADX INFO: renamed from: f */
    private Map m19595f(AbstractC4382C abstractC4382C, int i10) {
        if (abstractC4382C.m19475d().mo9225g(abstractC4382C.m19473b(), "NetworkFetchProducer")) {
            return this.f17812c.mo3524c(abstractC4382C, i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    protected static void m19596j(AbstractC1299k abstractC1299k, int i10, C1302b c1302b, InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) throws Throwable {
        AbstractC1460a abstractC1460aM5382C0 = AbstractC1460a.m5382C0(abstractC1299k.mo4864c());
        C2141k c2141k = null;
        try {
            C2141k c2141k2 = new C2141k(abstractC1460aM5382C0);
            try {
                c2141k2.m8197K1(c1302b);
                c2141k2.m8216v1();
                interfaceC4433n.mo19667c(c2141k2, i10);
                C2141k.m8189h(c2141k2);
                AbstractC1460a.m5390v(abstractC1460aM5382C0);
            } catch (Throwable th) {
                th = th;
                c2141k = c2141k2;
                C2141k.m8189h(c2141k);
                AbstractC1460a.m5390v(abstractC1460aM5382C0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m19597k(AbstractC4382C abstractC4382C) {
        abstractC4382C.m19475d().mo9222d(abstractC4382C.m19473b(), "NetworkFetchProducer", null);
        abstractC4382C.m19472a().mo19665a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m19598l(AbstractC4382C abstractC4382C, Throwable th) {
        abstractC4382C.m19475d().mo9229k(abstractC4382C.m19473b(), "NetworkFetchProducer", th, null);
        abstractC4382C.m19475d().mo9221c(abstractC4382C.m19473b(), "NetworkFetchProducer", false);
        abstractC4382C.m19473b().mo19649U("network");
        abstractC4382C.m19472a().onFailure(th);
    }

    /* JADX INFO: renamed from: n */
    private boolean m19599n(AbstractC4382C abstractC4382C, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC1904e interfaceC1904eMo5622p = interfaceC4410b0.mo19655j().mo5622p();
        if (interfaceC1904eMo5622p != null && interfaceC1904eMo5622p.mo7374c() && abstractC4382C.m19473b().mo19648C0()) {
            return this.f17812c.mo19606b(abstractC4382C);
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        interfaceC4410b0.mo19658x0().mo9223e(interfaceC4410b0, "NetworkFetchProducer");
        AbstractC4382C abstractC4382CMo3526e = this.f17812c.mo3526e(interfaceC4433n, interfaceC4410b0);
        this.f17812c.mo3525d(abstractC4382CMo3526e, new a(abstractC4382CMo3526e));
    }

    /* JADX INFO: renamed from: g */
    protected long m19600g() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: h */
    protected void m19601h(AbstractC1299k abstractC1299k, AbstractC4382C abstractC4382C) throws Throwable {
        Map mapM19595f = m19595f(abstractC4382C, abstractC1299k.size());
        InterfaceC4414d0 interfaceC4414d0M19475d = abstractC4382C.m19475d();
        interfaceC4414d0M19475d.mo9228j(abstractC4382C.m19473b(), "NetworkFetchProducer", mapM19595f);
        interfaceC4414d0M19475d.mo9221c(abstractC4382C.m19473b(), "NetworkFetchProducer", true);
        abstractC4382C.m19473b().mo19649U("network");
        m19596j(abstractC1299k, abstractC4382C.m19476e() | 1, abstractC4382C.m19477f(), abstractC4382C.m19472a(), abstractC4382C.m19473b());
    }

    /* JADX INFO: renamed from: i */
    protected void m19602i(AbstractC1299k abstractC1299k, AbstractC4382C abstractC4382C) throws Throwable {
        if (m19599n(abstractC4382C, abstractC4382C.m19473b())) {
            long jM19600g = m19600g();
            if (jM19600g - abstractC4382C.m19474c() >= 100) {
                abstractC4382C.m19479h(jM19600g);
                abstractC4382C.m19475d().mo9219a(abstractC4382C.m19473b(), "NetworkFetchProducer", "intermediate_result");
                m19596j(abstractC1299k, abstractC4382C.m19476e(), abstractC4382C.m19477f(), abstractC4382C.m19472a(), abstractC4382C.m19473b());
            }
        }
    }

    /* JADX INFO: renamed from: m */
    protected void m19603m(AbstractC4382C abstractC4382C, InputStream inputStream, int i10) throws Throwable {
        AbstractC1299k abstractC1299kMo4863e = i10 > 0 ? this.f17810a.mo4863e(i10) : this.f17810a.mo4859a();
        byte[] bArr = (byte[]) this.f17811b.get(Http2.INITIAL_MAX_FRAME_SIZE);
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 < 0) {
                    this.f17812c.mo3523a(abstractC4382C, abstractC1299kMo4863e.size());
                    m19601h(abstractC1299kMo4863e, abstractC4382C);
                    this.f17811b.mo4003a(bArr);
                    abstractC1299kMo4863e.close();
                    return;
                }
                if (i11 > 0) {
                    abstractC1299kMo4863e.write(bArr, 0, i11);
                    m19602i(abstractC1299kMo4863e, abstractC4382C);
                    abstractC4382C.m19472a().mo19666b(m19594e(abstractC1299kMo4863e.size(), i10));
                }
            } catch (Throwable th) {
                this.f17811b.mo4003a(bArr);
                abstractC1299kMo4863e.close();
                throw th;
            }
        }
    }
}
