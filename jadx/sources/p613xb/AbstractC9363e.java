package p613xb;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: xb.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC9363e {

    /* JADX INFO: renamed from: a */
    private static final int[] f35019a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};

    /* JADX INFO: renamed from: b */
    private static final int[] f35020b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};

    /* JADX INFO: renamed from: c */
    private static final int[] f35021c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};

    /* JADX INFO: renamed from: d */
    private static final int[] f35022d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    /* JADX INFO: renamed from: a */
    private static void m39914a(C9369k c9369k) {
        C9359a c9359a = c9369k.f35067c;
        byte[] bArr = c9369k.f35068d;
        int i10 = c9369k.f35071g;
        if (i10 <= 0) {
            C9359a.m39913k(c9359a);
            c9369k.f35065a = 1;
            return;
        }
        int iMin = Math.min(c9369k.f35055Q - c9369k.f35082r, i10);
        C9359a.m39905c(c9359a, bArr, c9369k.f35082r, iMin);
        c9369k.f35071g -= iMin;
        int i11 = c9369k.f35082r + iMin;
        c9369k.f35082r = i11;
        int i12 = c9369k.f35055Q;
        if (i11 != i12) {
            C9359a.m39913k(c9359a);
            c9369k.f35065a = 1;
        } else {
            c9369k.f35066b = 5;
            c9369k.f35063Y = i12;
            c9369k.f35062X = 0;
            c9369k.f35065a = 12;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m39915b(C9369k c9369k, int i10) {
        int i11;
        C9359a c9359a = c9369k.f35067c;
        int[] iArr = c9369k.f35080p;
        int i12 = i10 * 2;
        C9359a.m39906d(c9359a);
        int i13 = i10 * 1080;
        int iM39931r = m39931r(c9369k.f35069e, i13, c9359a);
        c9369k.f35078n[i10] = m39926m(c9369k.f35070f, i13, c9359a);
        if (iM39931r == 1) {
            i11 = iArr[i12 + 1] + 1;
        } else {
            i11 = iM39931r == 0 ? iArr[i12] : iM39931r - 2;
        }
        int i14 = c9369k.f35079o[i10];
        if (i11 >= i14) {
            i11 -= i14;
        }
        int i15 = i12 + 1;
        iArr[i12] = iArr[i15];
        iArr[i15] = i11;
    }

    /* JADX INFO: renamed from: c */
    private static void m39916c(C9369k c9369k) {
        m39915b(c9369k, 1);
        c9369k.f35044F = c9369k.f35076l.f35028c[c9369k.f35080p[3]];
    }

    /* JADX INFO: renamed from: d */
    private static int m39917d(int i10, byte[] bArr, C9359a c9359a) {
        C9359a.m39912j(c9359a);
        int iM39921h = m39921h(c9359a) + 1;
        if (iM39921h == 1) {
            AbstractC9371m.m39952a(bArr, 0, i10);
            return iM39921h;
        }
        int iM39911i = C9359a.m39911i(c9359a, 1) == 1 ? C9359a.m39911i(c9359a, 4) + 1 : 0;
        int[] iArr = new int[1080];
        m39927n(iM39921h + iM39911i, iArr, 0, c9359a);
        int i11 = 0;
        while (i11 < i10) {
            C9359a.m39912j(c9359a);
            C9359a.m39906d(c9359a);
            int iM39931r = m39931r(iArr, 0, c9359a);
            if (iM39931r == 0) {
                bArr[i11] = 0;
            } else if (iM39931r <= iM39911i) {
                for (int iM39911i2 = (1 << iM39931r) + C9359a.m39911i(c9359a, iM39931r); iM39911i2 != 0; iM39911i2--) {
                    if (i11 >= i10) {
                        throw new C9361c("Corrupted context map");
                    }
                    bArr[i11] = 0;
                    i11++;
                }
            } else {
                bArr[i11] = (byte) (iM39931r - iM39911i);
            }
            i11++;
        }
        if (C9359a.m39911i(c9359a, 1) == 1) {
            m39923j(bArr, i10);
        }
        return iM39921h;
    }

    /* JADX INFO: renamed from: e */
    private static void m39918e(C9369k c9369k) {
        m39915b(c9369k, 2);
        c9369k.f35041C = c9369k.f35080p[5] << 2;
    }

    /* JADX INFO: renamed from: f */
    private static void m39919f(C9369k c9369k) {
        m39915b(c9369k, 0);
        int i10 = c9369k.f35080p[1];
        int i11 = i10 << 6;
        c9369k.f35040B = i11;
        int i12 = c9369k.f35039A[i11] & 255;
        c9369k.f35086v = i12;
        c9369k.f35087w = c9369k.f35075k.f35028c[i12];
        byte b10 = c9369k.f35090z[i10];
        int[] iArr = AbstractC9362d.f35018b;
        c9369k.f35042D = iArr[b10];
        c9369k.f35043E = iArr[b10 + 1];
    }

    /* JADX INFO: renamed from: g */
    private static void m39920g(C9359a c9359a, C9369k c9369k) {
        boolean z10 = C9359a.m39911i(c9359a, 1) == 1;
        c9369k.f35072h = z10;
        c9369k.f35071g = 0;
        c9369k.f35073i = false;
        c9369k.f35074j = false;
        if (!z10 || C9359a.m39911i(c9359a, 1) == 0) {
            int iM39911i = C9359a.m39911i(c9359a, 2) + 4;
            if (iM39911i == 7) {
                c9369k.f35074j = true;
                if (C9359a.m39911i(c9359a, 1) != 0) {
                    throw new C9361c("Corrupted reserved bit");
                }
                int iM39911i2 = C9359a.m39911i(c9359a, 2);
                if (iM39911i2 == 0) {
                    return;
                }
                for (int i10 = 0; i10 < iM39911i2; i10++) {
                    int iM39911i3 = C9359a.m39911i(c9359a, 8);
                    if (iM39911i3 == 0 && i10 + 1 == iM39911i2 && iM39911i2 > 1) {
                        throw new C9361c("Exuberant nibble");
                    }
                    c9369k.f35071g = (iM39911i3 << (i10 * 8)) | c9369k.f35071g;
                }
            } else {
                for (int i11 = 0; i11 < iM39911i; i11++) {
                    int iM39911i4 = C9359a.m39911i(c9359a, 4);
                    if (iM39911i4 == 0 && i11 + 1 == iM39911i && iM39911i > 4) {
                        throw new C9361c("Exuberant nibble");
                    }
                    c9369k.f35071g = (iM39911i4 << (i11 * 4)) | c9369k.f35071g;
                }
            }
            c9369k.f35071g++;
            if (c9369k.f35072h) {
                return;
            }
            c9369k.f35073i = C9359a.m39911i(c9359a, 1) == 1;
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m39921h(C9359a c9359a) {
        if (C9359a.m39911i(c9359a, 1) == 0) {
            return 0;
        }
        int iM39911i = C9359a.m39911i(c9359a, 3);
        if (iM39911i == 0) {
            return 1;
        }
        return C9359a.m39911i(c9359a, iM39911i) + (1 << iM39911i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0298  */
    /* JADX WARN: Code duplicated, block: B:104:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:120:0x0313  */
    /* JADX WARN: Code duplicated, block: B:156:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[LOOP:2: B:113:0x02e3->B:172:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[LOOP:4: B:50:0x0139->B:176:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0139 A[LOOP:4: B:50:0x0139->B:176:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:59:0x0181  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef A[LOOP:5: B:60:0x0190->B:68:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0208  */
    /* JADX WARN: Code duplicated, block: B:76:0x020c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0210  */
    /* JADX WARN: Code duplicated, block: B:80:0x0219  */
    /* JADX WARN: Code duplicated, block: B:83:0x0235  */
    /* JADX WARN: Code duplicated, block: B:84:0x0237  */
    /* JADX WARN: Code duplicated, block: B:87:0x024a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0277  */
    /* JADX WARN: Code duplicated, block: B:92:0x027d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0284  */
    /* JADX WARN: Code duplicated, block: B:98:0x028e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0294  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    static void m39922i(C9369k c9369k) {
        int i10;
        int i11;
        int i12;
        char c10;
        int iM39931r;
        int i13;
        int i14;
        int iM39933t;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iM39931r2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28 = c9369k.f35065a;
        if (i28 == 0) {
            throw new IllegalStateException("Can't decompress until initialized");
        }
        if (i28 == 11) {
            throw new IllegalStateException("Can't decompress after close");
        }
        C9359a c9359a = c9369k.f35067c;
        int i29 = 1;
        int i30 = c9369k.f35055Q - 1;
        byte[] bArr = c9369k.f35068d;
        while (true) {
            int i31 = c9369k.f35065a;
            if (i31 == 10) {
                boolean z10 = i29;
                if (i31 == 10) {
                    if (c9369k.f35071g < 0) {
                        throw new C9361c("Invalid metablock length");
                    }
                    C9359a.m39909g(c9359a);
                    C9359a.m39903a(c9369k.f35067c, z10);
                    return;
                }
                return;
            }
            if (i31 != 12) {
                char c11 = 2;
                int i32 = 0;
                switch (i31) {
                    case 1:
                        i10 = i29;
                        if (c9369k.f35071g < 0) {
                            throw new C9361c("Invalid metablock length");
                        }
                        m39930q(c9369k);
                        i30 = c9369k.f35055Q - 1;
                        bArr = c9369k.f35068d;
                        break;
                        break;
                    case 2:
                        m39929p(c9369k);
                        c9369k.f35065a = 3;
                        if (c9369k.f35071g <= 0) {
                            c9369k.f35065a = i29;
                            i10 = i29;
                        } else {
                            C9359a.m39912j(c9359a);
                            if (c9369k.f35078n[i29] == 0) {
                                m39916c(c9369k);
                            }
                            int[] iArr = c9369k.f35078n;
                            iArr[i29] = iArr[i29] - i29;
                            C9359a.m39906d(c9359a);
                            int iM39931r3 = m39931r(c9369k.f35076l.f35027b, c9369k.f35044F, c9359a);
                            i22 = iM39931r3 >>> 6;
                            c9369k.f35045G = 0;
                            if (i22 >= 2) {
                                i22 -= 2;
                                c9369k.f35045G = -1;
                            }
                            int i33 = AbstractC9368j.f35037g[i22] + ((iM39931r3 >>> 3) & 7);
                            int i34 = AbstractC9368j.f35038h[i22] + (iM39931r3 & 7);
                            c9369k.f35089y = AbstractC9368j.f35033c[i33] + C9359a.m39911i(c9359a, AbstractC9368j.f35034d[i33]);
                            c9369k.f35051M = AbstractC9368j.f35035e[i34] + C9359a.m39911i(c9359a, AbstractC9368j.f35036f[i34]);
                            c9369k.f35088x = 0;
                            c9369k.f35065a = 6;
                            if (c9369k.f35085u) {
                                while (c9369k.f35088x < c9369k.f35089y) {
                                    C9359a.m39912j(c9359a);
                                    if (c9369k.f35078n[0] == 0) {
                                        m39919f(c9369k);
                                    }
                                    int[] iArr2 = c9369k.f35078n;
                                    iArr2[0] = iArr2[0] - i29;
                                    C9359a.m39906d(c9359a);
                                    bArr[c9369k.f35082r] = (byte) m39931r(c9369k.f35075k.f35027b, c9369k.f35087w, c9359a);
                                    c9369k.f35088x += i29;
                                    i21 = c9369k.f35082r;
                                    c9369k.f35082r = i21 + 1;
                                    if (i21 == i30) {
                                        c9369k.f35066b = 6;
                                        c9369k.f35063Y = c9369k.f35055Q;
                                        c9369k.f35062X = 0;
                                        c9369k.f35065a = 12;
                                        i10 = i29;
                                        c10 = 2;
                                    }
                                }
                                i10 = i29;
                                c10 = 2;
                            } else {
                                int i35 = c9369k.f35082r;
                                i11 = bArr[(i35 - 1) & i30] & 255;
                                i12 = bArr[(i35 - 2) & i30] & 255;
                                while (true) {
                                    c10 = c11;
                                    if (c9369k.f35088x < c9369k.f35089y) {
                                        C9359a.m39912j(c9359a);
                                        if (c9369k.f35078n[0] == 0) {
                                            m39919f(c9369k);
                                        }
                                        byte[] bArr2 = c9369k.f35039A;
                                        int i36 = c9369k.f35040B;
                                        int[] iArr3 = AbstractC9362d.f35017a;
                                        i10 = i29;
                                        int i37 = bArr2[i36 + (iArr3[c9369k.f35042D + i11] | iArr3[c9369k.f35043E + i12])] & 255;
                                        int[] iArr4 = c9369k.f35078n;
                                        iArr4[0] = iArr4[0] - 1;
                                        C9359a.m39906d(c9359a);
                                        C9366h c9366h = c9369k.f35075k;
                                        iM39931r = m39931r(c9366h.f35027b, c9366h.f35028c[i37], c9359a);
                                        i13 = c9369k.f35082r;
                                        bArr[i13] = (byte) iM39931r;
                                        c9369k.f35088x++;
                                        c9369k.f35082r = i13 + 1;
                                        if (i13 == i30) {
                                            c9369k.f35066b = 6;
                                            c9369k.f35063Y = c9369k.f35055Q;
                                            c9369k.f35062X = 0;
                                            c9369k.f35065a = 12;
                                        } else {
                                            i12 = i11;
                                            c11 = c10;
                                            i11 = iM39931r;
                                            i29 = i10;
                                        }
                                    } else {
                                        i10 = i29;
                                    }
                                }
                            }
                            if (c9369k.f35065a != 6) {
                                continue;
                            } else {
                                i14 = c9369k.f35071g - c9369k.f35089y;
                                c9369k.f35071g = i14;
                                if (i14 <= 0) {
                                    c9369k.f35065a = 3;
                                } else {
                                    if (c9369k.f35045G < 0) {
                                        C9359a.m39912j(c9359a);
                                        if (c9369k.f35078n[c10] == 0) {
                                            m39918e(c9369k);
                                        }
                                        int[] iArr5 = c9369k.f35078n;
                                        iArr5[c10] = iArr5[c10] - 1;
                                        C9359a.m39906d(c9359a);
                                        C9366h c9366h2 = c9369k.f35077m;
                                        int[] iArr6 = c9366h2.f35027b;
                                        int[] iArr7 = c9366h2.f35028c;
                                        byte[] bArr3 = c9369k.f35046H;
                                        int i38 = c9369k.f35041C;
                                        i18 = c9369k.f35051M;
                                        if (i18 > 4) {
                                            i19 = 3;
                                        } else {
                                            i19 = i18 - 2;
                                        }
                                        iM39931r2 = m39931r(iArr6, iArr7[bArr3[i38 + i19] & 255], c9359a);
                                        c9369k.f35045G = iM39931r2;
                                        i20 = c9369k.f35047I;
                                        if (iM39931r2 >= i20) {
                                            int i39 = iM39931r2 - i20;
                                            int i40 = c9369k.f35048J & i39;
                                            int i41 = i39 >>> c9369k.f35049K;
                                            c9369k.f35045G = i41;
                                            int i42 = (i41 >>> 1) + 1;
                                            c9369k.f35045G = i20 + i40 + ((((((i41 & 1) + 2) << i42) - 4) + C9359a.m39911i(c9359a, i42)) << c9369k.f35049K);
                                        }
                                    }
                                    iM39933t = m39933t(c9369k.f35045G, c9369k.f35081q, c9369k.f35084t);
                                    c9369k.f35050L = iM39933t;
                                    if (iM39933t < 0) {
                                        throw new C9361c("Negative distance");
                                    }
                                    i15 = c9369k.f35083s;
                                    i16 = c9369k.f35053O;
                                    if (i15 != i16 || (i17 = c9369k.f35082r) >= i16) {
                                        c9369k.f35083s = i16;
                                    } else {
                                        c9369k.f35083s = i17;
                                    }
                                    c9369k.f35052N = c9369k.f35082r;
                                    if (iM39933t > c9369k.f35083s) {
                                        c9369k.f35065a = 9;
                                    } else {
                                        if (c9369k.f35045G > 0) {
                                            int[] iArr8 = c9369k.f35081q;
                                            int i43 = c9369k.f35084t;
                                            iArr8[i43 & 3] = iM39933t;
                                            c9369k.f35084t = i43 + 1;
                                        }
                                        if (c9369k.f35051M > c9369k.f35071g) {
                                            throw new C9361c("Invalid backward reference");
                                        }
                                        c9369k.f35088x = 0;
                                        c9369k.f35065a = 7;
                                        int i44 = c9369k.f35082r;
                                        i23 = (i44 - c9369k.f35050L) & i30;
                                        i24 = c9369k.f35051M - c9369k.f35088x;
                                        if (i23 + i24 < i30 || i44 + i24 >= i30) {
                                            while (true) {
                                                i25 = c9369k.f35088x;
                                                if (i25 < c9369k.f35051M) {
                                                    i26 = c9369k.f35082r;
                                                    bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                                    c9369k.f35071g--;
                                                    c9369k.f35088x = i25 + 1;
                                                    c9369k.f35082r = i26 + 1;
                                                    if (i26 == i30) {
                                                        i27 = 7;
                                                        c9369k.f35066b = 7;
                                                        c9369k.f35063Y = c9369k.f35055Q;
                                                        c9369k.f35062X = 0;
                                                        c9369k.f35065a = 12;
                                                    }
                                                }
                                            }
                                            if (c9369k.f35065a == i27) {
                                                c9369k.f35065a = 3;
                                            }
                                        } else {
                                            while (i32 < i24) {
                                                bArr[i44] = bArr[i23];
                                                i32++;
                                                i44++;
                                                i23++;
                                            }
                                            c9369k.f35088x += i24;
                                            c9369k.f35071g -= i24;
                                            c9369k.f35082r += i24;
                                        }
                                        i27 = 7;
                                        if (c9369k.f35065a == i27) {
                                            c9369k.f35065a = 3;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        if (c9369k.f35071g <= 0) {
                            c9369k.f35065a = i29;
                            i10 = i29;
                        } else {
                            C9359a.m39912j(c9359a);
                            if (c9369k.f35078n[i29] == 0) {
                                m39916c(c9369k);
                            }
                            int[] iArr9 = c9369k.f35078n;
                            iArr9[i29] = iArr9[i29] - i29;
                            C9359a.m39906d(c9359a);
                            int iM39931r4 = m39931r(c9369k.f35076l.f35027b, c9369k.f35044F, c9359a);
                            i22 = iM39931r4 >>> 6;
                            c9369k.f35045G = 0;
                            if (i22 >= 2) {
                                i22 -= 2;
                                c9369k.f35045G = -1;
                            }
                            int i310 = AbstractC9368j.f35037g[i22] + ((iM39931r4 >>> 3) & 7);
                            int i311 = AbstractC9368j.f35038h[i22] + (iM39931r4 & 7);
                            c9369k.f35089y = AbstractC9368j.f35033c[i310] + C9359a.m39911i(c9359a, AbstractC9368j.f35034d[i310]);
                            c9369k.f35051M = AbstractC9368j.f35035e[i311] + C9359a.m39911i(c9359a, AbstractC9368j.f35036f[i311]);
                            c9369k.f35088x = 0;
                            c9369k.f35065a = 6;
                            if (c9369k.f35085u) {
                                while (c9369k.f35088x < c9369k.f35089y) {
                                    C9359a.m39912j(c9359a);
                                    if (c9369k.f35078n[0] == 0) {
                                        m39919f(c9369k);
                                    }
                                    int[] iArr10 = c9369k.f35078n;
                                    iArr10[0] = iArr10[0] - i29;
                                    C9359a.m39906d(c9359a);
                                    bArr[c9369k.f35082r] = (byte) m39931r(c9369k.f35075k.f35027b, c9369k.f35087w, c9359a);
                                    c9369k.f35088x += i29;
                                    i21 = c9369k.f35082r;
                                    c9369k.f35082r = i21 + 1;
                                    if (i21 == i30) {
                                        c9369k.f35066b = 6;
                                        c9369k.f35063Y = c9369k.f35055Q;
                                        c9369k.f35062X = 0;
                                        c9369k.f35065a = 12;
                                        i10 = i29;
                                        c10 = 2;
                                    }
                                }
                                i10 = i29;
                                c10 = 2;
                            } else {
                                int i312 = c9369k.f35082r;
                                i11 = bArr[(i312 - 1) & i30] & 255;
                                i12 = bArr[(i312 - 2) & i30] & 255;
                                while (true) {
                                    c10 = c11;
                                    if (c9369k.f35088x < c9369k.f35089y) {
                                        C9359a.m39912j(c9359a);
                                        if (c9369k.f35078n[0] == 0) {
                                            m39919f(c9369k);
                                        }
                                        byte[] bArr4 = c9369k.f35039A;
                                        int i313 = c9369k.f35040B;
                                        int[] iArr11 = AbstractC9362d.f35017a;
                                        i10 = i29;
                                        int i314 = bArr4[i313 + (iArr11[c9369k.f35042D + i11] | iArr11[c9369k.f35043E + i12])] & 255;
                                        int[] iArr12 = c9369k.f35078n;
                                        iArr12[0] = iArr12[0] - 1;
                                        C9359a.m39906d(c9359a);
                                        C9366h c9366h3 = c9369k.f35075k;
                                        iM39931r = m39931r(c9366h3.f35027b, c9366h3.f35028c[i314], c9359a);
                                        i13 = c9369k.f35082r;
                                        bArr[i13] = (byte) iM39931r;
                                        c9369k.f35088x++;
                                        c9369k.f35082r = i13 + 1;
                                        if (i13 == i30) {
                                            c9369k.f35066b = 6;
                                            c9369k.f35063Y = c9369k.f35055Q;
                                            c9369k.f35062X = 0;
                                            c9369k.f35065a = 12;
                                        } else {
                                            i12 = i11;
                                            c11 = c10;
                                            i11 = iM39931r;
                                            i29 = i10;
                                        }
                                    } else {
                                        i10 = i29;
                                    }
                                }
                            }
                            if (c9369k.f35065a != 6) {
                                continue;
                            } else {
                                i14 = c9369k.f35071g - c9369k.f35089y;
                                c9369k.f35071g = i14;
                                if (i14 <= 0) {
                                    c9369k.f35065a = 3;
                                } else {
                                    if (c9369k.f35045G < 0) {
                                        C9359a.m39912j(c9359a);
                                        if (c9369k.f35078n[c10] == 0) {
                                            m39918e(c9369k);
                                        }
                                        int[] iArr13 = c9369k.f35078n;
                                        iArr13[c10] = iArr13[c10] - 1;
                                        C9359a.m39906d(c9359a);
                                        C9366h c9366h4 = c9369k.f35077m;
                                        int[] iArr14 = c9366h4.f35027b;
                                        int[] iArr15 = c9366h4.f35028c;
                                        byte[] bArr5 = c9369k.f35046H;
                                        int i315 = c9369k.f35041C;
                                        i18 = c9369k.f35051M;
                                        if (i18 > 4) {
                                            i19 = 3;
                                        } else {
                                            i19 = i18 - 2;
                                        }
                                        iM39931r2 = m39931r(iArr14, iArr15[bArr5[i315 + i19] & 255], c9359a);
                                        c9369k.f35045G = iM39931r2;
                                        i20 = c9369k.f35047I;
                                        if (iM39931r2 >= i20) {
                                            int i316 = iM39931r2 - i20;
                                            int i45 = c9369k.f35048J & i316;
                                            int i46 = i316 >>> c9369k.f35049K;
                                            c9369k.f35045G = i46;
                                            int i47 = (i46 >>> 1) + 1;
                                            c9369k.f35045G = i20 + i45 + ((((((i46 & 1) + 2) << i47) - 4) + C9359a.m39911i(c9359a, i47)) << c9369k.f35049K);
                                        }
                                    }
                                    iM39933t = m39933t(c9369k.f35045G, c9369k.f35081q, c9369k.f35084t);
                                    c9369k.f35050L = iM39933t;
                                    if (iM39933t < 0) {
                                        throw new C9361c("Negative distance");
                                    }
                                    i15 = c9369k.f35083s;
                                    i16 = c9369k.f35053O;
                                    if (i15 != i16) {
                                        c9369k.f35083s = i16;
                                    } else {
                                        c9369k.f35083s = i16;
                                    }
                                    c9369k.f35052N = c9369k.f35082r;
                                    if (iM39933t > c9369k.f35083s) {
                                        c9369k.f35065a = 9;
                                    } else {
                                        if (c9369k.f35045G > 0) {
                                            int[] iArr16 = c9369k.f35081q;
                                            int i48 = c9369k.f35084t;
                                            iArr16[i48 & 3] = iM39933t;
                                            c9369k.f35084t = i48 + 1;
                                        }
                                        if (c9369k.f35051M > c9369k.f35071g) {
                                            throw new C9361c("Invalid backward reference");
                                        }
                                        c9369k.f35088x = 0;
                                        c9369k.f35065a = 7;
                                        int i49 = c9369k.f35082r;
                                        i23 = (i49 - c9369k.f35050L) & i30;
                                        i24 = c9369k.f35051M - c9369k.f35088x;
                                        if (i23 + i24 < i30) {
                                            while (true) {
                                                i25 = c9369k.f35088x;
                                                if (i25 < c9369k.f35051M) {
                                                    i26 = c9369k.f35082r;
                                                    bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                                    c9369k.f35071g--;
                                                    c9369k.f35088x = i25 + 1;
                                                    c9369k.f35082r = i26 + 1;
                                                    if (i26 == i30) {
                                                        i27 = 7;
                                                        c9369k.f35066b = 7;
                                                        c9369k.f35063Y = c9369k.f35055Q;
                                                        c9369k.f35062X = 0;
                                                        c9369k.f35065a = 12;
                                                    }
                                                } else {
                                                    i27 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i25 = c9369k.f35088x;
                                                if (i25 < c9369k.f35051M) {
                                                    i26 = c9369k.f35082r;
                                                    bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                                    c9369k.f35071g--;
                                                    c9369k.f35088x = i25 + 1;
                                                    c9369k.f35082r = i26 + 1;
                                                    if (i26 == i30) {
                                                        i27 = 7;
                                                        c9369k.f35066b = 7;
                                                        c9369k.f35063Y = c9369k.f35055Q;
                                                        c9369k.f35062X = 0;
                                                        c9369k.f35065a = 12;
                                                    }
                                                } else {
                                                    i27 = 7;
                                                }
                                            }
                                        }
                                        if (c9369k.f35065a == i27) {
                                            c9369k.f35065a = 3;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    case 4:
                        while (c9369k.f35071g > 0) {
                            C9359a.m39912j(c9359a);
                            C9359a.m39911i(c9359a, 8);
                            c9369k.f35071g -= i29;
                        }
                        c9369k.f35065a = i29;
                        i10 = i29;
                        break;
                    case 5:
                        m39914a(c9369k);
                        i10 = i29;
                        break;
                    case 6:
                        if (c9369k.f35085u) {
                            while (c9369k.f35088x < c9369k.f35089y) {
                                C9359a.m39912j(c9359a);
                                if (c9369k.f35078n[0] == 0) {
                                    m39919f(c9369k);
                                }
                                int[] iArr17 = c9369k.f35078n;
                                iArr17[0] = iArr17[0] - i29;
                                C9359a.m39906d(c9359a);
                                bArr[c9369k.f35082r] = (byte) m39931r(c9369k.f35075k.f35027b, c9369k.f35087w, c9359a);
                                c9369k.f35088x += i29;
                                i21 = c9369k.f35082r;
                                c9369k.f35082r = i21 + 1;
                                if (i21 == i30) {
                                    c9369k.f35066b = 6;
                                    c9369k.f35063Y = c9369k.f35055Q;
                                    c9369k.f35062X = 0;
                                    c9369k.f35065a = 12;
                                    i10 = i29;
                                    c10 = 2;
                                }
                            }
                            i10 = i29;
                            c10 = 2;
                        } else {
                            int i317 = c9369k.f35082r;
                            i11 = bArr[(i317 - 1) & i30] & 255;
                            i12 = bArr[(i317 - 2) & i30] & 255;
                            while (true) {
                                c10 = c11;
                                if (c9369k.f35088x < c9369k.f35089y) {
                                    C9359a.m39912j(c9359a);
                                    if (c9369k.f35078n[0] == 0) {
                                        m39919f(c9369k);
                                    }
                                    byte[] bArr6 = c9369k.f35039A;
                                    int i318 = c9369k.f35040B;
                                    int[] iArr18 = AbstractC9362d.f35017a;
                                    i10 = i29;
                                    int i319 = bArr6[i318 + (iArr18[c9369k.f35042D + i11] | iArr18[c9369k.f35043E + i12])] & 255;
                                    int[] iArr19 = c9369k.f35078n;
                                    iArr19[0] = iArr19[0] - 1;
                                    C9359a.m39906d(c9359a);
                                    C9366h c9366h5 = c9369k.f35075k;
                                    iM39931r = m39931r(c9366h5.f35027b, c9366h5.f35028c[i319], c9359a);
                                    i13 = c9369k.f35082r;
                                    bArr[i13] = (byte) iM39931r;
                                    c9369k.f35088x++;
                                    c9369k.f35082r = i13 + 1;
                                    if (i13 == i30) {
                                        c9369k.f35066b = 6;
                                        c9369k.f35063Y = c9369k.f35055Q;
                                        c9369k.f35062X = 0;
                                        c9369k.f35065a = 12;
                                    } else {
                                        i12 = i11;
                                        c11 = c10;
                                        i11 = iM39931r;
                                        i29 = i10;
                                    }
                                } else {
                                    i10 = i29;
                                }
                            }
                        }
                        if (c9369k.f35065a != 6) {
                            continue;
                        } else {
                            i14 = c9369k.f35071g - c9369k.f35089y;
                            c9369k.f35071g = i14;
                            if (i14 <= 0) {
                                c9369k.f35065a = 3;
                            } else {
                                if (c9369k.f35045G < 0) {
                                    C9359a.m39912j(c9359a);
                                    if (c9369k.f35078n[c10] == 0) {
                                        m39918e(c9369k);
                                    }
                                    int[] iArr110 = c9369k.f35078n;
                                    iArr110[c10] = iArr110[c10] - 1;
                                    C9359a.m39906d(c9359a);
                                    C9366h c9366h6 = c9369k.f35077m;
                                    int[] iArr111 = c9366h6.f35027b;
                                    int[] iArr112 = c9366h6.f35028c;
                                    byte[] bArr7 = c9369k.f35046H;
                                    int i3110 = c9369k.f35041C;
                                    i18 = c9369k.f35051M;
                                    if (i18 > 4) {
                                        i19 = 3;
                                    } else {
                                        i19 = i18 - 2;
                                    }
                                    iM39931r2 = m39931r(iArr111, iArr112[bArr7[i3110 + i19] & 255], c9359a);
                                    c9369k.f35045G = iM39931r2;
                                    i20 = c9369k.f35047I;
                                    if (iM39931r2 >= i20) {
                                        int i3111 = iM39931r2 - i20;
                                        int i410 = c9369k.f35048J & i3111;
                                        int i411 = i3111 >>> c9369k.f35049K;
                                        c9369k.f35045G = i411;
                                        int i412 = (i411 >>> 1) + 1;
                                        c9369k.f35045G = i20 + i410 + ((((((i411 & 1) + 2) << i412) - 4) + C9359a.m39911i(c9359a, i412)) << c9369k.f35049K);
                                    }
                                }
                                iM39933t = m39933t(c9369k.f35045G, c9369k.f35081q, c9369k.f35084t);
                                c9369k.f35050L = iM39933t;
                                if (iM39933t < 0) {
                                    throw new C9361c("Negative distance");
                                }
                                i15 = c9369k.f35083s;
                                i16 = c9369k.f35053O;
                                if (i15 != i16) {
                                    c9369k.f35083s = i16;
                                } else {
                                    c9369k.f35083s = i16;
                                }
                                c9369k.f35052N = c9369k.f35082r;
                                if (iM39933t > c9369k.f35083s) {
                                    c9369k.f35065a = 9;
                                } else {
                                    if (c9369k.f35045G > 0) {
                                        int[] iArr113 = c9369k.f35081q;
                                        int i413 = c9369k.f35084t;
                                        iArr113[i413 & 3] = iM39933t;
                                        c9369k.f35084t = i413 + 1;
                                    }
                                    if (c9369k.f35051M > c9369k.f35071g) {
                                        throw new C9361c("Invalid backward reference");
                                    }
                                    c9369k.f35088x = 0;
                                    c9369k.f35065a = 7;
                                    int i414 = c9369k.f35082r;
                                    i23 = (i414 - c9369k.f35050L) & i30;
                                    i24 = c9369k.f35051M - c9369k.f35088x;
                                    if (i23 + i24 < i30) {
                                        while (true) {
                                            i25 = c9369k.f35088x;
                                            if (i25 < c9369k.f35051M) {
                                                i26 = c9369k.f35082r;
                                                bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                                c9369k.f35071g--;
                                                c9369k.f35088x = i25 + 1;
                                                c9369k.f35082r = i26 + 1;
                                                if (i26 == i30) {
                                                    i27 = 7;
                                                    c9369k.f35066b = 7;
                                                    c9369k.f35063Y = c9369k.f35055Q;
                                                    c9369k.f35062X = 0;
                                                    c9369k.f35065a = 12;
                                                }
                                            } else {
                                                i27 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i25 = c9369k.f35088x;
                                            if (i25 < c9369k.f35051M) {
                                                i26 = c9369k.f35082r;
                                                bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                                c9369k.f35071g--;
                                                c9369k.f35088x = i25 + 1;
                                                c9369k.f35082r = i26 + 1;
                                                if (i26 == i30) {
                                                    i27 = 7;
                                                    c9369k.f35066b = 7;
                                                    c9369k.f35063Y = c9369k.f35055Q;
                                                    c9369k.f35062X = 0;
                                                    c9369k.f35065a = 12;
                                                }
                                            } else {
                                                i27 = 7;
                                            }
                                        }
                                    }
                                    if (c9369k.f35065a == i27) {
                                        c9369k.f35065a = 3;
                                    }
                                }
                            }
                        }
                        break;
                    case 7:
                        i10 = i29;
                        int i415 = c9369k.f35082r;
                        i23 = (i415 - c9369k.f35050L) & i30;
                        i24 = c9369k.f35051M - c9369k.f35088x;
                        if (i23 + i24 < i30) {
                            while (true) {
                                i25 = c9369k.f35088x;
                                if (i25 < c9369k.f35051M) {
                                    i26 = c9369k.f35082r;
                                    bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                    c9369k.f35071g--;
                                    c9369k.f35088x = i25 + 1;
                                    c9369k.f35082r = i26 + 1;
                                    if (i26 == i30) {
                                        i27 = 7;
                                        c9369k.f35066b = 7;
                                        c9369k.f35063Y = c9369k.f35055Q;
                                        c9369k.f35062X = 0;
                                        c9369k.f35065a = 12;
                                    }
                                } else {
                                    i27 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i25 = c9369k.f35088x;
                                if (i25 < c9369k.f35051M) {
                                    i26 = c9369k.f35082r;
                                    bArr[i26] = bArr[(i26 - c9369k.f35050L) & i30];
                                    c9369k.f35071g--;
                                    c9369k.f35088x = i25 + 1;
                                    c9369k.f35082r = i26 + 1;
                                    if (i26 == i30) {
                                        i27 = 7;
                                        c9369k.f35066b = 7;
                                        c9369k.f35063Y = c9369k.f35055Q;
                                        c9369k.f35062X = 0;
                                        c9369k.f35065a = 12;
                                    }
                                } else {
                                    i27 = 7;
                                }
                            }
                        }
                        if (c9369k.f35065a == i27) {
                            c9369k.f35065a = 3;
                        }
                        break;
                    case 8:
                        int i50 = c9369k.f35055Q;
                        System.arraycopy(bArr, i50, bArr, 0, c9369k.f35052N - i50);
                        c9369k.f35065a = 3;
                        i10 = i29;
                        break;
                    case 9:
                        int i51 = c9369k.f35051M;
                        if (i51 < 4 || i51 > 24) {
                            throw new C9361c("Invalid backward reference");
                        }
                        int i52 = AbstractC9364f.f35023a[i51];
                        int i53 = (c9369k.f35050L - c9369k.f35083s) - i29;
                        int i54 = AbstractC9364f.f35024b[i51];
                        int i55 = ((i29 << i54) - i29) & i53;
                        int i56 = i53 >>> i54;
                        int i57 = i52 + (i55 * i51);
                        C9370l[] c9370lArr = C9370l.f35091d;
                        if (i56 >= c9370lArr.length) {
                            throw new C9361c("Invalid backward reference");
                        }
                        int iM39951b = C9370l.m39951b(bArr, c9369k.f35052N, AbstractC9364f.m39935a(), i57, c9369k.f35051M, c9370lArr[i56]);
                        int i58 = c9369k.f35052N + iM39951b;
                        c9369k.f35052N = i58;
                        c9369k.f35082r += iM39951b;
                        c9369k.f35071g -= iM39951b;
                        int i59 = c9369k.f35055Q;
                        if (i58 >= i59) {
                            c9369k.f35066b = 8;
                            c9369k.f35063Y = i59;
                            c9369k.f35062X = 0;
                            c9369k.f35065a = 12;
                        } else {
                            c9369k.f35065a = 3;
                        }
                        i10 = i29;
                        break;
                        break;
                    default:
                        throw new C9361c("Unexpected state " + c9369k.f35065a);
                }
            } else {
                i10 = i29;
                if (!m39934u(c9369k)) {
                    return;
                }
                int i60 = c9369k.f35082r;
                int i61 = c9369k.f35053O;
                if (i60 >= i61) {
                    c9369k.f35083s = i61;
                }
                c9369k.f35082r = i60 & i30;
                c9369k.f35065a = c9369k.f35066b;
            }
            i29 = i10;
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m39923j(byte[] bArr, int i10) {
        int[] iArr = new int[UserVerificationMethods.USER_VERIFY_HANDPRINT];
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = i11;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = bArr[i12] & 255;
            bArr[i12] = (byte) iArr[i13];
            if (i13 != 0) {
                m39925l(iArr, i13);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static void m39924k(C9369k c9369k) {
        int i10;
        int i11 = c9369k.f35054P;
        long j10 = i11;
        long j11 = c9369k.f35056R;
        if (j10 > j11) {
            while (true) {
                int i12 = i11 >> 1;
                if (i12 <= ((int) j11) + c9369k.f35057S.length) {
                    break;
                } else {
                    i11 = i12;
                }
            }
            if (!c9369k.f35072h && i11 < 16384 && c9369k.f35054P >= 16384) {
                i11 = 16384;
            }
        }
        int i13 = c9369k.f35055Q;
        if (i11 <= i13) {
            return;
        }
        byte[] bArr = new byte[i11 + 37];
        byte[] bArr2 = c9369k.f35068d;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 0, i13);
        } else {
            byte[] bArr3 = c9369k.f35057S;
            if (bArr3.length != 0) {
                int length = bArr3.length;
                int i14 = c9369k.f35053O;
                if (length > i14) {
                    i10 = length - i14;
                } else {
                    i14 = length;
                    i10 = 0;
                }
                System.arraycopy(bArr3, i10, bArr, 0, i14);
                c9369k.f35082r = i14;
                c9369k.f35058T = i14;
            }
        }
        c9369k.f35068d = bArr;
        c9369k.f35055Q = i11;
    }

    /* JADX INFO: renamed from: l */
    private static void m39925l(int[] iArr, int i10) {
        int i11 = iArr[i10];
        while (i10 > 0) {
            iArr[i10] = iArr[i10 - 1];
            i10--;
        }
        iArr[0] = i11;
    }

    /* JADX INFO: renamed from: m */
    private static int m39926m(int[] iArr, int i10, C9359a c9359a) {
        C9359a.m39906d(c9359a);
        int iM39931r = m39931r(iArr, i10, c9359a);
        return AbstractC9368j.f35031a[iM39931r] + C9359a.m39911i(c9359a, AbstractC9368j.f35032b[iM39931r]);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX INFO: renamed from: n */
    static void m39927n(int i10, int[] iArr, int i11, C9359a c9359a) {
        int i12;
        int i13;
        int i14;
        C9359a.m39912j(c9359a);
        int[] iArr2 = new int[i10];
        int iM39911i = C9359a.m39911i(c9359a, 2);
        boolean z10 = false;
        boolean z11 = true;
        if (iM39911i == 1) {
            int i15 = i10 - 1;
            int[] iArr3 = new int[4];
            int iM39911i2 = C9359a.m39911i(c9359a, 2) + 1;
            int i16 = 0;
            while (i15 != 0) {
                i15 >>= 1;
                i16++;
            }
            for (int i17 = 0; i17 < iM39911i2; i17++) {
                int iM39911i3 = C9359a.m39911i(c9359a, i16) % i10;
                iArr3[i17] = iM39911i3;
                iArr2[iM39911i3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iM39911i2 != 1) {
                if (iM39911i2 == 2) {
                    int i18 = iArr3[0];
                    int i19 = iArr3[1];
                    z10 = i18 != i19;
                    iArr2[i19] = 1;
                } else if (iM39911i2 != 3) {
                    int i20 = iArr3[0];
                    int i21 = iArr3[1];
                    boolean z12 = (i20 == i21 || i20 == (i13 = iArr3[2]) || i20 == (i14 = iArr3[3]) || i21 == i13 || i21 == i14 || i13 == i14) ? false : true;
                    if (C9359a.m39911i(c9359a, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z11 = z12;
                } else {
                    int i22 = iArr3[0];
                    int i23 = iArr3[1];
                    if (i22 != i23 && i22 != (i12 = iArr3[2]) && i23 != i12) {
                        z10 = true;
                    }
                }
            }
            if (z11) {
                throw new C9361c("Can't readHuffmanCode");
            }
            AbstractC9365g.m39939a(iArr, i11, 8, iArr2, i10);
        }
        int[] iArr4 = new int[18];
        int i24 = 0;
        int i25 = 32;
        while (iM39911i < 18 && i25 > 0) {
            int i26 = f35019a[iM39911i];
            C9359a.m39906d(c9359a);
            long j10 = c9359a.f35009f;
            int i27 = c9359a.f35010g;
            int i28 = f35022d[((int) (j10 >>> i27)) & 15];
            c9359a.f35010g = i27 + (i28 >> 16);
            int i29 = i28 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            iArr4[i26] = i29;
            if (i29 != 0) {
                i25 -= 32 >> i29;
                i24++;
            }
            iM39911i++;
        }
        z10 = i24 == 1 || i25 == 0;
        m39928o(iArr4, i10, iArr2, c9359a);
        z11 = z10;
        if (z11) {
            throw new C9361c("Can't readHuffmanCode");
        }
        AbstractC9365g.m39939a(iArr, i11, 8, iArr2, i10);
    }

    /* JADX INFO: renamed from: o */
    private static void m39928o(int[] iArr, int i10, int[] iArr2, C9359a c9359a) {
        int[] iArr3 = new int[32];
        AbstractC9365g.m39939a(iArr3, 0, 5, iArr, 18);
        int i11 = 8;
        int i12 = 32768;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i10 && i12 > 0) {
            C9359a.m39912j(c9359a);
            C9359a.m39906d(c9359a);
            long j10 = c9359a.f35009f;
            int i16 = c9359a.f35010g;
            int i17 = iArr3[((int) (j10 >>> i16)) & 31];
            c9359a.f35010g = i16 + (i17 >> 16);
            int i18 = i17 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
            if (i18 < 16) {
                i13++;
                iArr2[i13] = i18;
                if (i18 != 0) {
                    i12 -= 32768 >> i18;
                    i11 = i18;
                }
                i15 = 0;
            } else {
                int i19 = i18 - 14;
                int i20 = i18 == 16 ? i11 : 0;
                if (i14 != i20) {
                    i15 = 0;
                    i14 = i20;
                }
                int iM39911i = (i15 > 0 ? (i15 - 2) << i19 : i15) + C9359a.m39911i(c9359a, i19) + 3;
                int i21 = iM39911i - i15;
                if (i13 + i21 > i10) {
                    throw new C9361c("symbol + repeatDelta > numSymbols");
                }
                int i22 = 0;
                while (i22 < i21) {
                    iArr2[i13] = i14;
                    i22++;
                    i13++;
                }
                if (i14 != 0) {
                    i12 -= i21 << (15 - i14);
                }
                i15 = iM39911i;
            }
        }
        if (i12 != 0) {
            throw new C9361c("Unused space");
        }
        AbstractC9371m.m39953b(iArr2, i13, i10 - i13);
    }

    /* JADX INFO: renamed from: p */
    private static void m39929p(C9369k c9369k) {
        int i10;
        int[] iArr;
        C9359a c9359a = c9369k.f35067c;
        for (int i11 = 0; i11 < 3; i11++) {
            c9369k.f35079o[i11] = m39921h(c9359a) + 1;
            c9369k.f35078n[i11] = 268435456;
            int i12 = c9369k.f35079o[i11];
            if (i12 > 1) {
                int i13 = i11 * 1080;
                m39927n(i12 + 2, c9369k.f35069e, i13, c9359a);
                m39927n(26, c9369k.f35070f, i13, c9359a);
                c9369k.f35078n[i11] = m39926m(c9369k.f35070f, i13, c9359a);
            }
        }
        C9359a.m39912j(c9359a);
        c9369k.f35049K = C9359a.m39911i(c9359a, 2);
        int iM39911i = C9359a.m39911i(c9359a, 4);
        int i14 = c9369k.f35049K;
        int i15 = (iM39911i << i14) + 16;
        c9369k.f35047I = i15;
        c9369k.f35048J = (1 << i14) - 1;
        int i16 = i15 + (48 << i14);
        c9369k.f35090z = new byte[c9369k.f35079o[0]];
        int i17 = 0;
        while (true) {
            i10 = c9369k.f35079o[0];
            if (i17 >= i10) {
                break;
            }
            int iMin = Math.min(i17 + 96, i10);
            while (i17 < iMin) {
                c9369k.f35090z[i17] = (byte) (C9359a.m39911i(c9359a, 2) << 1);
                i17++;
            }
            C9359a.m39912j(c9359a);
        }
        byte[] bArr = new byte[i10 << 6];
        c9369k.f35039A = bArr;
        int iM39917d = m39917d(i10 << 6, bArr, c9359a);
        c9369k.f35085u = true;
        int i18 = 0;
        while (true) {
            iArr = c9369k.f35079o;
            if (i18 >= (iArr[0] << 6)) {
                break;
            }
            if (c9369k.f35039A[i18] != (i18 >> 6)) {
                c9369k.f35085u = false;
                break;
            }
            i18++;
        }
        int i19 = iArr[2];
        byte[] bArr2 = new byte[i19 << 2];
        c9369k.f35046H = bArr2;
        int iM39917d2 = m39917d(i19 << 2, bArr2, c9359a);
        C9366h.m39944b(c9369k.f35075k, UserVerificationMethods.USER_VERIFY_HANDPRINT, iM39917d);
        C9366h.m39944b(c9369k.f35076l, 704, c9369k.f35079o[1]);
        C9366h.m39944b(c9369k.f35077m, i16, iM39917d2);
        C9366h.m39943a(c9369k.f35075k, c9359a);
        C9366h.m39943a(c9369k.f35076l, c9359a);
        C9366h.m39943a(c9369k.f35077m, c9359a);
        c9369k.f35040B = 0;
        c9369k.f35041C = 0;
        int[] iArr2 = AbstractC9362d.f35018b;
        byte b10 = c9369k.f35090z[0];
        c9369k.f35042D = iArr2[b10];
        c9369k.f35043E = iArr2[b10 + 1];
        c9369k.f35086v = 0;
        c9369k.f35087w = c9369k.f35075k.f35028c[0];
        c9369k.f35044F = c9369k.f35076l.f35028c[0];
        int[] iArr3 = c9369k.f35080p;
        iArr3[4] = 1;
        iArr3[2] = 1;
        iArr3[0] = 1;
        iArr3[5] = 0;
        iArr3[3] = 0;
        iArr3[1] = 0;
    }

    /* JADX INFO: renamed from: q */
    private static void m39930q(C9369k c9369k) {
        C9359a c9359a = c9369k.f35067c;
        if (c9369k.f35072h) {
            c9369k.f35066b = 10;
            c9369k.f35063Y = c9369k.f35082r;
            c9369k.f35062X = 0;
            c9369k.f35065a = 12;
            return;
        }
        C9366h c9366h = c9369k.f35075k;
        c9366h.f35027b = null;
        c9366h.f35028c = null;
        C9366h c9366h2 = c9369k.f35076l;
        c9366h2.f35027b = null;
        c9366h2.f35028c = null;
        C9366h c9366h3 = c9369k.f35077m;
        c9366h3.f35027b = null;
        c9366h3.f35028c = null;
        C9359a.m39912j(c9359a);
        m39920g(c9359a, c9369k);
        if (c9369k.f35071g != 0 || c9369k.f35074j) {
            if (c9369k.f35073i || c9369k.f35074j) {
                C9359a.m39909g(c9359a);
                c9369k.f35065a = c9369k.f35074j ? 4 : 5;
            } else {
                c9369k.f35065a = 2;
            }
            if (c9369k.f35074j) {
                return;
            }
            c9369k.f35056R += (long) c9369k.f35071g;
            if (c9369k.f35055Q < c9369k.f35054P) {
                m39924k(c9369k);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private static int m39931r(int[] iArr, int i10, C9359a c9359a) {
        long j10 = c9359a.f35009f;
        int i11 = c9359a.f35010g;
        int i12 = (int) (j10 >>> i11);
        int i13 = i10 + (i12 & JfifUtil.MARKER_FIRST_BYTE);
        int i14 = iArr[i13];
        int i15 = i14 >> 16;
        int i16 = i14 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        if (i15 <= 8) {
            c9359a.f35010g = i11 + i15;
            return i16;
        }
        int i17 = iArr[i13 + i16 + ((i12 & ((1 << i15) - 1)) >>> 8)];
        c9359a.f35010g = i11 + (i17 >> 16) + 8;
        return i17 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    }

    /* JADX INFO: renamed from: s */
    static void m39932s(C9369k c9369k, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        c9369k.f35057S = bArr;
    }

    /* JADX INFO: renamed from: t */
    private static int m39933t(int i10, int[] iArr, int i11) {
        return i10 < 16 ? iArr[(i11 + f35020b[i10]) & 3] + f35021c[i10] : i10 - 15;
    }

    /* JADX INFO: renamed from: u */
    private static boolean m39934u(C9369k c9369k) {
        int i10 = c9369k.f35058T;
        if (i10 != 0) {
            c9369k.f35062X += i10;
            c9369k.f35058T = 0;
        }
        int iMin = Math.min(c9369k.f35060V - c9369k.f35061W, c9369k.f35063Y - c9369k.f35062X);
        if (iMin != 0) {
            System.arraycopy(c9369k.f35068d, c9369k.f35062X, c9369k.f35064Z, c9369k.f35059U + c9369k.f35061W, iMin);
            c9369k.f35061W += iMin;
            c9369k.f35062X += iMin;
        }
        return c9369k.f35061W < c9369k.f35060V;
    }
}
