package p287Xa;

import java.io.IOException;
import p023Ba.C0206a;
import p023Ba.C0207b;
import p023Ba.C0208c;
import p023Ba.C0209d;
import p023Ba.C0210e;
import p023Ba.C0213h;
import p023Ba.C0216k;
import p023Ba.C0217l;
import p023Ba.C0218m;
import p023Ba.C0220o;
import p023Ba.InterfaceC0212g;
import p047Da.C0496d;
import p059Ea.C0572g;
import p071Fa.C0757d;
import p083Ga.C0846c;
import p095Ha.C0894e;
import p107Ia.C1008e;
import p119Ja.C1132a;
import p119Ja.C1134c;
import p119Ja.C1142k;
import p131Ka.C1275c;
import p143La.C1439d;
import p155Ma.C1576f;
import p167Na.C1749a;
import p179Oa.C1891c;
import p191Pa.C2041c;
import p191Pa.C2045g;
import p203Qa.C2103c;
import p215Ra.C2232g;
import p227Sa.C2350e;
import p239Ta.C2407f;
import p251Ua.C2613b;
import p263Va.C2741b;
import p275Wa.C2792f;
import p299Ya.AbstractC3070A;
import p299Ya.C3071a;
import p299Ya.C3072b;
import p299Ya.C3089s;
import p299Ya.C3095y;
import p387fa.AbstractC6533B;
import p387fa.AbstractC6535C;
import p387fa.C6583f;
import p387fa.C6600n0;
import p387fa.C6608r0;
import p387fa.C6614u0;
import p424ia.C6880b;
import p424ia.InterfaceC6879a;
import p437ja.C7804a;
import p526qb.C8841b;
import p539rb.C8897a;
import p575ub.AbstractC9176g;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: Xa.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2886b {
    /* JADX INFO: renamed from: a */
    public static C6880b m11247a(AbstractC8834a abstractC8834a, AbstractC6535C abstractC6535C) throws IOException {
        if (abstractC8834a instanceof C8897a) {
            C8897a c8897a = (C8897a) abstractC8834a;
            return new C6880b(AbstractC2889e.m11264E(c8897a.m38031c()), new C6600n0(c8897a.m38030b()), abstractC6535C);
        }
        if (abstractC8834a instanceof C2741b) {
            C2741b c2741b = (C2741b) abstractC8834a;
            return new C6880b(new C7804a(InterfaceC0212g.f809r, new C0213h(AbstractC2889e.m11277R(c2741b.m10660b()))), new C6600n0(c2741b.m10661c()));
        }
        if (abstractC8834a instanceof C1749a) {
            C7804a c7804a = new C7804a(InterfaceC0212g.f813v);
            short[] sArrM6831b = ((C1749a) abstractC8834a).m6831b();
            byte[] bArr = new byte[sArrM6831b.length * 2];
            for (int i10 = 0; i10 != sArrM6831b.length; i10++) {
                AbstractC9176g.m39405l(sArrM6831b[i10], bArr, i10 * 2);
            }
            return new C6880b(c7804a, new C6600n0(bArr));
        }
        if (abstractC8834a instanceof C1142k) {
            C1142k c1142k = (C1142k) abstractC8834a;
            return new C6880b(new C7804a(InterfaceC6879a.f27333R0), new C6600n0(C1132a.m4259f().m4267i(1).m4262c(c1142k).m4261b()), abstractC6535C, C1132a.m4259f().m4267i(1).m4262c(c1142k.m4323m()).m4261b());
        }
        if (abstractC8834a instanceof C1134c) {
            C1134c c1134c = (C1134c) abstractC8834a;
            return new C6880b(new C7804a(InterfaceC6879a.f27333R0), new C6600n0(C1132a.m4259f().m4267i(c1134c.m4282f()).m4262c(c1134c).m4261b()), abstractC6535C, C1132a.m4259f().m4267i(c1134c.m4282f()).m4262c(c1134c.m4283g().m4289d()).m4261b());
        }
        if (abstractC8834a instanceof C2792f) {
            C2792f c2792f = (C2792f) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11279T(c2792f.m10825b())), new C6600n0(c2792f.getEncoded()), abstractC6535C, c2792f.m10829c());
        }
        if (abstractC8834a instanceof C2407f) {
            C2407f c2407f = (C2407f) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11271L(c2407f.m9349b())), c2407f.getEncoded(), abstractC6535C);
        }
        if (abstractC8834a instanceof C2103c) {
            C2103c c2103c = (C2103c) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11262C(c2103c.m8119b())), new C6600n0(c2103c.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C0572g) {
            C0572g c0572g = (C0572g) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11298q(c0572g.m2325b())), new C0206a(0, c0572g.m2331e(), c0572g.m2330d(), c0572g.m2332f(), c0572g.m2329c(), c0572g.m2333g(), new C0207b(c0572g.m2334h())), abstractC6535C);
        }
        if (abstractC8834a instanceof C3095y) {
            C3095y c3095y = (C3095y) abstractC8834a;
            return new C6880b(new C7804a(InterfaceC0212g.f814w, new C0216k(c3095y.m12057c().m12048b(), AbstractC2889e.m11281V(c3095y.m11998b()))), m11249c(c3095y), abstractC6535C);
        }
        if (abstractC8834a instanceof C3089s) {
            C3089s c3089s = (C3089s) abstractC8834a;
            return new C6880b(new C7804a(InterfaceC0212g.f762F, new C0217l(c3089s.m12010c().m12002a(), c3089s.m12010c().m12003b(), AbstractC2889e.m11281V(c3089s.m11999b()))), m11250d(c3089s), abstractC6535C);
        }
        if (abstractC8834a instanceof C8841b) {
            C8841b c8841b = (C8841b) abstractC8834a;
            return new C6880b(new C7804a(InterfaceC0212g.f805n), new C0210e(c8841b.m37761f(), c8841b.m37760e(), c8841b.m37758c(), c8841b.m37759d(), c8841b.m37762g(), AbstractC2889e.m11290i(c8841b.m37757b())));
        }
        if (abstractC8834a instanceof C0894e) {
            C0894e c0894e = (C0894e) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11288g(c0894e.m3430b())), new C6600n0(c0894e.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C2350e) {
            C2350e c2350e = (C2350e) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11269J(c2350e.m9209b())), new C6600n0(c2350e.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C1891c) {
            C1891c c1891c = (C1891c) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11304w(c1891c.m7354b())), new C6600n0(c1891c.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C0846c) {
            C0846c c0846c = (C0846c) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11286e(c0846c.m3283b())), new C0208c(0, c0846c.m3289f(), c0846c.m3286c(), c0846c.m3288e(), new C0209d(c0846c.m3287d())), abstractC6535C);
        }
        if (abstractC8834a instanceof C1576f) {
            C1576f c1576f = (C1576f) abstractC8834a;
            C7804a c7804a2 = new C7804a(AbstractC2889e.m11302u(c1576f.m5925b()));
            if (c1576f.m5928c() == 1) {
                return new C6880b(c7804a2, new C6614u0(false, 0, new C6600n0(c1576f.m5931f())), abstractC6535C);
            }
            return c1576f.m5928c() == 2 ? new C6880b(c7804a2, new C6600n0(c1576f.getEncoded()), abstractC6535C) : new C6880b(c7804a2, m11248b(c1576f.m5931f(), c1576f.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C2041c) {
            C2041c c2041c = (C2041c) abstractC8834a;
            C6583f c6583f = new C6583f();
            c6583f.m28921a(new C6600n0(c2041c.m7856c()));
            c6583f.m28921a(new C6600n0(c2041c.m7858e()));
            c6583f.m28921a(new C6600n0(c2041c.m7859f()));
            c6583f.m28921a(new C6600n0(c2041c.m7857d()));
            return new C6880b(new C7804a(AbstractC2889e.m11306y(c2041c.m7854b())), new C6608r0(c6583f), abstractC6535C);
        }
        if (abstractC8834a instanceof C2045g) {
            C2045g c2045g = (C2045g) abstractC8834a;
            C6583f c6583f2 = new C6583f();
            c6583f2.m28921a(new C6600n0(c2045g.m7861c()));
            c6583f2.m28921a(new C6600n0(c2045g.m7862d()));
            c6583f2.m28921a(new C6600n0(c2045g.m7864f()));
            c6583f2.m28921a(new C6600n0(c2045g.m7865g()));
            c6583f2.m28921a(new C6600n0(c2045g.m7863e()));
            return new C6880b(new C7804a(AbstractC2889e.m11275P(c2045g.m7860b())), new C6608r0(c6583f2), abstractC6535C);
        }
        if (abstractC8834a instanceof C1439d) {
            C1439d c1439d = (C1439d) abstractC8834a;
            C7804a c7804a3 = new C7804a(AbstractC2889e.m11300s(c1439d.m5308b()));
            if (c1439d.m5311c() == 1) {
                return new C6880b(c7804a3, new C6614u0(false, 0, new C6600n0(c1439d.m5312d())), abstractC6535C);
            }
            return c1439d.m5311c() == 2 ? new C6880b(c7804a3, new C6600n0(c1439d.getEncoded()), abstractC6535C) : new C6880b(c7804a3, m11248b(c1439d.m5312d(), c1439d.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C0757d) {
            C0757d c0757d = (C0757d) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11284c(c0757d.m2991b())), new C6600n0(c0757d.getEncoded()), abstractC6535C, c0757d.m2994c().getEncoded());
        }
        if (abstractC8834a instanceof C0496d) {
            C0496d c0496d = (C0496d) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11282a(c0496d.m2000b())), new C6600n0(c0496d.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C1008e) {
            C1008e c1008e = (C1008e) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11293l(c1008e.m3862b())), new C6600n0(c1008e.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C2232g) {
            C2232g c2232g = (C2232g) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11266G(c2232g.m8564b())), new C6600n0(c2232g.getEncoded()), abstractC6535C);
        }
        if (abstractC8834a instanceof C1275c) {
            C1275c c1275c = (C1275c) abstractC8834a;
            return new C6880b(new C7804a(AbstractC2889e.m11296o(c1275c.m4787b())), new C6600n0(c1275c.getEncoded()), abstractC6535C);
        }
        if (!(abstractC8834a instanceof C2613b)) {
            throw new IOException("key parameters not recognized");
        }
        C2613b c2613b = (C2613b) abstractC8834a;
        return new C6880b(new C7804a(AbstractC2889e.m11273N(c2613b.m10143b())), new C6600n0(c2613b.getEncoded()), abstractC6535C);
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC6533B m11248b(byte[] bArr, byte[] bArr2) {
        C6583f c6583f = new C6583f(2);
        c6583f.m28921a(new C6600n0(bArr));
        c6583f.m28921a(new C6600n0(bArr2));
        return new C6608r0(c6583f);
    }

    /* JADX INFO: renamed from: c */
    private static C0220o m11249c(C3095y c3095y) throws IOException {
        byte[] encoded = c3095y.getEncoded();
        int iM12054h = c3095y.m12057c().m12054h();
        int iM12048b = c3095y.m12057c().m12048b();
        int iM11889a = (int) AbstractC3070A.m11889a(encoded, 0, 4);
        if (!AbstractC3070A.m11900l(iM12048b, iM11889a)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrM11895g = AbstractC3070A.m11895g(encoded, 4, iM12054h);
        int i10 = 4 + iM12054h;
        byte[] bArrM11895g2 = AbstractC3070A.m11895g(encoded, i10, iM12054h);
        int i11 = i10 + iM12054h;
        byte[] bArrM11895g3 = AbstractC3070A.m11895g(encoded, i11, iM12054h);
        int i12 = i11 + iM12054h;
        byte[] bArrM11895g4 = AbstractC3070A.m11895g(encoded, i12, iM12054h);
        int i13 = i12 + iM12054h;
        byte[] bArrM11895g5 = AbstractC3070A.m11895g(encoded, i13, encoded.length - i13);
        try {
            C3071a c3071a = (C3071a) AbstractC3070A.m11894f(bArrM11895g5, C3071a.class);
            return c3071a.m11911c() != (1 << iM12048b) - 1 ? new C0220o(iM11889a, bArrM11895g, bArrM11895g2, bArrM11895g3, bArrM11895g4, bArrM11895g5, c3071a.m11911c()) : new C0220o(iM11889a, bArrM11895g, bArrM11895g2, bArrM11895g3, bArrM11895g4, bArrM11895g5);
        } catch (ClassNotFoundException e10) {
            throw new IOException("cannot parse BDS: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    private static C0218m m11250d(C3089s c3089s) throws IOException {
        byte[] encoded = c3089s.getEncoded();
        int iM12007f = c3089s.m12010c().m12007f();
        int iM12002a = c3089s.m12010c().m12002a();
        int i10 = (iM12002a + 7) / 8;
        long jM11889a = (int) AbstractC3070A.m11889a(encoded, 0, i10);
        if (!AbstractC3070A.m11900l(iM12002a, jM11889a)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrM11895g = AbstractC3070A.m11895g(encoded, i10, iM12007f);
        int i11 = i10 + iM12007f;
        byte[] bArrM11895g2 = AbstractC3070A.m11895g(encoded, i11, iM12007f);
        int i12 = i11 + iM12007f;
        byte[] bArrM11895g3 = AbstractC3070A.m11895g(encoded, i12, iM12007f);
        int i13 = i12 + iM12007f;
        byte[] bArrM11895g4 = AbstractC3070A.m11895g(encoded, i13, iM12007f);
        int i14 = i13 + iM12007f;
        byte[] bArrM11895g5 = AbstractC3070A.m11895g(encoded, i14, encoded.length - i14);
        try {
            C3072b c3072b = (C3072b) AbstractC3070A.m11894f(bArrM11895g5, C3072b.class);
            return c3072b.m11915b() != (1 << iM12002a) - 1 ? new C0218m(jM11889a, bArrM11895g, bArrM11895g2, bArrM11895g3, bArrM11895g4, bArrM11895g5, c3072b.m11915b()) : new C0218m(jM11889a, bArrM11895g, bArrM11895g2, bArrM11895g3, bArrM11895g4, bArrM11895g5);
        } catch (ClassNotFoundException e10) {
            throw new IOException("cannot parse BDSStateMap: " + e10.getMessage());
        }
    }
}
