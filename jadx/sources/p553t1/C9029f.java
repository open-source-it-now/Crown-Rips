package p553t1;

import com.facebook.C4322M;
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

/* JADX INFO: renamed from: t1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9029f {

    /* JADX INFO: renamed from: b */
    private static boolean f33865b;

    /* JADX INFO: renamed from: a */
    public static final C9029f f33864a = new C9029f();

    /* JADX INFO: renamed from: c */
    private static Map f33866c = new HashMap();

    private C9029f() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m38699a() {
        if (C7754a.m33777c(C9029f.class)) {
            return;
        }
        try {
            f33864a.m38701c();
            if (f33866c.isEmpty()) {
                return;
            }
            f33865b = true;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9029f.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final String m38700b(String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            for (String str2 : f33866c.keySet()) {
                HashSet hashSet = (HashSet) f33866c.get(str2);
                if (hashSet != null && hashSet.contains(str)) {
                    return str2;
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m38701c() {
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
                f33866c = new HashMap();
                JSONArray jSONArrayM26354r = c6153wM25914v.m26354r();
                if (jSONArrayM26354r == null || jSONArrayM26354r.length() == 0) {
                    return;
                }
                int length = jSONArrayM26354r.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArrayM26354r.getJSONObject(i10);
                    boolean zHas = jSONObject.has("key");
                    boolean zHas2 = jSONObject.has("value");
                    if (zHas && zHas2) {
                        String string = jSONObject.getString("key");
                        JSONArray jSONArray = jSONObject.getJSONArray("value");
                        if (string != null && (hashSetM26106m = C6124U.m26106m(jSONArray)) != null) {
                            f33866c.put(string, hashSetM26106m);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m38702d(String eventName) {
        String strM38700b;
        if (C7754a.m33777c(C9029f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return (!f33865b || (strM38700b = f33864a.m38700b(eventName)) == null) ? eventName : strM38700b;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9029f.class);
            return null;
        }
    }
}
