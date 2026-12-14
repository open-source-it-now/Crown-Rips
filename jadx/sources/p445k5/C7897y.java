package p445k5;

/* JADX INFO: renamed from: k5.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7897y extends AbstractC7876d.a {

    /* JADX INFO: renamed from: a */
    private int f30454a;

    /* JADX INFO: renamed from: b */
    private boolean f30455b;

    /* JADX INFO: renamed from: c */
    private byte f30456c;

    C7897y() {
    }

    @Override // p445k5.AbstractC7876d.a
    /* JADX INFO: renamed from: a */
    public final AbstractC7876d mo34080a() {
        if (this.f30456c == 3) {
            return new C7870A(this.f30454a, this.f30455b, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f30456c & 1) == 0) {
            sb2.append(" appUpdateType");
        }
        if ((this.f30456c & 2) == 0) {
            sb2.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // p445k5.AbstractC7876d.a
    /* JADX INFO: renamed from: b */
    public final AbstractC7876d.a mo34081b(boolean z10) {
        this.f30455b = z10;
        this.f30456c = (byte) (this.f30456c | 2);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC7876d.a m34102c(int i10) {
        this.f30454a = i10;
        this.f30456c = (byte) (this.f30456c | 1);
        return this;
    }
}
