package p492o3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p415i1.C6797P;
import p430j3.C7754a;

/* JADX INFO: renamed from: o3.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8401B {

    /* JADX INFO: renamed from: d */
    public static final a f31823d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final ScheduledExecutorService f31824e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: a */
    private final String f31825a;

    /* JADX INFO: renamed from: b */
    private final C6797P f31826b;

    /* JADX INFO: renamed from: c */
    private String f31827c;

    /* JADX INFO: renamed from: o3.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Bundle m36289b(String str) {
            Bundle bundle = new Bundle();
            bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
            bundle.putString("0_auth_logger_id", str);
            bundle.putString("3_method", "");
            bundle.putString("2_result", "");
            bundle.putString("5_error_message", "");
            bundle.putString("4_error_code", "");
            bundle.putString("6_extras", "");
            return bundle;
        }

        private a() {
        }
    }

    public C8401B(Context context, String applicationId) {
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.f31825a = applicationId;
        this.f31826b = new C6797P(context, applicationId);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f31827c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m36277c(String str, Bundle bundle) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6124U.m26105l0("LoginLogger", "Event: " + str + " | auth_logger_id=" + bundle.getString("0_auth_logger_id") + " | result=" + bundle.getString("2_result") + " | method=" + bundle.getString("3_method") + " | extras=" + bundle.getString("6_extras"));
            this.f31826b.m29723g(str, bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m36278h(String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            final Bundle bundleM36289b = f31823d.m36289b(str);
            f31824e.schedule(new Runnable() { // from class: o3.A
                @Override // java.lang.Runnable
                public final void run() {
                    C8401B.m36279i(this.f31821a, bundleM36289b);
                }
            }, 5L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m36279i(C8401B this$0, Bundle bundle) {
        if (C7754a.m33777c(C8401B.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(bundle, "$bundle");
            this$0.m36277c("fb_mobile_login_heartbeat", bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8401B.class);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m36280l(C8401B c8401b, String str, String str2, String str3, int i10, Object obj) {
        if (C7754a.m33777c(C8401B.class)) {
            return;
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        try {
            c8401b.m36287k(str, str2, str3);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8401B.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m36281b() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f31825a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m36282d(String str, String str2, String str3, String str4, String str5, Map map, String str6) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Bundle bundleM36289b = f31823d.m36289b(str);
            if (str3 != null) {
                bundleM36289b.putString("2_result", str3);
            }
            if (str4 != null) {
                bundleM36289b.putString("5_error_message", str4);
            }
            if (str5 != null) {
                bundleM36289b.putString("4_error_code", str5);
            }
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                bundleM36289b.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            bundleM36289b.putString("3_method", str2);
            m36277c(str6, bundleM36289b);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m36283e(String str, String str2, String str3) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Bundle bundleM36289b = f31823d.m36289b(str);
            bundleM36289b.putString("3_method", str2);
            m36277c(str3, bundleM36289b);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m36284f(String str, String str2, String str3) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Bundle bundleM36289b = f31823d.m36289b(str);
            bundleM36289b.putString("3_method", str2);
            m36277c(str3, bundleM36289b);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m36285g(String str, Map loggingExtras, C8442v.f.a aVar, Map map, Exception exc, String str2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(loggingExtras, "loggingExtras");
            Bundle bundleM36289b = f31823d.m36289b(str);
            if (aVar != null) {
                bundleM36289b.putString("2_result", aVar.m36576b());
            }
            if ((exc != null ? exc.getMessage() : null) != null) {
                bundleM36289b.putString("5_error_message", exc.getMessage());
            }
            JSONObject jSONObject = loggingExtras.isEmpty() ? null : new JSONObject(loggingExtras);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String str4 = (String) entry.getValue();
                        if (str3 != null) {
                            jSONObject.put(str3, str4);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleM36289b.putString("6_extras", jSONObject.toString());
            }
            m36277c(str2, bundleM36289b);
            if (aVar == C8442v.f.a.SUCCESS) {
                m36278h(str);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m36286j(C8442v.e pendingLoginRequest, String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(pendingLoginRequest, "pendingLoginRequest");
            Bundle bundleM36289b = f31823d.m36289b(pendingLoginRequest.m36549c());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("login_behavior", pendingLoginRequest.m36559m().toString());
                jSONObject.put("request_code", C8442v.f32065s.m36539b());
                jSONObject.put("permissions", TextUtils.join(",", pendingLoginRequest.m36563q()));
                jSONObject.put("default_audience", pendingLoginRequest.m36554h().toString());
                jSONObject.put("isReauthorize", pendingLoginRequest.m36569w());
                String str2 = this.f31827c;
                if (str2 != null) {
                    jSONObject.put("facebookVersion", str2);
                }
                if (pendingLoginRequest.m36560n() != null) {
                    jSONObject.put("target_app", pendingLoginRequest.m36560n().toString());
                }
                bundleM36289b.putString("6_extras", jSONObject.toString());
            } catch (JSONException unused) {
            }
            m36277c(str, bundleM36289b);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m36287k(String str, String str2, String str3) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Bundle bundleM36289b = f31823d.m36289b("");
            bundleM36289b.putString("2_result", C8442v.f.a.ERROR.m36576b());
            bundleM36289b.putString("5_error_message", str2);
            bundleM36289b.putString("3_method", str3);
            m36277c(str, bundleM36289b);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
