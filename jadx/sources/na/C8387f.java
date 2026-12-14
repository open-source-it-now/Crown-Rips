package na;

import la.EnumC8226d;

/* JADX INFO: renamed from: na.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8387f extends AbstractC8383b {
    public C8387f(int i10) {
        super(m36251r(i10), EnumC8226d.ANY);
    }

    /* JADX INFO: renamed from: r */
    private static int m36251r(int i10) {
        if (i10 == 224 || i10 == 256 || i10 == 384 || i10 == 512) {
            return i10;
        }
        throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHA-3");
    }

    @Override // na.AbstractC8383b, la.InterfaceC8232j
    /* JADX INFO: renamed from: a */
    public int mo4273a(byte[] bArr, int i10) {
        m36227k(2, 2);
        return super.mo4273a(bArr, i10);
    }

    @Override // la.InterfaceC8232j
    /* JADX INFO: renamed from: d */
    public String mo4275d() {
        return "SHA3-" + this.f31754f;
    }
}
