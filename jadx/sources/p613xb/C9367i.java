package p613xb;

/* JADX INFO: renamed from: xb.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C9367i {

    /* JADX INFO: renamed from: a */
    private byte[] f35029a;

    /* JADX INFO: renamed from: b */
    private int[] f35030b;

    C9367i() {
    }

    /* JADX INFO: renamed from: a */
    static void m39945a(C9367i c9367i, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int[] iArr = c9367i.f35030b;
            byte[] bArr = c9367i.f35029a;
            int i12 = i11 * 4;
            iArr[i11] = ((bArr[i12 + 3] & 255) << 24) | (bArr[i12] & 255) | ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12 + 2] & 255) << 16);
        }
    }

    /* JADX INFO: renamed from: b */
    static void m39946b(C9367i c9367i, byte[] bArr, int[] iArr) {
        c9367i.f35029a = bArr;
        c9367i.f35030b = iArr;
    }
}
