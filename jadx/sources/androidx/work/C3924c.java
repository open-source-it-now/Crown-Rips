package androidx.work;

/* JADX INFO: renamed from: androidx.work.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3924c {

    /* JADX INFO: renamed from: i */
    public static final C3924c f16055i = new a().m17826a();

    /* JADX INFO: renamed from: a */
    private EnumC3954n f16056a;

    /* JADX INFO: renamed from: b */
    private boolean f16057b;

    /* JADX INFO: renamed from: c */
    private boolean f16058c;

    /* JADX INFO: renamed from: d */
    private boolean f16059d;

    /* JADX INFO: renamed from: e */
    private boolean f16060e;

    /* JADX INFO: renamed from: f */
    private long f16061f;

    /* JADX INFO: renamed from: g */
    private long f16062g;

    /* JADX INFO: renamed from: h */
    private C3925d f16063h;

    /* JADX INFO: renamed from: androidx.work.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        boolean f16064a = false;

        /* JADX INFO: renamed from: b */
        boolean f16065b = false;

        /* JADX INFO: renamed from: c */
        EnumC3954n f16066c = EnumC3954n.NOT_REQUIRED;

        /* JADX INFO: renamed from: d */
        boolean f16067d = false;

        /* JADX INFO: renamed from: e */
        boolean f16068e = false;

        /* JADX INFO: renamed from: f */
        long f16069f = -1;

        /* JADX INFO: renamed from: g */
        long f16070g = -1;

        /* JADX INFO: renamed from: h */
        C3925d f16071h = new C3925d();

        /* JADX INFO: renamed from: a */
        public C3924c m17826a() {
            return new C3924c(this);
        }

        /* JADX INFO: renamed from: b */
        public a m17827b(EnumC3954n enumC3954n) {
            this.f16066c = enumC3954n;
            return this;
        }
    }

    public C3924c() {
        this.f16056a = EnumC3954n.NOT_REQUIRED;
        this.f16061f = -1L;
        this.f16062g = -1L;
        this.f16063h = new C3925d();
    }

    /* JADX INFO: renamed from: a */
    public C3925d m17809a() {
        return this.f16063h;
    }

    /* JADX INFO: renamed from: b */
    public EnumC3954n m17810b() {
        return this.f16056a;
    }

    /* JADX INFO: renamed from: c */
    public long m17811c() {
        return this.f16061f;
    }

    /* JADX INFO: renamed from: d */
    public long m17812d() {
        return this.f16062g;
    }

    /* JADX INFO: renamed from: e */
    public boolean m17813e() {
        return this.f16063h.m17830c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3924c.class != obj.getClass()) {
            return false;
        }
        C3924c c3924c = (C3924c) obj;
        if (this.f16057b == c3924c.f16057b && this.f16058c == c3924c.f16058c && this.f16059d == c3924c.f16059d && this.f16060e == c3924c.f16060e && this.f16061f == c3924c.f16061f && this.f16062g == c3924c.f16062g && this.f16056a == c3924c.f16056a) {
            return this.f16063h.equals(c3924c.f16063h);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m17814f() {
        return this.f16059d;
    }

    /* JADX INFO: renamed from: g */
    public boolean m17815g() {
        return this.f16057b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m17816h() {
        return this.f16058c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f16056a.hashCode() * 31) + (this.f16057b ? 1 : 0)) * 31) + (this.f16058c ? 1 : 0)) * 31) + (this.f16059d ? 1 : 0)) * 31) + (this.f16060e ? 1 : 0)) * 31;
        long j10 = this.f16061f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f16062g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f16063h.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m17817i() {
        return this.f16060e;
    }

    /* JADX INFO: renamed from: j */
    public void m17818j(C3925d c3925d) {
        this.f16063h = c3925d;
    }

    /* JADX INFO: renamed from: k */
    public void m17819k(EnumC3954n enumC3954n) {
        this.f16056a = enumC3954n;
    }

    /* JADX INFO: renamed from: l */
    public void m17820l(boolean z10) {
        this.f16059d = z10;
    }

    /* JADX INFO: renamed from: m */
    public void m17821m(boolean z10) {
        this.f16057b = z10;
    }

    /* JADX INFO: renamed from: n */
    public void m17822n(boolean z10) {
        this.f16058c = z10;
    }

    /* JADX INFO: renamed from: o */
    public void m17823o(boolean z10) {
        this.f16060e = z10;
    }

    /* JADX INFO: renamed from: p */
    public void m17824p(long j10) {
        this.f16061f = j10;
    }

    /* JADX INFO: renamed from: q */
    public void m17825q(long j10) {
        this.f16062g = j10;
    }

    C3924c(a aVar) {
        this.f16056a = EnumC3954n.NOT_REQUIRED;
        this.f16061f = -1L;
        this.f16062g = -1L;
        this.f16063h = new C3925d();
        this.f16057b = aVar.f16064a;
        this.f16058c = aVar.f16065b;
        this.f16056a = aVar.f16066c;
        this.f16059d = aVar.f16067d;
        this.f16060e = aVar.f16068e;
        this.f16063h = aVar.f16071h;
        this.f16061f = aVar.f16069f;
        this.f16062g = aVar.f16070g;
    }

    public C3924c(C3924c c3924c) {
        this.f16056a = EnumC3954n.NOT_REQUIRED;
        this.f16061f = -1L;
        this.f16062g = -1L;
        this.f16063h = new C3925d();
        this.f16057b = c3924c.f16057b;
        this.f16058c = c3924c.f16058c;
        this.f16056a = c3924c.f16056a;
        this.f16059d = c3924c.f16059d;
        this.f16060e = c3924c.f16060e;
        this.f16063h = c3924c.f16063h;
    }
}
