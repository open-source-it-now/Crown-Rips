package p564u;

import p527r.C8846d;
import p527r.C8851i;

/* JADX INFO: renamed from: u.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9081h extends C9078e {

    /* JADX INFO: renamed from: J0 */
    protected float f34169J0 = -1.0f;

    /* JADX INFO: renamed from: K0 */
    protected int f34170K0 = -1;

    /* JADX INFO: renamed from: L0 */
    protected int f34171L0 = -1;

    /* JADX INFO: renamed from: M0 */
    private C9077d f34172M0 = this.f34025O;

    /* JADX INFO: renamed from: N0 */
    private int f34173N0 = 0;

    /* JADX INFO: renamed from: O0 */
    private int f34174O0 = 0;

    /* JADX INFO: renamed from: P0 */
    private boolean f34175P0;

    /* JADX INFO: renamed from: u.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f34176a;

        static {
            int[] iArr = new int[C9077d.b.values().length];
            f34176a = iArr;
            try {
                iArr[C9077d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34176a[C9077d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34176a[C9077d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34176a[C9077d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34176a[C9077d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34176a[C9077d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34176a[C9077d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34176a[C9077d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34176a[C9077d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C9081h() {
        this.f34033W.clear();
        this.f34033W.add(this.f34172M0);
        int length = this.f34032V.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f34032V[i10] = this.f34172M0;
        }
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: g */
    public void mo38831g(C8846d c8846d, boolean z10) {
        C9079f c9079f = (C9079f) m38893K();
        if (c9079f == null) {
            return;
        }
        C9077d c9077dMo38954o = c9079f.mo38954o(C9077d.b.LEFT);
        C9077d c9077dMo38954o2 = c9079f.mo38954o(C9077d.b.RIGHT);
        C9078e c9078e = this.f34036Z;
        boolean z11 = c9078e != null && c9078e.f34035Y[0] == C9078e.b.WRAP_CONTENT;
        if (this.f34173N0 == 0) {
            c9077dMo38954o = c9079f.mo38954o(C9077d.b.TOP);
            c9077dMo38954o2 = c9079f.mo38954o(C9077d.b.BOTTOM);
            C9078e c9078e2 = this.f34036Z;
            z11 = c9078e2 != null && c9078e2.f34035Y[1] == C9078e.b.WRAP_CONTENT;
        }
        if (this.f34175P0 && this.f34172M0.m38862n()) {
            C8851i c8851iM37831q = c8846d.m37831q(this.f34172M0);
            c8846d.m37822f(c8851iM37831q, this.f34172M0.m38853e());
            if (this.f34170K0 != -1) {
                if (z11) {
                    c8846d.m37824h(c8846d.m37831q(c9077dMo38954o2), c8851iM37831q, 0, 5);
                }
            } else if (this.f34171L0 != -1 && z11) {
                C8851i c8851iM37831q2 = c8846d.m37831q(c9077dMo38954o2);
                c8846d.m37824h(c8851iM37831q, c8846d.m37831q(c9077dMo38954o), 0, 5);
                c8846d.m37824h(c8851iM37831q2, c8851iM37831q, 0, 5);
            }
            this.f34175P0 = false;
            return;
        }
        if (this.f34170K0 != -1) {
            C8851i c8851iM37831q3 = c8846d.m37831q(this.f34172M0);
            c8846d.m37821e(c8851iM37831q3, c8846d.m37831q(c9077dMo38954o), this.f34170K0, 8);
            if (z11) {
                c8846d.m37824h(c8846d.m37831q(c9077dMo38954o2), c8851iM37831q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f34171L0 == -1) {
            if (this.f34169J0 != -1.0f) {
                c8846d.m37820d(C8846d.m37812s(c8846d, c8846d.m37831q(this.f34172M0), c8846d.m37831q(c9077dMo38954o2), this.f34169J0));
                return;
            }
            return;
        }
        C8851i c8851iM37831q4 = c8846d.m37831q(this.f34172M0);
        C8851i c8851iM37831q5 = c8846d.m37831q(c9077dMo38954o2);
        c8846d.m37821e(c8851iM37831q4, c8851iM37831q5, -this.f34171L0, 8);
        if (z11) {
            c8846d.m37824h(c8851iM37831q4, c8846d.m37831q(c9077dMo38954o), 0, 5);
            c8846d.m37824h(c8851iM37831q5, c8851iM37831q4, 0, 5);
        }
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: h */
    public boolean mo38832h() {
        return true;
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: k0 */
    public boolean mo38833k0() {
        return this.f34175P0;
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: k1 */
    public void mo38948k1(C8846d c8846d, boolean z10) {
        if (m38893K() == null) {
            return;
        }
        int iM37835x = c8846d.m37835x(this.f34172M0);
        if (this.f34173N0 == 1) {
            m38939g1(iM37835x);
            m38941h1(0);
            m38884F0(m38893K().m38972x());
            m38934e1(0);
            return;
        }
        m38939g1(0);
        m38941h1(iM37835x);
        m38934e1(m38893K().m38911T());
        m38884F0(0);
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: l0 */
    public boolean mo38834l0() {
        return this.f34175P0;
    }

    /* JADX INFO: renamed from: l1 */
    public C9077d m39067l1() {
        return this.f34172M0;
    }

    /* JADX INFO: renamed from: m1 */
    public int m39068m1() {
        return this.f34173N0;
    }

    /* JADX INFO: renamed from: n1 */
    public int m39069n1() {
        return this.f34170K0;
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: o */
    public C9077d mo38954o(C9077d.b bVar) {
        int i10 = a.f34176a[bVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f34173N0 == 1) {
                return this.f34172M0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f34173N0 == 0) {
            return this.f34172M0;
        }
        return null;
    }

    /* JADX INFO: renamed from: o1 */
    public int m39070o1() {
        return this.f34171L0;
    }

    /* JADX INFO: renamed from: p1 */
    public float m39071p1() {
        return this.f34169J0;
    }

    /* JADX INFO: renamed from: q1 */
    public void m39072q1(int i10) {
        this.f34172M0.m38868t(i10);
        this.f34175P0 = true;
    }

    /* JADX INFO: renamed from: r1 */
    public void m39073r1(int i10) {
        if (i10 > -1) {
            this.f34169J0 = -1.0f;
            this.f34170K0 = i10;
            this.f34171L0 = -1;
        }
    }

    /* JADX INFO: renamed from: s1 */
    public void m39074s1(int i10) {
        if (i10 > -1) {
            this.f34169J0 = -1.0f;
            this.f34170K0 = -1;
            this.f34171L0 = i10;
        }
    }

    /* JADX INFO: renamed from: t1 */
    public void m39075t1(float f10) {
        if (f10 > -1.0f) {
            this.f34169J0 = f10;
            this.f34170K0 = -1;
            this.f34171L0 = -1;
        }
    }

    /* JADX INFO: renamed from: u1 */
    public void m39076u1(int i10) {
        if (this.f34173N0 == i10) {
            return;
        }
        this.f34173N0 = i10;
        this.f34033W.clear();
        if (this.f34173N0 == 1) {
            this.f34172M0 = this.f34024N;
        } else {
            this.f34172M0 = this.f34025O;
        }
        this.f34033W.add(this.f34172M0);
        int length = this.f34032V.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f34032V[i11] = this.f34172M0;
        }
    }
}
