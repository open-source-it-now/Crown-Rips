package p542s1;

import android.content.SharedPreferences;
import com.facebook.C4322M;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p430j3.C7754a;
import p566u1.C9108k;

/* JADX INFO: renamed from: s1.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8924r {

    /* JADX INFO: renamed from: a */
    public static final C8924r f33437a = new C8924r();

    private C8924r() {
    }

    /* JADX INFO: renamed from: c */
    public static final void m38172c() {
        if (C7754a.m33777c(C8924r.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = C4322M.m19014m().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
            C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0).edit().clear().apply();
        } catch (Throwable th) {
            C7754a.m33776b(th, C8924r.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m38173d(Map purchaseDetailsMap, Map skuDetailsMap, boolean z10, String packageName, C8927u.a billingClientVersion, boolean z11) {
        if (C7754a.m33777c(C8924r.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
            Intrinsics.checkNotNullParameter(skuDetailsMap, "skuDetailsMap");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(billingClientVersion, "billingClientVersion");
            C8924r c8924r = f33437a;
            c8924r.m38175f(c8924r.m38180b(c8924r.m38179a(purchaseDetailsMap, z10), skuDetailsMap, packageName), z10, billingClientVersion, z11);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8924r.class);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m38174e() {
        if (C7754a.m33777c(C8924r.class)) {
            return false;
        }
        try {
            return !C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
        } catch (Throwable th) {
            C7754a.m33776b(th, C8924r.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m38175f(Map map, boolean z10, C8927u.a aVar, boolean z11) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                C9108k.m39185j((String) entry.getKey(), (String) entry.getValue(), z10, aVar, z11);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m38176g() {
        if (C7754a.m33777c(C8924r.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long jMax = Math.max(Math.max(sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 0L), sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 0L)), 1736528400000L);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            SharedPreferences sharedPreferences2 = C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            if (sharedPreferences2.contains("PURCHASE_DETAILS_SET")) {
                Set<String> stringSet = sharedPreferences2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                if (stringSet == null) {
                    stringSet = new HashSet<>();
                }
                copyOnWriteArraySet.addAll(stringSet);
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    try {
                        long j10 = Long.parseLong((String) StringsKt.split$default((String) it.next(), new String[]{";"}, false, 2, 2, null).get(1)) * 1000;
                        if (Math.abs(String.valueOf(j10).length() - 13) < Math.log10(1000.0d)) {
                            jMax = Math.max(jMax, j10);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
            sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
            m38172c();
        } catch (Throwable th) {
            C7754a.m33776b(th, C8924r.class);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m38177h() {
        if (C7754a.m33777c(C8924r.class)) {
            return;
        }
        try {
            try {
                C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putBoolean("APP_HAS_BEEN_LAUNCHED_KEY", true).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8924r.class);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m38178i() {
        if (C7754a.m33777c(C8924r.class)) {
            return;
        }
        try {
            m38177h();
            try {
                SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                long jCurrentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jCurrentTimeMillis).apply();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jCurrentTimeMillis).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8924r.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Map m38179a(Map purchaseDetailsMap, boolean z10) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long j10 = z10 ? sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 1736528400000L) : sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 1736528400000L);
            long jMax = 0;
            for (Map.Entry entry : AbstractC7944L.m34344t(purchaseDetailsMap).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken") && jSONObject.has("purchaseTime")) {
                        long j11 = jSONObject.getLong("purchaseTime");
                        if (j11 <= j10) {
                            purchaseDetailsMap.remove(str);
                        }
                        jMax = Math.max(jMax, j11);
                    }
                } catch (Exception unused) {
                }
            }
            if (jMax >= j10) {
                if (z10) {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", jMax).apply();
                } else {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", jMax).apply();
                }
            }
            return new HashMap(purchaseDetailsMap);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m38180b(Map purchaseDetailsMap, Map skuDetailsMap, String packageName) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(purchaseDetailsMap, "purchaseDetailsMap");
            Intrinsics.checkNotNullParameter(skuDetailsMap, "skuDetailsMap");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : purchaseDetailsMap.entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) skuDetailsMap.get(str);
                try {
                    jSONObject.put("packageName", packageName);
                    if (jSONObject2 != null) {
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "purchaseDetail.toString()");
                        String string2 = jSONObject2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "skuDetail.toString()");
                        linkedHashMap.put(string, string2);
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }
}
