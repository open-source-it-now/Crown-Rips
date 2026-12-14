package na;

import com.facebook.imageutils.JfifUtil;
import la.AbstractC8229g;
import la.EnumC8226d;
import la.InterfaceC8225c;
import la.InterfaceC8232j;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: na.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8383b implements InterfaceC8232j {

    /* JADX INFO: renamed from: h */
    private static long[] f31748h = {1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};

    /* JADX INFO: renamed from: a */
    protected final EnumC8226d f31749a;

    /* JADX INFO: renamed from: b */
    protected long[] f31750b = new long[25];

    /* JADX INFO: renamed from: c */
    protected byte[] f31751c = new byte[JfifUtil.MARKER_SOFn];

    /* JADX INFO: renamed from: d */
    protected int f31752d;

    /* JADX INFO: renamed from: e */
    protected int f31753e;

    /* JADX INFO: renamed from: f */
    protected int f31754f;

    /* JADX INFO: renamed from: g */
    protected boolean f31755g;

    public AbstractC8383b(int i10, EnumC8226d enumC8226d) {
        this.f31749a = enumC8226d;
        m36222m(i10);
        AbstractC8229g.m35275a(mo36228l());
    }

    /* JADX INFO: renamed from: f */
    private void m36219f(byte[] bArr, int i10) {
        int i11 = this.f31752d >>> 6;
        for (int i12 = 0; i12 < i11; i12++) {
            long[] jArr = this.f31750b;
            jArr[i12] = jArr[i12] ^ AbstractC9176g.m39399f(bArr, i10);
            i10 += 8;
        }
        m36221h();
    }

    /* JADX INFO: renamed from: g */
    private void m36220g() {
        m36221h();
        AbstractC9176g.m39403j(this.f31750b, 0, this.f31752d >>> 6, this.f31751c, 0);
        this.f31753e = this.f31752d;
    }

    /* JADX INFO: renamed from: h */
    private void m36221h() {
        long[] jArr = this.f31750b;
        long j10 = jArr[0];
        long j11 = jArr[1];
        char c10 = 2;
        long j12 = jArr[2];
        char c11 = 3;
        long j13 = jArr[3];
        char c12 = 4;
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        long j18 = jArr[8];
        long j19 = jArr[9];
        long j20 = jArr[10];
        long j21 = jArr[11];
        long j22 = jArr[12];
        long j23 = jArr[13];
        long j24 = jArr[14];
        long j25 = jArr[15];
        long j26 = jArr[16];
        long j27 = jArr[17];
        long j28 = jArr[18];
        long j29 = jArr[19];
        long j30 = jArr[20];
        long j31 = jArr[21];
        long j32 = jArr[22];
        long j33 = jArr[23];
        int i10 = 24;
        long j34 = jArr[24];
        int i11 = 0;
        while (i11 < i10) {
            long j35 = (((j10 ^ j15) ^ j20) ^ j25) ^ j30;
            long j36 = (((j11 ^ j16) ^ j21) ^ j26) ^ j31;
            long j37 = (((j12 ^ j17) ^ j22) ^ j27) ^ j32;
            long j38 = (((j13 ^ j18) ^ j23) ^ j28) ^ j33;
            long j39 = (((j14 ^ j19) ^ j24) ^ j29) ^ j34;
            long j40 = ((j36 << 1) | (j36 >>> (-1))) ^ j39;
            long j41 = ((j37 << 1) | (j37 >>> (-1))) ^ j35;
            long j42 = ((j38 << 1) | (j38 >>> (-1))) ^ j36;
            long j43 = ((j39 << 1) | (j39 >>> (-1))) ^ j37;
            long j44 = ((j35 << 1) | (j35 >>> (-1))) ^ j38;
            long j45 = j10 ^ j40;
            long j46 = j15 ^ j40;
            long j47 = j20 ^ j40;
            long j48 = j25 ^ j40;
            long j49 = j30 ^ j40;
            long j50 = j11 ^ j41;
            long j51 = j16 ^ j41;
            long j52 = j21 ^ j41;
            long j53 = j26 ^ j41;
            long j54 = j31 ^ j41;
            long j55 = j12 ^ j42;
            long j56 = j17 ^ j42;
            long j57 = j22 ^ j42;
            long j58 = j27 ^ j42;
            long j59 = j32 ^ j42;
            long j60 = j13 ^ j43;
            long j61 = j18 ^ j43;
            long j62 = j23 ^ j43;
            long j63 = j28 ^ j43;
            long j64 = j33 ^ j43;
            long j65 = j14 ^ j44;
            long j66 = j19 ^ j44;
            long j67 = j24 ^ j44;
            long j68 = j29 ^ j44;
            long j69 = j34 ^ j44;
            long j70 = (j50 << 1) | (j50 >>> 63);
            char c13 = c10;
            long j71 = (j51 << 44) | (j51 >>> 20);
            char c14 = c11;
            long j72 = (j66 << 20) | (j66 >>> 44);
            char c15 = c12;
            long j73 = (j59 << 61) | (j59 >>> c14);
            int i12 = i10;
            long j74 = (j67 << 39) | (j67 >>> 25);
            int i13 = i11;
            long j75 = (j49 << 18) | (j49 >>> 46);
            long[] jArr2 = jArr;
            long j76 = (j55 << 62) | (j55 >>> c13);
            long j77 = (j57 << 43) | (j57 >>> 21);
            long j78 = (j62 << 25) | (j62 >>> 39);
            long j79 = (j68 << 8) | (j68 >>> 56);
            long j80 = (j64 << 56) | (j64 >>> 8);
            long j81 = (j48 << 41) | (j48 >>> 23);
            long j82 = (j65 << 27) | (j65 >>> 37);
            long j83 = (j69 << 14) | (j69 >>> 50);
            long j84 = (j54 << c13) | (j54 >>> 62);
            long j85 = (j61 << 55) | (j61 >>> 9);
            long j86 = (j53 << 45) | (j53 >>> 19);
            long j87 = (j46 << 36) | (j46 >>> 28);
            long j88 = (j60 << 28) | (j60 >>> 36);
            long j89 = (j63 << 21) | (j63 >>> 43);
            long j90 = (j58 << 15) | (j58 >>> 49);
            long j91 = (j52 << 10) | (j52 >>> 54);
            long j92 = (j56 << 6) | (j56 >>> 58);
            long j93 = (j47 << c14) | (j47 >>> 61);
            long j94 = j45 ^ ((~j71) & j77);
            j11 = j71 ^ ((~j77) & j89);
            long j95 = j77 ^ ((~j89) & j83);
            long j96 = ((~j83) & j45) ^ j89;
            long j97 = j83 ^ (j71 & (~j45));
            long j98 = j88 ^ ((~j72) & j93);
            long j99 = ((~j93) & j86) ^ j72;
            long j100 = ((~j86) & j73) ^ j93;
            j18 = j86 ^ ((~j73) & j88);
            long j101 = ((~j88) & j72) ^ j73;
            j20 = j70 ^ ((~j92) & j78);
            long j102 = ((~j78) & j79) ^ j92;
            long j103 = ((~j79) & j75) ^ j78;
            long j104 = j79 ^ ((~j75) & j70);
            long j105 = ((~j70) & j92) ^ j75;
            long j106 = j82 ^ ((~j87) & j91);
            long j107 = ((~j91) & j90) ^ j87;
            long j108 = j91 ^ ((~j90) & j80);
            j28 = j90 ^ ((~j80) & j82);
            long j109 = j80 ^ ((~j82) & j87);
            long j110 = j76 ^ ((~j85) & j74);
            long j111 = j85 ^ ((~j74) & j81);
            long j112 = j74 ^ ((~j81) & j84);
            j33 = j81 ^ ((~j84) & j76);
            long j113 = j84 ^ ((~j76) & j85);
            j10 = j94 ^ f31748h[i13];
            i11 = i13 + 1;
            j16 = j99;
            j22 = j103;
            j24 = j105;
            j23 = j104;
            j17 = j100;
            c12 = c15;
            j13 = j96;
            j30 = j110;
            j29 = j109;
            c11 = c14;
            j26 = j107;
            j21 = j102;
            j31 = j111;
            j32 = j112;
            j19 = j101;
            j27 = j108;
            j25 = j106;
            j14 = j97;
            j15 = j98;
            j12 = j95;
            c10 = c13;
            j34 = j113;
            jArr = jArr2;
            i10 = i12;
        }
        long[] jArr3 = jArr;
        jArr3[0] = j10;
        jArr3[1] = j11;
        jArr3[c10] = j12;
        jArr3[c11] = j13;
        jArr3[c12] = j14;
        jArr3[5] = j15;
        jArr3[6] = j16;
        jArr3[7] = j17;
        jArr3[8] = j18;
        jArr3[9] = j19;
        jArr3[10] = j20;
        jArr3[11] = j21;
        jArr3[12] = j22;
        jArr3[13] = j23;
        jArr3[14] = j24;
        jArr3[15] = j25;
        jArr3[16] = j26;
        jArr3[17] = j27;
        jArr3[18] = j28;
        jArr3[19] = j29;
        jArr3[20] = j30;
        jArr3[21] = j31;
        jArr3[22] = j32;
        jArr3[23] = j33;
        jArr3[i10] = j34;
    }

    /* JADX INFO: renamed from: m */
    private void m36222m(int i10) {
        if (i10 != 128 && i10 != 224 && i10 != 256 && i10 != 288 && i10 != 384 && i10 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        m36223n(1600 - (i10 << 1));
    }

    /* JADX INFO: renamed from: n */
    private void m36223n(int i10) {
        if (i10 <= 0 || i10 >= 1600 || i10 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.f31752d = i10;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f31750b;
            if (i11 >= jArr.length) {
                AbstractC9170a.m39381o(this.f31751c, (byte) 0);
                this.f31753e = 0;
                this.f31755g = false;
                this.f31754f = (1600 - i10) / 2;
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m36224o() {
        byte[] bArr = this.f31751c;
        int i10 = this.f31753e;
        int i11 = i10 >>> 3;
        bArr[i11] = (byte) (bArr[i11] | ((byte) (1 << (i10 & 7))));
        int i12 = i10 + 1;
        this.f31753e = i12;
        if (i12 == this.f31752d) {
            m36219f(bArr, 0);
        } else {
            int i13 = i12 >>> 6;
            int i14 = i12 & 63;
            int i15 = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                long[] jArr = this.f31750b;
                jArr[i16] = jArr[i16] ^ AbstractC9176g.m39399f(this.f31751c, i15);
                i15 += 8;
            }
            if (i14 > 0) {
                long[] jArr2 = this.f31750b;
                jArr2[i13] = (((1 << i14) - 1) & AbstractC9176g.m39399f(this.f31751c, i15)) ^ jArr2[i13];
            }
        }
        long[] jArr3 = this.f31750b;
        int i17 = (this.f31752d - 1) >>> 6;
        jArr3[i17] = jArr3[i17] ^ Long.MIN_VALUE;
        this.f31753e = 0;
        this.f31755g = true;
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: a */
    public int mo4273a(byte[] bArr, int i10) {
        m36230q(bArr, i10, this.f31754f);
        m36229p();
        return mo4276e();
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: b */
    public void mo4274b(byte b10) {
        m36225i(b10);
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: e */
    public int mo4276e() {
        return this.f31754f / 8;
    }

    /* JADX INFO: renamed from: i */
    protected void m36225i(byte b10) {
        int i10 = this.f31753e;
        if (i10 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f31755g) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        byte[] bArr = this.f31751c;
        bArr[i10 >>> 3] = b10;
        int i11 = i10 + 8;
        this.f31753e = i11;
        if (i11 == this.f31752d) {
            m36219f(bArr, 0);
            this.f31753e = 0;
        }
    }

    /* JADX INFO: renamed from: j */
    protected void m36226j(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        int i14 = this.f31753e;
        if (i14 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f31755g) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i15 = i14 >>> 3;
        int i16 = this.f31752d >>> 3;
        int i17 = i16 - i15;
        if (i11 < i17) {
            System.arraycopy(bArr, i10, this.f31751c, i15, i11);
            i13 = this.f31753e + (i11 << 3);
        } else {
            if (i15 > 0) {
                System.arraycopy(bArr, i10, this.f31751c, i15, i17);
                m36219f(this.f31751c, 0);
            } else {
                i17 = 0;
            }
            while (true) {
                i12 = i11 - i17;
                if (i12 < i16) {
                    break;
                }
                m36219f(bArr, i10 + i17);
                i17 += i16;
            }
            System.arraycopy(bArr, i10 + i17, this.f31751c, 0, i12);
            i13 = i12 << 3;
        }
        this.f31753e = i13;
    }

    /* JADX INFO: renamed from: k */
    protected void m36227k(int i10, int i11) {
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i12 = this.f31753e;
        if (i12 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f31755g) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        this.f31751c[i12 >>> 3] = (byte) (i10 & ((1 << i11) - 1));
        this.f31753e = i12 + i11;
    }

    /* JADX INFO: renamed from: l */
    protected InterfaceC8225c mo36228l() {
        return AbstractC8390i.m36255a(this, mo4276e() * 8, this.f31749a);
    }

    /* JADX INFO: renamed from: p */
    public void m36229p() {
        m36222m(this.f31754f);
    }

    /* JADX INFO: renamed from: q */
    protected void m36230q(byte[] bArr, int i10, long j10) {
        if (!this.f31755g) {
            m36224o();
        }
        long j11 = 0;
        if (j10 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j11 < j10) {
            if (this.f31753e == 0) {
                m36220g();
            }
            int iMin = (int) Math.min(this.f31753e, j10 - j11);
            System.arraycopy(this.f31751c, (this.f31752d - this.f31753e) / 8, bArr, ((int) (j11 / 8)) + i10, iMin / 8);
            this.f31753e -= iMin;
            j11 += (long) iMin;
        }
    }

    @Override // la.InterfaceC8232j
    public void update(byte[] bArr, int i10, int i11) {
        m36226j(bArr, i10, i11);
    }
}
