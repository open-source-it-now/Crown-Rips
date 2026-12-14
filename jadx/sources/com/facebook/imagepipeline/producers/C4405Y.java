package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.Executor;
import p098I1.AbstractC0924k;
import p098I1.C0920g;
import p111J2.AbstractC1032d;
import p146M1.AbstractC1460a;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2136f;
import p279X2.InterfaceC2809d;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4405Y implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17840a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1032d f17841b;

    /* JADX INFO: renamed from: c */
    private final Executor f17842c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC4414d0 f17843c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC4410b0 f17844d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC2809d f17845e;

        /* JADX INFO: renamed from: f */
        private boolean f17846f;

        /* JADX INFO: renamed from: g */
        private AbstractC1460a f17847g;

        /* JADX INFO: renamed from: h */
        private int f17848h;

        /* JADX INFO: renamed from: i */
        private boolean f17849i;

        /* JADX INFO: renamed from: j */
        private boolean f17850j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9570a extends AbstractC4417f {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4405Y f17852a;

            C9570a(C4405Y c4405y) {
                this.f17852a = c4405y;
            }

            @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: a */
            public void mo3534a() {
                a.this.m19625B();
            }
        }

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Y$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC1460a abstractC1460a;
                int i10;
                synchronized (a.this) {
                    abstractC1460a = a.this.f17847g;
                    i10 = a.this.f17848h;
                    a.this.f17847g = null;
                    a.this.f17849i = false;
                }
                if (AbstractC1460a.m5391x0(abstractC1460a)) {
                    try {
                        a.this.m19642y(abstractC1460a, i10);
                        AbstractC1460a.m5390v(abstractC1460a);
                    } catch (Throwable th) {
                        AbstractC1460a.m5390v(abstractC1460a);
                        throw th;
                    }
                }
                a.this.m19640w();
            }
        }

        public a(InterfaceC4433n interfaceC4433n, InterfaceC4414d0 interfaceC4414d0, InterfaceC2809d interfaceC2809d, InterfaceC4410b0 interfaceC4410b0) {
            super(interfaceC4433n);
            this.f17847g = null;
            this.f17848h = 0;
            this.f17849i = false;
            this.f17850j = false;
            this.f17843c = interfaceC4414d0;
            this.f17845e = interfaceC2809d;
            this.f17844d = interfaceC4410b0;
            interfaceC4410b0.mo19654i(new C9570a(C4405Y.this));
        }

        /* JADX INFO: renamed from: A */
        private synchronized boolean m19624A() {
            return this.f17846f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public void m19625B() {
            if (m19641x()) {
                m19767o().mo19665a();
            }
        }

        /* JADX INFO: renamed from: C */
        private void m19626C(Throwable th) {
            if (m19641x()) {
                m19767o().onFailure(th);
            }
        }

        /* JADX INFO: renamed from: D */
        private void m19627D(AbstractC1460a abstractC1460a, int i10) {
            boolean zM19659d = AbstractC4411c.m19659d(i10);
            if ((zM19659d || m19624A()) && !(zM19659d && m19641x())) {
                return;
            }
            m19767o().mo19667c(abstractC1460a, i10);
        }

        /* JADX INFO: renamed from: F */
        private AbstractC1460a m19628F(InterfaceC2135e interfaceC2135e) {
            InterfaceC2136f interfaceC2136f = (InterfaceC2136f) interfaceC2135e;
            AbstractC1460a abstractC1460aMo10912a = this.f17845e.mo10912a(interfaceC2136f.mo8174Z0(), C4405Y.this.f17841b);
            try {
                InterfaceC2136f interfaceC2136fM8181W0 = InterfaceC2136f.m8181W0(abstractC1460aMo10912a, interfaceC2135e.mo8165K0(), interfaceC2136f.mo8175c0(), interfaceC2136f.mo8172F1());
                interfaceC2136fM8181W0.mo8167p(interfaceC2136f.getExtras());
                return AbstractC1460a.m5382C0(interfaceC2136fM8181W0);
            } finally {
                AbstractC1460a.m5390v(abstractC1460aMo10912a);
            }
        }

        /* JADX INFO: renamed from: G */
        private synchronized boolean m19629G() {
            if (this.f17846f || !this.f17849i || this.f17850j || !AbstractC1460a.m5391x0(this.f17847g)) {
                return false;
            }
            this.f17850j = true;
            return true;
        }

        /* JADX INFO: renamed from: H */
        private boolean m19630H(InterfaceC2135e interfaceC2135e) {
            return interfaceC2135e instanceof InterfaceC2136f;
        }

        /* JADX INFO: renamed from: I */
        private void m19631I() {
            C4405Y.this.f17842c.execute(new b());
        }

        /* JADX INFO: renamed from: J */
        private void m19632J(AbstractC1460a abstractC1460a, int i10) {
            synchronized (this) {
                try {
                    if (this.f17846f) {
                        return;
                    }
                    AbstractC1460a abstractC1460a2 = this.f17847g;
                    this.f17847g = AbstractC1460a.m5388o(abstractC1460a);
                    this.f17848h = i10;
                    this.f17849i = true;
                    boolean zM19629G = m19629G();
                    AbstractC1460a.m5390v(abstractC1460a2);
                    if (zM19629G) {
                        m19631I();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public void m19640w() {
            boolean zM19629G;
            synchronized (this) {
                this.f17850j = false;
                zM19629G = m19629G();
            }
            if (zM19629G) {
                m19631I();
            }
        }

        /* JADX INFO: renamed from: x */
        private boolean m19641x() {
            synchronized (this) {
                try {
                    if (this.f17846f) {
                        return false;
                    }
                    AbstractC1460a abstractC1460a = this.f17847g;
                    this.f17847g = null;
                    this.f17846f = true;
                    AbstractC1460a.m5390v(abstractC1460a);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public void m19642y(AbstractC1460a abstractC1460a, int i10) {
            AbstractC0924k.m3497b(Boolean.valueOf(AbstractC1460a.m5391x0(abstractC1460a)));
            if (!m19630H((InterfaceC2135e) abstractC1460a.m5392B())) {
                m19627D(abstractC1460a, i10);
                return;
            }
            this.f17843c.mo9223e(this.f17844d, "PostprocessorProducer");
            try {
                try {
                    AbstractC1460a abstractC1460aM19628F = m19628F((InterfaceC2135e) abstractC1460a.m5392B());
                    InterfaceC4414d0 interfaceC4414d0 = this.f17843c;
                    InterfaceC4410b0 interfaceC4410b0 = this.f17844d;
                    interfaceC4414d0.mo9228j(interfaceC4410b0, "PostprocessorProducer", m19643z(interfaceC4414d0, interfaceC4410b0, this.f17845e));
                    m19627D(abstractC1460aM19628F, i10);
                    AbstractC1460a.m5390v(abstractC1460aM19628F);
                } catch (Exception e10) {
                    InterfaceC4414d0 interfaceC4414d1 = this.f17843c;
                    InterfaceC4410b0 interfaceC4410b1 = this.f17844d;
                    interfaceC4414d1.mo9229k(interfaceC4410b1, "PostprocessorProducer", e10, m19643z(interfaceC4414d1, interfaceC4410b1, this.f17845e));
                    m19626C(e10);
                    AbstractC1460a.m5390v(null);
                }
            } catch (Throwable th) {
                AbstractC1460a.m5390v(null);
                throw th;
            }
        }

        /* JADX INFO: renamed from: z */
        private Map m19643z(InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, InterfaceC2809d interfaceC2809d) {
            if (interfaceC4414d0.mo9225g(interfaceC4410b0, "PostprocessorProducer")) {
                return C0920g.m3486of("Postprocessor", interfaceC2809d.getName());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void mo6567h(AbstractC1460a abstractC1460a, int i10) {
            if (AbstractC1460a.m5391x0(abstractC1460a)) {
                m19632J(abstractC1460a, i10);
            } else if (AbstractC4411c.m19659d(i10)) {
                m19627D(null, i10);
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: f */
        protected void mo6565f() {
            m19625B();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: g */
        protected void mo6566g(Throwable th) {
            m19626C(th);
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.Y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4445t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(AbstractC1460a abstractC1460a, int i10) {
            if (AbstractC4411c.m19660e(i10)) {
                return;
            }
            m19767o().mo19667c(abstractC1460a, i10);
        }

        private b(a aVar) {
            super(aVar);
        }
    }

    public C4405Y(InterfaceC4408a0 interfaceC4408a0, AbstractC1032d abstractC1032d, Executor executor) {
        this.f17840a = (InterfaceC4408a0) AbstractC0924k.m3502g(interfaceC4408a0);
        this.f17841b = abstractC1032d;
        this.f17842c = (Executor) AbstractC0924k.m3502g(executor);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        InterfaceC2809d interfaceC2809dM10926l = interfaceC4410b0.mo19653h().m10926l();
        AbstractC0924k.m3502g(interfaceC2809dM10926l);
        this.f17840a.mo19467a(new b(new a(interfaceC4433n, interfaceC4414d0Mo19658x0, interfaceC2809dM10926l, interfaceC4410b0)), interfaceC4410b0);
    }
}
