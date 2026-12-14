package p190P9;

import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: P9.R0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1962R0 extends AbstractC1941G0 {

    /* JADX INFO: renamed from: e */
    private final C2017p f6942e;

    public C1962R0(C2017p c2017p) {
        this.f6942e = c2017p;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: v */
    public boolean mo7481v() {
        return false;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: w */
    public void mo7482w(Throwable th) {
        Object objM7581W = m7531u().m7581W();
        if (objM7581W instanceof C1932C) {
            C2017p c2017p = this.f6942e;
            C8208m.a aVar = C8208m.f31136b;
            c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(((C1932C) objM7581W).f6892a)));
        } else {
            C2017p c2017p2 = this.f6942e;
            C8208m.a aVar2 = C8208m.f31136b;
            c2017p2.resumeWith(C8208m.m35233b(AbstractC1945I0.m7638h(objM7581W)));
        }
    }
}
