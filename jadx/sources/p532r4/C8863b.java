package p532r4;

import java.util.HashMap;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p462l8.AbstractC8213r;
import p545s4.C8958a;

/* JADX INFO: renamed from: r4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8863b {

    /* JADX INFO: renamed from: a */
    public static final C8863b f33187a = new C8863b();

    /* JADX INFO: renamed from: b */
    private static final HashMap f33188b = AbstractC7944L.m34335k(AbstractC8213r.m35247a(String.class, new a()), AbstractC8213r.m35247a(String[].class, new b()), AbstractC8213r.m35247a(JSONArray.class, new c()));

    /* JADX INFO: renamed from: r4.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements d {
        a() {
        }

        @Override // p532r4.C8863b.d
        /* JADX INFO: renamed from: a */
        public void mo37887a(JSONObject json, String key, Object obj) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(key, "key");
            json.put(key, obj);
        }
    }

    /* JADX INFO: renamed from: r4.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements d {
        b() {
        }

        @Override // p532r4.C8863b.d
        /* JADX INFO: renamed from: a */
        public void mo37887a(JSONObject json, String key, Object obj) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(key, "key");
            JSONArray jSONArray = new JSONArray();
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.String?>");
            for (String str : (String[]) obj) {
                jSONArray.put(str);
            }
            json.put(key, jSONArray);
        }
    }

    /* JADX INFO: renamed from: r4.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements d {
        c() {
        }

        @Override // p532r4.C8863b.d
        /* JADX INFO: renamed from: a */
        public void mo37887a(JSONObject json, String key, Object obj) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(key, "key");
            throw new IllegalArgumentException("JSONArray's are not supported in bundles.");
        }
    }

    /* JADX INFO: renamed from: r4.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface d {
        /* JADX INFO: renamed from: a */
        void mo37887a(JSONObject jSONObject, String str, Object obj);
    }

    private C8863b() {
    }

    /* JADX INFO: renamed from: a */
    public static final JSONObject m37886a(C8958a c8958a) {
        if (c8958a == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : c8958a.m38301c()) {
            Object objM38300b = c8958a.m38300b(str);
            if (objM38300b != null) {
                d dVar = (d) f33188b.get(objM38300b.getClass());
                if (dVar == null) {
                    throw new IllegalArgumentException("Unsupported type: " + objM38300b.getClass());
                }
                dVar.mo37887a(jSONObject, str, objM38300b);
            }
        }
        return jSONObject;
    }
}
