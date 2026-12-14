package p404h3;

import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p393g3.C6654c;
import p393g3.C6662k;
import p430j3.C7754a;

/* JADX INFO: renamed from: h3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6709e {

    /* JADX INFO: renamed from: a */
    public static final C6709e f26544a = new C6709e();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f26545b = new AtomicBoolean(false);

    private C6709e() {
    }

    /* JADX INFO: renamed from: c */
    public static final synchronized void m29461c() {
        if (C7754a.m33777c(C6709e.class)) {
            return;
        }
        try {
            if (f26545b.getAndSet(true)) {
                return;
            }
            if (C4322M.m19018q()) {
                m29462d();
            }
            C6706b.m29458d();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6709e.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m29462d() {
        if (C7754a.m33777c(C6709e.class)) {
            return;
        }
        try {
            if (C6124U.m26085b0()) {
                return;
            }
            File[] fileArrM29182l = C6662k.m29182l();
            ArrayList arrayList = new ArrayList(fileArrM29182l.length);
            for (File file : fileArrM29182l) {
                arrayList.add(C6654c.a.m29159d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((C6654c) obj).m29154f()) {
                    arrayList2.add(obj);
                }
            }
            final List listK0 = CollectionsKt.m34253K0(arrayList2, new Comparator() { // from class: h3.c
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return C6709e.m29463e((C6654c) obj2, (C6654c) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = AbstractC8056f.m34721p(0, Math.min(listK0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listK0.get(((AbstractC7941I) it).nextInt()));
            }
            C6662k.m29189s("anr_reports", jSONArray, new C4326Q.b() { // from class: h3.d
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C6709e.m29464f(listK0, c4331w);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C6709e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m29463e(C6654c c6654c, C6654c o10) {
        if (C7754a.m33777c(C6709e.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullExpressionValue(o10, "o2");
            return c6654c.m29153b(o10);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6709e.class);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m29464f(List validReports, C4331W response) {
        JSONObject jSONObjectM19160d;
        if (C7754a.m33777c(C6709e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(validReports, "$validReports");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                if (response.m19158b() == null && (jSONObjectM19160d = response.m19160d()) != null && jSONObjectM19160d.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                    Iterator it = validReports.iterator();
                    while (it.hasNext()) {
                        ((C6654c) it.next()).m29152a();
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C6709e.class);
        }
    }
}
