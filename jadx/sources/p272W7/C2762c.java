package p272W7;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;

/* JADX INFO: renamed from: W7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2762c {

    /* JADX INFO: renamed from: i */
    public static final a f9818i = new a(null);

    /* JADX INFO: renamed from: a */
    private final long f9819a;

    /* JADX INFO: renamed from: b */
    private final String f9820b;

    /* JADX INFO: renamed from: c */
    private final String f9821c;

    /* JADX INFO: renamed from: d */
    private final String f9822d;

    /* JADX INFO: renamed from: e */
    private final Long f9823e;

    /* JADX INFO: renamed from: f */
    private final String f9824f;

    /* JADX INFO: renamed from: g */
    private final String f9825g;

    /* JADX INFO: renamed from: h */
    private final List f9826h;

    /* JADX INFO: renamed from: W7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2762c m10714a(String json) {
            Long lValueOf;
            String string;
            String string2;
            String string3;
            Long lValueOf2;
            Long l10;
            String string4;
            String str;
            String string5;
            String str2;
            JSONArray jSONArray;
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                JSONObject jSONObject = new JSONObject(json);
                InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(Long.class);
                boolean zM34617b = Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class));
                Class cls = Boolean.TYPE;
                Class cls2 = Long.TYPE;
                Class cls3 = Integer.TYPE;
                Class cls4 = Double.TYPE;
                if (zM34617b) {
                    Object string6 = jSONObject.getString("timestamp");
                    if (string6 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) string6;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                    lValueOf = (Long) Double.valueOf(jSONObject.getDouble("timestamp"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                    lValueOf = (Long) Integer.valueOf(jSONObject.getInt("timestamp"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                    lValueOf = Long.valueOf(jSONObject.getLong("timestamp"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                    lValueOf = (Long) Boolean.valueOf(jSONObject.getBoolean("timestamp"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray2 = jSONObject.getJSONArray("timestamp");
                    if (jSONArray2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) jSONArray2;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                    Object jSONObject2 = jSONObject.getJSONObject("timestamp");
                    if (jSONObject2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) jSONObject2;
                } else {
                    Object obj = jSONObject.get("timestamp");
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    lValueOf = (Long) obj;
                }
                long jLongValue = lValueOf.longValue();
                InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                    string = jSONObject.getString("message");
                    if (string == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                    string = (String) Double.valueOf(jSONObject.getDouble("message"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                    string = (String) Integer.valueOf(jSONObject.getInt("message"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                    string = (String) Long.valueOf(jSONObject.getLong("message"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                    string = (String) Boolean.valueOf(jSONObject.getBoolean("message"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray3 = jSONObject.getJSONArray("message");
                    if (jSONArray3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string = (String) jSONArray3;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                    Object jSONObject3 = jSONObject.getJSONObject("message");
                    if (jSONObject3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string = (String) jSONObject3;
                } else {
                    Object obj2 = jSONObject.get("message");
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string = (String) obj2;
                }
                String str3 = string;
                InterfaceC8064d interfaceC8064dM34599b3 = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                    string2 = jSONObject.getString("code");
                    if (string2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls4))) {
                    string2 = (String) Double.valueOf(jSONObject.getDouble("code"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls3))) {
                    string2 = (String) Integer.valueOf(jSONObject.getInt("code"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                    string2 = (String) Long.valueOf(jSONObject.getLong("code"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                    string2 = (String) Boolean.valueOf(jSONObject.getBoolean("code"));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray4 = jSONObject.getJSONArray("code");
                    if (jSONArray4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string2 = (String) jSONArray4;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(JSONObject.class))) {
                    Object jSONObject4 = jSONObject.getJSONObject("code");
                    if (jSONObject4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string2 = (String) jSONObject4;
                } else {
                    Object obj3 = jSONObject.get("code");
                    if (obj3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string2 = (String) obj3;
                }
                String str4 = string2;
                InterfaceC8064d interfaceC8064dM34599b4 = C8010F.m34599b(String.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(String.class))) {
                    string3 = jSONObject.getString(FirebaseAnalytics.Param.LEVEL);
                    if (string3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls4))) {
                    string3 = (String) Double.valueOf(jSONObject.getDouble(FirebaseAnalytics.Param.LEVEL));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls3))) {
                    string3 = (String) Integer.valueOf(jSONObject.getInt(FirebaseAnalytics.Param.LEVEL));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls2))) {
                    string3 = (String) Long.valueOf(jSONObject.getLong(FirebaseAnalytics.Param.LEVEL));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(cls))) {
                    string3 = (String) Boolean.valueOf(jSONObject.getBoolean(FirebaseAnalytics.Param.LEVEL));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(JSONArray.class))) {
                    Object jSONArray5 = jSONObject.getJSONArray(FirebaseAnalytics.Param.LEVEL);
                    if (jSONArray5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string3 = (String) jSONArray5;
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b4, C8010F.m34599b(JSONObject.class))) {
                    Object jSONObject5 = jSONObject.getJSONObject(FirebaseAnalytics.Param.LEVEL);
                    if (jSONObject5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string3 = (String) jSONObject5;
                } else {
                    Object obj4 = jSONObject.get(FirebaseAnalytics.Param.LEVEL);
                    if (obj4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    string3 = (String) obj4;
                }
                String str5 = string3;
                if (jSONObject.has("duration")) {
                    InterfaceC8064d interfaceC8064dM34599b5 = C8010F.m34599b(Long.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(String.class))) {
                        Object string7 = jSONObject.getString("duration");
                        if (string7 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf2 = (Long) string7;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls4))) {
                        lValueOf2 = (Long) Double.valueOf(jSONObject.getDouble("duration"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls3))) {
                        lValueOf2 = (Long) Integer.valueOf(jSONObject.getInt("duration"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls2))) {
                        lValueOf2 = Long.valueOf(jSONObject.getLong("duration"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(cls))) {
                        lValueOf2 = (Long) Boolean.valueOf(jSONObject.getBoolean("duration"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray6 = jSONObject.getJSONArray("duration");
                        if (jSONArray6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf2 = (Long) jSONArray6;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b5, C8010F.m34599b(JSONObject.class))) {
                        Object jSONObject6 = jSONObject.getJSONObject("duration");
                        if (jSONObject6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf2 = (Long) jSONObject6;
                    } else {
                        Object obj5 = jSONObject.get("duration");
                        if (obj5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                        }
                        lValueOf2 = (Long) obj5;
                    }
                    l10 = lValueOf2;
                } else {
                    l10 = null;
                }
                if (jSONObject.has("updateId")) {
                    InterfaceC8064d interfaceC8064dM34599b6 = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(String.class))) {
                        string4 = jSONObject.getString("updateId");
                        if (string4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls4))) {
                        string4 = (String) Double.valueOf(jSONObject.getDouble("updateId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls3))) {
                        string4 = (String) Integer.valueOf(jSONObject.getInt("updateId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls2))) {
                        string4 = (String) Long.valueOf(jSONObject.getLong("updateId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(cls))) {
                        string4 = (String) Boolean.valueOf(jSONObject.getBoolean("updateId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray7 = jSONObject.getJSONArray("updateId");
                        if (jSONArray7 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) jSONArray7;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b6, C8010F.m34599b(JSONObject.class))) {
                        Object jSONObject7 = jSONObject.getJSONObject("updateId");
                        if (jSONObject7 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) jSONObject7;
                    } else {
                        Object obj6 = jSONObject.get("updateId");
                        if (obj6 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string4 = (String) obj6;
                    }
                    str = string4;
                } else {
                    str = null;
                }
                if (jSONObject.has("assetId")) {
                    InterfaceC8064d interfaceC8064dM34599b7 = C8010F.m34599b(String.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(String.class))) {
                        string5 = jSONObject.getString("assetId");
                        if (string5 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls4))) {
                        string5 = (String) Double.valueOf(jSONObject.getDouble("assetId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls3))) {
                        string5 = (String) Integer.valueOf(jSONObject.getInt("assetId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls2))) {
                        string5 = (String) Long.valueOf(jSONObject.getLong("assetId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(cls))) {
                        string5 = (String) Boolean.valueOf(jSONObject.getBoolean("assetId"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(JSONArray.class))) {
                        Object jSONArray8 = jSONObject.getJSONArray("assetId");
                        if (jSONArray8 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string5 = (String) jSONArray8;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b7, C8010F.m34599b(JSONObject.class))) {
                        Object jSONObject8 = jSONObject.getJSONObject("assetId");
                        if (jSONObject8 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string5 = (String) jSONObject8;
                    } else {
                        Object obj7 = jSONObject.get("assetId");
                        if (obj7 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        string5 = (String) obj7;
                    }
                    str2 = string5;
                } else {
                    str2 = null;
                }
                if (jSONObject.has("stacktrace")) {
                    InterfaceC8064d interfaceC8064dM34599b8 = C8010F.m34599b(JSONArray.class);
                    if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(String.class))) {
                        Object string8 = jSONObject.getString("stacktrace");
                        if (string8 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                        }
                        jSONArray = (JSONArray) string8;
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls4))) {
                        jSONArray = (JSONArray) Double.valueOf(jSONObject.getDouble("stacktrace"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls3))) {
                        jSONArray = (JSONArray) Integer.valueOf(jSONObject.getInt("stacktrace"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls2))) {
                        jSONArray = (JSONArray) Long.valueOf(jSONObject.getLong("stacktrace"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(cls))) {
                        jSONArray = (JSONArray) Boolean.valueOf(jSONObject.getBoolean("stacktrace"));
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(JSONArray.class))) {
                        jSONArray = jSONObject.getJSONArray("stacktrace");
                        if (jSONArray == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                        }
                    } else if (Intrinsics.m34617b(interfaceC8064dM34599b8, C8010F.m34599b(JSONObject.class))) {
                        Object jSONObject9 = jSONObject.getJSONObject("stacktrace");
                        if (jSONObject9 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                        }
                        jSONArray = (JSONArray) jSONObject9;
                    } else {
                        Object obj8 = jSONObject.get("stacktrace");
                        if (obj8 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                        }
                        jSONArray = (JSONArray) obj8;
                    }
                } else {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    int length = jSONArray.length();
                    ArrayList arrayList2 = new ArrayList(length);
                    for (int i10 = 0; i10 < length; i10++) {
                        arrayList2.add(jSONArray.getString(i10));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                return new C2762c(jLongValue, str3, str4, str5, l10, str, str2, arrayList);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final Long m10715b(String json) {
            Object objM35233b;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(Long.valueOf(new JSONObject(json).getLong("timestamp")));
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            if (C8208m.m35237f(objM35233b)) {
                objM35233b = null;
            }
            return (Long) objM35233b;
        }

        private a() {
        }
    }

    public C2762c(long j10, String message, String code, String level, Long l10, String str, String str2, List list) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(level, "level");
        this.f9819a = j10;
        this.f9820b = message;
        this.f9821c = code;
        this.f9822d = level;
        this.f9823e = l10;
        this.f9824f = str;
        this.f9825g = str2;
        this.f9826h = list;
    }

    /* JADX INFO: renamed from: a */
    public final String m10706a() throws JSONException {
        JSONObject jSONObject = new JSONObject(AbstractC7944L.m34336l(AbstractC8213r.m35247a("timestamp", Long.valueOf(this.f9819a)), AbstractC8213r.m35247a("message", this.f9820b), AbstractC8213r.m35247a("code", this.f9821c), AbstractC8213r.m35247a(FirebaseAnalytics.Param.LEVEL, this.f9822d)));
        Long l10 = this.f9823e;
        if (l10 != null) {
            jSONObject.put("duration", l10.longValue());
        }
        String str = this.f9824f;
        if (str != null) {
            jSONObject.put("updateId", str);
        }
        String str2 = this.f9825g;
        if (str2 != null) {
            jSONObject.put("assetId", str2);
        }
        List list = this.f9826h;
        if (list != null && !list.isEmpty()) {
            jSONObject.put("stacktrace", new JSONArray((Collection) this.f9826h));
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final String m10707b() {
        return this.f9825g;
    }

    /* JADX INFO: renamed from: c */
    public final String m10708c() {
        return this.f9821c;
    }

    /* JADX INFO: renamed from: d */
    public final String m10709d() {
        return this.f9822d;
    }

    /* JADX INFO: renamed from: e */
    public final String m10710e() {
        return this.f9820b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2762c)) {
            return false;
        }
        C2762c c2762c = (C2762c) obj;
        return this.f9819a == c2762c.f9819a && Intrinsics.m34617b(this.f9820b, c2762c.f9820b) && Intrinsics.m34617b(this.f9821c, c2762c.f9821c) && Intrinsics.m34617b(this.f9822d, c2762c.f9822d) && Intrinsics.m34617b(this.f9823e, c2762c.f9823e) && Intrinsics.m34617b(this.f9824f, c2762c.f9824f) && Intrinsics.m34617b(this.f9825g, c2762c.f9825g) && Intrinsics.m34617b(this.f9826h, c2762c.f9826h);
    }

    /* JADX INFO: renamed from: f */
    public final List m10711f() {
        return this.f9826h;
    }

    /* JADX INFO: renamed from: g */
    public final long m10712g() {
        return this.f9819a;
    }

    /* JADX INFO: renamed from: h */
    public final String m10713h() {
        return this.f9824f;
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.f9819a) * 31) + this.f9820b.hashCode()) * 31) + this.f9821c.hashCode()) * 31) + this.f9822d.hashCode()) * 31;
        Long l10 = this.f9823e;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.f9824f;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9825g;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f9826h;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "UpdatesLogEntry(timestamp=" + this.f9819a + ", message=" + this.f9820b + ", code=" + this.f9821c + ", level=" + this.f9822d + ", duration=" + this.f9823e + ", updateId=" + this.f9824f + ", assetId=" + this.f9825g + ", stacktrace=" + this.f9826h + ")";
    }
}
