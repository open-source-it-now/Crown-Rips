package p445k5;

/* JADX INFO: renamed from: k5.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7870A extends AbstractC7876d {

    /* JADX INFO: renamed from: a */
    private final int f30396a;

    /* JADX INFO: renamed from: b */
    private final boolean f30397b;

    /* synthetic */ C7870A(int i10, boolean z10, AbstractC7898z abstractC7898z) {
        this.f30396a = i10;
        this.f30397b = z10;
    }

    @Override // p445k5.AbstractC7876d
    /* JADX INFO: renamed from: a */
    public final boolean mo34064a() {
        return this.f30397b;
    }

    @Override // p445k5.AbstractC7876d
    /* JADX INFO: renamed from: b */
    public final int mo34065b() {
        return this.f30396a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7876d) {
            AbstractC7876d abstractC7876d = (AbstractC7876d) obj;
            if (this.f30396a == abstractC7876d.mo34065b() && this.f30397b == abstractC7876d.mo34064a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f30397b ? 1237 : 1231) ^ ((this.f30396a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f30396a + ", allowAssetPackDeletion=" + this.f30397b + "}";
    }
}
