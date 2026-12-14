package com.appsflyer.internal;

import com.appsflyer.AppsFlyerConsent;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1gSDK {
    public String AFAdRevenueData;
    public AppsFlyerConsent areAllFieldsValid;
    public boolean component1;
    public AdvertisingIdData component2;
    public AFd1dSDK component3;
    public boolean component4;
    public AFb1gSDK equals;
    public String getCurrencyIso4217Code;
    public AFb1qSDK getMediationNetwork;
    public AFb1uSDK getMonetizationNetwork;
    public String getRevenue;
    public String hashCode;

    public final boolean AFAdRevenueData() {
        return this.component4;
    }

    public final boolean getMonetizationNetwork() {
        return this.component1;
    }

    public final synchronized void getRevenue(AFd1dSDK aFd1dSDK) {
        this.component3 = aFd1dSDK;
    }
}
