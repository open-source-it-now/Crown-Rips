package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.FirebaseMessagingServiceListener;
import com.google.firebase.messaging.FirebaseMessagingService;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1bSDK {
    public final AFc1jSDK getCurrencyIso4217Code;

    public AFf1bSDK(Context context) {
        this.getCurrencyIso4217Code = AFa1tSDK.getMediationNetwork().getMediationNetwork(context);
    }

    public static boolean getMonetizationNetwork(AFc1jSDK aFc1jSDK) {
        return aFc1jSDK.getRevenue("sentRegisterRequestToAF");
    }

    public static boolean getRevenue(Context context) {
        if (AppsFlyerLib.getInstance().isStopped()) {
            return false;
        }
        try {
            String str = FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT;
            return AFj1pSDK.m18899L_(context, new Intent("com.google.firebase.MESSAGING_EVENT", null, context, FirebaseMessagingServiceListener.class));
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            AFLogger.INSTANCE.m18869e(AFg1cSDK.UNINSTALL, "An error occurred while trying to verify manifest declarations: ", th);
        }
    }

    public final AFg1xSDK getMonetizationNetwork() {
        String string;
        String string2;
        String revenue = this.getCurrencyIso4217Code.getRevenue("afUninstallToken", (String) null);
        long mediationNetwork = this.getCurrencyIso4217Code.getMediationNetwork("afUninstallToken_received_time", 0L);
        boolean revenue2 = this.getCurrencyIso4217Code.getRevenue("afUninstallToken_queued");
        this.getCurrencyIso4217Code.getRevenue("afUninstallToken_queued", false);
        if (revenue == null && (string2 = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] strArrSplit = string2.split(",");
            revenue = strArrSplit[strArrSplit.length - 1];
        }
        if (mediationNetwork == 0 && (string = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] strArrSplit2 = string.split(",");
            if (strArrSplit2.length >= 2) {
                try {
                    mediationNetwork = Long.parseLong(strArrSplit2[strArrSplit2.length - 2]);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (revenue != null) {
            return new AFg1xSDK(revenue, mediationNetwork, revenue2);
        }
        return null;
    }
}
