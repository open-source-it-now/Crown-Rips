package p287Xa;

import ga.InterfaceC6693a;
import java.io.IOException;
import p023Ba.C0206a;
import p023Ba.C0208c;
import p023Ba.C0210e;
import p023Ba.C0213h;
import p023Ba.C0214i;
import p023Ba.C0215j;
import p023Ba.C0216k;
import p023Ba.C0217l;
import p023Ba.C0218m;
import p023Ba.C0220o;
import p023Ba.InterfaceC0212g;
import p047Da.C0495c;
import p047Da.C0496d;
import p059Ea.C0572g;
import p071Fa.C0756c;
import p071Fa.C0757d;
import p083Ga.C0846c;
import p095Ha.C0894e;
import p107Ia.C1008e;
import p119Ja.C1134c;
import p131Ka.C1275c;
import p143La.C1438c;
import p143La.C1439d;
import p143La.C1440e;
import p155Ma.C1575e;
import p155Ma.C1576f;
import p155Ma.C1577g;
import p167Na.C1749a;
import p179Oa.C1891c;
import p191Pa.C2041c;
import p191Pa.C2045g;
import p203Qa.C2103c;
import p215Ra.C2232g;
import p227Sa.C2350e;
import p239Ta.C2406e;
import p239Ta.C2407f;
import p251Ua.C2613b;
import p263Va.C2741b;
import p275Wa.C2791e;
import p275Wa.C2792f;
import p299Ya.AbstractC3070A;
import p299Ya.C3071a;
import p299Ya.C3072b;
import p299Ya.C3088r;
import p299Ya.C3089s;
import p299Ya.C3094x;
import p299Ya.C3095y;
import p387fa.AbstractC6533B;
import p387fa.AbstractC6575b;
import p387fa.AbstractC6613u;
import p387fa.AbstractC6621y;
import p387fa.C6600n0;
import p387fa.C6601o;
import p387fa.C6611t;
import p387fa.InterfaceC6581e;
import p411ha.InterfaceC6776a;
import p424ia.C6880b;
import p424ia.InterfaceC6879a;
import p437ja.C7804a;
import p526qb.C8841b;
import p539rb.C8897a;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9176g;
import qa.AbstractC8834a;

