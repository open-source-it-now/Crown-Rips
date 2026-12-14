package p190P9;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: P9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2009l implements InterfaceC2011m {

    /* JADX INFO: renamed from: a */
    private final Future f6995a;

    public C2009l(Future future) {
        this.f6995a = future;
    }

    @Override // p190P9.InterfaceC2011m
    /* JADX INFO: renamed from: a */
    public void mo7728a(Throwable th) {
        this.f6995a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f6995a + ']';
    }
}
