package com.appsflyer.internal;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.appsflyer.AFLogger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1wSDK implements AFd1xSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int copy = 1;
    private static int copydefault = 0;
    private static int equals = 400809482;
    private final Lazy AFAdRevenueData;
    private final Lazy areAllFieldsValid;
    private final String component1;
    private final Lazy component2;
    private AFd1xSDK.AFa1tSDK component3;
    private final Lazy component4;
    private final Lazy getCurrencyIso4217Code;
    private AFd1zSDK getMediationNetwork;
    private final Lazy getMonetizationNetwork;
    private final Lazy getRevenue;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/internal/AFd1ySDK;", "getMediationNetwork", "()Lcom/appsflyer/internal/AFd1ySDK;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42121 extends AbstractC8033o implements Function0<AFd1ySDK> {
        C42121() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final AFd1ySDK invoke() {
            AFc1fSDK aFc1fSDKRegisterClient = AFd1wSDK.getMonetizationNetwork(AFd1wSDK.this).registerClient();
            Intrinsics.checkNotNullExpressionValue(aFc1fSDKRegisterClient, "");
            return new AFd1ySDK(aFc1fSDKRegisterClient);
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$10 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/internal/AFf1kSDK;", "getRevenue", "()Lcom/appsflyer/internal/AFf1kSDK;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C421310 extends AbstractC8033o implements Function0<AFf1kSDK> {
        C421310() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final AFf1kSDK invoke() {
            AFf1kSDK aFf1kSDKAFInAppEventParameterName = AFd1wSDK.getMonetizationNetwork(AFd1wSDK.this).AFInAppEventParameterName();
            Intrinsics.checkNotNullExpressionValue(aFf1kSDKAFInAppEventParameterName, "");
            return aFf1kSDKAFInAppEventParameterName;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/internal/AFc1kSDK;", "AFAdRevenueData", "()Lcom/appsflyer/internal/AFc1kSDK;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42142 extends AbstractC8033o implements Function0<AFc1kSDK> {
        C42142() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final AFc1kSDK invoke() {
            AFc1kSDK aFc1kSDKAFAdRevenueData = AFd1wSDK.getMonetizationNetwork(AFd1wSDK.this).AFAdRevenueData();
            Intrinsics.checkNotNullExpressionValue(aFc1kSDKAFAdRevenueData, "");
            return aFc1kSDKAFAdRevenueData;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$3 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/internal/AFf1mSDK;", "getRevenue", "()Lcom/appsflyer/internal/AFf1mSDK;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42153 extends AbstractC8033o implements Function0<AFf1mSDK> {
        C42153() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final AFf1mSDK invoke() {
            AFf1mSDK aFf1mSDKComponent3 = AFd1wSDK.getMonetizationNetwork(AFd1wSDK.this).component3();
            Intrinsics.checkNotNullExpressionValue(aFf1mSDKComponent3, "");
            return aFf1mSDKComponent3;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$4 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/internal/AFc1jSDK;", "getMediationNetwork", "()Lcom/appsflyer/internal/AFc1jSDK;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42164 extends AbstractC8033o implements Function0<AFc1jSDK> {
        C42164() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final AFc1jSDK invoke() {
            AFc1jSDK mediationNetwork = AFd1wSDK.getMonetizationNetwork(AFd1wSDK.this).getMediationNetwork();
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            return mediationNetwork;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$5 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Ljava/util/concurrent/ExecutorService;", "AFAdRevenueData", "()Ljava/util/concurrent/ExecutorService;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42175 extends AbstractC8033o implements Function0<ExecutorService> {
        C42175() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            ExecutorService currencyIso4217Code = AFd1wSDK.getMonetizationNetwork(AFd1wSDK.this).getCurrencyIso4217Code();
            Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
            return currencyIso4217Code;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFd1wSDK$7 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Lcom/appsflyer/internal/AFd1uSDK;", "getRevenue", "()Lcom/appsflyer/internal/AFd1uSDK;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42187 extends AbstractC8033o implements Function0<AFd1uSDK> {
        C42187() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getRevenue, reason: merged with bridge method [inline-methods] */
        public final AFd1uSDK invoke() {
            return new AFd1uSDK(AFd1wSDK.this.AFAdRevenueData());
        }
    }

    public AFd1wSDK(AFd1zSDK aFd1zSDK) {
        Intrinsics.checkNotNullParameter(aFd1zSDK, "");
        this.getMediationNetwork = aFd1zSDK;
        this.getRevenue = AbstractC8202g.m35228a(new C42153());
        this.AFAdRevenueData = AbstractC8202g.m35228a(new C42142());
        this.getCurrencyIso4217Code = AbstractC8202g.m35228a(new C42164());
        this.getMonetizationNetwork = AbstractC8202g.m35228a(new C421310());
        this.component4 = AbstractC8202g.m35228a(new C42175());
        this.component1 = "6.18.0";
        this.component2 = AbstractC8202g.m35228a(new C42121());
        this.areAllFieldsValid = AbstractC8202g.m35228a(new C42187());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFd1wSDK aFd1wSDK, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(aFd1wSDK, "");
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1bSDK aFh1bSDK = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{aFd1wSDK}, 1447743159, -1447743158, System.identityHashCode(aFd1wSDK));
        if (aFh1bSDK != null) {
            copy = (copydefault + 35) % 128;
            if (aFd1wSDK.getMonetizationNetwork(aFh1bSDK)) {
                aFd1wSDK.AFAdRevenueData().getCurrencyIso4217Code(th, str);
            }
        }
        copydefault = (copy + 7) % 128;
    }

    private final AFc1jSDK areAllFieldsValid() {
        copydefault = (copy + 45) % 128;
        AFc1jSDK aFc1jSDK = (AFc1jSDK) this.getCurrencyIso4217Code.getValue();
        int i10 = copydefault + 81;
        copy = i10 % 128;
        if (i10 % 2 != 0) {
            return aFc1jSDK;
        }
        throw null;
    }

    private final AFf1kSDK component1() {
        copydefault = (copy + 11) % 128;
        AFf1kSDK aFf1kSDK = (AFf1kSDK) this.getMonetizationNetwork.getValue();
        int i10 = copydefault + 103;
        copy = i10 % 128;
        if (i10 % 2 != 0) {
            return aFf1kSDK;
        }
        throw null;
    }

    private final ExecutorService component2() {
        return (ExecutorService) getCurrencyIso4217Code(new Object[]{this}, -1790300569, 1790300573, System.identityHashCode(this));
    }

    private final AFh1bSDK component3() {
        return (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
    }

    private AFd1vSDK component4() {
        int i10 = copy + 119;
        copydefault = i10 % 128;
        int i11 = i10 % 2;
        AFd1vSDK aFd1vSDK = (AFd1vSDK) this.areAllFieldsValid.getValue();
        if (i11 != 0) {
            int i12 = 28 / 0;
        }
        int i13 = copy + 73;
        copydefault = i13 % 128;
        if (i13 % 2 == 0) {
            return aFd1vSDK;
        }
        throw null;
    }

    private final synchronized void copy() {
        boolean monetizationNetwork;
        try {
            copy = (copydefault + 39) % 128;
            AFh1bSDK aFh1bSDK = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
            if (aFh1bSDK != null) {
                if (aFh1bSDK.AFAdRevenueData == -1) {
                    areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_to_server_window");
                } else if (areAllFieldsValid().getMediationNetwork("af_send_exc_to_server_window", -1L) == -1) {
                    copy = (copydefault + 57) % 128;
                    getCurrencyIso4217Code(aFh1bSDK);
                }
                monetizationNetwork = getMonetizationNetwork(aFh1bSDK);
            } else {
                monetizationNetwork = false;
            }
            AFd1xSDK.AFa1tSDK aFa1tSDK = this.component3;
            if (aFa1tSDK != null) {
                aFa1tSDK.onConfigurationChanged(monetizationNetwork);
                copydefault = (copy + 35) % 128;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:75:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0154 A[Catch: all -> 0x001a, TryCatch #1 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x0027, B:11:0x0035, B:14:0x0053, B:16:0x0064, B:18:0x006b, B:20:0x007d, B:22:0x0089, B:24:0x008d, B:26:0x009f, B:28:0x00a9, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:36:0x00c9, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:44:0x00e9, B:46:0x00ef, B:48:0x00f5, B:50:0x00fb, B:52:0x00fe, B:58:0x0107, B:60:0x0117, B:62:0x011b, B:64:0x0121, B:66:0x0131, B:68:0x0135, B:74:0x0144, B:82:0x01b7, B:84:0x01bb, B:86:0x01cb, B:87:0x01cf, B:76:0x0154, B:78:0x0172, B:79:0x018e, B:71:0x013c, B:56:0x0105, B:80:0x019f, B:81:0x01a7, B:8:0x001d, B:54:0x0103), top: B:96:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0172 A[Catch: all -> 0x001a, TryCatch #1 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x0027, B:11:0x0035, B:14:0x0053, B:16:0x0064, B:18:0x006b, B:20:0x007d, B:22:0x0089, B:24:0x008d, B:26:0x009f, B:28:0x00a9, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:36:0x00c9, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:44:0x00e9, B:46:0x00ef, B:48:0x00f5, B:50:0x00fb, B:52:0x00fe, B:58:0x0107, B:60:0x0117, B:62:0x011b, B:64:0x0121, B:66:0x0131, B:68:0x0135, B:74:0x0144, B:82:0x01b7, B:84:0x01bb, B:86:0x01cb, B:87:0x01cf, B:76:0x0154, B:78:0x0172, B:79:0x018e, B:71:0x013c, B:56:0x0105, B:80:0x019f, B:81:0x01a7, B:8:0x001d, B:54:0x0103), top: B:96:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x018e A[Catch: all -> 0x001a, TryCatch #1 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0017, B:9:0x0027, B:11:0x0035, B:14:0x0053, B:16:0x0064, B:18:0x006b, B:20:0x007d, B:22:0x0089, B:24:0x008d, B:26:0x009f, B:28:0x00a9, B:30:0x00af, B:32:0x00b5, B:34:0x00bb, B:36:0x00c9, B:38:0x00cf, B:40:0x00d5, B:42:0x00db, B:44:0x00e9, B:46:0x00ef, B:48:0x00f5, B:50:0x00fb, B:52:0x00fe, B:58:0x0107, B:60:0x0117, B:62:0x011b, B:64:0x0121, B:66:0x0131, B:68:0x0135, B:74:0x0144, B:82:0x01b7, B:84:0x01bb, B:86:0x01cb, B:87:0x01cf, B:76:0x0154, B:78:0x0172, B:79:0x018e, B:71:0x013c, B:56:0x0105, B:80:0x019f, B:81:0x01a7, B:8:0x001d, B:54:0x0103), top: B:96:0x0001, inners: #0 }] */
    private final synchronized void copydefault() {
        long j10;
        Integer numValueOf;
        String str;
        String str2;
        int iIntValue;
        String value;
        Integer intOrNull;
        String value2;
        Integer intOrNull2;
        String value3;
        Integer intOrNull3;
        try {
            AFh1bSDK aFh1bSDK = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
            if (aFh1bSDK != null) {
                j10 = aFh1bSDK.getMediationNetwork;
            } else {
                copydefault = (copy + 41) % 128;
                j10 = -1;
            }
            if (j10 < TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
                AFg1hSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "TTL is already passed", false, 4, null);
                areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_to_server_window");
                AFAdRevenueData().getMediationNetwork();
                return;
            }
            AFh1bSDK aFh1bSDK2 = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
            if (aFh1bSDK2 == null) {
                areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_to_server_window");
                AFAdRevenueData().getMediationNetwork();
            } else if (getRevenue(aFh1bSDK2)) {
                AFh1bSDK aFh1bSDK3 = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
                Pair<Integer, Integer> currencyIso4217Code = null;
                if (aFh1bSDK3 != null) {
                    int i10 = copy + 65;
                    copydefault = i10 % 128;
                    if (i10 % 2 != 0) {
                        throw null;
                    }
                    String str3 = aFh1bSDK3.getMonetizationNetwork;
                    if (str3 != null) {
                        Intrinsics.checkNotNullParameter(str3, "");
                        MatchResult matchResultM34833c = new Regex("(\\d+).(\\d+).(\\d+).*").m34833c(str3);
                        if (matchResultM34833c != null) {
                            MatchGroup matchGroup = matchResultM34833c.mo34827c().get(1);
                            int iIntValue2 = ((matchGroup == null || (value3 = matchGroup.getValue()) == null || (intOrNull3 = StringsKt.toIntOrNull(value3)) == null) ? 0 : intOrNull3.intValue()) * 1000000;
                            MatchGroup matchGroup2 = matchResultM34833c.mo34827c().get(2);
                            int iIntValue3 = iIntValue2 + (((matchGroup2 == null || (value2 = matchGroup2.getValue()) == null || (intOrNull2 = StringsKt.toIntOrNull(value2)) == null) ? 0 : intOrNull2.intValue()) * 1000);
                            MatchGroup matchGroup3 = matchResultM34833c.mo34827c().get(3);
                            iIntValue = iIntValue3 + ((matchGroup3 == null || (value = matchGroup3.getValue()) == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) ? 0 : intOrNull.intValue());
                        } else {
                            iIntValue = -1;
                        }
                        numValueOf = Integer.valueOf(iIntValue);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                AFh1bSDK aFh1bSDK4 = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
                Pair<Integer, Integer> mediationNetwork = (aFh1bSDK4 == null || (str2 = aFh1bSDK4.getMonetizationNetwork) == null) ? null : AFd1pSDK.getMediationNetwork(str2);
                AFh1bSDK aFh1bSDK5 = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
                if (aFh1bSDK5 != null && (str = aFh1bSDK5.getMonetizationNetwork) != null) {
                    currencyIso4217Code = AFd1pSDK.getCurrencyIso4217Code(str);
                }
                if (numValueOf != null && numValueOf.intValue() == -1) {
                    if (mediationNetwork != null) {
                        AFAdRevenueData().AFAdRevenueData(((Number) mediationNetwork.m34239c()).intValue(), ((Number) mediationNetwork.m34240d()).intValue());
                    } else if (currencyIso4217Code != null) {
                        AFAdRevenueData().AFAdRevenueData(((Number) currencyIso4217Code.m34239c()).intValue(), ((Number) currencyIso4217Code.m34240d()).intValue());
                    } else {
                        areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_to_server_window");
                        AFAdRevenueData().getMediationNetwork();
                    }
                } else if (mediationNetwork == null) {
                    AFAdRevenueData().getRevenue(this.component1);
                } else if (mediationNetwork != null) {
                    AFAdRevenueData().AFAdRevenueData(((Number) mediationNetwork.m34239c()).intValue(), ((Number) mediationNetwork.m34240d()).intValue());
                } else if (currencyIso4217Code != null) {
                    AFAdRevenueData().AFAdRevenueData(((Number) currencyIso4217Code.m34239c()).intValue(), ((Number) currencyIso4217Code.m34240d()).intValue());
                } else {
                    areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_to_server_window");
                    AFAdRevenueData().getMediationNetwork();
                }
            } else {
                copydefault = (copy + 109) % 128;
                areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_to_server_window");
                AFAdRevenueData().getMediationNetwork();
            }
            AFd1xSDK.AFa1tSDK aFa1tSDK = this.component3;
            if (aFa1tSDK != null) {
                AFh1bSDK aFh1bSDK6 = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
                aFa1tSDK.onConfigurationChanged(aFh1bSDK6 != null ? getMonetizationNetwork(aFh1bSDK6) : false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void equals() {
        AFh1bSDK aFh1bSDK = (AFh1bSDK) getCurrencyIso4217Code(new Object[]{this}, 1447743159, -1447743158, System.identityHashCode(this));
        if (aFh1bSDK != null) {
            copydefault = (copy + 69) % 128;
            if (!getMediationNetwork(aFh1bSDK)) {
                AFg1hSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
                return;
            }
            String monetizationNetwork = component1().getMonetizationNetwork();
            if (monetizationNetwork != null) {
                String string = new JSONObject((Map) getCurrencyIso4217Code(new Object[]{AFAdRevenueData(aFh1bSDK), AFAdRevenueData().AFAdRevenueData()}, -1431128038, 1431128041, (int) System.currentTimeMillis())).toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                getCurrencyIso4217Code(string, monetizationNetwork);
                int i10 = copy + 33;
                copydefault = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 40 / 0;
                }
            }
        }
    }

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i10, int i11, int i12) {
        int i13 = ~((~i10) | i11);
        int i14 = (i10 * 71) + (i11 * (-69)) + (((~(i11 | i12)) | i13) * (-140)) + ((~(i10 | i11 | i12)) * 70) + (((~(i10 | i12)) | (~((~i11) | i10)) | i13) * 70);
        if (i14 == 1) {
            return AFAdRevenueData(objArr);
        }
        if (i14 != 2) {
            if (i14 != 3) {
                return i14 != 4 ? getCurrencyIso4217Code(objArr) : getRevenue(objArr);
            }
            return getMonetizationNetwork(objArr);
        }
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        AFh1bSDK aFh1bSDK = (AFh1bSDK) objArr[1];
        long jCurrentTimeMillis = System.currentTimeMillis();
        long mediationNetwork = aFd1wSDK.areAllFieldsValid().getMediationNetwork("af_send_exc_to_server_window", -1L);
        if (aFh1bSDK.getMediationNetwork < TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)) {
            int i15 = copydefault + 117;
            copy = i15 % 128;
            return Boolean.valueOf(i15 % 2 == 0);
        }
        if (mediationNetwork != -1) {
            copy = (copydefault + 95) % 128;
            if (mediationNetwork >= jCurrentTimeMillis) {
                return Boolean.valueOf(aFd1wSDK.getRevenue(aFh1bSDK));
            }
        }
        return Boolean.FALSE;
    }

    private final AFc1kSDK getMediationNetwork() {
        copydefault = (copy + 31) % 128;
        AFc1kSDK aFc1kSDK = (AFc1kSDK) this.AFAdRevenueData.getValue();
        int i10 = copydefault + 53;
        copy = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 91 / 0;
        }
        return aFc1kSDK;
    }

    public static final /* synthetic */ AFd1zSDK getMonetizationNetwork(AFd1wSDK aFd1wSDK) {
        int i10 = copy;
        copydefault = (i10 + 113) % 128;
        AFd1zSDK aFd1zSDK = aFd1wSDK.getMediationNetwork;
        int i11 = i10 + 33;
        copydefault = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 90 / 0;
        }
        return aFd1zSDK;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        int i10 = copy + 57;
        copydefault = i10 % 128;
        int i11 = i10 % 2;
        ExecutorService executorService = (ExecutorService) aFd1wSDK.component4.getValue();
        if (i11 != 0) {
            int i12 = 65 / 0;
        }
        return executorService;
    }

    /* JADX INFO: renamed from: a */
    private static void m18856a(int i10, int i11, boolean z10, int i12, String str, Object[] objArr) {
        $11 = ($10 + 29) % 128;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFk1jSDK aFk1jSDK = new AFk1jSDK();
        char[] cArr2 = new char[i12];
        aFk1jSDK.getMonetizationNetwork = 0;
        while (true) {
            int i13 = aFk1jSDK.getMonetizationNetwork;
            if (i13 >= i12) {
                break;
            }
            $11 = ($10 + 97) % 128;
            char c10 = cArr[i13];
            aFk1jSDK.getMediationNetwork = c10;
            char c11 = (char) (c10 + i10);
            cArr2[i13] = c11;
            cArr2[i13] = (char) (c11 - ((int) (((long) equals) ^ 4333921468659523104L)));
            aFk1jSDK.getMonetizationNetwork = i13 + 1;
        }
        if (i11 > 0) {
            $11 = ($10 + 121) % 128;
            aFk1jSDK.AFAdRevenueData = i11;
            char[] cArr3 = new char[i12];
            System.arraycopy(cArr2, 0, cArr3, 0, i12);
            int i14 = aFk1jSDK.AFAdRevenueData;
            System.arraycopy(cArr3, 0, cArr2, i12 - i14, i14);
            int i15 = aFk1jSDK.AFAdRevenueData;
            System.arraycopy(cArr3, i15, cArr2, 0, i12 - i15);
        }
        if (z10) {
            char[] cArr4 = new char[i12];
            aFk1jSDK.getMonetizationNetwork = 0;
            while (true) {
                int i16 = aFk1jSDK.getMonetizationNetwork;
                if (i16 >= i12) {
                    break;
                }
                cArr4[i16] = cArr2[(i12 - i16) - 1];
                aFk1jSDK.getMonetizationNetwork = i16 + 1;
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1wSDK aFd1wSDK) {
        copy = (copydefault + 111) % 128;
        Intrinsics.checkNotNullParameter(aFd1wSDK, "");
        aFd1wSDK.equals();
        int i10 = copy + 117;
        copydefault = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private final AFf1mSDK getMonetizationNetwork() {
        copy = (copydefault + 45) % 128;
        AFf1mSDK aFf1mSDK = (AFf1mSDK) this.getRevenue.getValue();
        copy = (copydefault + 77) % 128;
        return aFf1mSDK;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getRevenue() {
        copy = (copydefault + 47) % 128;
        ((ExecutorService) getCurrencyIso4217Code(new Object[]{this}, -1790300569, 1790300573, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.s
            @Override // java.lang.Runnable
            public final void run() {
                AFd1wSDK.getCurrencyIso4217Code(this.f17119a);
            }
        });
        copy = (copydefault + 51) % 128;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMonetizationNetwork(AFd1xSDK.AFa1tSDK aFa1tSDK) {
        int i10 = copy + 57;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            this.component3 = aFa1tSDK;
            ((ExecutorService) getCurrencyIso4217Code(new Object[]{this}, -1790300569, 1790300573, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.t
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1wSDK.AFAdRevenueData(this.f17120a);
                }
            });
            int i11 = copy + 121;
            copydefault = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 69 / 0;
                return;
            }
            return;
        }
        this.component3 = aFa1tSDK;
        ((ExecutorService) getCurrencyIso4217Code(new Object[]{this}, -1790300569, 1790300573, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.t
            @Override // java.lang.Runnable
            public final void run() {
                AFd1wSDK.AFAdRevenueData(this.f17120a);
            }
        });
        throw null;
    }

    private final boolean getRevenue(AFh1bSDK aFh1bSDK) {
        new AFd1rSDK();
        String str = this.component1;
        String str2 = aFh1bSDK.getMonetizationNetwork;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean revenue = AFd1rSDK.getRevenue(str, str2);
        copy = (copydefault + 107) % 128;
        return revenue;
    }

    private final boolean getMediationNetwork(AFh1bSDK aFh1bSDK) {
        int currencyIso4217Code;
        int i10 = copydefault + 109;
        copy = i10 % 128;
        if (i10 % 2 != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long mediationNetwork = areAllFieldsValid().getMediationNetwork("af_send_exc_to_server_window", -1L);
            if (aFh1bSDK.getMediationNetwork < TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)) {
                copydefault = (copy + 47) % 128;
                return false;
            }
            if (mediationNetwork != -1 && mediationNetwork >= jCurrentTimeMillis && (currencyIso4217Code = areAllFieldsValid().getCurrencyIso4217Code("af_send_exc_min", -1)) != -1) {
                copy = (copydefault + 71) % 128;
                if (AFAdRevenueData().getRevenue() >= currencyIso4217Code) {
                    return getRevenue(aFh1bSDK);
                }
            }
            return false;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        areAllFieldsValid().getMediationNetwork("af_send_exc_to_server_window", -1L);
        long j10 = aFh1bSDK.getMediationNetwork;
        TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025 A[PHI: r3
  0x0025: PHI (r3v6 com.appsflyer.internal.AFh1cSDK) = (r3v5 com.appsflyer.internal.AFh1cSDK), (r3v15 com.appsflyer.internal.AFh1cSDK) binds: [B:8:0x0023, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFh1cSDK aFh1cSDK;
        AFh1aSDK aFh1aSDK;
        AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        int i10 = copy + 69;
        copydefault = i10 % 128;
        int i11 = i10 % 2;
        AFf1mSDK monetizationNetwork = aFd1wSDK.getMonetizationNetwork();
        if (i11 != 0) {
            aFh1cSDK = monetizationNetwork.getCurrencyIso4217Code.AFAdRevenueData;
            int i12 = 52 / 0;
            if (aFh1cSDK != null) {
                aFh1aSDK = aFh1cSDK.getMediationNetwork;
                if (aFh1aSDK != null) {
                    return aFh1aSDK.getCurrencyIso4217Code;
                }
            }
        } else {
            aFh1cSDK = monetizationNetwork.getCurrencyIso4217Code.AFAdRevenueData;
            if (aFh1cSDK != null) {
                aFh1aSDK = aFh1cSDK.getMediationNetwork;
                if (aFh1aSDK != null) {
                    return aFh1aSDK.getCurrencyIso4217Code;
                }
            }
        }
        int i13 = copydefault + 99;
        copy = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 96 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        final AFd1wSDK aFd1wSDK = (AFd1wSDK) objArr[0];
        final Throwable th = (Throwable) objArr[1];
        final String str = (String) objArr[2];
        copy = (copydefault + 119) % 128;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getCurrencyIso4217Code(new Object[]{aFd1wSDK}, -1790300569, 1790300573, System.identityHashCode(aFd1wSDK))).execute(new Runnable() { // from class: com.appsflyer.internal.u
            @Override // java.lang.Runnable
            public final void run() {
                AFd1wSDK.AFAdRevenueData(this.f17121a, th, str);
            }
        });
        int i10 = copydefault + 49;
        copy = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 23 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        Map map = (Map) objArr[0];
        List list = (List) objArr[1];
        copydefault = (copy + 71) % 128;
        Map mapL = AbstractC7944L.m34336l(AbstractC8213r.m35247a("deviceInfo", map), AbstractC8213r.m35247a("excs", AFd1sSDK.getMediationNetwork((List<ExceptionInfo>) list)));
        int i10 = copy + 121;
        copydefault = i10 % 128;
        if (i10 % 2 == 0) {
            return mapL;
        }
        throw null;
    }

    private final boolean getMonetizationNetwork(AFh1bSDK aFh1bSDK) {
        return ((Boolean) getCurrencyIso4217Code(new Object[]{this, aFh1bSDK}, 1535825086, -1535825084, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getCurrencyIso4217Code() {
        copydefault = (copy + 123) % 128;
        ((ExecutorService) getCurrencyIso4217Code(new Object[]{this}, -1790300569, 1790300573, System.identityHashCode(this))).execute(new Runnable() { // from class: com.appsflyer.internal.v
            @Override // java.lang.Runnable
            public final void run() {
                AFd1wSDK.getMediationNetwork(this.f17124a);
            }
        });
        copy = (copydefault + 105) % 128;
    }

    public final AFc1aSDK AFAdRevenueData() {
        int i10 = copy + 43;
        copydefault = i10 % 128;
        int i11 = i10 % 2;
        AFc1aSDK aFc1aSDK = (AFc1aSDK) this.component2.getValue();
        if (i11 != 0) {
            throw null;
        }
        copy = (copydefault + 89) % 128;
        return aFc1aSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFAdRevenueData(AFd1wSDK aFd1wSDK) {
        copy = (copydefault + 85) % 128;
        Intrinsics.checkNotNullParameter(aFd1wSDK, "");
        aFd1wSDK.copydefault();
        copy = (copydefault + 105) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrencyIso4217Code(AFd1wSDK aFd1wSDK) {
        copy = (copydefault + 25) % 128;
        Intrinsics.checkNotNullParameter(aFd1wSDK, "");
        aFd1wSDK.copy();
        copydefault = (copy + 59) % 128;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMediationNetwork(Throwable th, String str) {
        getCurrencyIso4217Code(new Object[]{this, th, str}, 1429511836, -1429511836, System.identityHashCode(this));
    }

    private final Map<String, String> AFAdRevenueData(AFh1bSDK aFh1bSDK) {
        Object[] objArr = new Object[1];
        m18856a((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 144, View.MeasureSpec.getMode(0) + 1, false, 5 - TextUtils.indexOf("", "", 0, 0), "�\ufffb\u000b\ufffa\u0007", objArr);
        Map<String, String> mapL = AbstractC7944L.m34336l(AbstractC8213r.m35247a(((String) objArr[0]).intern(), Build.BRAND), AbstractC8213r.m35247a("model", Build.MODEL), AbstractC8213r.m35247a("app_id", getMediationNetwork().getRevenue.getCurrencyIso4217Code.getPackageName()), AbstractC8213r.m35247a("p_ex", new AFa1vSDK().getRevenue()), AbstractC8213r.m35247a("api", String.valueOf(Build.VERSION.SDK_INT)), AbstractC8213r.m35247a("sdk", this.component1), AbstractC8213r.m35247a("uid", AFb1iSDK.getCurrencyIso4217Code(getMediationNetwork().getCurrencyIso4217Code)), AbstractC8213r.m35247a("exc_config", aFh1bSDK.getMonetizationNetwork()));
        copy = (copydefault + 99) % 128;
        return mapL;
    }

    private final void getCurrencyIso4217Code(AFh1bSDK aFh1bSDK) {
        int i10;
        long jCurrentTimeMillis;
        int i11 = copydefault + 13;
        copy = i11 % 128;
        if (i11 % 2 == 0) {
            i10 = aFh1bSDK.getCurrencyIso4217Code;
            jCurrentTimeMillis = System.currentTimeMillis() | TimeUnit.DAYS.toMillis(aFh1bSDK.AFAdRevenueData);
        } else {
            i10 = aFh1bSDK.getCurrencyIso4217Code;
            jCurrentTimeMillis = System.currentTimeMillis() + TimeUnit.DAYS.toMillis(aFh1bSDK.AFAdRevenueData);
        }
        AFc1jSDK aFc1jSDKAreAllFieldsValid = areAllFieldsValid();
        aFc1jSDKAreAllFieldsValid.getRevenue("af_send_exc_to_server_window", jCurrentTimeMillis);
        aFc1jSDKAreAllFieldsValid.AFAdRevenueData("af_send_exc_min", i10);
        int i12 = copy + 117;
        copydefault = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 3 / 0;
        }
    }

    private final void getCurrencyIso4217Code(String str, String str2) {
        copydefault = (copy + 97) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        component4().getMediationNetwork(bytes, AbstractC7944L.m34330f(AbstractC8213r.m35247a("Authorization", AFj1jSDK.getCurrencyIso4217Code(str, str2))), 2000);
        int i10 = copydefault + 115;
        copy = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private static Map<String, Object> getCurrencyIso4217Code(Map<String, ? extends Object> map, List<ExceptionInfo> list) {
        return (Map) getCurrencyIso4217Code(new Object[]{map, list}, -1431128038, 1431128041, (int) System.currentTimeMillis());
    }
}