/* JADX INFO: renamed from: Xa.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2885a {
    /* JADX INFO: renamed from: a */
    private static short[] m11243a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            sArr[i10] = AbstractC9176g.m39400g(bArr, i10 * 2);
        }
        return sArr;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC8834a m11244b(C6880b c6880b) throws IOException {
        if (c6880b == null) {
            throw new IllegalArgumentException("keyInfo array null");
        }
        C7804a c7804aM30141m = c6880b.m30141m();
        C6611t c6611tM33933i = c7804aM30141m.m33933i();
        if (c6611tM33933i.m28987G(InterfaceC0212g.f779W)) {
            return new C8897a(AbstractC2889e.m11265F(c7804aM30141m), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m29013r(InterfaceC0212g.f809r)) {
            return new C2741b(AbstractC6613u.m28991y(c6880b.m30143r()).m28992z(), AbstractC2889e.m11278S(C0213h.m838i(c7804aM30141m.m33934l())));
        }
        if (c6611tM33933i.m29013r(InterfaceC0212g.f813v)) {
            return new C1749a(m11243a(AbstractC6613u.m28991y(c6880b.m30143r()).m28992z()));
        }
        if (c6611tM33933i.m29013r(InterfaceC6879a.f27333R0)) {
            byte[] bArrM28992z = m11245c(c6880b.m30140l(), 64).m28992z();
            AbstractC6575b abstractC6575bM30142n = c6880b.m30142n();
            if (abstractC6575bM30142n != null) {
                return C1134c.m4278d(AbstractC9170a.m39379m(bArrM28992z, 4, bArrM28992z.length), abstractC6575bM30142n.m28911A());
            }
            return C1134c.m4277c(AbstractC9170a.m39379m(bArrM28992z, 4, bArrM28992z.length));
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26352a0) || c6611tM33933i.m28987G(InterfaceC6693a.f26262L0)) {
            C2791e c2791eM11280U = AbstractC2889e.m11280U(c6611tM33933i);
            InterfaceC6581e interfaceC6581eM30143r = c6880b.m30143r();
            if (!(interfaceC6581eM30143r instanceof AbstractC6533B)) {
                return new C2792f(c2791eM11280U, AbstractC6613u.m28991y(interfaceC6581eM30143r).m28992z());
            }
            C0214i c0214iM840i = C0214i.m840i(interfaceC6581eM30143r);
            C0215j c0215jM841k = c0214iM840i.m841k();
            return new C2792f(c2791eM11280U, c0214iM840i.m843m(), c0214iM840i.m842l(), c0215jM841k.m846l(), c0215jM841k.m845k());
        }
        if (AbstractC2889e.f10340Q.containsKey(c6611tM33933i)) {
            C2406e c2406eM11272M = AbstractC2889e.m11272M(c6611tM33933i);
            return new C2407f(c2406eM11272M, m11245c(c6880b.m30140l(), c2406eM11272M.m9350a() * 4).m28992z());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26450o1)) {
            return new C2103c(AbstractC2889e.m11263D(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26210C2)) {
            C0206a c0206aM810n = C0206a.m810n(c6880b.m30143r());
            return new C0572g(AbstractC2889e.m11299r(c6611tM33933i), c0206aM810n.m814l(), c0206aM810n.m813k(), c0206aM810n.m815m(), c0206aM810n.m812i(), c0206aM810n.m816q());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26276N2)) {
            return new C0894e(AbstractC2889e.m11289h(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26318U2)) {
            return new C2350e(AbstractC2889e.m11270K(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26500w3)) {
            return new C1891c(AbstractC2889e.m11305x(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m29013r(InterfaceC6776a.f26902X0) || c6611tM33933i.m29013r(InterfaceC6776a.f26904Y0) || c6611tM33933i.m29013r(InterfaceC6776a.f26906Z0)) {
            AbstractC6621y abstractC6621yM11246d = m11246d(c6880b.m30140l(), 64);
            C1575e c1575eM11303v = AbstractC2889e.m11303v(c6611tM33933i);
            C1577g c1577gM11257b = c6880b.m30142n() != null ? AbstractC2887c.j.m11257b(c1575eM11303v, c6880b.m30142n()) : null;
            if (abstractC6621yM11246d instanceof AbstractC6613u) {
                return new C1576f(c1575eM11303v, ((AbstractC6613u) abstractC6621yM11246d).m28992z(), c1577gM11257b);
            }
            if (!(abstractC6621yM11246d instanceof AbstractC6533B)) {
                throw new IllegalArgumentException("invalid " + c1575eM11303v.m5927b() + " private key");
            }
            AbstractC6533B abstractC6533B = (AbstractC6533B) abstractC6621yM11246d;
            byte[] bArrM28992z2 = AbstractC6613u.m28991y(abstractC6533B.mo28825z(0)).m28992z();
            byte[] bArrM28992z3 = AbstractC6613u.m28991y(abstractC6533B.mo28825z(1)).m28992z();
            C1576f c1576f = new C1576f(c1575eM11303v, bArrM28992z2, c1577gM11257b);
            if (AbstractC9170a.m39377k(c1576f.getEncoded(), bArrM28992z3)) {
                return c1576f;
            }
            throw new IllegalArgumentException("inconsistent " + c1575eM11303v.m5927b() + " private key");
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26265L3)) {
            AbstractC6533B abstractC6533BM28814y = AbstractC6533B.m28814y(c6880b.m30143r());
            return new C2041c(AbstractC2889e.m11307z(c6611tM33933i), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(0)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(1)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(2)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y.mo28825z(3)).m28992z());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26307S3)) {
            AbstractC6533B abstractC6533BM28814y2 = AbstractC6533B.m28814y(c6880b.m30143r());
            return new C2045g(AbstractC2889e.m11276Q(c6611tM33933i), AbstractC6613u.m28991y(abstractC6533BM28814y2.mo28825z(0)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y2.mo28825z(1)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y2.mo28825z(2)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y2.mo28825z(3)).m28992z(), AbstractC6613u.m28991y(abstractC6533BM28814y2.mo28825z(4)).m28992z());
        }
        if (AbstractC2889e.f10338O.containsKey(c6611tM33933i)) {
            AbstractC6621y abstractC6621yM11246d2 = m11246d(c6880b.m30140l(), 32);
            C1438c c1438cM11301t = AbstractC2889e.m11301t(c6611tM33933i);
            C1440e c1440eM11256b = c6880b.m30142n() != null ? AbstractC2887c.i.m11256b(c1438cM11301t, c6880b.m30142n()) : null;
            if (abstractC6621yM11246d2 instanceof AbstractC6613u) {
                return new C1439d(c1438cM11301t, ((AbstractC6613u) abstractC6621yM11246d2).m28992z(), c1440eM11256b);
            }
            if (!(abstractC6621yM11246d2 instanceof AbstractC6533B)) {
                throw new IllegalArgumentException("invalid " + c1438cM11301t.m5310b() + " private key");
            }
            AbstractC6533B abstractC6533B2 = (AbstractC6533B) abstractC6621yM11246d2;
            byte[] bArrM28992z4 = AbstractC6613u.m28991y(abstractC6533B2.mo28825z(0)).m28992z();
            byte[] bArrM28992z5 = AbstractC6613u.m28991y(abstractC6533B2.mo28825z(1)).m28992z();
            C1439d c1439d = new C1439d(c1438cM11301t, bArrM28992z4, c1440eM11256b);
            if (AbstractC9170a.m39377k(c1439d.getEncoded(), bArrM28992z5)) {
                return c1439d;
            }
            throw new IllegalArgumentException("inconsistent " + c1438cM11301t.m5310b() + " private key");
        }
        if (c6611tM33933i.m29013r(InterfaceC6693a.f26305S1) || c6611tM33933i.m29013r(InterfaceC6693a.f26311T1) || c6611tM33933i.m29013r(InterfaceC6693a.f26317U1)) {
            InterfaceC6581e interfaceC6581eM30143r2 = c6880b.m30143r();
            C0756c c0756cM11285d = AbstractC2889e.m11285d(c6611tM33933i);
            if (!(interfaceC6581eM30143r2 instanceof AbstractC6533B)) {
                if (!(interfaceC6581eM30143r2 instanceof C6600n0)) {
                    throw new IOException("not supported");
                }
                byte[] bArrM28992z6 = AbstractC6613u.m28991y(interfaceC6581eM30143r2).m28992z();
                return c6880b.m30142n() != null ? new C0757d(c0756cM11285d, bArrM28992z6, AbstractC2887c.d.m11254b(c0756cM11285d, c6880b.m30142n())) : new C0757d(c0756cM11285d, bArrM28992z6, null);
            }
            AbstractC6533B abstractC6533BM28814y3 = AbstractC6533B.m28814y(interfaceC6581eM30143r2);
            int iM28966D = C6601o.m28964y(abstractC6533BM28814y3.mo28825z(0)).m28966D();
            if (iM28966D == 0) {
                if (c6880b.m30142n() != null) {
                    return new C0757d(c0756cM11285d, AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(1)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(2)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(3)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(4)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(5)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(6)).m28911A(), AbstractC2887c.d.m11254b(c0756cM11285d, c6880b.m30142n()).m2996d());
                }
                return new C0757d(c0756cM11285d, AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(1)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(2)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(3)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(4)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(5)).m28911A(), AbstractC6575b.m28910z(abstractC6533BM28814y3.mo28825z(6)).m28911A(), null);
            }
            throw new IOException("unknown private key version: " + iM28966D);
        }
        if (c6611tM33933i.m29013r(InterfaceC6693a.f26239H1) || c6611tM33933i.m29013r(InterfaceC6693a.f26257K1)) {
            C0208c c0208cM819l = C0208c.m819l(c6880b.m30143r());
            return new C0846c(AbstractC2889e.m11287f(c6611tM33933i), c0208cM819l.m823n(), c0208cM819l.m821k(), c0208cM819l.m820i(), c0208cM819l.m822m().m825i());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26349Z3)) {
            byte[] bArrM28992z7 = AbstractC6613u.m28991y(c6880b.m30143r()).m28992z();
            C0495c c0495cM11283b = AbstractC2889e.m11283b(c6611tM33933i);
            return new C0496d(c0495cM11283b, AbstractC9170a.m39379m(bArrM28992z7, 0, c0495cM11283b.m2002b()), AbstractC9170a.m39379m(bArrM28992z7, c0495cM11283b.m2002b(), c0495cM11283b.m2002b() * 2), AbstractC9170a.m39379m(bArrM28992z7, c0495cM11283b.m2002b() * 2, bArrM28992z7.length));
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26377d4)) {
            return new C1008e(AbstractC2889e.m11294m(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m28987G(InterfaceC6693a.f26457p2)) {
            return new C2232g(AbstractC2889e.m11267H(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
        }
        if (c6611tM33933i.m29013r(InterfaceC0212g.f814w)) {
            C0216k c0216kM847k = C0216k.m847k(c7804aM30141m.m33934l());
            C6611t c6611tM33933i2 = c0216kM847k.m849l().m33933i();
            C0220o c0220oM863l = C0220o.m863l(c6880b.m30143r());
            try {
                C3095y.b bVarM12073o = new C3095y.b(new C3094x(c0216kM847k.m848i(), AbstractC2889e.m11291j(c6611tM33933i2))).m12070l(c0220oM863l.m865k()).m12075q(c0220oM863l.m870s()).m12074p(c0220oM863l.m869r()).m12072n(c0220oM863l.m867n()).m12073o(c0220oM863l.m868q());
                if (c0220oM863l.m871t() != 0) {
                    bVarM12073o.m12071m(c0220oM863l.m866m());
                }
                if (c0220oM863l.m864i() != null) {
                    bVarM12073o.m12069k(((C3071a) AbstractC3070A.m11894f(c0220oM863l.m864i(), C3071a.class)).m11913h(c6611tM33933i2));
                }
                return bVarM12073o.m12068j();
            } catch (ClassNotFoundException e10) {
                throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
            }
        }
        if (!c6611tM33933i.m29013r(InterfaceC0212g.f762F)) {
            if (c6611tM33933i.m29013r(InterfaceC0212g.f805n)) {
                C0210e c0210eM826m = C0210e.m826m(c6880b.m30143r());
                return new C8841b(c0210eM826m.m831q(), c0210eM826m.m830n(), c0210eM826m.m828k(), c0210eM826m.m829l(), c0210eM826m.m832r(), AbstractC2889e.m11292k(c0210eM826m.m827i().m33933i()));
            }
            if (c6611tM33933i.m28987G(InterfaceC6693a.f26405h4)) {
                return new C1275c(AbstractC2889e.m11297p(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
            }
            if (c6611tM33933i.m28987G(InterfaceC6693a.f26489u4)) {
                return new C2613b(AbstractC2889e.m11274O(c6611tM33933i), AbstractC6613u.m28991y(c6880b.m30143r()).m28992z());
            }
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        C0217l c0217lM850k = C0217l.m850k(c7804aM30141m.m33934l());
        C6611t c6611tM33933i3 = c0217lM850k.m853m().m33933i();
        try {
            C0218m c0218mM854l = C0218m.m854l(c6880b.m30143r());
            C3089s.b bVarM12027p = new C3089s.b(new C3088r(c0217lM850k.m851i(), c0217lM850k.m852l(), AbstractC2889e.m11291j(c6611tM33933i3))).m12024m(c0218mM854l.m856k()).m12029r(c0218mM854l.m861s()).m12028q(c0218mM854l.m860r()).m12026o(c0218mM854l.m858n()).m12027p(c0218mM854l.m859q());
            if (c0218mM854l.m862t() != 0) {
                bVarM12027p.m12025n(c0218mM854l.m857m());
            }
            if (c0218mM854l.m855i() != null) {
                bVarM12027p.m12023l(((C3072b) AbstractC3070A.m11894f(c0218mM854l.m855i(), C3072b.class)).m11919f(c6611tM33933i3));
            }
            return bVarM12027p.m12022k();
        } catch (ClassNotFoundException e11) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC6613u m11245c(AbstractC6613u abstractC6613u, int i10) {
        AbstractC6613u abstractC6613uM11261B;
        byte[] bArrM28992z = abstractC6613u.m28992z();
        return (bArrM28992z.length == i10 || (abstractC6613uM11261B = AbstractC2889e.m11261B(bArrM28992z)) == null) ? abstractC6613u : AbstractC6613u.m28991y(abstractC6613uM11261B);
    }

    /* JADX INFO: renamed from: d */
    private static AbstractC6621y m11246d(AbstractC6613u abstractC6613u, int i10) {
        byte[] bArrM28992z = abstractC6613u.m28992z();
        if (bArrM28992z.length == i10) {
            return abstractC6613u;
        }
        AbstractC6621y abstractC6621yM11260A = AbstractC2889e.m11260A(bArrM28992z);
        if (abstractC6621yM11260A instanceof AbstractC6613u) {
            return AbstractC6613u.m28991y(abstractC6621yM11260A);
        }
        return abstractC6621yM11260A instanceof AbstractC6533B ? AbstractC6533B.m28814y(abstractC6621yM11260A) : abstractC6613u;
    }
}
