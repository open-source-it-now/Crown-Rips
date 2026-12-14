package com.appsflyer.internal;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1rSDK {
    public static boolean getRevenue(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        int iAFAdRevenueData = AFj1aSDK.AFAdRevenueData(str);
        int iAFAdRevenueData2 = AFj1aSDK.AFAdRevenueData(str2);
        Pair<Integer, Integer> mediationNetwork = AFd1pSDK.getMediationNetwork(str2);
        Pair<Integer, Integer> currencyIso4217Code = AFd1pSDK.getCurrencyIso4217Code(str2);
        if (iAFAdRevenueData2 != -1 && mediationNetwork == null) {
            return iAFAdRevenueData2 == iAFAdRevenueData;
        }
        if (currencyIso4217Code != null) {
            return ((Number) currencyIso4217Code.m34239c()).intValue() <= iAFAdRevenueData && iAFAdRevenueData <= ((Number) currencyIso4217Code.m34240d()).intValue();
        }
        return mediationNetwork != null && ((Number) mediationNetwork.m34239c()).intValue() <= iAFAdRevenueData && iAFAdRevenueData <= ((Number) mediationNetwork.m34240d()).intValue();
    }
}
