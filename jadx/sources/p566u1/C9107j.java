package p566u1;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C4322M;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p430j3.C7754a;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: u1.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9107j {

    /* JADX INFO: renamed from: b */
    public static final a f34242b = new a(null);

    /* JADX INFO: renamed from: c */
    private static volatile C9107j f34243c;

    /* JADX INFO: renamed from: a */
    private final Lazy f34244a;

    /* JADX INFO: renamed from: u1.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C9107j m39174a() {
            C9107j c9107jM39164a = C9107j.m39164a();
            if (c9107jM39164a != null) {
                return c9107jM39164a;
            }
            synchronized (this) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (!C4322M.m18979J()) {
                    return null;
                }
                C9107j c9107jM39164a2 = C9107j.m39164a();
                if (c9107jM39164a2 == null) {
                    c9107jM39164a2 = new C9107j(defaultConstructorMarker);
                    C9107j.m39165b(c9107jM39164a2);
                }
                return c9107jM39164a2;
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: u1.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f34245a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            return C4322M.m19014m().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
        }
    }

    /* JADX INFO: renamed from: u1.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Application.ActivityLifecycleCallbacks {
        c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C9107j c9107jM39174a = C9107j.f34242b.m39174a();
            if (c9107jM39174a != null) {
                c9107jM39174a.m39170g(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            C9107j c9107jM39174a = C9107j.f34242b.m39174a();
            if (c9107jM39174a != null) {
                c9107jM39174a.m39170g(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    }

    public /* synthetic */ C9107j(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C9107j m39164a() {
        if (C7754a.m33777c(C9107j.class)) {
            return null;
        }
        try {
            return f34243c;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9107j.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m39165b(C9107j c9107j) {
        if (C7754a.m33777c(C9107j.class)) {
            return;
        }
        try {
            f34243c = c9107j;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9107j.class);
        }
    }

    /* JADX INFO: renamed from: f */
    private final SharedPreferences m39166f() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Object value = this.f34244a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m39167c(Intent intent) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
            if (bundleExtra == null) {
                return null;
            }
            return bundleExtra.getString("campaign_ids");
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m39168d(Uri uri) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "uri");
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter).getString("campaign_ids");
            } catch (Exception unused) {
                Log.d("AppLinkManager", "Fail to parse Applink data from Uri");
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m39169e(String key) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            return m39166f().getString(key, null);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m39170g(Activity activity) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "activity.intent");
            m39171h(data, intent);
            m39172i(data);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m39171h(Uri uri, Intent intent) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String strM39168d = m39168d(uri);
            if (strM39168d == null) {
                strM39168d = m39167c(intent);
            }
            if (strM39168d != null) {
                m39166f().edit().putString("campaign_ids", strM39168d).apply();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m39172i(Uri uri) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "uri");
            String queryParameter = uri.getQueryParameter("fbclid");
            if (queryParameter != null && queryParameter.length() != 0) {
                m39166f().edit().putString("click_id", queryParameter).apply();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m39173j(Application application) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(application, "application");
            application.registerActivityLifecycleCallbacks(new c());
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    private C9107j() {
        this.f34244a = AbstractC8202g.m35228a(b.f34245a);
    }
}
