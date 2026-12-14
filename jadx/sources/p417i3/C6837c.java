package p417i3;

import android.util.Log;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p393g3.C6653b;
import p393g3.C6654c;
import p393g3.C6662k;

/* JADX INFO: renamed from: i3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6837c implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b */
    public static final a f27092b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final String f27093c = C6837c.class.getCanonicalName();

    /* JADX INFO: renamed from: d */
    private static C6837c f27094d;

    /* JADX INFO: renamed from: a */
    private final Thread.UncaughtExceptionHandler f27095a;

    /* JADX INFO: renamed from: i3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        private final void m29910d() {
            if (C6124U.m26085b0()) {
                return;
            }
            File[] fileArrM29186p = C6662k.m29186p();
            ArrayList arrayList = new ArrayList(fileArrM29186p.length);
            for (File file : fileArrM29186p) {
                arrayList.add(C6654c.a.m29159d(file));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((C6654c) obj).m29154f()) {
                    arrayList2.add(obj);
                }
            }
            final List listK0 = CollectionsKt.m34253K0(arrayList2, new Comparator() { // from class: i3.a
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return C6837c.a.m29911e((C6654c) obj2, (C6654c) obj3);
                }
            });
            JSONArray jSONArray = new JSONArray();
            Iterator it = AbstractC8056f.m34721p(0, Math.min(listK0.size(), 5)).iterator();
            while (it.hasNext()) {
                jSONArray.put(listK0.get(((AbstractC7941I) it).nextInt()));
            }
            C6662k.m29189s("crash_reports", jSONArray, new C4326Q.b() { // from class: i3.b
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C6837c.a.m29912f(listK0, c4331w);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final int m29911e(C6654c c6654c, C6654c o10) {
            Intrinsics.checkNotNullExpressionValue(o10, "o2");
            return c6654c.m29153b(o10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final void m29912f(List validReports, C4331W response) {
            JSONObject jSONObjectM19160d;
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
        }

        /* JADX INFO: renamed from: c */
        public final synchronized void m29913c() {
            try {
                if (C4322M.m19018q()) {
                    m29910d();
                }
                if (C6837c.f27094d != null) {
                    Log.w(C6837c.f27093c, "Already enabled!");
                } else {
                    C6837c.f27094d = new C6837c(Thread.getDefaultUncaughtExceptionHandler(), null);
                    Thread.setDefaultUncaughtExceptionHandler(C6837c.f27094d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ C6837c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, DefaultConstructorMarker defaultConstructorMarker) {
        this(uncaughtExceptionHandler);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t10, Throwable e10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (C6662k.m29180j(e10)) {
            C6653b.m29145c(e10);
            C6654c.a.m29157b(e10, C6654c.c.CrashReport).m29155g();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f27095a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t10, e10);
        }
    }

    private C6837c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f27095a = uncaughtExceptionHandler;
    }
}
