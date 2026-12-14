package p059Ea;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Array;
import na.C8389h;

/* JADX INFO: renamed from: Ea.d */
/* JADX INFO: loaded from: classes.dex */
class C0569d {

    /* JADX INFO: renamed from: a */
    private int f1963a;

    /* JADX INFO: renamed from: b */
    private int f1964b;

    /* JADX INFO: renamed from: c */
    private int f1965c;

    /* JADX INFO: renamed from: d */
    private int f1966d;

    /* JADX INFO: renamed from: e */
    private int f1967e;

    /* JADX INFO: renamed from: f */
    private int f1968f;

    /* JADX INFO: renamed from: g */
    private int f1969g;

    /* JADX INFO: renamed from: h */
    private int f1970h;

    /* JADX INFO: renamed from: i */
    private int f1971i;

    /* JADX INFO: renamed from: j */
    private int f1972j;

    /* JADX INFO: renamed from: k */
    private int[] f1973k;

    /* JADX INFO: renamed from: l */
    private final int f1974l;

    /* JADX INFO: renamed from: m */
    private AbstractC0576k f1975m;

    /* JADX INFO: renamed from: n */
    private AbstractC0568c f1976n;

    /* JADX INFO: renamed from: o */
    private boolean f1977o;

    /* JADX INFO: renamed from: p */
    private boolean f1978p;

    /* JADX INFO: renamed from: q */
    private boolean f1979q;

    public C0569d(int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        AbstractC0568c c0567b;
        this.f1979q = z10;
        this.f1963a = i11;
        this.f1964b = i12;
        this.f1965c = i10;
        this.f1973k = iArr;
        this.f1974l = i13;
        this.f1966d = i12 * 2;
        this.f1967e = (1 << (i10 - 4)) * ((i10 * 2) - 1);
        int i14 = i12 * i10;
        this.f1968f = i14;
        int i15 = i11 - i14;
        this.f1969g = i15;
        this.f1970h = (i15 + 7) / 8;
        this.f1971i = (i14 + 7) / 8;
        this.f1972j = (1 << i10) - 1;
        if (i10 == 12) {
            this.f1975m = new C0574i();
            c0567b = new C0566a(this.f1963a, this.f1964b, this.f1965c);
        } else {
            this.f1975m = new C0575j();
            c0567b = new C0567b(this.f1963a, this.f1964b, this.f1965c);
        }
        this.f1976n = c0567b;
        this.f1977o = this.f1964b % 8 != 0;
        this.f1978p = (1 << this.f1965c) > this.f1963a;
    }

