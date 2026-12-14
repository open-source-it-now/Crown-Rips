package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzch {
    public zzch() {
        new ConcurrentHashMap();
        zzb();
    }

    public static final Set zza(Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzvs.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzvs.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzvs.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzvs.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzvs.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return AbstractC7953V.m34364e();
        }
    }

    private static final Map zzb() {
        Map mapM = AbstractC7944L.m34337m(AbstractC8213r.m35247a(0, zzvs.NET_CAPABILITY_MMS), AbstractC8213r.m35247a(1, zzvs.NET_CAPABILITY_SUPL), AbstractC8213r.m35247a(2, zzvs.NET_CAPABILITY_DUN), AbstractC8213r.m35247a(3, zzvs.NET_CAPABILITY_FOTA), AbstractC8213r.m35247a(4, zzvs.NET_CAPABILITY_IMS), AbstractC8213r.m35247a(5, zzvs.NET_CAPABILITY_CBS), AbstractC8213r.m35247a(6, zzvs.NET_CAPABILITY_WIFI_P2P), AbstractC8213r.m35247a(7, zzvs.NET_CAPABILITY_IA), AbstractC8213r.m35247a(8, zzvs.NET_CAPABILITY_RCS), AbstractC8213r.m35247a(9, zzvs.NET_CAPABILITY_XCAP), AbstractC8213r.m35247a(10, zzvs.NET_CAPABILITY_EIMS), AbstractC8213r.m35247a(11, zzvs.NET_CAPABILITY_NOT_METERED), AbstractC8213r.m35247a(12, zzvs.NET_CAPABILITY_INTERNET), AbstractC8213r.m35247a(13, zzvs.NET_CAPABILITY_NOT_RESTRICTED), AbstractC8213r.m35247a(14, zzvs.NET_CAPABILITY_TRUSTED), AbstractC8213r.m35247a(15, zzvs.NET_CAPABILITY_NOT_VPN));
        int i10 = Build.VERSION.SDK_INT;
        mapM.put(17, zzvs.NET_CAPABILITY_CAPTIVE_PORTAL);
        mapM.put(16, zzvs.NET_CAPABILITY_VALIDATED);
        mapM.put(18, zzvs.NET_CAPABILITY_NOT_ROAMING);
        mapM.put(19, zzvs.NET_CAPABILITY_FOREGROUND);
        mapM.put(20, zzvs.NET_CAPABILITY_NOT_CONGESTED);
        mapM.put(21, zzvs.NET_CAPABILITY_NOT_SUSPENDED);
        mapM.put(23, zzvs.NET_CAPABILITY_MCX);
        if (i10 >= 30) {
            mapM.put(25, zzvs.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i10 >= 31) {
            mapM.put(32, zzvs.NET_CAPABILITY_HEAD_UNIT);
            mapM.put(29, zzvs.NET_CAPABILITY_ENTERPRISE);
        }
        if (i10 >= 33) {
            mapM.put(35, zzvs.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            mapM.put(34, zzvs.NET_CAPABILITY_PRIORITIZE_LATENCY);
            mapM.put(33, zzvs.NET_CAPABILITY_MMTEL);
        }
        return mapM;
    }
}
