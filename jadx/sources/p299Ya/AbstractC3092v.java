package p299Ya;

/* JADX INFO: renamed from: Ya.v */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3092v {
    /* JADX INFO: renamed from: a */
    static C3091u m12044a(C3081k c3081k, C3084n c3084n, C3079i c3079i) {
        double d10;
        if (c3084n == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (c3079i == null) {
            throw new NullPointerException("address == null");
        }
        int iM11983a = c3081k.m11976d().m11983a();
        byte[][] bArrM11987a = c3084n.m11987a();
        C3091u[] c3091uArr = new C3091u[bArrM11987a.length];
        for (int i10 = 0; i10 < bArrM11987a.length; i10++) {
            c3091uArr[i10] = new C3091u(0, bArrM11987a[i10]);
        }
        AbstractC3085o.a aVarM11995f = ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i.m11989b())).m11997h(c3079i.m11990c())).m11959n(c3079i.m11951e()).m11960o(0).m11961p(c3079i.m11953g()).m11995f(c3079i.m11988a());
        while (true) {
            C3079i c3079i2 = (C3079i) ((C3079i.b) aVarM11995f).m11957l();
            if (iM11983a <= 1) {
                return c3091uArr[0];
            }
            int i11 = 0;
            while (true) {
                d10 = iM11983a / 2;
                if (i11 >= ((int) Math.floor(d10))) {
                    break;
                }
                c3079i2 = (C3079i) ((C3079i.b) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i2.m11989b())).m11997h(c3079i2.m11990c())).m11959n(c3079i2.m11951e()).m11960o(c3079i2.m11952f()).m11961p(i11).m11995f(c3079i2.m11988a())).m11957l();
                int i12 = i11 * 2;
                c3091uArr[i11] = m12045b(c3081k, c3091uArr[i12], c3091uArr[i12 + 1], c3079i2);
                i11++;
            }
            if (iM11983a % 2 == 1) {
                c3091uArr[(int) Math.floor(d10)] = c3091uArr[iM11983a - 1];
            }
            iM11983a = (int) Math.ceil(((double) iM11983a) / 2.0d);
            aVarM11995f = ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i2.m11989b())).m11997h(c3079i2.m11990c())).m11959n(c3079i2.m11951e()).m11960o(c3079i2.m11952f() + 1).m11961p(c3079i2.m11953g()).m11995f(c3079i2.m11988a());
        }
    }

    /* JADX INFO: renamed from: b */
    static C3091u m12045b(C3081k c3081k, C3091u c3091u, C3091u c3091u2, AbstractC3085o abstractC3085o) {
        if (c3091u == null) {
            throw new NullPointerException("left == null");
        }
        if (c3091u2 == null) {
            throw new NullPointerException("right == null");
        }
        if (c3091u.m12042a() != c3091u2.m12042a()) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        if (abstractC3085o == null) {
            throw new NullPointerException("address == null");
        }
        byte[] bArrM11978f = c3081k.m11978f();
        if (abstractC3085o instanceof C3079i) {
            C3079i c3079i = (C3079i) abstractC3085o;
            abstractC3085o = (C3079i) ((C3079i.b) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i.m11989b())).m11997h(c3079i.m11990c())).m11959n(c3079i.m11951e()).m11960o(c3079i.m11952f()).m11961p(c3079i.m11953g()).m11995f(0)).m11957l();
        } else if (abstractC3085o instanceof C3077g) {
            C3077g c3077g = (C3077g) abstractC3085o;
            abstractC3085o = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g.m11989b())).m11997h(c3077g.m11990c())).m11945m(c3077g.m11938e()).m11946n(c3077g.m11939f()).m11995f(0)).m11943k();
        }
        byte[] bArrM11950c = c3081k.m11975c().m11950c(bArrM11978f, abstractC3085o.mo11937d());
        if (abstractC3085o instanceof C3079i) {
            C3079i c3079i2 = (C3079i) abstractC3085o;
            abstractC3085o = (C3079i) ((C3079i.b) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i2.m11989b())).m11997h(c3079i2.m11990c())).m11959n(c3079i2.m11951e()).m11960o(c3079i2.m11952f()).m11961p(c3079i2.m11953g()).m11995f(1)).m11957l();
        } else if (abstractC3085o instanceof C3077g) {
            C3077g c3077g2 = (C3077g) abstractC3085o;
            abstractC3085o = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g2.m11989b())).m11997h(c3077g2.m11990c())).m11945m(c3077g2.m11938e()).m11946n(c3077g2.m11939f()).m11995f(1)).m11943k();
        }
        byte[] bArrM11950c2 = c3081k.m11975c().m11950c(bArrM11978f, abstractC3085o.mo11937d());
        if (abstractC3085o instanceof C3079i) {
            C3079i c3079i3 = (C3079i) abstractC3085o;
            abstractC3085o = (C3079i) ((C3079i.b) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i3.m11989b())).m11997h(c3079i3.m11990c())).m11959n(c3079i3.m11951e()).m11960o(c3079i3.m11952f()).m11961p(c3079i3.m11953g()).m11995f(2)).m11957l();
        } else if (abstractC3085o instanceof C3077g) {
            C3077g c3077g3 = (C3077g) abstractC3085o;
            abstractC3085o = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g3.m11989b())).m11997h(c3077g3.m11990c())).m11945m(c3077g3.m11938e()).m11946n(c3077g3.m11939f()).m11995f(2)).m11943k();
        }
        byte[] bArrM11950c3 = c3081k.m11975c().m11950c(bArrM11978f, abstractC3085o.mo11937d());
        int iM11985c = c3081k.m11976d().m11985c();
        byte[] bArr = new byte[iM11985c * 2];
        for (int i10 = 0; i10 < iM11985c; i10++) {
            bArr[i10] = (byte) (c3091u.m12043b()[i10] ^ bArrM11950c2[i10]);
        }
        for (int i11 = 0; i11 < iM11985c; i11++) {
            bArr[i11 + iM11985c] = (byte) (c3091u2.m12043b()[i11] ^ bArrM11950c3[i11]);
        }
        return new C3091u(c3091u.m12042a(), c3081k.m11975c().m11949b(bArrM11950c, bArr));
    }
}
