package p564u;

import java.util.HashSet;
import p576v.C9180b;

/* JADX INFO: renamed from: u.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9085l extends AbstractC9083j {

    /* JADX INFO: renamed from: L0 */
    private int f34180L0 = 0;

    /* JADX INFO: renamed from: M0 */
    private int f34181M0 = 0;

    /* JADX INFO: renamed from: N0 */
    private int f34182N0 = 0;

    /* JADX INFO: renamed from: O0 */
    private int f34183O0 = 0;

    /* JADX INFO: renamed from: P0 */
    private int f34184P0 = 0;

    /* JADX INFO: renamed from: Q0 */
    private int f34185Q0 = 0;

    /* JADX INFO: renamed from: R0 */
    private int f34186R0 = 0;

    /* JADX INFO: renamed from: S0 */
    private int f34187S0 = 0;

    /* JADX INFO: renamed from: T0 */
    private boolean f34188T0 = false;

    /* JADX INFO: renamed from: U0 */
    private int f34189U0 = 0;

    /* JADX INFO: renamed from: V0 */
    private int f34190V0 = 0;

    /* JADX INFO: renamed from: W0 */
    protected C9180b.a f34191W0 = new C9180b.a();

    /* JADX INFO: renamed from: X0 */
    C9180b.b f34192X0 = null;

    /* JADX INFO: renamed from: A1 */
    protected void m39084A1(boolean z10) {
        this.f34188T0 = z10;
    }

    /* JADX INFO: renamed from: B1 */
    public void m39085B1(int i10, int i11) {
        this.f34189U0 = i10;
        this.f34190V0 = i11;
    }

    /* JADX INFO: renamed from: C1 */
    public void m39086C1(int i10) {
        this.f34182N0 = i10;
        this.f34180L0 = i10;
        this.f34183O0 = i10;
        this.f34181M0 = i10;
        this.f34184P0 = i10;
        this.f34185Q0 = i10;
    }

    /* JADX INFO: renamed from: D1 */
    public void m39087D1(int i10) {
        this.f34181M0 = i10;
    }

    /* JADX INFO: renamed from: E1 */
    public void m39088E1(int i10) {
        this.f34185Q0 = i10;
    }

    /* JADX INFO: renamed from: F1 */
    public void m39089F1(int i10) {
        this.f34182N0 = i10;
        this.f34186R0 = i10;
    }

    /* JADX INFO: renamed from: G1 */
    public void m39090G1(int i10) {
        this.f34183O0 = i10;
        this.f34187S0 = i10;
    }

    /* JADX INFO: renamed from: H1 */
    public void m39091H1(int i10) {
        this.f34184P0 = i10;
        this.f34186R0 = i10;
        this.f34187S0 = i10;
    }

    /* JADX INFO: renamed from: I1 */
    public void m39092I1(int i10) {
        this.f34180L0 = i10;
    }

    @Override // p564u.AbstractC9083j, p564u.InterfaceC9082i
    /* JADX INFO: renamed from: c */
    public void mo39079c(C9079f c9079f) {
        m39094o1();
    }

    /* JADX INFO: renamed from: n1 */
    public void m39093n1(boolean z10) {
        int i10 = this.f34184P0;
        if (i10 > 0 || this.f34185Q0 > 0) {
            if (z10) {
                this.f34186R0 = this.f34185Q0;
                this.f34187S0 = i10;
            } else {
                this.f34186R0 = i10;
                this.f34187S0 = this.f34185Q0;
            }
        }
    }

    /* JADX INFO: renamed from: o1 */
    public void m39094o1() {
        for (int i10 = 0; i10 < this.f34178K0; i10++) {
            C9078e c9078e = this.f34177J0[i10];
            if (c9078e != null) {
                c9078e.m38902O0(true);
            }
        }
    }

    /* JADX INFO: renamed from: p1 */
    public boolean m39095p1(HashSet hashSet) {
        for (int i10 = 0; i10 < this.f34178K0; i10++) {
            if (hashSet.contains(this.f34177J0[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q1 */
    public int m39096q1() {
        return this.f34190V0;
    }

    /* JADX INFO: renamed from: r1 */
    public int m39097r1() {
        return this.f34189U0;
    }

    /* JADX INFO: renamed from: s1 */
    public int m39098s1() {
        return this.f34181M0;
    }

    /* JADX INFO: renamed from: t1 */
    public int m39099t1() {
        return this.f34186R0;
    }

    /* JADX INFO: renamed from: u1 */
    public int m39100u1() {
        return this.f34187S0;
    }

    /* JADX INFO: renamed from: v1 */
    public int m39101v1() {
        return this.f34180L0;
    }

    /* JADX INFO: renamed from: w1 */
    public abstract void mo39052w1(int i10, int i11, int i12, int i13);

    /* JADX INFO: renamed from: x1 */
    protected void m39102x1(C9078e c9078e, C9078e.b bVar, int i10, C9078e.b bVar2, int i11) {
        while (this.f34192X0 == null && m38893K() != null) {
            this.f34192X0 = ((C9079f) m38893K()).m38986C1();
        }
        C9180b.a aVar = this.f34191W0;
        aVar.f34432a = bVar;
        aVar.f34433b = bVar2;
        aVar.f34434c = i10;
        aVar.f34435d = i11;
        this.f34192X0.mo14271b(c9078e, aVar);
        c9078e.m38934e1(this.f34191W0.f34436e);
        c9078e.m38884F0(this.f34191W0.f34437f);
        c9078e.m38882E0(this.f34191W0.f34439h);
        c9078e.m38967u0(this.f34191W0.f34438g);
    }

    /* JADX INFO: renamed from: y1 */
    protected boolean m39103y1() {
        C9078e c9078e = this.f34036Z;
        C9180b.b bVarM38986C1 = c9078e != null ? ((C9079f) c9078e).m38986C1() : null;
        if (bVarM38986C1 == null) {
            return false;
        }
        for (int i10 = 0; i10 < this.f34178K0; i10++) {
            C9078e c9078e2 = this.f34177J0[i10];
            if (c9078e2 != null && !(c9078e2 instanceof C9081h)) {
                C9078e.b bVarM38966u = c9078e2.m38966u(0);
                C9078e.b bVarM38966u2 = c9078e2.m38966u(1);
                C9078e.b bVar = C9078e.b.MATCH_CONSTRAINT;
                if (bVarM38966u != bVar || c9078e2.f34079v == 1 || bVarM38966u2 != bVar || c9078e2.f34081w == 1) {
                    if (bVarM38966u == bVar) {
                        bVarM38966u = C9078e.b.WRAP_CONTENT;
                    }
                    if (bVarM38966u2 == bVar) {
                        bVarM38966u2 = C9078e.b.WRAP_CONTENT;
                    }
                    C9180b.a aVar = this.f34191W0;
                    aVar.f34432a = bVarM38966u;
                    aVar.f34433b = bVarM38966u2;
                    aVar.f34434c = c9078e2.m38911T();
                    this.f34191W0.f34435d = c9078e2.m38972x();
                    bVarM38986C1.mo14271b(c9078e2, this.f34191W0);
                    c9078e2.m38934e1(this.f34191W0.f34436e);
                    c9078e2.m38884F0(this.f34191W0.f34437f);
                    c9078e2.m38967u0(this.f34191W0.f34438g);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z1 */
    public boolean m39104z1() {
        return this.f34188T0;
    }
}
