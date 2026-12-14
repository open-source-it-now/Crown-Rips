package p635z7;

import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: z7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9500b extends AbstractC9502d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9500b(JSONObject json) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
    }

    /* JADX INFO: renamed from: k */
    private final JSONObject m40356k() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        if (!jSONObjectM40363c.has("extra")) {
            return null;
        }
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            Object string = jSONObjectM40363c.getString("extra");
            if (string != null) {
                return (JSONObject) string;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (JSONObject) Double.valueOf(jSONObjectM40363c.getDouble("extra"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (JSONObject) Integer.valueOf(jSONObjectM40363c.getInt("extra"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (JSONObject) Long.valueOf(jSONObjectM40363c.getLong("extra"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (JSONObject) Boolean.valueOf(jSONObjectM40363c.getBoolean("extra"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("extra");
            if (jSONArray != null) {
                return (JSONObject) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            JSONObject jSONObject = jSONObjectM40363c.getJSONObject("extra");
            if (jSONObject != null) {
                return jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        Object obj = jSONObjectM40363c.get("extra");
        if (obj != null) {
            return (JSONObject) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }

    @Override // p635z7.AbstractC9502d
    /* JADX INFO: renamed from: a */
    public String mo40349a() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectM40356k = m40356k();
        if (jSONObjectM40356k != null) {
            boolean zHas = jSONObjectM40356k.has("eas");
            Class cls = Boolean.TYPE;
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = Double.TYPE;
            if (zHas) {
                InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                    Object string = jSONObjectM40356k.getString("eas");
                    if (string == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) string;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                    jSONObject = (JSONObject) Double.valueOf(jSONObjectM40356k.getDouble("eas"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                    jSONObject = (JSONObject) Integer.valueOf(jSONObjectM40356k.getInt("eas"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                    jSONObject = (JSONObject) Long.valueOf(jSONObjectM40356k.getLong("eas"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                    jSONObject = (JSONObject) Boolean.valueOf(jSONObjectM40356k.getBoolean("eas"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray = jSONObjectM40356k.getJSONArray("eas");
                    if (jSONArray == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) jSONArray;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                    jSONObject = jSONObjectM40356k.getJSONObject("eas");
                    if (jSONObject == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                } else {
                    Object obj = jSONObjectM40356k.get("eas");
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) obj;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject == null || !jSONObject.has("projectId")) {
                return null;
            }
            InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                String string2 = jSONObject.getString("projectId");
                if (string2 != null) {
                    return string2;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                return (String) Double.valueOf(jSONObject.getDouble("projectId"));
            }
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                return (String) Integer.valueOf(jSONObject.getInt("projectId"));
            }
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                return (String) Long.valueOf(jSONObject.getLong("projectId"));
            }
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                return (String) Boolean.valueOf(jSONObject.getBoolean("projectId"));
            }
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray2 = jSONObject.getJSONArray("projectId");
                if (jSONArray2 != null) {
                    return (String) jSONArray2;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                Object jSONObject2 = jSONObject.getJSONObject("projectId");
                if (jSONObject2 != null) {
                    return (String) jSONObject2;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            Object obj2 = jSONObject.get("projectId");
            if (obj2 != null) {
                return (String) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        return null;
    }

    @Override // p635z7.AbstractC9502d
    /* JADX INFO: renamed from: b */
    public JSONObject mo40350b() throws JSONException {
        JSONObject jSONObjectM40356k = m40356k();
        if (jSONObjectM40356k == null || !jSONObjectM40356k.has("expoGo")) {
            return null;
        }
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            Object string = jSONObjectM40356k.getString("expoGo");
            if (string != null) {
                return (JSONObject) string;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (JSONObject) Double.valueOf(jSONObjectM40356k.getDouble("expoGo"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (JSONObject) Integer.valueOf(jSONObjectM40356k.getInt("expoGo"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (JSONObject) Long.valueOf(jSONObjectM40356k.getLong("expoGo"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (JSONObject) Boolean.valueOf(jSONObjectM40356k.getBoolean("expoGo"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40356k.getJSONArray("expoGo");
            if (jSONArray != null) {
                return (JSONObject) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            JSONObject jSONObject = jSONObjectM40356k.getJSONObject("expoGo");
            if (jSONObject != null) {
                return jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        Object obj = jSONObjectM40356k.get("expoGo");
        if (obj != null) {
            return (JSONObject) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }

    @Override // p635z7.AbstractC9502d
    /* JADX INFO: renamed from: g */
    public String mo40351g() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObjectM40363c = m40363c();
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
        boolean zM34617b = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class));
        Class cls = Boolean.TYPE;
        Class cls2 = Long.TYPE;
        Class cls3 = Integer.TYPE;
        Class cls4 = Double.TYPE;
        if (zM34617b) {
            Object string = jSONObjectM40363c.getString("extra");
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
            }
            jSONObject = (JSONObject) string;
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
            jSONObject = (JSONObject) Double.valueOf(jSONObjectM40363c.getDouble("extra"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
            jSONObject = (JSONObject) Integer.valueOf(jSONObjectM40363c.getInt("extra"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
            jSONObject = (JSONObject) Long.valueOf(jSONObjectM40363c.getLong("extra"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
            jSONObject = (JSONObject) Boolean.valueOf(jSONObjectM40363c.getBoolean("extra"));
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("extra");
            if (jSONArray == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
            }
            jSONObject = (JSONObject) jSONArray;
        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            jSONObject = jSONObjectM40363c.getJSONObject("extra");
            if (jSONObject == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
            }
        } else {
            Object obj = jSONObjectM40363c.get("extra");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
            }
            jSONObject = (JSONObject) obj;
        }
        InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
            String string2 = jSONObject.getString("scopeKey");
            if (string2 != null) {
                return string2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
            return (String) Double.valueOf(jSONObject.getDouble("scopeKey"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
            return (String) Integer.valueOf(jSONObject.getInt("scopeKey"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
            return (String) Long.valueOf(jSONObject.getLong("scopeKey"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
            return (String) Boolean.valueOf(jSONObject.getBoolean("scopeKey"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray2 = jSONObject.getJSONArray("scopeKey");
            if (jSONArray2 != null) {
                return (String) jSONArray2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject2 = jSONObject.getJSONObject("scopeKey");
            if (jSONObject2 != null) {
                return (String) jSONObject2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Object obj2 = jSONObject.get("scopeKey");
        if (obj2 != null) {
            return (String) obj2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* JADX INFO: renamed from: i */
    public JSONArray m40357i() throws JSONException {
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
    public final String m40358j() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            String string = jSONObjectM40363c.getString("createdAt");
            if (string != null) {
                return string;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (String) Double.valueOf(jSONObjectM40363c.getDouble("createdAt"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (String) Integer.valueOf(jSONObjectM40363c.getInt("createdAt"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (String) Long.valueOf(jSONObjectM40363c.getLong("createdAt"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (String) Boolean.valueOf(jSONObjectM40363c.getBoolean("createdAt"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("createdAt");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject = jSONObjectM40363c.getJSONObject("createdAt");
            if (jSONObject != null) {
                return (String) jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Object obj = jSONObjectM40363c.get("createdAt");
        if (obj != null) {
            return (String) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    /* JADX INFO: renamed from: l */
    public final String m40359l() throws JSONException {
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

    /* JADX INFO: renamed from: m */
    public final JSONObject m40360m() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            Object string = jSONObjectM40363c.getString("launchAsset");
            if (string != null) {
                return (JSONObject) string;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (JSONObject) Double.valueOf(jSONObjectM40363c.getDouble("launchAsset"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (JSONObject) Integer.valueOf(jSONObjectM40363c.getInt("launchAsset"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (JSONObject) Long.valueOf(jSONObjectM40363c.getLong("launchAsset"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (JSONObject) Boolean.valueOf(jSONObjectM40363c.getBoolean("launchAsset"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("launchAsset");
            if (jSONArray != null) {
                return (JSONObject) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            JSONObject jSONObject = jSONObjectM40363c.getJSONObject("launchAsset");
            if (jSONObject != null) {
                return jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
        }
        Object obj = jSONObjectM40363c.get("launchAsset");
        if (obj != null) {
            return (JSONObject) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
    }

    /* JADX INFO: renamed from: n */
    public final String m40361n() throws JSONException {
        JSONObject jSONObjectM40363c = m40363c();
        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
            String string = jSONObjectM40363c.getString("runtimeVersion");
            if (string != null) {
                return string;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
            return (String) Double.valueOf(jSONObjectM40363c.getDouble("runtimeVersion"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
            return (String) Integer.valueOf(jSONObjectM40363c.getInt("runtimeVersion"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
            return (String) Long.valueOf(jSONObjectM40363c.getLong("runtimeVersion"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
            return (String) Boolean.valueOf(jSONObjectM40363c.getBoolean("runtimeVersion"));
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
            Object jSONArray = jSONObjectM40363c.getJSONArray("runtimeVersion");
            if (jSONArray != null) {
                return (String) jSONArray;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
            Object jSONObject = jSONObjectM40363c.getJSONObject("runtimeVersion");
            if (jSONObject != null) {
                return (String) jSONObject;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Object obj = jSONObjectM40363c.get("runtimeVersion");
        if (obj != null) {
            return (String) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }
}
