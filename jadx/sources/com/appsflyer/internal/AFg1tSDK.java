package com.appsflyer.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Color;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import com.appsflyer.AFLogger;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFg1tSDK implements AFg1vSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char AFInAppEventType = 63402;
    private static char AFKeystoreWrapper = 61739;
    private static char AFLogger = 47673;

    /* JADX INFO: renamed from: i */
    private static int f17061i = 1;
    private static char registerClient = 16862;
    private static int unregisterClient;
    private final Context AFAdRevenueData;
    private final Lazy AFInAppEventParameterName;
    private final AFc1jSDK areAllFieldsValid;
    private final AFg1uSDK component1;
    private final AFh1uSDK component2;
    private final AFc1kSDK component3;
    private final AFi1xSDK component4;
    private final AFg1zSDK copy;
    private final Lazy copydefault;
    private final AFc1gSDK equals;
    private final AFj1oSDK getCurrencyIso4217Code;
    private final AFi1lSDK getMediationNetwork;
    private final String getMonetizationNetwork;
    private final AFg1ySDK getRevenue;
    private final AFc1fSDK hashCode;
    private final AFf1kSDK toString;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFg1tSDK$3 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/AppsFlyerProperties;", "getMediationNetwork", "()Lcom/appsflyer/AppsFlyerProperties;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42343 extends AbstractC8033o implements Function0<AppsFlyerProperties> {
        public static final C42343 AFAdRevenueData = new C42343();

        C42343() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final AppsFlyerProperties invoke() {
            return AppsFlyerProperties.getInstance();
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFg1tSDK$4 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Ljava/text/SimpleDateFormat;", "getCurrencyIso4217Code", "()Ljava/text/SimpleDateFormat;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42354 extends AbstractC8033o implements Function0<SimpleDateFormat> {
        public static final C42354 getCurrencyIso4217Code = new C42354();

        C42354() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
        }
    }

    public AFg1tSDK(String str, Context context, AFi1lSDK aFi1lSDK, AFg1ySDK aFg1ySDK, AFj1oSDK aFj1oSDK, AFg1uSDK aFg1uSDK, AFh1uSDK aFh1uSDK, AFc1jSDK aFc1jSDK, AFc1kSDK aFc1kSDK, AFi1xSDK aFi1xSDK, AFf1kSDK aFf1kSDK, AFc1fSDK aFc1fSDK, AFg1zSDK aFg1zSDK, AFc1gSDK aFc1gSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1ySDK, "");
        Intrinsics.checkNotNullParameter(aFj1oSDK, "");
        Intrinsics.checkNotNullParameter(aFg1uSDK, "");
        Intrinsics.checkNotNullParameter(aFh1uSDK, "");
        Intrinsics.checkNotNullParameter(aFc1jSDK, "");
        Intrinsics.checkNotNullParameter(aFc1kSDK, "");
        Intrinsics.checkNotNullParameter(aFi1xSDK, "");
        Intrinsics.checkNotNullParameter(aFf1kSDK, "");
        Intrinsics.checkNotNullParameter(aFc1fSDK, "");
        Intrinsics.checkNotNullParameter(aFg1zSDK, "");
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        this.getMonetizationNetwork = str;
        this.AFAdRevenueData = context;
        this.getMediationNetwork = aFi1lSDK;
        this.getRevenue = aFg1ySDK;
        this.getCurrencyIso4217Code = aFj1oSDK;
        this.component1 = aFg1uSDK;
        this.component2 = aFh1uSDK;
        this.areAllFieldsValid = aFc1jSDK;
        this.component3 = aFc1kSDK;
        this.component4 = aFi1xSDK;
        this.toString = aFf1kSDK;
        this.hashCode = aFc1fSDK;
        this.copy = aFg1zSDK;
        this.equals = aFc1gSDK;
        this.copydefault = AbstractC8202g.m35228a(C42343.AFAdRevenueData);
        this.AFInAppEventParameterName = AbstractC8202g.m35228a(C42354.getCurrencyIso4217Code);
    }

    private void AFAdRevenueData(Map<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(map, "");
        if (getRevenue().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i10 = unregisterClient + 121;
            f17061i = i10 % 128;
            if (i10 % 2 != 0) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                return;
            } else {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
                throw null;
            }
        }
        String revenue = this.toString.getRevenue(this.areAllFieldsValid);
        if (revenue != null && revenue.length() != 0) {
            int i11 = unregisterClient + 105;
            f17061i = i11 % 128;
            if (i11 % 2 == 0) {
                map.put("imei", revenue);
                throw null;
            }
            map.put("imei", revenue);
        }
        String currencyIso4217Code = getCurrencyIso4217Code(str);
        if (currencyIso4217Code != null) {
            f17061i = (unregisterClient + 71) % 128;
            this.areAllFieldsValid.getMediationNetwork("androidIdCached", currencyIso4217Code);
            map.put("android_id", currencyIso4217Code);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFb1mSDK revenue2 = AFb1jSDK.getRevenue(this.AFAdRevenueData);
        if (revenue2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = revenue2.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(bool, "");
            linkedHashMap.put("isManual", bool);
            String str2 = revenue2.getRevenue;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            linkedHashMap.put("val", str2);
            Boolean bool2 = revenue2.getMonetizationNetwork;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
    }

    private void AFInAppEventParameterName(Map<String, Object> map) {
        long j10;
        int i10 = unregisterClient + 69;
        f17061i = i10 % 128;
        if (i10 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            j10 = this.component2.equals;
            if (j10 == 0) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            j10 = this.component2.equals;
            if (j10 == 0) {
                return;
            }
        }
        unregisterClient = (f17061i + 123) % 128;
        map.put("prev_session_dur", Long.valueOf(j10));
    }

    private void AFInAppEventType(Map<String, Object> map) {
        getCurrencyIso4217Code(new Object[]{this, map}, 381318277, -381318268, System.identityHashCode(this));
    }

    private void AFKeystoreWrapper(Map<String, Object> map) {
        unregisterClient = (f17061i + 87) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.putAll(this.copy.getCurrencyIso4217Code());
        f17061i = (unregisterClient + 49) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    private void AFLogger(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String strComponent1 = this.component3.component1();
        String monetizationNetwork = getMonetizationNetwork(this.areAllFieldsValid, strComponent1);
        boolean z10 = true;
        boolean z11 = (monetizationNetwork == null || Intrinsics.m34617b(monetizationNetwork, strComponent1)) ? false : true;
        if (monetizationNetwork != null || strComponent1 == null) {
            unregisterClient = (f17061i + 47) % 128;
            z10 = false;
        } else {
            unregisterClient = (f17061i + 85) % 128;
        }
        if (z11) {
            map.put("af_latestchannel", strComponent1);
            f17061i = (unregisterClient + 17) % 128;
        } else {
            int i10 = f17061i + 23;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 79 / 0;
                if (z10) {
                    map.put("af_latestchannel", strComponent1);
                    f17061i = (unregisterClient + 17) % 128;
                }
            } else if (z10) {
                map.put("af_latestchannel", strComponent1);
                f17061i = (unregisterClient + 17) % 128;
            }
        }
        String strComponent4 = component4();
        if (strComponent4 != null) {
            f17061i = (unregisterClient + 25) % 128;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "");
            Object lowerCase = strComponent4.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            map.put("af_installstore", lowerCase);
        }
        String strEquals = equals();
        if (strEquals != null) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "");
            Object lowerCase2 = strEquals.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            map.put("af_preinstall_name", lowerCase2);
        }
        String strComponent2 = component2();
        if (strComponent2 != null) {
            Locale locale3 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale3, "");
            Object lowerCase3 = strComponent2.toLowerCase(locale3);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
            map.put("af_currentstore", lowerCase3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m18876a(String str, int i10, Object[] objArr) {
        char[] charArray;
        int i11;
        if (str != null) {
            $10 = ($11 + 113) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        AFk1mSDK aFk1mSDK = new AFk1mSDK();
        char[] cArr2 = new char[cArr.length];
        aFk1mSDK.getCurrencyIso4217Code = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i12 = aFk1mSDK.getCurrencyIso4217Code;
            if (i12 >= cArr.length) {
                String str2 = new String(cArr2, 0, i10);
                $11 = ($10 + 23) % 128;
                objArr[0] = str2;
                return;
            }
            int i13 = $10 + 51;
            $11 = i13 % 128;
            int i14 = 58224;
            if (i13 % 2 == 0) {
                cArr3[0] = cArr[i12];
                cArr3[1] = cArr[i12];
                i11 = 1;
            } else {
                cArr3[0] = cArr[i12];
                cArr3[1] = cArr[i12 + 1];
                i11 = 0;
            }
            while (i11 < 16) {
                $11 = ($10 + 31) % 128;
                char c10 = cArr3[1];
                char c11 = cArr3[0];
                char c12 = (char) (c10 - (((c11 + i14) ^ ((c11 << 4) + ((char) (((long) AFKeystoreWrapper) ^ (-8918198944764412327L))))) ^ ((c11 >>> 5) + ((char) (((long) registerClient) ^ (-8918198944764412327L))))));
                cArr3[1] = c12;
                cArr3[0] = (char) (c11 - (((c12 >>> 5) + ((char) (((long) AFLogger) ^ (-8918198944764412327L)))) ^ ((c12 + i14) ^ ((c12 << 4) + ((char) (((long) AFInAppEventType) ^ (-8918198944764412327L)))))));
                i14 -= 40503;
                i11++;
            }
            int i15 = aFk1mSDK.getCurrencyIso4217Code;
            cArr2[i15] = cArr3[0];
            cArr2[i15 + 1] = cArr3[1];
            aFk1mSDK.getCurrencyIso4217Code = i15 + 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    private void afInfoLog(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String monetizationNetwork = this.toString.getMonetizationNetwork();
        if (monetizationNetwork != null) {
            f17061i = (unregisterClient + 63) % 128;
            if (monetizationNetwork.length() == 0) {
                f17061i = (unregisterClient + 67) % 128;
            } else {
                map.put("appsflyerKey", monetizationNetwork);
            }
        } else {
            f17061i = (unregisterClient + 67) % 128;
        }
        int i10 = f17061i + 97;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 2 / 0;
        }
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
        int i10 = unregisterClient + 81;
        f17061i = i10 % 128;
        int i11 = i10 % 2;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) aFg1tSDK.AFInAppEventParameterName.getValue();
        if (i11 != 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    private static long component1() {
        int i10 = f17061i + 39;
        unregisterClient = i10 % 128;
        return i10 % 2 != 0 ? System.currentTimeMillis() + SystemClock.elapsedRealtime() : System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    private void component2(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFh1uSDK aFh1uSDK = this.component2;
        HashMap map2 = new HashMap(aFh1uSDK.getRevenue);
        aFh1uSDK.getRevenue.clear();
        aFh1uSDK.AFAdRevenueData.getCurrencyIso4217Code("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (!map2.isEmpty()) {
            int i10 = unregisterClient + 65;
            f17061i = i10 % 128;
            if (i10 % 2 != 0) {
                Map<String, Object> monetizationNetwork = AFa1tSDK.getMonetizationNetwork(map);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                monetizationNetwork.put("gcd", map2);
            }
        }
        int i11 = f17061i + 3;
        unregisterClient = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0041 A[PHI: r0 r4
  0x0041: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v11 java.lang.String) binds: [B:8:0x003f, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String) binds: [B:8:0x003f, B:5:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    private void component3(Map<String, Object> map) {
        String string;
        String string2;
        int i10 = f17061i + 59;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            string = getRevenue().getString(AppsFlyerProperties.ONELINK_ID);
            string2 = getRevenue().getString(AppsFlyerProperties.ONELINK_VERSION);
            int i11 = 79 / 0;
            if (string != null) {
                map.put("onelink_id", string);
                unregisterClient = (f17061i + 119) % 128;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            string = getRevenue().getString(AppsFlyerProperties.ONELINK_ID);
            string2 = getRevenue().getString(AppsFlyerProperties.ONELINK_VERSION);
            if (string != null) {
                map.put("onelink_id", string);
                unregisterClient = (f17061i + 119) % 128;
            }
        }
        if (string2 != null) {
            map.put("onelink_ver", string2);
        }
    }

    private final void component4(Map<String, Object> map) {
        AFg1ySDK.AFa1tSDK monetizationNetwork = this.getRevenue.getMonetizationNetwork(this.AFAdRevenueData);
        float f10 = monetizationNetwork.getMonetizationNetwork;
        String str = monetizationNetwork.AFAdRevenueData;
        map.put("btl", String.valueOf(f10));
        if (str != null) {
            f17061i = (unregisterClient + 1) % 128;
            map.put("btch", str);
        }
        int i10 = f17061i + 91;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private final void copy(Map<String, Object> map) {
        int i10 = f17061i + 93;
        int i11 = i10 % 128;
        unregisterClient = i11;
        int i12 = i10 % 2;
        AFc1gSDK aFc1gSDK = this.equals;
        if (i12 != 0) {
            String str = aFc1gSDK.hashCode;
            throw null;
        }
        String str2 = aFc1gSDK.hashCode;
        if (str2 != null) {
            int i13 = i11 + 15;
            f17061i = i13 % 128;
            if (i13 % 2 != 0) {
                map.put("net_token", str2);
            } else {
                map.put("net_token", str2);
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    private void copydefault(Map<String, Object> map) {
        long mediationNetwork;
        long jCurrentTimeMillis;
        int i10;
        long seconds;
        int i11 = unregisterClient + 63;
        f17061i = i11 % 128;
        if (i11 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            mediationNetwork = this.areAllFieldsValid.getMediationNetwork("AppsFlyerTimePassedSincePrevLaunch", 0L);
            jCurrentTimeMillis = System.currentTimeMillis();
            this.areAllFieldsValid.getRevenue("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
            if (mediationNetwork > 1) {
                i10 = unregisterClient + 1;
                f17061i = i10 % 128;
                if (i10 % 2 == 0) {
                    seconds = TimeUnit.MILLISECONDS.toSeconds(mediationNetwork ^ jCurrentTimeMillis);
                } else {
                    seconds = TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - mediationNetwork);
                }
            } else {
                seconds = -1;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            mediationNetwork = this.areAllFieldsValid.getMediationNetwork("AppsFlyerTimePassedSincePrevLaunch", 0L);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.areAllFieldsValid.getRevenue("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis2);
            if (mediationNetwork > 0) {
                jCurrentTimeMillis = jCurrentTimeMillis2;
                i10 = unregisterClient + 1;
                f17061i = i10 % 128;
                if (i10 % 2 == 0) {
                    seconds = TimeUnit.MILLISECONDS.toSeconds(mediationNetwork ^ jCurrentTimeMillis);
                } else {
                    seconds = TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - mediationNetwork);
                }
            } else {
                seconds = -1;
            }
        }
        map.put("timepassedsincelastlaunch", String.valueOf(seconds));
    }

    /* JADX INFO: renamed from: d */
    private static void m18877d(Map<String, Object> map) {
        getCurrencyIso4217Code(new Object[]{map}, -1939346047, 1939346058, (int) System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: e */
    private void m18878e(Map<String, Object> map) {
        unregisterClient = (f17061i + 19) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        boolean revenue = AFf1bSDK.getRevenue(this.AFAdRevenueData);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=" + revenue);
        if (!revenue) {
            int i10 = f17061i + 29;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                map.put("tokenRefreshConfigured", Boolean.FALSE);
                throw null;
            }
            map.put("tokenRefreshConfigured", Boolean.FALSE);
        }
        map.put("registeredUninstall", Boolean.valueOf(AFf1bSDK.getMonetizationNetwork(this.areAllFieldsValid)));
        int i11 = f17061i + 81;
        unregisterClient = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 71 / 0;
        }
    }

    private String equals() {
        unregisterClient = (f17061i + 9) % 128;
        String string = getRevenue().getString("preInstallName");
        if (string != null) {
            return string;
        }
        String revenue = this.areAllFieldsValid.getRevenue("preInstallName", (String) null);
        if (revenue != null) {
            f17061i = (unregisterClient + 43) % 128;
            getRevenue().set("preInstallName", revenue);
            f17061i = (unregisterClient + 21) % 128;
            return revenue;
        }
        String strAFKeystoreWrapper = AFKeystoreWrapper();
        if (strAFKeystoreWrapper == null) {
            strAFKeystoreWrapper = getMediationNetwork("AF_PRE_INSTALL_NAME");
        }
        if (strAFKeystoreWrapper != null) {
            this.areAllFieldsValid.getMediationNetwork("preInstallName", strAFKeystoreWrapper);
            getRevenue().set("preInstallName", strAFKeystoreWrapper);
        }
        return strAFKeystoreWrapper;
    }

    private void force(Map<String, Object> map) {
        String currencyIso4217Code;
        Intrinsics.checkNotNullParameter(map, "");
        if (getRevenue().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
            f17061i = (unregisterClient + 105) % 128;
            try {
                this.AFAdRevenueData.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                currencyIso4217Code = this.component3.getCurrencyIso4217Code(this.AFAdRevenueData);
                unregisterClient = (f17061i + 113) % 128;
            } catch (Throwable unused) {
                currencyIso4217Code = null;
            }
            if (currencyIso4217Code != null) {
                int i10 = f17061i + 99;
                unregisterClient = i10 % 128;
                if (i10 % 2 == 0) {
                    map.put("fb", currencyIso4217Code);
                } else {
                    map.put("fb", currencyIso4217Code);
                    throw null;
                }
            }
        }
    }

    private final void getMonetizationNetwork(Map<String, Object> map) {
        try {
            long jLongValue = getMediationNetwork().longValue();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(jLongValue)));
            int i10 = f17061i + 95;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e10);
        }
    }

    private final void hashCode(Map<String, Object> map) {
        int i10 = unregisterClient + 9;
        f17061i = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        UiModeManager uiModeManager = (UiModeManager) this.AFAdRevenueData.getSystemService(UiModeManager.class);
        if (uiModeManager != null) {
            int i11 = unregisterClient + 115;
            f17061i = i11 % 128;
            if (i11 % 2 != 0 ? uiModeManager.getCurrentModeType() == 4 : uiModeManager.getCurrentModeType() == 2) {
                map.put("tv", Boolean.TRUE);
            }
        }
        int i12 = unregisterClient + 29;
        f17061i = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 98 / 0;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m18879i(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFb1mSDK aFb1mSDKM18836l_ = AFb1jSDK.m18836l_(this.AFAdRevenueData.getContentResolver());
        if (aFb1mSDKM18836l_ != null) {
            unregisterClient = (f17061i + 83) % 128;
            map.put("amazon_aid", aFb1mSDKM18836l_.getRevenue);
            map.put("amazon_aid_limit", String.valueOf(aFb1mSDKM18836l_.getMonetizationNetwork));
            unregisterClient = (f17061i + 71) % 128;
        }
    }

    private final boolean registerClient() {
        f17061i = (unregisterClient + 107) % 128;
        if (getRevenue().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            return true;
        }
        f17061i = (unregisterClient + 69) % 128;
        if (getRevenue().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
            return true;
        }
        AFa1tSDK.getMediationNetwork();
        return !AFa1tSDK.getRevenue(this.AFAdRevenueData);
    }

    private final void toString(Map<String, Object> map) {
        int i10 = f17061i + 13;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            AFg1pSDK.getCurrencyIso4217Code(this.AFAdRevenueData);
            throw null;
        }
        if (AFg1pSDK.getCurrencyIso4217Code(this.AFAdRevenueData)) {
            map.put("inst_app", Boolean.TRUE);
        }
        int i11 = f17061i + 1;
        unregisterClient = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    private void unregisterClient(Map<String, Object> map) {
        unregisterClient = (f17061i + 3) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("af_preinstalled", String.valueOf(this.component3.getMonetizationNetwork(this.AFAdRevenueData)));
        unregisterClient = (f17061i + 123) % 128;
    }

    /* JADX INFO: renamed from: w */
    private void m18880w(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        if (this.areAllFieldsValid.getMonetizationNetwork("is_stop_tracking_used")) {
            int i10 = unregisterClient + 19;
            f17061i = i10 % 128;
            if (i10 % 2 == 0) {
                map.put("istu", String.valueOf(this.areAllFieldsValid.getRevenue("is_stop_tracking_used")));
                int i11 = 47 / 0;
            } else {
                map.put("istu", String.valueOf(this.areAllFieldsValid.getRevenue("is_stop_tracking_used")));
            }
        }
        unregisterClient = (f17061i + 15) % 128;
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getCurrencyIso4217Code(Map<String, Object> map) {
        AFi1wSDK aFi1wSDKAFAdRevenueData;
        Intrinsics.checkNotNullParameter(map, "");
        AFi1pSDK aFi1pSDK = this.component4.getRevenue;
        if (aFi1pSDK != null) {
            f17061i = (unregisterClient + 29) % 128;
            aFi1wSDKAFAdRevenueData = aFi1pSDK.AFAdRevenueData();
        } else {
            aFi1wSDKAFAdRevenueData = null;
        }
        if (aFi1wSDKAFAdRevenueData != null) {
            unregisterClient = (f17061i + 121) % 128;
            map.put("network", aFi1wSDKAFAdRevenueData.AFAdRevenueData);
            map.put("ivc", Boolean.valueOf(aFi1wSDKAFAdRevenueData.getRevenue()));
            if (getRevenue().getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                return;
            }
            int i10 = unregisterClient + 47;
            f17061i = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            String str = aFi1wSDKAFAdRevenueData.getCurrencyIso4217Code;
            if (str != null) {
                map.put("operator", str);
                unregisterClient = (f17061i + 61) % 128;
            }
            String str2 = aFi1wSDKAFAdRevenueData.getMonetizationNetwork;
            if (str2 != null) {
                map.put("carrier", str2);
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getMediationNetwork(AFh1sSDK aFh1sSDK) {
        Intrinsics.checkNotNullParameter(aFh1sSDK, "");
        Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
        if (aFh1sSDK.AFAdRevenueData()) {
            unregisterClient = (f17061i + 111) % 128;
            String str = aFh1sSDK.component2;
            AFc1gSDK aFc1gSDK = this.equals;
            getMonetizationNetwork(aFh1sSDK, str, aFc1gSDK.AFAdRevenueData, aFc1gSDK.getMediationNetwork);
        } else if (!(aFh1sSDK instanceof AFh1iSDK)) {
            unregisterClient = (f17061i + 53) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            String str2 = aFh1sSDK.areAllFieldsValid;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            getRevenue(map, str2);
        }
        AFe1lSDK aFe1lSDK = AFe1lSDK.CONVERSION;
        AFe1lSDK aFe1lSDK2 = AFe1lSDK.LAUNCH;
        if (CollectionsKt.m34530p(aFe1lSDK, aFe1lSDK2, AFe1lSDK.INAPP).contains(aFh1sSDK.getRevenue())) {
            int i10 = unregisterClient + 37;
            f17061i = i10 % 128;
            if (i10 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(map, "");
                getCurrencyIso4217Code(new Object[]{this, map}, -2036410656, 2036410668, System.identityHashCode(this));
                int i11 = 5 / 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(map, "");
                getCurrencyIso4217Code(new Object[]{this, map}, -2036410656, 2036410668, System.identityHashCode(this));
            }
        }
        if (CollectionsKt.m34530p(aFe1lSDK, aFe1lSDK2, AFe1lSDK.ATTR).contains(aFh1sSDK.getRevenue())) {
            unregisterClient = (f17061i + 43) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            copy(map);
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        afInfoLog(map);
        getCurrencyIso4217Code(new Object[]{map}, -1435534787, 1435534790, (int) System.currentTimeMillis());
        AFKeystoreWrapper(map);
        getCurrencyIso4217Code(new Object[]{this, map}, 381318277, -381318268, System.identityHashCode(this));
        getCurrencyIso4217Code(new Object[]{this, map}, -140518467, 140518471, System.identityHashCode(this));
        getMediationNetwork(map, aFh1sSDK.AFAdRevenueData());
        m18878e(map);
        m18880w(map);
        getCurrencyIso4217Code(new Object[]{map, aFh1sSDK}, 840096267, -840096265, (int) System.currentTimeMillis());
        map.put("af_events_api", "1");
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getRevenue(AFh1sSDK aFh1sSDK) {
        Intrinsics.checkNotNullParameter(aFh1sSDK, "");
        if (this.component3.getMediationNetwork()) {
            AdvertisingIdData advertisingIdData = this.component3.getMediationNetwork.component2;
            if (advertisingIdData == null) {
                return;
            }
            String str = advertisingIdData.gaidError;
            if (str == null || str.length() == 0) {
                f17061i = (unregisterClient + 59) % 128;
            } else {
                aFh1sSDK.getMonetizationNetwork("gaidError", advertisingIdData.gaidError);
            }
            String str2 = advertisingIdData.advertisingId;
            if (str2 != null && advertisingIdData.isEnabled != null) {
                aFh1sSDK.getMonetizationNetwork("advertiserId", str2);
                aFh1sSDK.getMonetizationNetwork("advertiserIdEnabled", String.valueOf(advertisingIdData.isEnabled));
                aFh1sSDK.getMonetizationNetwork("isGaidWithGps", String.valueOf(advertisingIdData.isGaidWithGps));
            }
        } else {
            int i10 = f17061i + 121;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                Map<String, Object> monetizationNetwork = AFa1tSDK.getMonetizationNetwork(aFh1sSDK.AFAdRevenueData);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                monetizationNetwork.put("ad_ids_disabled", Boolean.TRUE);
                int i11 = 49 / 0;
            } else {
                Map<String, Object> monetizationNetwork2 = AFa1tSDK.getMonetizationNetwork(aFh1sSDK.AFAdRevenueData);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork2, "");
                monetizationNetwork2.put("ad_ids_disabled", Boolean.TRUE);
            }
        }
        AdvertisingIdData advertisingIdData2 = this.component3.getMediationNetwork.component2;
        aFh1sSDK.getMonetizationNetwork("GAID_retry", String.valueOf(advertisingIdData2 != null ? Intrinsics.m34617b(advertisingIdData2.retry, Boolean.TRUE) : false));
        if (CollectionsKt.m34530p(AFe1lSDK.CONVERSION, AFe1lSDK.LAUNCH).contains(aFh1sSDK.getRevenue())) {
            int i12 = unregisterClient + 17;
            f17061i = i12 % 128;
            if (i12 % 2 == 0) {
                AFd1dSDK aFd1dSDK = this.equals.component3;
                throw null;
            }
            AFd1dSDK aFd1dSDK2 = this.equals.component3;
            if (aFd1dSDK2 != null) {
                Map<String, Object> monetizationNetwork3 = AFa1tSDK.getMonetizationNetwork(aFh1sSDK.AFAdRevenueData);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork3, "");
                monetizationNetwork3.put("fetchAdIdLatency", Long.valueOf(aFd1dSDK2.AFAdRevenueData));
            }
        }
    }

    private static String areAllFieldsValid() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + "/" + ((long) (blockCountLong / dPow));
        int i10 = f17061i + 3;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 30 / 0;
        }
        return str;
    }

    private static void component1(Map<String, Object> map) {
        unregisterClient = (f17061i + 41) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        m18876a("\uf08a兙黴ꥱ蟩䓗", Color.blue(0) + 5, objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        unregisterClient = (f17061i + 85) % 128;
    }

    private final String AFKeystoreWrapper() {
        File file = (File) getCurrencyIso4217Code(new Object[]{getRevenue("ro.appsflyer.preinstall.path")}, -1713193942, 1713193943, (int) System.currentTimeMillis());
        if (getRevenue(file)) {
            int i10 = unregisterClient + 55;
            f17061i = i10 % 128;
            if (i10 % 2 != 0) {
                file = (File) getCurrencyIso4217Code(new Object[]{getMediationNetwork("AF_PRE_INSTALL_PATH")}, -1713193942, 1713193943, (int) System.currentTimeMillis());
            } else {
                throw null;
            }
        }
        if (getRevenue(file)) {
            file = (File) getCurrencyIso4217Code(new Object[]{"/data/local/tmp/pre_install.appsflyer"}, -1713193942, 1713193943, (int) System.currentTimeMillis());
            unregisterClient = (f17061i + 121) % 128;
        }
        if (getRevenue(file)) {
            file = (File) getCurrencyIso4217Code(new Object[]{"/etc/pre_install.appsflyer"}, -1713193942, 1713193943, (int) System.currentTimeMillis());
            f17061i = (unregisterClient + 111) % 128;
        }
        if (getRevenue(file)) {
            int i11 = f17061i + 113;
            unregisterClient = i11 % 128;
            if (i11 % 2 == 0) {
                return null;
            }
            throw null;
        }
        String packageName = this.AFAdRevenueData.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        return (String) getCurrencyIso4217Code(new Object[]{file, packageName}, 1094427933, -1094427925, (int) System.currentTimeMillis());
    }

    private static void registerClient(Map<String, Object> map) {
        getCurrencyIso4217Code(new Object[]{map}, -1435534787, 1435534790, (int) System.currentTimeMillis());
    }

    private static List<AFe1lSDK> copy() {
        f17061i = (unregisterClient + 115) % 128;
        List<AFe1lSDK> listP = CollectionsKt.m34530p(AFe1lSDK.CONVERSION, AFe1lSDK.LAUNCH, AFe1lSDK.INAPP, AFe1lSDK.MANUAL_PURCHASE_VALIDATION, AFe1lSDK.ARS_VALIDATE, AFe1lSDK.PURCHASE_VALIDATE, AFe1lSDK.ADREVENUE);
        int i10 = f17061i + 19;
        unregisterClient = i10 % 128;
        if (i10 % 2 == 0) {
            return listP;
        }
        throw null;
    }

    private final void areAllFieldsValid(Map<String, Object> map) {
        if (!getRevenue().isOtherSdkStringDisabled()) {
            int i10 = f17061i + 85;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                map.put("batteryLevel", String.valueOf(this.getRevenue.getMonetizationNetwork(this.AFAdRevenueData).getMonetizationNetwork));
                int i11 = 33 / 0;
            } else {
                map.put("batteryLevel", String.valueOf(this.getRevenue.getMonetizationNetwork(this.AFAdRevenueData).getMonetizationNetwork));
            }
        }
        unregisterClient = (f17061i + 45) % 128;
    }

    private String component4() {
        int i10 = f17061i + 37;
        unregisterClient = i10 % 128;
        if (i10 % 2 == 0) {
            String revenue = this.areAllFieldsValid.getRevenue("INSTALL_STORE", (String) null);
            if (revenue != null) {
                unregisterClient = (f17061i + 93) % 128;
                return revenue;
            }
            String strComponent2 = component2();
            if (strComponent2 != null) {
                this.areAllFieldsValid.getMediationNetwork("INSTALL_STORE", strComponent2);
            }
            return strComponent2;
        }
        this.areAllFieldsValid.getRevenue("INSTALL_STORE", (String) null);
        throw null;
    }

    private void equals(Map<String, Object> map) {
        getCurrencyIso4217Code(new Object[]{this, map}, -2036410656, 2036410668, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getMonetizationNetwork(AFh1sSDK aFh1sSDK) {
        f17061i = (unregisterClient + 43) % 128;
        Intrinsics.checkNotNullParameter(aFh1sSDK, "");
        Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        getRevenue(map, aFh1sSDK.AFAdRevenueData());
        component1(map);
        getCurrencyIso4217Code(new Object[]{map}, -1939346047, 1939346058, (int) System.currentTimeMillis());
        getCurrencyIso4217Code(map);
        AFAdRevenueData(map, this.equals.getCurrencyIso4217Code);
        m18879i(map);
        map.put("cell", AbstractC7944L.m34336l(AbstractC8213r.m35247a("mcc", Integer.valueOf(this.AFAdRevenueData.getResources().getConfiguration().mcc)), AbstractC8213r.m35247a("mnc", Integer.valueOf(this.AFAdRevenueData.getResources().getConfiguration().mnc))));
        map.put("sig", AFAdRevenueData());
        map.put("last_boot_time", Long.valueOf(component1()));
        map.put("disk", areAllFieldsValid());
        int i10 = unregisterClient + 33;
        f17061i = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        Map map = (Map) objArr[0];
        unregisterClient = (f17061i + 119) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        try {
            map.put("lang", Locale.getDefault().getDisplayLanguage());
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e10);
        }
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
            unregisterClient = (f17061i + 69) % 128;
        } catch (Exception e11) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e11);
        }
        try {
            map.put(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
            int i10 = f17061i + 7;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 67 / 0;
            }
            return null;
        } catch (Exception e12) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e12);
            return null;
        }
    }

    private String component2() {
        int i10 = unregisterClient + 63;
        f17061i = i10 % 128;
        if (i10 % 2 == 0) {
            String string = getRevenue().getString(AppsFlyerProperties.AF_STORE_FROM_API);
            int i11 = 42 / 0;
            if (string != null) {
                return string;
            }
        } else {
            String string2 = getRevenue().getString(AppsFlyerProperties.AF_STORE_FROM_API);
            if (string2 != null) {
                return string2;
            }
        }
        String mediationNetwork = getMediationNetwork("AF_STORE");
        unregisterClient = (f17061i + 73) % 128;
        return mediationNetwork;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i10 = unregisterClient + 93;
        f17061i = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("is_pc", Boolean.valueOf(aFg1tSDK.AFAdRevenueData.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
            unregisterClient = (f17061i + 33) % 128;
            return null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("is_pc", Boolean.valueOf(aFg1tSDK.AFAdRevenueData.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        throw null;
    }

    private final String copydefault() {
        return (String) getCurrencyIso4217Code(new Object[]{this}, -1753918154, 1753918160, System.identityHashCode(this));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    private static /* synthetic */ Object component4(Object[] objArr) {
        AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
        Map map = (Map) objArr[1];
        Intrinsics.checkNotNullParameter(map, "");
        String string = aFg1tSDK.getRevenue().getString(AppsFlyerProperties.EXTENSION);
        if (string != null) {
            int i10 = unregisterClient + 43;
            f17061i = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 14 / 0;
                if (string.length() != 0) {
                    unregisterClient = (f17061i + 99) % 128;
                    map.put(AppsFlyerProperties.EXTENSION, string);
                }
            } else if (string.length() != 0) {
                unregisterClient = (f17061i + 99) % 128;
                map.put(AppsFlyerProperties.EXTENSION, string);
            }
        }
        int i12 = unregisterClient + 1;
        f17061i = i12 % 128;
        if (i12 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x006c A[EXC_TOP_SPLITTER, PHI: r2
  0x006c: PHI (r2v10 java.io.InputStreamReader) = (r2v17 java.io.InputStreamReader), (r2v18 java.io.InputStreamReader) binds: [B:24:0x006a, B:33:0x0094] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        r6 = 33 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        r0 = new java.util.Properties();
        r2 = new java.io.InputStreamReader(new java.io.FileInputStream(r1), java.nio.charset.Charset.defaultCharset());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r0.load(r2);
        com.appsflyer.AFLogger.afInfoLog("Found PreInstall property!");
        r6 = r0.getProperty(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        com.appsflyer.AFLogger.afErrorLog(r0.getMessage(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        com.appsflyer.AFLogger.afErrorLog(r6.getMessage(), r6);
        r2 = r2;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r2 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        r2.close();
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        com.appsflyer.AFLogger.afErrorLog(r6.getMessage(), r6);
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        com.appsflyer.AFLogger.afDebugLog("PreInstall file wasn't found: " + r1.getAbsolutePath());
        r2 = r2;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
    
        if (r2 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        if (r2 == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        com.appsflyer.internal.AFg1tSDK.unregisterClient = (com.appsflyer.internal.AFg1tSDK.f17061i + 69) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a8, code lost:
    
        com.appsflyer.AFLogger.afErrorLog(r0.getMessage(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00af, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r1 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r1 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        r3 = (r3 + 5) % 128;
        com.appsflyer.internal.AFg1tSDK.f17061i = r3;
        r3 = r3 + 11;
        com.appsflyer.internal.AFg1tSDK.unregisterClient = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if ((r3 % 2) == 0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ Object component2(Object[] objArr) {
        File file = (File) objArr[0];
        String str = (String) objArr[1];
        int i10 = f17061i + 43;
        int i11 = i10 % 128;
        unregisterClient = i11;
        int i12 = i10 % 2;
        ?? r10 = i12;
        if (i12 != 0) {
            r10 = 89 / 0;
        }
    }

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i10, int i11, int i12) {
        int i13 = (i10 * (-300)) + (i11 * 302) + ((~(i10 | i11 | i12)) * (-301));
        int i14 = ~i11;
        switch (i13 + (((~(i14 | i12)) | (~((~i12) | i10))) * (-301)) + (((~((~i10) | i12)) | i14) * 301)) {
            case 1:
                return getCurrencyIso4217Code(objArr);
            case 2:
                Map map = (Map) objArr[0];
                AFh1sSDK aFh1sSDK = (AFh1sSDK) objArr[1];
                Intrinsics.checkNotNullParameter(map, "");
                Intrinsics.checkNotNullParameter(aFh1sSDK, "");
                String str = aFh1sSDK.areAllFieldsValid;
                if (str != null) {
                    map.put("eventName", str);
                    Map map2 = aFh1sSDK.getMediationNetwork;
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map.put("eventValue", new JSONObject(map2).toString());
                }
                return null;
            case 3:
                return getMediationNetwork(objArr);
            case 4:
                AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
                Map map3 = (Map) objArr[1];
                f17061i = (unregisterClient + 33) % 128;
                Intrinsics.checkNotNullParameter(map3, "");
                String currencyIso4217Code = AFb1iSDK.getCurrencyIso4217Code(aFg1tSDK.component3.getCurrencyIso4217Code);
                if (currencyIso4217Code != null) {
                    map3.put("uid", currencyIso4217Code);
                    boolean revenue = aFg1tSDK.component3.getCurrencyIso4217Code.getRevenue("CUSTOM_INSTALL_ID_APPLIED");
                    Intrinsics.checkNotNullExpressionValue(Boolean.valueOf(revenue), "");
                    if (revenue) {
                        map3.put("custom_install_id", Boolean.TRUE);
                        unregisterClient = (f17061i + 9) % 128;
                    }
                }
                return null;
            case 5:
                return getMonetizationNetwork(objArr);
            case 6:
                return getRevenue(objArr);
            case 7:
                return areAllFieldsValid(objArr);
            case 8:
                return component2(objArr);
            case 9:
                return component4(objArr);
            case 10:
                AFg1tSDK aFg1tSDK2 = (AFg1tSDK) objArr[0];
                Map map4 = (Map) objArr[1];
                String str2 = (String) objArr[2];
                Intrinsics.checkNotNullParameter(map4, "");
                if (str2 != null && str2.length() != 0) {
                    unregisterClient = (f17061i + 95) % 128;
                    map4.put("referrer", str2);
                }
                String revenue2 = aFg1tSDK2.areAllFieldsValid.getRevenue("extraReferrers", (String) null);
                if (revenue2 != null) {
                    map4.put("extraReferrers", revenue2);
                }
                String referrer = aFg1tSDK2.getRevenue().getReferrer(aFg1tSDK2.areAllFieldsValid);
                if (referrer != null && referrer.length() != 0 && map4.get("referrer") == null) {
                    map4.put("referrer", referrer);
                }
                unregisterClient = (f17061i + 43) % 128;
                return null;
            case 11:
                return component1(objArr);
            case 12:
                return component3(objArr);
            default:
                return AFAdRevenueData(objArr);
        }
    }

    private String AFAdRevenueData() throws NoSuchAlgorithmException {
        int i10 = unregisterClient + 75;
        f17061i = i10 % 128;
        if (i10 % 2 == 0) {
            AFj1pSDK.m18901N_(this.AFAdRevenueData.getApplicationContext().getPackageManager(), this.AFAdRevenueData.getApplicationContext().getPackageName());
            throw null;
        }
        String strM18901N_ = AFj1pSDK.m18901N_(this.AFAdRevenueData.getApplicationContext().getPackageManager(), this.AFAdRevenueData.getApplicationContext().getPackageName());
        int i11 = unregisterClient + 3;
        f17061i = i11 % 128;
        if (i11 % 2 != 0) {
            return strM18901N_;
        }
        throw null;
    }

    private boolean component3() {
        return ((Boolean) getCurrencyIso4217Code(new Object[]{this}, 1014234818, -1014234818, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void AFAdRevenueData(AFh1sSDK aFh1sSDK) {
        f17061i = (unregisterClient + 1) % 128;
        Intrinsics.checkNotNullParameter(aFh1sSDK, "");
        Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        map.put("open_referrer", aFh1sSDK.getMonetizationNetwork);
        String str = aFh1sSDK.equals;
        if (str != null) {
            int i10 = f17061i + 109;
            unregisterClient = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 49 / 0;
                if (StringsKt.m34894f0(str)) {
                    return;
                }
            } else if (StringsKt.m34894f0(str)) {
                return;
            }
            f17061i = (unregisterClient + 117) % 128;
            map.put("af_web_referrer", aFh1sSDK.equals);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0061  */
    /* JADX WARN: Code duplicated, block: B:9:0x005f  */
    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        boolean z10 = false;
        AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
        Map map = (Map) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int iIntValue2 = ((Number) objArr[3]).intValue();
        int i10 = f17061i + 9;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("counter", String.valueOf(iIntValue));
            map.put("iaecounter", String.valueOf(iIntValue2));
            boolean zComponent3 = aFg1tSDK.component3();
            int i11 = 12 / 0;
            if (zComponent3) {
                unregisterClient = (f17061i + 109) % 128;
            } else {
                z10 = true;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("counter", String.valueOf(iIntValue));
            map.put("iaecounter", String.valueOf(iIntValue2));
            if (aFg1tSDK.component3()) {
                unregisterClient = (f17061i + 109) % 128;
            } else {
                z10 = true;
            }
        }
        map.put("isFirstCall", String.valueOf(z10));
        return null;
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getMediationNetwork(Map<String, Object> map) {
        Object objM35233b;
        AFLogger aFLogger;
        AFg1cSDK aFg1cSDK;
        int i10;
        Object obj;
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(map, "");
        String str2 = this.equals.getRevenue;
        if (str2 != null) {
            if (map.get("af_deeplink") != null) {
                int i11 = f17061i + 101;
                unregisterClient = i11 % 128;
                if (i11 % 2 != 0) {
                    AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                    throw null;
                }
                AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
            } else {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("isPush", "true");
                    map.put("af_deeplink", jSONObject.toString());
                    objM35233b = C8208m.m35233b(Unit.f30640a);
                    f17061i = (unregisterClient + 71) % 128;
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                Throwable thM35235d = C8208m.m35235d(objM35233b);
                if (thM35235d != null) {
                    int i12 = f17061i + 65;
                    unregisterClient = i12 % 128;
                    if (i12 % 2 != 0) {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.GENERAL;
                        i10 = 36;
                        obj = null;
                        str = "Exception while trying to create JSONObject from pushPayload";
                        z10 = false;
                        z11 = false;
                        z12 = true;
                    } else {
                        aFLogger = AFLogger.INSTANCE;
                        aFg1cSDK = AFg1cSDK.GENERAL;
                        i10 = 120;
                        obj = null;
                        str = "Exception while trying to create JSONObject from pushPayload";
                        z10 = false;
                        z11 = false;
                        z12 = false;
                    }
                    AFg1hSDK.e$default(aFLogger, aFg1cSDK, str, thM35235d, z10, z11, z12, false, i10, obj);
                }
                C8208m.m35232a(objM35233b);
            }
        }
        this.equals.getRevenue = null;
        int i13 = f17061i + 19;
        unregisterClient = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    private String AFAdRevenueData(SimpleDateFormat simpleDateFormat, int i10) {
        String revenue;
        int i11 = unregisterClient + 97;
        f17061i = i11 % 128;
        if (i11 % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleDateFormat, "");
            revenue = this.areAllFieldsValid.getRevenue("appsFlyerFirstInstall", (String) null);
            int i12 = 94 / 0;
            if (revenue == null) {
                if (i10 <= 1) {
                    AFLogger.afDebugLog("AppsFlyer: first launch detected");
                    revenue = simpleDateFormat.format(new Date());
                } else {
                    unregisterClient = (f17061i + 109) % 128;
                    revenue = "";
                }
                this.areAllFieldsValid.getMediationNetwork("appsFlyerFirstInstall", revenue);
            }
        } else {
            Intrinsics.checkNotNullParameter(simpleDateFormat, "");
            revenue = this.areAllFieldsValid.getRevenue("appsFlyerFirstInstall", (String) null);
            if (revenue == null) {
                if (i10 <= 1) {
                    AFLogger.afDebugLog("AppsFlyer: first launch detected");
                    revenue = simpleDateFormat.format(new Date());
                } else {
                    unregisterClient = (f17061i + 109) % 128;
                    revenue = "";
                }
                this.areAllFieldsValid.getMediationNetwork("appsFlyerFirstInstall", revenue);
            }
        }
        AFg1hSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "AppsFlyer: first launch date: " + revenue, false, 4, null);
        Intrinsics.checkNotNullExpressionValue(revenue, "");
        return revenue;
    }

    private void getMonetizationNetwork(AFh1sSDK aFh1sSDK, String str, String str2, AFb1qSDK aFb1qSDK) {
        int i10 = unregisterClient + 117;
        f17061i = i10 % 128;
        if (i10 % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFh1sSDK, "");
            Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
            if (aFh1sSDK.getRevenue() == AFe1lSDK.CONVERSION) {
                Intrinsics.checkNotNullExpressionValue(map, "");
                areAllFieldsValid(map);
                hashCode(map);
                toString(map);
                AFa1zSDK.getCurrencyIso4217Code(this.hashCode, this.component3);
            }
            Intrinsics.checkNotNullExpressionValue(map, "");
            copydefault(map);
            component3(map);
            component2((Map<String, ? extends Object>) map);
            getMonetizationNetwork(map, str2);
            getCurrencyIso4217Code(new Object[]{this, map, str}, 2080605436, -2080605426, System.identityHashCode(this));
            AFInAppEventParameterName(map);
            if (aFb1qSDK != null) {
                f17061i = (unregisterClient + 15) % 128;
                aFb1qSDK.AFAdRevenueData(map);
                return;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(aFh1sSDK, "");
        Map<String, Object> map2 = aFh1sSDK.AFAdRevenueData;
        aFh1sSDK.getRevenue();
        AFe1lSDK aFe1lSDK = AFe1lSDK.RC_CDN;
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getRevenue(Map<String, Object> map) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(map, "");
        String string = getRevenue().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            int i10 = unregisterClient + 53;
            f17061i = i10 % 128;
            if (i10 % 2 == 0) {
                map.put(AppsFlyerProperties.APP_ID, string);
                int i11 = 8 / 0;
            } else {
                map.put(AppsFlyerProperties.APP_ID, string);
            }
        }
        String string2 = getRevenue().getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb2 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb2.append(string2);
                sb2.append("' is not a legal value.");
                String string3 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                AFLogger.afWarnLog(string3);
            }
            map.put(FirebaseAnalytics.Param.CURRENCY, string2);
        }
        String string4 = getRevenue().getString(AppsFlyerProperties.IS_UPDATE);
        if (string4 != null) {
            map.put("isUpdate", string4);
        }
        String string5 = getRevenue().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string5 != null) {
            map.put("customData", string5);
        }
        String string6 = getRevenue().getString(AppsFlyerProperties.APP_USER_ID);
        if (string6 != null) {
            f17061i = (unregisterClient + 27) % 128;
            map.put("appUserId", string6);
        }
        String string7 = getRevenue().getString(AppsFlyerProperties.USER_EMAILS);
        if (string7 != null) {
            map.put("user_emails", string7);
        } else {
            unregisterClient = (f17061i + 111) % 128;
        }
        AFb1uSDK aFb1uSDK = this.equals.getMonetizationNetwork;
        if (aFb1uSDK == null || (strArr = aFb1uSDK.getRevenue) == null) {
            return;
        }
        map.put("sharing_filter", strArr);
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getCurrencyIso4217Code(AFh1sSDK aFh1sSDK) {
        unregisterClient = (f17061i + 69) % 128;
        Intrinsics.checkNotNullParameter(aFh1sSDK, "");
        Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        getMonetizationNetwork(map);
        Map<String, Object> map2 = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        getRevenue(map2, aFh1sSDK.component1);
        Map<String, Object> map3 = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map3, "");
        AFLogger(map3);
        Map<String, Object> map4 = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map4, "");
        unregisterClient(map4);
        Map<String, Object> map5 = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map5, "");
        force(map5);
        Map<String, Object> map6 = aFh1sSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map6, "");
        AFe1lSDK revenue = aFh1sSDK.getRevenue();
        Intrinsics.checkNotNullExpressionValue(revenue, "");
        getRevenue(map6, revenue);
        int i10 = f17061i + 15;
        unregisterClient = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
        int i10 = unregisterClient + 49;
        f17061i = i10 % 128;
        int i11 = i10 % 2;
        String revenue = aFg1tSDK.areAllFieldsValid.getRevenue("sentSuccessfully", (String) null);
        if (i11 != 0) {
            return Boolean.valueOf(Boolean.parseBoolean(revenue));
        }
        Boolean.parseBoolean(revenue);
        throw null;
    }

    private static File AFAdRevenueData(String str) {
        return (File) getCurrencyIso4217Code(new Object[]{str}, -1713193942, 1713193943, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void AFAdRevenueData(Map<String, Object> map) {
        getCurrencyIso4217Code(new Object[]{this, map}, -140518467, 140518471, System.identityHashCode(this));
    }

    private void getMediationNetwork(Map<String, Object> map, boolean z10) {
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.getMonetizationNetwork);
        if (z10) {
            int i10 = f17061i + 75;
            unregisterClient = i10 % 128;
            if (i10 % 2 == 0) {
                map.put("platform_extension_v2", this.getMediationNetwork.getRevenue());
            } else {
                map.put("platform_extension_v2", this.getMediationNetwork.getRevenue());
                throw null;
            }
        }
        int i11 = unregisterClient + 93;
        f17061i = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 23 / 0;
        }
    }

    private Long getMediationNetwork() {
        int i10 = unregisterClient + 73;
        f17061i = i10 % 128;
        int i11 = i10 % 2;
        PackageInfo packageInfoM18850n_ = this.component3.m18850n_();
        if (i11 != 0) {
            return Long.valueOf(packageInfoM18850n_.firstInstallTime);
        }
        long j10 = packageInfoM18850n_.firstInstallTime;
        throw null;
    }

    private static void getMonetizationNetwork(Map<String, Object> map, String str) {
        int i10 = f17061i + 59;
        unregisterClient = i10 % 128;
        if (i10 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            if (str != null) {
                int i11 = f17061i + 19;
                unregisterClient = i11 % 128;
                if (i11 % 2 == 0) {
                    map.put("phone", str);
                } else {
                    map.put("phone", str);
                    throw null;
                }
            }
            int i12 = unregisterClient + 57;
            f17061i = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 4 / 0;
                return;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        throw null;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        Map map = (Map) objArr[0];
        f17061i = (unregisterClient + 9) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String revenue = AFa1zSDK.getRevenue();
        String currencyIso4217Code = AFa1zSDK.getCurrencyIso4217Code();
        if (revenue != null) {
            int i10 = f17061i;
            int i11 = i10 + 101;
            unregisterClient = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
            if (currencyIso4217Code != null) {
                int i12 = i10 + 101;
                unregisterClient = i12 % 128;
                if (i12 % 2 == 0) {
                    if (Integer.parseInt(currencyIso4217Code) > 0) {
                        map.put("reinstallCounter", currencyIso4217Code);
                        map.put("originalAppsflyerId", revenue);
                    }
                } else {
                    Integer.parseInt(currencyIso4217Code);
                    throw null;
                }
            }
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final long getCurrencyIso4217Code() {
        int i10 = unregisterClient + 121;
        f17061i = i10 % 128;
        int i11 = i10 % 2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i11 == 0) {
            int i12 = 89 / 0;
        }
        return jCurrentTimeMillis;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r6.length() == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r6.length() == 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getCurrencyIso4217Code(String str) {
        int i10;
        if (getRevenue().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false)) {
            int i11 = f17061i;
            int i12 = i11 + 125;
            unregisterClient = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 86 / 0;
                if (str != null) {
                    i10 = i11 + 51;
                    unregisterClient = i10 % 128;
                    if (i10 % 2 != 0) {
                        int i14 = 56 / 0;
                    }
                }
            } else if (str != null) {
                i10 = i11 + 51;
                unregisterClient = i10 % 128;
                if (i10 % 2 != 0) {
                    int i15 = 56 / 0;
                }
            }
            int i16 = f17061i + 121;
            unregisterClient = i16 % 128;
            if (i16 % 2 != 0) {
                int i17 = 96 / 0;
                if (!registerClient()) {
                    return null;
                }
            } else if (!registerClient()) {
                return null;
            }
            String str2 = (String) getCurrencyIso4217Code(new Object[]{this}, -1753918154, 1753918160, System.identityHashCode(this));
            unregisterClient = (f17061i + 63) % 128;
            return str2;
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    private static String getMonetizationNetwork(AFc1jSDK aFc1jSDK, String str) {
        unregisterClient = (f17061i + 113) % 128;
        String revenue = aFc1jSDK.getRevenue("CACHED_CHANNEL", (String) null);
        if (revenue != null) {
            unregisterClient = (f17061i + 71) % 128;
            return revenue;
        }
        aFc1jSDK.getMediationNetwork("CACHED_CHANNEL", str);
        return str;
    }

    private static void getMonetizationNetwork(Map<String, Object> map, AFh1sSDK aFh1sSDK) {
        getCurrencyIso4217Code(new Object[]{map, aFh1sSDK}, 840096267, -840096265, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getMonetizationNetwork(Map<String, Object> map, int i10, int i11) {
        getCurrencyIso4217Code(new Object[]{this, map, Integer.valueOf(i10), Integer.valueOf(i11)}, -2094417187, 2094417192, i10);
    }

    @Override // com.appsflyer.internal.AFg1vSDK
    public final void getRevenue(Map<String, Object> map, AFe1lSDK aFe1lSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFe1lSDK, "");
        if (copy().contains(aFe1lSDK)) {
            if (this.equals.getMonetizationNetwork()) {
                f17061i = (unregisterClient + 49) % 128;
                map.put("app_set_id", AbstractC7944L.m34330f(AbstractC8213r.m35247a("app_set_id_disabled", Boolean.TRUE)));
                if (this.equals.equals != null) {
                    AFg1hSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK.", false, 4, null);
                    return;
                }
                AFg1hSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set ID collection is disabled. Skipping inclusion in the event payload.", false, 4, null);
                int i10 = f17061i + 15;
                unregisterClient = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
                return;
            }
            AFb1gSDK aFb1gSDK = this.equals.equals;
            if (aFb1gSDK != null) {
                unregisterClient = (f17061i + 111) % 128;
                map.put("app_set_id", AbstractC7944L.m34336l(AbstractC8213r.m35247a("scope", Integer.valueOf(aFb1gSDK.getCurrencyIso4217Code)), AbstractC8213r.m35247a("id", aFb1gSDK.AFAdRevenueData)));
            }
        }
    }

    private final String getMediationNetwork(String str) {
        unregisterClient = (f17061i + 53) % 128;
        String monetizationNetwork = this.component3.getMonetizationNetwork(str);
        f17061i = (unregisterClient + 33) % 128;
        return monetizationNetwork;
    }

    private final SimpleDateFormat getMonetizationNetwork() {
        return (SimpleDateFormat) getCurrencyIso4217Code(new Object[]{this}, 1763970142, -1763970135, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        String str = (String) objArr[0];
        int i10 = f17061i;
        int i11 = i10 + 105;
        unregisterClient = i11 % 128;
        try {
            if (i11 % 2 != 0) {
                throw null;
            }
            if (str != null) {
                int i12 = i10 + 23;
                unregisterClient = i12 % 128;
                if (i12 % 2 == 0) {
                    if (StringsKt.m34891d1(str).toString().length() > 0) {
                        return new File(StringsKt.m34891d1(str).toString());
                    }
                } else {
                    StringsKt.m34891d1(str).toString().length();
                    throw null;
                }
            }
            return null;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
        }
    }

    private static String getMediationNetwork(File file, String str) {
        return (String) getCurrencyIso4217Code(new Object[]{file, str}, 1094427933, -1094427925, (int) System.currentTimeMillis());
    }

    private void getCurrencyIso4217Code(Map<String, Object> map, String str) {
        getCurrencyIso4217Code(new Object[]{this, map, str}, 2080605436, -2080605426, System.identityHashCode(this));
    }

    private void getRevenue(Map<String, Object> map, boolean z10) {
        Intrinsics.checkNotNullParameter(map, "");
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", getRevenue("ro.product.cpu.abi"));
        map2.put("cpu_abi2", getRevenue("ro.product.cpu.abi2"));
        map2.put("arch", getRevenue("os.arch"));
        map2.put("build_display_id", getRevenue("ro.build.display.id"));
        if (z10) {
            f17061i = (unregisterClient + 125) % 128;
            component4(map2);
            if (this.component3.getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0) <= 2) {
                int i10 = unregisterClient + 111;
                f17061i = i10 % 128;
                if (i10 % 2 == 0) {
                    map2.putAll(this.getCurrencyIso4217Code.AFAdRevenueData());
                    int i11 = 75 / 0;
                } else {
                    map2.putAll(this.getCurrencyIso4217Code.AFAdRevenueData());
                }
                f17061i = (unregisterClient + 15) % 128;
            }
        }
        map2.put("dim", this.component1.getMonetizationNetwork(this.AFAdRevenueData));
        map.put("deviceData", map2);
        int i12 = f17061i + 83;
        unregisterClient = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    private final AppsFlyerProperties getRevenue() {
        f17061i = (unregisterClient + 63) % 128;
        AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) this.copydefault.getValue();
        f17061i = (unregisterClient + 13) % 128;
        return appsFlyerProperties;
    }

    private final void getRevenue(Map<String, Object> map, int i10) {
        unregisterClient = (f17061i + 71) % 128;
        try {
            if (this.component3.m18850n_().versionCode > this.areAllFieldsValid.getCurrencyIso4217Code("versionCode", 0)) {
                this.areAllFieldsValid.AFAdRevenueData("versionCode", this.component3.m18850n_().versionCode);
                f17061i = (unregisterClient + 63) % 128;
            }
            map.put("app_version_code", String.valueOf(this.component3.m18850n_().versionCode));
            map.put("app_version_name", this.component3.m18850n_().versionName);
            map.put("targetSDKver", Integer.valueOf(this.component3.getRevenue.getCurrencyIso4217Code.getApplicationInfo().targetSdkVersion));
            map.put("date1", ((SimpleDateFormat) getCurrencyIso4217Code(new Object[]{this}, 1763970142, -1763970135, System.identityHashCode(this))).format(new Date(getMediationNetwork().longValue())));
            map.put("date2", ((SimpleDateFormat) getCurrencyIso4217Code(new Object[]{this}, 1763970142, -1763970135, System.identityHashCode(this))).format(new Date(this.component3.m18850n_().lastUpdateTime)));
            Object[] objArr = new Object[1];
            m18876a("맜㰣䟶抶⊃瘜던몔ꃴ説둻䚈䠷虙\uf39b×", KeyEvent.keyCodeFromString("") + 15, objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) getCurrencyIso4217Code(new Object[]{this}, 1763970142, -1763970135, System.identityHashCode(this));
            Intrinsics.checkNotNullExpressionValue(simpleDateFormat, "");
            map.put(strIntern, AFAdRevenueData(simpleDateFormat, i10));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[Catch: Exception -> 0x0072, PHI: r0
  0x0036: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v8 java.lang.String) binds: [B:14:0x0034, B:8:0x0023] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x0072, blocks: (B:5:0x0019, B:7:0x0021, B:17:0x0056, B:15:0x0036, B:13:0x002e), top: B:27:0x0011 }] */
    private void getRevenue(Map<String, Object> map, String str) {
        String revenue;
        int i10 = f17061i + 119;
        unregisterClient = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                Intrinsics.checkNotNullParameter(map, "");
                Intrinsics.checkNotNullParameter(str, "");
                revenue = this.areAllFieldsValid.getRevenue("prev_event_name", (String) null);
                int i11 = 19 / 0;
                if (revenue != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("prev_event_timestamp", this.areAllFieldsValid.getMediationNetwork("prev_event_timestamp", -1L));
                    jSONObject.put("prev_event_name", revenue);
                    map.put("prev_event", jSONObject);
                    f17061i = (unregisterClient + 51) % 128;
                }
            } else {
                Intrinsics.checkNotNullParameter(map, "");
                Intrinsics.checkNotNullParameter(str, "");
                revenue = this.areAllFieldsValid.getRevenue("prev_event_name", (String) null);
                if (revenue != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("prev_event_timestamp", this.areAllFieldsValid.getMediationNetwork("prev_event_timestamp", -1L));
                    jSONObject2.put("prev_event_name", revenue);
                    map.put("prev_event", jSONObject2);
                    f17061i = (unregisterClient + 51) % 128;
                }
            }
            this.areAllFieldsValid.getMediationNetwork("prev_event_name", str);
            this.areAllFieldsValid.getRevenue("prev_event_timestamp", System.currentTimeMillis());
            int i12 = unregisterClient + 15;
            f17061i = i12 % 128;
            if (i12 % 2 == 0) {
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while processing previous event.", e10);
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFg1tSDK aFg1tSDK = (AFg1tSDK) objArr[0];
        String revenue = aFg1tSDK.areAllFieldsValid.getRevenue("androidIdCached", (String) null);
        try {
            String string = Settings.Secure.getString(aFg1tSDK.AFAdRevenueData.getContentResolver(), "android_id");
            if (string != null) {
                return string;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10);
        }
        if (revenue == null) {
            int i10 = unregisterClient + 125;
            f17061i = i10 % 128;
            if (i10 % 2 != 0) {
                return null;
            }
            throw null;
        }
        AFLogger.afDebugLog("use cached AndroidId: " + revenue);
        unregisterClient = (f17061i + 101) % 128;
        return revenue;
    }

    private static String getRevenue(String str) {
        f17061i = (unregisterClient + 91) % 128;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            Intrinsics.m34620e(objInvoke, "");
            String str2 = (String) objInvoke;
            int i10 = unregisterClient + 31;
            f17061i = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 57 / 0;
            }
            return str2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    private static boolean getRevenue(File file) {
        int i10 = unregisterClient + 113;
        f17061i = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (file != null && file.exists()) {
            return false;
        }
        f17061i = (unregisterClient + 35) % 128;
        return true;
    }
}
