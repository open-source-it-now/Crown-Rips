package p234T5;

import okhttp3.internal.p502ws.WebSocketProtocol;
import p090H5.C0872h;
import p126K5.C1223a;
import p222S5.C2307c;
import p222S5.EnumC2305a;

/* JADX INFO: renamed from: T5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2371e {

    /* JADX INFO: renamed from: a */
    private static final int[][] f8148a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b */
    private static final int[][] f8149b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c */
    private static final int[][] f8150c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, WebSocketProtocol.PAYLOAD_SHORT, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: d */
    private static final int[][] f8151d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: renamed from: a */
    static void m9279a(C1223a c1223a, EnumC2305a enumC2305a, C2307c c2307c, int i10, C2368b c2368b) throws C0872h {
        m9281c(c2368b);
        m9282d(c2307c, c2368b);
        m9290l(enumC2305a, i10, c2368b);
        m9297s(c2307c, c2368b);
        m9284f(c1223a, i10, c2368b);
    }

    /* JADX INFO: renamed from: b */
    static int m9280b(int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM9292n = m9292n(i11);
        int iM9292n2 = i10 << (iM9292n - 1);
        while (m9292n(iM9292n2) >= iM9292n) {
            iM9292n2 ^= i11 << (m9292n(iM9292n2) - iM9292n);
        }
        return iM9292n2;
    }

    /* JADX INFO: renamed from: c */
    static void m9281c(C2368b c2368b) {
        c2368b.m9242a((byte) -1);
    }

    /* JADX INFO: renamed from: d */
    static void m9282d(C2307c c2307c, C2368b c2368b) throws C0872h {
        m9288j(c2368b);
        m9283e(c2368b);
        m9296r(c2307c, c2368b);
        m9289k(c2368b);
    }

    /* JADX INFO: renamed from: e */
    private static void m9283e(C2368b c2368b) throws C0872h {
        if (c2368b.m9243b(8, c2368b.m9245d() - 8) == 0) {
            throw new C0872h();
        }
        c2368b.m9247f(8, c2368b.m9245d() - 8, 1);
    }

    /* JADX INFO: renamed from: f */
    static void m9284f(C1223a c1223a, int i10, C2368b c2368b) throws C0872h {
        boolean zM4580f;
        int iM9246e = c2368b.m9246e() - 1;
        int iM9245d = c2368b.m9245d() - 1;
        int i11 = 0;
        int i12 = -1;
        while (iM9246e > 0) {
            if (iM9246e == 6) {
                iM9246e--;
            }
            while (iM9245d >= 0 && iM9245d < c2368b.m9245d()) {
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = iM9246e - i13;
                    if (m9293o(c2368b.m9243b(i14, iM9245d))) {
                        if (i11 < c1223a.m4581h()) {
                            zM4580f = c1223a.m4580f(i11);
                            i11++;
                        } else {
                            zM4580f = false;
                        }
                        if (i10 != -1 && AbstractC2370d.m9276f(i10, i14, iM9245d)) {
                            zM4580f = !zM4580f;
                        }
                        c2368b.m9248g(i14, iM9245d, zM4580f);
                    }
                }
                iM9245d += i12;
            }
            i12 = -i12;
            iM9245d += i12;
            iM9246e -= 2;
        }
        if (i11 == c1223a.m4581h()) {
            return;
        }
        throw new C0872h("Not all bits consumed: " + i11 + '/' + c1223a.m4581h());
    }

    /* JADX INFO: renamed from: g */
    private static void m9285g(int i10, int i11, C2368b c2368b) throws C0872h {
        for (int i12 = 0; i12 < 8; i12++) {
            int i13 = i10 + i12;
            if (!m9293o(c2368b.m9243b(i13, i11))) {
                throw new C0872h();
            }
            c2368b.m9247f(i13, i11, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m9286h(int i10, int i11, C2368b c2368b) {
        for (int i12 = 0; i12 < 5; i12++) {
            int[] iArr = f8149b[i12];
            for (int i13 = 0; i13 < 5; i13++) {
                c2368b.m9247f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m9287i(int i10, int i11, C2368b c2368b) {
        for (int i12 = 0; i12 < 7; i12++) {
            int[] iArr = f8148a[i12];
            for (int i13 = 0; i13 < 7; i13++) {
                c2368b.m9247f(i10 + i13, i11 + i12, iArr[i13]);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m9288j(C2368b c2368b) throws C0872h {
        int length = f8148a[0].length;
        m9287i(0, 0, c2368b);
        m9287i(c2368b.m9246e() - length, 0, c2368b);
        m9287i(0, c2368b.m9246e() - length, c2368b);
        m9285g(0, 7, c2368b);
        m9285g(c2368b.m9246e() - 8, 7, c2368b);
        m9285g(0, c2368b.m9246e() - 8, c2368b);
        m9291m(7, 0, c2368b);
        m9291m(c2368b.m9245d() - 8, 0, c2368b);
        m9291m(7, c2368b.m9245d() - 7, c2368b);
    }

    /* JADX INFO: renamed from: k */
    private static void m9289k(C2368b c2368b) {
        int i10 = 8;
        while (i10 < c2368b.m9246e() - 8) {
            int i11 = i10 + 1;
            int i12 = i11 % 2;
            if (m9293o(c2368b.m9243b(i10, 6))) {
                c2368b.m9247f(i10, 6, i12);
            }
            if (m9293o(c2368b.m9243b(6, i10))) {
                c2368b.m9247f(6, i10, i12);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: l */
    static void m9290l(EnumC2305a enumC2305a, int i10, C2368b c2368b) throws C0872h {
        C1223a c1223a = new C1223a();
        m9294p(enumC2305a, i10, c1223a);
        for (int i11 = 0; i11 < c1223a.m4581h(); i11++) {
            boolean zM4580f = c1223a.m4580f((c1223a.m4581h() - 1) - i11);
            int[] iArr = f8151d[i11];
            c2368b.m9248g(iArr[0], iArr[1], zM4580f);
            if (i11 < 8) {
                c2368b.m9248g((c2368b.m9246e() - i11) - 1, 8, zM4580f);
            } else {
                c2368b.m9248g(8, (c2368b.m9245d() - 7) + (i11 - 8), zM4580f);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m9291m(int i10, int i11, C2368b c2368b) throws C0872h {
        for (int i12 = 0; i12 < 7; i12++) {
            int i13 = i11 + i12;
            if (!m9293o(c2368b.m9243b(i10, i13))) {
                throw new C0872h();
            }
            c2368b.m9247f(i10, i13, 0);
        }
    }

    /* JADX INFO: renamed from: n */
    static int m9292n(int i10) {
        return 32 - Integer.numberOfLeadingZeros(i10);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m9293o(int i10) {
        return i10 == -1;
    }

    /* JADX INFO: renamed from: p */
    static void m9294p(EnumC2305a enumC2305a, int i10, C1223a c1223a) throws C0872h {
        if (!C2372f.m9298b(i10)) {
            throw new C0872h("Invalid mask pattern");
        }
        int iM9031a = (enumC2305a.m9031a() << 3) | i10;
        c1223a.m4578c(iM9031a, 5);
        c1223a.m4578c(m9280b(iM9031a, 1335), 10);
        C1223a c1223a2 = new C1223a();
        c1223a2.m4578c(21522, 15);
        c1223a.m4584m(c1223a2);
        if (c1223a.m4581h() == 15) {
            return;
        }
        throw new C0872h("should not happen but we got: " + c1223a.m4581h());
    }

    /* JADX INFO: renamed from: q */
    static void m9295q(C2307c c2307c, C1223a c1223a) throws C0872h {
        c1223a.m4578c(c2307c.m9039f(), 6);
        c1223a.m4578c(m9280b(c2307c.m9039f(), 7973), 12);
        if (c1223a.m4581h() == 18) {
            return;
        }
        throw new C0872h("should not happen but we got: " + c1223a.m4581h());
    }

    /* JADX INFO: renamed from: r */
    private static void m9296r(C2307c c2307c, C2368b c2368b) {
        if (c2307c.m9039f() < 2) {
            return;
        }
        int[] iArr = f8150c[c2307c.m9039f() - 1];
        for (int i10 : iArr) {
            if (i10 >= 0) {
                for (int i11 : iArr) {
                    if (i11 >= 0 && m9293o(c2368b.m9243b(i11, i10))) {
                        m9286h(i11 - 2, i10 - 2, c2368b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    static void m9297s(C2307c c2307c, C2368b c2368b) throws C0872h {
        if (c2307c.m9039f() < 7) {
            return;
        }
        C1223a c1223a = new C1223a();
        m9295q(c2307c, c1223a);
        int i10 = 17;
        for (int i11 = 0; i11 < 6; i11++) {
            for (int i12 = 0; i12 < 3; i12++) {
                boolean zM4580f = c1223a.m4580f(i10);
                i10--;
                c2368b.m9248g(i11, (c2368b.m9245d() - 11) + i12, zM4580f);
                c2368b.m9248g((c2368b.m9245d() - 11) + i12, i11, zM4580f);
            }
        }
    }
}
