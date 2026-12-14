package p190P9;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P9.A0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1929A0 extends AbstractC1941G0 {

    /* JADX INFO: renamed from: e */
    private final Function1 f6883e;

    public C1929A0(Function1 function1) {
        this.f6883e = function1;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: v */
    public boolean mo7481v() {
        return false;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: w */
    public void mo7482w(Throwable th) {
        this.f6883e.invoke(th);
    }
}
