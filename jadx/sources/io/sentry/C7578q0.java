package io.sentry;

/* JADX INFO: renamed from: io.sentry.q0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7578q0 implements InterfaceC7025W {

    /* JADX INFO: renamed from: a */
    private final Runtime f29579a = Runtime.getRuntime();

    @Override // io.sentry.InterfaceC7025W
    /* JADX INFO: renamed from: c */
    public void mo30781c(C7528p1 c7528p1) {
        c7528p1.m32518f(Long.valueOf(this.f29579a.totalMemory() - this.f29579a.freeMemory()));
    }

    @Override // io.sentry.InterfaceC7025W
    /* JADX INFO: renamed from: e */
    public void mo30782e() {
    }
}
