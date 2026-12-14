package p553t1;

import android.os.Bundle;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: t1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9031h {

    /* JADX INFO: renamed from: b */
    private static boolean f33872b;

    /* JADX INFO: renamed from: a */
    public static final C9031h f33871a = new C9031h();

    /* JADX INFO: renamed from: c */
    private static Map f33873c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static Map f33874d = new HashMap();

    private C9031h() {
    }

    /* JADX INFO: renamed from: a */
    private final void m38707a(JSONArray jSONArray) {
        if (C7754a.m33777c(this) || jSONArray == null) {
            return;
        }
        try {
            if (f33872b) {
                return;
            }
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String key = jSONObject.getString("key");
                if (key != null && key.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                        int length2 = jSONArray2.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            boolean z10 = jSONArray2.getJSONObject(i11).getBoolean("require_exact_match");
                            HashSet hashSetM38712f = m38712f(jSONArray2.getJSONObject(i11).getJSONArray("potential_matches"));
                            if (z10) {
                                Map map = f33874d;
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                HashSet hashSet = (HashSet) f33874d.get(key);
                                if (hashSet != null) {
                                    hashSet.addAll(hashSetM38712f);
                                    hashSetM38712f = hashSet;
                                }
                                map.put(key, hashSetM38712f);
                            } else {
                                Map map2 = f33873c;
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                HashSet hashSet2 = (HashSet) f33873c.get(key);
                                if (hashSet2 != null) {
                                    hashSet2.addAll(hashSetM38712f);
                                    hashSetM38712f = hashSet2;
                                }
                                map2.put(key, hashSetM38712f);
                            }
                        }
                    } catch (Exception unused) {
                        f33874d.remove(key);
                        f33873c.remove(key);
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m38708b() {
        if (C7754a.m33777c(C9031h.class)) {
            return;
        }
        try {
            if (f33872b) {
                return;
            }
            f33871a.m38711e();
            f33872b = (f33873c.isEmpty() && f33874d.isEmpty()) ? false : true;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9031h.class);
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m38709c(String str, Set set) {
        if (!C7754a.m33777c(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    String lowerCase2 = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (Intrinsics.m34617b(lowerCase, lowerCase2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m38710d(String str, Set set) {
        if (!C7754a.m33777c(this) && set != null) {
            try {
                if (set.isEmpty()) {
                    return false;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (new Regex((String) it.next()).m34834d(str)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private final void m38711e() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null) {
                return;
            }
            m38707a(c6153wM25914v.m26356t());
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: f */
    private final HashSet m38712f(JSONArray jSONArray) {
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                HashSet hashSetM26106m = C6124U.m26106m(jSONArray);
                return hashSetM26106m == null ? new HashSet() : hashSetM26106m;
            } catch (Exception unused) {
                return new HashSet();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m38713g(Bundle bundle) {
        if (C7754a.m33777c(C9031h.class)) {
            return;
        }
        try {
            if (f33872b && bundle != null) {
                ArrayList arrayList = new ArrayList();
                for (String key : bundle.keySet()) {
                    String strValueOf = String.valueOf(bundle.get(key));
                    boolean z10 = f33873c.get(key) != null;
                    boolean z11 = f33874d.get(key) != null;
                    if (z10 || z11) {
                        C9031h c9031h = f33871a;
                        boolean zM38710d = c9031h.m38710d(strValueOf, (Set) f33873c.get(key));
                        boolean zM38709c = c9031h.m38709c(strValueOf, (Set) f33874d.get(key));
                        if (!zM38710d && !zM38709c) {
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            arrayList.add(key);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9031h.class);
        }
    }
}
