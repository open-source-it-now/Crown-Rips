package p564u;

import java.util.ArrayList;

/* JADX INFO: renamed from: u.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9076c {

    /* JADX INFO: renamed from: a */
    protected C9078e f33960a;

    /* JADX INFO: renamed from: b */
    protected C9078e f33961b;

    /* JADX INFO: renamed from: c */
    protected C9078e f33962c;

    /* JADX INFO: renamed from: d */
    protected C9078e f33963d;

    /* JADX INFO: renamed from: e */
    protected C9078e f33964e;

    /* JADX INFO: renamed from: f */
    protected C9078e f33965f;

    /* JADX INFO: renamed from: g */
    protected C9078e f33966g;

    /* JADX INFO: renamed from: h */
    protected ArrayList f33967h;

    /* JADX INFO: renamed from: i */
    protected int f33968i;

    /* JADX INFO: renamed from: j */
    protected int f33969j;

    /* JADX INFO: renamed from: k */
    protected float f33970k = 0.0f;

    /* JADX INFO: renamed from: l */
    int f33971l;

    /* JADX INFO: renamed from: m */
    int f33972m;

    /* JADX INFO: renamed from: n */
    int f33973n;

    /* JADX INFO: renamed from: o */
    boolean f33974o;

    /* JADX INFO: renamed from: p */
    private int f33975p;

    /* JADX INFO: renamed from: q */
    private boolean f33976q;

    /* JADX INFO: renamed from: r */
    protected boolean f33977r;

    /* JADX INFO: renamed from: s */
    protected boolean f33978s;

    /* JADX INFO: renamed from: t */
    protected boolean f33979t;

    /* JADX INFO: renamed from: u */
    protected boolean f33980u;

    /* JADX INFO: renamed from: v */
    private boolean f33981v;

    public C9076c(C9078e c9078e, int i10, boolean z10) {
        this.f33960a = c9078e;
        this.f33975p = i10;
        this.f33976q = z10;
    }

    /* JADX INFO: renamed from: b */
    private void m38846b() {
        int i10 = this.f33975p * 2;
        C9078e c9078e = this.f33960a;
        this.f33974o = true;
        C9078e c9078e2 = c9078e;
        boolean z10 = false;
        while (!z10) {
            this.f33968i++;
            C9078e[] c9078eArr = c9078e.f34010D0;
            int i11 = this.f33975p;
            C9078e c9078e3 = null;
            c9078eArr[i11] = null;
            c9078e.f34008C0[i11] = null;
            if (c9078e.m38909S() != 8) {
                this.f33971l++;
                C9078e.b bVarM38966u = c9078e.m38966u(this.f33975p);
                C9078e.b bVar = C9078e.b.MATCH_CONSTRAINT;
                if (bVarM38966u != bVar) {
                    this.f33972m += c9078e.m38881E(this.f33975p);
                }
                int iM38854f = this.f33972m + c9078e.f34032V[i10].m38854f();
                this.f33972m = iM38854f;
                int i12 = i10 + 1;
                this.f33972m = iM38854f + c9078e.f34032V[i12].m38854f();
                int iM38854f2 = this.f33973n + c9078e.f34032V[i10].m38854f();
                this.f33973n = iM38854f2;
                this.f33973n = iM38854f2 + c9078e.f34032V[i12].m38854f();
                if (this.f33961b == null) {
                    this.f33961b = c9078e;
                }
                this.f33963d = c9078e;
                C9078e.b[] bVarArr = c9078e.f34035Y;
                int i13 = this.f33975p;
                if (bVarArr[i13] == bVar) {
                    int i14 = c9078e.f34083x[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f33969j++;
                        float f10 = c9078e.f34006B0[i13];
                        if (f10 > 0.0f) {
                            this.f33970k += f10;
                        }
                        if (m38847c(c9078e, i13)) {
                            if (f10 < 0.0f) {
                                this.f33977r = true;
                            } else {
                                this.f33978s = true;
                            }
                            if (this.f33967h == null) {
                                this.f33967h = new ArrayList();
                            }
                            this.f33967h.add(c9078e);
                        }
                        if (this.f33965f == null) {
                            this.f33965f = c9078e;
                        }
                        C9078e c9078e4 = this.f33966g;
                        if (c9078e4 != null) {
                            c9078e4.f34008C0[this.f33975p] = c9078e;
                        }
                        this.f33966g = c9078e;
                    }
                    if (this.f33975p == 0) {
                        if (c9078e.f34079v != 0 || c9078e.f34085y != 0 || c9078e.f34087z != 0) {
                            this.f33974o = false;
                        }
                    } else if (c9078e.f34081w != 0 || c9078e.f34005B != 0 || c9078e.f34007C != 0) {
                        this.f33974o = false;
                    }
                    if (c9078e.f34042c0 != 0.0f) {
                        this.f33974o = false;
                        this.f33980u = true;
                    }
                }
            }
            if (c9078e2 != c9078e) {
                c9078e2.f34010D0[this.f33975p] = c9078e;
            }
            C9077d c9077d = c9078e.f34032V[i10 + 1].f33987f;
            if (c9077d != null) {
                C9078e c9078e5 = c9077d.f33985d;
                C9077d c9077d2 = c9078e5.f34032V[i10].f33987f;
                if (c9077d2 != null && c9077d2.f33985d == c9078e) {
                    c9078e3 = c9078e5;
                }
            }
            if (c9078e3 == null) {
                c9078e3 = c9078e;
                z10 = true;
            }
            c9078e2 = c9078e;
            c9078e = c9078e3;
        }
        C9078e c9078e6 = this.f33961b;
        if (c9078e6 != null) {
            this.f33972m -= c9078e6.f34032V[i10].m38854f();
        }
        C9078e c9078e7 = this.f33963d;
        if (c9078e7 != null) {
            this.f33972m -= c9078e7.f34032V[i10 + 1].m38854f();
        }
        this.f33962c = c9078e;
        if (this.f33975p == 0 && this.f33976q) {
            this.f33964e = c9078e;
        } else {
            this.f33964e = this.f33960a;
        }
        this.f33979t = this.f33978s && this.f33977r;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m38847c(C9078e c9078e, int i10) {
        if (c9078e.m38909S() == 8 || c9078e.f34035Y[i10] != C9078e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = c9078e.f34083x[i10];
        return i11 == 0 || i11 == 3;
    }

    /* JADX INFO: renamed from: a */
    public void m38848a() {
        if (!this.f33981v) {
            m38846b();
        }
        this.f33981v = true;
    }
}
