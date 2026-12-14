package p190P9;

/* JADX INFO: renamed from: P9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2029v extends AbstractC1941G0 implements InterfaceC2027u {

    /* JADX INFO: renamed from: e */
    public final InterfaceC2031w f7022e;

    public C2029v(InterfaceC2031w interfaceC2031w) {
        this.f7022e = interfaceC2031w;
    }

    @Override // p190P9.InterfaceC2027u
    /* JADX INFO: renamed from: c */
    public boolean mo7653c(Throwable th) {
        return m7531u().mo7577I(th);
    }

    @Override // p190P9.InterfaceC2027u
    public InterfaceC1931B0 getParent() {
        return m7531u();
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: v */
    public boolean mo7481v() {
        return true;
    }

    @Override // p190P9.AbstractC1941G0
    /* JADX INFO: renamed from: w */
    public void mo7482w(Throwable th) {
        this.f7022e.mo7587g(m7531u());
    }
}
