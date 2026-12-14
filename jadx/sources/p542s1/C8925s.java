package p542s1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.C4322M;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p366e3.C6149s;
import p415i1.C6798Q;
import p415i1.EnumC6799S;
import p430j3.C7754a;
import p566u1.C9108k;

/* JADX INFO: renamed from: s1.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8925s {

    /* JADX INFO: renamed from: d */
    private static String f33441d;

    /* JADX INFO: renamed from: a */
    public static final C8925s f33438a = new C8925s();

    /* JADX INFO: renamed from: b */
    private static final ConcurrentHashMap f33439b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private static final ConcurrentHashMap f33440c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private static final AtomicBoolean f33442e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s1.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33443a;

        static {
            int[] iArr = new int[C8927u.a.values().length];
            try {
                iArr[C8927u.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C8927u.a.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C8927u.a.V2_V4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C8927u.a.V5_V7.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f33443a = iArr;
        }
    }

    private C8925s() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38181a() {
        if (C7754a.m33777c(C8925s.class)) {
            return;
        }
        try {
            if (!C9108k.m39182g()) {
                C8924r.m38178i();
            } else {
                f33442e.set(true);
                m38187h();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8925s.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final C8927u.a m38182b() {
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                Context contextM19014m = C4322M.m19014m();
                ApplicationInfo applicationInfo = contextM19014m.getPackageManager().getApplicationInfo(contextM19014m.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "context.packageManager.g…TA_DATA\n                )");
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string == null) {
                    return C8927u.a.NONE;
                }
                List listSplit$default = StringsKt.split$default(string, new String[]{"."}, false, 3, 2, null);
                if (string.length() == 0) {
                    return C8927u.a.V5_V7;
                }
                m38186g("GPBL." + string);
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0));
                if (intOrNull == null) {
                    return C8927u.a.V5_V7;
                }
                int iIntValue = intOrNull.intValue();
                if (iIntValue == 1) {
                    return C8927u.a.V1;
                }
                return iIntValue < 5 ? C8927u.a.V2_V4 : C8927u.a.V5_V7;
            } catch (Exception unused) {
                return C8927u.a.V5_V7;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m38183d(C8925s c8925s, Bundle bundle, C6798Q c6798q, Bundle bundle2, C6798Q c6798q2, boolean z10, boolean z11, int i10, Object obj) {
        if (C7754a.m33777c(C8925s.class)) {
            return null;
        }
        try {
            return c8925s.m38188c(bundle, c6798q, bundle2, c6798q2, z10, (i10 & 32) != 0 ? false : z11);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8925s.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m38184e() {
        if (C7754a.m33777c(C8925s.class)) {
            return null;
        }
        try {
            return f33441d;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8925s.class);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX INFO: renamed from: f */
    public static final synchronized Bundle m38185f(List list, long j10, boolean z10, List list2) {
        Bundle bundle;
        ?? r10;
        ?? ValueOf;
        ?? M38183d;
        boolean z11;
        List purchases = list;
        List purchaseParameters = list2;
        synchronized (C8925s.class) {
            Bundle bundle2 = null;
            if (C7754a.m33777c(C8925s.class)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(purchases, "purchases");
                Intrinsics.checkNotNullParameter(purchaseParameters, "purchaseParameters");
                if (purchaseParameters.isEmpty()) {
                    return null;
                }
                if (purchases.size() != purchaseParameters.size()) {
                    return null;
                }
                ArrayList<Pair> arrayList = new ArrayList();
                int size = purchases.size();
                ?? bundle3 = 0;
                int i10 = 0;
                while (i10 < size) {
                    C8907a c8907a = (C8907a) purchases.get(i10);
                    Pair pair = (Pair) purchaseParameters.get(i10);
                    Bundle bundle4 = (Bundle) pair.getFirst();
                    C6798Q c6798q = (C6798Q) pair.getSecond();
                    bundle = bundle2;
                    try {
                        int i11 = i10;
                        C8907a c8907a2 = new C8907a(c8907a.m38063c(), new BigDecimal(String.valueOf(c8907a.m38061a())).setScale(2, RoundingMode.HALF_UP).doubleValue(), c8907a.m38062b());
                        List<Pair> list3 = z10 ? (List) f33439b.get(c8907a2) : (List) f33440c.get(c8907a2);
                        if (list3 == null || list3.isEmpty()) {
                            r10 = bundle;
                            ValueOf = r10;
                            M38183d = ValueOf;
                            z11 = false;
                        } else {
                            r10 = bundle;
                            ValueOf = r10;
                            M38183d = ValueOf;
                            z11 = false;
                            for (Pair pair2 : list3) {
                                long jLongValue = ((Number) pair2.m34239c()).longValue();
                                Pair pair3 = (Pair) pair2.m34240d();
                                Bundle bundle5 = (Bundle) pair3.getFirst();
                                C6798Q c6798q2 = (C6798Q) pair3.getSecond();
                                if (Math.abs(j10 - jLongValue) <= C8922p.f33426a.m38151e() && (ValueOf == 0 || jLongValue < ValueOf.longValue())) {
                                    C8925s c8925s = f33438a;
                                    M38183d = m38183d(c8925s, bundle4, c6798q, bundle5, c6798q2, !z10, false, 32, null);
                                    String strM38188c = c8925s.m38188c(bundle4, c6798q, bundle5, c6798q2, !z10, true);
                                    r10 = r10;
                                    if (strM38188c != null) {
                                        r10 = strM38188c;
                                    }
                                    if (M38183d != 0) {
                                        ValueOf = Long.valueOf(jLongValue);
                                        arrayList.add(new Pair(c8907a2, Long.valueOf(jLongValue)));
                                        z11 = true;
                                    }
                                }
                            }
                        }
                        if (r10 != 0) {
                            if (bundle3 == 0) {
                                bundle3 = new Bundle();
                            }
                            bundle3.putString("fb_iap_test_dedup_result", "1");
                            bundle3.putString("fb_iap_test_dedup_key_used", r10);
                        }
                        if (z11) {
                            if (bundle3 == 0) {
                                bundle3 = new Bundle();
                            }
                            bundle3.putString("fb_iap_non_deduped_event_time", String.valueOf(ValueOf != 0 ? ValueOf.longValue() / ((long) 1000) : 0L));
                            bundle3.putString("fb_iap_actual_dedup_result", "1");
                            bundle3.putString("fb_iap_actual_dedup_key_used", M38183d);
                        }
                        if (z10 && !z11) {
                            ConcurrentHashMap concurrentHashMap = f33440c;
                            if (concurrentHashMap.get(c8907a2) == null) {
                                concurrentHashMap.put(c8907a2, new ArrayList());
                            }
                            List list4 = (List) concurrentHashMap.get(c8907a2);
                            if (list4 != null) {
                                list4.add(new Pair(Long.valueOf(j10), new Pair(bundle4, c6798q)));
                            }
                        } else if (!z10 && !z11) {
                            ConcurrentHashMap concurrentHashMap2 = f33439b;
                            if (concurrentHashMap2.get(c8907a2) == null) {
                                concurrentHashMap2.put(c8907a2, new ArrayList());
                            }
                            List list5 = (List) concurrentHashMap2.get(c8907a2);
                            if (list5 != null) {
                                list5.add(new Pair(Long.valueOf(j10), new Pair(bundle4, c6798q)));
                            }
                        }
                        i10 = i11 + 1;
                        purchases = list;
                        purchaseParameters = list2;
                        bundle2 = bundle;
                        bundle3 = bundle3;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                bundle = bundle2;
                for (Pair pair4 : arrayList) {
                    List list6 = z10 ? (List) f33439b.get(pair4.m34239c()) : (List) f33440c.get(pair4.m34239c());
                    if (list6 != null) {
                        Iterator it = list6.iterator();
                        int i12 = 0;
                        while (it.hasNext()) {
                            int i13 = i12 + 1;
                            if (((Number) ((Pair) it.next()).m34239c()).longValue() == ((Number) pair4.m34240d()).longValue()) {
                                list6.remove(i12);
                                break;
                            }
                            i12 = i13;
                        }
                        if (z10) {
                            if (list6.isEmpty()) {
                                f33439b.remove(pair4.m34239c());
                            } else {
                                f33439b.put(pair4.m34239c(), list6);
                            }
                        } else if (list6.isEmpty()) {
                            f33440c.remove(pair4.m34239c());
                        } else {
                            f33440c.put(pair4.m34239c(), list6);
                        }
                    }
                }
                return bundle3;
            } catch (Throwable th2) {
                th = th2;
                bundle = bundle2;
            }
            C7754a.m33776b(th, C8925s.class);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: g */
    private static final void m38186g(String str) {
        if (C7754a.m33777c(C8925s.class)) {
            return;
        }
        try {
            f33441d = str;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8925s.class);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m38187h() {
        if (C7754a.m33777c(C8925s.class)) {
            return;
        }
        try {
            if (f33442e.get()) {
                C8927u.a aVarM38182b = f33438a.m38182b();
                int i10 = a.f33443a[aVarM38182b.ordinal()];
                if (i10 == 2) {
                    C8908b.m38070g(C8927u.a.V1);
                    return;
                }
                if (i10 != 3) {
                    if (i10 == 4 && C6149s.m26313g(C6149s.b.IapLoggingLib5To7)) {
                        C8914h.m38080e(C4322M.m19014m(), aVarM38182b);
                        return;
                    }
                    return;
                }
                if (C6149s.m26313g(C6149s.b.IapLoggingLib2)) {
                    C8914h.m38080e(C4322M.m19014m(), aVarM38182b);
                } else {
                    C8908b.m38070g(C8927u.a.V2_V4);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8925s.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m38188c(Bundle bundle, C6798Q c6798q, Bundle bundle2, C6798Q c6798q2, boolean z10, boolean z11) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            List<Pair> listM38152f = z11 ? C8922p.f33426a.m38152f(z10) : C8922p.f33426a.m38150d(z10);
            if (listM38152f == null) {
                return null;
            }
            for (Pair pair : listM38152f) {
                Object objM29740c = C6798Q.f26981b.m29740c(EnumC6799S.IAPParameters, (String) pair.m34239c(), bundle, c6798q);
                String str = objM29740c instanceof String ? (String) objM29740c : null;
                if (str != null && str.length() != 0) {
                    for (String str2 : (List) pair.m34240d()) {
                        Object objM29740c2 = C6798Q.f26981b.m29740c(EnumC6799S.IAPParameters, str2, bundle2, c6798q2);
                        String str3 = objM29740c2 instanceof String ? (String) objM29740c2 : null;
                        if (str3 != null && str3.length() != 0 && Intrinsics.m34617b(str3, str)) {
                            return z10 ? (String) pair.m34239c() : str2;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }
}
