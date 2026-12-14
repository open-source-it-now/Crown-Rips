package p455l1;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6132b;
import p366e3.C6153w;
import p430j3.C7754a;
import p566u1.C9105h;

/* JADX INFO: renamed from: l1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8148e {

    /* JADX INFO: renamed from: c */
    private static SensorManager f30994c;

    /* JADX INFO: renamed from: d */
    private static C8155l f30995d;

    /* JADX INFO: renamed from: e */
    private static String f30996e;

    /* JADX INFO: renamed from: h */
    private static volatile boolean f30999h;

    /* JADX INFO: renamed from: a */
    public static final C8148e f30992a = new C8148e();

    /* JADX INFO: renamed from: b */
    private static final C8156m f30993b = new C8156m();

    /* JADX INFO: renamed from: f */
    private static final AtomicBoolean f30997f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g */
    private static final AtomicBoolean f30998g = new AtomicBoolean(false);

    private C8148e() {
    }

    /* JADX INFO: renamed from: c */
    private final void m35099c(final String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (f30999h) {
                return;
            }
            f30999h = true;
            C4322M.m19022u().execute(new Runnable() { // from class: l1.d
                @Override // java.lang.Runnable
                public final void run() {
                    C8148e.m35100d(str);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m35100d(String str) {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            C6132b c6132bM26229e = C6132b.f23234f.m26229e(C4322M.m19014m());
            JSONArray jSONArray = new JSONArray();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            jSONArray.put(str2);
            if ((c6132bM26229e != null ? c6132bM26229e.m26219h() : null) != null) {
                jSONArray.put(c6132bM26229e.m26219h());
            } else {
                jSONArray.put("");
            }
            jSONArray.put("0");
            jSONArray.put(C9105h.m39160e() ? "1" : "0");
            Locale localeM26048B = C6124U.m26048B();
            jSONArray.put(localeM26048B.getLanguage() + '_' + localeM26048B.getCountry());
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", m35103g());
            bundle.putString("extinfo", string);
            C4326Q.c cVar = C4326Q.f17270n;
            C8014J c8014j = C8014J.f30729a;
            boolean z10 = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
            JSONObject jSONObjectM19159c = cVar.m19098B(null, str3, bundle, null).m19059k().m19159c();
            AtomicBoolean atomicBoolean = f30998g;
            if (jSONObjectM19159c == null || !jSONObjectM19159c.optBoolean("is_app_indexing_enabled", false)) {
                z10 = false;
            }
            atomicBoolean.set(z10);
            if (atomicBoolean.get()) {
                C8155l c8155l = f30995d;
                if (c8155l != null) {
                    c8155l.m35146h();
                }
            } else {
                f30996e = null;
            }
            f30999h = false;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m35101e() {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            f30997f.set(false);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m35102f() {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            f30997f.set(true);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final String m35103g() {
        if (C7754a.m33777c(C8148e.class)) {
            return null;
        }
        try {
            if (f30996e == null) {
                f30996e = UUID.randomUUID().toString();
            }
            String str = f30996e;
            Intrinsics.m34620e(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m35104h() {
        if (C7754a.m33777c(C8148e.class)) {
            return false;
        }
        try {
            return f30998g.get();
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private final boolean m35105i() {
        C7754a.m33777c(this);
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static final void m35106j(Activity activity) {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C8150g.f31001f.m35121a().m35119f(activity);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m35107k(Activity activity) {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (f30997f.get()) {
                C8150g.f31001f.m35121a().m35120h(activity);
                C8155l c8155l = f30995d;
                if (c8155l != null) {
                    c8155l.m35147l();
                }
                SensorManager sensorManager = f30994c;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(f30993b);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m35108l(Activity activity) {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (f30997f.get()) {
                C8150g.f31001f.m35121a().m35118e(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strM19015n = C4322M.m19015n();
                final C6153w c6153wM25899f = C6105A.m25899f(strM19015n);
                if ((c6153wM25899f != null && c6153wM25899f.m26340d()) || f30992a.m35105i()) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager == null) {
                        return;
                    }
                    f30994c = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                    C8155l c8155l = new C8155l(activity);
                    f30995d = c8155l;
                    C8156m c8156m = f30993b;
                    c8156m.m35152a(new C8156m.b() { // from class: l1.c
                        @Override // p455l1.C8156m.b
                        /* JADX INFO: renamed from: a */
                        public final void mo35096a() {
                            C8148e.m35109m(c6153wM25899f, strM19015n);
                        }
                    });
                    sensorManager.registerListener(c8156m, defaultSensor, 2);
                    if (c6153wM25899f != null && c6153wM25899f.m26340d()) {
                        c8155l.m35146h();
                    }
                }
                C8148e c8148e = f30992a;
                if (!c8148e.m35105i() || f30998g.get()) {
                    return;
                }
                c8148e.m35099c(strM19015n);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m35109m(C6153w c6153w, String appId) {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(appId, "$appId");
            boolean z10 = c6153w != null && c6153w.m26340d();
            boolean zM19021t = C4322M.m19021t();
            if (z10 && zM19021t) {
                f30992a.m35099c(appId);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m35110n(boolean z10) {
        if (C7754a.m33777c(C8148e.class)) {
            return;
        }
        try {
            f30998g.set(z10);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8148e.class);
        }
    }
}
