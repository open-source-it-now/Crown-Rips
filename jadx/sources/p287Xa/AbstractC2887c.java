package p287Xa;

import ga.InterfaceC6693a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p023Ba.C0207b;
import p023Ba.C0211f;
import p023Ba.C0213h;
import p023Ba.C0216k;
import p023Ba.C0217l;
import p023Ba.C0221p;
import p023Ba.InterfaceC0212g;
import p047Da.C0497e;
import p059Ea.C0573h;
import p071Fa.C0756c;
import p071Fa.C0758e;
import p083Ga.C0847d;
import p095Ha.C0895f;
import p107Ia.C1009f;
import p119Ja.AbstractC1141j;
import p119Ja.C1135d;
import p131Ka.C1276d;
import p143La.C1438c;
import p143La.C1440e;
import p155Ma.C1575e;
import p155Ma.C1577g;
import p167Na.C1750b;
import p179Oa.C1892d;
import p191Pa.C2042d;
import p191Pa.C2046h;
import p203Qa.C2104d;
import p215Ra.C2233h;
import p227Sa.C2351f;
import p239Ta.C2408g;
import p251Ua.C2614c;
import p263Va.C2742c;
import p275Wa.C2793g;
import p299Ya.C3088r;
import p299Ya.C3090t;
import p299Ya.C3094x;
import p299Ya.C3096z;
import p387fa.AbstractC6533B;
import p387fa.AbstractC6575b;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6611t;
import p411ha.InterfaceC6776a;
import p424ia.InterfaceC6879a;
import p437ja.C7804a;
import p437ja.C7805b;
import p526qb.C8842c;
import p538ra.InterfaceC8896a;
import p539rb.C8898b;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9176g;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: Xa.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2887c {

    /* JADX INFO: renamed from: a */
    private static Map f10323a;

    /* JADX INFO: renamed from: Xa.c$A */
    private static class A extends y {
        private A() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            C3090t.b bVarM12039f;
            C0217l c0217lM850k = C0217l.m850k(c7805b.m33936i().m33934l());
            if (c0217lM850k != null) {
                C6611t c6611tM33933i = c0217lM850k.m853m().m33933i();
                C0221p c0221pM872i = C0221p.m872i(c7805b.m33938m());
                bVarM12039f = new C3090t.b(new C3088r(c0217lM850k.m851i(), c0217lM850k.m852l(), AbstractC2889e.m11291j(c6611tM33933i))).m12040g(c0221pM872i.m873k()).m12041h(c0221pM872i.m874l());
            } else {
                byte[] bArrM28992z = AbstractC6613u.m28991y(c7805b.m33938m()).m28992z();
                bVarM12039f = new C3090t.b(C3088r.m12000i(AbstractC9176g.m39394a(bArrM28992z, 0))).m12039f(bArrM28992z);
            }
            return bVarM12039f.m12038e();
        }
    }

    /* JADX INFO: renamed from: Xa.c$b */
    private static class b extends y {
        private b() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            try {
                return new C0497e(AbstractC2889e.m11283b(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
            } catch (Exception unused) {
                return new C0497e(AbstractC2889e.m11283b(c7805b.m33936i().m33933i()), c7805b.m33937l().m28911A());
            }
        }
    }

    /* JADX INFO: renamed from: Xa.c$c */
    private static class c extends y {
        private c() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            try {
                return new C0573h(AbstractC2889e.m11299r(c7805b.m33936i().m33933i()), C0207b.m817i(c7805b.m33938m()).m818k());
            } catch (Exception unused) {
                return new C0573h(AbstractC2889e.m11299r(c7805b.m33936i().m33933i()), c7805b.m33937l().m28911A());
            }
        }
    }

    /* JADX INFO: renamed from: Xa.c$d */
    static class d extends y {
        d() {
            super();
        }

        /* JADX INFO: renamed from: b */
        static C0758e m11254b(C0756c c0756c, AbstractC6575b abstractC6575b) {
            try {
                AbstractC6621y abstractC6621yM29010s = AbstractC6621y.m29010s(abstractC6575b.m28911A());
                if (!(abstractC6621yM29010s instanceof AbstractC6533B)) {
                    return new C0758e(c0756c, AbstractC6613u.m28991y(abstractC6621yM29010s).m28992z());
                }
                AbstractC6533B abstractC6533BM28814y = AbstractC6533B.m28814y(abstractC6621yM29010s);
                return new C0758e(c0756c, AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(0)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(1)).m28992z());
            } catch (Exception unused) {
                return new C0758e(c0756c, abstractC6575b.m28911A());
            }
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return m11254b(AbstractC2889e.m11285d(c7805b.m33936i().m33933i()), c7805b.m33937l());
        }
    }

    /* JADX INFO: renamed from: Xa.c$e */
    private static class e extends y {
        private e() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            byte[] bArrM28911A = c7805b.m33937l().m28911A();
            return new C0847d(AbstractC2889e.m11287f(c7805b.m33936i().m33933i()), AbstractC9170a.m39379m(bArrM28911A, 1, bArrM28911A.length));
        }
    }

    /* JADX INFO: renamed from: Xa.c$f */
    private static class f extends y {
        private f() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C0895f(AbstractC2889e.m11289h(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$g */
    private static class g extends y {
        private g() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            try {
                return new C1009f(AbstractC2889e.m11294m(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
            } catch (Exception unused) {
                return new C1009f(AbstractC2889e.m11294m(c7805b.m33936i().m33933i()), c7805b.m33937l().m28911A());
            }
        }
    }

    /* JADX INFO: renamed from: Xa.c$h */
    private static class h extends y {
        private h() {
            super();
        }

        /* JADX INFO: renamed from: b */
        private AbstractC1141j m11255b(byte[] bArr) {
            return C1135d.m4287b(bArr);
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            byte[] bArrM28911A = c7805b.m33937l().m28911A();
            AbstractC6613u abstractC6613u = (AbstractC6613u) AbstractC2889e.m11260A(bArrM28911A);
            return abstractC6613u != null ? m11255b(abstractC6613u.m28992z()) : m11255b(bArrM28911A);
        }
    }

    /* JADX INFO: renamed from: Xa.c$i */
    static class i extends y {
        i() {
            super();
        }

        /* JADX INFO: renamed from: b */
        static C1440e m11256b(C1438c c1438c, AbstractC6575b abstractC6575b) {
            try {
                AbstractC6621y abstractC6621yM29010s = AbstractC6621y.m29010s(abstractC6575b.m28911A());
                if (!(abstractC6621yM29010s instanceof AbstractC6533B)) {
                    return new C1440e(c1438c, AbstractC6613u.m28991y(abstractC6621yM29010s).m28992z());
                }
                AbstractC6533B abstractC6533BM28814y = AbstractC6533B.m28814y(abstractC6621yM29010s);
                return new C1440e(c1438c, AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(0)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(1)).m28992z());
            } catch (Exception unused) {
                return new C1440e(c1438c, abstractC6575b.m28911A());
            }
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return m11256b(AbstractC2889e.m11301t(c7805b.m33936i().m33933i()), c7805b.m33937l());
        }
    }

    /* JADX INFO: renamed from: Xa.c$j */
    static class j extends y {
        j() {
            super();
        }

        /* JADX INFO: renamed from: b */
        static C1577g m11257b(C1575e c1575e, AbstractC6575b abstractC6575b) {
            try {
                AbstractC6621y abstractC6621yM29010s = AbstractC6621y.m29010s(abstractC6575b.m28911A());
                if (!(abstractC6621yM29010s instanceof AbstractC6533B)) {
                    return new C1577g(c1575e, AbstractC6613u.m28991y(abstractC6621yM29010s).m28992z());
                }
                AbstractC6533B abstractC6533BM28814y = AbstractC6533B.m28814y(abstractC6621yM29010s);
                return new C1577g(c1575e, AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(0)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(1)).m28992z());
            } catch (Exception unused) {
                return new C1577g(c1575e, abstractC6575b.m28911A());
            }
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C1577g(AbstractC2889e.m11303v(c7805b.m33936i().m33933i()), c7805b.m33937l().m28911A());
        }
    }

    /* JADX INFO: renamed from: Xa.c$k */
    private static class k extends y {
        private k() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C1276d(AbstractC2889e.m11297p(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$l */
    private static class l extends y {
        private l() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            C0211f c0211fM833l = C0211f.m833l(c7805b.m33938m());
            return new C8842c(c0211fM833l.m836m(), c0211fM833l.m837n(), c0211fM833l.m835k(), AbstractC2889e.m11292k(c0211fM833l.m834i().m33933i()));
        }
    }

    /* JADX INFO: renamed from: Xa.c$m */
    private static class m extends y {
        private m() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C1750b(c7805b.m33937l().m28913x());
        }
    }

    /* JADX INFO: renamed from: Xa.c$n */
    private static class n extends y {
        private n() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2042d(AbstractC2889e.m11307z(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$o */
    private static class o extends y {
        private o() {
            super();
        }

        /* JADX INFO: renamed from: b */
        private C1892d m11258b(C7805b c7805b, byte[] bArr) {
            return new C1892d(AbstractC2889e.m11305x(c7805b.m33936i().m33933i()), bArr);
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            byte[] bArrM28911A = c7805b.m33937l().m28911A();
            AbstractC6613u abstractC6613uM11261B = AbstractC2889e.m11261B(bArrM28911A);
            return abstractC6613uM11261B != null ? m11258b(c7805b, abstractC6613uM11261B.m28992z()) : m11258b(c7805b, bArrM28911A);
        }
    }

    /* JADX INFO: renamed from: Xa.c$p */
    private static class p extends y {
        private p() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2104d(AbstractC2889e.m11263D(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$q */
    private static class q extends y {
        private q() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C8898b(AbstractC2889e.m11265F(c7805b.m33936i()), c7805b.m33937l().m28911A());
        }
    }

    /* JADX INFO: renamed from: Xa.c$r */
    private static class r extends y {
        private r() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2233h(AbstractC2889e.m11267H(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$s */
    private static class s extends y {
        private s() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2351f(AbstractC2889e.m11270K(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(AbstractC6533B.m28814y(c7805b.m33938m()).mo28825z(0)).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$t */
    private static class t extends y {
        private t() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            try {
                byte[] bArrM28992z = AbstractC6613u.m28991y(c7805b.m33938m()).m28992z();
                return new C2408g(AbstractC2889e.m11272M(c7805b.m33936i().m33933i()), AbstractC9170a.m39379m(bArrM28992z, 4, bArrM28992z.length));
            } catch (Exception unused) {
                return new C2408g(AbstractC2889e.m11272M(c7805b.m33936i().m33933i()), c7805b.m33937l().m28911A());
            }
        }
    }

    /* JADX INFO: renamed from: Xa.c$u */
    private static class u extends y {
        private u() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2046h(AbstractC2889e.m11276Q(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$v */
    private static class v extends y {
        private v() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2742c(c7805b.m33937l().m28913x(), AbstractC2889e.m11278S(C0213h.m838i(c7805b.m33936i().m33934l())));
        }
    }

    /* JADX INFO: renamed from: Xa.c$w */
    private static class w extends y {
        private w() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            try {
                byte[] bArrM28992z = AbstractC6613u.m28991y(c7805b.m33938m()).m28992z();
                return new C2793g(AbstractC2889e.m11280U(c7805b.m33936i().m33933i()), AbstractC9170a.m39379m(bArrM28992z, 4, bArrM28992z.length));
            } catch (Exception unused) {
                return new C2793g(AbstractC2889e.m11280U(c7805b.m33936i().m33933i()), c7805b.m33937l().m28911A());
            }
        }
    }

    /* JADX INFO: renamed from: Xa.c$x */
    private static class x extends y {
        private x() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            return new C2614c(AbstractC2889e.m11274O(c7805b.m33936i().m33933i()), AbstractC6613u.m28991y(c7805b.m33938m()).m28992z());
        }
    }

    /* JADX INFO: renamed from: Xa.c$y */
    private static abstract class y {
        private y() {
        }

        /* JADX INFO: renamed from: a */
        abstract AbstractC8834a mo11253a(C7805b c7805b, Object obj);
    }

    /* JADX INFO: renamed from: Xa.c$z */
    private static class z extends y {
        private z() {
            super();
        }

        @Override // p287Xa.AbstractC2887c.y
        /* JADX INFO: renamed from: a */
        AbstractC8834a mo11253a(C7805b c7805b, Object obj) {
            C3096z.b bVarM12085f;
            C0216k c0216kM847k = C0216k.m847k(c7805b.m33936i().m33934l());
            if (c0216kM847k != null) {
                C6611t c6611tM33933i = c0216kM847k.m849l().m33933i();
                C0221p c0221pM872i = C0221p.m872i(c7805b.m33938m());
                bVarM12085f = new C3096z.b(new C3094x(c0216kM847k.m848i(), AbstractC2889e.m11291j(c6611tM33933i))).m12086g(c0221pM872i.m873k()).m12087h(c0221pM872i.m874l());
            } else {
                byte[] bArrM28992z = AbstractC6613u.m28991y(c7805b.m33938m()).m28992z();
                bVarM12085f = new C3096z.b(C3094x.m12047k(AbstractC9176g.m39394a(bArrM28992z, 0))).m12085f(bArrM28992z);
            }
            return bVarM12085f.m12084e();
        }
    }

    static {
        HashMap map = new HashMap();
        f10323a = map;
        map.put(InterfaceC0212g.f780X, new q());
        f10323a.put(InterfaceC0212g.f781Y, new q());
        f10323a.put(InterfaceC0212g.f809r, new v());
        f10323a.put(InterfaceC0212g.f813v, new m());
        f10323a.put(InterfaceC0212g.f814w, new z());
        f10323a.put(InterfaceC0212g.f762F, new A());
        f10323a.put(InterfaceC8896a.f33276a, new z());
        f10323a.put(InterfaceC8896a.f33277b, new A());
        f10323a.put(InterfaceC6879a.f27333R0, new h());
        f10323a.put(InterfaceC0212g.f805n, new l());
        f10323a.put(InterfaceC6693a.f26352a0, new w());
        f10323a.put(InterfaceC6693a.f26359b0, new w());
        f10323a.put(InterfaceC6693a.f26366c0, new w());
        f10323a.put(InterfaceC6693a.f26373d0, new w());
        f10323a.put(InterfaceC6693a.f26380e0, new w());
        f10323a.put(InterfaceC6693a.f26387f0, new w());
        f10323a.put(InterfaceC6693a.f26394g0, new w());
        f10323a.put(InterfaceC6693a.f26401h0, new w());
        f10323a.put(InterfaceC6693a.f26408i0, new w());
        f10323a.put(InterfaceC6693a.f26415j0, new w());
        f10323a.put(InterfaceC6693a.f26422k0, new w());
        f10323a.put(InterfaceC6693a.f26429l0, new w());
        f10323a.put(InterfaceC6693a.f26436m0, new w());
        f10323a.put(InterfaceC6693a.f26443n0, new w());
        f10323a.put(InterfaceC6693a.f26449o0, new w());
        f10323a.put(InterfaceC6693a.f26455p0, new w());
        f10323a.put(InterfaceC6693a.f26461q0, new w());
        f10323a.put(InterfaceC6693a.f26467r0, new w());
        f10323a.put(InterfaceC6693a.f26473s0, new w());
        f10323a.put(InterfaceC6693a.f26503x0, new w());
        f10323a.put(InterfaceC6693a.f26509y0, new w());
        f10323a.put(InterfaceC6693a.f26214D0, new w());
        f10323a.put(InterfaceC6693a.f26220E0, new w());
        f10323a.put(InterfaceC6693a.f26250J0, new w());
        f10323a.put(InterfaceC6693a.f26256K0, new w());
        f10323a.put(InterfaceC6693a.f26274N0, new w());
        f10323a.put(InterfaceC6693a.f26268M0, new w());
        f10323a.put(InterfaceC6693a.f26310T0, new w());
        f10323a.put(InterfaceC6693a.f26304S0, new w());
        f10323a.put(InterfaceC6693a.f26286P0, new w());
        f10323a.put(InterfaceC6693a.f26280O0, new w());
        f10323a.put(InterfaceC6693a.f26322V0, new w());
        f10323a.put(InterfaceC6693a.f26316U0, new w());
        f10323a.put(InterfaceC6693a.f26298R0, new w());
        f10323a.put(InterfaceC6693a.f26292Q0, new w());
        f10323a.put(InterfaceC6693a.f26334X0, new w());
        f10323a.put(InterfaceC6693a.f26328W0, new w());
        f10323a.put(new C6611t("1.3.9999.6.4.10"), new w());
        f10323a.put(InterfaceC6693a.f26216D2, new c());
        f10323a.put(InterfaceC6693a.f26222E2, new c());
        f10323a.put(InterfaceC6693a.f26228F2, new c());
        f10323a.put(InterfaceC6693a.f26234G2, new c());
        f10323a.put(InterfaceC6693a.f26240H2, new c());
        f10323a.put(InterfaceC6693a.f26246I2, new c());
        f10323a.put(InterfaceC6693a.f26252J2, new c());
        f10323a.put(InterfaceC6693a.f26258K2, new c());
        f10323a.put(InterfaceC6693a.f26264L2, new c());
        f10323a.put(InterfaceC6693a.f26270M2, new c());
        f10323a.put(InterfaceC6693a.f26282O2, new f());
        f10323a.put(InterfaceC6693a.f26288P2, new f());
        f10323a.put(InterfaceC6693a.f26294Q2, new f());
        f10323a.put(InterfaceC6693a.f26300R2, new f());
        f10323a.put(InterfaceC6693a.f26306S2, new f());
        f10323a.put(InterfaceC6693a.f26312T2, new f());
        f10323a.put(InterfaceC6693a.f26324V2, new s());
        f10323a.put(InterfaceC6693a.f26330W2, new s());
        f10323a.put(InterfaceC6693a.f26336X2, new s());
        f10323a.put(InterfaceC6693a.f26342Y2, new s());
        f10323a.put(InterfaceC6693a.f26348Z2, new s());
        f10323a.put(InterfaceC6693a.f26355a3, new s());
        f10323a.put(InterfaceC6693a.f26362b3, new s());
        f10323a.put(InterfaceC6693a.f26369c3, new s());
        f10323a.put(InterfaceC6693a.f26376d3, new s());
        f10323a.put(InterfaceC6693a.f26383e3, new s());
        f10323a.put(InterfaceC6693a.f26390f3, new s());
        f10323a.put(InterfaceC6693a.f26397g3, new s());
        f10323a.put(InterfaceC6693a.f26404h3, new s());
        f10323a.put(InterfaceC6693a.f26411i3, new s());
        f10323a.put(InterfaceC6693a.f26418j3, new s());
        f10323a.put(InterfaceC6693a.f26425k3, new s());
        f10323a.put(InterfaceC6693a.f26432l3, new s());
        f10323a.put(InterfaceC6693a.f26439m3, new s());
        f10323a.put(InterfaceC6693a.f26462q1, new p());
        f10323a.put(InterfaceC6693a.f26468r1, new p());
        f10323a.put(InterfaceC6693a.f26474s1, new p());
        f10323a.put(InterfaceC6693a.f26480t1, new p());
        f10323a.put(InterfaceC6693a.f26486u1, new p());
        f10323a.put(InterfaceC6693a.f26492v1, new p());
        f10323a.put(InterfaceC6693a.f26498w1, new p());
        f10323a.put(InterfaceC6693a.f26504x1, new p());
        f10323a.put(InterfaceC6693a.f26510y1, new p());
        f10323a.put(InterfaceC6693a.f26516z1, new p());
        f10323a.put(InterfaceC6693a.f26197A1, new p());
        f10323a.put(InterfaceC6693a.f26203B1, new p());
        f10323a.put(InterfaceC6693a.f26506x3, new o());
        f10323a.put(InterfaceC6693a.f26512y3, new o());
        f10323a.put(InterfaceC6693a.f26518z3, new o());
        f10323a.put(InterfaceC6693a.f26205B3, new o());
        f10323a.put(InterfaceC6693a.f26199A3, new o());
        f10323a.put(InterfaceC6693a.f26211C3, new o());
        f10323a.put(InterfaceC6693a.f26239H1, new e());
        f10323a.put(InterfaceC6693a.f26257K1, new e());
        f10323a.put(InterfaceC6776a.f26902X0, new j());
        f10323a.put(InterfaceC6776a.f26904Y0, new j());
        f10323a.put(InterfaceC6776a.f26906Z0, new j());
        f10323a.put(InterfaceC6693a.f26241H3, new j());
        f10323a.put(InterfaceC6693a.f26247I3, new j());
        f10323a.put(InterfaceC6693a.f26253J3, new j());
        f10323a.put(InterfaceC6693a.f26271M3, new n());
        f10323a.put(InterfaceC6693a.f26277N3, new n());
        f10323a.put(InterfaceC6693a.f26283O3, new n());
        f10323a.put(InterfaceC6693a.f26289P3, new n());
        f10323a.put(InterfaceC6693a.f26295Q3, new n());
        f10323a.put(InterfaceC6693a.f26301R3, new n());
        f10323a.put(InterfaceC6693a.f26313T3, new u());
        f10323a.put(InterfaceC6693a.f26319U3, new u());
        f10323a.put(InterfaceC6693a.f26325V3, new u());
        f10323a.put(InterfaceC6693a.f26331W3, new u());
        f10323a.put(InterfaceC6693a.f26337X3, new u());
        f10323a.put(InterfaceC6693a.f26343Y3, new u());
        f10323a.put(InterfaceC6776a.f26944s0, new i());
        f10323a.put(InterfaceC6776a.f26946t0, new i());
        f10323a.put(InterfaceC6776a.f26948u0, new i());
        f10323a.put(InterfaceC6776a.f26950v0, new i());
        f10323a.put(InterfaceC6776a.f26952w0, new i());
        f10323a.put(InterfaceC6776a.f26954x0, new i());
        f10323a.put(InterfaceC6693a.f26305S1, new d());
        f10323a.put(InterfaceC6693a.f26311T1, new d());
        f10323a.put(InterfaceC6693a.f26317U1, new d());
        f10323a.put(InterfaceC6693a.f26323V1, new d());
        f10323a.put(InterfaceC6693a.f26329W1, new d());
        f10323a.put(InterfaceC6693a.f26335X1, new d());
        f10323a.put(InterfaceC6693a.f26356a4, new b());
        f10323a.put(InterfaceC6693a.f26363b4, new b());
        f10323a.put(InterfaceC6693a.f26370c4, new b());
        f10323a.put(InterfaceC6693a.f26384e4, new g());
        f10323a.put(InterfaceC6693a.f26391f4, new g());
        f10323a.put(InterfaceC6693a.f26398g4, new g());
        f10323a.put(InterfaceC6693a.f26463q2, new r());
        f10323a.put(InterfaceC6693a.f26469r2, new r());
        f10323a.put(InterfaceC6693a.f26475s2, new r());
        f10323a.put(InterfaceC6693a.f26481t2, new r());
        f10323a.put(InterfaceC6693a.f26487u2, new r());
        f10323a.put(InterfaceC6693a.f26493v2, new r());
        f10323a.put(InterfaceC6776a.f26956y0, new t());
        f10323a.put(InterfaceC6776a.f26958z0, new t());
        f10323a.put(InterfaceC6776a.f26856A0, new t());
        f10323a.put(InterfaceC6776a.f26858B0, new t());
        f10323a.put(InterfaceC6776a.f26860C0, new t());
        f10323a.put(InterfaceC6776a.f26862D0, new t());
        f10323a.put(InterfaceC6776a.f26864E0, new t());
        f10323a.put(InterfaceC6776a.f26866F0, new t());
        f10323a.put(InterfaceC6776a.f26868G0, new t());
        f10323a.put(InterfaceC6776a.f26870H0, new t());
        f10323a.put(InterfaceC6776a.f26872I0, new t());
        f10323a.put(InterfaceC6776a.f26874J0, new t());
        f10323a.put(InterfaceC6776a.f26876K0, new t());
        f10323a.put(InterfaceC6776a.f26878L0, new t());
        f10323a.put(InterfaceC6776a.f26880M0, new t());
        f10323a.put(InterfaceC6776a.f26882N0, new t());
        f10323a.put(InterfaceC6776a.f26884O0, new t());
        f10323a.put(InterfaceC6776a.f26886P0, new t());
        f10323a.put(InterfaceC6776a.f26888Q0, new t());
        f10323a.put(InterfaceC6776a.f26890R0, new t());
        f10323a.put(InterfaceC6776a.f26892S0, new t());
        f10323a.put(InterfaceC6776a.f26894T0, new t());
        f10323a.put(InterfaceC6776a.f26896U0, new t());
        f10323a.put(InterfaceC6776a.f26898V0, new t());
        f10323a.put(InterfaceC6693a.f26412i4, new k());
        f10323a.put(InterfaceC6693a.f26419j4, new k());
        f10323a.put(InterfaceC6693a.f26426k4, new k());
        f10323a.put(InterfaceC6693a.f26433l4, new k());
        f10323a.put(InterfaceC6693a.f26501w4, new x());
        f10323a.put(InterfaceC6693a.f26495v4, new x());
        f10323a.put(InterfaceC6693a.f26513y4, new x());
        f10323a.put(InterfaceC6693a.f26507x4, new x());
        f10323a.put(InterfaceC6693a.f26200A4, new x());
        f10323a.put(InterfaceC6693a.f26519z4, new x());
        f10323a.put(InterfaceC6693a.f26212C4, new x());
        f10323a.put(InterfaceC6693a.f26206B4, new x());
        f10323a.put(InterfaceC6693a.f26224E4, new x());
        f10323a.put(InterfaceC6693a.f26218D4, new x());
        f10323a.put(InterfaceC6693a.f26236G4, new x());
        f10323a.put(InterfaceC6693a.f26230F4, new x());
        f10323a.put(InterfaceC6693a.f26248I4, new x());
        f10323a.put(InterfaceC6693a.f26242H4, new x());
        f10323a.put(InterfaceC6693a.f26260K4, new x());
        f10323a.put(InterfaceC6693a.f26254J4, new x());
        f10323a.put(InterfaceC6693a.f26272M4, new x());
        f10323a.put(InterfaceC6693a.f26266L4, new x());
        f10323a.put(InterfaceC6693a.f26284O4, new x());
        f10323a.put(InterfaceC6693a.f26278N4, new x());
        f10323a.put(InterfaceC6693a.f26296Q4, new x());
        f10323a.put(InterfaceC6693a.f26290P4, new x());
        f10323a.put(InterfaceC6693a.f26308S4, new x());
        f10323a.put(InterfaceC6693a.f26302R4, new x());
        f10323a.put(InterfaceC6693a.f26320U4, new x());
        f10323a.put(InterfaceC6693a.f26314T4, new x());
        f10323a.put(InterfaceC6693a.f26332W4, new x());
        f10323a.put(InterfaceC6693a.f26326V4, new x());
        f10323a.put(InterfaceC6693a.f26344Y4, new x());
        f10323a.put(InterfaceC6693a.f26338X4, new x());
        f10323a.put(InterfaceC6693a.f26357a5, new x());
        f10323a.put(InterfaceC6693a.f26350Z4, new x());
        f10323a.put(InterfaceC6693a.f26371c5, new x());
        f10323a.put(InterfaceC6693a.f26364b5, new x());
        f10323a.put(InterfaceC6693a.f26385e5, new x());
        f10323a.put(InterfaceC6693a.f26378d5, new x());
        f10323a.put(InterfaceC6693a.f26399g5, new x());
        f10323a.put(InterfaceC6693a.f26392f5, new x());
        f10323a.put(InterfaceC6693a.f26413i5, new x());
        f10323a.put(InterfaceC6693a.f26406h5, new x());
        f10323a.put(InterfaceC6693a.f26427k5, new x());
        f10323a.put(InterfaceC6693a.f26420j5, new x());
        f10323a.put(InterfaceC6693a.f26441m5, new x());
        f10323a.put(InterfaceC6693a.f26434l5, new x());
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC8834a m11251a(C7805b c7805b) {
        if (c7805b != null) {
            return m11252b(c7805b, null);
        }
        throw new IllegalArgumentException("keyInfo argument null");
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8834a m11252b(C7805b c7805b, Object obj) throws IOException {
        if (c7805b == null) {
            throw new IllegalArgumentException("keyInfo argument null");
        }
        C7804a c7804aM33936i = c7805b.m33936i();
        y yVar = (y) f10323a.get(c7804aM33936i.m33933i());
        if (yVar != null) {
            return yVar.mo11253a(c7805b, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + c7804aM33936i.m33933i());
    }
}
