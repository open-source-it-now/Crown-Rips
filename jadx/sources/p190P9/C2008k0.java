package p190P9;

/* JADX INFO: renamed from: P9.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2008k0 implements InterfaceC2034x0 {

    /* JADX INFO: renamed from: a */
    private final boolean f6994a;

    public C2008k0(boolean z10) {
        this.f6994a = z10;
    }

    @Override // p190P9.InterfaceC2034x0
    /* JADX INFO: renamed from: b */
    public C1953M0 mo7530b() {
        return null;
    }

    @Override // p190P9.InterfaceC2034x0
    public boolean isActive() {
        return this.f6994a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
