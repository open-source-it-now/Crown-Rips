package p303Z2;

import p039D2.C0434c;

/* JADX INFO: renamed from: Z2.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3125h implements InterfaceC3121d {

    /* JADX INFO: renamed from: a */
    private final int f11158a;

    public C3125h(int i10) {
        this.f11158a = i10;
    }

    @Override // p303Z2.InterfaceC3121d
    public InterfaceC3120c createImageTranscoder(C0434c c0434c, boolean z10) {
        return new C3124g(z10, this.f11158a);
    }
}
