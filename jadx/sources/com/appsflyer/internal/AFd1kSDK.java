package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.messaging.Constants;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1kSDK implements AFd1lSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] component3 = null;
    private static int copydefault = 1;
    private static final int getRevenue;
    private static long hashCode;
    private static int toString;
    private final AFd1zSDK component4;
    private List<String> getCurrencyIso4217Code = new ArrayList();
    private boolean getMediationNetwork = true;
    private final Map<String, Object> AFAdRevenueData = new HashMap();
    private SecureRandom areAllFieldsValid = new SecureRandom();
    private boolean component2 = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int getMonetizationNetwork = 0;
    private boolean component1 = false;

    static {
        component2();
        getRevenue = 98166;
        toString = (copydefault + 75) % 128;
    }

    public AFd1kSDK(AFd1zSDK aFd1zSDK) {
        this.component4 = aFd1zSDK;
    }

    public static /* synthetic */ Object AFAdRevenueData(Object[] objArr, int i10, int i11, int i12) {
        String message;
        int i13 = ~i12;
        int i14 = (i10 * (-559)) + (i11 * 561) + ((~(i13 | i10)) * (-560)) + ((~(i12 | (~i11) | i10)) * (-560)) + (((~((~i10) | i11)) | (~(i11 | i13))) * 560);
        if (i14 != 1) {
            if (i14 == 2) {
                return getMediationNetwork(objArr);
            }
            if (i14 != 3) {
                return getCurrencyIso4217Code(objArr);
            }
            AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
            int i15 = copydefault + 29;
            toString = i15 % 128;
            int i16 = i15 % 2;
            aFd1kSDK.component2 = false;
            return null;
        }
        AFd1kSDK aFd1kSDK2 = (AFd1kSDK) objArr[0];
        Throwable th = (Throwable) objArr[1];
        copydefault = (toString + 49) % 128;
        Throwable cause = th.getCause();
        String simpleName = th.getClass().getSimpleName();
        if (cause == null) {
            copydefault = (toString + 35) % 128;
            message = th.getMessage();
        } else {
            message = cause.getMessage();
        }
        aFd1kSDK2.AFAdRevenueData("exception", simpleName, getRevenue(message, cause == null ? th.getStackTrace() : cause.getStackTrace()));
        return null;
    }

    private void AFInAppEventParameterName() {
        copydefault = (toString + 101) % 128;
        this.component4.getMediationNetwork().getCurrencyIso4217Code("participantInProxy");
        toString = (copydefault + 3) % 128;
    }

    private boolean AFInAppEventType() {
        int i10 = copydefault + 49;
        toString = i10 % 128;
        int i11 = i10 % 2;
        AFc1jSDK mediationNetwork = this.component4.getMediationNetwork();
        if (i11 != 0) {
            mediationNetwork.getRevenue("participantInProxy");
            throw null;
        }
        boolean revenue = mediationNetwork.getRevenue("participantInProxy");
        int i12 = copydefault + 71;
        toString = i12 % 128;
        if (i12 % 2 == 0) {
            return revenue;
        }
        throw null;
    }

    /* JADX INFO: renamed from: a */
    private static void m18853a(int i10, int i11, char c10, Object[] objArr) {
        AFk1kSDK aFk1kSDK = new AFk1kSDK();
        long[] jArr = new long[i10];
        aFk1kSDK.getMediationNetwork = 0;
        while (true) {
            int i12 = aFk1kSDK.getMediationNetwork;
            if (i12 >= i10) {
                break;
            }
            int i13 = $10;
            $11 = (i13 + 85) % 128;
            jArr[i12] = (((long) ((char) (((long) component3[i11 + i12]) ^ 5211070536272185776L))) ^ (((long) i12) * (5211070536272185776L ^ hashCode))) ^ ((long) c10);
            aFk1kSDK.getMediationNetwork = i12 + 1;
            $11 = (i13 + 121) % 128;
        }
        char[] cArr = new char[i10];
        aFk1kSDK.getMediationNetwork = 0;
        while (true) {
            int i14 = aFk1kSDK.getMediationNetwork;
            if (i14 >= i10) {
                objArr[0] = new String(cArr);
                return;
            } else {
                cArr[i14] = (char) jArr[i14];
                aFk1kSDK.getMediationNetwork = i14 + 1;
            }
        }
    }

    private synchronized void areAllFieldsValid() {
        int i10 = toString;
        copydefault = (i10 + 113) % 128;
        if (this.component1) {
            copydefault = (i10 + 69) % 128;
            return;
        }
        this.component1 = true;
        try {
            AFAdRevenueData("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        } catch (Throwable th) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.PROXY, "Error while starting remote debugger", th, true, true, true);
        }
    }

    private float component1() {
        copydefault = (toString + 51) % 128;
        float fNextFloat = this.areAllFieldsValid.nextFloat();
        int i10 = toString + 21;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            return fNextFloat;
        }
        throw null;
    }

    static void component2() {
        component3 = new char[]{62651, 61828, 65254, 64314, 57345};
        hashCode = 266560491673881759L;
    }

    private static String component4() {
        int i10 = copydefault + 107;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 13 / 0;
        }
        return "6.18.0";
    }

    private boolean copy() {
        if (!this.component2) {
            return false;
        }
        int i10 = toString;
        copydefault = (i10 + 119) % 128;
        if (this.getMediationNetwork) {
            return true;
        }
        int i11 = i10 + 5;
        copydefault = i11 % 128;
        if (i11 % 2 != 0) {
            return this.component1;
        }
        throw null;
    }

    private synchronized Map<String, Object> copydefault() {
        toString = (copydefault + 91) % 128;
        this.AFAdRevenueData.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, this.getCurrencyIso4217Code);
        equals();
        Map<String, Object> map = this.AFAdRevenueData;
        int i10 = toString + 111;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            return map;
        }
        int i11 = 89 / 0;
        return map;
    }

    private synchronized void equals() {
        this.getCurrencyIso4217Code = new ArrayList();
        this.getMonetizationNetwork = 0;
        copydefault = (toString + 41) % 128;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        int i10 = copydefault + 107;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            aFd1kSDK.getRevenue(getRevenue(aFd1kSDK.component4.component3().getCurrencyIso4217Code.AFAdRevenueData), getRevenue(aFd1kSDK.component4.component3().getCurrencyIso4217Code.getMonetizationNetwork));
            throw null;
        }
        boolean revenue = aFd1kSDK.getRevenue(getRevenue(aFd1kSDK.component4.component3().getCurrencyIso4217Code.AFAdRevenueData), getRevenue(aFd1kSDK.component4.component3().getCurrencyIso4217Code.getMonetizationNetwork));
        if (revenue) {
            aFd1kSDK.areAllFieldsValid();
            copydefault = (toString + 73) % 128;
        } else {
            aFd1kSDK.getMediationNetwork();
            aFd1kSDK.AFAdRevenueData();
        }
        return Boolean.valueOf(revenue);
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final boolean component3() {
        int i10 = (toString + 79) % 128;
        copydefault = i10;
        boolean z10 = this.component1;
        int i11 = i10 + 41;
        toString = i11 % 128;
        if (i11 % 2 == 0) {
            return z10;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final synchronized void getCurrencyIso4217Code() {
        try {
            int i10 = copydefault + 31;
            toString = i10 % 128;
            if (i10 % 2 != 0) {
                this.AFAdRevenueData.clear();
                this.getCurrencyIso4217Code.clear();
                this.getMonetizationNetwork = 1;
            } else {
                this.AFAdRevenueData.clear();
                this.getCurrencyIso4217Code.clear();
                this.getMonetizationNetwork = 0;
            }
            copydefault = (toString + 49) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final void getMonetizationNetwork(String str, String str2) {
        toString = (copydefault + 99) % 128;
        AFAdRevenueData("server_request", str, str2);
        int i10 = copydefault + 105;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final void getRevenue(String str, int i10, String str2) {
        toString = (copydefault + 107) % 128;
        AFAdRevenueData("server_response", str, String.valueOf(i10), str2);
        int i11 = copydefault + 41;
        toString = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    /* JADX INFO: renamed from: q_ */
    public final void mo18854q_(String str, PackageManager packageManager) {
        copydefault = (toString + 9) % 128;
        try {
            final AFd1nSDK aFd1nSDKAFAdRevenueData = this.component4.getRevenue().AFAdRevenueData(getMediationNetwork(str), this.component4.AFInAppEventParameterName().getMonetizationNetwork());
            if (aFd1nSDKAFAdRevenueData == null) {
                AFLogger.afErrorLogForExcManagerOnly("could not send null proxy data", new NullPointerException("request was null"));
            } else {
                this.component4.getCurrencyIso4217Code().execute(new Runnable() { // from class: com.appsflyer.internal.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        aFd1nSDKAFAdRevenueData.getMediationNetwork();
                    }
                });
                copydefault = (toString + 103) % 128;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("could not send proxy data", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0071 A[Catch: all -> 0x006d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:7:0x0051, B:15:0x0071, B:19:0x0083, B:29:0x00af), top: B:37:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x007d A[Catch: all -> 0x00bc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x0001, B:5:0x004b, B:9:0x005d, B:10:0x0065, B:11:0x006c, B:17:0x007d, B:21:0x008f, B:22:0x0097, B:23:0x009e, B:24:0x009f, B:26:0x00a2, B:28:0x00a8), top: B:36:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0083 A[Catch: all -> 0x006d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:7:0x0051, B:15:0x0071, B:19:0x0083, B:29:0x00af), top: B:37:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x008f A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x0001, B:5:0x004b, B:9:0x005d, B:10:0x0065, B:11:0x006c, B:17:0x007d, B:21:0x008f, B:22:0x0097, B:23:0x009e, B:24:0x009f, B:26:0x00a2, B:28:0x00a8), top: B:36:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0097 A[Catch: all -> 0x00bc, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x0001, B:5:0x004b, B:9:0x005d, B:10:0x0065, B:11:0x006c, B:17:0x007d, B:21:0x008f, B:22:0x0097, B:23:0x009e, B:24:0x009f, B:26:0x00a2, B:28:0x00a8), top: B:36:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x009f A[Catch: all -> 0x00bc, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x0001, B:5:0x004b, B:9:0x005d, B:10:0x0065, B:11:0x006c, B:17:0x007d, B:21:0x008f, B:22:0x0097, B:23:0x009e, B:24:0x009f, B:26:0x00a2, B:28:0x00a8), top: B:36:0x0001 }] */
    private synchronized void getMonetizationNetwork(String str, String str2, String str3) {
        int i10;
        int i11;
        try {
            Map<String, Object> map = this.AFAdRevenueData;
            Object[] objArr = new Object[1];
            m18853a(View.MeasureSpec.getMode(0) + 5, ViewConfiguration.getKeyRepeatTimeout() >> 16, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 64874), objArr);
            map.put(((String) objArr[0]).intern(), Build.BRAND);
            this.AFAdRevenueData.put("model", Build.MODEL);
            this.AFAdRevenueData.put("platform", "Android");
            this.AFAdRevenueData.put("platform_version", Build.VERSION.RELEASE);
            if (str == null || str.length() <= 0) {
                if (str2 != null) {
                    i10 = toString + 15;
                    copydefault = i10 % 128;
                    if (i10 % 2 != 0) {
                        throw null;
                    }
                    if (str2.length() > 0) {
                        i11 = toString + 75;
                        copydefault = i11 % 128;
                        if (i11 % 2 != 0) {
                            this.AFAdRevenueData.put("imei", str2);
                        } else {
                            this.AFAdRevenueData.put("imei", str2);
                            throw null;
                        }
                    }
                }
                if (str3 != null && str3.length() > 0) {
                    this.AFAdRevenueData.put("android_id", str3);
                    copydefault = (toString + 89) % 128;
                }
            } else {
                int i12 = toString + 87;
                copydefault = i12 % 128;
                if (i12 % 2 != 0) {
                    this.AFAdRevenueData.put("advertiserId", str);
                    if (str2 != null) {
                        i10 = toString + 15;
                        copydefault = i10 % 128;
                        if (i10 % 2 != 0) {
                            throw null;
                        }
                        if (str2.length() > 0) {
                            i11 = toString + 75;
                            copydefault = i11 % 128;
                            if (i11 % 2 != 0) {
                                this.AFAdRevenueData.put("imei", str2);
                            } else {
                                this.AFAdRevenueData.put("imei", str2);
                                throw null;
                            }
                        }
                    }
                    if (str3 != null) {
                        this.AFAdRevenueData.put("android_id", str3);
                        copydefault = (toString + 89) % 128;
                    }
                } else {
                    this.AFAdRevenueData.put("advertiserId", str);
                    throw null;
                }
            }
            throw th;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:5:0x000d, B:10:0x0024, B:12:0x002a, B:14:0x0033, B:16:0x0039, B:18:0x0042, B:20:0x0048, B:8:0x001b), top: B:36:0x000b }] */
    private synchronized void getRevenue(String str, String str2, String str3, String str4) {
        int i10 = toString + 117;
        copydefault = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                this.AFAdRevenueData.put("sdk_version", str);
                int i11 = 68 / 0;
                if (str2 != null) {
                    if (str2.length() > 0) {
                        this.AFAdRevenueData.put("devkey", str2);
                    }
                }
                throw th;
            }
            this.AFAdRevenueData.put("sdk_version", str);
            if (str2 != null) {
                if (str2.length() > 0) {
                    this.AFAdRevenueData.put("devkey", str2);
                }
            }
            if (str3 != null && str3.length() > 0) {
                this.AFAdRevenueData.put("originalAppsFlyerId", str3);
            }
            if (str4 != null && str4.length() > 0) {
                this.AFAdRevenueData.put("uid", str4);
            }
            int i12 = toString + 67;
            copydefault = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1kSDK aFd1kSDK = (AFd1kSDK) objArr[0];
        String str = (String) objArr[1];
        String[] strArr = (String[]) objArr[2];
        toString = (copydefault + 91) % 128;
        aFd1kSDK.AFAdRevenueData("public_api_call", str, strArr);
        int i10 = copydefault + 65;
        toString = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private boolean getCurrencyIso4217Code(AFi1zSDK aFi1zSDK, AFi1zSDK aFi1zSDK2) {
        boolean zAFInAppEventType;
        int i10 = toString + 73;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            aFi1zSDK.equals(aFi1zSDK2);
            throw null;
        }
        if (aFi1zSDK.equals(aFi1zSDK2)) {
            zAFInAppEventType = AFInAppEventType();
        } else {
            boolean revenue = getRevenue(aFi1zSDK.AFAdRevenueData);
            AFAdRevenueData(revenue);
            zAFInAppEventType = revenue;
        }
        int i11 = toString + 9;
        copydefault = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 63 / 0;
        }
        return zAFInAppEventType;
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final synchronized void AFAdRevenueData() {
        if (!this.component1) {
            int i10 = (toString + 89) % 128;
            copydefault = i10;
            if (!this.getMediationNetwork) {
                toString = (i10 + 99) % 128;
                return;
            }
        }
        this.component1 = false;
        this.getMediationNetwork = false;
        try {
            AFAdRevenueData("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        } catch (Throwable th) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.PROXY, "Error while stopping remote debugger", th, true, true, true);
        }
    }

    private static String[] getRevenue(String str, StackTraceElement[] stackTraceElementArr) {
        int i10 = copydefault + 113;
        int i11 = i10 % 128;
        toString = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (stackTraceElementArr == null) {
            return new String[]{str};
        }
        String[] strArr = new String[stackTraceElementArr.length + 1];
        strArr[0] = str;
        copydefault = (i11 + 97) % 128;
        for (int i12 = 1; i12 < stackTraceElementArr.length; i12++) {
            toString = (copydefault + 9) % 128;
            strArr[i12] = stackTraceElementArr[i12].toString();
        }
        return strArr;
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final void getCurrencyIso4217Code(Throwable th) {
        AFAdRevenueData(new Object[]{this, th}, 1500974607, -1500974606, System.identityHashCode(this));
    }

    private boolean getMonetizationNetwork(String str) {
        copydefault = (toString + 85) % 128;
        if (AFk1zSDK.getRevenue(str)) {
            return true;
        }
        boolean zEquals = str.equals(this.component4.AFAdRevenueData().m18850n_().versionName);
        int i10 = toString + 71;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            return zEquals;
        }
        throw null;
    }

    private synchronized void AFAdRevenueData(String str, String str2, String str3, String str4) {
        int i10 = toString + 113;
        copydefault = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                if (str != null && str.length() > 0) {
                    int i11 = toString + 57;
                    copydefault = i11 % 128;
                    if (i11 % 2 != 0) {
                        this.AFAdRevenueData.put("app_id", str);
                    } else {
                        this.AFAdRevenueData.put("app_id", str);
                        throw null;
                    }
                }
                if (str2 != null) {
                    int i12 = toString + 41;
                    copydefault = i12 % 128;
                    if (i12 % 2 == 0) {
                        int i13 = 41 / 0;
                        if (str2.length() > 0) {
                            this.AFAdRevenueData.put("app_version", str2);
                        }
                    } else if (str2.length() > 0) {
                        this.AFAdRevenueData.put("app_version", str2);
                    }
                }
                if (str3 != null && str3.length() > 0) {
                    this.AFAdRevenueData.put(AppsFlyerProperties.CHANNEL, str3);
                }
                if (str4 != null) {
                    toString = (copydefault + 51) % 128;
                    if (str4.length() > 0) {
                        this.AFAdRevenueData.put("preInstall", str4);
                        copydefault = (toString + 3) % 128;
                    }
                }
            } else {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final void getMediationNetwork(String str, String str2) {
        int i10 = toString + 107;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            AFAdRevenueData((String) null, str, str2);
            return;
        }
        String[] strArr = new String[0];
        strArr[0] = str2;
        AFAdRevenueData((String) null, str, strArr);
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final void getMonetizationNetwork() {
        AFAdRevenueData(new Object[]{this}, -1717475168, 1717475171, System.identityHashCode(this));
    }

    private synchronized boolean getRevenue(AFi1zSDK aFi1zSDK, AFi1zSDK aFi1zSDK2) {
        try {
            if (aFi1zSDK == null) {
                AFInAppEventParameterName();
                return false;
            }
            if (!aFi1zSDK.getMonetizationNetwork()) {
                toString = (copydefault + 71) % 128;
                return false;
            }
            if (this.component4.AFAdRevenueData().getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0) <= aFi1zSDK.getCurrencyIso4217Code) {
                int i10 = toString + 63;
                copydefault = i10 % 128;
                if (i10 % 2 != 0) {
                    if (!getCurrencyIso4217Code(aFi1zSDK, aFi1zSDK2)) {
                        return false;
                    }
                    if (getMonetizationNetwork(aFi1zSDK.getMonetizationNetwork)) {
                        return getRevenue(aFi1zSDK.getRevenue);
                    }
                    return false;
                }
            }
            copydefault = (toString + 17) % 128;
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final synchronized void getMediationNetwork() {
        try {
            int i10 = copydefault + 17;
            toString = i10 % 128;
            if (i10 % 2 != 0) {
                this.getMediationNetwork = false;
            } else {
                this.getMediationNetwork = false;
            }
            getCurrencyIso4217Code();
            equals();
            toString = (copydefault + 17) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    private Map<String, Object> getMediationNetwork(String str) {
        toString = (copydefault + 113) % 128;
        AFAdRevenueData(str, this.component4.AFInAppEventParameterName(), this.component4.mo18844e());
        Map<String, Object> mapCopydefault = copydefault();
        int i10 = toString + 103;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            return mapCopydefault;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final void getMediationNetwork(String str, String... strArr) {
        AFAdRevenueData(new Object[]{this, str, strArr}, 1230732210, -1230732210, System.identityHashCode(this));
    }

    private synchronized void AFAdRevenueData(String str, String str2, String... strArr) {
        String string;
        try {
            if (copy()) {
                copydefault = (toString + 123) % 128;
                if (this.getMonetizationNetwork < 98304) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strJoin = TextUtils.join(", ", strArr);
                        if (str != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(jCurrentTimeMillis);
                            sb2.append(" ");
                            sb2.append(Thread.currentThread().getId());
                            sb2.append(" _/AppsFlyer_6.18.0 [");
                            sb2.append(str);
                            sb2.append("] ");
                            sb2.append(str2);
                            sb2.append(" ");
                            sb2.append(strJoin);
                            string = sb2.toString();
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(jCurrentTimeMillis);
                            sb3.append(" ");
                            sb3.append(Thread.currentThread().getId());
                            sb3.append(" ");
                            sb3.append(str2);
                            sb3.append("/AppsFlyer_6.18.0 ");
                            sb3.append(strJoin);
                            string = sb3.toString();
                        }
                        int length = this.getMonetizationNetwork + (string.length() << 1);
                        int i10 = getRevenue;
                        boolean z10 = false;
                        if (length > i10) {
                            copydefault = (toString + 25) % 128;
                            string = string.substring(0, (i10 - this.getMonetizationNetwork) / 2);
                            z10 = true;
                        }
                        this.getCurrencyIso4217Code.add(string);
                        this.getMonetizationNetwork += string.length() << 1;
                        if (z10) {
                            int i11 = copydefault + 1;
                            toString = i11 % 128;
                            if (i11 % 2 != 0) {
                                this.getCurrencyIso4217Code.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                                this.getMonetizationNetwork >>= 1297;
                            } else {
                                this.getCurrencyIso4217Code.add("+~+~ The limit has been exceeded, and no more data is available. +~+~");
                                this.getMonetizationNetwork += 138;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean getRevenue(String str) {
        if (AFk1zSDK.getRevenue(str)) {
            toString = (copydefault + 73) % 128;
            return true;
        }
        new AFd1rSDK();
        return AFd1rSDK.getRevenue(component4(), str);
    }

    private boolean getRevenue(float f10) {
        double d10 = f10;
        if (d10 < 1.0d) {
            return d10 > 0.0d && component1() <= f10;
        }
        int i10 = copydefault + 47;
        toString = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        throw null;
    }

    private static AFi1zSDK getRevenue(AFh1cSDK aFh1cSDK) {
        if (aFh1cSDK != null) {
            int i10 = toString + 89;
            copydefault = i10 % 128;
            if (i10 % 2 != 0) {
                AFh1aSDK aFh1aSDK = aFh1cSDK.getMediationNetwork;
                if (aFh1aSDK != null) {
                    return aFh1aSDK.AFAdRevenueData;
                }
            } else {
                AFh1aSDK aFh1aSDK2 = aFh1cSDK.getMediationNetwork;
                throw null;
            }
        }
        int i11 = copydefault + 77;
        toString = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 30 / 0;
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFd1lSDK
    public final boolean getRevenue() {
        return ((Boolean) AFAdRevenueData(new Object[]{this}, 2123307937, -2123307935, System.identityHashCode(this))).booleanValue();
    }

    private synchronized void AFAdRevenueData(String str, AFf1kSDK aFf1kSDK, AFc1gSDK aFc1gSDK) {
        toString = (copydefault + 37) % 128;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String string = appsFlyerProperties.getString("remote_debug_static_data");
        this.AFAdRevenueData.clear();
        if (string != null) {
            try {
                this.AFAdRevenueData.putAll(AFg1lSDK.getMediationNetwork(new JSONObject(string)));
            } catch (Throwable unused) {
            }
        } else {
            getMonetizationNetwork(this.component4.AFAdRevenueData().getMonetizationNetwork(), (String) AFf1kSDK.getMonetizationNetwork(new Object[]{aFf1kSDK}, -211782084, 211782085, System.identityHashCode(aFf1kSDK)), aFc1gSDK.getCurrencyIso4217Code);
            StringBuilder sb2 = new StringBuilder("6.18.0.");
            sb2.append(AFa1tSDK.getMonetizationNetwork);
            getRevenue(sb2.toString(), this.component4.AFInAppEventParameterName().getMonetizationNetwork(), appsFlyerProperties.getString("KSAppsFlyerId"), AFb1iSDK.getCurrencyIso4217Code(this.component4.AFAdRevenueData().getCurrencyIso4217Code));
            try {
                int i10 = this.component4.AFAdRevenueData().m18850n_().versionCode;
                AFAdRevenueData(str, String.valueOf(i10), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
            } catch (Throwable unused2) {
            }
            appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.AFAdRevenueData).toString());
            toString = (copydefault + 117) % 128;
        }
        this.AFAdRevenueData.put("launch_counter", String.valueOf(this.component4.AFAdRevenueData().getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0)));
        copydefault = (toString + 71) % 128;
    }

    private void AFAdRevenueData(boolean z10) {
        copydefault = (toString + 23) % 128;
        this.component4.getMediationNetwork().getRevenue("participantInProxy", z10);
        int i10 = copydefault + 29;
        toString = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }
}
