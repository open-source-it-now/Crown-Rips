package p299Ya;

/* JADX INFO: renamed from: Ya.n */
/* JADX INFO: loaded from: classes.dex */
final class C3084n {

    /* JADX INFO: renamed from: a */
    private final byte[][] f11029a;

    protected C3084n(C3083m c3083m, byte[][] bArr) {
        if (c3083m == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (AbstractC3070A.m11899k(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        }
        if (bArr.length != c3083m.m11983a()) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != c3083m.m11985c()) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.f11029a = AbstractC3070A.m11892d(bArr);
    }

    /* JADX INFO: renamed from: a */
    protected byte[][] m11987a() {
        return AbstractC3070A.m11892d(this.f11029a);
    }
}
