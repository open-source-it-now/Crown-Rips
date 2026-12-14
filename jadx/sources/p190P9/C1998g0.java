package p190P9;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: P9.g0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1998g0 implements InterfaceC2001h0 {

    /* JADX INFO: renamed from: a */
    private final Future f6989a;

    public C1998g0(Future future) {
        this.f6989a = future;
    }

    @Override // p190P9.InterfaceC2001h0
    /* JADX INFO: renamed from: a */
    public void mo7529a() {
        this.f6989a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f6989a + ']';
    }
}
