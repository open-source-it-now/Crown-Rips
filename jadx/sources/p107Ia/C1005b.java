package p107Ia;

/* JADX INFO: renamed from: Ia.b */
/* JADX INFO: loaded from: classes.dex */
class C1005b {

    /* JADX INFO: renamed from: C */
    private int[] f3275C;

    /* JADX INFO: renamed from: E */
    private long f3277E;

    /* JADX INFO: renamed from: F */
    private C1004a f3278F;

    /* JADX INFO: renamed from: a */
    private int f3279a;

    /* JADX INFO: renamed from: b */
    private int f3280b;

    /* JADX INFO: renamed from: c */
    private int f3281c;

    /* JADX INFO: renamed from: d */
    private int f3282d;

    /* JADX INFO: renamed from: e */
    private int f3283e;

    /* JADX INFO: renamed from: f */
    private int f3284f;

    /* JADX INFO: renamed from: g */
    private int f3285g;

    /* JADX INFO: renamed from: h */
    private int f3286h;

    /* JADX INFO: renamed from: i */
    private int f3287i;

    /* JADX INFO: renamed from: j */
    private int f3288j;

    /* JADX INFO: renamed from: k */
    private int f3289k;

    /* JADX INFO: renamed from: l */
    private int f3290l;

    /* JADX INFO: renamed from: p */
    private int f3294p;

    /* JADX INFO: renamed from: q */
    private int f3295q;

    /* JADX INFO: renamed from: r */
    private int f3296r;

    /* JADX INFO: renamed from: s */
    private int f3297s;

    /* JADX INFO: renamed from: t */
    private int f3298t;

    /* JADX INFO: renamed from: u */
    private int f3299u;

    /* JADX INFO: renamed from: v */
    private int f3300v;

    /* JADX INFO: renamed from: w */
    private int f3301w;

    /* JADX INFO: renamed from: x */
    private int f3302x;

    /* JADX INFO: renamed from: m */
    private int f3291m = 40;

    /* JADX INFO: renamed from: n */
    private byte f3292n = 3;

    /* JADX INFO: renamed from: o */
    private byte f3293o = 4;

    /* JADX INFO: renamed from: y */
    private int f3303y = 5;

    /* JADX INFO: renamed from: z */
    private int f3304z = 4;

    /* JADX INFO: renamed from: A */
    private int f3273A = 16;

    /* JADX INFO: renamed from: B */
    private int f3274B = 2;

    /* JADX INFO: renamed from: D */
    private int f3276D = 64;

    public C1005b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr) {
        this.f3279a = i10;
        this.f3282d = i13;
        this.f3283e = i15;
        this.f3284f = i16;
        this.f3285g = i17;
        this.f3286h = i18;
        this.f3280b = i11;
        this.f3281c = i12;
        int i21 = i11 * i12;
        this.f3295q = i21;
        this.f3275C = iArr;
        this.f3287i = i14;
        this.f3288j = i19;
        this.f3289k = i20;
        this.f3290l = (int) Math.ceil(i12 / 128);
        this.f3294p = AbstractC1010g.m3866b(i10);
        this.f3297s = i13;
        this.f3296r = AbstractC1010g.m3865a(i10);
        this.f3298t = AbstractC1010g.m3866b(i13);
        this.f3299u = AbstractC1010g.m3866b(i11);
        this.f3300v = AbstractC1010g.m3865a(i21);
        this.f3301w = AbstractC1010g.m3866b(i21);
        this.f3302x = AbstractC1010g.m3866b(i11);
        long j10 = (1 << ((int) (((long) i10) % 64))) - 1;
        this.f3277E = j10;
        this.f3278F = new C1004a(this.f3296r, i10, j10);
    }
}
