package p553t1;

import android.os.Bundle;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6153w;
import p430j3.C7754a;

/* JADX INFO: renamed from: t1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9032i {

    /* JADX INFO: renamed from: a */
    public static final C9032i f33875a = new C9032i();

    /* JADX INFO: renamed from: b */
    private static final Set f33876b = AbstractC7953V.m34369j("fb_content_ids", "fb_content_id");

    /* JADX INFO: renamed from: c */
    private static boolean f33877c;

    /* JADX INFO: renamed from: d */
    private static volatile b f33878d;

    /* JADX INFO: renamed from: t1.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final int f33879a;

        /* JADX INFO: renamed from: b */
        private final Pattern f33880b;

        /* JADX INFO: renamed from: c */
        private final Pattern f33881c;

        /* JADX INFO: renamed from: d */
        private final Pattern f33882d;

        public a(int i10, Pattern pattern, Pattern pattern2, Pattern pattern3) {
            this.f33879a = i10;
            this.f33880b = pattern;
            this.f33881c = pattern2;
            this.f33882d = pattern3;
        }

        /* JADX INFO: renamed from: a */
        public final Pattern m38724a() {
            return this.f33881c;
        }

        /* JADX INFO: renamed from: b */
        public final Pattern m38725b() {
            return this.f33880b;
        }

        /* JADX INFO: renamed from: c */
        public final int m38726c() {
            return this.f33879a;
        }

        /* JADX INFO: renamed from: d */
        public final Pattern m38727d() {
            return this.f33882d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f33879a == aVar.f33879a && Intrinsics.m34617b(this.f33880b, aVar.f33880b) && Intrinsics.m34617b(this.f33881c, aVar.f33881c) && Intrinsics.m34617b(this.f33882d, aVar.f33882d);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f33879a) * 31;
            Pattern pattern = this.f33880b;
            int iHashCode2 = (iHashCode + (pattern == null ? 0 : pattern.hashCode())) * 31;
            Pattern pattern2 = this.f33881c;
            int iHashCode3 = (iHashCode2 + (pattern2 == null ? 0 : pattern2.hashCode())) * 31;
            Pattern pattern3 = this.f33882d;
            return iHashCode3 + (pattern3 != null ? pattern3.hashCode() : 0);
        }

        public String toString() {
            return "CompiledRule(place=" + this.f33879a + ", keyRegex=" + this.f33880b + ", keyNegativeRegex=" + this.f33881c + ", valueRegex=" + this.f33882d + ')';
        }
    }

    /* JADX INFO: renamed from: t1.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final List f33883a;

        /* JADX INFO: renamed from: b */
        private final Set f33884b;

        /* JADX INFO: renamed from: c */
        private final Set f33885c;

        /* JADX INFO: renamed from: d */
        private final boolean f33886d;

        public b(List rules, Set standardParams, Set set, boolean z10) {
            Intrinsics.checkNotNullParameter(rules, "rules");
            Intrinsics.checkNotNullParameter(standardParams, "standardParams");
            this.f33883a = rules;
            this.f33884b = standardParams;
            this.f33885c = set;
            this.f33886d = z10;
        }

        /* JADX INFO: renamed from: a */
        public final Set m38728a() {
            return this.f33885c;
        }

        /* JADX INFO: renamed from: b */
        public final List m38729b() {
            return this.f33883a;
        }

        /* JADX INFO: renamed from: c */
        public final Set m38730c() {
            return this.f33884b;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m38731d() {
            return this.f33886d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m34617b(this.f33883a, bVar.f33883a) && Intrinsics.m34617b(this.f33884b, bVar.f33884b) && Intrinsics.m34617b(this.f33885c, bVar.f33885c) && this.f33886d == bVar.f33886d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public int hashCode() {
            int iHashCode = ((this.f33883a.hashCode() * 31) + this.f33884b.hashCode()) * 31;
            Set set = this.f33885c;
            int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
            boolean z10 = this.f33886d;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return iHashCode2 + r10;
        }

        public String toString() {
            return "VVPConfig(rules=" + this.f33883a + ", standardParams=" + this.f33884b + ", inScopeEventNames=" + this.f33885c + ", isShadowEnabled=" + this.f33886d + ')';
        }
    }

    private C9032i() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m38714b() {
        if (C7754a.m33777c(C9032i.class)) {
            return;
        }
        try {
            f33877c = true;
            f33875a.m38721c();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9032i.class);
        }
    }

    /* JADX INFO: renamed from: d */
    private final Pattern m38715d(JSONObject jSONObject, String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                String raw = jSONObject.optString(str, "");
                Intrinsics.checkNotNullExpressionValue(raw, "raw");
                if (raw.length() == 0) {
                    return null;
                }
                try {
                    return Pattern.compile(raw, 2);
                } catch (Exception unused) {
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private final Set m38716f(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            if (!jSONObject.has("inScopeEventNames") || jSONObject.isNull("inScopeEventNames") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("inScopeEventNames")) == null) {
                return null;
            }
            HashSet hashSet = new HashSet();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String s10 = jSONArrayOptJSONArray.optString(i10, "");
                Intrinsics.checkNotNullExpressionValue(s10, "s");
                if (s10.length() > 0) {
                    hashSet.add(s10);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private final List m38717g(JSONObject jSONObject) {
        a aVarM38720a;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
            if (jSONArrayOptJSONArray == null) {
                return CollectionsKt.m34527m();
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (aVarM38720a = m38720a(jSONObjectOptJSONObject)) != null) {
                    arrayList.add(aVarM38720a);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private final Set m38718h(JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("standardParams");
            if (jSONObjectOptJSONObject == null) {
                return AbstractC7953V.m34364e();
            }
            HashSet hashSet = new HashSet();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObjectOptJSONObject.optBoolean(next, false)) {
                    hashSet.add(next);
                }
            }
            return hashSet;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m38719i(String eventName, Bundle bundle) {
        b bVar;
        Matcher matcher;
        String string;
        Matcher matcher2;
        Matcher matcher3;
        Matcher matcher4;
        if (C7754a.m33777c(C9032i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (f33877c && bundle != null && !bundle.isEmpty() && (bVar = f33878d) != null) {
                Set setM38728a = bVar.m38728a();
                if (setM38728a == null || setM38728a.isEmpty() || setM38728a.contains(eventName)) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    boolean z10 = false;
                    for (a aVar : bVar.m38729b()) {
                        int iM38726c = aVar.m38726c();
                        if (iM38726c == 1) {
                            Set<String> setKeySet = bundle.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "parameters.keySet()");
                            for (String str : CollectionsKt.m34262T0(setKeySet)) {
                                Object obj = bundle.get(str);
                                if (obj != null && (string = obj.toString()) != null) {
                                    Pattern patternM38725b = aVar.m38725b();
                                    boolean zFind = (patternM38725b == null || (matcher4 = patternM38725b.matcher(str)) == null) ? true : matcher4.find();
                                    Pattern patternM38724a = aVar.m38724a();
                                    boolean z11 = zFind && !((patternM38724a == null || (matcher3 = patternM38724a.matcher(str)) == null) ? false : matcher3.find());
                                    Pattern patternM38727d = aVar.m38727d();
                                    boolean zFind2 = (patternM38727d == null || (matcher2 = patternM38727d.matcher(string)) == null) ? true : matcher2.find();
                                    if (z11 && zFind2) {
                                        linkedHashSet.add(str);
                                        z10 = true;
                                    }
                                }
                            }
                        } else if (iM38726c == 3 && aVar.m38725b() != null && aVar.m38725b().matcher(eventName).find()) {
                            Pattern patternM38724a2 = aVar.m38724a();
                            if (!((patternM38724a2 == null || (matcher = patternM38724a2.matcher(eventName)) == null) ? false : matcher.find())) {
                                linkedHashSet2.add("1");
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        if (!bVar.m38731d() && !bVar.m38730c().isEmpty()) {
                            Set<String> setKeySet2 = bundle.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet2, "parameters.keySet()");
                            for (String str2 : CollectionsKt.m34262T0(setKeySet2)) {
                                if (!bVar.m38730c().contains(str2)) {
                                    if (f33876b.contains(str2)) {
                                        bundle.putString(str2, "_removed_");
                                    } else {
                                        bundle.remove(str2);
                                    }
                                }
                            }
                            f33875a.m38723j(bundle);
                        }
                        bundle.putString("vvp", "1");
                        if (linkedHashSet.isEmpty() && linkedHashSet2.isEmpty()) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (!linkedHashSet.isEmpty()) {
                            jSONObject.put("vp_rp", new JSONArray((Collection) CollectionsKt.m34262T0(linkedHashSet)));
                        }
                        if (!linkedHashSet2.isEmpty()) {
                            jSONObject.put("vp_rp_ev", new JSONArray((Collection) CollectionsKt.m34262T0(linkedHashSet2)));
                        }
                        bundle.putString("vvp_md", jSONObject.toString());
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9032i.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m38720a(JSONObject ruleObj) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(ruleObj, "ruleObj");
            int iOptInt = ruleObj.optInt("place", -1);
            if (iOptInt != 1 && iOptInt != 3) {
                return null;
            }
            Pattern patternM38715d = m38715d(ruleObj, "keyRegex");
            Pattern patternM38715d2 = m38715d(ruleObj, "keyNegativeRegex");
            Pattern patternM38715d3 = m38715d(ruleObj, "valueRegex");
            if (patternM38715d == null && patternM38715d3 == null) {
                return null;
            }
            return new a(iOptInt, patternM38715d, patternM38715d2, patternM38715d3);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m38721c() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            b bVarM38722e = null;
            String strM26335A = c6153wM25914v != null ? c6153wM25914v.m26335A() : null;
            if (strM26335A != null && strM26335A.length() != 0) {
                bVarM38722e = m38722e(strM26335A);
            }
            f33878d = bVarM38722e;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final b m38722e(String jsonStr) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
            try {
                JSONObject jSONObject = new JSONObject(jsonStr);
                if (!jSONObject.optBoolean("enabled", false)) {
                    return null;
                }
                List listM38717g = m38717g(jSONObject);
                if (listM38717g.isEmpty()) {
                    return null;
                }
                return new b(listM38717g, m38718h(jSONObject), m38716f(jSONObject), jSONObject.optBoolean("isShadowEnabled", true));
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m38723j(Bundle parameters) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String string = parameters.getString("fb_content");
            if (string == null) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                boolean z10 = false;
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("id")) {
                        jSONObjectOptJSONObject.put("id", "_removed_");
                        z10 = true;
                    }
                }
                if (z10) {
                    parameters.putString("fb_content", jSONArray.toString());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