    /* JADX INFO: renamed from: a */
    private static int m2316a(long j10) {
        long j11 = ~j10;
        long j12 = 72340172838076673L;
        long j13 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            j12 &= j11 >>> i10;
            j13 += j12;
        }
        long j14 = 578721382704613384L & j13;
        long j15 = j14 | (j14 >>> 1);
        long j16 = j15 | (j15 >>> 2);
        long j17 = j13 >>> 8;
        long j18 = j13 + (j17 & j16);
        for (int i11 = 2; i11 < 8; i11++) {
            j16 &= j16 >>> 8;
            j17 >>>= 8;
            j18 += j17 & j16;
        }
        return ((int) j18) & JfifUtil.MARKER_FIRST_BYTE;
    }

    /* JADX INFO: renamed from: b */
    private short m2317b(short[] sArr, short s10) {
        int i10 = this.f1964b;
        short sMo2337b = sArr[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            sMo2337b = (short) (this.f1975m.mo2337b(sMo2337b, s10) ^ sArr[i11]);
        }
        return sMo2337b;
    }

    /* JADX INFO: renamed from: e */
    private int m2318e(byte[][] bArr, short[] sArr, long[] jArr) {
        long jM2347c;
        int i10 = 64;
        long[] jArr2 = new long[64];
        int i11 = 32;
        long[] jArr3 = new long[32];
        byte[] bArr2 = new byte[9];
        int i12 = this.f1968f - 32;
        int i13 = i12 / 8;
        int i14 = i12 % 8;
        char c10 = 0;
        if (this.f1977o) {
            for (int i15 = 0; i15 < 32; i15++) {
                for (int i16 = 0; i16 < 9; i16++) {
                    bArr2[i16] = bArr[i12 + i15][i13 + i16];
                }
                int i17 = 0;
                while (i17 < 8) {
                    int i18 = i17 + 1;
                    bArr2[i17] = (byte) (((bArr2[i17] & 255) >> i14) | (bArr2[i18] << (8 - i14)));
                    i17 = i18;
                }
                jArr2[i15] = AbstractC0577l.m2347c(bArr2, 0);
            }
        } else {
            for (int i19 = 0; i19 < 32; i19++) {
                jArr2[i19] = AbstractC0577l.m2347c(bArr[i12 + i19], i13);
            }
        }
        long j10 = 0;
        jArr[0] = 0;
        int i20 = 0;
        while (true) {
            long j11 = 1;
            if (i20 >= 32) {
                int i21 = 0;
                while (i21 < i11) {
                    int i22 = i21 + 1;
                    int i23 = i22;
                    while (i23 < i10) {
                        int i24 = i12 + i21;
                        int i25 = i12 + i23;
                        long[] jArr4 = jArr3;
                        long jM2321h = ((long) (sArr[i24] ^ sArr[i25])) & m2321h((short) i23, (short) jArr4[i21]);
                        sArr[i24] = (short) (((long) sArr[i24]) ^ jM2321h);
                        sArr[i25] = (short) (jM2321h ^ ((long) sArr[i25]));
                        i23++;
                        i22 = i22;
                        jArr3 = jArr4;
                        i10 = 64;
                        i11 = 32;
                    }
                    i21 = i22;
                }
                long[] jArr5 = jArr3;
                for (int i26 = 0; i26 < this.f1968f; i26++) {
                    if (this.f1977o) {
                        for (int i27 = 0; i27 < 9; i27++) {
                            bArr2[i27] = bArr[i26][i13 + i27];
                        }
                        int i28 = 0;
                        while (i28 < 8) {
                            int i29 = i28 + 1;
                            bArr2[i28] = (byte) (((bArr2[i28] & 255) >> i14) | (bArr2[i29] << (8 - i14)));
                            i28 = i29;
                        }
                        jM2347c = AbstractC0577l.m2347c(bArr2, 0);
                    } else {
                        jM2347c = AbstractC0577l.m2347c(bArr[i26], i13);
                    }
                    for (int i30 = 0; i30 < 32; i30++) {
                        long j12 = jArr5[i30];
                        long j13 = ((jM2347c >> i30) ^ (jM2347c >> ((int) j12))) & 1;
                        jM2347c = (jM2347c ^ (j13 << ((int) j12))) ^ (j13 << i30);
                    }
                    if (this.f1977o) {
                        AbstractC0577l.m2349e(bArr2, 0, jM2347c);
                        byte[] bArr3 = bArr[i26];
                        int i31 = i13 + 8;
                        int i32 = 8 - i14;
                        bArr3[i31] = (byte) ((((bArr3[i31] & 255) >>> i14) << i14) | ((bArr2[7] & 255) >>> i32));
                        bArr3[i13] = (byte) (((bArr2[0] & 255) << i14) | (((bArr3[i13] & 255) << i32) >>> i32));
                        for (int i33 = 7; i33 >= 1; i33--) {
                            bArr[i26][i13 + i33] = (byte) (((bArr2[i33] & 255) << i14) | ((bArr2[i33 - 1] & 255) >>> i32));
                        }
                    } else {
                        AbstractC0577l.m2349e(bArr[i26], i13, jM2347c);
                    }
                }
                return 0;
            }
            long j14 = jArr2[i20];
            int i34 = i20 + 1;
            long j15 = j10;
            for (int i35 = i34; i35 < 32; i35++) {
                j14 |= jArr2[i35];
            }
            if (j14 == j15) {
                return -1;
            }
            int iM2316a = m2316a(j14);
            char c11 = c10;
            long j16 = iM2316a;
            jArr3[i20] = j16;
            jArr[c11] = jArr[c11] | (1 << ((int) j16));
            for (int i36 = i34; i36 < 32; i36++) {
                long j17 = jArr2[i20];
                jArr2[i20] = j17 ^ (jArr2[i36] & (((j17 >> iM2316a) & 1) - 1));
            }
            int i37 = i34;
            while (i37 < 32) {
                long j18 = jArr2[i37];
                long j19 = j11;
                jArr2[i37] = j18 ^ (jArr2[i20] & (-((j18 >> iM2316a) & j19)));
                i37++;
                j11 = j19;
                c11 = 0;
            }
            c10 = c11;
            i20 = i34;
            j10 = j15;
        }
    }

    /* JADX INFO: renamed from: f */
    private int m2319f(byte[] bArr, byte[] bArr2, int[] iArr, short[] sArr, long[] jArr) {
        int i10;
        int i11;
        int i12 = this.f1964b;
        short[] sArr2 = new short[i12 + 1];
        byte b10 = 1;
        sArr2[i12] = 1;
        for (int i13 = 0; i13 < this.f1964b; i13++) {
            sArr2[i13] = AbstractC0577l.m2348d(bArr2, (i13 * 2) + 40, this.f1972j);
        }
        int i14 = 1 << this.f1965c;
        long[] jArr2 = new long[i14];
        for (int i15 = 0; i15 < (1 << this.f1965c); i15++) {
            long j10 = iArr[i15];
            jArr2[i15] = j10;
            long j11 = j10 << 31;
            jArr2[i15] = j11;
            long j12 = j11 | ((long) i15);
            jArr2[i15] = j12;
            jArr2[i15] = j12 & Long.MAX_VALUE;
        }
        m2322i(jArr2, 0, i14);
        for (int i16 = 1; i16 < (1 << this.f1965c); i16++) {
            if ((jArr2[i16 - 1] >> 31) == (jArr2[i16] >> 31)) {
                return -1;
            }
        }
        short[] sArr3 = new short[this.f1963a];
        for (int i17 = 0; i17 < (1 << this.f1965c); i17++) {
            sArr[i17] = (short) (jArr2[i17] & ((long) this.f1972j));
        }
        int i18 = 0;
        while (true) {
            i10 = this.f1963a;
            if (i18 >= i10) {
                break;
            }
            sArr3[i18] = AbstractC0577l.m2345a(sArr[i18], this.f1965c);
            i18++;
        }
        short[] sArr4 = new short[i10];
        m2320g(sArr4, sArr2, sArr3);
        int i19 = 0;
        while (true) {
            i11 = this.f1963a;
            if (i19 >= i11) {
                break;
            }
            sArr4[i19] = this.f1975m.mo2336a(sArr4[i19]);
            i19++;
        }
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f1968f, i11 / 8);
        for (int i20 = 0; i20 < this.f1968f; i20++) {
            for (int i21 = 0; i21 < this.f1963a / 8; i21++) {
                bArr3[i20][i21] = 0;
            }
        }
        int i22 = 0;
        while (i22 < this.f1964b) {
            for (int i23 = 0; i23 < this.f1963a; i23 += 8) {
                int i24 = 0;
                while (true) {
                    int i25 = this.f1965c;
                    if (i24 < i25) {
                        bArr3[(i25 * i22) + i24][i23 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr4[i23 + 7] >>> i24) & 1)) << 1)) | ((sArr4[i23 + 6] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 5] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 4] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 3] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 2] >>> i24) & 1))) << 1)) | ((sArr4[i23 + 1] >>> i24) & 1))) << 1)) | ((sArr4[i23] >>> i24) & 1));
                        i24++;
                    }
                }
            }
            for (int i26 = 0; i26 < this.f1963a; i26++) {
                sArr4[i26] = this.f1975m.mo2337b(sArr4[i26], sArr3[i26]);
            }
            i22++;
        }
        int i27 = 0;
        while (true) {
            int i28 = this.f1968f;
            if (i27 >= i28) {
                if (bArr != null) {
                    if (!this.f1977o) {
                        int i29 = ((this.f1963a - i28) + 7) / 8;
                        int i30 = 0;
                        while (true) {
                            int i31 = this.f1968f;
                            if (i30 >= i31) {
                                break;
                            }
                            System.arraycopy(bArr3[i30], i31 / 8, bArr, i29 * i30, i29);
                            i30++;
                        }
                    } else {
                        int i32 = i28 % 8;
                        if (i32 != 0) {
                            int i33 = 0;
                            int i34 = 0;
                            while (true) {
                                int i35 = this.f1968f;
                                if (i33 >= i35) {
                                    break;
                                }
                                int i36 = (i35 - 1) / 8;
                                while (i36 < (this.f1963a / 8) - 1) {
                                    byte[] bArr4 = bArr3[i33];
                                    int i37 = (bArr4[i36] & 255) >>> i32;
                                    i36++;
                                    bArr[i34] = (byte) ((bArr4[i36] << (8 - i32)) | i37);
                                    i34++;
                                }
                                bArr[i34] = (byte) ((bArr3[i33][i36] & 255) >>> i32);
                                i33++;
                                i34++;
                            }
                        } else {
                            System.arraycopy(bArr3[i22], (i28 - 1) / 8, bArr, 0, this.f1963a / 8);
                        }
                    }
                }
                return 0;
            }
            i22 = i27 >>> 3;
            int i38 = i27 & 7;
            if (this.f1979q && i27 == i28 - 32) {
                if (m2318e(bArr3, sArr, jArr) != 0) {
                    return -1;
                }
            }
            int i39 = i27 + 1;
            for (int i40 = i39; i40 < this.f1968f; i40++) {
                byte b11 = (byte) (-((byte) (((byte) (((byte) (bArr3[i27][i22] ^ bArr3[i40][i22])) >> i38)) & b10)));
                int i41 = 0;
                while (i41 < this.f1963a / 8) {
                    byte[] bArr5 = bArr3[i27];
                    bArr5[i41] = (byte) (bArr5[i41] ^ (bArr3[i40][i41] & b11));
                    i41++;
                    b10 = b10;
                }
            }
            byte b12 = b10;
            if (((bArr3[i27][i22] >> i38) & 1) == 0) {
                return -1;
            }
            for (int i42 = 0; i42 < this.f1968f; i42++) {
                if (i42 != i27) {
                    byte b13 = (byte) (-((byte) (((byte) (bArr3[i42][i22] >> i38)) & 1)));
                    for (int i43 = 0; i43 < this.f1963a / 8; i43++) {
                        byte[] bArr6 = bArr3[i42];
                        bArr6[i43] = (byte) (bArr6[i43] ^ (bArr3[i27][i43] & b13));
                    }
                }
            }
            i27 = i39;
            b10 = b12;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m2320g(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.f1963a; i10++) {
            sArr[i10] = m2317b(sArr2, sArr3[i10]);
        }
    }

    /* JADX INFO: renamed from: h */
    private static long m2321h(short s10, short s11) {
        return -((((long) (s10 ^ s11)) - 1) >>> 63);
    }

    /* JADX INFO: renamed from: i */
    private static void m2322i(long[] jArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < 2) {
            return;
        }
        int i13 = 1;
        while (i13 < i12 - i13) {
            i13 += i13;
        }
        for (int i14 = i13; i14 > 0; i14 >>>= 1) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12 - i14; i16++) {
                if ((i16 & i14) == 0) {
                    int i17 = i10 + i16;
                    int i18 = i17 + i14;
                    long j10 = jArr[i18];
                    long j11 = jArr[i17];
                    long j12 = (j10 ^ j11) & (-((j10 - j11) >>> 63));
                    jArr[i17] = j11 ^ j12;
                    jArr[i18] = jArr[i18] ^ j12;
                }
            }
            for (int i19 = i13; i19 > i14; i19 >>>= 1) {
                while (i15 < i12 - i19) {
                    if ((i15 & i14) == 0) {
                        int i20 = i10 + i15;
                        int i21 = i20 + i14;
                        long j13 = jArr[i21];
                        for (int i22 = i19; i22 > i14; i22 >>>= 1) {
                            int i23 = i20 + i22;
                            long j14 = jArr[i23];
                            long j15 = (-((j14 - j13) >>> 63)) & (j13 ^ j14);
                            j13 ^= j15;
                            jArr[i23] = j14 ^ j15;
                        }
                        jArr[i21] = j13;
                    }
                    i15++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m2323c(byte[] bArr) {
        byte[] bArr2 = new byte[m2324d()];
        int i10 = this.f1965c;
        short[] sArr = new short[1 << i10];
        long[] jArr = {0};
        int[] iArr = new int[1 << i10];
        int i11 = (this.f1963a / 8) + ((1 << i10) * 4);
        byte[] bArr3 = new byte[i11];
        int i12 = ((i11 - 32) - this.f1966d) - ((1 << i10) * 4);
        C8389h c8389h = new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        c8389h.mo4274b((byte) 64);
        c8389h.update(bArr, 0, 32);
        c8389h.mo35283c(bArr3, 0, i11);
        for (int i13 = 0; i13 < (1 << this.f1965c); i13++) {
            iArr[i13] = AbstractC0577l.m2346b(bArr3, (i13 * 4) + i12);
        }
        m2319f(bArr2, bArr, iArr, sArr, jArr);
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    public int m2324d() {
        if (!this.f1977o) {
            return (this.f1968f * this.f1969g) / 8;
        }
        int i10 = this.f1968f;
        return i10 * ((this.f1963a / 8) - ((i10 - 1) / 8));
    }
}
