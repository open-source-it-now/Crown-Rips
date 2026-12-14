package na;

import la.EnumC8226d;
import la.InterfaceC8232j;
import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: na.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8384c implements InterfaceC8232j {

    /* JADX INFO: renamed from: p */
    static final long[] f31756p = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: a */
    protected final EnumC8226d f31757a;

    /* JADX INFO: renamed from: d */
    private long f31760d;

    /* JADX INFO: renamed from: e */
    private long f31761e;

    /* JADX INFO: renamed from: f */
    protected long f31762f;

    /* JADX INFO: renamed from: g */
    protected long f31763g;

    /* JADX INFO: renamed from: h */
    protected long f31764h;

    /* JADX INFO: renamed from: i */
    protected long f31765i;

    /* JADX INFO: renamed from: j */
    protected long f31766j;

    /* JADX INFO: renamed from: k */
    protected long f31767k;

    /* JADX INFO: renamed from: l */
    protected long f31768l;

    /* JADX INFO: renamed from: m */
    protected long f31769m;

    /* JADX INFO: renamed from: o */
    private int f31771o;

    /* JADX INFO: renamed from: b */
    private byte[] f31758b = new byte[8];

    /* JADX INFO: renamed from: n */
    private long[] f31770n = new long[80];

    /* JADX INFO: renamed from: c */
    private int f31759c = 0;

    protected AbstractC8384c(EnumC8226d enumC8226d) {
        this.f31757a = enumC8226d;
        mo36242q();
    }

    /* JADX INFO: renamed from: f */
    private long m36231f(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    /* JADX INFO: renamed from: g */
    private long m36232g(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    /* JADX INFO: renamed from: h */
    private long m36233h(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    /* JADX INFO: renamed from: i */
    private long m36234i(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    /* JADX INFO: renamed from: j */
    private long m36235j(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    /* JADX INFO: renamed from: k */
    private long m36236k(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    /* JADX INFO: renamed from: l */
    private void m36237l() {
        long j10 = this.f31760d;
        if (j10 > 2305843009213693951L) {
            this.f31761e += j10 >>> 61;
            this.f31760d = j10 & 2305843009213693951L;
        }
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: b */
    public void mo4274b(byte b10) {
        byte[] bArr = this.f31758b;
        int i10 = this.f31759c;
        int i11 = i10 + 1;
        this.f31759c = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            m36241p(bArr, 0);
            this.f31759c = 0;
        }
        this.f31760d++;
    }

    /* JADX INFO: renamed from: m */
    public void m36238m() {
        m36237l();
        long j10 = this.f31760d << 3;
        long j11 = this.f31761e;
        byte b10 = -128;
        while (true) {
            mo4274b(b10);
            if (this.f31759c == 0) {
                m36240o(j10, j11);
                m36239n();
                return;
            }
            b10 = 0;
        }
    }

    /* JADX INFO: renamed from: n */
    protected void m36239n() {
        m36237l();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f31770n;
            long jM36234i = m36234i(jArr[i10 - 2]);
            long[] jArr2 = this.f31770n;
            jArr[i10] = jM36234i + jArr2[i10 - 7] + m36233h(jArr2[i10 - 15]) + this.f31770n[i10 - 16];
        }
        long j10 = this.f31762f;
        long j11 = this.f31763g;
        long j12 = this.f31764h;
        long j13 = this.f31765i;
        long j14 = this.f31766j;
        long j15 = j13;
        long j16 = this.f31767k;
        int i11 = 0;
        int i12 = 0;
        long j17 = j12;
        long j18 = this.f31768l;
        long j19 = this.f31769m;
        long jM36235j = j10;
        long j20 = j14;
        long j21 = j11;
        while (i11 < 10) {
            long j22 = j16;
            long j23 = j20;
            long j24 = j18;
            long jM36236k = m36236k(j20) + m36231f(j20, j22, j18);
            long[] jArr3 = f31756p;
            int i13 = i12 + 1;
            long j25 = j19 + jM36236k + jArr3[i12] + this.f31770n[i12];
            long j26 = j15 + j25;
            long j27 = jM36235j;
            long j28 = j21;
            long j29 = j17;
            long jM36235j2 = j25 + m36235j(jM36235j) + m36232g(j27, j28, j29);
            int i14 = i12 + 2;
            long jM36236k2 = j24 + m36236k(j26) + m36231f(j26, j23, j22) + jArr3[i13] + this.f31770n[i13];
            long j30 = j29 + jM36236k2;
            long jM36235j3 = jM36236k2 + m36235j(jM36235j2) + m36232g(jM36235j2, j27, j28);
            int i15 = i12 + 3;
            long jM36236k3 = j22 + m36236k(j30) + m36231f(j30, j26, j23) + jArr3[i14] + this.f31770n[i14];
            long j31 = j28 + jM36236k3;
            long jM36235j4 = jM36236k3 + m36235j(jM36235j3) + m36232g(jM36235j3, jM36235j2, j27);
            int i16 = i12 + 4;
            long jM36236k4 = j23 + m36236k(j31) + m36231f(j31, j30, j26) + jArr3[i15] + this.f31770n[i15];
            long j32 = j27 + jM36236k4;
            long jM36235j5 = jM36236k4 + m36235j(jM36235j4) + m36232g(jM36235j4, jM36235j3, jM36235j2);
            int i17 = i12 + 5;
            long jM36236k5 = j26 + m36236k(j32) + m36231f(j32, j31, j30) + jArr3[i16] + this.f31770n[i16];
            long j33 = jM36235j2 + jM36236k5;
            long jM36235j6 = jM36236k5 + m36235j(jM36235j5) + m36232g(jM36235j5, jM36235j4, jM36235j3);
            int i18 = i12 + 6;
            long jM36236k6 = j30 + m36236k(j33) + m36231f(j33, j32, j31) + jArr3[i17] + this.f31770n[i17];
            long j34 = jM36235j3 + jM36236k6;
            long jM36235j7 = jM36236k6 + m36235j(jM36235j6) + m36232g(jM36235j6, jM36235j5, jM36235j4);
            int i19 = i12 + 7;
            long jM36236k7 = j31 + m36236k(j34) + m36231f(j34, j33, j32) + jArr3[i18] + this.f31770n[i18];
            long j35 = jM36235j4 + jM36236k7;
            long jM36235j8 = jM36236k7 + m36235j(jM36235j7) + m36232g(jM36235j7, jM36235j6, jM36235j5);
            i12 += 8;
            long jM36236k8 = j32 + m36236k(j35) + m36231f(j35, j34, j33) + jArr3[i19] + this.f31770n[i19];
            long j36 = jM36235j5 + jM36236k8;
            jM36235j = jM36236k8 + m36235j(jM36235j8) + m36232g(jM36235j8, jM36235j7, jM36235j6);
            i11++;
            j21 = jM36235j8;
            j20 = j36;
            j17 = jM36235j7;
            j19 = j33;
            j16 = j35;
            j18 = j34;
            j15 = jM36235j6;
        }
        this.f31762f += jM36235j;
        this.f31763g += j21;
        this.f31764h += j17;
        this.f31765i += j15;
        this.f31766j += j20;
        this.f31767k += j16;
        this.f31768l += j18;
        this.f31769m += j19;
        this.f31771o = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            this.f31770n[i20] = 0;
        }
    }

    /* JADX INFO: renamed from: o */
    protected void m36240o(long j10, long j11) {
        if (this.f31771o > 14) {
            m36239n();
        }
        long[] jArr = this.f31770n;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    /* JADX INFO: renamed from: p */
    protected void m36241p(byte[] bArr, int i10) {
        this.f31770n[this.f31771o] = AbstractC9176g.m39395b(bArr, i10);
        int i11 = this.f31771o + 1;
        this.f31771o = i11;
        if (i11 == 16) {
            m36239n();
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo36242q() {
        this.f31760d = 0L;
        this.f31761e = 0L;
        int i10 = 0;
        this.f31759c = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f31758b;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f31771o = 0;
        while (true) {
            long[] jArr = this.f31770n;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    @Override // la.InterfaceC8232j
    public void update(byte[] bArr, int i10, int i11) {
        while (this.f31759c != 0 && i11 > 0) {
            mo4274b(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 >= this.f31758b.length) {
            m36241p(bArr, i10);
            byte[] bArr2 = this.f31758b;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f31760d += (long) bArr2.length;
        }
        while (i11 > 0) {
            mo4274b(bArr[i10]);
            i10++;
            i11--;
        }
    }
}
