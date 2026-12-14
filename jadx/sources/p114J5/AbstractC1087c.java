package p114J5;

import p126K5.C1223a;
import p126K5.C1224b;
import p138L5.C1316a;
import p138L5.C1318c;

/* JADX INFO: renamed from: J5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1087c {

    /* JADX INFO: renamed from: a */
    private static final int[] f3491a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* JADX INFO: renamed from: a */
    private static int[] m4127a(C1223a c1223a, int i10, int i11) {
        int[] iArr = new int[i11];
        int iM4581h = c1223a.m4581h() / i10;
        for (int i12 = 0; i12 < iM4581h; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i13 |= c1223a.m4580f((i12 * i10) + i14) ? 1 << ((i10 - i14) - 1) : 0;
            }
            iArr[i12] = i13;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    private static void m4128b(C1224b c1224b, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    c1224b.m4591h(i14, i13);
                    c1224b.m4591h(i14, i15);
                    c1224b.m4591h(i13, i14);
                    c1224b.m4591h(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        c1224b.m4591h(i16, i16);
        int i17 = i16 + 1;
        c1224b.m4591h(i17, i16);
        c1224b.m4591h(i16, i17);
        int i18 = i10 + i11;
        c1224b.m4591h(i18, i16);
        c1224b.m4591h(i18, i17);
        c1224b.m4591h(i18, i18 - 1);
    }

    /* JADX INFO: renamed from: c */
    private static void m4129c(C1224b c1224b, boolean z10, int i10, C1223a c1223a) {
        int i11 = i10 / 2;
        int i12 = 0;
        if (z10) {
            while (i12 < 7) {
                int i13 = (i11 - 3) + i12;
                if (c1223a.m4580f(i12)) {
                    c1224b.m4591h(i13, i11 - 5);
                }
                if (c1223a.m4580f(i12 + 7)) {
                    c1224b.m4591h(i11 + 5, i13);
                }
                if (c1223a.m4580f(20 - i12)) {
                    c1224b.m4591h(i13, i11 + 5);
                }
                if (c1223a.m4580f(27 - i12)) {
                    c1224b.m4591h(i11 - 5, i13);
                }
                i12++;
            }
            return;
        }
        while (i12 < 10) {
            int i14 = (i11 - 5) + i12 + (i12 / 5);
            if (c1223a.m4580f(i12)) {
                c1224b.m4591h(i14, i11 - 7);
            }
            if (c1223a.m4580f(i12 + 10)) {
                c1224b.m4591h(i11 + 7, i14);
            }
            if (c1223a.m4580f(29 - i12)) {
                c1224b.m4591h(i14, i11 + 7);
            }
            if (c1223a.m4580f(39 - i12)) {
                c1224b.m4591h(i11 - 7, i14);
            }
            i12++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static C1085a m4130d(byte[] bArr, int i10, int i11) {
        C1223a c1223aM4134h;
        int i12;
        boolean z10;
        int iAbs;
        int iM4135i;
        int i13;
        C1223a c1223aM4141a = new C1088d(bArr).m4141a();
        int iM4581h = ((c1223aM4141a.m4581h() * i10) / 100) + 11;
        int iM4581h2 = c1223aM4141a.m4581h() + iM4581h;
        int i14 = 1;
        if (i11 != 0) {
            boolean z11 = i11 < 0;
            iAbs = Math.abs(i11);
            if (iAbs > (z11 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i11)));
            }
            iM4135i = m4135i(iAbs, z11);
            i12 = f3491a[iAbs];
            int i15 = iM4135i - (iM4135i % i12);
            c1223aM4134h = m4134h(c1223aM4141a, i12);
            z10 = z11;
            if (c1223aM4134h.m4581h() + iM4581h > i15) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z11) {
                z10 = z11;
                if (c1223aM4134h.m4581h() > (i12 << 6)) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            C1223a c1223aM4134h2 = null;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i16 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z12 = i16 <= 3 ? i14 : 0;
                int i18 = z12 != 0 ? i16 + 1 : i16;
                int iM4135i2 = m4135i(i18, z12);
                if (iM4581h2 <= iM4135i2) {
                    if (c1223aM4134h2 == null || i17 != f3491a[i18]) {
                        int i19 = f3491a[i18];
                        i17 = i19;
                        c1223aM4134h2 = m4134h(c1223aM4141a, i19);
                    }
                    int i20 = iM4135i2 - (iM4135i2 % i17);
                    if ((z12 == 0 || c1223aM4134h2.m4581h() <= (i17 << 6)) && c1223aM4134h2.m4581h() + iM4581h <= i20) {
                        c1223aM4134h = c1223aM4134h2;
                        i12 = i17;
                        z10 = z12;
                        iAbs = i18;
                        iM4135i = iM4135i2;
                        break;
                    }
                }
                i16++;
                i14 = i14;
            }
        }
        C1223a c1223aM4131e = m4131e(c1223aM4134h, iM4135i, i12);
        int iM4581h3 = c1223aM4134h.m4581h() / i12;
        C1223a c1223aM4132f = m4132f(z10, iAbs, iM4581h3);
        int i21 = (z10 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i21];
        int i22 = 2;
        if (z10) {
            for (int i23 = 0; i23 < i21; i23++) {
                iArr[i23] = i23;
            }
            i13 = i21;
        } else {
            int i24 = i21 / 2;
            i13 = i21 + 1 + (((i24 - 1) / 15) * 2);
            int i25 = i13 / 2;
            for (int i26 = 0; i26 < i24; i26++) {
                int i27 = (i26 / 15) + i26;
                iArr[(i24 - i26) - i14] = (i25 - i27) - 1;
                iArr[i24 + i26] = i27 + i25 + i14;
            }
        }
        C1224b c1224b = new C1224b(i13);
        int i28 = 0;
        for (int i29 = 0; i29 < iAbs; i29++) {
            int i30 = ((iAbs - i29) << i22) + (z10 ? 9 : 12);
            for (int i31 = 0; i31 < i30; i31++) {
                int i32 = i31 << 1;
                int i33 = 0;
                while (i33 < i22) {
                    int i34 = i14;
                    if (c1223aM4131e.m4580f(i28 + i32 + i33)) {
                        int i35 = i29 << 1;
                        c1224b.m4591h(iArr[i35 + i33], iArr[i35 + i31]);
                    }
                    if (c1223aM4131e.m4580f((i30 << 1) + i28 + i32 + i33)) {
                        int i36 = i29 << 1;
                        c1224b.m4591h(iArr[i36 + i31], iArr[((i21 - 1) - i36) - i33]);
                    }
                    if (c1223aM4131e.m4580f((i30 << 2) + i28 + i32 + i33)) {
                        int i37 = (i21 - 1) - (i29 << 1);
                        c1224b.m4591h(iArr[i37 - i33], iArr[i37 - i31]);
                    }
                    if (c1223aM4131e.m4580f((i30 * 6) + i28 + i32 + i33)) {
                        int i38 = i29 << 1;
                        c1224b.m4591h(iArr[((i21 - 1) - i38) - i31], iArr[i38 + i33]);
                    }
                    i33++;
                    i14 = i34;
                    i22 = i22;
                }
            }
            i28 += i30 << 3;
        }
        m4129c(c1224b, z10, i13, c1223aM4132f);
        if (z10) {
            m4128b(c1224b, i13 / 2, 5);
        } else {
            int i39 = i13 / 2;
            m4128b(c1224b, i39, 7);
            int i40 = 0;
            int i41 = 0;
            while (i41 < (i21 / 2) - 1) {
                for (int i42 = i39 & 1; i42 < i13; i42 += 2) {
                    int i43 = i39 - i40;
                    c1224b.m4591h(i43, i42);
                    int i44 = i39 + i40;
                    c1224b.m4591h(i44, i42);
                    c1224b.m4591h(i42, i43);
                    c1224b.m4591h(i42, i44);
                }
                i41 += 15;
                i40 += 16;
            }
        }
        C1085a c1085a = new C1085a();
        c1085a.m4122c(z10);
        c1085a.m4125f(i13);
        c1085a.m4123d(iAbs);
        c1085a.m4121b(iM4581h3);
        c1085a.m4124e(c1224b);
        return c1085a;
    }

    /* JADX INFO: renamed from: e */
    private static C1223a m4131e(C1223a c1223a, int i10, int i11) {
        int iM4581h = c1223a.m4581h() / i11;
        C1318c c1318c = new C1318c(m4133g(i11));
        int i12 = i10 / i11;
        int[] iArrM4127a = m4127a(c1223a, i11, i12);
        c1318c.m4939b(iArrM4127a, i12 - iM4581h);
        C1223a c1223a2 = new C1223a();
        c1223a2.m4578c(0, i10 % i11);
        for (int i13 : iArrM4127a) {
            c1223a2.m4578c(i13, i11);
        }
        return c1223a2;
    }

    /* JADX INFO: renamed from: f */
    static C1223a m4132f(boolean z10, int i10, int i11) {
        C1223a c1223a = new C1223a();
        if (z10) {
            c1223a.m4578c(i10 - 1, 2);
            c1223a.m4578c(i11 - 1, 6);
            return m4131e(c1223a, 28, 4);
        }
        c1223a.m4578c(i10 - 1, 5);
        c1223a.m4578c(i11 - 1, 11);
        return m4131e(c1223a, 40, 4);
    }

    /* JADX INFO: renamed from: g */
    private static C1316a m4133g(int i10) {
        if (i10 == 4) {
            return C1316a.f4344k;
        }
        if (i10 == 6) {
            return C1316a.f4343j;
        }
        if (i10 == 8) {
            return C1316a.f4347n;
        }
        if (i10 == 10) {
            return C1316a.f4342i;
        }
        if (i10 == 12) {
            return C1316a.f4341h;
        }
        throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i10)));
    }

    /* JADX INFO: renamed from: h */
    static C1223a m4134h(C1223a c1223a, int i10) {
        C1223a c1223a2 = new C1223a();
        int iM4581h = c1223a.m4581h();
        int i11 = (1 << i10) - 2;
        int i12 = 0;
        while (i12 < iM4581h) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = i12 + i14;
                if (i15 >= iM4581h || c1223a.m4580f(i15)) {
                    i13 |= 1 << ((i10 - 1) - i14);
                }
            }
            int i16 = i13 & i11;
            if (i16 == i11) {
                c1223a2.m4578c(i16, i10);
            } else {
                if (i16 == 0) {
                    c1223a2.m4578c(i13 | 1, i10);
                } else {
                    c1223a2.m4578c(i13, i10);
                }
                i12 += i10;
            }
            i12--;
            i12 += i10;
        }
        return c1223a2;
    }

    /* JADX INFO: renamed from: i */
    private static int m4135i(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 << 4)) * i10;
    }
}
