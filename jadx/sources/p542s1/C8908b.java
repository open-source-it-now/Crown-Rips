package p542s1;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.facebook.C4322M;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p566u1.C9108k;

/* JADX INFO: renamed from: s1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8908b {

    /* JADX INFO: renamed from: a */
    public static final C8908b f33316a = new C8908b();

    /* JADX INFO: renamed from: b */
    private static final String f33317b = C8908b.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f33318c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private static Boolean f33319d;

    /* JADX INFO: renamed from: e */
    private static Boolean f33320e;

    /* JADX INFO: renamed from: f */
    private static ServiceConnection f33321f;

    /* JADX INFO: renamed from: g */
    private static Application.ActivityLifecycleCallbacks f33322g;

    /* JADX INFO: renamed from: h */
    private static Intent f33323h;

    /* JADX INFO: renamed from: i */
    private static Object f33324i;

    /* JADX INFO: renamed from: j */
    private static C8927u.a f33325j;

    /* JADX INFO: renamed from: s1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            C8908b c8908b = C8908b.f33316a;
            C8908b.f33324i = C8923q.m38155a(C4322M.m19014m(), service);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    /* JADX INFO: renamed from: s1.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m38074c() {
            Context contextM19014m = C4322M.m19014m();
            ArrayList arrayListM38163i = C8923q.m38163i(contextM19014m, C8908b.f33324i);
            C8908b c8908b = C8908b.f33316a;
            c8908b.m38069f(contextM19014m, arrayListM38163i, false);
            c8908b.m38069f(contextM19014m, C8923q.m38164j(contextM19014m, C8908b.f33324i), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m38075d() {
            Context contextM19014m = C4322M.m19014m();
            ArrayList arrayListM38163i = C8923q.m38163i(contextM19014m, C8908b.f33324i);
            if (arrayListM38163i.isEmpty()) {
                arrayListM38163i = C8923q.m38161g(contextM19014m, C8908b.f33324i);
            }
            C8908b.f33316a.m38069f(contextM19014m, arrayListM38163i, false);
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
            try {
                C4322M.m19022u().execute(new Runnable() { // from class: s1.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8908b.b.m38074c();
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (Intrinsics.m34617b(C8908b.f33320e, Boolean.TRUE) && Intrinsics.m34617b(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                    C4322M.m19022u().execute(new Runnable() { // from class: s1.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8908b.b.m38075d();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    private C8908b() {
    }

    /* JADX INFO: renamed from: e */
    private final void m38068e() {
        if (f33319d != null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(C8927u.m38195a("com.android.vending.billing.IInAppBillingService$Stub") != null);
        f33319d = boolValueOf;
        if (Intrinsics.m34617b(boolValueOf, Boolean.FALSE)) {
            return;
        }
        f33320e = Boolean.valueOf(C8927u.m38195a("com.android.billingclient.api.ProxyBillingActivity") != null);
        C8923q.m38156b();
        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
        Intrinsics.checkNotNullExpressionValue(intent, "Intent(\"com.android.vend…ge(\"com.android.vending\")");
        f33323h = intent;
        f33321f = new a();
        f33322g = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m38069f(Context context, ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String purchase = (String) it.next();
            try {
                String sku = new JSONObject(purchase).getString("productId");
                Intrinsics.checkNotNullExpressionValue(sku, "sku");
                Intrinsics.checkNotNullExpressionValue(purchase, "purchase");
                map.put(sku, purchase);
                arrayList2.add(sku);
            } catch (JSONException e10) {
                Log.e(f33317b, "Error parsing in-app purchase data.", e10);
            }
        }
        for (Map.Entry entry : C8923q.m38165k(context, arrayList2, f33324i, z10).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) map.get(str);
            if (str3 != null) {
                C9108k.m39186k(str3, str2, z10, f33325j, false, 16, null);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m38070g(C8927u.a billingClientVersion) {
        Intrinsics.checkNotNullParameter(billingClientVersion, "billingClientVersion");
        C8908b c8908b = f33316a;
        c8908b.m38068e();
        if (!Intrinsics.m34617b(f33319d, Boolean.FALSE) && C9108k.m39182g()) {
            f33325j = billingClientVersion;
            c8908b.m38071h();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m38071h() {
        if (f33318c.compareAndSet(false, true)) {
            Context contextM19014m = C4322M.m19014m();
            if (contextM19014m instanceof Application) {
                Application application = (Application) contextM19014m;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = f33322g;
                ServiceConnection serviceConnection = null;
                if (activityLifecycleCallbacks == null) {
                    Intrinsics.m34635t("callbacks");
                    activityLifecycleCallbacks = null;
                }
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                Intent intent = f33323h;
                if (intent == null) {
                    Intrinsics.m34635t("intent");
                    intent = null;
                }
                ServiceConnection serviceConnection2 = f33321f;
                if (serviceConnection2 == null) {
                    Intrinsics.m34635t("serviceConnection");
                } else {
                    serviceConnection = serviceConnection2;
                }
                contextM19014m.bindService(intent, serviceConnection, 1);
            }
        }
    }
}
