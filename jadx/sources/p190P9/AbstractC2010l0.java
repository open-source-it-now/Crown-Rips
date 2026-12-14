package p190P9;

import kotlin.collections.C7966i;
import p250U9.AbstractC2598m;

/* JADX INFO: renamed from: P9.l0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2010l0 extends AbstractC1948K {

    /* JADX INFO: renamed from: c */
    private long f6996c;

    /* JADX INFO: renamed from: d */
    private boolean f6997d;

    /* JADX INFO: renamed from: e */
    private C7966i f6998e;

    /* JADX INFO: renamed from: J1 */
    public static /* synthetic */ void m7757J1(AbstractC2010l0 abstractC2010l0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC2010l0.m7761I1(z10);
    }

    /* JADX INFO: renamed from: m1 */
    public static /* synthetic */ void m7758m1(AbstractC2010l0 abstractC2010l0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC2010l0.m7767k1(z10);
    }

    /* JADX INFO: renamed from: q1 */
    private final long m7759q1(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    /* JADX INFO: renamed from: H1 */
    protected long mo7760H1() {
        C7966i c7966i = this.f6998e;
        return (c7966i == null || c7966i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: I1 */
    public final void m7761I1(boolean z10) {
        this.f6996c += m7759q1(z10);
        if (z10) {
            return;
        }
        this.f6997d = true;
    }

    /* JADX INFO: renamed from: K1 */
    public final boolean m7762K1() {
        return this.f6996c >= m7759q1(true);
    }

    /* JADX INFO: renamed from: L1 */
    public final boolean m7763L1() {
        C7966i c7966i = this.f6998e;
        if (c7966i != null) {
            return c7966i.isEmpty();
        }
        return true;
    }

    /* JADX INFO: renamed from: M1 */
    public abstract long mo7764M1();

    /* JADX INFO: renamed from: N1 */
    public final boolean m7765N1() {
        AbstractC1986c0 abstractC1986c0;
        C7966i c7966i = this.f6998e;
        if (c7966i == null || (abstractC1986c0 = (AbstractC1986c0) c7966i.m34404s()) == null) {
            return false;
        }
        abstractC1986c0.run();
        return true;
    }

    /* JADX INFO: renamed from: O1 */
    public boolean m7766O1() {
        return false;
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public final AbstractC1948K mo7642f1(int i10, String str) {
        AbstractC2598m.m10088a(i10);
        return AbstractC2598m.m10089b(this, str);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m7767k1(boolean z10) {
        long jM7759q1 = this.f6996c - m7759q1(z10);
        this.f6996c = jM7759q1;
        if (jM7759q1 <= 0 && this.f6997d) {
            shutdown();
        }
    }

    public abstract void shutdown();

    /* JADX INFO: renamed from: v1 */
    public final void m7768v1(AbstractC1986c0 abstractC1986c0) {
        C7966i c7966i = this.f6998e;
        if (c7966i == null) {
            c7966i = new C7966i();
            this.f6998e = c7966i;
        }
        c7966i.addLast(abstractC1986c0);
    }
}
