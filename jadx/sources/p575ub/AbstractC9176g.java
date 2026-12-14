package p575ub;

/* JADX INFO: renamed from: ub.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9176g {
    /* JADX INFO: renamed from: a */
    public static int m39394a(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: b */
    public static long m39395b(byte[] bArr, int i10) {
        int iM39394a = m39394a(bArr, i10);
        return (((long) m39394a(bArr, i10 + 4)) & 4294967295L) | ((((long) iM39394a) & 4294967295L) << 32);
    }

    /* JADX INFO: renamed from: c */
    public static void m39396c(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    /* JADX INFO: renamed from: d */
    public static void m39397d(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    /* JADX INFO: renamed from: e */
    public static int m39398e(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: f */
    public static long m39399f(byte[] bArr, int i10) {
        return ((((long) m39398e(bArr, i10 + 4)) & 4294967295L) << 32) | (((long) m39398e(bArr, i10)) & 4294967295L);
    }

    /* JADX INFO: renamed from: g */
    public static short m39400g(byte[] bArr, int i10) {
        return (short) (((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255));
    }

    /* JADX INFO: renamed from: h */
    public static void m39401h(long j10, byte[] bArr, int i10) {
        m39396c((int) (j10 >>> 32), bArr, i10);
        m39396c((int) (j10 & 4294967295L), bArr, i10 + 4);
    }

    /* JADX INFO: renamed from: i */
    public static void m39402i(long j10, byte[] bArr, int i10) {
        m39397d((int) (4294967295L & j10), bArr, i10);
        m39397d((int) (j10 >>> 32), bArr, i10 + 4);
    }

    /* JADX INFO: renamed from: j */
    public static void m39403j(long[] jArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            m39402i(jArr[i10 + i13], bArr, i12);
            i12 += 8;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m39404k(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) (s10 >>> 8);
        bArr[i10 + 1] = (byte) s10;
    }

    /* JADX INFO: renamed from: l */
    public static void m39405l(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) s10;
        bArr[i10 + 1] = (byte) (s10 >>> 8);
    }
}
