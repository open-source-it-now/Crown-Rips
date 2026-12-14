package p190P9;

import kotlin.Unit;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.S0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1964S0 extends AbstractC1941G0 {

    /* JADX INFO: renamed from: e */
    private final InterfaceC8486c f6943e;

    public C1964S0(InterfaceC8486c interfaceC8486c) {
        this.f6943e = interfaceC8486c;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: v */
    public boolean mo7481v() {
        return false;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: w */
    public void mo7482w(Throwable th) {
        InterfaceC8486c interfaceC8486c = this.f6943e;
        C8208m.a aVar = C8208m.f31136b;
        interfaceC8486c.resumeWith(C8208m.m35233b(Unit.f30640a));
    }
}
