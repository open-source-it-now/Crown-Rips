package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.appsflyer.AFLogger;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFj1wSDK extends AFj1zSDK {
    final ProviderInfo getMediationNetwork;
    private final AFd1zSDK getMonetizationNetwork;

    public AFj1wSDK(ProviderInfo providerInfo, Runnable runnable, AFd1zSDK aFd1zSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.getMonetizationNetwork = aFd1zSDK;
        this.getMediationNetwork = providerInfo;
    }

    /* JADX INFO: renamed from: B_ */
    public static ContentProviderClient m18917B_(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e10) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to SecurityException", e10, false, true, false);
            return null;
        } catch (Throwable th) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to unexpected throwable", th, false, true, false);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFj1zSDK
    public final void getMonetizationNetwork(final Context context) {
        this.getMonetizationNetwork.getCurrencyIso4217Code().execute(new Runnable() { // from class: com.appsflyer.internal.AFj1wSDK.4
            @Override // java.lang.Runnable
            public final void run() {
                Cursor cursorQuery;
                AFj1wSDK aFj1wSDK = AFj1wSDK.this;
                aFj1wSDK.areAllFieldsValid = System.currentTimeMillis();
                aFj1wSDK.component2 = AFj1zSDK.AFa1ySDK.STARTED;
                aFj1wSDK.addObserver(new AFj1zSDK.C42473());
                StringBuilder sb2 = new StringBuilder("content://");
                sb2.append(AFj1wSDK.this.getMediationNetwork.authority);
                sb2.append("/transaction_id");
                Uri uri = Uri.parse(sb2.toString());
                ContentProviderClient contentProviderClientM18917B_ = AFj1wSDK.m18917B_(context, uri);
                try {
                    if (contentProviderClientM18917B_ != null) {
                        StringBuilder sb3 = new StringBuilder("app_id=");
                        sb3.append(context.getPackageName());
                        cursorQuery = contentProviderClientM18917B_.query(uri, null, sb3.toString(), null, null);
                    } else {
                        cursorQuery = null;
                    }
                } catch (RemoteException e10) {
                    AFLogger.INSTANCE.m18872e(AFg1cSDK.PREINSTALL, "Failed to query unstable content providerClient", e10, false, true, false);
                    cursorQuery = null;
                } catch (DeadObjectException e11) {
                    AFLogger.INSTANCE.m18872e(AFg1cSDK.PREINSTALL, "Failed to acquire unstable content providerClient", e11, false, true, false);
                    cursorQuery = null;
                } catch (Throwable th) {
                    AFLogger.INSTANCE.m18872e(AFg1cSDK.PREINSTALL, "Error to get data from providerClient ", th, false, true, false);
                    cursorQuery = null;
                } finally {
                    contentProviderClientM18917B_.close();
                }
                if (cursorQuery != null) {
                    int columnIndex = cursorQuery.getColumnIndex(FirebaseAnalytics.Param.TRANSACTION_ID);
                    if (columnIndex == -1) {
                        AFLogger.INSTANCE.m18875w(AFg1cSDK.PREINSTALL, "Wrong column name");
                        AFj1wSDK.this.getCurrencyIso4217Code.put("response", "FEATURE_NOT_SUPPORTED");
                    } else {
                        AFj1wSDK.this.getCurrencyIso4217Code.put("response", "OK");
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(columnIndex);
                            cursorQuery.close();
                            if (string != null && !string.isEmpty()) {
                                AFj1wSDK.this.getCurrencyIso4217Code.put("referrer", string);
                            }
                        }
                    }
                    cursorQuery.close();
                } else {
                    AFLogger.INSTANCE.m18875w(AFg1cSDK.PREINSTALL, "ContentProvider query failed, got null Cursor");
                    AFj1wSDK.this.getCurrencyIso4217Code.put("response", "SERVICE_UNAVAILABLE");
                }
                AFj1wSDK aFj1wSDK2 = AFj1wSDK.this;
                aFj1wSDK2.getCurrencyIso4217Code.put("api_ver", Long.valueOf(AFj1pSDK.getCurrencyIso4217Code(context, ((PackageItemInfo) aFj1wSDK2.getMediationNetwork).packageName)));
                AFj1wSDK aFj1wSDK3 = AFj1wSDK.this;
                aFj1wSDK3.getCurrencyIso4217Code.put("api_ver_name", AFj1pSDK.getMonetizationNetwork(context, ((PackageItemInfo) aFj1wSDK3.getMediationNetwork).packageName));
                AFj1wSDK.this.getCurrencyIso4217Code();
            }
        });
    }
}
