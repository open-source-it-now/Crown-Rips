package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1sSDK extends AFf1rSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventType = 0;
    private static long AFKeystoreWrapper = -7016867683534703567L;
    private static int AFLogger = 1;
    private final AFc1fSDK copy;
    private final AFg1vSDK copydefault;
    private final String hashCode;
    private final AFc1kSDK toString;

    public AFf1sSDK(String str, AFd1zSDK aFd1zSDK) {
        super(new AFf1aSDK(), aFd1zSDK, str);
        this.toString = aFd1zSDK.AFAdRevenueData();
        this.copy = aFd1zSDK.registerClient();
        this.hashCode = str;
        this.copydefault = aFd1zSDK.areAllFieldsValid();
    }

    public static /* synthetic */ Object AFAdRevenueData(Object[] objArr, int i10, int i11, int i12) {
        int i13 = ~((~i10) | (~i11));
        int i14 = ~i12;
        int i15 = (i10 * 829) + (i11 * 829) + ((i13 | (~(i14 | i10 | i11))) * (-828));
        int i16 = i10 | i11;
        if (i15 + ((i16 | i14) * (-828)) + ((~i16) * 828) == 1) {
            return getMediationNetwork(objArr);
        }
        AFf1sSDK aFf1sSDK = (AFf1sSDK) objArr[0];
        int i17 = AFInAppEventType + 9;
        AFLogger = i17 % 128;
        int i18 = i17 % 2;
        ((AFf1rSDK) aFf1sSDK).component2.getRevenue("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        AFInAppEventType = (AFLogger + 5) % 128;
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m18864a(String str, int i10, Object[] objArr) {
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1qSDK aFk1qSDK = new AFk1qSDK();
        aFk1qSDK.getMonetizationNetwork = i10;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1qSDK.getMediationNetwork = 0;
        while (true) {
            int i11 = aFk1qSDK.getMediationNetwork;
            if (i11 >= cArr.length) {
                break;
            }
            $11 = ($10 + 45) % 128;
            jArr[i11] = (((long) cArr[i11]) ^ (((long) i11) * ((long) aFk1qSDK.getMonetizationNetwork))) ^ (AFKeystoreWrapper ^ 4058599813193289363L);
            aFk1qSDK.getMediationNetwork = i11 + 1;
        }
        char[] cArr2 = new char[length];
        aFk1qSDK.getMediationNetwork = 0;
        while (true) {
            int i12 = aFk1qSDK.getMediationNetwork;
            if (i12 >= cArr.length) {
                break;
            }
            $10 = ($11 + 1) % 128;
            cArr2[i12] = (char) jArr[i12];
            aFk1qSDK.getMediationNetwork = i12 + 1;
        }
        String str2 = new String(cArr2);
        int i13 = $11 + 7;
        $10 = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private void copydefault() {
        AFAdRevenueData(new Object[]{this}, 2011239149, -2011239149, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFf1sSDK aFf1sSDK = (AFf1sSDK) objArr[0];
        PackageManager packageManager = (PackageManager) objArr[1];
        int i10 = AFLogger + 13;
        AFInAppEventType = i10 % 128;
        if (i10 % 2 != 0) {
            ApplicationInfo applicationInfo = aFf1sSDK.toString.m18850n_().applicationInfo;
            throw null;
        }
        ApplicationInfo applicationInfo2 = aFf1sSDK.toString.m18850n_().applicationInfo;
        if (applicationInfo2 == null) {
            AFInAppEventType = (AFLogger + 15) % 128;
            return "";
        }
        String string = packageManager.getApplicationLabel(applicationInfo2).toString();
        AFInAppEventType = (AFLogger + 59) % 128;
        return string;
    }

    /* JADX INFO: renamed from: s_ */
    private String m18865s_(PackageManager packageManager) {
        return (String) AFAdRevenueData(new Object[]{this, packageManager}, -1805871763, 1805871764, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final void component3(AFh1sSDK aFh1sSDK) {
        AFInAppEventType = (AFLogger + 31) % 128;
        String monetizationNetwork = this.toString.getMonetizationNetwork();
        if (monetizationNetwork != null) {
            int i10 = AFInAppEventType + 91;
            AFLogger = i10 % 128;
            if (i10 % 2 == 0) {
                aFh1sSDK.getMonetizationNetwork("advertiserId", monetizationNetwork);
                throw null;
            }
            aFh1sSDK.getMonetizationNetwork("advertiserId", monetizationNetwork);
        }
        AFLogger = (AFInAppEventType + 29) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1bSDK
    protected final boolean copy() {
        int i10 = (AFInAppEventType + 7) % 128;
        AFLogger = i10;
        int i11 = i10 + 85;
        AFInAppEventType = i11 % 128;
        if (i11 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final void getCurrencyIso4217Code(AFh1sSDK aFh1sSDK) {
        AFLogger = (AFInAppEventType + 115) % 128;
    }

    @Override // com.appsflyer.internal.AFe1bSDK, com.appsflyer.internal.AFe1uSDK
    public final void getMonetizationNetwork() {
        AFLogger = (AFInAppEventType + 61) % 128;
        super.getMonetizationNetwork();
        ResponseNetwork responseNetwork = ((AFe1bSDK) this).component4;
        if (responseNetwork != null) {
            AFInAppEventType = (AFLogger + 97) % 128;
            if (responseNetwork.isSuccessful()) {
                AFLogger = (AFInAppEventType + 47) % 128;
                AFAdRevenueData(new Object[]{this}, 2011239149, -2011239149, System.identityHashCode(this));
            }
        }
        AFInAppEventType = (AFLogger + 95) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final void getRevenue(AFh1sSDK aFh1sSDK) {
        AFInAppEventType = (AFLogger + 19) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:30:0x0101  */
    /* JADX WARN: Code duplicated, block: B:33:0x015e  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r2.getCurrencyIso4217Code() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r9.getMonetizationNetwork("app_version_code", java.lang.Integer.toString(r8.toString.m18850n_().versionCode));
        r9.getMonetizationNetwork("app_version_name", r8.toString.m18850n_().versionName);
        r9.getMonetizationNetwork("app_name", (java.lang.String) AFAdRevenueData(new java.lang.Object[]{r8, r0.getPackageManager()}, -1805871763, 1805871764, java.lang.System.identityHashCode(r8)));
        r9.getMonetizationNetwork("installDate", com.appsflyer.internal.AFa1tSDK.getCurrencyIso4217Code(new java.text.SimpleDateFormat("yyyy-MM-dd_HHmmssZ", java.util.Locale.US), r8.toString.m18850n_().firstInstallTime));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0088, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0089, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting application version info.", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x016c, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0178, code lost:
    
        throw new java.lang.IllegalStateException("CustomerUserId not set, register is not sent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0180, code lost:
    
        throw new java.lang.IllegalStateException("Context is not provided, can't send register request");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r0 != null) goto L9;
     */
    @Override // com.appsflyer.internal.AFf1rSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void AFAdRevenueData(AFh1sSDK aFh1sSDK) {
        Context context;
        AFa1tSDK mediationNetwork;
        AFb1mSDK aFb1mSDKM18836l_;
        String strComponent1;
        int i10 = AFLogger + 117;
        AFInAppEventType = i10 % 128;
        if (i10 % 2 != 0) {
            super.AFAdRevenueData(aFh1sSDK);
            context = this.copy.getCurrencyIso4217Code;
            mediationNetwork = AFa1tSDK.getMediationNetwork();
            int i11 = 61 / 0;
        } else {
            super.AFAdRevenueData(aFh1sSDK);
            context = this.copy.getCurrencyIso4217Code;
            mediationNetwork = AFa1tSDK.getMediationNetwork();
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            aFh1sSDK.getMonetizationNetwork(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        }
        aFb1mSDKM18836l_ = AFb1jSDK.m18836l_(context.getContentResolver());
        if (aFb1mSDKM18836l_ != null) {
            aFh1sSDK.getMonetizationNetwork("amazon_aid", aFb1mSDKM18836l_.getRevenue);
            aFh1sSDK.getMonetizationNetwork("amazon_aid_limit", String.valueOf(aFb1mSDKM18836l_.getMonetizationNetwork));
            AFInAppEventType = (AFLogger + 59) % 128;
        }
        aFh1sSDK.getMonetizationNetwork("devkey", ((AFe1bSDK) this).component1.getMonetizationNetwork());
        aFh1sSDK.getMonetizationNetwork("uid", AFb1iSDK.getCurrencyIso4217Code(this.toString.getCurrencyIso4217Code));
        aFh1sSDK.getMonetizationNetwork("af_gcm_token", this.hashCode);
        aFh1sSDK.getMonetizationNetwork("launch_counter", Integer.toString(((AFf1rSDK) this).component2.getCurrencyIso4217Code("appsFlyerCount", 0)));
        aFh1sSDK.getMonetizationNetwork("sdk", Integer.toString(Build.VERSION.SDK_INT));
        strComponent1 = this.toString.component1();
        if (strComponent1 != null) {
            AFLogger = (AFInAppEventType + 33) % 128;
            aFh1sSDK.getMonetizationNetwork(AppsFlyerProperties.CHANNEL, strComponent1);
        }
        this.copydefault.getCurrencyIso4217Code(aFh1sSDK.AFAdRevenueData);
        aFh1sSDK.AFAdRevenueData.remove("ivc");
        String strAFAdRevenueData = AFa1tSDK.AFAdRevenueData();
        if (strAFAdRevenueData != null) {
            int i12 = AFLogger + 55;
            AFInAppEventType = i12 % 128;
            if (i12 % 2 != 0) {
                aFh1sSDK.getMonetizationNetwork("appUserId", strAFAdRevenueData);
                int i13 = 94 / 0;
            } else {
                aFh1sSDK.getMonetizationNetwork("appUserId", strAFAdRevenueData);
            }
        }
        try {
            aFh1sSDK.getMonetizationNetwork("model", Build.MODEL);
            Object[] objArr = new Object[1];
            m18864a("뫀矡₡\udd5f踂", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 52529, objArr);
            aFh1sSDK.getMonetizationNetwork(((String) objArr[0]).intern(), Build.BRAND);
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting device brand and model.", th);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            aFh1sSDK.getMonetizationNetwork(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        }
        aFb1mSDKM18836l_ = AFb1jSDK.m18836l_(context.getContentResolver());
        if (aFb1mSDKM18836l_ != null) {
            aFh1sSDK.getMonetizationNetwork("amazon_aid", aFb1mSDKM18836l_.getRevenue);
            aFh1sSDK.getMonetizationNetwork("amazon_aid_limit", String.valueOf(aFb1mSDKM18836l_.getMonetizationNetwork));
            AFInAppEventType = (AFLogger + 59) % 128;
        }
        aFh1sSDK.getMonetizationNetwork("devkey", ((AFe1bSDK) this).component1.getMonetizationNetwork());
        aFh1sSDK.getMonetizationNetwork("uid", AFb1iSDK.getCurrencyIso4217Code(this.toString.getCurrencyIso4217Code));
        aFh1sSDK.getMonetizationNetwork("af_gcm_token", this.hashCode);
        aFh1sSDK.getMonetizationNetwork("launch_counter", Integer.toString(((AFf1rSDK) this).component2.getCurrencyIso4217Code("appsFlyerCount", 0)));
        aFh1sSDK.getMonetizationNetwork("sdk", Integer.toString(Build.VERSION.SDK_INT));
        strComponent1 = this.toString.component1();
        if (strComponent1 != null) {
            AFLogger = (AFInAppEventType + 33) % 128;
            aFh1sSDK.getMonetizationNetwork(AppsFlyerProperties.CHANNEL, strComponent1);
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final void getMediationNetwork(AFh1sSDK aFh1sSDK) {
        AFInAppEventType = (AFLogger + 125) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final void getMonetizationNetwork(AFh1sSDK aFh1sSDK) {
        AFLogger = (AFInAppEventType + 7) % 128;
    }
}
