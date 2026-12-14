package com.appsflyer.internal;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFk1iSDK {
    public int getMediationNetwork;
    public int getMonetizationNetwork;
    public int getRevenue;

    public static int getMediationNetwork(int i10) {
        AFk1xSDK aFk1xSDK = AFk1xSDK.getMonetizationNetwork;
        int i11 = (i10 >>> 24) & JfifUtil.MARKER_FIRST_BYTE;
        int i12 = (i10 >>> 16) & JfifUtil.MARKER_FIRST_BYTE;
        int i13 = (i10 >>> 8) & JfifUtil.MARKER_FIRST_BYTE;
        int i14 = i10 & JfifUtil.MARKER_FIRST_BYTE;
        int[][] iArr = aFk1xSDK.AFAdRevenueData;
        return ((iArr[0][i11] + iArr[1][i12]) ^ iArr[2][i13]) + iArr[3][i14];
    }

    public static void getMonetizationNetwork(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }
}
