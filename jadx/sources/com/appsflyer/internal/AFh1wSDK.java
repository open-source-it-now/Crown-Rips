package com.appsflyer.internal;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface AFh1wSDK {
    boolean AFAdRevenueData();

    void getCurrencyIso4217Code(AFf1tSDK aFf1tSDK, Function0<Unit> function0);

    void getCurrencyIso4217Code(AFh1sSDK aFh1sSDK);

    void getMediationNetwork(AFh1sSDK aFh1sSDK);

    boolean getMediationNetwork();

    void getMonetizationNetwork(AFh1sSDK aFh1sSDK);

    void getRevenue();

    /* JADX INFO: renamed from: u_ */
    void mo18881u_(Intent intent, AFa1oSDK aFa1oSDK);
}
