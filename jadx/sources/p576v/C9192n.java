package p576v;

import p564u.C9077d;
import p564u.C9078e;
import p564u.InterfaceC9082i;

/* JADX INFO: renamed from: v.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9192n extends AbstractC9194p {

    /* JADX INFO: renamed from: k */
    public C9184f f34488k;

    /* JADX INFO: renamed from: l */
    C9185g f34489l;

    /* JADX INFO: renamed from: v.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f34490a;

        static {
            int[] iArr = new int[AbstractC9194p.b.values().length];
            f34490a = iArr;
            try {
                iArr[AbstractC9194p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34490a[AbstractC9194p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34490a[AbstractC9194p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C9192n(C9078e c9078e) {
        super(c9078e);
        C9184f c9184f = new C9184f(this);
        this.f34488k = c9184f;
        this.f34489l = null;
        this.f34513h.f34457e = C9184f.a.TOP;
        this.f34514i.f34457e = C9184f.a.BOTTOM;
        c9184f.f34457e = C9184f.a.BASELINE;
        this.f34511f = 1;
    }

    @Override // p576v.AbstractC9194p, p576v.InterfaceC9182d
    /* JADX INFO: renamed from: a */
    public void mo39425a(InterfaceC9182d interfaceC9182d) {
        float f10;
        float fM38968v;
        float fM38968v2;
        int i10;
        int i11 = a.f34490a[this.f34515j.ordinal()];
        if (i11 == 1) {
            m39489p(interfaceC9182d);
        } else if (i11 == 2) {
            m39488o(interfaceC9182d);
        } else if (i11 == 3) {
            C9078e c9078e = this.f34507b;
            m39487n(interfaceC9182d, c9078e.f34025O, c9078e.f34027Q, 1);
            return;
        }
        C9185g c9185g = this.f34510e;
        if (c9185g.f34455c && !c9185g.f34462j && this.f34509d == C9078e.b.MATCH_CONSTRAINT) {
            C9078e c9078e2 = this.f34507b;
            int i12 = c9078e2.f34081w;
            if (i12 == 2) {
                C9078e c9078eM38893K = c9078e2.m38893K();
                if (c9078eM38893K != null) {
                    C9185g c9185g2 = c9078eM38893K.f34047f.f34510e;
                    if (c9185g2.f34462j) {
                        this.f34510e.mo39447d((int) ((c9185g2.f34459g * this.f34507b.f34009D) + 0.5f));
                    }
                }
            } else if (i12 == 3 && c9078e2.f34045e.f34510e.f34462j) {
                int iM38970w = c9078e2.m38970w();
                if (iM38970w != -1) {
                    if (iM38970w == 0) {
                        C9078e c9078e3 = this.f34507b;
                        fM38968v2 = c9078e3.f34045e.f34510e.f34459g * c9078e3.m38968v();
                        i10 = (int) (fM38968v2 + 0.5f);
                    } else if (iM38970w != 1) {
                        i10 = 0;
                    } else {
                        C9078e c9078e4 = this.f34507b;
                        f10 = c9078e4.f34045e.f34510e.f34459g;
                        fM38968v = c9078e4.m38968v();
                    }
                    this.f34510e.mo39447d(i10);
                } else {
                    C9078e c9078e5 = this.f34507b;
                    f10 = c9078e5.f34045e.f34510e.f34459g;
                    fM38968v = c9078e5.m38968v();
                }
                fM38968v2 = f10 / fM38968v;
                i10 = (int) (fM38968v2 + 0.5f);
                this.f34510e.mo39447d(i10);
            }
        }
        C9184f c9184f = this.f34513h;
        if (c9184f.f34455c) {
            C9184f c9184f2 = this.f34514i;
            if (c9184f2.f34455c) {
                if (c9184f.f34462j && c9184f2.f34462j && this.f34510e.f34462j) {
                    return;
                }
                if (!this.f34510e.f34462j && this.f34509d == C9078e.b.MATCH_CONSTRAINT) {
                    C9078e c9078e6 = this.f34507b;
                    if (c9078e6.f34079v == 0 && !c9078e6.m38940h0()) {
                        C9184f c9184f3 = (C9184f) this.f34513h.f34464l.get(0);
                        C9184f c9184f4 = (C9184f) this.f34514i.f34464l.get(0);
                        int i13 = c9184f3.f34459g;
                        C9184f c9184f5 = this.f34513h;
                        int i14 = i13 + c9184f5.f34458f;
                        int i15 = c9184f4.f34459g + this.f34514i.f34458f;
                        c9184f5.mo39447d(i14);
                        this.f34514i.mo39447d(i15);
                        this.f34510e.mo39447d(i15 - i14);
                        return;
                    }
                }
                if (!this.f34510e.f34462j && this.f34509d == C9078e.b.MATCH_CONSTRAINT && this.f34506a == 1 && this.f34513h.f34464l.size() > 0 && this.f34514i.f34464l.size() > 0) {
                    C9184f c9184f6 = (C9184f) this.f34513h.f34464l.get(0);
                    int i16 = (((C9184f) this.f34514i.f34464l.get(0)).f34459g + this.f34514i.f34458f) - (c9184f6.f34459g + this.f34513h.f34458f);
                    C9185g c9185g3 = this.f34510e;
                    int i17 = c9185g3.f34474m;
                    if (i16 < i17) {
                        c9185g3.mo39447d(i16);
                    } else {
                        c9185g3.mo39447d(i17);
                    }
                }
                if (this.f34510e.f34462j && this.f34513h.f34464l.size() > 0 && this.f34514i.f34464l.size() > 0) {
                    C9184f c9184f7 = (C9184f) this.f34513h.f34464l.get(0);
                    C9184f c9184f8 = (C9184f) this.f34514i.f34464l.get(0);
                    int i18 = c9184f7.f34459g + this.f34513h.f34458f;
                    int i19 = c9184f8.f34459g + this.f34514i.f34458f;
                    float fM38901O = this.f34507b.m38901O();
                    if (c9184f7 == c9184f8) {
                        i18 = c9184f7.f34459g;
                        i19 = c9184f8.f34459g;
                        fM38901O = 0.5f;
                    }
                    this.f34513h.mo39447d((int) (i18 + 0.5f + (((i19 - i18) - this.f34510e.f34459g) * fM38901O)));
                    this.f34514i.mo39447d(this.f34513h.f34459g + this.f34510e.f34459g);
                }
            }
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: d */
    void mo39426d() {
        C9078e c9078eM38893K;
        C9078e c9078eM38893K2;
        C9078e c9078e = this.f34507b;
        if (c9078e.f34037a) {
            this.f34510e.mo39447d(c9078e.m38972x());
        }
        if (!this.f34510e.f34462j) {
            this.f34509d = this.f34507b.m38905Q();
            if (this.f34507b.m38917W()) {
                this.f34489l = new C9179a(this);
            }
            C9078e.b bVar = this.f34509d;
            if (bVar != C9078e.b.MATCH_CONSTRAINT) {
                if (bVar == C9078e.b.MATCH_PARENT && (c9078eM38893K2 = this.f34507b.m38893K()) != null && c9078eM38893K2.m38905Q() == C9078e.b.FIXED) {
                    int iM38972x = (c9078eM38893K2.m38972x() - this.f34507b.f34025O.m38854f()) - this.f34507b.f34027Q.m38854f();
                    m39481b(this.f34513h, c9078eM38893K2.f34047f.f34513h, this.f34507b.f34025O.m38854f());
                    m39481b(this.f34514i, c9078eM38893K2.f34047f.f34514i, -this.f34507b.f34027Q.m38854f());
                    this.f34510e.mo39447d(iM38972x);
                    return;
                }
                if (this.f34509d == C9078e.b.FIXED) {
                    this.f34510e.mo39447d(this.f34507b.m38972x());
                }
            }
        } else if (this.f34509d == C9078e.b.MATCH_PARENT && (c9078eM38893K = this.f34507b.m38893K()) != null && c9078eM38893K.m38905Q() == C9078e.b.FIXED) {
            m39481b(this.f34513h, c9078eM38893K.f34047f.f34513h, this.f34507b.f34025O.m38854f());
            m39481b(this.f34514i, c9078eM38893K.f34047f.f34514i, -this.f34507b.f34027Q.m38854f());
            return;
        }
        C9185g c9185g = this.f34510e;
        boolean z10 = c9185g.f34462j;
        if (z10) {
            C9078e c9078e2 = this.f34507b;
            if (c9078e2.f34037a) {
                C9077d[] c9077dArr = c9078e2.f34032V;
                C9077d c9077d = c9077dArr[2];
                C9077d c9077d2 = c9077d.f33987f;
                if (c9077d2 != null && c9077dArr[3].f33987f != null) {
                    if (c9078e2.m38940h0()) {
                        this.f34513h.f34458f = this.f34507b.f34032V[2].m38854f();
                        this.f34514i.f34458f = -this.f34507b.f34032V[3].m38854f();
                    } else {
                        C9184f c9184fM39484h = m39484h(this.f34507b.f34032V[2]);
                        if (c9184fM39484h != null) {
                            m39481b(this.f34513h, c9184fM39484h, this.f34507b.f34032V[2].m38854f());
                        }
                        C9184f c9184fM39484h2 = m39484h(this.f34507b.f34032V[3]);
                        if (c9184fM39484h2 != null) {
                            m39481b(this.f34514i, c9184fM39484h2, -this.f34507b.f34032V[3].m38854f());
                        }
                        this.f34513h.f34454b = true;
                        this.f34514i.f34454b = true;
                    }
                    if (this.f34507b.m38917W()) {
                        m39481b(this.f34488k, this.f34513h, this.f34507b.m38956p());
                        return;
                    }
                    return;
                }
                if (c9077d2 != null) {
                    C9184f c9184fM39484h3 = m39484h(c9077d);
                    if (c9184fM39484h3 != null) {
                        m39481b(this.f34513h, c9184fM39484h3, this.f34507b.f34032V[2].m38854f());
                        m39481b(this.f34514i, this.f34513h, this.f34510e.f34459g);
                        if (this.f34507b.m38917W()) {
                            m39481b(this.f34488k, this.f34513h, this.f34507b.m38956p());
                            return;
                        }
                        return;
                    }
                    return;
                }
                C9077d c9077d3 = c9077dArr[3];
                if (c9077d3.f33987f != null) {
                    C9184f c9184fM39484h4 = m39484h(c9077d3);
                    if (c9184fM39484h4 != null) {
                        m39481b(this.f34514i, c9184fM39484h4, -this.f34507b.f34032V[3].m38854f());
                        m39481b(this.f34513h, this.f34514i, -this.f34510e.f34459g);
                    }
                    if (this.f34507b.m38917W()) {
                        m39481b(this.f34488k, this.f34513h, this.f34507b.m38956p());
                        return;
                    }
                    return;
                }
                C9077d c9077d4 = c9077dArr[4];
                if (c9077d4.f33987f != null) {
                    C9184f c9184fM39484h5 = m39484h(c9077d4);
                    if (c9184fM39484h5 != null) {
                        m39481b(this.f34488k, c9184fM39484h5, 0);
                        m39481b(this.f34513h, this.f34488k, -this.f34507b.m38956p());
                        m39481b(this.f34514i, this.f34513h, this.f34510e.f34459g);
                        return;
                    }
                    return;
                }
                if ((c9078e2 instanceof InterfaceC9082i) || c9078e2.m38893K() == null || this.f34507b.mo38954o(C9077d.b.CENTER).f33987f != null) {
                    return;
                }
                m39481b(this.f34513h, this.f34507b.m38893K().f34047f.f34513h, this.f34507b.m38915V());
                m39481b(this.f34514i, this.f34513h, this.f34510e.f34459g);
                if (this.f34507b.m38917W()) {
                    m39481b(this.f34488k, this.f34513h, this.f34507b.m38956p());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f34509d != C9078e.b.MATCH_CONSTRAINT) {
            c9185g.m39445b(this);
        } else {
            C9078e c9078e3 = this.f34507b;
            int i10 = c9078e3.f34081w;
            if (i10 == 2) {
                C9078e c9078eM38893K3 = c9078e3.m38893K();
                if (c9078eM38893K3 != null) {
                    C9185g c9185g2 = c9078eM38893K3.f34047f.f34510e;
                    this.f34510e.f34464l.add(c9185g2);
                    c9185g2.f34463k.add(this.f34510e);
                    C9185g c9185g3 = this.f34510e;
                    c9185g3.f34454b = true;
                    c9185g3.f34463k.add(this.f34513h);
                    this.f34510e.f34463k.add(this.f34514i);
                }
            } else if (i10 == 3 && !c9078e3.m38940h0()) {
                C9078e c9078e4 = this.f34507b;
                if (c9078e4.f34079v != 3) {
                    C9185g c9185g4 = c9078e4.f34045e.f34510e;
                    this.f34510e.f34464l.add(c9185g4);
                    c9185g4.f34463k.add(this.f34510e);
                    C9185g c9185g5 = this.f34510e;
                    c9185g5.f34454b = true;
                    c9185g5.f34463k.add(this.f34513h);
                    this.f34510e.f34463k.add(this.f34514i);
                }
            }
        }
        C9078e c9078e5 = this.f34507b;
        C9077d[] c9077dArr2 = c9078e5.f34032V;
        C9077d c9077d5 = c9077dArr2[2];
        C9077d c9077d6 = c9077d5.f33987f;
        if (c9077d6 != null && c9077dArr2[3].f33987f != null) {
            if (c9078e5.m38940h0()) {
                this.f34513h.f34458f = this.f34507b.f34032V[2].m38854f();
                this.f34514i.f34458f = -this.f34507b.f34032V[3].m38854f();
            } else {
                C9184f c9184fM39484h6 = m39484h(this.f34507b.f34032V[2]);
                C9184f c9184fM39484h7 = m39484h(this.f34507b.f34032V[3]);
                if (c9184fM39484h6 != null) {
                    c9184fM39484h6.m39445b(this);
                }
                if (c9184fM39484h7 != null) {
                    c9184fM39484h7.m39445b(this);
                }
                this.f34515j = AbstractC9194p.b.CENTER;
            }
            if (this.f34507b.m38917W()) {
                m39482c(this.f34488k, this.f34513h, 1, this.f34489l);
            }
        } else if (c9077d6 != null) {
            C9184f c9184fM39484h8 = m39484h(c9077d5);
            if (c9184fM39484h8 != null) {
                m39481b(this.f34513h, c9184fM39484h8, this.f34507b.f34032V[2].m38854f());
                m39482c(this.f34514i, this.f34513h, 1, this.f34510e);
                if (this.f34507b.m38917W()) {
                    m39482c(this.f34488k, this.f34513h, 1, this.f34489l);
                }
                C9078e.b bVar2 = this.f34509d;
                C9078e.b bVar3 = C9078e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f34507b.m38968v() > 0.0f) {
                    C9190l c9190l = this.f34507b.f34045e;
                    if (c9190l.f34509d == bVar3) {
                        c9190l.f34510e.f34463k.add(this.f34510e);
                        this.f34510e.f34464l.add(this.f34507b.f34045e.f34510e);
                        this.f34510e.f34453a = this;
                    }
                }
            }
        } else {
            C9077d c9077d7 = c9077dArr2[3];
            if (c9077d7.f33987f != null) {
                C9184f c9184fM39484h9 = m39484h(c9077d7);
                if (c9184fM39484h9 != null) {
                    m39481b(this.f34514i, c9184fM39484h9, -this.f34507b.f34032V[3].m38854f());
                    m39482c(this.f34513h, this.f34514i, -1, this.f34510e);
                    if (this.f34507b.m38917W()) {
                        m39482c(this.f34488k, this.f34513h, 1, this.f34489l);
                    }
                }
            } else {
                C9077d c9077d8 = c9077dArr2[4];
                if (c9077d8.f33987f != null) {
                    C9184f c9184fM39484h10 = m39484h(c9077d8);
                    if (c9184fM39484h10 != null) {
                        m39481b(this.f34488k, c9184fM39484h10, 0);
                        m39482c(this.f34513h, this.f34488k, -1, this.f34489l);
                        m39482c(this.f34514i, this.f34513h, 1, this.f34510e);
                    }
                } else if (!(c9078e5 instanceof InterfaceC9082i) && c9078e5.m38893K() != null) {
                    m39481b(this.f34513h, this.f34507b.m38893K().f34047f.f34513h, this.f34507b.m38915V());
                    m39482c(this.f34514i, this.f34513h, 1, this.f34510e);
                    if (this.f34507b.m38917W()) {
                        m39482c(this.f34488k, this.f34513h, 1, this.f34489l);
                    }
                    C9078e.b bVar4 = this.f34509d;
                    C9078e.b bVar5 = C9078e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f34507b.m38968v() > 0.0f) {
                        C9190l c9190l2 = this.f34507b.f34045e;
                        if (c9190l2.f34509d == bVar5) {
                            c9190l2.f34510e.f34463k.add(this.f34510e);
                            this.f34510e.f34464l.add(this.f34507b.f34045e.f34510e);
                            this.f34510e.f34453a = this;
                        }
                    }
                }
            }
        }
        if (this.f34510e.f34464l.size() == 0) {
            this.f34510e.f34455c = true;
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: e */
    public void mo39427e() {
        C9184f c9184f = this.f34513h;
        if (c9184f.f34462j) {
            this.f34507b.m38941h1(c9184f.f34459g);
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: f */
    void mo39428f() {
        this.f34508c = null;
        this.f34513h.m39446c();
        this.f34514i.m39446c();
        this.f34488k.m39446c();
        this.f34510e.m39446c();
        this.f34512g = false;
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: m */
    boolean mo39430m() {
        return this.f34509d != C9078e.b.MATCH_CONSTRAINT || this.f34507b.f34081w == 0;
    }

    /* JADX INFO: renamed from: q */
    void m39469q() {
        this.f34512g = false;
        this.f34513h.m39446c();
        this.f34513h.f34462j = false;
        this.f34514i.m39446c();
        this.f34514i.f34462j = false;
        this.f34488k.m39446c();
        this.f34488k.f34462j = false;
        this.f34510e.f34462j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f34507b.m38964t();
    }
}
