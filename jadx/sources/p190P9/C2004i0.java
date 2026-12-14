package p190P9;

/* JADX INFO: renamed from: P9.i0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2004i0 implements InterfaceC2011m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2001h0 f6992a;

    public C2004i0(InterfaceC2001h0 interfaceC2001h0) {
        this.f6992a = interfaceC2001h0;
    }

    @Override // p190P9.InterfaceC2011m
    /* JADX INFO: renamed from: a */
    public void mo7728a(Throwable th) {
        this.f6992a.mo7529a();
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f6992a + ']';
    }
}
