package p393g3;

import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4330V;
import com.facebook.C4331W;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p366e3.C6149s;

/* JADX INFO: renamed from: g3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6653b {

    /* JADX INFO: renamed from: a */
    public static final C6653b f25977a = new C6653b();

    /* JADX INFO: renamed from: b */
    private static boolean f25978b;

    private C6653b() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m29144b() {
        f25978b = true;
        if (C4322M.m19018q()) {
            f25977a.m29148e();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29145c(Throwable th) {
        if (!f25978b || m29146d() || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "e.stackTrace");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "it.className");
            C6149s.b bVarM26310d = C6149s.m26310d(className);
            if (bVarM26310d != C6149s.b.Unknown) {
                C6149s.m26309c(bVarM26310d);
                hashSet.add(bVarM26310d.toString());
            }
        }
        if (!C4322M.m19018q() || hashSet.isEmpty()) {
            return;
        }
        C6654c.a.m29158c(new JSONArray((Collection) hashSet)).m29155g();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m29146d() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m29147f(C6654c instrumentData, C4331W response) {
        JSONObject jSONObjectM19160d;
        Intrinsics.checkNotNullParameter(instrumentData, "$instrumentData");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (response.m19158b() == null && (jSONObjectM19160d = response.m19160d()) != null && jSONObjectM19160d.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                instrumentData.m29152a();
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29148e() {
        if (C6124U.m26085b0()) {
            return;
        }
        File[] fileArrM29184n = C6662k.m29184n();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrM29184n) {
            final C6654c c6654cM29159d = C6654c.a.m29159d(file);
            if (c6654cM29159d.m29154f()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crash_shield", c6654cM29159d.toString());
                    C4326Q.c cVar = C4326Q.f17270n;
                    C8014J c8014j = C8014J.f30729a;
                    String str = String.format("%s/instruments", Arrays.copyOf(new Object[]{C4322M.m19015n()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    arrayList.add(cVar.m19097A(null, str, jSONObject, new C4326Q.b() { // from class: g3.a
                        @Override // com.facebook.C4326Q.b
                        /* JADX INFO: renamed from: a */
                        public final void mo19030a(C4331W c4331w) {
                            C6653b.m29147f(c6654cM29159d, c4331w);
                        }
                    }));
                } catch (JSONException unused) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new C4330V(arrayList).m19143i();
    }
}
