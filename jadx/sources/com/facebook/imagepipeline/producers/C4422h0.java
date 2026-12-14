package com.facebook.imagepipeline.producers;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import p039D2.C0433b;
import p039D2.C0434c;
import p098I1.AbstractC0924k;
import p098I1.C0920g;
import p134L1.AbstractC1299k;
import p134L1.InterfaceC1297i;
import p135L2.C1306f;
import p135L2.C1307g;
import p146M1.AbstractC1460a;
import p194Q1.EnumC2063e;
import p207R2.C2141k;
import p279X2.C2807b;
import p303Z2.C3119b;
import p303Z2.C3122e;
import p303Z2.InterfaceC3120c;
import p303Z2.InterfaceC3121d;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4422h0 implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17879a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1297i f17880b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f17881c;

    /* JADX INFO: renamed from: d */
    private final boolean f17882d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC3121d f17883e;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final boolean f17884c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC3121d f17885d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC4410b0 f17886e;

        /* JADX INFO: renamed from: f */
        private boolean f17887f;

        /* JADX INFO: renamed from: g */
        private final C4386G f17888g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9571a implements C4386G.d {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4422h0 f17890a;

            C9571a(C4422h0 c4422h0) {
                this.f17890a = c4422h0;
            }

            @Override // com.facebook.imagepipeline.producers.C4386G.d
            /* JADX INFO: renamed from: a */
            public void mo19509a(C2141k c2141k, int i10) throws Throwable {
                if (c2141k == null) {
                    a.this.m19767o().mo19667c(null, i10);
                } else {
                    a aVar = a.this;
                    aVar.m19698v(c2141k, i10, (InterfaceC3120c) AbstractC0924k.m3502g(aVar.f17885d.createImageTranscoder(c2141k.m8192A(), a.this.f17884c)));
                }
            }
        }

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h0$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b extends AbstractC4417f {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4422h0 f17892a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC4433n f17893b;

            b(C4422h0 c4422h0, InterfaceC4433n interfaceC4433n) {
                this.f17892a = c4422h0;
                this.f17893b = interfaceC4433n;
            }

            @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: a */
            public void mo3534a() {
                a.this.f17888g.m19505c();
                a.this.f17887f = true;
                this.f17893b.mo19665a();
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4417f, com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: b */
            public void mo19588b() {
                if (a.this.f17886e.mo19648C0()) {
                    a.this.f17888g.m19507h();
                }
            }
        }

        a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, boolean z10, InterfaceC3121d interfaceC3121d) {
            super(interfaceC4433n);
            this.f17887f = false;
            this.f17886e = interfaceC4410b0;
            Boolean boolM10933s = interfaceC4410b0.mo19653h().m10933s();
            this.f17884c = boolM10933s != null ? boolM10933s.booleanValue() : z10;
            this.f17885d = interfaceC3121d;
            this.f17888g = new C4386G(C4422h0.this.f17879a, new C9571a(C4422h0.this), 100);
            interfaceC4410b0.mo19654i(new b(C4422h0.this, interfaceC4433n));
        }

        /* JADX INFO: renamed from: A */
        private C2141k m19691A(C2141k c2141k) {
            return (this.f17886e.mo19653h().m10934t().m4903d() || c2141k.m8208c0() == 0 || c2141k.m8208c0() == -1) ? c2141k : m19700x(c2141k, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public void m19698v(C2141k c2141k, int i10, InterfaceC3120c interfaceC3120c) throws Throwable {
            this.f17886e.mo19658x0().mo9223e(this.f17886e, "ResizeAndRotateProducer");
            C2807b c2807bMo19653h = this.f17886e.mo19653h();
            AbstractC1299k abstractC1299kMo4859a = C4422h0.this.f17880b.mo4859a();
            try {
                try {
                    C3119b c3119bMo12165d = interfaceC3120c.mo12165d(c2141k, abstractC1299kMo4859a, c2807bMo19653h.m10934t(), c2807bMo19653h.m10932r(), null, 85, c2141k.m8214p());
                    if (c3119bMo12165d.m12161a() == 2) {
                        throw new RuntimeException("Error while transcoding the image");
                    }
                    Map mapM19701y = m19701y(c2141k, c2807bMo19653h.m10932r(), c3119bMo12165d, interfaceC3120c.mo12162a());
                    AbstractC1460a abstractC1460aM5382C0 = AbstractC1460a.m5382C0(abstractC1299kMo4859a.mo4864c());
                    try {
                        C2141k c2141k2 = new C2141k(abstractC1460aM5382C0);
                        c2141k2.m8200N1(C0433b.f1495b);
                        try {
                            c2141k2.m8216v1();
                            this.f17886e.mo19658x0().mo9228j(this.f17886e, "ResizeAndRotateProducer", mapM19701y);
                            if (c3119bMo12165d.m12161a() != 1) {
                                i10 |= 16;
                            }
                            m19767o().mo19667c(c2141k2, i10);
                            C2141k.m8189h(c2141k2);
                            AbstractC1460a.m5390v(abstractC1460aM5382C0);
                            abstractC1299kMo4859a.close();
                        } catch (Throwable th) {
                            C2141k.m8189h(c2141k2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        AbstractC1460a.m5390v(abstractC1460aM5382C0);
                        throw th2;
                    }
                } catch (Exception e10) {
                    this.f17886e.mo19658x0().mo9229k(this.f17886e, "ResizeAndRotateProducer", e10, null);
                    if (AbstractC4411c.m19659d(i10)) {
                        m19767o().onFailure(e10);
                    }
                    abstractC1299kMo4859a.close();
                }
            } catch (Throwable th3) {
                abstractC1299kMo4859a.close();
                throw th3;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m19699w(C2141k c2141k, int i10, C0434c c0434c) {
            m19767o().mo19667c((c0434c == C0433b.f1495b || c0434c == C0433b.f1505l) ? m19691A(c2141k) : m19702z(c2141k), i10);
        }

        /* JADX INFO: renamed from: x */
        private C2141k m19700x(C2141k c2141k, int i10) {
            C2141k c2141kM8188g = C2141k.m8188g(c2141k);
            if (c2141kM8188g != null) {
                c2141kM8188g.m8201O1(i10);
            }
            return c2141kM8188g;
        }

        /* JADX INFO: renamed from: y */
        private Map m19701y(C2141k c2141k, C1306f c1306f, C3119b c3119b, String str) {
            String str2;
            if (!this.f17886e.mo19658x0().mo9225g(this.f17886e, "ResizeAndRotateProducer")) {
                return null;
            }
            String str3 = c2141k.getWidth() + "x" + c2141k.getHeight();
            if (c1306f != null) {
                str2 = c1306f.f4326a + "x" + c1306f.f4327b;
            } else {
                str2 = "Unspecified";
            }
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(c2141k.m8192A()));
            map.put("Original size", str3);
            map.put("Requested size", str2);
            map.put("queueTime", String.valueOf(this.f17888g.m19506f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(c3119b));
            return C0920g.m3485a(map);
        }

        /* JADX INFO: renamed from: z */
        private C2141k m19702z(C2141k c2141k) {
            C1307g c1307gM10934t = this.f17886e.mo19653h().m10934t();
            return (c1307gM10934t.m4906h() || !c1307gM10934t.m4905g()) ? c2141k : m19700x(c2141k, c1307gM10934t.m4904f());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            if (this.f17887f) {
                return;
            }
            boolean zM19659d = AbstractC4411c.m19659d(i10);
            if (c2141k == null) {
                if (zM19659d) {
                    m19767o().mo19667c(null, 1);
                    return;
                }
                return;
            }
            C0434c c0434cM8192A = c2141k.m8192A();
            EnumC2063e enumC2063eM19690h = C4422h0.m19690h(this.f17886e.mo19653h(), c2141k, (InterfaceC3120c) AbstractC0924k.m3502g(this.f17885d.createImageTranscoder(c0434cM8192A, this.f17884c)));
            if (zM19659d || enumC2063eM19690h != EnumC2063e.UNSET) {
                if (enumC2063eM19690h != EnumC2063e.YES) {
                    m19699w(c2141k, i10, c0434cM8192A);
                } else if (this.f17888g.m19508k(c2141k, i10)) {
                    if (zM19659d || this.f17886e.mo19648C0()) {
                        this.f17888g.m19507h();
                    }
                }
            }
        }
    }

    public C4422h0(Executor executor, InterfaceC1297i interfaceC1297i, InterfaceC4408a0 interfaceC4408a0, boolean z10, InterfaceC3121d interfaceC3121d) {
        this.f17879a = (Executor) AbstractC0924k.m3502g(executor);
        this.f17880b = (InterfaceC1297i) AbstractC0924k.m3502g(interfaceC1297i);
        this.f17881c = (InterfaceC4408a0) AbstractC0924k.m3502g(interfaceC4408a0);
        this.f17883e = (InterfaceC3121d) AbstractC0924k.m3502g(interfaceC3121d);
        this.f17882d = z10;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m19688f(C1307g c1307g, C2141k c2141k) {
        if (c1307g.m4903d()) {
            return false;
        }
        return C3122e.m12170e(c1307g, c2141k) != 0 || m19689g(c1307g, c2141k);
    }

    /* JADX INFO: renamed from: g */
    private static boolean m19689g(C1307g c1307g, C2141k c2141k) {
        if (c1307g.m4905g() && !c1307g.m4903d()) {
            return C3122e.f11148b.contains(Integer.valueOf(c2141k.m8196F1()));
        }
        c2141k.m8198L1(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static EnumC2063e m19690h(C2807b c2807b, C2141k c2141k, InterfaceC3120c interfaceC3120c) {
        if (c2141k == null || c2141k.m8192A() == C0434c.f1511d) {
            return EnumC2063e.UNSET;
        }
        if (interfaceC3120c.mo12163b(c2141k.m8192A())) {
            return EnumC2063e.m7929c(m19688f(c2807b.m10934t(), c2141k) || interfaceC3120c.mo12164c(c2141k, c2807b.m10934t(), c2807b.m10932r()));
        }
        return EnumC2063e.NO;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        this.f17881c.mo19467a(new a(interfaceC4433n, interfaceC4410b0, this.f17882d, this.f17883e), interfaceC4410b0);
    }
}
