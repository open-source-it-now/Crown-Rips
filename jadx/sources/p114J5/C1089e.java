package p114J5;

import p126K5.C1223a;

/* JADX INFO: renamed from: J5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1089e extends AbstractC1091g {

    /* JADX INFO: renamed from: c */
    private final short f3498c;

    /* JADX INFO: renamed from: d */
    private final short f3499d;

    C1089e(AbstractC1091g abstractC1091g, int i10, int i11) {
        super(abstractC1091g);
        this.f3498c = (short) i10;
        this.f3499d = (short) i11;
    }

    @Override // p114J5.AbstractC1091g
    /* JADX INFO: renamed from: c */
    void mo4126c(C1223a c1223a, byte[] bArr) {
        c1223a.m4578c(this.f3498c, this.f3499d);
    }

    public String toString() {
        short s10 = this.f3498c;
        short s11 = this.f3499d;
        return "<" + Integer.toBinaryString((1 << this.f3499d) | (s10 & ((1 << s11) - 1)) | (1 << s11)).substring(1) + '>';
    }
}
