package p227Sa;

/* JADX INFO: renamed from: Sa.a */
/* JADX INFO: loaded from: classes.dex */
class C2346a {

    /* JADX INFO: renamed from: a */
    private final int f8059a;

    /* JADX INFO: renamed from: b */
    private final int f8060b;

    /* JADX INFO: renamed from: c */
    private final int f8061c;

    /* JADX INFO: renamed from: d */
    private final int f8062d;

    /* JADX INFO: renamed from: e */
    private final int f8063e;

    /* JADX INFO: renamed from: f */
    private final C2347b f8064f;

    /* JADX INFO: renamed from: g */
    private final C2353h f8065g;

    public C2346a(C2347b c2347b) {
        this.f8064f = c2347b;
        this.f8063e = c2347b.m9205d();
        int iM9206e = c2347b.m9206e();
        this.f8062d = iM9206e;
        this.f8059a = iM9206e << 1;
        int i10 = iM9206e >> 2;
        this.f8060b = i10;
        this.f8061c = (i10 * 2) - 1;
        this.f8065g = c2347b.m9208g();
    }
}
