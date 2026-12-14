package p190P9;

import kotlin.Unit;

/* JADX INFO: renamed from: P9.T0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class RunnableC1966T0 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final AbstractC1948K f6944a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2013n f6945b;

    public RunnableC1966T0(AbstractC1948K abstractC1948K, InterfaceC2013n interfaceC2013n) {
        this.f6944a = abstractC1948K;
        this.f6945b = interfaceC2013n;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f6945b.mo7791e(this.f6944a, Unit.f30640a);
    }
}
