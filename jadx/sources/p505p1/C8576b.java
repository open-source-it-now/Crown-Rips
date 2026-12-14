package p505p1;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.p325os.OutcomeReceiver;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3776e;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC3777f;
import com.facebook.C4322M;
import java.net.URLEncoder;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p096I.AbstractC0907l;
import p415i1.C6810e;
import p430j3.C7754a;
import p490o1.C8396a;

/* JADX INFO: renamed from: p1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8576b {

    /* JADX INFO: renamed from: a */
    public static final C8576b f32370a = new C8576b();

    /* JADX INFO: renamed from: b */
    private static final String f32371b;

    /* JADX INFO: renamed from: c */
    private static boolean f32372c;

    /* JADX INFO: renamed from: d */
    private static C8396a f32373d;

    /* JADX INFO: renamed from: e */
    private static String f32374e;

    /* JADX INFO: renamed from: p1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f32375a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(JSONObject jSONObject) {
            super(1);
            this.f32375a = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            Object objOpt = this.f32375a.opt(str);
            if (objOpt == null) {
                return null;
            }
            try {
                return URLEncoder.encode(str, "UTF-8") + '=' + URLEncoder.encode(objOpt.toString(), "UTF-8");
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: p1.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements OutcomeReceiver {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Log.d(C8576b.m37077c(), "OUTCOME_RECEIVER_TRIGGER_FAILURE");
            C8396a c8396aM37076b = C8576b.m37076b();
            if (c8396aM37076b == null) {
                Intrinsics.m34635t("gpsDebugLogger");
                c8396aM37076b = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_ara_failed_reason", error.toString());
            Unit unit = Unit.f30640a;
            c8396aM37076b.m36270b("gps_ara_failed", bundle);
        }

        public void onResult(Object result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Log.d(C8576b.m37077c(), "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
            C8396a c8396aM37076b = C8576b.m37076b();
            if (c8396aM37076b == null) {
                Intrinsics.m34635t("gpsDebugLogger");
                c8396aM37076b = null;
            }
            c8396aM37076b.m36270b("gps_ara_succeed", null);
        }
    }

    static {
        String string = C8576b.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "GpsAraTriggersManager::class.java.toString()");
        f32371b = string;
    }

    private C8576b() {
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C8396a m37076b() {
        if (C7754a.m33777c(C8576b.class)) {
            return null;
        }
        try {
            return f32373d;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8576b.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ String m37077c() {
        if (C7754a.m33777c(C8576b.class)) {
            return null;
        }
        try {
            return f32371b;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8576b.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final boolean m37078d() {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            if (!f32372c || Build.VERSION.SDK_INT < 33) {
                return false;
            }
            C8396a c8396a = null;
            try {
                Class.forName("android.adservices.measurement.MeasurementManager");
                Class.forName("android.os.OutcomeReceiver");
                return true;
            } catch (Error e10) {
                Log.i(f32371b, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                C8396a c8396a2 = f32373d;
                if (c8396a2 == null) {
                    Intrinsics.m34635t("gpsDebugLogger");
                } else {
                    c8396a = c8396a2;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_ara_failed_reason", e10.toString());
                Unit unit = Unit.f30640a;
                c8396a.m36270b("gps_ara_failed", bundle);
                return false;
            } catch (Exception e11) {
                Log.i(f32371b, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                C8396a c8396a3 = f32373d;
                if (c8396a3 == null) {
                    Intrinsics.m34635t("gpsDebugLogger");
                } else {
                    c8396a = c8396a3;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_ara_failed_reason", e11.toString());
                Unit unit2 = Unit.f30640a;
                c8396a.m36270b("gps_ara_failed", bundle2);
                return false;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m37079e() {
        if (C7754a.m33777c(C8576b.class)) {
            return;
        }
        try {
            f32372c = true;
            f32373d = new C8396a(C4322M.m19014m());
            f32374e = "https://www." + C4322M.m19023v() + "/privacy_sandbox/mobile/register/trigger";
        } catch (Throwable th) {
            C7754a.m33776b(th, C8576b.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX INFO: renamed from: f */
    private final String m37080f(C6810e c6810e) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            JSONObject jSONObjectM29784c = c6810e.m29784c();
            if (jSONObjectM29784c != null && jSONObjectM29784c.length() != 0) {
                Iterator<String> itKeys = jSONObjectM29784c.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "params.keys()");
                this = AbstractC8092j.m34793G(AbstractC8092j.m34796J(AbstractC8092j.m34774g(itKeys), new a(jSONObjectM29784c)), "&", null, null, 0, null, null, 62, null);
                return this;
            }
            return "";
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m37081g(C6810e c6810e) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            String eventName = c6810e.m29784c().getString("_eventName");
            if (!Intrinsics.m34617b(eventName, "_removed_")) {
                Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
                if (!StringsKt.m34864Q(eventName, "gps", false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m37082j(String applicationId, C6810e event) {
        if (C7754a.m33777c(C8576b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
            Intrinsics.checkNotNullParameter(event, "$event");
            f32370a.m37083h(applicationId, event);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8576b.class);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m37083h(String applicationId, C6810e event) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(event, "event");
            if (m37081g(event) && m37078d()) {
                Context contextM19014m = C4322M.m19014m();
                C8396a c8396a = null;
                try {
                    MeasurementManager measurementManagerM16369a = AbstractC3777f.m16369a(contextM19014m.getSystemService(AbstractC3776e.m16368a()));
                    if (measurementManagerM16369a == null) {
                        measurementManagerM16369a = MeasurementManager.get(contextM19014m.getApplicationContext());
                    }
                    if (measurementManagerM16369a == null) {
                        Log.w(f32371b, "FAILURE_GET_MEASUREMENT_MANAGER");
                        C8396a c8396a2 = f32373d;
                        if (c8396a2 == null) {
                            Intrinsics.m34635t("gpsDebugLogger");
                            c8396a2 = null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                        Unit unit = Unit.f30640a;
                        c8396a2.m36270b("gps_ara_failed", bundle);
                        return;
                    }
                    String strM37080f = m37080f(event);
                    StringBuilder sb2 = new StringBuilder();
                    String str = f32374e;
                    if (str == null) {
                        Intrinsics.m34635t("serverUri");
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append('?');
                    sb2.append("app_id");
                    sb2.append('=');
                    sb2.append(applicationId);
                    sb2.append('&');
                    sb2.append(strM37080f);
                    Uri uri = Uri.parse(sb2.toString());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(\"$serverUri?$appId…=$applicationId&$params\")");
                    measurementManagerM16369a.registerTrigger(uri, C4322M.m19022u(), AbstractC0907l.m3460a(new b()));
                } catch (Error e10) {
                    Log.w(f32371b, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                    C8396a c8396a3 = f32373d;
                    if (c8396a3 == null) {
                        Intrinsics.m34635t("gpsDebugLogger");
                    } else {
                        c8396a = c8396a3;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("gps_ara_failed_reason", e10.toString());
                    Unit unit2 = Unit.f30640a;
                    c8396a.m36270b("gps_ara_failed", bundle2);
                } catch (Exception e11) {
                    Log.w(f32371b, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                    C8396a c8396a4 = f32373d;
                    if (c8396a4 == null) {
                        Intrinsics.m34635t("gpsDebugLogger");
                    } else {
                        c8396a = c8396a4;
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("gps_ara_failed_reason", e11.toString());
                    Unit unit3 = Unit.f30640a;
                    c8396a.m36270b("gps_ara_failed", bundle3);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m37084i(final String applicationId, final C6810e event) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(event, "event");
            C4322M.m19022u().execute(new Runnable() { // from class: p1.a
                @Override // java.lang.Runnable
                public final void run() {
                    C8576b.m37082j(applicationId, event);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
