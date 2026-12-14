package p287Xa;

import java.io.IOException;
import p023Ba.C0211f;
import p023Ba.C0213h;
import p023Ba.C0216k;
import p023Ba.C0217l;
import p023Ba.C0219n;
import p023Ba.C0221p;
import p023Ba.InterfaceC0212g;
import p047Da.C0497e;
import p059Ea.C0573h;
import p071Fa.C0758e;
import p083Ga.C0847d;
import p095Ha.C0895f;
import p107Ia.C1009f;
import p119Ja.C1132a;
import p119Ja.C1135d;
import p119Ja.C1143l;
import p131Ka.C1276d;
import p143La.C1440e;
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
import p299Ya.C3090t;
import p299Ya.C3096z;
import p387fa.C6600n0;
import p387fa.C6608r0;
import p424ia.InterfaceC6879a;
import p437ja.C7804a;
import p437ja.C7805b;
import p526qb.C8842c;
import p538ra.InterfaceC8896a;
import p539rb.C8898b;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: Xa.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2888d {
    /* JADX INFO: renamed from: a */
    public static C7805b m11259a(AbstractC8834a abstractC8834a) throws IOException {
        if (abstractC8834a instanceof C8898b) {
            C8898b c8898b = (C8898b) abstractC8834a;
            return new C7805b(AbstractC2889e.m11264E(c8898b.m38033c()), c8898b.m38032b());
        }
        if (abstractC8834a instanceof C2742c) {
            C2742c c2742c = (C2742c) abstractC8834a;
            return new C7805b(new C7804a(InterfaceC0212g.f809r, new C0213h(AbstractC2889e.m11277R(c2742c.m10660b()))), c2742c.m10662c());
        }
        if (abstractC8834a instanceof C1750b) {
            return new C7805b(new C7804a(InterfaceC0212g.f813v), ((C1750b) abstractC8834a).m6832b());
        }
        if (abstractC8834a instanceof C1143l) {
            return new C7805b(new C7804a(InterfaceC6879a.f27333R0), C1132a.m4259f().m4267i(1).m4262c((C1143l) abstractC8834a).m4261b());
        }
        if (abstractC8834a instanceof C1135d) {
            C1135d c1135d = (C1135d) abstractC8834a;
            return new C7805b(new C7804a(InterfaceC6879a.f27333R0), C1132a.m4259f().m4267i(c1135d.m4288c()).m4262c(c1135d.m4289d()).m4261b());
        }
        if (abstractC8834a instanceof C2408g) {
            C2408g c2408g = (C2408g) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11271L(c2408g.m9349b())), c2408g.getEncoded());
        }
        if (abstractC8834a instanceof C2793g) {
            C2793g c2793g = (C2793g) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11279T(c2793g.m10825b())), c2793g.getEncoded());
        }
        if (abstractC8834a instanceof C0573h) {
            C0573h c0573h = (C0573h) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11298q(c0573h.m2325b())), c0573h.getEncoded());
        }
        if (abstractC8834a instanceof C3096z) {
            C3096z c3096z = (C3096z) abstractC8834a;
            byte[] bArrM12077d = c3096z.m12077d();
            byte[] bArrM12078e = c3096z.m12078e();
            byte[] encoded = c3096z.getEncoded();
            return encoded.length > bArrM12077d.length + bArrM12078e.length ? new C7805b(new C7804a(InterfaceC8896a.f33276a), new C6600n0(encoded)) : new C7805b(new C7804a(InterfaceC0212g.f814w, new C0216k(c3096z.m12076c().m12048b(), AbstractC2889e.m11281V(c3096z.m11998b()))), new C0221p(bArrM12077d, bArrM12078e));
        }
        if (abstractC8834a instanceof C3090t) {
            C3090t c3090t = (C3090t) abstractC8834a;
            byte[] bArrM12031d = c3090t.m12031d();
            byte[] bArrM12032e = c3090t.m12032e();
            byte[] encoded2 = c3090t.getEncoded();
            return encoded2.length > bArrM12031d.length + bArrM12032e.length ? new C7805b(new C7804a(InterfaceC8896a.f33277b), new C6600n0(encoded2)) : new C7805b(new C7804a(InterfaceC0212g.f762F, new C0217l(c3090t.m12030c().m12002a(), c3090t.m12030c().m12003b(), AbstractC2889e.m11281V(c3090t.m11999b()))), new C0219n(c3090t.m12031d(), c3090t.m12032e()));
        }
        if (abstractC8834a instanceof C8842c) {
            C8842c c8842c = (C8842c) abstractC8834a;
            return new C7805b(new C7804a(InterfaceC0212g.f805n), new C0211f(c8842c.m37764d(), c8842c.m37765e(), c8842c.m37763c(), AbstractC2889e.m11290i(c8842c.m37757b())));
        }
        if (abstractC8834a instanceof C0895f) {
            C0895f c0895f = (C0895f) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11288g(c0895f.m3430b())), new C6600n0(c0895f.getEncoded()));
        }
        if (abstractC8834a instanceof C2351f) {
            C2351f c2351f = (C2351f) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11269J(c2351f.m9209b())), new C6608r0(new C6600n0(c2351f.getEncoded())));
        }
        if (abstractC8834a instanceof C2104d) {
            C2104d c2104d = (C2104d) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11262C(c2104d.m8119b())), new C6600n0(c2104d.getEncoded()));
        }
        if (abstractC8834a instanceof C1892d) {
            C1892d c1892d = (C1892d) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11304w(c1892d.m7354b())), c1892d.getEncoded());
        }
        if (abstractC8834a instanceof C0847d) {
            C0847d c0847d = (C0847d) abstractC8834a;
            byte[] bArrM3290c = c0847d.m3290c();
            C7804a c7804a = new C7804a(AbstractC2889e.m11286e(c0847d.m3283b()));
            byte[] bArr = new byte[bArrM3290c.length + 1];
            bArr[0] = (byte) c0847d.m3283b().m3284a();
            System.arraycopy(bArrM3290c, 0, bArr, 1, bArrM3290c.length);
            return new C7805b(c7804a, bArr);
        }
        if (abstractC8834a instanceof C1577g) {
            C1577g c1577g = (C1577g) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11302u(c1577g.m5925b())), c1577g.getEncoded());
        }
        if (abstractC8834a instanceof C2042d) {
            C2042d c2042d = (C2042d) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11306y(c2042d.m7854b())), new C6600n0(c2042d.getEncoded()));
        }
        if (abstractC8834a instanceof C2046h) {
            C2046h c2046h = (C2046h) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11275P(c2046h.m7860b())), new C6600n0(c2046h.getEncoded()));
        }
        if (abstractC8834a instanceof C0758e) {
            C0758e c0758e = (C0758e) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11284c(c0758e.m2991b())), c0758e.getEncoded());
        }
        if (abstractC8834a instanceof C1440e) {
            C1440e c1440e = (C1440e) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11300s(c1440e.m5308b())), c1440e.getEncoded());
        }
        if (abstractC8834a instanceof C0497e) {
            C0497e c0497e = (C0497e) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11282a(c0497e.m2000b())), c0497e.getEncoded());
        }
        if (abstractC8834a instanceof C1009f) {
            C1009f c1009f = (C1009f) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11293l(c1009f.m3862b())), c1009f.getEncoded());
        }
        if (abstractC8834a instanceof C2233h) {
            C2233h c2233h = (C2233h) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11266G(c2233h.m8564b())), new C6600n0(c2233h.getEncoded()));
        }
        if (abstractC8834a instanceof C1276d) {
            C1276d c1276d = (C1276d) abstractC8834a;
            return new C7805b(new C7804a(AbstractC2889e.m11296o(c1276d.m4787b())), new C6600n0(c1276d.getEncoded()));
        }
        if (!(abstractC8834a instanceof C2614c)) {
            throw new IOException("key parameters not recognized");
        }
        C2614c c2614c = (C2614c) abstractC8834a;
        return new C7805b(new C7804a(AbstractC2889e.m11273N(c2614c.m10144b())), new C6600n0(c2614c.getEncoded()));
    }
}
