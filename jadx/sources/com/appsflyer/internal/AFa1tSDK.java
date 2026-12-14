package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ExpandableListView;
import com.appsflyer.AFAdRevenueData;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFPurchaseDetails;
import com.appsflyer.AppsFlyerConsent;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidationCallback;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1qSDK.RunnableC42211;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.firebase.messaging.Constants;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFa1tSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    public static final String AFAdRevenueData;
    private static long AFInAppEventParameterName = 0;
    private static int AFLogger = 0;
    private static AFa1tSDK areAllFieldsValid = null;
    static AppsFlyerInAppPurchaseValidatorListener getMediationNetwork = null;
    public static final String getMonetizationNetwork;
    private static int registerClient = 1;
    Application component3;
    private AFf1uSDK copy;
    private volatile SharedPreferences equals;
    private Map<Long, String> hashCode;
    private boolean toString;
    public volatile AppsFlyerConversionListener getCurrencyIso4217Code = null;
    private long component4 = -1;
    long getRevenue = -1;
    private long component2 = TimeUnit.SECONDS.toMillis(5);
    boolean component1 = false;
    private final AFc1cSDK copydefault = new AFc1cSDK();

    /* JADX INFO: renamed from: com.appsflyer.internal.AFa1tSDK$3 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C42023 {
        static final /* synthetic */ int[] getMonetizationNetwork;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            getMonetizationNetwork = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                getMonetizationNetwork[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class AFa1ySDK implements AFe1tSDK {
        AFa1ySDK() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit getCurrencyIso4217Code() {
            AFa1tSDK.this.getRevenue(new AFh1pSDK());
            return Unit.f30640a;
        }

        @Override // com.appsflyer.internal.AFe1tSDK
        public final void getMediationNetwork(AFe1uSDK<?> aFe1uSDK, AFe1rSDK aFe1rSDK) {
            JSONObject jSONObjectAFAdRevenueData;
            AFg1xSDK monetizationNetwork;
            if (!(aFe1uSDK instanceof AFf1rSDK)) {
                if (!(aFe1uSDK instanceof AFg1nSDK) || aFe1rSDK == AFe1rSDK.SUCCESS) {
                    return;
                }
                AFg1qSDK aFg1qSDK = new AFg1qSDK(AFa1tSDK.this.getRevenue());
                AFe1qSDK aFe1qSDKEquals = AFa1tSDK.this.getRevenue().equals();
                aFe1qSDKEquals.getMonetizationNetwork.execute(aFe1qSDKEquals.new RunnableC42211(aFg1qSDK));
                return;
            }
            AFf1rSDK aFf1rSDK = (AFf1rSDK) aFe1uSDK;
            boolean z10 = aFe1uSDK instanceof AFf1tSDK;
            if (z10 && getMonetizationNetwork()) {
                AFf1tSDK aFf1tSDK = (AFf1tSDK) aFe1uSDK;
                if (aFf1tSDK.AFAdRevenueData == AFe1rSDK.SUCCESS || aFf1tSDK.getCurrencyIso4217Code == 1) {
                    AFg1nSDK aFg1nSDK = new AFg1nSDK(aFf1tSDK, AFa1tSDK.this.getRevenue().getMediationNetwork());
                    AFe1qSDK aFe1qSDKEquals2 = AFa1tSDK.this.getRevenue().equals();
                    aFe1qSDKEquals2.getMonetizationNetwork.execute(aFe1qSDKEquals2.new RunnableC42211(aFg1nSDK));
                }
            }
            AFh1wSDK aFh1wSDKAfErrorLogForExcManagerOnly = AFa1tSDK.this.getRevenue().afErrorLogForExcManagerOnly();
            if (aFh1wSDKAfErrorLogForExcManagerOnly != null && z10) {
                aFh1wSDKAfErrorLogForExcManagerOnly.getCurrencyIso4217Code((AFf1tSDK) aFe1uSDK, new Function0() { // from class: com.appsflyer.internal.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.f17111a.getCurrencyIso4217Code();
                    }
                });
            }
            if (aFe1rSDK == AFe1rSDK.SUCCESS) {
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                aFa1tSDK.getMediationNetwork(aFa1tSDK.component3).getMediationNetwork("sentSuccessfully", "true");
                if (!(aFe1uSDK instanceof AFf1sSDK) && (monetizationNetwork = new AFf1bSDK(AFa1tSDK.this.component3).getMonetizationNetwork()) != null && monetizationNetwork.getMediationNetwork) {
                    String str = monetizationNetwork.AFAdRevenueData;
                    AFLogger.INSTANCE.m18868d(AFg1cSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                    AFd1zSDK revenue = AFa1tSDK.getMediationNetwork().getRevenue();
                    AFf1sSDK aFf1sSDK = new AFf1sSDK(str, revenue);
                    AFe1qSDK aFe1qSDKEquals3 = revenue.equals();
                    aFe1qSDKEquals3.getMonetizationNetwork.execute(aFe1qSDKEquals3.new RunnableC42211(aFf1sSDK));
                }
                ResponseNetwork responseNetwork = ((AFe1bSDK) aFf1rSDK).component4;
                if (responseNetwork != null && (jSONObjectAFAdRevenueData = AFa1qSDK.AFAdRevenueData((String) responseNetwork.getBody())) != null) {
                    AFa1tSDK.this.component1 = jSONObjectAFAdRevenueData.optBoolean("send_background", false);
                }
                if (z10) {
                    AFa1tSDK.this.getRevenue = System.currentTimeMillis();
                }
            }
        }

        private boolean getMonetizationNetwork() {
            return AFa1tSDK.this.getCurrencyIso4217Code != null;
        }

        @Override // com.appsflyer.internal.AFe1tSDK
        public final void getMonetizationNetwork(AFe1uSDK<?> aFe1uSDK) {
        }
    }

    static {
        component4();
        getMonetizationNetwork = "374";
        AFAdRevenueData = "6.18";
        getMediationNetwork = null;
        areAllFieldsValid = new AFa1tSDK();
        AFLogger = (registerClient + 109) % 128;
    }

    public AFa1tSDK() {
        getRevenue().afDebugLog().getMediationNetwork();
        getRevenue().afDebugLog().AFAdRevenueData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void AFAdRevenueData(AFf1nSDK aFf1nSDK) {
        AFLogger = (registerClient + 113) % 128;
        AFd1zSDK revenue = getRevenue();
        if (aFf1nSDK == AFf1nSDK.SUCCESS) {
            revenue.afLogForce().getRevenue();
            registerClient = (AFLogger + 105) % 128;
        }
        if (revenue.copy().getRevenue()) {
            revenue.afDebugLog().getMediationNetwork();
        } else {
            revenue.afDebugLog().getMonetizationNetwork();
        }
    }

    private static /* synthetic */ Object AFInAppEventParameterName(Object[] objArr) {
        String string;
        String str = (String) objArr[0];
        int i10 = AFLogger + 63;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            string = AppsFlyerProperties.getInstance().getString(str);
            int i11 = 32 / 0;
        } else {
            string = AppsFlyerProperties.getInstance().getString(str);
        }
        registerClient = (AFLogger + 83) % 128;
        return string;
    }

    private static /* synthetic */ Object AFInAppEventType(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        String str = (String) objArr[2];
        int i10 = registerClient + 19;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            aFa1tSDK.start(context, str, null);
            return null;
        }
        aFa1tSDK.start(context, str, null);
        throw null;
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        Context context = (Context) objArr[2];
        int i10 = AFLogger + 115;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            aFa1tSDK.getMonetizationNetwork(context);
            final AFd1zSDK revenue = aFa1tSDK.getRevenue();
            revenue.AFInAppEventParameterName().getRevenue(zBooleanValue);
            revenue.getCurrencyIso4217Code().submit(new Runnable() { // from class: com.appsflyer.internal.h
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1tSDK.getMediationNetwork(revenue);
                }
            });
            throw null;
        }
        aFa1tSDK.getMonetizationNetwork(context);
        final AFd1zSDK revenue2 = aFa1tSDK.getRevenue();
        revenue2.AFInAppEventParameterName().getRevenue(zBooleanValue);
        revenue2.getCurrencyIso4217Code().submit(new Runnable() { // from class: com.appsflyer.internal.h
            @Override // java.lang.Runnable
            public final void run() {
                AFa1tSDK.getMediationNetwork(revenue2);
            }
        });
        if (zBooleanValue) {
            AFLogger = (registerClient + 111) % 128;
            revenue2.getMediationNetwork().getRevenue("is_stop_tracking_used", true);
        }
        return null;
    }

    /* JADX INFO: renamed from: c_ */
    private static void m18825c_(Context context, PackageInfo packageInfo) {
        try {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                int i10 = registerClient;
                int i11 = i10 + 63;
                AFLogger = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = applicationInfo.flags;
                    throw null;
                }
                if ((applicationInfo.flags & 32768) != 0) {
                    AFLogger = (i10 + 91) % 128;
                    if (Build.VERSION.SDK_INT >= 31) {
                        registerClient = (AFLogger + 79) % 128;
                        if (context.getResources().getIdentifier("appsflyer_data_extraction_rules", "xml", context.getPackageName()) == 0) {
                            AFLogger.INSTANCE.mo18814w(AFg1cSDK.GENERAL, "'allowBackup' is set to true; appsflyer_data_extraction_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <data-extraction-rules> both in <device-transfer> and <cloud-backup>.\nIf Appsflyer's Purchase Connector is in use then you also must add to <device-transfer> and <cloud-backup> the following excludes: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                            return;
                        }
                        AFLogger.INSTANCE.mo18812i(AFg1cSDK.GENERAL, "appsflyer_data_extraction_rules.xml detected, using AppsFlyer data extraction rules for AppsFlyer SDK data", true);
                        int i13 = AFLogger + 9;
                        registerClient = i13 % 128;
                        if (i13 % 2 == 0) {
                            int i14 = 61 / 0;
                            return;
                        }
                        return;
                    }
                    if (context.getResources().getIdentifier("appsflyer_backup_rules", "xml", context.getPackageName()) != 0) {
                        AFLogger.INSTANCE.mo18812i(AFg1cSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
                        return;
                    }
                    AFLogger.INSTANCE.mo18814w(AFg1cSDK.GENERAL, "'allowBackup' is set to true; appsflyer_backup_rules.xml is NOT detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application's <full-backup-content> rules.\nIf Appsflyer's Purchase Connector is in use then you also must add the following to your rules: <exclude domain=\"sharedpref\" path=\"appsflyer-purchase-data\"/> AND <exclude domain=\"database\" path=\"afpurchases.db\"/>", true);
                }
            }
            int i15 = registerClient + 73;
            AFLogger = i15 % 128;
            if (i15 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            AFLogger.INSTANCE.m18869e(AFg1cSDK.GENERAL, "Exception while checking BackupRules: ", th);
        }
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        registerClient = (AFLogger + 7) % 128;
        String monetizationNetwork = aFa1tSDK.getRevenue().AFInAppEventType().getMonetizationNetwork();
        int i10 = registerClient + 93;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 19 / 0;
        }
        return monetizationNetwork;
    }

    private boolean component2() {
        String str;
        int i10 = registerClient + 41;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0 ? this.component4 <= 0 : this.component4 <= 1) {
            if (isStopped()) {
                return false;
            }
            AFLogger = (registerClient + 41) % 128;
            AFLogger.afInfoLog("Sending first launch for this session!");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.component4;
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", locale);
        String currencyIso4217Code = getCurrencyIso4217Code(simpleDateFormat, this.component4);
        String currencyIso4217Code2 = getCurrencyIso4217Code(simpleDateFormat, this.getRevenue);
        if (jCurrentTimeMillis >= this.component2 || isStopped()) {
            if (isStopped()) {
                return false;
            }
            AFLogger.afInfoLog(String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", currencyIso4217Code, currencyIso4217Code2, Long.valueOf(jCurrentTimeMillis)));
            return false;
        }
        int i11 = registerClient + 21;
        AFLogger = i11 % 128;
        if (i11 % 2 != 0) {
            Object[] objArr = new Object[3];
            objArr[1] = currencyIso4217Code;
            objArr[1] = currencyIso4217Code2;
            objArr[3] = Long.valueOf(jCurrentTimeMillis);
            objArr[3] = Long.valueOf(this.component2);
            str = String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", objArr);
        } else {
            str = String.format(locale, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", currencyIso4217Code, currencyIso4217Code2, Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.component2));
        }
        AFLogger.afInfoLog(str);
        return true;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        Context context = (Context) objArr[0];
        registerClient = (AFLogger + 75) % 128;
        try {
            List listAsList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
            if (!listAsList.contains("android.permission.INTERNET")) {
                AFLogger.INSTANCE.m18875w(AFg1cSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
            }
            if (!listAsList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                int i10 = registerClient + 109;
                AFLogger = i10 % 128;
                if (i10 % 2 != 0) {
                    AFLogger.INSTANCE.m18875w(AFg1cSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                    throw null;
                }
                AFLogger.INSTANCE.m18875w(AFg1cSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
            }
            if (Build.VERSION.SDK_INT > 32) {
                AFLogger = (registerClient + 95) % 128;
                if (!listAsList.contains("com.google.android.gms.permission.AD_ID")) {
                    AFLogger.INSTANCE.m18875w(AFg1cSDK.GENERAL, "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
                    AFLogger = (registerClient + 39) % 128;
                }
            }
            return null;
        } catch (Exception e10) {
            AFLogger.INSTANCE.m18869e(AFg1cSDK.GENERAL, "Exception while validation permissions. ", e10);
            return null;
        }
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        final AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        String str = (String) objArr[1];
        final AFh1sSDK monetizationNetwork = new AFh1nSDK().getMonetizationNetwork(aFa1tSDK.getRevenue().AFAdRevenueData().getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0));
        monetizationNetwork.component2 = str;
        if (str != null && str.length() > 5 && aFa1tSDK.getRevenue().copydefault().getCurrencyIso4217Code(monetizationNetwork)) {
            int i10 = AFLogger + 33;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                AFj1cSDK.getMonetizationNetwork(aFa1tSDK.getRevenue().getMonetizationNetwork(), new Runnable() { // from class: com.appsflyer.internal.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f17105a.getMediationNetwork(monetizationNetwork);
                    }
                }, 5L, TimeUnit.MILLISECONDS);
                throw null;
            }
            AFj1cSDK.getMonetizationNetwork(aFa1tSDK.getRevenue().getMonetizationNetwork(), new Runnable() { // from class: com.appsflyer.internal.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17105a.getMediationNetwork(monetizationNetwork);
                }
            }, 5L, TimeUnit.MILLISECONDS);
            AFLogger = (registerClient + 95) % 128;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void copy() {
        getRevenue(new AFh1pSDK());
        int i10 = AFLogger + 67;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object copydefault(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        AFLogger = (registerClient + 67) % 128;
        if (!(context instanceof Activity)) {
            return null;
        }
        AFh1oSDK aFh1oSDK = new AFh1oSDK((Activity) context, aFa1tSDK.getRevenue().mo18847w());
        int i10 = AFLogger + 73;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            return aFh1oSDK;
        }
        throw null;
    }

    /* JADX INFO: renamed from: d_ */
    public static SharedPreferences m18827d_(Context context) {
        return (SharedPreferences) getMonetizationNetwork(new Object[]{context}, 1469250199, -1469250196, (int) System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0037  */
    /* JADX INFO: renamed from: e_ */
    public /* synthetic */ void m18829e_(Context context, Intent intent) {
        Uri data;
        getMonetizationNetwork(context);
        AFa1oSDK aFa1oSDKMo18845i = getRevenue().mo18845i();
        AFc1jSDK mediationNetwork = getRevenue().getMediationNetwork();
        boolean z10 = true;
        if (intent != null) {
            registerClient = (AFLogger + 1) % 128;
            if ("android.intent.action.VIEW".equals(intent.getAction())) {
                data = intent.getData();
                registerClient = (AFLogger + 67) % 128;
            } else {
                data = null;
            }
        } else {
            data = null;
        }
        if (data == null || data.toString().isEmpty()) {
            z10 = false;
        } else {
            registerClient = (AFLogger + 23) % 128;
        }
        if (!mediationNetwork.getRevenue("ddl_sent") || z10) {
            aFa1oSDKMo18845i.m18818f_(AFa1jSDK.getMediationNetwork(aFa1oSDKMo18845i.component4.afErrorLog()), intent, context);
            int i10 = registerClient + 99;
            AFLogger = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 16 / 0;
                return;
            }
            return;
        }
        int i12 = registerClient + 9;
        AFLogger = i12 % 128;
        if (i12 % 2 == 0) {
            aFa1oSDKMo18845i.AFAdRevenueData("No direct deep link", null);
        } else {
            aFa1oSDKMo18845i.AFAdRevenueData("No direct deep link", null);
            int i13 = 68 / 0;
        }
    }

    private static /* synthetic */ Object equals(Object[] objArr) {
        Boolean bool = (Boolean) objArr[1];
        boolean zBooleanValue = bool.booleanValue();
        registerClient = (AFLogger + 113) % 128;
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(zBooleanValue)), true);
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, bool}, 1660171217, -1660171210, (int) System.currentTimeMillis());
        int i10 = registerClient + 65;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 88 / 0;
        }
        return null;
    }

    private static void getCurrencyIso4217Code(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        while (true) {
            if (!itKeys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(itKeys.next()));
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    arrayList.add(Long.valueOf(jSONArray.getLong(i10)));
                }
            } catch (JSONException e10) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e10);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> itKeys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (true) {
                if (!itKeys2.hasNext()) {
                    break loop2;
                }
                int i11 = AFLogger + 27;
                registerClient = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
                if (str != null) {
                    break loop2;
                }
                String next = itKeys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    AFLogger = (registerClient + 89) % 128;
                    int i12 = 0;
                    while (i12 < jSONArray2.length()) {
                        if (jSONArray2.getLong(i12) == ((Long) arrayList.get(0)).longValue() || jSONArray2.getLong(i12) == ((Long) arrayList.get(1)).longValue()) {
                            break;
                        }
                        AFLogger = (registerClient + 105) % 128;
                        if (jSONArray2.getLong(i12) == ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                            break;
                        }
                        i12++;
                        str = next;
                    }
                } catch (JSONException e11) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e11);
                }
            }
        }
        if (str != null) {
            jSONObject.remove(str);
        }
        AFLogger = (registerClient + 37) % 128;
    }

    public static AFa1tSDK getMediationNetwork() {
        int i10 = AFLogger + 115;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            return areAllFieldsValid;
        }
        throw null;
    }

    public static /* synthetic */ Object getMonetizationNetwork(Object[] objArr, int i10, int i11, int i12) {
        int i13 = ~i10;
        int i14 = ~(i13 | i11);
        int i15 = ~i11;
        int i16 = (i10 * 615) + (i11 * (-613)) + ((i12 | i14 | (~(i15 | i10))) * 614);
        int i17 = ~i12;
        switch (i16 + ((i14 | (~(i13 | i17)) | (~(i17 | i11))) * (-1228)) + (((~(i10 | i17 | i11)) | (~(i13 | i15 | i17))) * 614)) {
            case 1:
                return getMonetizationNetwork(objArr);
            case 2:
                AFc1jSDK aFc1jSDK = (AFc1jSDK) objArr[0];
                String str = (String) objArr[1];
                boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                int currencyIso4217Code = aFc1jSDK.getCurrencyIso4217Code(str, 0);
                if (zBooleanValue) {
                    int i18 = AFLogger + 21;
                    registerClient = i18 % 128;
                    currencyIso4217Code = i18 % 2 == 0 ? currencyIso4217Code + 81 : currencyIso4217Code + 1;
                    aFc1jSDK.AFAdRevenueData(str, currencyIso4217Code);
                    registerClient = (AFLogger + 9) % 128;
                }
                return Integer.valueOf(currencyIso4217Code);
            case 3:
                return getMediationNetwork(objArr);
            case 4:
                AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
                AFPurchaseDetails aFPurchaseDetails = (AFPurchaseDetails) objArr[1];
                Map map = (Map) objArr[2];
                AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback = (AppsFlyerInAppPurchaseValidationCallback) objArr[3];
                AFe1qSDK aFe1qSDKEquals = aFa1tSDK.copydefault.equals();
                aFe1qSDKEquals.getMonetizationNetwork.execute(aFe1qSDKEquals.new RunnableC42211(new AFe1dSDK(aFa1tSDK.copydefault, AppsFlyerProperties.getInstance(), aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback)));
                AFLogger = (registerClient + 69) % 128;
                return null;
            case 5:
                return getRevenue(objArr);
            case 6:
                return AFAdRevenueData(objArr);
            case 7:
                return getCurrencyIso4217Code(objArr);
            case 8:
                return component4(objArr);
            case 9:
                return component1(objArr);
            case 10:
                return areAllFieldsValid(objArr);
            case 11:
                AFa1tSDK aFa1tSDK2 = (AFa1tSDK) objArr[0];
                String str2 = (String) objArr[1];
                int i19 = registerClient + 51;
                AFLogger = i19 % 128;
                if (i19 % 2 != 0) {
                    AFd1lSDK aFd1lSDKCopy = aFa1tSDK2.getRevenue().copy();
                    String[] strArr = new String[0];
                    strArr[0] = str2;
                    aFd1lSDKCopy.getMediationNetwork("setAndroidIdData", strArr);
                } else {
                    aFa1tSDK2.getRevenue().copy().getMediationNetwork("setAndroidIdData", str2);
                }
                aFa1tSDK2.getRevenue().mo18844e().getCurrencyIso4217Code = str2;
                return null;
            case 12:
                String str3 = (String) objArr[0];
                int i20 = AFLogger + 3;
                registerClient = i20 % 128;
                int i21 = i20 % 2;
                return Boolean.valueOf(AppsFlyerProperties.getInstance().getBoolean(str3, false));
            case 13:
                AFa1tSDK aFa1tSDK3 = (AFa1tSDK) objArr[0];
                AppsFlyerConversionListener appsFlyerConversionListener = (AppsFlyerConversionListener) objArr[2];
                int i22 = AFLogger + 53;
                registerClient = i22 % 128;
                if (i22 % 2 == 0) {
                    aFa1tSDK3.getRevenue().copy().getMediationNetwork("registerConversionListener", new String[1]);
                } else {
                    aFa1tSDK3.getRevenue().copy().getMediationNetwork("registerConversionListener", new String[0]);
                }
                aFa1tSDK3.getMonetizationNetwork(appsFlyerConversionListener);
                registerClient = (AFLogger + 23) % 128;
                return null;
            case 14:
                AFa1tSDK aFa1tSDK4 = (AFa1tSDK) objArr[0];
                Context context = (Context) objArr[1];
                Map<String, Object> map2 = (Map) objArr[2];
                PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback = (PurchaseHandler.PurchaseValidationCallback) objArr[3];
                registerClient = (AFLogger + 63) % 128;
                aFa1tSDK4.getMonetizationNetwork(context);
                PurchaseHandler purchaseHandlerComponent1 = aFa1tSDK4.getRevenue().component1();
                if (purchaseHandlerComponent1.getRevenue(map2, purchaseValidationCallback, "purchases")) {
                    AFe1eSDK aFe1eSDK = new AFe1eSDK(map2, purchaseValidationCallback, purchaseHandlerComponent1.getCurrencyIso4217Code);
                    AFe1qSDK aFe1qSDK = purchaseHandlerComponent1.AFAdRevenueData;
                    aFe1qSDK.getMonetizationNetwork.execute(aFe1qSDK.new RunnableC42211(aFe1eSDK));
                }
                AFLogger = (registerClient + 79) % 128;
                return null;
            case 15:
                return component3(objArr);
            case 16:
                return component2(objArr);
            case 17:
                return equals(objArr);
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                return copy(objArr);
            case 19:
                return hashCode(objArr);
            case 20:
                return toString(objArr);
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                return copydefault(objArr);
            case 22:
                return registerClient(objArr);
            case ConnectionResult.API_DISABLED /* 23 */:
                return AFInAppEventType(objArr);
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                return AFInAppEventParameterName(objArr);
            default:
                AFa1tSDK aFa1tSDK5 = (AFa1tSDK) objArr[0];
                Context context2 = (Context) objArr[1];
                AFLogger = (registerClient + 73) % 128;
                aFa1tSDK5.getMonetizationNetwork(context2);
                String currencyIso4217Code2 = aFa1tSDK5.getRevenue().AFAdRevenueData().getCurrencyIso4217Code(context2);
                AFLogger = (registerClient + 81) % 128;
                return currencyIso4217Code2;
        }
    }

    private static /* synthetic */ Object hashCode(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        registerClient = (AFLogger + 101) % 128;
        if (aFa1tSDK.getRevenue().afVerboseLog().getCurrencyIso4217Code()) {
            aFa1tSDK.getRevenue().afVerboseLog().getMonetizationNetwork();
            AFLogger = (registerClient + 111) % 128;
        }
        AFi1xSDK aFi1xSDKMo18843d = aFa1tSDK.getRevenue().mo18843d();
        aFi1xSDKMo18843d.getRevenue = Build.VERSION.SDK_INT >= 31 ? new AFi1tSDK(aFi1xSDKMo18843d.getCurrencyIso4217Code) : new AFi1qSDK(aFi1xSDKMo18843d.getCurrencyIso4217Code);
        aFa1tSDK.getRevenue().AFInAppEventParameterName().AFAdRevenueData(aFa1tSDK.getRevenue().AFAdRevenueData());
        AFh1uSDK aFh1uSDKComponent2 = aFa1tSDK.getRevenue().component2();
        aFh1uSDKComponent2.component3 = System.currentTimeMillis();
        int currencyIso4217Code = aFh1uSDKComponent2.getMediationNetwork.getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0);
        if (currencyIso4217Code == 1 && aFh1uSDKComponent2.AFAdRevenueData.getMonetizationNetwork("first_launch")) {
            aFh1uSDKComponent2.getCurrencyIso4217Code.putAll(aFh1uSDKComponent2.AFAdRevenueData("first_launch"));
        }
        if (currencyIso4217Code > 0) {
            registerClient = (AFLogger + 75) % 128;
            if (aFh1uSDKComponent2.AFAdRevenueData.getMonetizationNetwork("gcd")) {
                aFh1uSDKComponent2.getRevenue.putAll(aFh1uSDKComponent2.AFAdRevenueData("gcd"));
            }
        }
        aFh1uSDKComponent2.equals = aFh1uSDKComponent2.AFAdRevenueData.getMediationNetwork("prev_session_dur", 0L);
        aFa1tSDK.getRevenue().component3().AFAdRevenueData(aFa1tSDK.getMonetizationNetwork());
        aFa1tSDK.areAllFieldsValid();
        aFa1tSDK.getRevenue().AFKeystoreWrapper().getCurrencyIso4217Code();
        int i10 = AFLogger + 105;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 26 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object registerClient(Object[] objArr) {
        registerClient = (AFLogger + 115) % 128;
        AFLogger.INSTANCE.m18875w(AFg1cSDK.SDK_LIFECYCLE, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
        int i10 = registerClient + 5;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object toString(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Map map = (Map) objArr[1];
        AFLogger = (registerClient + 3) % 128;
        if (map != null) {
            aFa1tSDK.getRevenue().copy().getMediationNetwork("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
        }
        int i10 = AFLogger + 97;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        List<String> listAsList = Arrays.asList(strArr);
        List<List<String>> list = getRevenue().mo18845i().getMediationNetwork;
        if (!list.contains(listAsList)) {
            int i10 = AFLogger + 39;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                list.add(listAsList);
                throw null;
            }
            list.add(listAsList);
        }
        registerClient = (AFLogger + 23) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z10) {
        int i10 = registerClient + 93;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            AFd1lSDK aFd1lSDKCopy = getRevenue().copy();
            String[] strArr = new String[1];
            strArr[1] = String.valueOf(z10);
            aFd1lSDKCopy.getMediationNetwork("anonymizeUser", strArr);
        } else {
            getRevenue().copy().getMediationNetwork("anonymizeUser", String.valueOf(z10));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z10);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        registerClient = (AFLogger + 27) % 128;
        AFa1oSDK aFa1oSDKMo18845i = getRevenue().mo18845i();
        aFa1oSDKMo18845i.getMonetizationNetwork = str;
        aFa1oSDKMo18845i.getCurrencyIso4217Code = map;
        registerClient = (AFLogger + 107) % 128;
    }

    /* JADX INFO: renamed from: b_ */
    public final void m18833b_(Context context, Intent intent) {
        AFj1nSDK aFj1nSDK = new AFj1nSDK(intent);
        if (aFj1nSDK.getMediationNetwork("appsflyer_preinstall") != null) {
            int i10 = AFLogger + 9;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                getMediationNetwork(aFj1nSDK.getMediationNetwork("appsflyer_preinstall"));
                throw null;
            }
            getMediationNetwork(aFj1nSDK.getMediationNetwork("appsflyer_preinstall"));
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String mediationNetwork = aFj1nSDK.getMediationNetwork("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(mediationNetwork)));
        if (mediationNetwork != null) {
            registerClient = (AFLogger + 75) % 128;
            getMediationNetwork(context).getMediationNetwork("referrer", mediationNetwork);
            AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
            appsFlyerProperties.set("AF_REFERRER", mediationNetwork);
            appsFlyerProperties.getRevenue = mediationNetwork;
            if (AppsFlyerProperties.getInstance().getCurrencyIso4217Code()) {
                AFLogger = (registerClient + 69) % 128;
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                getCurrencyIso4217Code(context, AFh1xSDK.onReceive);
                getMonetizationNetwork(new Object[]{this, mediationNetwork}, -1378401160, 1378401168, System.identityHashCode(this));
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void disableAppSetId() {
        int i10 = AFLogger + 73;
        registerClient = i10 % 128;
        int i11 = i10 % 2;
        getRevenue().mo18844e().component1 = true;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z10) {
        AFLogger = (registerClient + 41) % 128;
        getRevenue().unregisterClient().getMonetizationNetwork(z10);
        int i10 = AFLogger + 63;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableTCFDataCollection(boolean z10) {
        int i10 = AFLogger + 69;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            getMediationNetwork(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z10));
        } else {
            getMediationNetwork(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION, Boolean.toString(z10));
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAppsFlyerUID(Context context) {
        int i10 = AFLogger + 15;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            getRevenue().copy().getMediationNetwork("getAppsFlyerUID", new String[1]);
            if (context == null) {
                return null;
            }
        } else {
            getRevenue().copy().getMediationNetwork("getAppsFlyerUID", new String[0]);
            if (context == null) {
                return null;
            }
        }
        getMonetizationNetwork(context);
        String currencyIso4217Code = AFb1iSDK.getCurrencyIso4217Code(getRevenue().AFAdRevenueData().getCurrencyIso4217Code);
        registerClient = (AFLogger + 7) % 128;
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        return (String) getMonetizationNetwork(new Object[]{this, context}, 1233339105, -1233339105, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        int i10 = registerClient + 75;
        AFLogger = i10 % 128;
        int i11 = i10 % 2;
        AFe1vSDK aFe1vSDKAFInAppEventType = getRevenue().AFInAppEventType();
        if (i11 != 0) {
            aFe1vSDKAFInAppEventType.getCurrencyIso4217Code();
            throw null;
        }
        String currencyIso4217Code = aFe1vSDKAFInAppEventType.getCurrencyIso4217Code();
        int i12 = AFLogger + 55;
        registerClient = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 3 / 0;
        }
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        return (String) getMonetizationNetwork(new Object[]{this}, 595451129, -595451120, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string != null) {
            int i10 = (registerClient + 109) % 128;
            AFLogger = i10;
            registerClient = (i10 + 13) % 128;
            return string;
        }
        String strAFAdRevenueData = AFAdRevenueData(context, "AF_STORE");
        if (strAFAdRevenueData != null) {
            return strAFAdRevenueData;
        }
        AFLogger.afInfoLog("No out-of-store value set");
        return null;
    }

    public final AFd1zSDK getRevenue() {
        int i10 = (registerClient + 47) % 128;
        AFLogger = i10;
        AFc1cSDK aFc1cSDK = this.copydefault;
        int i11 = i10 + 97;
        registerClient = i11 % 128;
        if (i11 % 2 != 0) {
            return aFc1cSDK;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        registerClient = (AFLogger + 95) % 128;
        getRevenue().copy().getMediationNetwork("getSdkVersion", new String[0]);
        String strAreAllFieldsValid = AFc1kSDK.areAllFieldsValid();
        int i10 = AFLogger + 53;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            return strAreAllFieldsValid;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final AppsFlyerLib init(String str, AppsFlyerConversionListener appsFlyerConversionListener, Context context) {
        String str2;
        if (this.toString) {
            registerClient = (AFLogger + 71) % 128;
            return this;
        }
        this.toString = true;
        getRevenue().AFInAppEventParameterName().getRevenue(str);
        if (context != null) {
            registerClient = (AFLogger + 27) % 128;
            getMonetizationNetwork(context);
            Application applicationM18902O_ = AFj1pSDK.m18902O_(context);
            if (applicationM18902O_ == null) {
                return this;
            }
            registerClient = (AFLogger + 47) % 128;
            this.component3 = applicationM18902O_;
            getRevenue().getCurrencyIso4217Code().execute(new Runnable() { // from class: com.appsflyer.internal.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17102a.equals();
                }
            });
            AFe1qSDK aFe1qSDKEquals = getRevenue().equals();
            aFe1qSDKEquals.getMediationNetwork.add(new AFa1ySDK());
            AFe1qSDK aFe1qSDKEquals2 = getRevenue().equals();
            aFe1qSDKEquals2.getMonetizationNetwork.execute(aFe1qSDKEquals2.new RunnableC42211(new AFe1jSDK(getRevenue())));
            getRevenue().afLogForce().getMonetizationNetwork(new AFd1xSDK.AFa1tSDK() { // from class: com.appsflyer.internal.d
                @Override // com.appsflyer.internal.AFd1xSDK.AFa1tSDK
                public final void onConfigurationChanged(boolean z10) {
                    this.f17103a.getCurrencyIso4217Code(z10);
                }
            });
            AFj1rSDK aFj1rSDKCopydefault = getRevenue().copydefault();
            Runnable runnable = new Runnable() { // from class: com.appsflyer.internal.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17104a.copy();
                }
            };
            AFi1aSDK aFi1aSDKAFAdRevenueData = aFj1rSDKCopydefault.AFAdRevenueData(runnable);
            Runnable currencyIso4217Code = aFj1rSDKCopydefault.getCurrencyIso4217Code(aFi1aSDKAFAdRevenueData, runnable);
            aFj1rSDKCopydefault.AFAdRevenueData.add(aFi1aSDKAFAdRevenueData);
            aFj1rSDKCopydefault.AFAdRevenueData.add(new AFj1uSDK(aFj1rSDKCopydefault.getCurrencyIso4217Code.AFAdRevenueData(), currencyIso4217Code));
            aFj1rSDKCopydefault.AFAdRevenueData.add(new AFi1eSDK(currencyIso4217Code, aFj1rSDKCopydefault.getCurrencyIso4217Code, new AFi1dSDK()));
            aFj1rSDKCopydefault.AFAdRevenueData.add(new AFj1sSDK(currencyIso4217Code, aFj1rSDKCopydefault.getCurrencyIso4217Code));
            aFj1rSDKCopydefault.AFAdRevenueData.add(new AFj1qSDK(aFj1rSDKCopydefault.getCurrencyIso4217Code.getCurrencyIso4217Code(), aFj1rSDKCopydefault.getCurrencyIso4217Code.AFAdRevenueData(), currencyIso4217Code));
            aFj1rSDKCopydefault.getRevenue(currencyIso4217Code);
            int i10 = 0;
            AFj1zSDK[] aFj1zSDKArr = (AFj1zSDK[]) aFj1rSDKCopydefault.AFAdRevenueData.toArray(new AFj1zSDK[0]);
            int length = aFj1zSDKArr.length;
            while (i10 < length) {
                int i11 = registerClient + 61;
                AFLogger = i11 % 128;
                if (i11 % 2 != 0) {
                    aFj1zSDKArr[i10].getMonetizationNetwork(aFj1rSDKCopydefault.getCurrencyIso4217Code.registerClient().getCurrencyIso4217Code);
                    i10 += 63;
                } else {
                    aFj1zSDKArr[i10].getMonetizationNetwork(aFj1rSDKCopydefault.getCurrencyIso4217Code.registerClient().getCurrencyIso4217Code);
                    i10++;
                }
            }
            if (!aFj1rSDKCopydefault.getCurrencyIso4217Code()) {
                aFj1rSDKCopydefault.getMediationNetwork(aFj1rSDKCopydefault.getCurrencyIso4217Code.registerClient().getCurrencyIso4217Code, currencyIso4217Code, aFj1rSDKCopydefault.getCurrencyIso4217Code);
            }
        } else {
            AFLogger.INSTANCE.m18875w(AFg1cSDK.REFERRER, "context is null, Google Install Referrer will be not initialized");
        }
        AFd1lSDK aFd1lSDKCopy = getRevenue().copy();
        if (appsFlyerConversionListener == null) {
            registerClient = (AFLogger + 95) % 128;
            str2 = "null";
        } else {
            str2 = "conversionDataListener";
        }
        aFd1lSDKCopy.getMediationNetwork("init", str, str2);
        AFLogger.INSTANCE.force(AFg1cSDK.GENERAL, String.format("Initializing AppsFlyer SDK: (v%s.%s)", "6.18.0", getMonetizationNetwork));
        this.getCurrencyIso4217Code = appsFlyerConversionListener;
        return this;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final boolean isPreInstalledApp(Context context) {
        int i10 = AFLogger + 11;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            getMonetizationNetwork(context);
            getRevenue().AFAdRevenueData().getMonetizationNetwork(context);
            throw null;
        }
        getMonetizationNetwork(context);
        boolean monetizationNetwork = getRevenue().AFAdRevenueData().getMonetizationNetwork(context);
        int i11 = AFLogger + 51;
        registerClient = i11 % 128;
        if (i11 % 2 != 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        int i10 = registerClient + 99;
        AFLogger = i10 % 128;
        int i11 = i10 % 2;
        boolean revenue = getRevenue().AFInAppEventParameterName().getRevenue();
        if (i11 != 0) {
            int i12 = 48 / 0;
        }
        int i13 = registerClient + 83;
        AFLogger = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 98 / 0;
        }
        return revenue;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logAdRevenue(AFAdRevenueData aFAdRevenueData, Map<String, Object> map) {
        if (!this.toString) {
            AFAdRevenueData("logAdRevenue");
            int i10 = registerClient + 1;
            AFLogger = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (!aFAdRevenueData.areAllFieldsValid()) {
            AFLogger = (registerClient + 57) % 128;
            AFLogger.INSTANCE.m18875w(AFg1cSDK.AD_REVENUE, "Invalid ad revenue parameters provided");
        } else if (getRevenue().AFInAppEventParameterName().getRevenue()) {
            AFLogger.INSTANCE.m18875w(AFg1cSDK.AD_REVENUE, "SDK is stopped");
        } else if (AFk1zSDK.getMediationNetwork(getRevenue().AFInAppEventParameterName().getMonetizationNetwork())) {
            getMonetizationNetwork(new Object[0], -1617966880, 1617966902, (int) System.currentTimeMillis());
        } else {
            getCurrencyIso4217Code(new AFh1qSDK(aFAdRevenueData, map));
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        AFLogger = (registerClient + 57) % 128;
        logEvent(context, str, map, null);
        registerClient = (AFLogger + 103) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d10, double d11) {
        getRevenue().copy().getMediationNetwork("logLocation", String.valueOf(d10), String.valueOf(d11));
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d11));
        map.put(AFInAppEventParameterName.LATITUDE, Double.toString(d10));
        getMediationNetwork(context, AFInAppEventType.LOCATION_COORDINATES, map);
        AFLogger = (registerClient + 43) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        registerClient = (AFLogger + 113) % 128;
        getRevenue().copy().getMediationNetwork("logSession", new String[0]);
        getRevenue().copy().getMonetizationNetwork();
        getCurrencyIso4217Code(context, AFh1xSDK.logSession);
        getMediationNetwork(context, null, null);
        AFLogger = (registerClient + 39) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        AFLogger = (registerClient + 103) % 128;
        getRevenue().afInfoLog().getMediationNetwork();
        int i10 = registerClient + 19;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(Context context, URI uri) {
        AFLogger = (registerClient + 77) % 128;
        if (uri == null || uri.toString().isEmpty()) {
            AFa1oSDK aFa1oSDKMo18845i = getRevenue().mo18845i();
            StringBuilder sb2 = new StringBuilder("Link is \"");
            sb2.append(uri);
            sb2.append("\"");
            aFa1oSDKMo18845i.AFAdRevenueData(sb2.toString(), DeepLinkResult.Error.NETWORK);
            AFLogger = (registerClient + 87) % 128;
            return;
        }
        if (context != null) {
            getMonetizationNetwork(context);
            getRevenue().mo18845i().m18819g_(AFa1jSDK.getMediationNetwork(getRevenue().afErrorLog()), Uri.parse(uri.toString()));
            return;
        }
        AFa1oSDK aFa1oSDKMo18845i2 = getRevenue().mo18845i();
        StringBuilder sb3 = new StringBuilder("Context is \"");
        sb3.append(context);
        sb3.append("\"");
        aFa1oSDKMo18845i2.AFAdRevenueData(sb3.toString(), DeepLinkResult.Error.NETWORK);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(final Intent intent, Context context) {
        if (intent == null) {
            getRevenue().mo18845i().AFAdRevenueData("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            AFLogger = (registerClient + 73) % 128;
        } else {
            if (context == null) {
                getRevenue().mo18845i().AFAdRevenueData("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
                return;
            }
            final Context applicationContext = context.getApplicationContext();
            getMonetizationNetwork(applicationContext);
            getRevenue().getCurrencyIso4217Code().execute(new Runnable() { // from class: com.appsflyer.internal.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17107a.m18829e_(applicationContext, intent);
                }
            });
            int i10 = registerClient + 115;
            AFLogger = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        getMonetizationNetwork(new Object[]{this, context, appsFlyerConversionListener}, 584622117, -584622104, System.identityHashCode(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0043, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        com.appsflyer.internal.AFa1tSDK.getMediationNetwork = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0021, code lost:
    
        if (r5 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r5 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        com.appsflyer.internal.AFa1tSDK.registerClient = (com.appsflyer.internal.AFa1tSDK.AFLogger + 99) % 128;
        com.appsflyer.AFLogger.afDebugLog("registerValidatorListener null listener");
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void registerValidatorListener(Context context, AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener) {
        int i10 = registerClient + 7;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            getRevenue().copy().getMediationNetwork("registerValidatorListener", new String[0]);
            AFLogger.afDebugLog("registerValidatorListener called");
        } else {
            getRevenue().copy().getMediationNetwork("registerValidatorListener", new String[0]);
            AFLogger.afDebugLog("registerValidatorListener called");
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        getMonetizationNetwork(new Object[]{this, context, map, purchaseValidationCallback}, 1377152571, -1377152557, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        AFLogger = (registerClient + 17) % 128;
        getMonetizationNetwork(context);
        PurchaseHandler purchaseHandlerComponent1 = getRevenue().component1();
        if (purchaseHandlerComponent1.getRevenue(map, purchaseValidationCallback, "subscriptions")) {
            AFe1oSDK aFe1oSDK = new AFe1oSDK(map, purchaseValidationCallback, purchaseHandlerComponent1.getCurrencyIso4217Code);
            AFe1qSDK aFe1qSDK = purchaseHandlerComponent1.AFAdRevenueData;
            aFe1qSDK.getMonetizationNetwork.execute(aFe1qSDK.new RunnableC42211(aFe1oSDK));
        }
        registerClient = (AFLogger + 45) % 128;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0175  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPushNotificationData(Activity activity) {
        long j10;
        long jLongValue;
        registerClient = (AFLogger + 39) % 128;
        if (activity != null && activity.getIntent() != null) {
            AFd1lSDK aFd1lSDKCopy = getRevenue().copy();
            String localClassName = activity.getLocalClassName();
            StringBuilder sb2 = new StringBuilder("activity_intent_");
            sb2.append(activity.getIntent().toString());
            aFd1lSDKCopy.getMediationNetwork("sendPushNotificationData", localClassName, sb2.toString());
        } else if (activity != null) {
            getRevenue().copy().getMediationNetwork("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
        } else {
            getRevenue().copy().getMediationNetwork("sendPushNotificationData", "activity_null");
        }
        AFc1gSDK aFc1gSDKMo18844e = getRevenue().mo18844e();
        String strAFAdRevenueData = AFAdRevenueData(activity);
        aFc1gSDKMo18844e.getRevenue = strAFAdRevenueData;
        if (strAFAdRevenueData != null) {
            AFLogger = (registerClient + 43) % 128;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.hashCode == null) {
                AFLogger.afInfoLog("pushes: initializing pushes history..");
                this.hashCode = new ConcurrentHashMap();
                jLongValue = jCurrentTimeMillis;
                j10 = jLongValue;
            } else {
                try {
                    long j11 = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                    jLongValue = jCurrentTimeMillis;
                    for (Long l10 : this.hashCode.keySet()) {
                        try {
                            JSONObject jSONObject = new JSONObject(aFc1gSDKMo18844e.getRevenue);
                            JSONObject jSONObject2 = new JSONObject(this.hashCode.get(l10));
                            j10 = jCurrentTimeMillis;
                            try {
                                if (jSONObject.opt("pid").equals(jSONObject2.opt("pid")) && jSONObject.opt("c").equals(jSONObject2.opt("c"))) {
                                    StringBuilder sb3 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                    sb3.append(jSONObject2);
                                    sb3.append(", new: ");
                                    sb3.append(jSONObject);
                                    sb3.append(")");
                                    AFLogger.afInfoLog(sb3.toString());
                                    aFc1gSDKMo18844e.getRevenue = null;
                                    return;
                                }
                                if (j10 - l10.longValue() > j11) {
                                    AFLogger = (registerClient + 125) % 128;
                                    this.hashCode.remove(l10);
                                }
                                if (l10.longValue() <= jLongValue) {
                                    jLongValue = l10.longValue();
                                }
                                jCurrentTimeMillis = j10;
                            } catch (Throwable th) {
                                th = th;
                                StringBuilder sb4 = new StringBuilder("Error while handling push notification measurement: ");
                                sb4.append(th.getClass().getSimpleName());
                                AFLogger.afErrorLog(sb4.toString(), th);
                                if (this.hashCode.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                                    StringBuilder sb5 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                                    sb5.append(jLongValue);
                                    sb5.append(")");
                                    AFLogger.afInfoLog(sb5.toString());
                                    this.hashCode.remove(Long.valueOf(jLongValue));
                                    AFLogger = (registerClient + 113) % 128;
                                }
                                this.hashCode.put(Long.valueOf(j10), aFc1gSDKMo18844e.getRevenue);
                                start(activity);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j10 = jCurrentTimeMillis;
                        }
                    }
                    j10 = jCurrentTimeMillis;
                } catch (Throwable th3) {
                    th = th3;
                    j10 = jCurrentTimeMillis;
                    jLongValue = j10;
                }
            }
            if (this.hashCode.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                StringBuilder sb6 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                sb6.append(jLongValue);
                sb6.append(")");
                AFLogger.afInfoLog(sb6.toString());
                this.hashCode.remove(Long.valueOf(jLongValue));
                AFLogger = (registerClient + 113) % 128;
            }
            this.hashCode.put(Long.valueOf(j10), aFc1gSDKMo18844e.getRevenue);
            start(activity);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        getMonetizationNetwork(new Object[]{this, map}, -123240693, 123240713, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        getMonetizationNetwork(new Object[]{this, str}, 2094756740, -2094756729, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        AFLogger = (registerClient + 111) % 128;
        getRevenue().copy().getMediationNetwork("setAppId", str);
        getMediationNetwork(AppsFlyerProperties.APP_ID, str);
        int i10 = registerClient + 37;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0084  */
    /* JADX WARN: Code duplicated, block: B:9:0x004b  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppInviteOneLink(String str) {
        int i10;
        int i11 = registerClient + 91;
        AFLogger = i11 % 128;
        if (i11 % 2 != 0) {
            getRevenue().copy().getMediationNetwork("setAppInviteOneLink", str);
            AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
            if (str != null) {
                if (!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
                }
            }
            getMediationNetwork(AppsFlyerProperties.ONELINK_ID, str);
            i10 = AFLogger + 7;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }
        getRevenue().copy().getMediationNetwork("setAppInviteOneLink", str);
        AFLogger.afInfoLog("setAppInviteOneLink = ".concat(String.valueOf(str)));
        if (str != null) {
            if (!str.equals(AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_ID))) {
            }
        }
        getMediationNetwork(AppsFlyerProperties.ONELINK_ID, str);
        i10 = AFLogger + 7;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_DOMAIN);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_VERSION);
        AppsFlyerProperties.getInstance().remove(AppsFlyerProperties.ONELINK_SCHEME);
        getMediationNetwork(AppsFlyerProperties.ONELINK_ID, str);
        i10 = AFLogger + 7;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z10) {
        registerClient = (AFLogger + 77) % 128;
        getRevenue().copy().getMediationNetwork("setCollectAndroidID", String.valueOf(z10));
        getMediationNetwork(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z10));
        getMediationNetwork(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z10));
        int i10 = registerClient + 47;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 16 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z10) {
        AFLogger = (registerClient + 85) % 128;
        getRevenue().copy().getMediationNetwork("setCollectIMEI", String.valueOf(z10));
        getMediationNetwork(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z10));
        getMediationNetwork(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z10));
        registerClient = (AFLogger + 115) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z10) {
        AFLogger = (registerClient + 17) % 128;
        getRevenue().copy().getMediationNetwork("setCollectOaid", String.valueOf(z10));
        getMediationNetwork(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z10));
        int i10 = AFLogger + 83;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 70 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setConsentData(AppsFlyerConsent appsFlyerConsent) {
        AFLogger = (registerClient + 107) % 128;
        Objects.requireNonNull(appsFlyerConsent);
        getRevenue().mo18844e().areAllFieldsValid = appsFlyerConsent;
        registerClient = (AFLogger + 117) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        getMonetizationNetwork(new Object[]{this, str}, -1615724461, 1615724462, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, Context context) {
        if (context != null) {
            int i10 = AFLogger + 17;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                getCurrencyIso4217Code();
                throw null;
            }
            if (!getCurrencyIso4217Code()) {
                setCustomerUserId(str);
                AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
                registerClient = (AFLogger + 113) % 128;
                return;
            }
            setCustomerUserId(str);
            StringBuilder sb2 = new StringBuilder("CustomerUserId set: ");
            sb2.append(str);
            sb2.append(" - Initializing AppsFlyer Tacking");
            AFLogger.afInfoLog(sb2.toString(), true);
            String referrer = AppsFlyerProperties.getInstance().getReferrer(getRevenue().getMediationNetwork());
            getCurrencyIso4217Code(context, AFh1xSDK.setCustomerIdAndLogSession);
            getRevenue().AFInAppEventParameterName().getMonetizationNetwork();
            if (referrer == null) {
                int i11 = registerClient + 57;
                AFLogger = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
                referrer = "";
            }
            if (context instanceof Activity) {
                registerClient = (AFLogger + 31) % 128;
                ((Activity) context).getIntent();
            }
            getCurrencyIso4217Code(context, referrer);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        registerClient = (AFLogger + 101) % 128;
        getRevenue().copy().getMediationNetwork("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        getMediationNetwork(AppsFlyerProperties.APP_USER_ID, str);
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, Boolean.FALSE}, 1660171217, -1660171210, (int) System.currentTimeMillis());
        int i10 = registerClient + 35;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 50 / 0;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z10) {
        registerClient = (AFLogger + 7) % 128;
        setLogLevel(z10 ? AFLogger.LogLevel.DEBUG : AFLogger.LogLevel.NONE);
        int i10 = AFLogger + 123;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 45 / 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z10) {
        boolean z11;
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z10)));
        if (z10) {
            z11 = false;
        } else {
            int i10 = registerClient + 81;
            AFLogger = i10 % 128;
            if (i10 % 2 != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        AFb1jSDK.getRevenue = Boolean.valueOf(z11);
        AFd1zSDK revenue = getRevenue();
        revenue.mo18844e().component4 = z10;
        if (!z10) {
            AFe1qSDK aFe1qSDKEquals = revenue.equals();
            aFe1qSDKEquals.getMonetizationNetwork.execute(aFe1qSDKEquals.new RunnableC42211(new AFe1jSDK(getRevenue())));
            return;
        }
        int i11 = registerClient + 29;
        AFLogger = i11 % 128;
        if (i11 % 2 != 0) {
            revenue.mo18844e().component2 = null;
            int i12 = 11 / 0;
        } else {
            revenue.mo18844e().component2 = null;
        }
        int i13 = AFLogger + 15;
        registerClient = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z10) {
        AFLogger = (registerClient + 65) % 128;
        AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z10)));
        getMonetizationNetwork(new Object[]{AppsFlyerProperties.DISABLE_NETWORK_DATA, Boolean.valueOf(z10)}, 1660171217, -1660171210, (int) System.currentTimeMillis());
        int i10 = AFLogger + 65;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        int i10 = registerClient + 115;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            getRevenue().copy().getMediationNetwork("setExtension", str);
        } else {
            getRevenue().copy().getMediationNetwork("setExtension", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, String str2) {
        String strTrim;
        registerClient = (AFLogger + 91) % 128;
        if (AFk1zSDK.getRevenue(str2)) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        if (str != null) {
            strTrim = str.trim();
        } else {
            AFLogger = (registerClient + 15) % 128;
            strTrim = "";
        }
        AFe1vSDK.getMediationNetwork(new AFe1xSDK(strTrim, str2.trim()));
        AFLogger = (registerClient + 15) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        registerClient = (AFLogger + 53) % 128;
        getRevenue().copy().getMediationNetwork("setImeiData", str);
        AFf1kSDK aFf1kSDKAFInAppEventParameterName = getRevenue().AFInAppEventParameterName();
        AFf1kSDK.getMonetizationNetwork(new Object[]{aFf1kSDKAFInAppEventParameterName, str}, 1176564115, -1176564113, System.identityHashCode(aFf1kSDKAFInAppEventParameterName));
        int i10 = registerClient + 7;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setInstallId(String str) {
        getRevenue().copy().getMediationNetwork("setInstallId", new String[0]);
        if (!this.toString) {
            int i10 = AFLogger + 61;
            registerClient = i10 % 128;
            if (i10 % 2 != 0) {
                AFLogger.INSTANCE.m18868d(AFg1cSDK.GENERAL, "AppsFlyerLib.init() method should be called first");
                return;
            } else {
                AFLogger.INSTANCE.m18868d(AFg1cSDK.GENERAL, "AppsFlyerLib.init() method should be called first");
                throw null;
            }
        }
        if (getRevenue().AFAdRevenueData().getMediationNetwork("APPSFLYER_ALLOW_CUSTOM_INSTALL_ID")) {
            if (str != null) {
                AFb1iSDK.getCurrencyIso4217Code(str, getRevenue().getMediationNetwork());
                return;
            } else {
                registerClient = (AFLogger + 11) % 128;
                AFLogger.INSTANCE.m18868d(AFg1cSDK.GENERAL, "AppsFlyer installId can't be null");
                return;
            }
        }
        int i11 = AFLogger + 21;
        registerClient = i11 % 128;
        if (i11 % 2 != 0) {
            AFLogger.INSTANCE.m18868d(AFg1cSDK.GENERAL, "APPSFLYER_ALLOW_CUSTOM_INSTALL_ID Manifest flag should be set to true first");
        } else {
            AFLogger.INSTANCE.m18868d(AFg1cSDK.GENERAL, "APPSFLYER_ALLOW_CUSTOM_INSTALL_ID Manifest flag should be set to true first");
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z10) {
        registerClient = (AFLogger + 97) % 128;
        getRevenue().copy().getMediationNetwork("setIsUpdate", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z10);
        int i10 = registerClient + 109;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(AFLogger.LogLevel logLevel) {
        getMonetizationNetwork(new Object[]{this, logLevel}, -1560585851, 1560585867, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i10) {
        int i11 = registerClient + 107;
        AFLogger = i11 % 128;
        if (i11 % 2 == 0) {
            this.component2 = TimeUnit.SECONDS.toMillis(i10);
        } else {
            this.component2 = TimeUnit.SECONDS.toMillis(i10);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        AFLogger = (registerClient + 75) % 128;
        getRevenue().copy().getMediationNetwork("setOaidData", str);
        AFb1jSDK.getCurrencyIso4217Code = str;
        int i10 = registerClient + 65;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        String str;
        int i10 = registerClient + 9;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            Object[] objArr = new Object[0];
            objArr[1] = Arrays.toString(strArr);
            str = String.format("setOneLinkCustomDomain %s", objArr);
        } else {
            str = String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr));
        }
        AFLogger.afDebugLog(str);
        getRevenue().mo18845i().component2 = strArr;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        int i10 = AFLogger;
        registerClient = (i10 + 65) % 128;
        if (str == null) {
            AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
            return;
        }
        registerClient = (i10 + 83) % 128;
        String lowerCase = str.toLowerCase(Locale.getDefault());
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
        AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r4.isEmpty() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r4.isEmpty() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        r0 = new java.lang.StringBuilder("Setting partner data for ");
        r0.append(r3);
        r0.append(": ");
        r0.append(r4);
        com.appsflyer.AFLogger.afDebugLog(r0.toString());
        r0 = new org.json.JSONObject(r4).toString().length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r0 <= 1000) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        com.appsflyer.AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
        r4 = new java.util.HashMap();
        r4.put(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "limit exceeded: ".concat(java.lang.String.valueOf(r0)));
        r2.getMediationNetwork.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        r2.getMonetizationNetwork.put(r3, r4);
        r2.getMediationNetwork.remove(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        return;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setPartnerData(String str, Map<String, Object> map) {
        String strConcat;
        AFc1gSDK aFc1gSDKMo18844e = getRevenue().mo18844e();
        if (aFc1gSDKMo18844e.getMediationNetwork == null) {
            aFc1gSDKMo18844e.getMediationNetwork = new AFb1qSDK();
            registerClient = (AFLogger + 49) % 128;
        }
        AFb1qSDK aFb1qSDK = aFc1gSDKMo18844e.getMediationNetwork;
        if (str == null || str.isEmpty()) {
            AFLogger.afWarnLog("Partner ID is missing or `null`");
            return;
        }
        if (map != null) {
            int i10 = AFLogger + 47;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 14 / 0;
            }
        }
        if (aFb1qSDK.getMonetizationNetwork.remove(str) == null) {
            int i12 = registerClient + 119;
            AFLogger = i12 % 128;
            strConcat = "Partner data is missing or `null`";
            if (i12 % 2 != 0) {
                int i13 = 24 / 0;
            }
        } else {
            strConcat = "Cleared partner data for ".concat(str);
            AFLogger = (registerClient + 87) % 128;
        }
        AFLogger.afWarnLog(strConcat);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        int i10 = registerClient + 83;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            getRevenue().mo18844e().AFAdRevenueData = AFj1jSDK.getCurrencyIso4217Code(str);
        } else {
            getRevenue().mo18844e().AFAdRevenueData = AFj1jSDK.getCurrencyIso4217Code(str);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(PluginInfo pluginInfo) {
        int i10 = registerClient + 9;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            Objects.requireNonNull(pluginInfo);
            getRevenue().AFLogger().getRevenue(pluginInfo);
            throw null;
        }
        Objects.requireNonNull(pluginInfo);
        getRevenue().AFLogger().getRevenue(pluginInfo);
        registerClient = (AFLogger + 45) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPreinstallAttribution(String str, String str2, String str3) {
        AFLogger.afDebugLog("setPreinstallAttribution API called");
        JSONObject jSONObject = new JSONObject();
        try {
            if (str != null) {
                int i10 = AFLogger + 57;
                registerClient = i10 % 128;
                if (i10 % 2 == 0) {
                    jSONObject.put("pid", str);
                    throw null;
                }
                jSONObject.put("pid", str);
            }
            if (str2 != null) {
                AFLogger = (registerClient + 59) % 128;
                jSONObject.put("c", str2);
            }
            if (str3 != null) {
                jSONObject.put("af_siteid", str3);
            }
        } catch (JSONException e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10);
        }
        if (jSONObject.has("pid")) {
            getMediationNetwork("preInstallName", jSONObject.toString());
        } else {
            AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        AFLogger = (registerClient + 55) % 128;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        AFa1oSDK aFa1oSDKMo18845i = getRevenue().mo18845i();
        aFa1oSDKMo18845i.areAllFieldsValid.clear();
        aFa1oSDKMo18845i.areAllFieldsValid.addAll(Arrays.asList(strArr));
        registerClient = (AFLogger + 3) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(String... strArr) {
        int i10 = registerClient + 5;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            setSharingFilterForPartners(strArr);
        } else {
            setSharingFilterForPartners(strArr);
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i10 = AFLogger + 75;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            String[] strArr = new String[1];
            strArr[1] = "all";
            setSharingFilterForPartners(strArr);
        } else {
            setSharingFilterForPartners("all");
        }
        int i11 = AFLogger + 95;
        registerClient = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        getRevenue().mo18844e().getMonetizationNetwork = new AFb1uSDK(strArr);
        int i10 = registerClient + 119;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        AFLogger = (registerClient + 101) % 128;
        getRevenue().copy().getMediationNetwork("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        registerClient = (AFLogger + 95) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str, final AppsFlyerRequestListener appsFlyerRequestListener) {
        if (getRevenue().afInfoLog().getMonetizationNetwork()) {
            return;
        }
        if (!this.toString) {
            AFLogger = (registerClient + 47) % 128;
            AFAdRevenueData("start");
            if (str == null) {
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                }
                AFLogger = (registerClient + 27) % 128;
                return;
            }
        }
        getMonetizationNetwork(context);
        final AFh1uSDK aFh1uSDKComponent2 = getRevenue().component2();
        aFh1uSDKComponent2.getRevenue(AFh1zSDK.AFAdRevenueData(context));
        if (this.component3 == null) {
            Application applicationM18902O_ = AFj1pSDK.m18902O_(context);
            if (applicationM18902O_ == null) {
                return;
            }
            int i10 = registerClient + 87;
            AFLogger = i10 % 128;
            if (i10 % 2 != 0) {
                this.component3 = applicationM18902O_;
                throw null;
            }
            this.component3 = applicationM18902O_;
        }
        getRevenue().copy().getMediationNetwork("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
        String str2 = getMonetizationNetwork;
        aFLogger.m18873i(aFg1cSDK, String.format("Starting AppsFlyer: (v%s.%s)", "6.18.0", str2));
        StringBuilder sb2 = new StringBuilder("Build Number: ");
        sb2.append(str2);
        aFLogger.m18873i(aFg1cSDK, sb2.toString());
        AppsFlyerProperties.getInstance().loadProperties(getRevenue().getMediationNetwork());
        if (!TextUtils.isEmpty(str)) {
            registerClient = (AFLogger + 95) % 128;
            getRevenue().AFInAppEventParameterName().getRevenue(str);
        } else if (TextUtils.isEmpty(getRevenue().AFInAppEventParameterName().getMonetizationNetwork())) {
            getMonetizationNetwork(new Object[0], -1617966880, 1617966902, (int) System.currentTimeMillis());
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        getRevenue().component3().AFAdRevenueData(getMonetizationNetwork());
        component3();
        m18825c_(this.component3.getBaseContext(), this.copydefault.AFAdRevenueData().m18850n_());
        getRevenue().unregisterClient().getCurrencyIso4217Code();
        this.copydefault.afInfoLog().getMonetizationNetwork(context, new AFb1bSDK.AFa1zSDK() { // from class: com.appsflyer.internal.AFa1tSDK.1
            @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
            public final void getCurrencyIso4217Code() {
                Context context2 = AFa1tSDK.this.getRevenue().registerClient().getCurrencyIso4217Code;
                AFLogger.afInfoLog("onBecameBackground");
                AFh1uSDK aFh1uSDK = aFh1uSDKComponent2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = aFh1uSDK.component1;
                if (j10 != 0) {
                    long j11 = jCurrentTimeMillis - j10;
                    if (j11 > 0 && j11 < 1000) {
                        j11 = 1000;
                    }
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(j11);
                    aFh1uSDK.equals = seconds;
                    aFh1uSDK.AFAdRevenueData.getRevenue("prev_session_dur", seconds);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFa1tSDK.this.getRevenue().afLogForce().getCurrencyIso4217Code();
                AFd1lSDK aFd1lSDKCopy = AFa1tSDK.this.getRevenue().copy();
                if (aFd1lSDKCopy.component3()) {
                    aFd1lSDKCopy.AFAdRevenueData();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        aFd1lSDKCopy.mo18854q_(context2.getPackageName(), context2.getPackageManager());
                    }
                    aFd1lSDKCopy.getCurrencyIso4217Code();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFa1tSDK.this.getRevenue().component4().getMediationNetwork();
                AFa1tSDK.this.getRevenue().afErrorLog().getRevenue();
                AFh1wSDK aFh1wSDKAfErrorLogForExcManagerOnly = AFa1tSDK.this.getRevenue().afErrorLogForExcManagerOnly();
                if (aFh1wSDKAfErrorLogForExcManagerOnly != null) {
                    aFh1wSDKAfErrorLogForExcManagerOnly.getRevenue();
                }
            }

            @Override // com.appsflyer.internal.AFb1bSDK.AFa1zSDK
            public final void getMediationNetwork(AFh1oSDK aFh1oSDK) {
                Intent intent;
                aFh1uSDKComponent2.getMonetizationNetwork();
                AFd1zSDK revenue = AFa1tSDK.this.getRevenue();
                revenue.component3().AFAdRevenueData(AFa1tSDK.this.getMonetizationNetwork());
                AFa1tSDK.this.component3();
                int currencyIso4217Code = revenue.AFAdRevenueData().getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (currencyIso4217Code < 2) {
                    AFa1tSDK.this.getRevenue().component4().getMonetizationNetwork();
                }
                AFh1mSDK aFh1mSDK = new AFh1mSDK();
                if (aFh1oSDK != null) {
                    AFa1tSDK.this.getRevenue().mo18845i().m18818f_(AFa1jSDK.getRevenue(aFh1mSDK), aFh1oSDK.getMonetizationNetwork, revenue.registerClient().getCurrencyIso4217Code);
                    AFh1wSDK aFh1wSDKAfErrorLogForExcManagerOnly = revenue.afErrorLogForExcManagerOnly();
                    if (aFh1wSDKAfErrorLogForExcManagerOnly != null && (intent = aFh1oSDK.getMonetizationNetwork) != null) {
                        aFh1wSDKAfErrorLogForExcManagerOnly.mo18881u_(intent, AFa1tSDK.this.getRevenue().mo18845i());
                    }
                }
                AFa1tSDK aFa1tSDK = AFa1tSDK.this;
                aFh1mSDK.getCurrencyIso4217Code = appsFlyerRequestListener;
                aFa1tSDK.getMonetizationNetwork(aFh1mSDK, aFh1oSDK);
            }
        });
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z10, Context context) {
        getMonetizationNetwork(new Object[]{this, Boolean.valueOf(z10), context}, -62521364, 62521374, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener) {
        int i10 = AFLogger + 107;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
            throw null;
        }
        subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        int i11 = AFLogger + 31;
        registerClient = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        int i10 = registerClient + 39;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            getRevenue().copy().getMediationNetwork("unregisterConversionListener", new String[1]);
        } else {
            getRevenue().copy().getMediationNetwork("unregisterConversionListener", new String[0]);
        }
        this.getCurrencyIso4217Code = null;
        registerClient = (AFLogger + 3) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        getMonetizationNetwork(context);
        AFf1bSDK aFf1bSDK = new AFf1bSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.INSTANCE.m18875w(AFg1cSDK.UNINSTALL, "Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.INSTANCE.m18873i(AFg1cSDK.UNINSTALL, "Firebase Refreshed Token = ".concat(str));
        AFg1xSDK monetizationNetwork = aFf1bSDK.getMonetizationNetwork();
        if (monetizationNetwork == null || !str.equals(monetizationNetwork.AFAdRevenueData)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z10 = monetizationNetwork == null || jCurrentTimeMillis - monetizationNetwork.getMonetizationNetwork > TimeUnit.SECONDS.toMillis(2L);
            AFg1xSDK aFg1xSDK = new AFg1xSDK(str, jCurrentTimeMillis, !z10);
            aFf1bSDK.getCurrencyIso4217Code.getMediationNetwork("afUninstallToken", aFg1xSDK.AFAdRevenueData);
            aFf1bSDK.getCurrencyIso4217Code.getRevenue("afUninstallToken_received_time", aFg1xSDK.getMonetizationNetwork);
            aFf1bSDK.getCurrencyIso4217Code.getRevenue("afUninstallToken_queued", aFg1xSDK.getMediationNetwork);
            if (z10) {
                AFd1zSDK revenue = getMediationNetwork().getRevenue();
                AFf1sSDK aFf1sSDK = new AFf1sSDK(str, revenue);
                AFe1qSDK aFe1qSDKEquals = revenue.equals();
                aFe1qSDKEquals.getMonetizationNetwork.execute(aFe1qSDKEquals.new RunnableC42211(aFf1sSDK));
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(Context context, String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        String string;
        AFLogger = (registerClient + 7) % 128;
        AFd1lSDK aFd1lSDKCopy = getRevenue().copy();
        if (map == null) {
            string = "";
        } else {
            string = map.toString();
            registerClient = (AFLogger + 37) % 128;
        }
        aFd1lSDKCopy.getMediationNetwork("validateAndTrackInAppPurchase", str, str2, str3, str4, str5, string);
        if (!getRevenue().AFInAppEventParameterName().getRevenue()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.PURCHASE_VALIDATION;
            StringBuilder sb2 = new StringBuilder("Validate in app called with parameters: ");
            sb2.append(str3);
            sb2.append(" ");
            sb2.append(str4);
            sb2.append(" ");
            sb2.append(str5);
            aFLogger.m18873i(aFg1cSDK, sb2.toString());
            AFLogger = (registerClient + 115) % 128;
        }
        if (str != null && str4 != null && str2 != null && str5 != null) {
            registerClient = (AFLogger + 43) % 128;
            if (str3 != null) {
                new Thread(new com.appsflyer.internal.AFa1ySDK(context.getApplicationContext(), getRevenue().AFInAppEventParameterName().getMonetizationNetwork(), str, str2, str3, str4, str5, map)).start();
                return;
            }
        }
        AppsFlyerInAppPurchaseValidatorListener appsFlyerInAppPurchaseValidatorListener = getMediationNetwork;
        if (appsFlyerInAppPurchaseValidatorListener != null) {
            int i10 = AFLogger + 99;
            registerClient = i10 % 128;
            if (i10 % 2 != 0) {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
            } else {
                appsFlyerInAppPurchaseValidatorListener.onValidateInAppFailure("Please provide purchase parameters");
                int i11 = 71 / 0;
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z10) {
        getMonetizationNetwork(new Object[]{this, Boolean.valueOf(z10)}, -680096747, 680096764, System.identityHashCode(this));
    }

    /* JADX INFO: renamed from: a */
    private static void m18822a(String str, int i10, Object[] objArr) {
        Object charArray = str;
        if (str != null) {
            $11 = ($10 + 19) % 128;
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
            jArr[i11] = (((long) cArr[i11]) ^ (((long) i11) * ((long) aFk1qSDK.getMonetizationNetwork))) ^ (AFInAppEventParameterName ^ 4058599813193289363L);
            aFk1qSDK.getMediationNetwork = i11 + 1;
        }
        char[] cArr2 = new char[length];
        aFk1qSDK.getMediationNetwork = 0;
        while (true) {
            int i12 = aFk1qSDK.getMediationNetwork;
            if (i12 >= cArr.length) {
                objArr[0] = new String(cArr2);
                return;
            }
            int i13 = $11 + 17;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                cArr2[i12] = (char) jArr[i12];
            } else {
                cArr2[i12] = (char) jArr[i12];
                i12++;
            }
            aFk1qSDK.getMediationNetwork = i12;
        }
    }

    private AFj1zSDK[] component1() {
        AFLogger = (registerClient + 1) % 128;
        AFj1zSDK[] aFj1zSDKArr = (AFj1zSDK[]) getRevenue().copydefault().AFAdRevenueData.toArray(new AFj1zSDK[0]);
        int i10 = registerClient + 11;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            return aFj1zSDKArr;
        }
        throw null;
    }

    private static /* synthetic */ Object copy(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        Context context = (Context) objArr[1];
        registerClient = (AFLogger + 95) % 128;
        aFa1tSDK.start(context, null);
        int i10 = registerClient + 105;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        AFLogger = (registerClient + 11) % 128;
        if (!zBooleanValue) {
            aFa1tSDK.getRevenue().afDebugLog().getRevenue();
            return null;
        }
        aFa1tSDK.getRevenue().afDebugLog().getCurrencyIso4217Code();
        int i10 = AFLogger + 27;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 52 / 0;
        }
        return null;
    }

    public final void getMediationNetwork(Context context, String str) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        registerClient = (AFLogger + 103) % 128;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String revenue = getMediationNetwork(context).getRevenue("extraReferrers", (String) null);
            if (revenue == null) {
                jSONObject = new JSONObject();
                jSONArray = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(revenue);
                jSONArray = jSONObject2.has(str) ? new JSONArray((String) jSONObject2.get(str)) : new JSONArray();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() < 5) {
                jSONArray.put(jCurrentTimeMillis);
                AFLogger = (registerClient + 105) % 128;
            }
            if (jSONObject.length() >= 4) {
                getCurrencyIso4217Code(jSONObject);
            }
            jSONObject.put(str, jSONArray.toString());
            getMediationNetwork(context).getMediationNetwork("extraReferrers", jSONObject.toString());
        } catch (JSONException e10) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e10);
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder("Couldn't save referrer - ");
            sb2.append(str);
            sb2.append(": ");
            AFLogger.afErrorLog(sb2.toString(), th);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap map2 = map == null ? null : new HashMap(map);
        getMonetizationNetwork(context);
        AFh1lSDK aFh1lSDK = new AFh1lSDK();
        aFh1lSDK.areAllFieldsValid = str;
        aFh1lSDK.getCurrencyIso4217Code = appsFlyerRequestListener;
        if (map2 != null && map2.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap map3 = new HashMap();
            Object obj = map2.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap map4 = new HashMap();
                map4.put("x", Float.valueOf(motionEvent.getX()));
                map4.put("y", Float.valueOf(motionEvent.getY()));
                map3.put("loc", map4);
                map3.put("pf", Float.valueOf(motionEvent.getPressure()));
                map3.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                map3.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.mo18814w(AFg1cSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> mapSingletonMap = Collections.singletonMap("tch_data", map3);
            map2.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1lSDK.getCurrencyIso4217Code(mapSingletonMap);
        }
        aFh1lSDK.getMediationNetwork = map2;
        AFd1lSDK aFd1lSDKCopy = getRevenue().copy();
        Map map5 = aFh1lSDK.getMediationNetwork;
        if (map5 == null) {
            map5 = new HashMap();
        }
        aFd1lSDKCopy.getMediationNetwork("logEvent", str, new JSONObject(map5).toString());
        if (str == null) {
            getCurrencyIso4217Code(context, AFh1xSDK.logEvent);
        }
        getMonetizationNetwork(aFh1lSDK, (AFh1oSDK) getMonetizationNetwork(new Object[]{this, context}, -536448515, 536448536, System.identityHashCode(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void equals() {
        getMonetizationNetwork(new Object[]{this}, -1455645768, 1455645787, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        getRevenue().copy().getMediationNetwork("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        String str = null;
        int i10 = 0;
        while (i10 < length) {
            String str2 = strArr[i10];
            if (C42023.getMonetizationNetwork[emailsCryptType.ordinal()] != 2) {
                arrayList2.add(AFj1jSDK.getCurrencyIso4217Code(str2));
                str = "sha256_el_arr";
            } else {
                arrayList2.add(str2);
                AFLogger = (registerClient + 103) % 128;
                str = "plain_el_arr";
            }
            i10++;
            registerClient = (AFLogger + 1) % 128;
        }
        map.put(str, arrayList2);
        AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(map).toString());
    }

    private static void copydefault() {
        getMonetizationNetwork(new Object[0], -1617966880, 1617966902, (int) System.currentTimeMillis());
    }

    private void getRevenue(AFi1nSDK aFi1nSDK) {
        AFe1cSDK aFe1cSDK = new AFe1cSDK(aFi1nSDK, getRevenue().AFAdRevenueData(), getRevenue(), getRevenue().areAllFieldsValid(), getRevenue().registerClient());
        AFe1qSDK aFe1qSDKEquals = getRevenue().equals();
        aFe1qSDKEquals.getMonetizationNetwork.execute(aFe1qSDKEquals.new RunnableC42211(aFe1cSDK));
        int i10 = registerClient + 105;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener, long j10) {
        int i10 = AFLogger + 97;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            getRevenue().mo18845i().getRevenue = deepLinkListener;
            getRevenue().mo18845i().component3 = j10;
            int i11 = 71 / 0;
        } else {
            getRevenue().mo18845i().getRevenue = deepLinkListener;
            getRevenue().mo18845i().component3 = j10;
        }
    }

    public static String AFAdRevenueData() {
        registerClient = (AFLogger + 61) % 128;
        String str = (String) getMonetizationNetwork(new Object[]{AppsFlyerProperties.APP_USER_ID}, -1072478610, 1072478634, (int) System.currentTimeMillis());
        int i10 = registerClient + 35;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 59 / 0;
        }
        return str;
    }

    final Map<String, Object> AFAdRevenueData(AFh1sSDK aFh1sSDK) {
        String str;
        Context context = getRevenue().registerClient().getCurrencyIso4217Code;
        AFc1jSDK mediationNetwork = getMediationNetwork(context);
        AFg1vSDK aFg1vSDKAreAllFieldsValid = getRevenue().areAllFieldsValid();
        boolean revenue = getRevenue().AFInAppEventParameterName().getRevenue();
        boolean zAFAdRevenueData = aFh1sSDK.AFAdRevenueData();
        Map<String, Object> map = aFh1sSDK.AFAdRevenueData;
        long time = new Date().getTime();
        Object[] objArr = new Object[1];
        m18822a("\ud96c\uf8bc髼볼常灓ቢ㖟ퟁ\ue9e3謆굀", ExpandableListView.getPackedPositionGroup(0L) + 8663, objArr);
        boolean z10 = false;
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (revenue) {
                AFLogger = (registerClient + 109) % 128;
                AFLogger.INSTANCE.mo18812i(AFg1cSDK.GENERAL, "AppsFlyer SDK Reporting has been stopped", true);
            } else {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
                StringBuilder sb2 = new StringBuilder("******* sendTrackingWithEvent: ");
                if (zAFAdRevenueData) {
                    int i10 = registerClient + 73;
                    AFLogger = i10 % 128;
                    str = "Launch";
                    if (i10 % 2 != 0) {
                        int i11 = 2 / 0;
                    }
                } else {
                    str = aFh1sSDK.areAllFieldsValid;
                }
                sb2.append(str);
                aFLogger.mo18812i(aFg1cSDK, sb2.toString(), true);
            }
            getMonetizationNetwork(new Object[]{context}, 847967095, -847967080, (int) System.currentTimeMillis());
            int mediationNetwork2 = getMediationNetwork(mediationNetwork, zAFAdRevenueData);
            if (aFh1sSDK.areAllFieldsValid != null) {
                AFLogger = (registerClient + 71) % 128;
                z10 = true;
            }
            int iAFAdRevenueData = AFAdRevenueData(mediationNetwork, z10);
            if (zAFAdRevenueData && mediationNetwork2 == 1) {
                registerClient = (AFLogger + 109) % 128;
                AppsFlyerProperties.getInstance().getMonetizationNetwork = true;
            }
            aFg1vSDKAreAllFieldsValid.getMonetizationNetwork(map, mediationNetwork2, iAFAdRevenueData);
            return map;
        } catch (Throwable th) {
            AFLogger.INSTANCE.m18872e(AFg1cSDK.GENERAL, "Error while preparing to send event", th, true, true, true);
            return map;
        }
    }

    private void areAllFieldsValid() {
        AFLogger = (registerClient + 117) % 128;
        try {
            final AFi1nSDK aFi1nSDKMo18846v = getRevenue().mo18846v();
            if (aFi1nSDKMo18846v == null) {
                return;
            }
            if (aFi1nSDKMo18846v.AFAdRevenueData()) {
                aFi1nSDKMo18846v.getMediationNetwork(new AFi1iSDK() { // from class: com.appsflyer.internal.b
                    @Override // com.appsflyer.internal.AFi1iSDK
                    public final void onRequestFinished() {
                        this.f17100a.getMonetizationNetwork(aFi1nSDKMo18846v);
                    }
                });
                return;
            }
            if (!aFi1nSDKMo18846v.getMediationNetwork()) {
                getRevenue(aFi1nSDKMo18846v);
            }
            int i10 = registerClient + 15;
            AFLogger = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLogForExcManagerOnly("Error at attempt to request PIA token", th);
            AFLogger.afRDLog("Get PIA token failed with exception:".concat(String.valueOf(th)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0128  */
    final void getRevenue(AFh1sSDK aFh1sSDK) {
        long j10;
        Context context = getRevenue().registerClient().getCurrencyIso4217Code;
        boolean z10 = true;
        if (context == null) {
            AFLogger.INSTANCE.mo18810d(AFg1cSDK.ATTRIBUTION, "sendWithEvent - got null context. skipping event/launch.", true);
            return;
        }
        String monetizationNetwork = getRevenue().AFInAppEventParameterName().getMonetizationNetwork();
        AppsFlyerRequestListener appsFlyerRequestListener = aFh1sSDK.getCurrencyIso4217Code;
        if (monetizationNetwork != null && monetizationNetwork.length() != 0) {
            AFc1jSDK mediationNetwork = getMediationNetwork(context);
            AppsFlyerProperties.getInstance().saveProperties(mediationNetwork);
            if (!getRevenue().AFInAppEventParameterName().getRevenue()) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.GENERAL;
                StringBuilder sb2 = new StringBuilder("sendWithEvent from activity: ");
                sb2.append(context.getClass().getName());
                aFLogger.mo18812i(aFg1cSDK, sb2.toString(), true);
            }
            boolean zAFAdRevenueData = aFh1sSDK.AFAdRevenueData();
            Map<String, ?> mapAFAdRevenueData = AFAdRevenueData(aFh1sSDK);
            if (getRevenue().AFInAppEventParameterName().getRevenue()) {
                AFLogger.INSTANCE.m18873i(AFg1cSDK.GENERAL, "AppsFlyerLib.sendWithEvent");
            }
            int mediationNetwork2 = getMediationNetwork(mediationNetwork, false);
            getMediationNetwork(mapAFAdRevenueData);
            AFa1uSDK aFa1uSDK = new AFa1uSDK(getRevenue(), aFh1sSDK.getCurrencyIso4217Code(mapAFAdRevenueData).getMonetizationNetwork(mediationNetwork2), getRevenue().unregisterClient().getRevenue());
            if (zAFAdRevenueData) {
                boolean z11 = false;
                for (AFj1zSDK aFj1zSDK : component1()) {
                    AFLogger = (registerClient + 27) % 128;
                    if (aFj1zSDK.component2 == AFj1zSDK.AFa1ySDK.STARTED) {
                        AFLogger aFLogger2 = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK2 = AFg1cSDK.REFERRER;
                        StringBuilder sb3 = new StringBuilder("Failed to get ");
                        sb3.append(aFj1zSDK.AFAdRevenueData);
                        sb3.append(" referrer, wait ...");
                        aFLogger2.m18868d(aFg1cSDK2, sb3.toString());
                        z11 = true;
                    }
                }
                if (getRevenue().unregisterClient().getMonetizationNetwork()) {
                    int i10 = AFLogger + 53;
                    registerClient = i10 % 128;
                    int i11 = i10 % 2;
                    AFLogger.INSTANCE.m18868d(AFg1cSDK.REFERRER, "fetching Facebook deferred AppLink data, wait ...");
                    registerClient = (AFLogger + 73) % 128;
                    z11 = true;
                }
                if (getRevenue().AFInAppEventParameterName().getMediationNetwork()) {
                    int i12 = registerClient + 29;
                    AFLogger = i12 % 128;
                    if (i12 % 2 != 0) {
                        z10 = false;
                    }
                } else {
                    z10 = z11;
                }
            } else {
                z10 = false;
            }
            ScheduledExecutorService monetizationNetwork2 = getRevenue().getMonetizationNetwork();
            if (z10) {
                j10 = 500;
            } else {
                AFLogger = (registerClient + 35) % 128;
                j10 = 0;
            }
            AFj1cSDK.getMonetizationNetwork(monetizationNetwork2, aFa1uSDK, j10, TimeUnit.MILLISECONDS);
            return;
        }
        AFLogger aFLogger3 = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK3 = AFg1cSDK.GENERAL;
        aFLogger3.mo18812i(aFg1cSDK3, "AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ", true);
        aFLogger3.mo18812i(aFg1cSDK3, "AppsFlyer will not track this event.", true);
        if (appsFlyerRequestListener != null) {
            registerClient = (AFLogger + 39) % 128;
            appsFlyerRequestListener.onError(41, "No dev key");
        }
    }

    static void component4() {
        AFInAppEventParameterName = 8065615358880487326L;
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        boolean z10 = false;
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        AFLogger.LogLevel logLevel = (AFLogger.LogLevel) objArr[1];
        AFLogger = (registerClient + 95) % 128;
        if (logLevel.getLevel() > AFLogger.LogLevel.NONE.getLevel()) {
            AFLogger = (registerClient + 117) % 128;
            z10 = true;
        }
        aFa1tSDK.getRevenue().copy().getMediationNetwork("log", String.valueOf(z10));
        AppsFlyerProperties.getInstance().set("logLevel", logLevel.getLevel());
        if (!z10) {
            int i10 = AFLogger + 121;
            registerClient = i10 % 128;
            if (i10 % 2 != 0) {
                aFa1tSDK.getRevenue().afDebugLog().AFAdRevenueData();
                return null;
            }
            aFa1tSDK.getRevenue().afDebugLog().AFAdRevenueData();
            throw null;
        }
        aFa1tSDK.getRevenue().afDebugLog().areAllFieldsValid();
        return null;
    }

    final void component3() {
        AFLogger = (registerClient + 15) % 128;
        if (AFe1fSDK.areAllFieldsValid()) {
            int i10 = AFLogger + 89;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            return;
        }
        AFd1zSDK revenue = getRevenue();
        AFe1qSDK aFe1qSDKEquals = revenue.equals();
        aFe1qSDKEquals.getMonetizationNetwork.execute(aFe1qSDKEquals.new RunnableC42211(new AFe1fSDK(revenue)));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void validateAndLogInAppPurchase(AFPurchaseDetails aFPurchaseDetails, Map<String, String> map, AppsFlyerInAppPurchaseValidationCallback appsFlyerInAppPurchaseValidationCallback) {
        getMonetizationNetwork(new Object[]{this, aFPurchaseDetails, map, appsFlyerInAppPurchaseValidationCallback}, -1225547846, 1225547850, System.identityHashCode(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void getMediationNetwork(AFd1zSDK aFd1zSDK) {
        registerClient = (AFLogger + 31) % 128;
        aFd1zSDK.AFKeystoreWrapper().getMonetizationNetwork();
        registerClient = (AFLogger + 95) % 128;
    }

    private static void getMediationNetwork(String str, String str2) {
        int i10 = registerClient + 59;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            AppsFlyerProperties.getInstance().set(str, str2);
        } else {
            AppsFlyerProperties.getInstance().set(str, str2);
            throw null;
        }
    }

    private static void component2(Context context) {
        getMonetizationNetwork(new Object[]{context}, 847967095, -847967080, (int) System.currentTimeMillis());
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        String str = (String) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        AFLogger = (registerClient + 19) % 128;
        AppsFlyerProperties.getInstance().set(str, zBooleanValue);
        int i10 = registerClient + 5;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private void getMediationNetwork(Context context, String str, Map<String, Object> map) {
        AFh1lSDK aFh1lSDK = new AFh1lSDK();
        aFh1lSDK.areAllFieldsValid = str;
        aFh1lSDK.getMediationNetwork = map;
        getMonetizationNetwork(aFh1lSDK, (AFh1oSDK) getMonetizationNetwork(new Object[]{this, context}, -536448515, 536448536, System.identityHashCode(this)));
        int i10 = registerClient + 115;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    public final boolean getCurrencyIso4217Code() {
        int i10 = AFLogger + 53;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            getRevenue(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID);
            throw null;
        }
        if (getRevenue(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID) && AFAdRevenueData() == null) {
            AFLogger = (registerClient + 121) % 128;
            return true;
        }
        int i11 = AFLogger + 53;
        registerClient = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 27 / 0;
        }
        return false;
    }

    private void getCurrencyIso4217Code(Context context, AFh1xSDK aFh1xSDK) {
        getMonetizationNetwork(context);
        AFh1uSDK aFh1uSDKComponent2 = getRevenue().component2();
        AFh1zSDK aFh1zSDKAFAdRevenueData = AFh1zSDK.AFAdRevenueData(context);
        if (aFh1uSDKComponent2.getMediationNetwork()) {
            AFLogger = (registerClient + 29) % 128;
            aFh1uSDKComponent2.getCurrencyIso4217Code.put("api_name", aFh1xSDK.toString());
            aFh1uSDKComponent2.getRevenue(aFh1zSDKAFAdRevenueData);
            AFLogger = (registerClient + 81) % 128;
        }
        aFh1uSDKComponent2.getMonetizationNetwork();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str) {
        getMonetizationNetwork(new Object[]{this, context, str}, -1960394132, 1960394155, System.identityHashCode(this));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context) {
        getMonetizationNetwork(new Object[]{this, context}, 614179736, -614179718, System.identityHashCode(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMediationNetwork(AFh1sSDK aFh1sSDK) {
        registerClient = (AFLogger + 79) % 128;
        getRevenue(aFh1sSDK);
        registerClient = (AFLogger + 111) % 128;
    }

    private void getMediationNetwork(Map<String, Object> map) {
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) && !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) && map.get("advertiserId") != null) {
            registerClient = (AFLogger + 117) % 128;
            try {
                if (AFk1zSDK.getMediationNetwork(getRevenue().mo18844e().getCurrencyIso4217Code) && map.remove("android_id") != null) {
                    AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
                }
                AFf1kSDK aFf1kSDKAFInAppEventParameterName = getRevenue().AFInAppEventParameterName();
                if (!AFk1zSDK.getMediationNetwork((String) AFf1kSDK.getMonetizationNetwork(new Object[]{aFf1kSDKAFInAppEventParameterName}, -211782084, 211782085, System.identityHashCode(aFf1kSDKAFInAppEventParameterName))) || map.remove("imei") == null) {
                    return;
                }
                AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                return;
            } catch (Exception e10) {
                AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e10);
            }
        }
        int i10 = AFLogger + 119;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 73 / 0;
        }
    }

    private static String AFAdRevenueData(Activity activity) {
        Intent intent;
        String str = null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString("af");
                    if (string != null) {
                        int i10 = AFLogger + 115;
                        registerClient = i10 % 128;
                        try {
                            if (i10 % 2 != 0) {
                                AFLogger.INSTANCE.m18875w(AFg1cSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(string));
                                extras.remove("af");
                                activity.setIntent(intent.putExtras(extras));
                            } else {
                                AFLogger.INSTANCE.m18875w(AFg1cSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(string));
                                extras.remove("af");
                                activity.setIntent(intent.putExtras(extras));
                                throw null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            str = string;
                            AFLogger.INSTANCE.m18869e(AFg1cSDK.ENGAGEMENT, th.getMessage(), th);
                            return str;
                        }
                    }
                    str = string;
                }
                AFLogger = (registerClient + 47) % 128;
                return str;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return str;
    }

    private static void getCurrencyIso4217Code(AFh1sSDK aFh1sSDK, AFh1oSDK aFh1oSDK) {
        int i10 = registerClient;
        AFLogger = (i10 + 85) % 128;
        if (aFh1oSDK != null) {
            AFLogger = (i10 + 99) % 128;
            aFh1sSDK.getMonetizationNetwork = aFh1oSDK.getCurrencyIso4217Code;
            aFh1sSDK.equals = aFh1oSDK.AFAdRevenueData;
            AFLogger = (i10 + 33) % 128;
        }
    }

    public final void getMonetizationNetwork(Context context) {
        int i10 = AFLogger;
        registerClient = (i10 + 19) % 128;
        AFc1cSDK aFc1cSDK = this.copydefault;
        if (context != null) {
            AFc1fSDK aFc1fSDK = aFc1cSDK.AFAdRevenueData;
            if (context != null) {
                registerClient = (i10 + 57) % 128;
                aFc1fSDK.getCurrencyIso4217Code = context.getApplicationContext();
                registerClient = (AFLogger + 29) % 128;
            }
        }
    }

    public static String getCurrencyIso4217Code(SimpleDateFormat simpleDateFormat, long j10) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date(j10));
        int i10 = AFLogger + 9;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:3:0x0001, B:5:0x000d, B:17:0x002d, B:16:0x001e, B:11:0x0017, B:14:0x001a, B:7:0x0011), top: B:24:0x0001, inners: #0 }] */
    final synchronized AFf1uSDK getMonetizationNetwork() {
        try {
            int i10 = AFLogger + 13;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 43 / 0;
                if (this.copy == null) {
                    this.copy = new AFf1uSDK() { // from class: com.appsflyer.internal.a
                        @Override // com.appsflyer.internal.AFf1uSDK
                        public final void onRemoteConfigUpdateFinished(AFf1nSDK aFf1nSDK) {
                            this.f17099a.AFAdRevenueData(aFf1nSDK);
                        }
                    };
                    registerClient = (AFLogger + 45) % 128;
                }
            } else if (this.copy == null) {
                this.copy = new AFf1uSDK() { // from class: com.appsflyer.internal.a
                    @Override // com.appsflyer.internal.AFf1uSDK
                    public final void onRemoteConfigUpdateFinished(AFf1nSDK aFf1nSDK) {
                        this.f17099a.AFAdRevenueData(aFf1nSDK);
                    }
                };
                registerClient = (AFLogger + 45) % 128;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.copy;
    }

    private void getCurrencyIso4217Code(Context context, String str) {
        AFh1mSDK aFh1mSDK = new AFh1mSDK();
        getMonetizationNetwork(context);
        aFh1mSDK.areAllFieldsValid = null;
        aFh1mSDK.getMediationNetwork = null;
        aFh1mSDK.component2 = str;
        aFh1mSDK.getMonetizationNetwork = null;
        getCurrencyIso4217Code(aFh1mSDK);
        registerClient = (AFLogger + 91) % 128;
    }

    private String AFAdRevenueData(Context context, String str) {
        if (context == null) {
            int i10 = AFLogger + 87;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 65 / 0;
            }
            return null;
        }
        getMonetizationNetwork(context);
        String monetizationNetwork = getRevenue().AFAdRevenueData().getMonetizationNetwork(str);
        int i12 = registerClient + 111;
        AFLogger = i12 % 128;
        if (i12 % 2 == 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    private static void getMediationNetwork(String str) {
        try {
            if (new JSONObject(str).has("pid")) {
                registerClient = (AFLogger + 113) % 128;
                getMediationNetwork("preInstallName", str);
            } else {
                AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
                registerClient = (AFLogger + 15) % 128;
            }
        } catch (JSONException e10) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getMonetizationNetwork(AFi1nSDK aFi1nSDK) {
        int i10 = AFLogger + 17;
        registerClient = i10 % 128;
        int i11 = i10 % 2;
        getRevenue(aFi1nSDK);
        if (i11 == 0) {
            int i12 = 12 / 0;
        }
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFa1tSDK aFa1tSDK = (AFa1tSDK) objArr[0];
        String str = (String) objArr[1];
        registerClient = (AFLogger + 123) % 128;
        aFa1tSDK.getRevenue().copy().getMediationNetwork("setCurrencyCode", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i10 = registerClient + 17;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 93 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFc1jSDK aFc1jSDK = (AFc1jSDK) objArr[0];
        String str = (String) objArr[1];
        int i10 = registerClient + 5;
        AFLogger = i10 % 128;
        if (i10 % 2 == 0) {
            String revenue = aFc1jSDK.getRevenue("CACHED_CHANNEL", (String) null);
            if (revenue != null) {
                return revenue;
            }
            aFc1jSDK.getMediationNetwork("CACHED_CHANNEL", str);
            AFLogger = (registerClient + 41) % 128;
            return str;
        }
        aFc1jSDK.getRevenue("CACHED_CHANNEL", (String) null);
        throw null;
    }

    private void getCurrencyIso4217Code(AFh1sSDK aFh1sSDK) {
        boolean z10;
        int i10 = registerClient + 95;
        int i11 = i10 % 128;
        AFLogger = i11;
        if (i10 % 2 == 0) {
            if (aFh1sSDK.areAllFieldsValid == null) {
                registerClient = (i11 + 35) % 128;
                z10 = true;
            } else {
                z10 = false;
            }
            if (getCurrencyIso4217Code()) {
                AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
                return;
            }
            if (z10) {
                if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                    if (component2()) {
                        AppsFlyerRequestListener appsFlyerRequestListener = aFh1sSDK.getCurrencyIso4217Code;
                        if (appsFlyerRequestListener != null) {
                            registerClient = (AFLogger + 25) % 128;
                            appsFlyerRequestListener.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
                            return;
                        }
                        return;
                    }
                } else {
                    AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
                    registerClient = (AFLogger + 77) % 128;
                }
                this.component4 = System.currentTimeMillis();
            }
            getRevenue(aFh1sSDK);
            return;
        }
        String str = aFh1sSDK.areAllFieldsValid;
        throw null;
    }

    public static boolean getRevenue(Context context) {
        registerClient = (AFLogger + 95) % 128;
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                return true;
            }
            registerClient = (AFLogger + 113) % 128;
            try {
                context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
                return true;
            } catch (PackageManager.NameNotFoundException e10) {
                AFLogger.INSTANCE.m18869e(AFg1cSDK.GENERAL, "WARNING:  Google Play Services is unavailable. ", e10);
                return false;
            }
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
    }

    final void getMonetizationNetwork(AFh1sSDK aFh1sSDK, AFh1oSDK aFh1oSDK) {
        getCurrencyIso4217Code(aFh1sSDK, aFh1oSDK);
        if (getRevenue().AFInAppEventParameterName().getMonetizationNetwork() == null) {
            AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
            AppsFlyerRequestListener appsFlyerRequestListener = aFh1sSDK.getCurrencyIso4217Code;
            if (appsFlyerRequestListener != null) {
                registerClient = (AFLogger + 31) % 128;
                appsFlyerRequestListener.onError(41, "No dev key");
                AFLogger = (registerClient + 25) % 128;
                return;
            }
            return;
        }
        String referrer = AppsFlyerProperties.getInstance().getReferrer(getRevenue().getMediationNetwork());
        if (referrer == null) {
            AFLogger = (registerClient + 17) % 128;
            referrer = "";
        }
        aFh1sSDK.component2 = referrer;
        getCurrencyIso4217Code(aFh1sSDK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFa1tSDK mediationNetwork;
        SharedPreferences sharedPreferences;
        Context context = (Context) objArr[0];
        if (getMediationNetwork().equals == null) {
            int i10 = registerClient + 95;
            AFLogger = i10 % 128;
            StrictMode.ThreadPolicy threadPolicy = i10 % 2;
            try {
                if (threadPolicy != 0) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    mediationNetwork = getMediationNetwork();
                    sharedPreferences = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    threadPolicy = threadPolicyAllowThreadDiskReads;
                } else {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                    mediationNetwork = getMediationNetwork();
                    sharedPreferences = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    threadPolicy = threadPolicyAllowThreadDiskReads2;
                }
                mediationNetwork.equals = sharedPreferences;
                StrictMode.setThreadPolicy(threadPolicy);
                registerClient = (AFLogger + 59) % 128;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        }
        return getMediationNetwork().equals;
    }

    private static int AFAdRevenueData(AFc1jSDK aFc1jSDK, boolean z10) {
        registerClient = (AFLogger + 49) % 128;
        int iIntValue = ((Integer) getMonetizationNetwork(new Object[]{aFc1jSDK, "appsFlyerInAppEventCount", Boolean.valueOf(z10)}, -1820164421, 1820164423, (int) System.currentTimeMillis())).intValue();
        int i10 = AFLogger + 19;
        registerClient = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 63 / 0;
        }
        return iIntValue;
    }

    private static boolean getRevenue(String str) {
        return ((Boolean) getMonetizationNetwork(new Object[]{str}, -970221310, 970221322, (int) System.currentTimeMillis())).booleanValue();
    }

    private static void AFAdRevenueData(String str) {
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.SDK_LIFECYCLE;
        StringBuilder sb2 = new StringBuilder("ERROR: AppsFlyer SDK is not initialized! The API call '");
        sb2.append(str);
        sb2.append("()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
        aFLogger.m18875w(aFg1cSDK, sb2.toString());
        int i10 = registerClient + 87;
        AFLogger = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private static int AFAdRevenueData(AFc1jSDK aFc1jSDK, String str, boolean z10) {
        return ((Integer) getMonetizationNetwork(new Object[]{aFc1jSDK, str, Boolean.valueOf(z10)}, -1820164421, 1820164423, (int) System.currentTimeMillis())).intValue();
    }

    private static void AFAdRevenueData(String str, boolean z10) {
        getMonetizationNetwork(new Object[]{str, Boolean.valueOf(z10)}, 1660171217, -1660171210, (int) System.currentTimeMillis());
    }

    private void getMonetizationNetwork(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i10 = (registerClient + 31) % 128;
        AFLogger = i10;
        if (appsFlyerConversionListener != null) {
            this.getCurrencyIso4217Code = appsFlyerConversionListener;
            return;
        }
        int i11 = i10 + 69;
        registerClient = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    @Deprecated
    public static Map<String, Object> getMonetizationNetwork(Map<String, Object> map) {
        AFLogger = (registerClient + 67) % 128;
        if (map.containsKey("meta")) {
            int i10 = AFLogger + 73;
            registerClient = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            return (Map) map.get("meta");
        }
        HashMap map2 = new HashMap();
        map.put("meta", map2);
        return map2;
    }

    public final AFc1jSDK getMediationNetwork(Context context) {
        int i10 = AFLogger + 119;
        registerClient = i10 % 128;
        if (i10 % 2 != 0) {
            getMonetizationNetwork(context);
            AFc1jSDK mediationNetwork = getRevenue().getMediationNetwork();
            registerClient = (AFLogger + 7) % 128;
            return mediationNetwork;
        }
        getMonetizationNetwork(context);
        getRevenue().getMediationNetwork();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void getCurrencyIso4217Code(boolean z10) {
        getMonetizationNetwork(new Object[]{this, Boolean.valueOf(z10)}, -1121211786, 1121211791, System.identityHashCode(this));
    }

    public static String getCurrencyIso4217Code(AFc1jSDK aFc1jSDK, String str) {
        return (String) getMonetizationNetwork(new Object[]{aFc1jSDK, str}, -195097357, 195097363, (int) System.currentTimeMillis());
    }

    private AFh1oSDK getCurrencyIso4217Code(Context context) {
        return (AFh1oSDK) getMonetizationNetwork(new Object[]{this, context}, -536448515, 536448536, System.identityHashCode(this));
    }

    private static String getCurrencyIso4217Code(String str) {
        return (String) getMonetizationNetwork(new Object[]{str}, -1072478610, 1072478634, (int) System.currentTimeMillis());
    }

    private void getMonetizationNetwork(String str) {
        getMonetizationNetwork(new Object[]{this, str}, -1378401160, 1378401168, System.identityHashCode(this));
    }

    public static int getMediationNetwork(AFc1jSDK aFc1jSDK, boolean z10) {
        int i10 = AFLogger + 17;
        registerClient = i10 % 128;
        int i11 = i10 % 2;
        Object[] objArr = {aFc1jSDK, "appsFlyerCount", Boolean.valueOf(z10)};
        int iCurrentTimeMillis = (int) System.currentTimeMillis();
        if (i11 == 0) {
            ((Integer) getMonetizationNetwork(objArr, -1820164421, 1820164423, iCurrentTimeMillis)).intValue();
            throw null;
        }
        int iIntValue = ((Integer) getMonetizationNetwork(objArr, -1820164421, 1820164423, iCurrentTimeMillis)).intValue();
        AFLogger = (registerClient + 71) % 128;
        return iIntValue;
    }
}
