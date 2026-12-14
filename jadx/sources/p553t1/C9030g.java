package p553t1;

import android.os.Bundle;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: t1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9030g {

    /* JADX INFO: renamed from: b */
    private static boolean f33868b;

    /* JADX INFO: renamed from: a */
    public static final C9030g f33867a = new C9030g();

    /* JADX INFO: renamed from: c */
    private static HashSet f33869c = new HashSet();

    /* JADX INFO: renamed from: d */
    private static Map f33870d = new HashMap();

    private C9030g() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38703a() {
        if (C7754a.m33777c(C9030g.class)) {
            return;
        }
        try {
            f33867a.m38704b();
            if (f33869c.isEmpty() && f33870d.isEmpty()) {
                f33868b = false;
            } else {
                f33868b = true;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9030g.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m38704b() {
        HashSet hashSetM26106m;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null) {
                return;
            }
            try {
                f33869c = new HashSet();
                f33870d = new HashMap();
                JSONArray jSONArrayM26358v = c6153wM25914v.m26358v();
                if (jSONArrayM26358v == null || jSONArrayM26358v.length() == 0) {
                    return;
                }
                int length = jSONArrayM26358v.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArrayM26358v.getJSONObject(i10);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String sensitiveParamsScope = jSONObject.getString("key");
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (jSONArray != null && (hashSetM26106m = C6124U.m26106m(jSONArray)) != null) {
                            if (sensitiveParamsScope.equals("_MTSDK_Default_")) {
                                f33869c = hashSetM26106m;
                            } else {
                                Map map = f33870d;
                                Intrinsics.checkNotNullExpressionValue(sensitiveParamsScope, "sensitiveParamsScope");
                                map.put(sensitiveParamsScope, hashSetM26106m);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m38705c(Bundle bundle, String eventName) {
        if (C7754a.m33777c(C9030g.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (f33868b && bundle != null) {
                if (!f33869c.isEmpty() || f33870d.containsKey(eventName)) {
                    JSONArray jSONArray = new JSONArray();
                    try {
                        HashSet hashSet = (HashSet) f33870d.get(eventName);
                        for (String key : new ArrayList(bundle.keySet())) {
                            C9030g c9030g = f33867a;
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            if (c9030g.m38706d(key, hashSet)) {
                                bundle.remove(key);
                                jSONArray.put(key);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (jSONArray.length() > 0) {
                        bundle.putString("_filteredKey", jSONArray.toString());
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9030g.class);
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m38706d(String str, HashSet hashSet) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            if (f33869c.contains(str)) {
                return true;
            }
            return (hashSet == null || hashSet.isEmpty() || !hashSet.contains(str)) ? false : true;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
