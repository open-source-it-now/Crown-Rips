package p635z7;

import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: z7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9502d {

    /* JADX INFO: renamed from: b */
    public static final a f35492b = new a(null);

    /* JADX INFO: renamed from: a */
    private final JSONObject f35493a;

    /* JADX INFO: renamed from: z7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC9502d m40368a(JSONObject manifestJson) throws Exception {
            Intrinsics.checkNotNullParameter(manifestJson, "manifestJson");
            if (manifestJson.has("releaseId")) {
                throw new Exception("Legacy manifests are no longer supported");
            }
            return manifestJson.has("metadata") ? new C9500b(manifestJson) : new C9499a(manifestJson);
        }

        private a() {
        }
    }

    public AbstractC9502d(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f35493a = json;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo40349a();

    /* JADX INFO: renamed from: b */
    public abstract JSONObject mo40350b();

    /* JADX INFO: renamed from: c */
    protected final JSONObject m40363c() {
        return this.f35493a;
    }

    /* JADX INFO: renamed from: d */
    public final String m40364d() throws JSONException {
        JSONObject jSONObject = this.f35493a;
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            String string = jSONObject.getString("id");
            if (string != null) {
                return string;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (String) Double.valueOf(jSONObject.getDouble("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (String) Integer.valueOf(jSONObject.getInt("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (String) Long.valueOf(jSONObject.getLong("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (String) Boolean.valueOf(jSONObject.getBoolean("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObject.getJSONArray("id");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject2 = jSONObject.getJSONObject("id");
            if (jSONObject2 != null) {
                return (String) jSONObject2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Object obj = jSONObject.get("id");
        if (obj != null) {
            return (String) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m40365e() throws JSONException {
        JSONObject jSONObject = this.f35493a;
        if (!jSONObject.has("metadata")) {
            return null;
        }
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            Object string = jSONObject.getString("metadata");
            if (string != null) {
                return (JSONObject) string;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (JSONObject) Double.valueOf(jSONObject.getDouble("metadata"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (JSONObject) Integer.valueOf(jSONObject.getInt("metadata"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (JSONObject) Long.valueOf(jSONObject.getLong("metadata"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (JSONObject) Boolean.valueOf(jSONObject.getBoolean("metadata"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObject.getJSONArray("metadata");
            if (jSONArray != null) {
                return (JSONObject) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
            if (jSONObject2 != null) {
                return jSONObject2;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        Object obj = jSONObject.get("metadata");
        if (obj != null) {
            return (JSONObject) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m40366f() {
        return this.f35493a;
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo40351g();

    /* JADX WARN: Code duplicated, block: B:94:0x01a2  */
    /* JADX INFO: renamed from: h */
    public final boolean m40367h() {
        JSONObject jSONObject;
        boolean zBooleanValue;
        Boolean boolValueOf;
        JSONObject jSONObjectMo40350b = mo40350b();
        if (jSONObjectMo40350b == null) {
            return false;
        }
        try {
            if (jSONObjectMo40350b.has("developer")) {
                boolean zHas = jSONObjectMo40350b.has("packagerOpts");
                Class cls = Boolean.TYPE;
                Class cls2 = Long.TYPE;
                Class cls3 = Integer.TYPE;
                Class cls4 = Double.TYPE;
                Boolean bool = null;
                if (zHas) {
                    InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                        Object string = jSONObjectMo40350b.getString("packagerOpts");
                        if (string == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        jSONObject = (JSONObject) string;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                        jSONObject = (JSONObject) Double.valueOf(jSONObjectMo40350b.getDouble("packagerOpts"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                        jSONObject = (JSONObject) Integer.valueOf(jSONObjectMo40350b.getInt("packagerOpts"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                        jSONObject = (JSONObject) Long.valueOf(jSONObjectMo40350b.getLong("packagerOpts"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                        jSONObject = (JSONObject) Boolean.valueOf(jSONObjectMo40350b.getBoolean("packagerOpts"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray = jSONObjectMo40350b.getJSONArray("packagerOpts");
                        if (jSONArray == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        jSONObject = (JSONObject) jSONArray;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                        jSONObject = jSONObjectMo40350b.getJSONObject("packagerOpts");
                        if (jSONObject == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    } else {
                        Object obj = jSONObjectMo40350b.get("packagerOpts");
                        if (obj == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        jSONObject = (JSONObject) obj;
                    }
                } else {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    zBooleanValue = false;
                } else {
                    if (jSONObject.has("dev")) {
                        InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(Boolean.class);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                            Object string2 = jSONObject.getString("dev");
                            if (string2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                            boolValueOf = (Boolean) string2;
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                            boolValueOf = (Boolean) Double.valueOf(jSONObject.getDouble("dev"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                            boolValueOf = (Boolean) Integer.valueOf(jSONObject.getInt("dev"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                            boolValueOf = (Boolean) Long.valueOf(jSONObject.getLong("dev"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                            boolValueOf = Boolean.valueOf(jSONObject.getBoolean("dev"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                            Object jSONArray2 = jSONObject.getJSONArray("dev");
                            if (jSONArray2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                            boolValueOf = (Boolean) jSONArray2;
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                            Object jSONObject2 = jSONObject.getJSONObject("dev");
                            if (jSONObject2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                            boolValueOf = (Boolean) jSONObject2;
                        } else {
                            Object obj2 = jSONObject.get("dev");
                            if (obj2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                            boolValueOf = (Boolean) obj2;
                        }
                        bool = boolValueOf;
                    }
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        } catch (JSONException unused) {
        }
        return false;
    }

    public String toString() {
        String string = m40366f().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
