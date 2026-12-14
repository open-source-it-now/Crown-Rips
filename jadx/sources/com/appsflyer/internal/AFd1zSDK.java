package com.appsflyer.internal;

import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface AFd1zSDK {
    AFc1kSDK AFAdRevenueData();

    AFf1kSDK AFInAppEventParameterName();

    AFe1vSDK AFInAppEventType();

    AFc1vSDK AFKeystoreWrapper();

    AFi1lSDK AFLogger();

    AFh1ySDK afDebugLog();

    AFa1gSDK afErrorLog();

    AFh1wSDK afErrorLogForExcManagerOnly();

    AFb1bSDK afInfoLog();

    AFd1xSDK afLogForce();

    AFb1hSDK afVerboseLog();

    AFg1vSDK areAllFieldsValid();

    PurchaseHandler component1();

    AFh1uSDK component2();

    AFf1mSDK component3();

    AFj1oSDK component4();

    AFd1lSDK copy();

    AFj1rSDK copydefault();

    /* JADX INFO: renamed from: d */
    AFi1xSDK mo18843d();

    /* JADX INFO: renamed from: e */
    AFc1gSDK mo18844e();

    AFe1qSDK equals();

    AFf1gSDK force();

    ExecutorService getCurrencyIso4217Code();

    AFc1jSDK getMediationNetwork();

    ScheduledExecutorService getMonetizationNetwork();

    AFd1mSDK getRevenue();

    /* JADX INFO: renamed from: i */
    AFa1oSDK mo18845i();

    AFc1fSDK registerClient();

    AFa1aSDK unregisterClient();

    /* JADX INFO: renamed from: v */
    AFi1nSDK mo18846v();

    /* JADX INFO: renamed from: w */
    AFi1rSDK mo18847w();
}
