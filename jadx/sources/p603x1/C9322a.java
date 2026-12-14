package p603x1;

import android.util.Log;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: x1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9322a {

    /* JADX INFO: renamed from: b */
    private static boolean f34955b;

    /* JADX INFO: renamed from: a */
    public static final C9322a f34954a = new C9322a();

    /* JADX INFO: renamed from: c */
    private static final String f34956c = C9322a.class.getCanonicalName();

    /* JADX INFO: renamed from: d */
    private static final List f34957d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private static final Set f34958e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: x1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f34959a;

        /* JADX INFO: renamed from: b */
        private Map f34960b;

        public a(String eventName, Map restrictiveParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(restrictiveParams, "restrictiveParams");
            this.f34959a = eventName;
            this.f34960b = restrictiveParams;
        }

        /* JADX INFO: renamed from: a */
        public final String m39864a() {
            return this.f34959a;
        }

        /* JADX INFO: renamed from: b */
        public final Map m39865b() {
            return this.f34960b;
        }

        /* JADX INFO: renamed from: c */
        public final void m39866c(Map map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.f34960b = map;
        }
    }

    private C9322a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m39858a() {
        if (C7754a.m33777c(C9322a.class)) {
            return;
        }
        try {
            f34955b = true;
            f34954a.m39860c();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9322a.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final String m39859b(String str, String str2) {
        try {
            if (C7754a.m33777c(this)) {
                return null;
            }
            try {
                for (a aVar : new ArrayList(f34957d)) {
                    if (aVar != null && Intrinsics.m34617b(str, aVar.m39864a())) {
                        for (String str3 : aVar.m39865b().keySet()) {
                            if (Intrinsics.m34617b(str2, str3)) {
                                return (String) aVar.m39865b().get(str3);
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                Log.w(f34956c, "getMatchedRuleType failed", e10);
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m39860c() {
        String strM26355s;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null || (strM26355s = c6153wM25914v.m26355s()) == null || strM26355s.length() == 0) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM26355s);
            f34957d.clear();
            f34958e.clear();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    a aVar = new a(key, new HashMap());
                    if (jSONObjectOptJSONObject != null) {
                        aVar.m39866c(C6124U.m26112p(jSONObjectOptJSONObject));
                        f34957d.add(aVar);
                    }
                    if (jSONObject2.has("process_event_name")) {
                        f34958e.add(aVar.m39864a());
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m39861d(String str) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return f34958e.contains(str);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m39862e(String eventName) {
        if (C7754a.m33777c(C9322a.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return (f34955b && f34954a.m39861d(eventName)) ? "_removed_" : eventName;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9322a.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m39863f(Map parameters, String eventName) {
        if (C7754a.m33777c(C9322a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (f34955b) {
                HashMap map = new HashMap();
                for (String str : new ArrayList(parameters.keySet())) {
                    String strM39859b = f34954a.m39859b(eventName, str);
                    if (strM39859b != null) {
                        map.put(str, strM39859b);
                        parameters.remove(str);
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                    }
                    parameters.put("_restrictedParams", jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9322a.class);
        }
    }
}
