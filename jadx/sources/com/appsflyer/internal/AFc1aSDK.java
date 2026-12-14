package com.appsflyer.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface AFc1aSDK {
    List<ExceptionInfo> AFAdRevenueData();

    void AFAdRevenueData(int i10, int i11);

    String getCurrencyIso4217Code(Throwable th, String str);

    boolean getMediationNetwork();

    int getRevenue();

    boolean getRevenue(String... strArr);
}
