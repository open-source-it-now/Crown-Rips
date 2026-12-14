package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFk1vSDK {
    static long[] getMediationNetwork(int i10, int i11) {
        long[] jArr = new long[4];
        jArr[0] = (((long) i11) & 4294967295L) | ((((long) i10) & 4294967295L) << 32);
        for (int i12 = 1; i12 < 4; i12++) {
            long j10 = jArr[i12 - 1];
            jArr[i12] = ((j10 ^ (j10 >> 30)) * 1812433253) + ((long) i12);
        }
        return jArr;
    }
}
