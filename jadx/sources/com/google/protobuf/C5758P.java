package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5758P implements InterfaceC5744B {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5746D f22237a;

    /* JADX INFO: renamed from: b */
    private final String f22238b;

    /* JADX INFO: renamed from: c */
    private final Object[] f22239c;

    /* JADX INFO: renamed from: d */
    private final int f22240d;

    C5758P(InterfaceC5746D interfaceC5746D, String str, Object[] objArr) {
        this.f22237a = interfaceC5746D;
        this.f22238b = str;
        this.f22239c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f22240d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f22240d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC5744B
    /* JADX INFO: renamed from: a */
    public boolean mo24488a() {
        return (this.f22240d & 2) == 2;
    }

    @Override // com.google.protobuf.InterfaceC5744B
    /* JADX INFO: renamed from: b */
    public InterfaceC5746D mo24489b() {
        return this.f22237a;
    }

    @Override // com.google.protobuf.InterfaceC5744B
    /* JADX INFO: renamed from: c */
    public EnumC5755M mo24490c() {
        int i10 = this.f22240d;
        if ((i10 & 1) != 0) {
            return EnumC5755M.PROTO2;
        }
        return (i10 & 4) == 4 ? EnumC5755M.EDITIONS : EnumC5755M.PROTO3;
    }

    /* JADX INFO: renamed from: d */
    Object[] m24574d() {
        return this.f22239c;
    }

    /* JADX INFO: renamed from: e */
    String m24575e() {
        return this.f22238b;
    }
}
