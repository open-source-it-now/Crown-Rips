package p415i1;

import android.os.Bundle;
import com.facebook.C5106z;
import com.facebook.EnumC4334Z;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6114J;
import p478n1.C8320a;
import p553t1.C9026c;
import p553t1.C9029f;
import p603x1.C9322a;

/* JADX INFO: renamed from: i1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6810e implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final a f27028f = new a(null);

    /* JADX INFO: renamed from: i */
    private static final HashSet f27029i = new HashSet();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private final JSONObject f27030a;

    /* JADX INFO: renamed from: b */
    private final JSONObject f27031b;

    /* JADX INFO: renamed from: c */
    private final boolean f27032c;

    /* JADX INFO: renamed from: d */
    private final boolean f27033d;

    /* JADX INFO: renamed from: e */
    private final String f27034e;

    /* JADX INFO: renamed from: i1.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m29789a(String identifier) {
            boolean zContains;
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            if (identifier.length() == 0 || identifier.length() > 40) {
                C8014J c8014j = C8014J.f30729a;
                String str = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{identifier, 40}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                throw new C5106z(str);
            }
            synchronized (C6810e.f27029i) {
                zContains = C6810e.f27029i.contains(identifier);
                Unit unit = Unit.f30640a;
            }
            if (zContains) {
                return;
            }
            if (new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").m34834d(identifier)) {
                synchronized (C6810e.f27029i) {
                    C6810e.f27029i.add(identifier);
                }
            } else {
                C8014J c8014j2 = C8014J.f30729a;
                String str2 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{identifier}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                throw new C5106z(str2);
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i1.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: e */
        public static final a f27035e = new a(null);
        private static final long serialVersionUID = 20160803001L;

        /* JADX INFO: renamed from: a */
        private final String f27036a;

        /* JADX INFO: renamed from: b */
        private final String f27037b;

        /* JADX INFO: renamed from: c */
        private final boolean f27038c;

        /* JADX INFO: renamed from: d */
        private final boolean f27039d;

        /* JADX INFO: renamed from: i1.e$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(String jsonString, String operationalJsonString, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            Intrinsics.checkNotNullParameter(operationalJsonString, "operationalJsonString");
            this.f27036a = jsonString;
            this.f27037b = operationalJsonString;
            this.f27038c = z10;
            this.f27039d = z11;
        }

        private final Object readResolve() {
            return new C6810e(this.f27036a, this.f27037b, this.f27038c, this.f27039d, null);
        }
    }

    public /* synthetic */ C6810e(String str, String str2, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z10, z11);
    }

    /* JADX INFO: renamed from: d */
    private final JSONObject m29780d(String str, String str2, Double d10, Bundle bundle, UUID uuid) throws JSONException {
        f27028f.m29789a(str2);
        JSONObject jSONObject = new JSONObject();
        String strM39862e = C9322a.m39862e(str2);
        if (Intrinsics.m34617b(strM39862e, str2)) {
            strM39862e = C9029f.m38702d(str2);
        }
        jSONObject.put("_eventName", strM39862e);
        jSONObject.put("_logTime", System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            Map mapM29782j = m29782j(this, bundle, false, 2, null);
            for (String str3 : mapM29782j.keySet()) {
                jSONObject.put(str3, mapM29782j.get(str3));
            }
        }
        if (d10 != null) {
            jSONObject.put("_valueToSum", d10.doubleValue());
        }
        if (this.f27033d) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.f27032c) {
            jSONObject.put("_implicitlyLogged", "1");
            return jSONObject;
        }
        C6114J.a aVar = C6114J.f23131e;
        EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "eventObject.toString()");
        aVar.m25949c(enumC4334Z, "AppEvents", "Created app event '%s'", string);
        return jSONObject;
    }

    /* JADX INFO: renamed from: i */
    private final Map m29781i(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String key : bundle.keySet()) {
            a aVar = f27028f;
            Intrinsics.checkNotNullExpressionValue(key, "key");
            aVar.m29789a(key);
            Object obj = bundle.get(key);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                C8014J c8014j = C8014J.f30729a;
                String str = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, key}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                throw new C5106z(str);
            }
            map.put(key, obj.toString());
        }
        if (!z10) {
            C9026c.m38679c(map);
            C9322a.m39863f(C8015K.m34639d(map), this.f27034e);
            C8320a.m35824c(C8015K.m34639d(map), this.f27034e);
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ Map m29782j(C6810e c6810e, Bundle bundle, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c6810e.m29781i(bundle, z10);
    }

    private final Object writeReplace() {
        String string = this.f27030a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        String string2 = this.f27031b.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "operationalJsonObject.toString()");
        return new b(string, string2, this.f27032c, this.f27033d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29783b() {
        return this.f27032c;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m29784c() {
        return this.f27030a;
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m29785e() {
        return this.f27030a;
    }

    /* JADX INFO: renamed from: f */
    public final String m29786f() {
        return this.f27034e;
    }

    /* JADX INFO: renamed from: g */
    public final JSONObject m29787g() {
        return this.f27031b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m29788h() {
        return this.f27032c;
    }

    public String toString() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.f27030a.optString("_eventName"), Boolean.valueOf(this.f27032c), this.f27030a.toString()}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    public C6810e(String contextName, String eventName, Double d10, Bundle bundle, boolean z10, boolean z11, UUID uuid, C6798Q c6798q) {
        JSONObject jSONObjectM29737e;
        Intrinsics.checkNotNullParameter(contextName, "contextName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.f27032c = z10;
        this.f27033d = z11;
        this.f27034e = eventName;
        this.f27031b = (c6798q == null || (jSONObjectM29737e = c6798q.m29737e()) == null) ? new JSONObject() : jSONObjectM29737e;
        this.f27030a = m29780d(contextName, eventName, d10, bundle, uuid);
    }

    private C6810e(String str, String str2, boolean z10, boolean z11) {
        JSONObject jSONObject = new JSONObject(str);
        this.f27030a = jSONObject;
        this.f27031b = new JSONObject(str2);
        this.f27032c = z10;
        String strOptString = jSONObject.optString("_eventName");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(Con…nts.EVENT_NAME_EVENT_KEY)");
        this.f27034e = strOptString;
        this.f27033d = z11;
    }
}
