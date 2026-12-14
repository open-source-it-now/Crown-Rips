package expo.modules.updates;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p635z7.AbstractC9501c;

/* JADX INFO: renamed from: expo.modules.updates.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6372e {

    /* JADX INFO: renamed from: c */
    public static final a f24211c = new a(null);

    /* JADX INFO: renamed from: a */
    private final Uri f24212a;

    /* JADX INFO: renamed from: b */
    private final Map f24213b;

    /* JADX INFO: renamed from: expo.modules.updates.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6372e m27251a(JSONObject json) throws JSONException {
            String string;
            JSONObject jSONObject;
            Map mapM40362a;
            Intrinsics.checkNotNullParameter(json, "json");
            boolean zHas = json.has("updateUrl");
            Class cls = Boolean.TYPE;
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = Double.TYPE;
            LinkedHashMap linkedHashMap = null;
            if (zHas) {
                InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                    string = json.getString("updateUrl");
                    if (string == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                    string = (String) Double.valueOf(json.getDouble("updateUrl"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                    string = (String) Integer.valueOf(json.getInt("updateUrl"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                    string = (String) Long.valueOf(json.getLong("updateUrl"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                    string = (String) Boolean.valueOf(json.getBoolean("updateUrl"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray = json.getJSONArray("updateUrl");
                    if (jSONArray == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string = (String) jSONArray;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                    Object jSONObject2 = json.getJSONObject("updateUrl");
                    if (jSONObject2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string = (String) jSONObject2;
                } else {
                    Object obj = json.get("updateUrl");
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string = (String) obj;
                }
            } else {
                string = null;
            }
            Uri uri = string != null ? Uri.parse(string) : null;
            if (json.has("requestHeaders")) {
                InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(JSONObject.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                    Object string2 = json.getString("requestHeaders");
                    if (string2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) string2;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                    jSONObject = (JSONObject) Double.valueOf(json.getDouble("requestHeaders"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                    jSONObject = (JSONObject) Integer.valueOf(json.getInt("requestHeaders"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                    jSONObject = (JSONObject) Long.valueOf(json.getLong("requestHeaders"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                    jSONObject = (JSONObject) Boolean.valueOf(json.getBoolean("requestHeaders"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray2 = json.getJSONArray("requestHeaders");
                    if (jSONArray2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) jSONArray2;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                    jSONObject = json.getJSONObject("requestHeaders");
                    if (jSONObject == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                } else {
                    Object obj2 = json.get("requestHeaders");
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) obj2;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null && (mapM40362a = AbstractC9501c.m40362a(jSONObject)) != null) {
                linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(mapM40362a.size()));
                for (Map.Entry entry : mapM40362a.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                }
            }
            return new C6372e(uri, linkedHashMap);
        }

        /* JADX INFO: renamed from: b */
        public final C6372e m27252b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.updates.prefs", 0);
            String string = sharedPreferences != null ? sharedPreferences.getString("updatesConfigOverride", null) : null;
            if (string != null) {
                return C6372e.f24211c.m27251a(new JSONObject(string));
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final void m27253c(Context context, C6372e c6372e) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.updates.prefs", 0);
            Intrinsics.m34619d(sharedPreferences);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (c6372e != null) {
                editorEdit.putString("updatesConfigOverride", c6372e.m27250e().toString());
            } else {
                editorEdit.remove("updatesConfigOverride");
            }
            editorEdit.apply();
        }

        /* JADX INFO: renamed from: d */
        public final C6372e m27254d(Context context, Map map) {
            Intrinsics.checkNotNullParameter(context, "context");
            C6372e c6372eM27252b = m27252b(context);
            if (c6372eM27252b == null) {
                c6372eM27252b = new C6372e(null, null);
            }
            C6372e c6372eM27246b = C6372e.m27246b(c6372eM27252b, null, map, 1, null);
            C6372e c6372e = (c6372eM27246b.m27249d() == null && c6372eM27246b.m27248c() == null) ? null : c6372eM27246b;
            m27253c(context, c6372e);
            return c6372e;
        }

        private a() {
        }
    }

    public C6372e(Uri uri, Map map) {
        this.f24212a = uri;
        this.f24213b = map;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C6372e m27246b(C6372e c6372e, Uri uri, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uri = c6372e.f24212a;
        }
        if ((i10 & 2) != 0) {
            map = c6372e.f24213b;
        }
        return c6372e.m27247a(uri, map);
    }

    /* JADX INFO: renamed from: a */
    public final C6372e m27247a(Uri uri, Map map) {
        return new C6372e(uri, map);
    }

    /* JADX INFO: renamed from: c */
    public final Map m27248c() {
        return this.f24213b;
    }

    /* JADX INFO: renamed from: d */
    public final Uri m27249d() {
        return this.f24212a;
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m27250e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.f24212a;
        if (uri != null) {
            jSONObject.put("updateUrl", uri.toString());
        }
        Map map = this.f24213b;
        if (map != null) {
            jSONObject.put("requestHeaders", new JSONObject(map));
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6372e)) {
            return false;
        }
        C6372e c6372e = (C6372e) obj;
        return Intrinsics.m34617b(this.f24212a, c6372e.f24212a) && Intrinsics.m34617b(this.f24213b, c6372e.f24213b);
    }

    public int hashCode() {
        Uri uri = this.f24212a;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        Map map = this.f24213b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "UpdatesConfigurationOverride(updateUrl=" + this.f24212a + ", requestHeaders=" + this.f24213b + ")";
    }
}
