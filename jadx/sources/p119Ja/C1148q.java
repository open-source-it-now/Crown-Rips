package p119Ja;

import la.InterfaceC8232j;

/* JADX INFO: renamed from: Ja.q */
/* JADX INFO: loaded from: classes.dex */
class C1148q {

    /* JADX INFO: renamed from: a */
    private final byte[] f3765a;

    /* JADX INFO: renamed from: b */
    private final byte[] f3766b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8232j f3767c;

    /* JADX INFO: renamed from: d */
    private int f3768d;

    /* JADX INFO: renamed from: e */
    private int f3769e;

    public C1148q(byte[] bArr, byte[] bArr2, InterfaceC8232j interfaceC8232j) {
        this.f3765a = bArr;
        this.f3766b = bArr2;
        this.f3767c = interfaceC8232j;
    }

    /* JADX INFO: renamed from: a */
    public void m4343a(byte[] bArr, boolean z10) {
        m4344b(bArr, z10, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m4344b(byte[] bArr, boolean z10, int i10) {
        m4345c(bArr, i10);
        if (z10) {
            this.f3769e++;
        }
    }

    /* JADX INFO: renamed from: c */
    public byte[] m4345c(byte[] bArr, int i10) {
        if (bArr.length - i10 < this.f3767c.mo4276e()) {
            throw new IllegalArgumentException("target length is less than digest size.");
        }
        InterfaceC8232j interfaceC8232j = this.f3767c;
        byte[] bArr2 = this.f3765a;
        interfaceC8232j.update(bArr2, 0, bArr2.length);
        this.f3767c.mo4274b((byte) (this.f3768d >>> 24));
        this.f3767c.mo4274b((byte) (this.f3768d >>> 16));
        this.f3767c.mo4274b((byte) (this.f3768d >>> 8));
        this.f3767c.mo4274b((byte) this.f3768d);
        this.f3767c.mo4274b((byte) (this.f3769e >>> 8));
        this.f3767c.mo4274b((byte) this.f3769e);
        this.f3767c.mo4274b((byte) -1);
        InterfaceC8232j interfaceC8232j2 = this.f3767c;
        byte[] bArr3 = this.f3766b;
        interfaceC8232j2.update(bArr3, 0, bArr3.length);
        this.f3767c.mo4273a(bArr, i10);
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public void m4346d(int i10) {
        this.f3769e = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m4347e(int i10) {
        this.f3768d = i10;
    }
}
