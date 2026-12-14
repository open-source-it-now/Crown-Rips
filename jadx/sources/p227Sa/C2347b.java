package p227Sa;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: Sa.b */
/* JADX INFO: loaded from: classes.dex */
class C2347b {

    /* JADX INFO: renamed from: a */
    private final int f8066a;

    /* JADX INFO: renamed from: b */
    private final int f8067b;

    /* JADX INFO: renamed from: c */
    private final int f8068c;

    /* JADX INFO: renamed from: d */
    private final int f8069d;

    /* JADX INFO: renamed from: e */
    private final int f8070e;

    /* JADX INFO: renamed from: f */
    private final int f8071f;

    /* JADX INFO: renamed from: g */
    private final int f8072g;

    /* JADX INFO: renamed from: h */
    private final int f8073h;

    /* JADX INFO: renamed from: i */
    private final int f8074i;

    /* JADX INFO: renamed from: j */
    private final int f8075j;

    /* JADX INFO: renamed from: k */
    private final int f8076k;

    /* JADX INFO: renamed from: l */
    private final int f8077l;

    /* JADX INFO: renamed from: m */
    private final int f8078m;

    /* JADX INFO: renamed from: n */
    private final int f8079n;

    /* JADX INFO: renamed from: o */
    private final int f8080o;

    /* JADX INFO: renamed from: p */
    private final int f8081p;

    /* JADX INFO: renamed from: q */
    private final int f8082q;

    /* JADX INFO: renamed from: r */
    private final int f8083r;

    /* JADX INFO: renamed from: s */
    private final C2353h f8084s;

    /* JADX INFO: renamed from: t */
    private final C2346a f8085t;

    /* JADX INFO: renamed from: u */
    private final boolean f8086u;

    /* JADX INFO: renamed from: v */
    protected final boolean f8087v;

    /* JADX INFO: renamed from: w */
    protected final AbstractC2352g f8088w;

    public C2347b(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        this.f8081p = i11;
        this.f8086u = z10;
        this.f8087v = z11;
        this.f8066a = i10;
        if (i10 == 2) {
            this.f8067b = 10;
            this.f8068c = 3;
        } else {
            if (i10 == 3) {
                this.f8067b = 8;
                i12 = 4;
            } else {
                i12 = 6;
                this.f8067b = 6;
            }
            this.f8068c = i12;
        }
        this.f8088w = z10 ? new AbstractC2352g.a() : new AbstractC2352g.b();
        if (z11) {
            this.f8070e = 12;
            this.f8069d = 64;
        } else {
            this.f8070e = 13;
            this.f8069d = (this.f8067b * UserVerificationMethods.USER_VERIFY_HANDPRINT) / 8;
        }
        int i13 = this.f8070e;
        int i14 = (i13 * UserVerificationMethods.USER_VERIFY_HANDPRINT) / 8;
        this.f8071f = i14;
        int i15 = i14 * i10;
        this.f8072g = i15;
        this.f8073h = 320;
        int i16 = i10 * 320;
        this.f8074i = i16;
        int i17 = this.f8068c;
        int i18 = (i17 * UserVerificationMethods.USER_VERIFY_HANDPRINT) / 8;
        this.f8075j = i18;
        int i19 = i16 + 32;
        this.f8076k = i19;
        this.f8077l = i15;
        this.f8078m = i19;
        this.f8079n = i15 + i19 + 64;
        this.f8080o = i16 + i18;
        this.f8082q = 1 << (i13 - 11);
        this.f8083r = (256 - (1 << (9 - i17))) + (1 << (i13 - 11));
        this.f8084s = new C2353h(this);
        this.f8085t = new C2346a(this);
    }

    /* JADX INFO: renamed from: a */
    public int m9202a() {
        return 10;
    }

    /* JADX INFO: renamed from: b */
    public int m9203b() {
        return this.f8068c;
    }

    /* JADX INFO: renamed from: c */
    public int m9204c() {
        return 32;
    }

    /* JADX INFO: renamed from: d */
    public int m9205d() {
        return this.f8066a;
    }

    /* JADX INFO: renamed from: e */
    public int m9206e() {
        return UserVerificationMethods.USER_VERIFY_HANDPRINT;
    }

    /* JADX INFO: renamed from: f */
    public int m9207f() {
        return this.f8071f;
    }

    /* JADX INFO: renamed from: g */
    public C2353h m9208g() {
        return this.f8084s;
    }
}
