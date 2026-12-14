package p260V7;

import expo.modules.updates.C6374g;
import java.util.Date;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: V7.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2720w {

    /* JADX INFO: renamed from: b */
    public static final a f9719b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C2719v f9720a;

    /* JADX INFO: renamed from: V7.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC2720w m10596a(String jsonString) throws JSONException {
            JSONObject jSONObject;
            String string;
            JSONObject jSONObject2;
            String string2;
            JSONObject jSONObject3;
            String string3;
            String string4;
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            JSONObject jSONObject4 = new JSONObject(jsonString);
            boolean zHas = jSONObject4.has("extra");
            C2719v c2719v = null;
            Class cls = Boolean.TYPE;
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = Double.TYPE;
            if (zHas) {
                InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(JSONObject.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                    Object string5 = jSONObject4.getString("extra");
                    if (string5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) string5;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                    jSONObject = (JSONObject) Double.valueOf(jSONObject4.getDouble("extra"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                    jSONObject = (JSONObject) Integer.valueOf(jSONObject4.getInt("extra"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                    jSONObject = (JSONObject) Long.valueOf(jSONObject4.getLong("extra"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                    jSONObject = (JSONObject) Boolean.valueOf(jSONObject4.getBoolean("extra"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray = jSONObject4.getJSONArray("extra");
                    if (jSONArray == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) jSONArray;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                    jSONObject = jSONObject4.getJSONObject("extra");
                    if (jSONObject == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                } else {
                    Object obj = jSONObject4.get("extra");
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) obj;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                if (jSONObject.has("signingInfo")) {
                    InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(JSONObject.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                        Object string6 = jSONObject.getString("signingInfo");
                        if (string6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        jSONObject3 = (JSONObject) string6;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                        jSONObject3 = (JSONObject) Double.valueOf(jSONObject.getDouble("signingInfo"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                        jSONObject3 = (JSONObject) Integer.valueOf(jSONObject.getInt("signingInfo"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                        jSONObject3 = (JSONObject) Long.valueOf(jSONObject.getLong("signingInfo"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                        jSONObject3 = (JSONObject) Boolean.valueOf(jSONObject.getBoolean("signingInfo"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray2 = jSONObject.getJSONArray("signingInfo");
                        if (jSONArray2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        jSONObject3 = (JSONObject) jSONArray2;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                        jSONObject3 = jSONObject.getJSONObject("signingInfo");
                        if (jSONObject3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                    } else {
                        Object obj2 = jSONObject.get("signingInfo");
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                        }
                        jSONObject3 = (JSONObject) obj2;
                    }
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 != null) {
                    InterfaceC8064d interfaceC8064dM34599b3 = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                        string3 = jSONObject3.getString("projectId");
                        if (string3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls4))) {
                        string3 = (String) Double.valueOf(jSONObject3.getDouble("projectId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls3))) {
                        string3 = (String) Integer.valueOf(jSONObject3.getInt("projectId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                        string3 = (String) Long.valueOf(jSONObject3.getLong("projectId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                        string3 = (String) Boolean.valueOf(jSONObject3.getBoolean("projectId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray3 = jSONObject3.getJSONArray("projectId");
                        if (jSONArray3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string3 = (String) jSONArray3;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(JSONObject.class))) {
                        Object jSONObject5 = jSONObject3.getJSONObject("projectId");
                        if (jSONObject5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string3 = (String) jSONObject5;
                    } else {
                        Object obj3 = jSONObject3.get("projectId");
                        if (obj3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string3 = (String) obj3;
                    }
                    InterfaceC8064d interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                        string4 = jSONObject3.getString("scopeKey");
                        if (string4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls4))) {
                        string4 = (String) Double.valueOf(jSONObject3.getDouble("scopeKey"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls3))) {
                        string4 = (String) Integer.valueOf(jSONObject3.getInt("scopeKey"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                        string4 = (String) Long.valueOf(jSONObject3.getLong("scopeKey"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                        string4 = (String) Boolean.valueOf(jSONObject3.getBoolean("scopeKey"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray4 = jSONObject3.getJSONArray("scopeKey");
                        if (jSONArray4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) jSONArray4;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(JSONObject.class))) {
                        Object jSONObject6 = jSONObject3.getJSONObject("scopeKey");
                        if (jSONObject6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) jSONObject6;
                    } else {
                        Object obj4 = jSONObject3.get("scopeKey");
                        if (obj4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) obj4;
                    }
                    c2719v = new C2719v(string3, string4);
                }
            }
            InterfaceC8064d interfaceC8064dM34599b5 = C8010F.m34599b(String.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(String.class))) {
                string = jSONObject4.getString("type");
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls4))) {
                string = (String) Double.valueOf(jSONObject4.getDouble("type"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls3))) {
                string = (String) Integer.valueOf(jSONObject4.getInt("type"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls2))) {
                string = (String) Long.valueOf(jSONObject4.getLong("type"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls))) {
                string = (String) Boolean.valueOf(jSONObject4.getBoolean("type"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray5 = jSONObject4.getJSONArray("type");
                if (jSONArray5 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONArray5;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(JSONObject.class))) {
                Object jSONObject7 = jSONObject4.getJSONObject("type");
                if (jSONObject7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONObject7;
            } else {
                Object obj5 = jSONObject4.get("type");
                if (obj5 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) obj5;
            }
            if (Intrinsics.m34617b(string, "noUpdateAvailable")) {
                return new b(c2719v);
            }
            if (!Intrinsics.m34617b(string, "rollBackToEmbedded")) {
                throw new Error("Invalid message messageType: " + string);
            }
            C6374g c6374g = C6374g.f24218a;
            InterfaceC8064d interfaceC8064dM34599b6 = C8010F.m34599b(JSONObject.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                Object string7 = jSONObject4.getString("parameters");
                if (string7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject2 = (JSONObject) string7;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls4))) {
                jSONObject2 = (JSONObject) Double.valueOf(jSONObject4.getDouble("parameters"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls3))) {
                jSONObject2 = (JSONObject) Integer.valueOf(jSONObject4.getInt("parameters"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                jSONObject2 = (JSONObject) Long.valueOf(jSONObject4.getLong("parameters"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                jSONObject2 = (JSONObject) Boolean.valueOf(jSONObject4.getBoolean("parameters"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray6 = jSONObject4.getJSONArray("parameters");
                if (jSONArray6 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject2 = (JSONObject) jSONArray6;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(JSONObject.class))) {
                jSONObject2 = jSONObject4.getJSONObject("parameters");
                if (jSONObject2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } else {
                Object obj6 = jSONObject4.get("parameters");
                if (obj6 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject2 = (JSONObject) obj6;
            }
            InterfaceC8064d interfaceC8064dM34599b7 = C8010F.m34599b(String.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                string2 = jSONObject2.getString("commitTime");
                if (string2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls4))) {
                string2 = (String) Double.valueOf(jSONObject2.getDouble("commitTime"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls3))) {
                string2 = (String) Integer.valueOf(jSONObject2.getInt("commitTime"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                string2 = (String) Long.valueOf(jSONObject2.getLong("commitTime"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                string2 = (String) Boolean.valueOf(jSONObject2.getBoolean("commitTime"));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray7 = jSONObject2.getJSONArray("commitTime");
                if (jSONArray7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string2 = (String) jSONArray7;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(JSONObject.class))) {
                Object jSONObject8 = jSONObject2.getJSONObject("commitTime");
                if (jSONObject8 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string2 = (String) jSONObject8;
            } else {
                Object obj7 = jSONObject2.get("commitTime");
                if (obj7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string2 = (String) obj7;
            }
            return new c(c6374g.m27270j(string2), c2719v);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V7.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC2720w {
        public b(C2719v c2719v) {
            super(c2719v, null);
        }
    }

    /* JADX INFO: renamed from: V7.w$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC2720w {

        /* JADX INFO: renamed from: c */
        private final Date f9721c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Date commitTime, C2719v c2719v) {
            super(c2719v, null);
            Intrinsics.checkNotNullParameter(commitTime, "commitTime");
            this.f9721c = commitTime;
        }

        /* JADX INFO: renamed from: b */
        public final Date m10597b() {
            return this.f9721c;
        }
    }

    public /* synthetic */ AbstractC2720w(C2719v c2719v, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2719v);
    }

    /* JADX INFO: renamed from: a */
    public final C2719v m10595a() {
        return this.f9720a;
    }

    private AbstractC2720w(C2719v c2719v) {
        this.f9720a = c2719v;
    }
}
