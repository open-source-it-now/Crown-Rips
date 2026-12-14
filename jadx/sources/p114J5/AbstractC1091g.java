package p114J5;

import p126K5.C1223a;

/* JADX INFO: renamed from: J5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC1091g {

    /* JADX INFO: renamed from: b */
    static final AbstractC1091g f3505b = new C1089e(null, 0, 0);

    /* JADX INFO: renamed from: a */
    private final AbstractC1091g f3506a;

    AbstractC1091g(AbstractC1091g abstractC1091g) {
        this.f3506a = abstractC1091g;
    }

    /* JADX INFO: renamed from: a */
    final AbstractC1091g m4152a(int i10, int i11) {
        return new C1089e(this, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    final AbstractC1091g m4153b(int i10, int i11) {
        return new C1086b(this, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    abstract void mo4126c(C1223a c1223a, byte[] bArr);

    /* JADX INFO: renamed from: d */
    final AbstractC1091g m4154d() {
        return this.f3506a;
    }
}
