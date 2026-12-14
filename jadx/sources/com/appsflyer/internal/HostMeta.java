package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.appsflyer.internal.AFe1zSDK, reason: from toString */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002H×\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014"}, m34231d2 = {"Lcom/appsflyer/internal/AFe1zSDK;", "", "", "p0", "p1", "Lcom/appsflyer/internal/AFe1sSDK;", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/appsflyer/internal/AFe1sSDK;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "getMonetizationNetwork", "Lcom/appsflyer/internal/AFe1sSDK;", "getRevenue", "Ljava/lang/String;", "AFAdRevenueData", "getCurrencyIso4217Code", "getMediationNetwork"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final /* data */ class HostMeta {

    /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: from kotlin metadata and from toString */
    public final String prefix;

    /* JADX INFO: renamed from: getMonetizationNetwork, reason: from kotlin metadata and from toString */
    public final AFe1sSDK method;

    /* JADX INFO: renamed from: getRevenue, reason: from kotlin metadata and from toString */
    public final String name;

    public HostMeta(String str, String str2, AFe1sSDK aFe1sSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aFe1sSDK, "");
        this.name = str;
        this.prefix = str2;
        this.method = aFe1sSDK;
    }

    public final boolean equals(Object p10) {
        if (this == p10) {
            return true;
        }
        if (!(p10 instanceof HostMeta)) {
            return false;
        }
        HostMeta hostMeta = (HostMeta) p10;
        return Intrinsics.m34617b(this.name, hostMeta.name) && Intrinsics.m34617b(this.prefix, hostMeta.prefix) && this.method == hostMeta.method;
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.prefix;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.method.hashCode();
    }

    public final String toString() {
        return "HostMeta(name=" + this.name + ", prefix=" + this.prefix + ", method=" + this.method + ")";
    }
}
