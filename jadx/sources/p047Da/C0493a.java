package p047Da;

/* JADX INFO: renamed from: Da.a */
/* JADX INFO: loaded from: classes.dex */
class C0493a {

    /* JADX INFO: renamed from: a */
    private int f1597a;

    /* JADX INFO: renamed from: b */
    private int f1598b;

    /* JADX INFO: renamed from: c */
    private int f1599c;

    /* JADX INFO: renamed from: d */
    private int f1600d;

    /* JADX INFO: renamed from: e */
    private int f1601e;

    /* JADX INFO: renamed from: f */
    private int f1602f;

    /* JADX INFO: renamed from: g */
    private final C0498f f1603g;

    /* JADX INFO: renamed from: h */
    private int f1604h;

    /* JADX INFO: renamed from: i */
    private int f1605i;

    /* JADX INFO: renamed from: j */
    private int f1606j;

    public C0493a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f1597a = i10;
        this.f1598b = i11;
        this.f1600d = i12;
        this.f1601e = i14;
        this.f1602f = i15;
        this.f1599c = i11 / 2;
        this.f1604h = i13 / 8;
        this.f1605i = (i10 + 7) >>> 3;
        this.f1606j = ((i10 * 2) + 7) >>> 3;
        this.f1603g = new C0498f(i10);
    }
}
