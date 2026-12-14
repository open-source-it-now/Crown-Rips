package p576v;

import p564u.C9077d;
import p564u.C9078e;

/* JADX INFO: renamed from: v.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9194p implements InterfaceC9182d {

    /* JADX INFO: renamed from: a */
    public int f34506a;

    /* JADX INFO: renamed from: b */
    C9078e f34507b;

    /* JADX INFO: renamed from: c */
    C9191m f34508c;

    /* JADX INFO: renamed from: d */
    protected C9078e.b f34509d;

    /* JADX INFO: renamed from: e */
    C9185g f34510e = new C9185g(this);

    /* JADX INFO: renamed from: f */
    public int f34511f = 0;

    /* JADX INFO: renamed from: g */
    boolean f34512g = false;

    /* JADX INFO: renamed from: h */
    public C9184f f34513h = new C9184f(this);

    /* JADX INFO: renamed from: i */
    public C9184f f34514i = new C9184f(this);

    /* JADX INFO: renamed from: j */
    protected b f34515j = b.NONE;

    /* JADX INFO: renamed from: v.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f34516a;

        static {
            int[] iArr = new int[C9077d.b.values().length];
            f34516a = iArr;
            try {
                iArr[C9077d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34516a[C9077d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34516a[C9077d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34516a[C9077d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34516a[C9077d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: v.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC9194p(C9078e c9078e) {
        this.f34507b = c9078e;
    }

    /* JADX INFO: renamed from: l */
    private void m39480l(int i10, int i11) {
        int i12 = this.f34506a;
        if (i12 == 0) {
            this.f34510e.mo39447d(m39483g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f34510e.mo39447d(Math.min(m39483g(this.f34510e.f34474m, i10), i11));
            return;
        }
        if (i12 == 2) {
            C9078e c9078eM38893K = this.f34507b.m38893K();
            if (c9078eM38893K != null) {
                C9185g c9185g = (i10 == 0 ? c9078eM38893K.f34045e : c9078eM38893K.f34047f).f34510e;
                if (c9185g.f34462j) {
                    C9078e c9078e = this.f34507b;
                    this.f34510e.mo39447d(m39483g((int) ((c9185g.f34459g * (i10 == 0 ? c9078e.f34003A : c9078e.f34009D)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        C9078e c9078e2 = this.f34507b;
        AbstractC9194p abstractC9194p = c9078e2.f34045e;
        C9078e.b bVar = abstractC9194p.f34509d;
        C9078e.b bVar2 = C9078e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && abstractC9194p.f34506a == 3) {
            C9192n c9192n = c9078e2.f34047f;
            if (c9192n.f34509d == bVar2 && c9192n.f34506a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            abstractC9194p = c9078e2.f34047f;
        }
        if (abstractC9194p.f34510e.f34462j) {
            float fM38968v = c9078e2.m38968v();
            this.f34510e.mo39447d(i10 == 1 ? (int) ((abstractC9194p.f34510e.f34459g / fM38968v) + 0.5f) : (int) ((fM38968v * abstractC9194p.f34510e.f34459g) + 0.5f));
        }
    }

    @Override // p576v.InterfaceC9182d
    /* JADX INFO: renamed from: a */
    public abstract void mo39425a(InterfaceC9182d interfaceC9182d);

    /* JADX INFO: renamed from: b */
    protected final void m39481b(C9184f c9184f, C9184f c9184f2, int i10) {
        c9184f.f34464l.add(c9184f2);
        c9184f.f34458f = i10;
        c9184f2.f34463k.add(c9184f);
    }

    /* JADX INFO: renamed from: c */
    protected final void m39482c(C9184f c9184f, C9184f c9184f2, int i10, C9185g c9185g) {
        c9184f.f34464l.add(c9184f2);
        c9184f.f34464l.add(this.f34510e);
        c9184f.f34460h = i10;
        c9184f.f34461i = c9185g;
        c9184f2.f34463k.add(c9184f);
        c9185g.f34463k.add(c9184f);
    }

    /* JADX INFO: renamed from: d */
    abstract void mo39426d();

    /* JADX INFO: renamed from: e */
    abstract void mo39427e();

    /* JADX INFO: renamed from: f */
    abstract void mo39428f();

    /* JADX INFO: renamed from: g */
    protected final int m39483g(int i10, int i11) {
        if (i11 == 0) {
            C9078e c9078e = this.f34507b;
            int i12 = c9078e.f34087z;
            int iMax = Math.max(c9078e.f34085y, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            C9078e c9078e2 = this.f34507b;
            int i13 = c9078e2.f34007C;
            int iMax2 = Math.max(c9078e2.f34005B, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    protected final C9184f m39484h(C9077d c9077d) {
        C9077d c9077d2 = c9077d.f33987f;
        if (c9077d2 == null) {
            return null;
        }
        C9078e c9078e = c9077d2.f33985d;
        int i10 = a.f34516a[c9077d2.f33986e.ordinal()];
        if (i10 == 1) {
            return c9078e.f34045e.f34513h;
        }
        if (i10 == 2) {
            return c9078e.f34045e.f34514i;
        }
        if (i10 == 3) {
            return c9078e.f34047f.f34513h;
        }
        if (i10 == 4) {
            return c9078e.f34047f.f34488k;
        }
        if (i10 != 5) {
            return null;
        }
        return c9078e.f34047f.f34514i;
    }

    /* JADX INFO: renamed from: i */
    protected final C9184f m39485i(C9077d c9077d, int i10) {
        C9077d c9077d2 = c9077d.f33987f;
        if (c9077d2 == null) {
            return null;
        }
        C9078e c9078e = c9077d2.f33985d;
        AbstractC9194p abstractC9194p = i10 == 0 ? c9078e.f34045e : c9078e.f34047f;
        int i11 = a.f34516a[c9077d2.f33986e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return abstractC9194p.f34514i;
        }
        return abstractC9194p.f34513h;
    }

    /* JADX INFO: renamed from: j */
    public long mo39429j() {
        C9185g c9185g = this.f34510e;
        if (c9185g.f34462j) {
            return c9185g.f34459g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public boolean m39486k() {
        return this.f34512g;
    }

    /* JADX INFO: renamed from: m */
    abstract boolean mo39430m();

    /* JADX INFO: renamed from: n */
    protected void m39487n(InterfaceC9182d interfaceC9182d, C9077d c9077d, C9077d c9077d2, int i10) {
        C9184f c9184fM39484h = m39484h(c9077d);
        C9184f c9184fM39484h2 = m39484h(c9077d2);
        if (c9184fM39484h.f34462j && c9184fM39484h2.f34462j) {
            int iM38854f = c9184fM39484h.f34459g + c9077d.m38854f();
            int iM38854f2 = c9184fM39484h2.f34459g - c9077d2.m38854f();
            int i11 = iM38854f2 - iM38854f;
            if (!this.f34510e.f34462j && this.f34509d == C9078e.b.MATCH_CONSTRAINT) {
                m39480l(i10, i11);
            }
            C9185g c9185g = this.f34510e;
            if (c9185g.f34462j) {
                if (c9185g.f34459g == i11) {
                    this.f34513h.mo39447d(iM38854f);
                    this.f34514i.mo39447d(iM38854f2);
                    return;
                }
                C9078e c9078e = this.f34507b;
                float fM38974y = i10 == 0 ? c9078e.m38974y() : c9078e.m38901O();
                if (c9184fM39484h == c9184fM39484h2) {
                    iM38854f = c9184fM39484h.f34459g;
                    iM38854f2 = c9184fM39484h2.f34459g;
                    fM38974y = 0.5f;
                }
                this.f34513h.mo39447d((int) (iM38854f + 0.5f + (((iM38854f2 - iM38854f) - this.f34510e.f34459g) * fM38974y)));
                this.f34514i.mo39447d(this.f34513h.f34459g + this.f34510e.f34459g);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    protected void m39488o(InterfaceC9182d interfaceC9182d) {
    }

    /* JADX INFO: renamed from: p */
    protected void m39489p(InterfaceC9182d interfaceC9182d) {
    }
}
