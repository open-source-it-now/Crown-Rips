package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFf1wSDK extends AFe1bSDK<DdlResponse> {
    private int AFInAppEventParameterName;
    private int AFInAppEventType;
    private final List<AFj1zSDK> AFKeystoreWrapper;
    private final CountDownLatch AFLogger;
    private final AFa1pSDK component2;
    private final AFj1rSDK copy;
    private final AFa1oSDK copydefault;
    private final AFc1gSDK equals;
    private final AFc1kSDK hashCode;
    private int registerClient;
    private final AFh1uSDK toString;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] getCurrencyIso4217Code;
        public static final /* synthetic */ int[] getMediationNetwork;

        static {
            int[] iArr = new int[AFe1rSDK.values().length];
            try {
                iArr[AFe1rSDK.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1rSDK.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            getCurrencyIso4217Code = iArr;
            int[] iArr2 = new int[AFj1zSDK.AFa1ySDK.values().length];
            try {
                iArr2[AFj1zSDK.AFa1ySDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AFj1zSDK.AFa1ySDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            getMediationNetwork = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1wSDK(AFa1pSDK aFa1pSDK, AFd1zSDK aFd1zSDK) {
        super(AFe1lSDK.DLSDK, new AFe1lSDK[]{AFe1lSDK.RC_CDN, AFe1lSDK.FETCH_ADVERTISING_ID}, aFd1zSDK, "DdlSdk");
        Intrinsics.checkNotNullParameter(aFa1pSDK, "");
        Intrinsics.checkNotNullParameter(aFd1zSDK, "");
        this.component2 = aFa1pSDK;
        this.AFLogger = new CountDownLatch(1);
        this.AFKeystoreWrapper = new ArrayList();
        AFc1kSDK aFc1kSDKAFAdRevenueData = aFd1zSDK.AFAdRevenueData();
        Intrinsics.checkNotNullExpressionValue(aFc1kSDKAFAdRevenueData, "");
        this.hashCode = aFc1kSDKAFAdRevenueData;
        AFc1gSDK aFc1gSDKMo18844e = aFd1zSDK.mo18844e();
        Intrinsics.checkNotNullExpressionValue(aFc1gSDKMo18844e, "");
        this.equals = aFc1gSDKMo18844e;
        AFa1oSDK aFa1oSDKMo18845i = aFd1zSDK.mo18845i();
        Intrinsics.checkNotNullExpressionValue(aFa1oSDKMo18845i, "");
        this.copydefault = aFa1oSDKMo18845i;
        AFh1uSDK aFh1uSDKComponent2 = aFd1zSDK.component2();
        Intrinsics.checkNotNullExpressionValue(aFh1uSDKComponent2, "");
        this.toString = aFh1uSDKComponent2;
        AFj1rSDK aFj1rSDKCopydefault = aFd1zSDK.copydefault();
        Intrinsics.checkNotNullExpressionValue(aFj1rSDKCopydefault, "");
        this.copy = aFj1rSDKCopydefault;
        AFj1zSDK[] aFj1zSDKArr = (AFj1zSDK[]) aFj1rSDKCopydefault.AFAdRevenueData.toArray(new AFj1zSDK[0]);
        Intrinsics.checkNotNullExpressionValue(aFj1zSDKArr, "");
        ArrayList<AFj1zSDK> arrayList = new ArrayList();
        for (AFj1zSDK aFj1zSDK : aFj1zSDKArr) {
            if (aFj1zSDK != null && aFj1zSDK.component2 != AFj1zSDK.AFa1ySDK.NOT_STARTED) {
                arrayList.add(aFj1zSDK);
            }
        }
        this.registerClient = arrayList.size();
        for (final AFj1zSDK aFj1zSDK2 : arrayList) {
            AFj1zSDK.AFa1ySDK aFa1ySDK = aFj1zSDK2.component2;
            int i10 = aFa1ySDK == null ? -1 : AFa1tSDK.getMediationNetwork[aFa1ySDK.ordinal()];
            if (i10 == 1) {
                AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, aFj1zSDK2.getCurrencyIso4217Code.get("source") + " referrer collected earlier", false, 4, null);
                Intrinsics.checkNotNullExpressionValue(aFj1zSDK2, "");
                AFAdRevenueData(aFj1zSDK2);
            } else if (i10 == 2) {
                aFj1zSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.w
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        AFf1wSDK.AFAdRevenueData(aFj1zSDK2, this, observable, obj);
                    }
                });
            }
        }
    }

    private final boolean equals() {
        Object obj = this.component2.AFAdRevenueData.get("referrers");
        List list = obj instanceof List ? (List) obj : null;
        return (list != null ? list.size() : 0) < this.registerClient && !this.component2.AFAdRevenueData.containsKey("referrers");
    }

    private static boolean getRevenue(AFj1zSDK aFj1zSDK) {
        Object obj = aFj1zSDK.getCurrencyIso4217Code.get("click_ts");
        Long l10 = obj instanceof Long ? (Long) obj : null;
        if (l10 != null) {
            if (System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l10.longValue()) < TimeUnit.DAYS.toMillis(1L)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.appsflyer.internal.AFe1bSDK, com.appsflyer.internal.AFe1uSDK
    public final boolean AFAdRevenueData() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1bSDK
    /* JADX INFO: renamed from: a_ */
    protected final boolean mo18861a_() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1bSDK
    public final /* bridge */ /* synthetic */ AppsFlyerRequestListener component1() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1bSDK
    protected final boolean copy() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1bSDK, com.appsflyer.internal.AFe1uSDK
    public final AFe1rSDK getMediationNetwork() {
        AFe1rSDK aFe1rSDK = AFe1rSDK.FAILURE;
        try {
            AFe1rSDK mediationNetwork = super.getMediationNetwork();
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            try {
                AFh1uSDK aFh1uSDK = this.toString;
                int i10 = this.AFInAppEventType;
                if (i10 <= 0 || i10 > 2) {
                    AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i10))));
                } else {
                    int i11 = i10 - 1;
                    aFh1uSDK.component2[i11] = System.currentTimeMillis();
                    long j10 = aFh1uSDK.areAllFieldsValid[i11];
                    if (j10 != 0) {
                        long[] jArr = aFh1uSDK.component4;
                        jArr[i11] = aFh1uSDK.component2[i11] - j10;
                        aFh1uSDK.getMonetizationNetwork.put("net", jArr);
                    } else {
                        StringBuilder sb2 = new StringBuilder("Metrics: ddlStart[");
                        sb2.append(i11);
                        sb2.append("] ts is missing");
                        AFLogger.afInfoLog(sb2.toString());
                    }
                }
                int i12 = AFa1tSDK.getCurrencyIso4217Code[mediationNetwork.ordinal()];
                if (i12 != 1) {
                    if (i12 != 2) {
                        return mediationNetwork;
                    }
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1cSDK aFg1cSDK = AFg1cSDK.DDL;
                    ResponseNetwork responseNetwork = ((AFe1bSDK) this).component4;
                    AFg1hSDK.d$default(aFLogger, aFg1cSDK, "Error occurred. Server response code = " + (responseNetwork != null ? Integer.valueOf(responseNetwork.getStatusCode()) : null), false, 4, null);
                    DeepLinkResult deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
                    this.toString.getMediationNetwork(deepLinkResult, this.copydefault.component3);
                    this.copydefault.getCurrencyIso4217Code(deepLinkResult);
                    return mediationNetwork;
                }
                ResponseNetwork responseNetwork2 = ((AFe1bSDK) this).component4;
                Intrinsics.m34619d(responseNetwork2);
                Object body = responseNetwork2.getBody();
                Intrinsics.checkNotNullExpressionValue(body, "");
                DdlResponse ddlResponse = (DdlResponse) body;
                DeepLink deepLink = ddlResponse.deepLink;
                if (deepLink != null) {
                    DeepLinkResult deepLinkResult2 = new DeepLinkResult(deepLink, null);
                    this.toString.getMediationNetwork(deepLinkResult2, this.copydefault.component3);
                    this.copydefault.getCurrencyIso4217Code(deepLinkResult2);
                    return mediationNetwork;
                }
                if (this.AFInAppEventType > 1 || !ddlResponse.getSecondPing() || !equals()) {
                    DeepLinkResult deepLinkResult3 = new DeepLinkResult(null, null);
                    this.toString.getMediationNetwork(deepLinkResult3, this.copydefault.component3);
                    this.copydefault.getCurrencyIso4217Code(deepLinkResult3);
                    return mediationNetwork;
                }
                AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Waiting for referrers...", false, 4, null);
                this.AFLogger.await();
                AFh1uSDK aFh1uSDK2 = this.toString;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j11 = aFh1uSDK2.component2[0];
                if (j11 != 0) {
                    aFh1uSDK2.getMonetizationNetwork.put("rfr_wait", Long.valueOf(jCurrentTimeMillis - j11));
                } else {
                    AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
                }
                if (this.AFInAppEventParameterName != this.registerClient) {
                    return getMediationNetwork();
                }
                DeepLinkResult deepLinkResult4 = new DeepLinkResult(null, null);
                this.toString.getMediationNetwork(deepLinkResult4, this.copydefault.component3);
                this.copydefault.getCurrencyIso4217Code(deepLinkResult4);
                return AFe1rSDK.SUCCESS;
            } catch (Exception e10) {
                e = e10;
                aFe1rSDK = mediationNetwork;
                Throwable cause = e.getCause();
                if (cause instanceof InterruptedException ? true : cause instanceof InterruptedIOException) {
                    AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", new TimeoutException());
                    AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Timeout, didn't manage to find deferred deeplink after " + this.AFInAppEventType + " attempt(s) within " + this.copydefault.component3 + " milliseconds", false, 4, null);
                    DeepLinkResult deepLinkResult5 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
                    this.toString.getMediationNetwork(deepLinkResult5, this.copydefault.component3);
                    this.copydefault.getCurrencyIso4217Code(deepLinkResult5);
                    return AFe1rSDK.TIMEOUT;
                }
                if (cause instanceof IOException) {
                    AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Http Exception: the request was not sent to the server", false, 4, null);
                    DeepLinkResult deepLinkResult6 = new DeepLinkResult(null, DeepLinkResult.Error.NETWORK);
                    this.toString.getMediationNetwork(deepLinkResult6, this.copydefault.component3);
                    this.copydefault.getCurrencyIso4217Code(deepLinkResult6);
                    return aFe1rSDK;
                }
                AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Unexpected Exception: " + e, false, 4, null);
                DeepLinkResult deepLinkResult7 = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                this.toString.getMediationNetwork(deepLinkResult7, this.copydefault.component3);
                this.copydefault.getCurrencyIso4217Code(deepLinkResult7);
                return aFe1rSDK;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private final void AFAdRevenueData(AFj1zSDK aFj1zSDK) {
        if (!getRevenue(aFj1zSDK)) {
            int i10 = this.AFInAppEventParameterName + 1;
            this.AFInAppEventParameterName = i10;
            if (i10 == this.registerClient) {
                this.AFLogger.countDown();
                return;
            }
            return;
        }
        this.AFKeystoreWrapper.add(aFj1zSDK);
        this.AFLogger.countDown();
        AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Added non-organic " + aFj1zSDK.getClass().getSimpleName(), false, 4, null);
    }

    @Override // com.appsflyer.internal.AFe1bSDK, com.appsflyer.internal.AFe1uSDK
    public final long getRevenue() {
        return this.copydefault.component3;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x014e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.appsflyer.internal.AFe1bSDK
    protected final AFd1fSDK<DdlResponse> getRevenue(String str) {
        Map mapL;
        String[] strArr;
        Intrinsics.checkNotNullParameter(str, "");
        int i10 = this.AFInAppEventType + 1;
        this.AFInAppEventType = i10;
        AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Preparing request " + i10, false, 4, null);
        Map<String, Object> map = this.component2.AFAdRevenueData;
        AFj1bSDK aFj1bSDK = null;
        Object[] objArr = 0;
        if (this.AFInAppEventType == 1) {
            map.put("is_first", Boolean.valueOf(this.hashCode.getCurrencyIso4217Code.getCurrencyIso4217Code("appsFlyerCount", 0) == 0));
            map.put("lang", Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry());
            map.put("os", Build.VERSION.RELEASE);
            map.put("type", Build.MODEL);
            map.put("request_id", AFb1iSDK.getCurrencyIso4217Code(this.hashCode.getCurrencyIso4217Code));
            AFb1uSDK aFb1uSDK = this.equals.getMonetizationNetwork;
            if (aFb1uSDK != null && (strArr = aFb1uSDK.getRevenue) != null) {
                Intrinsics.checkNotNullExpressionValue(strArr, "");
                map.put("sharing_filter", strArr);
            }
            AdvertisingIdData advertisingIdData = this.hashCode.getMediationNetwork.component2;
            Map<String, String> mapAFAdRevenueData = AFAdRevenueData(advertisingIdData != null ? new AFb1mSDK(advertisingIdData.advertisingId, advertisingIdData.isLimited) : null);
            if (mapAFAdRevenueData != null) {
                map.put("gaid", mapAFAdRevenueData);
            }
            Map<String, String> mapAFAdRevenueData2 = AFAdRevenueData(AFb1jSDK.getRevenue(this.hashCode.getRevenue.getCurrencyIso4217Code));
            if (mapAFAdRevenueData2 != null) {
                map.put("oaid", mapAFAdRevenueData2);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        map.put("timestamp", simpleDateFormat.format(new Date(jCurrentTimeMillis)));
        map.put("request_count", Integer.valueOf(this.AFInAppEventType));
        List<AFj1zSDK> list = this.AFKeystoreWrapper;
        ArrayList arrayList = new ArrayList();
        for (AFj1zSDK aFj1zSDK : list) {
            if (aFj1zSDK.component2 == AFj1zSDK.AFa1ySDK.FINISHED) {
                Object obj = aFj1zSDK.getCurrencyIso4217Code.get("referrer");
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 != null) {
                    Object obj2 = aFj1zSDK.getCurrencyIso4217Code.get("source");
                    Intrinsics.m34620e(obj2, "");
                    mapL = AbstractC7944L.m34336l(AbstractC8213r.m35247a("source", (String) obj2), AbstractC8213r.m35247a("value", str2));
                } else {
                    mapL = null;
                }
            } else {
                mapL = null;
            }
            if (mapL != null) {
                arrayList.add(mapL);
            }
        }
        if (!arrayList.isEmpty()) {
            map.put("referrers", arrayList);
        }
        AFa1pSDK aFa1pSDK = this.component2;
        AFj1kSDK aFj1kSDK = new AFj1kSDK(this.hashCode, aFj1bSDK, 2, objArr == true ? 1 : 0);
        String monetizationNetwork = ((AFe1bSDK) this).component1.getMonetizationNetwork();
        Object obj3 = this.component2.AFAdRevenueData.get("timestamp");
        Intrinsics.m34620e(obj3, "");
        aFa1pSDK.component3 = aFj1kSDK.getCurrencyIso4217Code(monetizationNetwork, (String) obj3);
        AFh1uSDK aFh1uSDK = this.toString;
        int i11 = this.AFInAppEventType;
        if (i11 > 0 && i11 <= 2) {
            int i12 = i11 - 1;
            aFh1uSDK.areAllFieldsValid[i12] = System.currentTimeMillis();
            if (i12 == 0) {
                long j10 = aFh1uSDK.component1;
                if (j10 != 0) {
                    aFh1uSDK.getMonetizationNetwork.put("from_fg", Long.valueOf(aFh1uSDK.areAllFieldsValid[i12] - j10));
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
            }
        } else {
            AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i11))));
        }
        AFd1fSDK<DdlResponse> currencyIso4217Code = ((AFe1bSDK) this).component3.getCurrencyIso4217Code(this.component2);
        Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
        return currencyIso4217Code;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFj1zSDK aFj1zSDK, AFf1wSDK aFf1wSDK, Observable observable, Object obj) {
        Intrinsics.checkNotNullParameter(aFf1wSDK, "");
        AFg1hSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, aFj1zSDK.getCurrencyIso4217Code.get("source") + " referrer collected via observer", false, 4, null);
        Intrinsics.m34620e(observable, "");
        aFf1wSDK.AFAdRevenueData((AFj1zSDK) observable);
    }

    private static Map<String, String> AFAdRevenueData(AFb1mSDK aFb1mSDK) {
        String str;
        if (aFb1mSDK == null || (str = aFb1mSDK.getRevenue) == null) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(str, "");
        Boolean bool = aFb1mSDK.getMonetizationNetwork;
        if (bool == null || !bool.booleanValue()) {
            return AbstractC7944L.m34336l(AbstractC8213r.m35247a("type", "unhashed"), AbstractC8213r.m35247a("value", str));
        }
        return null;
    }
}
