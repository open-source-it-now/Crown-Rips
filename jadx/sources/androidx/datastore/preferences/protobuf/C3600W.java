package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3600W implements InterfaceC3586H {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3588J f14127a;

    /* JADX INFO: renamed from: b */
    private final String f14128b;

    /* JADX INFO: renamed from: c */
    private final Object[] f14129c;

    /* JADX INFO: renamed from: d */
    private final int f14130d;

    C3600W(InterfaceC3588J interfaceC3588J, String str, Object[] objArr) {
        this.f14127a = interfaceC3588J;
        this.f14128b = str;
        this.f14129c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f14130d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f14130d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3586H
    /* JADX INFO: renamed from: a */
    public boolean mo14837a() {
        return (this.f14130d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3586H
    /* JADX INFO: renamed from: b */
    public InterfaceC3588J mo14838b() {
        return this.f14127a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3586H
    /* JADX INFO: renamed from: c */
    public EnumC3597T mo14839c() {
        int i10 = this.f14130d;
        if ((i10 & 1) != 0) {
            return EnumC3597T.PROTO2;
        }
        return (i10 & 4) == 4 ? EnumC3597T.EDITIONS : EnumC3597T.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    Object[] m14938d() {
        return this.f14129c;
    }

    /* JADX INFO: renamed from: e */
    String m14939e() {
        return this.f14128b;
    }
}
