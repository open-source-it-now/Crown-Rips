package p616y1;

import android.app.Activity;
import com.facebook.C4322M;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6153w;
import p430j3.C7754a;
import p566u1.C9104g;
import p578v1.C9208f;

/* JADX INFO: renamed from: y1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9381e {

    /* JADX INFO: renamed from: a */
    public static final C9381e f35210a = new C9381e();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f35211b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private static final Set f35212c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    private static final Set f35213d = new LinkedHashSet();

    private C9381e() {
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized void m39980b() {
        if (C7754a.m33777c(C9381e.class)) {
            return;
        }
        try {
            C4322M.m19022u().execute(new Runnable() { // from class: y1.d
                @Override // java.lang.Runnable
                public final void run() {
                    C9381e.m39981c();
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C9381e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m39981c() {
        if (C7754a.m33777c(C9381e.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f35211b;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            f35210a.m39982d();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9381e.class);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m39982d() {
        String strM26361y;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6153w c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false);
            if (c6153wM25914v != null && (strM26361y = c6153wM25914v.m26361y()) != null) {
                m39986g(strM26361y);
                if (f35212c.isEmpty() && f35213d.isEmpty()) {
                    return;
                }
                File fileM39536l = C9208f.m39536l(C9208f.a.MTML_APP_EVENT_PREDICTION);
                if (fileM39536l == null) {
                    return;
                }
                C9377a.m39959d(fileM39536l);
                Activity activityM39142m = C9104g.m39142m();
                if (activityM39142m != null) {
                    m39985h(activityM39142m);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m39983e(String event) {
        if (C7754a.m33777c(C9381e.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            return f35213d.contains(event);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9381e.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m39984f(String event) {
        if (C7754a.m33777c(C9381e.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            return f35212c.contains(event);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9381e.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m39985h(Activity activity) {
        if (C7754a.m33777c(C9381e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (!f35211b.get() || !C9377a.m39961f() || (f35212c.isEmpty() && f35213d.isEmpty())) {
                    ViewTreeObserverOnGlobalLayoutListenerC9383g.f35215d.m39996b(activity);
                    return;
                }
                ViewTreeObserverOnGlobalLayoutListenerC9383g.f35215d.m39995a(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C9381e.class);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39986g(String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    Set set = f35212c;
                    String string = jSONArray.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    set.add(string);
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    Set set2 = f35213d;
                    String string2 = jSONArray2.getString(i11);
                    Intrinsics.checkNotNullExpressionValue(string2, "jsonArray.getString(i)");
                    set2.add(string2);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
