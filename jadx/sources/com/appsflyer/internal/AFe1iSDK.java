package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFe1iSDK extends AFe1bSDK<String> {
    private final String component2;
    private final AFk1ySDK copy;
    private final AFc1kSDK copydefault;

    public AFe1iSDK(AFd1zSDK aFd1zSDK, String str, AFk1ySDK aFk1ySDK) {
        super(AFe1lSDK.IMPRESSIONS, new AFe1lSDK[]{AFe1lSDK.RC_CDN, AFe1lSDK.FETCH_ADVERTISING_ID}, aFd1zSDK, str);
        this.component2 = str;
        this.copy = aFk1ySDK;
        this.copydefault = aFd1zSDK.AFAdRevenueData();
    }

    @Override // com.appsflyer.internal.AFe1bSDK, com.appsflyer.internal.AFe1uSDK
    public final boolean AFAdRevenueData() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1bSDK
    protected final AppsFlyerRequestListener component1() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1bSDK
    protected final boolean copy() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1bSDK, com.appsflyer.internal.AFe1uSDK
    public final void getMonetizationNetwork() {
        super.getMonetizationNetwork();
        AFe1ySDK<Result> aFe1ySDK = ((AFe1bSDK) this).component4;
        if (aFe1ySDK != 0) {
            int statusCode = aFe1ySDK.getStatusCode();
            if (statusCode == 200) {
                StringBuilder sb2 = new StringBuilder("Cross promotion impressions success: ");
                sb2.append(this.component2);
                AFLogger.afInfoLog(sb2.toString(), false);
                return;
            }
            if (statusCode != 301 && statusCode != 302) {
                StringBuilder sb3 = new StringBuilder("call to ");
                sb3.append(this.component2);
                sb3.append(" failed: ");
                sb3.append(statusCode);
                AFLogger.afInfoLog(sb3.toString());
                return;
            }
            StringBuilder sb4 = new StringBuilder("Cross promotion redirection success: ");
            sb4.append(this.component2);
            AFLogger.afInfoLog(sb4.toString(), false);
            String strAFAdRevenueData = aFe1ySDK.AFAdRevenueData("Location");
            AFk1ySDK aFk1ySDK = this.copy;
            if (aFk1ySDK == null || strAFAdRevenueData == null) {
                return;
            }
            aFk1ySDK.getMonetizationNetwork = strAFAdRevenueData;
            Context context = aFk1ySDK.getRevenue.get();
            if (context != null) {
                try {
                    if (aFk1ySDK.getMonetizationNetwork != null) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aFk1ySDK.getMonetizationNetwork)).setFlags(268435456));
                    }
                } catch (Exception e10) {
                    AFLogger.afErrorLog("Failed to open cross promotion url, does OS have browser installed?".concat(String.valueOf(e10)), e10);
                }
            }
        }
    }

    @Override // com.appsflyer.internal.AFe1bSDK
    protected final AFd1fSDK<String> getRevenue(String str) {
        AFd1mSDK aFd1mSDK = ((AFe1bSDK) this).component3;
        String monetizationNetwork = this.copydefault.getMonetizationNetwork();
        return aFd1mSDK.getCurrencyIso4217Code(AFk1zSDK.getMediationNetwork(monetizationNetwork) ? this.component2 : Uri.parse(this.component2).buildUpon().appendQueryParameter("advertising_id", monetizationNetwork).build().toString());
    }
}
