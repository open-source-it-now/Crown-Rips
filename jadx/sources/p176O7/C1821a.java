package p176O7;

import expo.modules.updates.C6360d;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p188P7.AbstractC1921c;
import p284X7.C2855k;
import p462l8.AbstractC8213r;
import p635z7.AbstractC9501c;

/* JADX INFO: renamed from: O7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1821a {

    /* JADX INFO: renamed from: a */
    public static final C1821a f6506a = new C1821a();

    /* JADX INFO: renamed from: b */
    private static final Map f6507b = AbstractC7944L.m34330f(AbstractC8213r.m35247a("hasEmbeddedUpdate", Boolean.TRUE));

    private C1821a() {
    }

    /* JADX INFO: renamed from: d */
    private final JSONObject m7065d(C6360d c6360d) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : c6360d.m27160p().entrySet()) {
            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("updateUrl", c6360d.m27164t().toString());
        jSONObject2.put("requestHeaders", jSONObject);
        jSONObject2.put("hasEmbeddedUpdate", c6360d.m27154j());
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public final void m7066a(UpdatesDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        database.mo27201Q().mo7454b(database.mo27201Q().mo7461i());
    }

    /* JADX INFO: renamed from: b */
    public final void m7067b(UpdatesDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        C2855k.f10241a.m11158c(database);
    }

    /* JADX INFO: renamed from: c */
    public final void m7068c(C6360d updatesConfiguration, UpdatesDatabase database) throws JSONException {
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(database, "database");
        JSONObject jSONObjectM7069e = m7069e(database, updatesConfiguration.m27163s());
        if (jSONObjectM7069e == null) {
            m7071g(database, updatesConfiguration);
        } else {
            if (m7070f(updatesConfiguration, jSONObjectM7069e)) {
                return;
            }
            m7066a(database);
            m7067b(database);
            m7071g(database, updatesConfiguration);
        }
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m7069e(UpdatesDatabase database, String scopeKey) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        AbstractC1921c abstractC1921cMo27200P = database.mo27200P();
        String strM7444f = abstractC1921cMo27200P != null ? abstractC1921cMo27200P.m7444f(AbstractC1921c.a.STATIC_BUILD_DATA, scopeKey) : null;
        if (strM7444f == null) {
            return null;
        }
        return new JSONObject(strM7444f);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7070f(C6360d updatesConfiguration, JSONObject databaseBuildData) {
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        Intrinsics.checkNotNullParameter(databaseBuildData, "databaseBuildData");
        Map map = f6507b;
        return Intrinsics.m34617b(AbstractC7944L.m34339o(map, AbstractC9501c.m40362a(m7065d(updatesConfiguration))), AbstractC7944L.m34339o(map, AbstractC9501c.m40362a(databaseBuildData)));
    }

    /* JADX INFO: renamed from: g */
    public final void m7071g(UpdatesDatabase database, C6360d updatesConfiguration) throws JSONException {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(updatesConfiguration, "updatesConfiguration");
        JSONObject jSONObjectM7065d = m7065d(updatesConfiguration);
        AbstractC1921c abstractC1921cMo27200P = database.mo27200P();
        if (abstractC1921cMo27200P != null) {
            AbstractC1921c.a aVar = AbstractC1921c.a.STATIC_BUILD_DATA;
            String string = jSONObjectM7065d.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            abstractC1921cMo27200P.mo7445g(aVar, string, updatesConfiguration.m27163s());
        }
    }
}
