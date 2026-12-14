package p284X7;

import android.net.Uri;
import android.util.Log;
import expo.modules.updates.C6360d;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p212R7.EnumC2168b;
import p462l8.AbstractC8202g;
import p635z7.C9499a;

/* JADX INFO: renamed from: X7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2848d implements InterfaceC2861q {

    /* JADX INFO: renamed from: l */
    public static final a f10206l = new a(null);

    /* JADX INFO: renamed from: m */
    private static final String f10207m = C2848d.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final C9499a f10208a;

    /* JADX INFO: renamed from: b */
    private final UUID f10209b;

    /* JADX INFO: renamed from: c */
    private final String f10210c;

    /* JADX INFO: renamed from: d */
    private final Date f10211d;

    /* JADX INFO: renamed from: e */
    private final String f10212e;

    /* JADX INFO: renamed from: f */
    private final JSONArray f10213f;

    /* JADX INFO: renamed from: g */
    private final Uri f10214g;

    /* JADX INFO: renamed from: h */
    private final Map f10215h;

    /* JADX INFO: renamed from: i */
    private final Lazy f10216i;

    /* JADX INFO: renamed from: j */
    private final Lazy f10217j;

    /* JADX INFO: renamed from: k */
    private final boolean f10218k;

    /* JADX INFO: renamed from: X7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2848d m11140a(C9499a manifest, C6360d configuration) {
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            UUID uuidFromString = UUID.fromString(manifest.m40354k());
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
            return new C2848d(manifest, uuidFromString, configuration.m27163s(), new Date(manifest.m40353j()), configuration.m27161q(), manifest.m40352i(), configuration.m27158n(), configuration.m27157m(), null);
        }

        private a() {
        }
    }

    public /* synthetic */ C2848d(C9499a c9499a, UUID uuid, String str, Date date, String str2, JSONArray jSONArray, Uri uri, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(c9499a, uuid, str, date, str2, jSONArray, uri, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final List m11133g(C2848d c2848d) {
        String string;
        String string2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        ArrayList arrayList = new ArrayList();
        C2076a c2076a = new C2076a("bundle-" + c2848d.f10209b, "js");
        c2076a.m7998C(true);
        c2076a.m8028v("index.android.bundle");
        arrayList.add(c2076a);
        JSONArray jSONArray3 = c2848d.f10213f;
        if (jSONArray3 != null && jSONArray3.length() > 0) {
            int length = c2848d.f10213f.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    JSONObject jSONObject = c2848d.f10213f.getJSONObject(i10);
                    C2076a c2076a2 = new C2076a(jSONObject.getString("packagerHash"), jSONObject.getString("type"));
                    Intrinsics.m34619d(jSONObject);
                    boolean zHas = jSONObject.has("resourcesFilename");
                    Class cls = Boolean.TYPE;
                    Class cls2 = Long.TYPE;
                    Class cls3 = Integer.TYPE;
                    Class cls4 = Double.TYPE;
                    if (zHas) {
                        InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                            string = jSONObject.getString("resourcesFilename");
                            if (string == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls4))) {
                            string = (String) Double.valueOf(jSONObject.getDouble("resourcesFilename"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls3))) {
                            string = (String) Integer.valueOf(jSONObject.getInt("resourcesFilename"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls2))) {
                            string = (String) Long.valueOf(jSONObject.getLong("resourcesFilename"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(cls))) {
                            string = (String) Boolean.valueOf(jSONObject.getBoolean("resourcesFilename"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                            Object jSONArray4 = jSONObject.getJSONArray("resourcesFilename");
                            if (jSONArray4 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            string = (String) jSONArray4;
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                            Object jSONObject2 = jSONObject.getJSONObject("resourcesFilename");
                            if (jSONObject2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            string = (String) jSONObject2;
                        } else {
                            Object obj = jSONObject.get("resourcesFilename");
                            if (obj == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            string = (String) obj;
                        }
                    } else {
                        string = null;
                    }
                    c2076a2.m8002G(string);
                    if (jSONObject.has("resourcesFolder")) {
                        InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(String.class);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(String.class))) {
                            string2 = jSONObject.getString("resourcesFolder");
                            if (string2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls4))) {
                            string2 = (String) Double.valueOf(jSONObject.getDouble("resourcesFolder"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls3))) {
                            string2 = (String) Integer.valueOf(jSONObject.getInt("resourcesFolder"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls2))) {
                            string2 = (String) Long.valueOf(jSONObject.getLong("resourcesFolder"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(cls))) {
                            string2 = (String) Boolean.valueOf(jSONObject.getBoolean("resourcesFolder"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONArray.class))) {
                            Object jSONArray5 = jSONObject.getJSONArray("resourcesFolder");
                            if (jSONArray5 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            string2 = (String) jSONArray5;
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b2, C8010F.m34599b(JSONObject.class))) {
                            Object jSONObject3 = jSONObject.getJSONObject("resourcesFolder");
                            if (jSONObject3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            string2 = (String) jSONObject3;
                        } else {
                            Object obj2 = jSONObject.get("resourcesFolder");
                            if (obj2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            string2 = (String) obj2;
                        }
                    } else {
                        string2 = null;
                    }
                    c2076a2.m8003H(string2);
                    if (jSONObject.has("scales")) {
                        InterfaceC8064d interfaceC8064dM34599b3 = C8010F.m34599b(JSONArray.class);
                        if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(String.class))) {
                            Object string3 = jSONObject.getString("scales");
                            if (string3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                            }
                            jSONArray = (JSONArray) string3;
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls4))) {
                            jSONArray = (JSONArray) Double.valueOf(jSONObject.getDouble("scales"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls3))) {
                            jSONArray = (JSONArray) Integer.valueOf(jSONObject.getInt("scales"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls2))) {
                            jSONArray = (JSONArray) Long.valueOf(jSONObject.getLong("scales"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(cls))) {
                            jSONArray = (JSONArray) Boolean.valueOf(jSONObject.getBoolean("scales"));
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(JSONArray.class))) {
                            jSONArray = jSONObject.getJSONArray("scales");
                            if (jSONArray == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                            }
                        } else if (Intrinsics.m34617b(interfaceC8064dM34599b3, C8010F.m34599b(JSONObject.class))) {
                            Object jSONObject4 = jSONObject.getJSONObject("scales");
                            if (jSONObject4 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                            }
                            jSONArray = (JSONArray) jSONObject4;
                        } else {
                            Object obj3 = jSONObject.get("scales");
                            if (obj3 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                            }
                            jSONArray = (JSONArray) obj3;
                        }
                        jSONArray2 = jSONArray;
                    } else {
                        jSONArray2 = null;
                    }
                    if (jSONArray2 != null && jSONArray2.length() > 1) {
                        c2076a2.m8004I(Float.valueOf((float) jSONObject.optDouble("scale")));
                        int length2 = jSONArray2.length();
                        Float[] fArr = new Float[length2];
                        for (int i11 = 0; i11 < length2; i11++) {
                            fArr[i11] = Float.valueOf(0.0f);
                        }
                        int length3 = jSONArray2.length();
                        for (int i12 = 0; i12 < length3; i12++) {
                            fArr[i12] = Float.valueOf((float) jSONArray2.getDouble(i12));
                        }
                        c2076a2.m8005J(fArr);
                    }
                    arrayList.add(c2076a2);
                } catch (JSONException e10) {
                    Log.e(f10207m, "Could not read asset from manifest", e10);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final C2079d m11134i(C2848d c2848d) {
        C2079d c2079d = new C2079d(c2848d.f10209b, c2848d.f10211d, c2848d.f10212e, c2848d.f10210c, c2848d.mo11135a().m40366f(), c2848d.f10214g, c2848d.f10215h);
        c2079d.m8062v(EnumC2168b.EMBEDDED);
        return c2079d;
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: b */
    public List mo11136b() {
        return (List) this.f10217j.getValue();
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: c */
    public boolean mo11137c() {
        return this.f10218k;
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: d */
    public C2079d mo11138d() {
        return (C2079d) this.f10216i.getValue();
    }

    @Override // p284X7.InterfaceC2861q
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C9499a mo11135a() {
        return this.f10208a;
    }

    private C2848d(C9499a c9499a, UUID uuid, String str, Date date, String str2, JSONArray jSONArray, Uri uri, Map map) {
        this.f10208a = c9499a;
        this.f10209b = uuid;
        this.f10210c = str;
        this.f10211d = date;
        this.f10212e = str2;
        this.f10213f = jSONArray;
        this.f10214g = uri;
        this.f10215h = map;
        this.f10216i = AbstractC8202g.m35228a(new Function0() { // from class: X7.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2848d.m11134i(this.f10204a);
            }
        });
        this.f10217j = AbstractC8202g.m35228a(new Function0() { // from class: X7.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2848d.m11133g(this.f10205a);
            }
        });
    }
}
