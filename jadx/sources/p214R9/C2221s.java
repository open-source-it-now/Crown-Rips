package p214R9;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1952M;

/* JADX INFO: renamed from: R9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2221s extends AbstractC2210h implements InterfaceC2222t {
    public C2221s(CoroutineContext coroutineContext, InterfaceC2209g interfaceC2209g) {
        super(coroutineContext, interfaceC2209g, true, true);
    }

    @Override // p190P9.AbstractC1979a
    /* JADX INFO: renamed from: J0 */
    protected void mo7696J0(Throwable th, boolean z10) {
        if (m8502M0().mo8452c(th) || z10) {
            return;
        }
        AbstractC1952M.m7650a(getContext(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p190P9.AbstractC1979a
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public void mo7697K0(Unit unit) {
        InterfaceC2224v.a.m8536a(m8502M0(), null, 1, null);
    }

    @Override // p190P9.AbstractC1979a, p190P9.C1943H0, p190P9.InterfaceC1931B0
    public boolean isActive() {
        return super.isActive();
    }
}
