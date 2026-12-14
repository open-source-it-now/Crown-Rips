package com.appsflyer.internal;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface AFg1vSDK {
    void AFAdRevenueData(AFh1sSDK aFh1sSDK);

    void AFAdRevenueData(Map<String, Object> map);

    long getCurrencyIso4217Code();

    void getCurrencyIso4217Code(AFh1sSDK aFh1sSDK);

    void getCurrencyIso4217Code(Map<String, Object> map);

    void getMediationNetwork(AFh1sSDK aFh1sSDK);

    void getMediationNetwork(Map<String, Object> map);

    void getMonetizationNetwork(AFh1sSDK aFh1sSDK);

    void getMonetizationNetwork(Map<String, Object> map, int i10, int i11);

    void getRevenue(AFh1sSDK aFh1sSDK);

    void getRevenue(Map<String, Object> map);

    void getRevenue(Map<String, Object> map, AFe1lSDK aFe1lSDK);
}
