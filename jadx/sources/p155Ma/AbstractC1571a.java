package p155Ma;

/* JADX INFO: renamed from: Ma.a */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1571a {
    /* JADX INFO: renamed from: a */
    private static long m5905a(byte[] bArr, int i10) {
        return (((long) (bArr[i10 + 2] & 255)) << 16) | ((long) (bArr[i10] & 255)) | (((long) (bArr[i10 + 1] & 255)) << 8);
    }

    /* JADX INFO: renamed from: b */
    private static long m5906b(byte[] bArr, int i10) {
        return (((long) (bArr[i10 + 3] & 255)) << 24) | ((long) (bArr[i10] & 255)) | (((long) (bArr[i10 + 1] & 255)) << 8) | (((long) (bArr[i10 + 2] & 255)) << 16);
    }

    /* JADX INFO: renamed from: c */
    public static void m5907c(C1579i c1579i, byte[] bArr, int i10) {
        if (i10 != 3) {
            for (int i11 = 0; i11 < 32; i11++) {
                long jM5906b = m5906b(bArr, i11 * 4);
                long j10 = (jM5906b & 1431655765) + ((jM5906b >> 1) & 1431655765);
                for (int i12 = 0; i12 < 8; i12++) {
                    int i13 = i12 * 4;
                    c1579i.m5945j((i11 * 8) + i12, (short) (((short) ((j10 >> i13) & 3)) - ((short) (3 & (j10 >> (i13 + i10))))));
                }
            }
            return;
        }
        for (int i14 = 0; i14 < 64; i14++) {
            long jM5905a = m5905a(bArr, i14 * 3);
            long j11 = (jM5905a & 2396745) + ((jM5905a >> 1) & 2396745) + ((jM5905a >> 2) & 2396745);
            for (int i15 = 0; i15 < 4; i15++) {
                int i16 = i15 * 6;
                c1579i.m5945j((i14 * 4) + i15, (short) (((short) ((j11 >> i16) & 7)) - ((short) (7 & (j11 >> (i16 + 3))))));
            }
        }
    }
}
