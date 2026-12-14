package p198Q5;

/* JADX INFO: renamed from: Q5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2070b {

    /* JADX INFO: renamed from: a */
    private final byte[] f7135a;

    /* JADX INFO: renamed from: b */
    private int f7136b = 0;

    C2070b(int i10) {
        this.f7135a = new byte[i10];
    }

    /* JADX INFO: renamed from: c */
    private void m7953c(int i10, boolean z10) {
        this.f7135a[i10] = z10 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: a */
    void m7954a(boolean z10, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f7136b;
            this.f7136b = i12 + 1;
            m7953c(i12, z10);
        }
    }

    /* JADX INFO: renamed from: b */
    byte[] m7955b(int i10) {
        int length = this.f7135a.length * i10;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = this.f7135a[i11 / i10];
        }
        return bArr;
    }
}
