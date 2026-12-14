package p284X7;

import android.util.Log;
import expo.modules.updates.C6360d;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.sequences.AbstractC8092j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p104I7.C0966d;
import p104I7.C0977o;
import p188P7.AbstractC1921c;

/* JADX INFO: renamed from: X7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2855k {

    /* JADX INFO: renamed from: a */
    public static final C2855k f10241a = new C2855k();

    /* JADX INFO: renamed from: b */
    private static final String f10242b = C2855k.class.getSimpleName();

    private C2855k() {
    }

    /* JADX INFO: renamed from: b */
    private final Map m11154b(JSONObject jSONObject) throws JSONException {
        String string;
        Map mapC = AbstractC7944L.m34327c();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        for (String str : AbstractC8092j.m34774g(itKeys)) {
            Intrinsics.m34619d(str);
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(String.class);
            if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                string = jSONObject.getString(str);
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
                string = (String) Double.valueOf(jSONObject.getDouble(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
                string = (String) Integer.valueOf(jSONObject.getInt(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
                string = (String) Long.valueOf(jSONObject.getLong(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                string = (String) Boolean.valueOf(jSONObject.getBoolean(str));
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                Object jSONArray = jSONObject.getJSONArray(str);
                if (jSONArray == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONArray;
            } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                Object jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) jSONObject2;
            } else {
                Object obj = jSONObject.get(str);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                string = (String) obj;
            }
            mapC.put(str, string);
        }
        return AbstractC7944L.m34326b(mapC);
    }

    /* JADX INFO: renamed from: e */
    private final JSONObject m11155e(AbstractC1921c.a aVar, UpdatesDatabase updatesDatabase, C6360d c6360d) {
        try {
            AbstractC1921c abstractC1921cMo27200P = updatesDatabase.mo27200P();
            Intrinsics.m34619d(abstractC1921cMo27200P);
            String strM7444f = abstractC1921cMo27200P.m7444f(aVar, c6360d.m27163s());
            if (strM7444f != null) {
                return new JSONObject(strM7444f);
            }
            return null;
        } catch (Exception e10) {
            Log.e(f10242b, "Error retrieving " + aVar + " from database", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final JSONObject m11156g(UpdatesDatabase database, C6360d configuration) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return f10241a.m11155e(AbstractC1921c.a.MANIFEST_SERVER_DEFINED_HEADERS, database, configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final String m11157j(String str, String str2, String str3) {
        Map linkedHashMap;
        Map mapM11154b;
        JSONObject jSONObject = str3 != null ? new JSONObject(str3) : null;
        if (jSONObject == null || (mapM11154b = f10241a.m11154b(jSONObject)) == null || (linkedHashMap = AbstractC7944L.m34346v(mapM11154b)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (str != null) {
            linkedHashMap.put(str2, str);
        } else {
            linkedHashMap.remove(str2);
        }
        Map mapT = AbstractC7944L.m34344t(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7944L.m34329e(mapT.size()));
        for (Map.Entry entry : mapT.entrySet()) {
            linkedHashMap2.put(entry.getKey(), C0977o.m3669f((String) entry.getValue()));
        }
        C0966d.m3608f(linkedHashMap2).m3610e();
        String string = new JSONObject(mapT).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public final void m11158c(UpdatesDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        AbstractC1921c abstractC1921cMo27200P = database.mo27200P();
        Intrinsics.m34619d(abstractC1921cMo27200P);
        abstractC1921cMo27200P.mo7440b(CollectionsKt.m34530p(AbstractC1921c.a.EXTRA_PARAMS, AbstractC1921c.a.MANIFEST_SERVER_DEFINED_HEADERS, AbstractC1921c.a.MANIFEST_FILTERS));
    }

    /* JADX INFO: renamed from: d */
    public final Map m11159d(UpdatesDatabase database, C6360d configuration) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        JSONObject jSONObjectM11155e = m11155e(AbstractC1921c.a.EXTRA_PARAMS, database, configuration);
        if (jSONObjectM11155e != null) {
            return m11154b(jSONObjectM11155e);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m11160f(UpdatesDatabase database, C6360d configuration) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return m11155e(AbstractC1921c.a.MANIFEST_FILTERS, database, configuration);
    }

    /* JADX INFO: renamed from: h */
    public final void m11161h(C2858n responseHeaderData, UpdatesDatabase database, C6360d configuration) {
        Intrinsics.checkNotNullParameter(responseHeaderData, "responseHeaderData");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (responseHeaderData.m11170f() != null) {
            linkedHashMap.put(AbstractC1921c.a.MANIFEST_SERVER_DEFINED_HEADERS, String.valueOf(responseHeaderData.m11170f()));
        }
        if (responseHeaderData.m11168d() != null) {
            linkedHashMap.put(AbstractC1921c.a.MANIFEST_FILTERS, String.valueOf(responseHeaderData.m11168d()));
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        AbstractC1921c abstractC1921cMo27200P = database.mo27200P();
        Intrinsics.m34619d(abstractC1921cMo27200P);
        abstractC1921cMo27200P.mo7446h(linkedHashMap, configuration.m27163s());
    }

    /* JADX INFO: renamed from: i */
    public final void m11162i(UpdatesDatabase database, C6360d configuration, final String key, final String str) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(key, "key");
        AbstractC1921c abstractC1921cMo27200P = database.mo27200P();
        Intrinsics.m34619d(abstractC1921cMo27200P);
        abstractC1921cMo27200P.mo7447i(AbstractC1921c.a.EXTRA_PARAMS, configuration.m27163s(), new Function1() { // from class: X7.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C2855k.m11157j(str, key, (String) obj);
            }
        });
    }
}
