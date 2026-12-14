package p590w1;

import android.os.Bundle;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import p366e3.C6105A;
import p366e3.C6153w;
import p415i1.C6810e;
import p430j3.C7754a;
import p478n1.C8320a;

/* JADX INFO: renamed from: w1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9289d {

    /* JADX INFO: renamed from: a */
    public static final C9289d f34870a = new C9289d();

    /* JADX INFO: renamed from: b */
    private static final String f34871b = C9290e.class.getSimpleName();

    private C9289d() {
    }

    /* JADX INFO: renamed from: a */
    public static final Bundle m39790a(C9290e.a eventType, String applicationId, List appEvents) {
        if (C7754a.m33777c(C9289d.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString("event", eventType.toString());
            bundle.putString("app_id", applicationId);
            if (C9290e.a.CUSTOM_APP_EVENTS != eventType) {
                return bundle;
            }
            JSONArray jSONArrayM39791b = f34870a.m39791b(appEvents, applicationId);
            if (jSONArrayM39791b.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", jSONArrayM39791b.toString());
            return bundle;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9289d.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private final JSONArray m39791b(List list, String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            List<C6810e> listW0 = CollectionsKt.m34268W0(list);
            C8320a.m35825d(listW0);
            boolean zM39792c = m39792c(str);
            for (C6810e c6810e : listW0) {
                if (!c6810e.m29788h() || (c6810e.m29788h() && zM39792c)) {
                    jSONArray.put(c6810e.m29785e());
                }
            }
            return jSONArray;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m39792c(String str) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(str, false);
            if (c6153wM25914v != null) {
                return c6153wM25914v.m26336B();
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
