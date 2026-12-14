package p478n1;

import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p415i1.C6810e;
import p430j3.C7754a;

/* JADX INFO: renamed from: n1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8320a {

    /* JADX INFO: renamed from: b */
    private static boolean f31527b;

    /* JADX INFO: renamed from: a */
    public static final C8320a f31526a = new C8320a();

    /* JADX INFO: renamed from: c */
    private static final List f31528c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private static final Set f31529d = new HashSet();

    /* JADX INFO: renamed from: n1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f31530a;

        /* JADX INFO: renamed from: b */
        private List f31531b;

        public a(String eventName, List deprecateParams) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(deprecateParams, "deprecateParams");
            this.f31530a = eventName;
            this.f31531b = deprecateParams;
        }

        /* JADX INFO: renamed from: a */
        public final List m35826a() {
            return this.f31531b;
        }

        /* JADX INFO: renamed from: b */
        public final String m35827b() {
            return this.f31530a;
        }

        /* JADX INFO: renamed from: c */
        public final void m35828c(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f31531b = list;
        }
    }

    private C8320a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m35822a() {
        if (C7754a.m33777c(C8320a.class)) {
            return;
        }
        try {
            f31527b = true;
            f31526a.m35823b();
        } catch (Throwable th) {
            C7754a.m33776b(th, C8320a.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final synchronized void m35823b() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v == null) {
                return;
            }
            String strM26355s = c6153wM25914v.m26355s();
            if (strM26355s != null && strM26355s.length() > 0) {
                JSONObject jSONObject = new JSONObject(strM26355s);
                f31528c.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            Set set = f31529d;
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            set.add(key);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            Intrinsics.checkNotNullExpressionValue(key, "key");
                            a aVar = new a(key, new ArrayList());
                            if (jSONArrayOptJSONArray != null) {
                                aVar.m35828c(C6124U.m26108n(jSONArrayOptJSONArray));
                            }
                            f31528c.add(aVar);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m35824c(Map parameters, String eventName) {
        if (C7754a.m33777c(C8320a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (f31527b) {
                ArrayList<String> arrayList = new ArrayList(parameters.keySet());
                for (a aVar : new ArrayList(f31528c)) {
                    if (Intrinsics.m34617b(aVar.m35827b(), eventName)) {
                        for (String str : arrayList) {
                            if (aVar.m35826a().contains(str)) {
                                parameters.remove(str);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8320a.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m35825d(List events) {
        if (C7754a.m33777c(C8320a.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(events, "events");
            if (f31527b) {
                Iterator it = events.iterator();
                while (it.hasNext()) {
                    if (f31529d.contains(((C6810e) it.next()).m29786f())) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8320a.class);
        }
    }
}
