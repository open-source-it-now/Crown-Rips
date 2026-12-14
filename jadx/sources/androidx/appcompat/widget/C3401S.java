package androidx.appcompat.widget;

/* JADX INFO: renamed from: androidx.appcompat.widget.S */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3401S {

    /* JADX INFO: renamed from: a */
    private int f12496a = 0;

    /* JADX INFO: renamed from: b */
    private int f12497b = 0;

    /* JADX INFO: renamed from: c */
    private int f12498c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    private int f12499d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e */
    private int f12500e = 0;

    /* JADX INFO: renamed from: f */
    private int f12501f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f12502g = false;

    /* JADX INFO: renamed from: h */
    private boolean f12503h = false;

    C3401S() {
    }

    /* JADX INFO: renamed from: a */
    public int m13569a() {
        return this.f12502g ? this.f12496a : this.f12497b;
    }

    /* JADX INFO: renamed from: b */
    public int m13570b() {
        return this.f12496a;
    }

    /* JADX INFO: renamed from: c */
    public int m13571c() {
        return this.f12497b;
    }

    /* JADX INFO: renamed from: d */
    public int m13572d() {
        return this.f12502g ? this.f12497b : this.f12496a;
    }

    /* JADX INFO: renamed from: e */
    public void m13573e(int i10, int i11) {
        this.f12503h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f12500e = i10;
            this.f12496a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f12501f = i11;
            this.f12497b = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m13574f(boolean z10) {
        if (z10 == this.f12502g) {
            return;
        }
        this.f12502g = z10;
        if (!this.f12503h) {
            this.f12496a = this.f12500e;
            this.f12497b = this.f12501f;
            return;
        }
        if (z10) {
            int i10 = this.f12499d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f12500e;
            }
            this.f12496a = i10;
            int i11 = this.f12498c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f12501f;
            }
            this.f12497b = i11;
            return;
        }
        int i12 = this.f12498c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f12500e;
        }
        this.f12496a = i12;
        int i13 = this.f12499d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f12501f;
        }
        this.f12497b = i13;
    }

    /* JADX INFO: renamed from: g */
    public void m13575g(int i10, int i11) {
        this.f12498c = i10;
        this.f12499d = i11;
        this.f12503h = true;
        if (this.f12502g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f12496a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f12497b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f12496a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f12497b = i11;
        }
    }
}
