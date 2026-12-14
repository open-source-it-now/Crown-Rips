package p635z7;

import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: z7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9499a extends AbstractC9502d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9499a(JSONObject json) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
    }

    @Override // p635z7.AbstractC9502d
    /* JADX INFO: renamed from: a */
    public String mo40349a() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        if (!jSONObjectM40363c.has("projectId")) {
            return null;
        }
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            String string = jSONObjectM40363c.getString("projectId");
            if (string != null) {
                return string;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (String) Double.valueOf(jSONObjectM40363c.getDouble("projectId"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (String) Integer.valueOf(jSONObjectM40363c.getInt("projectId"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (String) Long.valueOf(jSONObjectM40363c.getLong("projectId"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (String) Boolean.valueOf(jSONObjectM40363c.getBoolean("projectId"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("projectId");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject = jSONObjectM40363c.getJSONObject("projectId");
            if (jSONObject != null) {
                return (String) jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Object obj = jSONObjectM40363c.get("projectId");
        if (obj != null) {
            return (String) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    @Override // p635z7.AbstractC9502d
    /* JADX INFO: renamed from: b */
    public JSONObject mo40350b() {
        return m40363c();
    }

    @Override // p635z7.AbstractC9502d
    /* JADX INFO: renamed from: g */
    public String mo40351g() throws JSONException {
        String string;
        JSONObject jSONObjectM40363c = m40363c();
        if (jSONObjectM40363c.has("scopeKey")) {
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                string = jSONObjectM40363c.getString("scopeKey");
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
                string = (String) Double.valueOf(jSONObjectM40363c.getDouble("scopeKey"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
                string = (String) Integer.valueOf(jSONObjectM40363c.getInt("scopeKey"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
                string = (String) Long.valueOf(jSONObjectM40363c.getLong("scopeKey"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                string = (String) Boolean.valueOf(jSONObjectM40363c.getBoolean("scopeKey"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray = jSONObjectM40363c.getJSONArray("scopeKey");
                if (jSONArray == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONArray;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                Object jSONObject = jSONObjectM40363c.getJSONObject("scopeKey");
                if (jSONObject == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONObject;
            } else {
                Object obj = jSONObjectM40363c.get("scopeKey");
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) obj;
            }
        } else {
            string = null;
        }
        return string == null ? m40355l() : string;
    }

    /* JADX INFO: renamed from: i */
    public JSONArray m40352i() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        if (!jSONObjectM40363c.has("assets")) {
            return null;
        }
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONArray.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            Object string = jSONObjectM40363c.getString("assets");
            if (string != null) {
                return (JSONArray) string;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (JSONArray) Double.valueOf(jSONObjectM40363c.getDouble("assets"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (JSONArray) Integer.valueOf(jSONObjectM40363c.getInt("assets"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (JSONArray) Long.valueOf(jSONObjectM40363c.getLong("assets"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (JSONArray) Boolean.valueOf(jSONObjectM40363c.getBoolean("assets"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            JSONArray jSONArray = jSONObjectM40363c.getJSONArray("assets");
            if (jSONArray != null) {
                return jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject = jSONObjectM40363c.getJSONObject("assets");
            if (jSONObject != null) {
                return (JSONArray) jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
        }
        Object obj = jSONObjectM40363c.get("assets");
        if (obj != null) {
            return (JSONArray) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
    }

    /* JADX INFO: renamed from: j */
    public final long m40353j() throws JSONException {
        Long lValueOf;
        JSONObject jSONObjectM40363c = m40363c();
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(Long.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            Object string = jSONObjectM40363c.getString("commitTime");
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            lValueOf = (Long) string;
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            lValueOf = (Long) Double.valueOf(jSONObjectM40363c.getDouble("commitTime"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            lValueOf = (Long) Integer.valueOf(jSONObjectM40363c.getInt("commitTime"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            lValueOf = Long.valueOf(jSONObjectM40363c.getLong("commitTime"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            lValueOf = (Long) Boolean.valueOf(jSONObjectM40363c.getBoolean("commitTime"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("commitTime");
            if (jSONArray == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            lValueOf = (Long) jSONArray;
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject = jSONObjectM40363c.getJSONObject("commitTime");
            if (jSONObject == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            lValueOf = (Long) jSONObject;
        } else {
            Object obj = jSONObjectM40363c.get("commitTime");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            lValueOf = (Long) obj;
        }
        return lValueOf.longValue();
    }

    /* JADX INFO: renamed from: k */
    public final String m40354k() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            String string = jSONObjectM40363c.getString("id");
            if (string != null) {
                return string;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (String) Double.valueOf(jSONObjectM40363c.getDouble("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (String) Integer.valueOf(jSONObjectM40363c.getInt("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (String) Long.valueOf(jSONObjectM40363c.getLong("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (String) Boolean.valueOf(jSONObjectM40363c.getBoolean("id"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("id");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject = jSONObjectM40363c.getJSONObject("id");
            if (jSONObject != null) {
                return (String) jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Object obj = jSONObjectM40363c.get("id");
        if (obj != null) {
            return (String) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* JADX INFO: renamed from: l */
    public String m40355l() throws JSONException {
        String string;
        JSONObject jSONObjectM40363c = m40363c();
        if (jSONObjectM40363c.has("originalFullName")) {
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                string = jSONObjectM40363c.getString("originalFullName");
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
                string = (String) Double.valueOf(jSONObjectM40363c.getDouble("originalFullName"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
                string = (String) Integer.valueOf(jSONObjectM40363c.getInt("originalFullName"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
                string = (String) Long.valueOf(jSONObjectM40363c.getLong("originalFullName"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                string = (String) Boolean.valueOf(jSONObjectM40363c.getBoolean("originalFullName"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray = jSONObjectM40363c.getJSONArray("originalFullName");
                if (jSONArray == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONArray;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                Object jSONObject = jSONObjectM40363c.getJSONObject("originalFullName");
                if (jSONObject == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONObject;
            } else {
                Object obj = jSONObjectM40363c.get("originalFullName");
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) obj;
            }
        } else {
            string = null;
        }
        return string == null ? m40364d() : string;
    }
}
