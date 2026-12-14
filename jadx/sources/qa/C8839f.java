package qa;

import la.InterfaceC8224b;

/* JADX INFO: renamed from: qa.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8839f implements InterfaceC8224b {

    /* JADX INFO: renamed from: a */
    private byte[] f33027a;

    private C8839f(int i10) {
        this.f33027a = new byte[i10];
    }

    /* JADX INFO: renamed from: a */
    public byte[] m37756a() {
        return this.f33027a;
    }

    public C8839f(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public C8839f(byte[] bArr, int i10, int i11) {
        this(i11);
        System.arraycopy(bArr, i10, this.f33027a, 0, i11);
    }
}
