package p095Ha;

import la.InterfaceC8239q;

/* JADX INFO: renamed from: Ha.a */
/* JADX INFO: loaded from: classes.dex */
class C0890a {

    /* JADX INFO: renamed from: a */
    private final int f2850a;

    /* JADX INFO: renamed from: b */
    private final int f2851b;

    /* JADX INFO: renamed from: c */
    private final int f2852c;

    /* JADX INFO: renamed from: d */
    private final int f2853d;

    /* JADX INFO: renamed from: e */
    private final int f2854e;

    /* JADX INFO: renamed from: f */
    private final int f2855f;

    /* JADX INFO: renamed from: g */
    private final int f2856g;

    /* JADX INFO: renamed from: h */
    private final short[] f2857h;

    /* JADX INFO: renamed from: i */
    private final int f2858i;

    /* JADX INFO: renamed from: j */
    private final int f2859j;

    /* JADX INFO: renamed from: k */
    private final int f2860k;

    /* JADX INFO: renamed from: l */
    private final int f2861l;

    /* JADX INFO: renamed from: m */
    private final int f2862m;

    /* JADX INFO: renamed from: n */
    private final int f2863n;

    /* JADX INFO: renamed from: o */
    private final int f2864o;

    /* JADX INFO: renamed from: p */
    private final int f2865p;

    /* JADX INFO: renamed from: q */
    private final int f2866q;

    /* JADX INFO: renamed from: r */
    private final int f2867r;

    /* JADX INFO: renamed from: s */
    private final int f2868s;

    /* JADX INFO: renamed from: t */
    private final int f2869t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC8239q f2870u;

    /* JADX INFO: renamed from: v */
    private final AbstractC0892c f2871v;

    public C0890a(int i10, int i11, int i12, short[] sArr, InterfaceC8239q interfaceC8239q, AbstractC0892c abstractC0892c) {
        this.f2852c = i10;
        this.f2850a = i11;
        this.f2851b = 1 << i11;
        this.f2853d = i12;
        int i13 = i12 * 64;
        this.f2858i = i13;
        this.f2859j = i13;
        this.f2860k = i13;
        this.f2861l = i13;
        this.f2862m = i13;
        this.f2863n = i13;
        this.f2864o = i13 / 8;
        this.f2865p = i13 / 8;
        int i14 = i13 / 8;
        this.f2866q = i14;
        this.f2867r = i13 / 8;
        int i15 = i13 / 8;
        this.f2868s = i15;
        this.f2869t = i13 / 8;
        int i16 = ((i11 * i10) * 8) / 8;
        this.f2856g = ((i11 * 64) / 8) + i16;
        int i17 = i16 + 16;
        this.f2855f = i17;
        this.f2854e = i14 + i17 + (i10 * 16) + i15;
        this.f2857h = sArr;
        this.f2870u = interfaceC8239q;
        this.f2871v = abstractC0892c;
    }
}
