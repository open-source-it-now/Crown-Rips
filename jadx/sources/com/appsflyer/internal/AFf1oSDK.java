package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u001b\u0010\u000b\u001a\u00020\r8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\r8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016"}, m34231d2 = {"Lcom/appsflyer/internal/AFf1oSDK;", "", "Lcom/appsflyer/internal/AFc1kSDK;", "p0", "Lcom/appsflyer/internal/AFf1pSDK;", "p1", "Lcom/appsflyer/internal/AFc1gSDK;", "p2", "<init>", "(Lcom/appsflyer/internal/AFc1kSDK;Lcom/appsflyer/internal/AFf1pSDK;Lcom/appsflyer/internal/AFc1gSDK;)V", "", "getRevenue", "()J", "", "getMonetizationNetwork", "()Z", "Lcom/appsflyer/internal/AFc1kSDK;", "AFAdRevenueData", "Lkotlin/Lazy;", "getCurrencyIso4217Code", "getMediationNetwork", "Lcom/appsflyer/internal/AFc1gSDK;", "Lcom/appsflyer/internal/AFf1pSDK;", "AFa1zSDK"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class AFf1oSDK {
    private static final long component4 = TimeUnit.HOURS.toSeconds(24);

    /* JADX INFO: renamed from: AFAdRevenueData, reason: from kotlin metadata */
    private final Lazy getRevenue;
    private final AFf1pSDK getCurrencyIso4217Code;

    /* JADX INFO: renamed from: getMediationNetwork, reason: from kotlin metadata */
    private final AFc1gSDK AFAdRevenueData;

    /* JADX INFO: renamed from: getMonetizationNetwork, reason: from kotlin metadata */
    private final Lazy getMediationNetwork;

    /* JADX INFO: renamed from: getRevenue, reason: from kotlin metadata */
    private final AFc1kSDK getMonetizationNetwork;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1oSDK$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"", "getMediationNetwork", "()Ljava/lang/Boolean;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42301 extends AbstractC8033o implements Function0<Boolean> {
        C42301() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFf1oSDK.this.getMonetizationNetwork.getMonetizationNetwork("com.appsflyer.rc.sandbox")));
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFf1oSDK$5 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"", "getCurrencyIso4217Code", "()Ljava/lang/Boolean;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42315 extends AbstractC8033o implements Function0<Boolean> {
        C42315() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(Boolean.parseBoolean(AFf1oSDK.this.getMonetizationNetwork.getMonetizationNetwork("com.appsflyer.rc.staging")));
        }
    }

    public AFf1oSDK(AFc1kSDK aFc1kSDK, AFf1pSDK aFf1pSDK, AFc1gSDK aFc1gSDK) {
        Intrinsics.checkNotNullParameter(aFc1kSDK, "");
        Intrinsics.checkNotNullParameter(aFf1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        this.getMonetizationNetwork = aFc1kSDK;
        this.getCurrencyIso4217Code = aFf1pSDK;
        this.AFAdRevenueData = aFc1gSDK;
        this.getRevenue = AbstractC8202g.m35228a(new C42301());
        this.getMediationNetwork = AbstractC8202g.m35228a(new C42315());
    }

    public final boolean AFAdRevenueData() {
        return ((Boolean) this.getRevenue.getValue()).booleanValue();
    }

    public final boolean getCurrencyIso4217Code() {
        return ((Boolean) this.getMediationNetwork.getValue()).booleanValue();
    }

    public final boolean getMonetizationNetwork() {
        AFi1zSDK aFi1zSDK;
        if (this.AFAdRevenueData.hashCode == null) {
            AFg1hSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.REMOTE_CONTROL, "Cold start - fetching config", false, 4, null);
            return true;
        }
        AFh1cSDK aFh1cSDK = this.getCurrencyIso4217Code.AFAdRevenueData;
        if (aFh1cSDK == null) {
            AFg1hSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.REMOTE_CONTROL, "active config is missing - fetching from CDN", false, 4, null);
            return true;
        }
        AFh1aSDK aFh1aSDK = aFh1cSDK.getMediationNetwork;
        boolean monetizationNetwork = (aFh1aSDK == null || (aFi1zSDK = aFh1aSDK.AFAdRevenueData) == null) ? false : aFi1zSDK.getMonetizationNetwork();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AFf1pSDK aFf1pSDK = this.getCurrencyIso4217Code;
        return monetizationNetwork || jCurrentTimeMillis - aFf1pSDK.getRevenue > TimeUnit.SECONDS.toMillis(aFf1pSDK.getMediationNetwork);
    }

    public final long getRevenue() {
        Object objM35233b;
        String monetizationNetwork = this.getMonetizationNetwork.getMonetizationNetwork("com.appsflyer.rc.cache.max-age-fallback");
        if (monetizationNetwork == null) {
            return component4;
        }
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(Long.valueOf(Long.parseLong(monetizationNetwork)));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        Throwable thM35235d = C8208m.m35235d(objM35233b);
        if (thM35235d != null) {
            AFLogger.afErrorLog("Can't read maxAgeFallback from Manifest: " + thM35235d.getMessage(), thM35235d);
            objM35233b = Long.valueOf(component4);
        }
        return ((Number) objM35233b).longValue();
    }
}
