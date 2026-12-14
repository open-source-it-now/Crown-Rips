package com.appsflyer.internal;

import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, m34231d2 = {"Lcom/appsflyer/internal/AFb1iSDK;", "", "<init>", "()V", "Lcom/appsflyer/internal/AFc1jSDK;", "p0", "", "getCurrencyIso4217Code", "(Lcom/appsflyer/internal/AFc1jSDK;)Ljava/lang/String;", "p1", "", "(Ljava/lang/String;Lcom/appsflyer/internal/AFc1jSDK;)V", "AFAdRevenueData", "Ljava/lang/String;"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public final class AFb1iSDK {
    private static String AFAdRevenueData;
    public static final AFb1iSDK INSTANCE = new AFb1iSDK();

    private AFb1iSDK() {
    }

    public static final synchronized void getCurrencyIso4217Code(String p10, AFc1jSDK p11) {
        Intrinsics.checkNotNullParameter(p10, "");
        Intrinsics.checkNotNullParameter(p11, "");
        AFAdRevenueData = p10;
        p11.getRevenue("CUSTOM_INSTALL_ID_APPLIED", true);
        p11.getMediationNetwork("AF_INSTALLATION", p10);
    }

    public static final synchronized String getCurrencyIso4217Code(AFc1jSDK p10) {
        String str;
        try {
            Intrinsics.checkNotNullParameter(p10, "");
            if (AFAdRevenueData == null) {
                String revenue = p10.getRevenue("AF_INSTALLATION", (String) null);
                if (revenue == null) {
                    revenue = System.currentTimeMillis() + "-" + Math.abs(new SecureRandom().nextLong());
                    p10.getMediationNetwork("AF_INSTALLATION", revenue);
                }
                AFAdRevenueData = revenue;
            }
            str = AFAdRevenueData;
            Intrinsics.m34619d(str);
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }
}
