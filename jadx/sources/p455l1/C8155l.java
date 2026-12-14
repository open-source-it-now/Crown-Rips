package p455l1;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.EnumC4334Z;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6111G;
import p366e3.C6114J;
import p366e3.C6124U;
import p430j3.C7754a;
import p466m1.C8252e;
import p466m1.C8253f;
import p566u1.C9105h;

/* JADX INFO: renamed from: l1.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8155l {

    /* JADX INFO: renamed from: e */
    public static final a f31027e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final String f31028f;

    /* JADX INFO: renamed from: g */
    private static C8155l f31029g;

    /* JADX INFO: renamed from: a */
    private final Handler f31030a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f31031b;

    /* JADX INFO: renamed from: c */
    private Timer f31032c;

    /* JADX INFO: renamed from: d */
    private String f31033d;

    /* JADX INFO: renamed from: l1.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m35149c(C4331W it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, C8155l.m35139d(), "App index sent to FB!");
        }

        /* JADX INFO: renamed from: b */
        public final C4326Q m35150b(String str, C4335a c4335a, String str2, String requestType) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            if (str == null) {
                return null;
            }
            C4326Q.c cVar = C4326Q.f17270n;
            C8014J c8014j = C8014J.f30729a;
            String str3 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(locale, format, *args)");
            C4326Q c4326qM19097A = cVar.m19097A(c4335a, str3, null, null);
            Bundle bundleM19066u = c4326qM19097A.m19066u();
            if (bundleM19066u == null) {
                bundleM19066u = new Bundle();
            }
            bundleM19066u.putString("tree", str);
            bundleM19066u.putString("app_version", C9105h.m39158c());
            bundleM19066u.putString("platform", "android");
            bundleM19066u.putString("request_type", requestType);
            if (Intrinsics.m34617b(requestType, "app_indexing")) {
                bundleM19066u.putString("device_session_id", C8148e.m35103g());
            }
            c4326qM19097A.m19056J(bundleM19066u);
            c4326qM19097A.m19051E(new C4326Q.b() { // from class: l1.k
                @Override // com.facebook.C4326Q.b
                /* JADX INFO: renamed from: a */
                public final void mo19030a(C4331W c4331w) {
                    C8155l.a.m35149c(c4331w);
                }
            });
            return c4326qM19097A;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: l1.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements Callable {

        /* JADX INFO: renamed from: a */
        private final WeakReference f31034a;

        public b(View rootView) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            this.f31034a = new WeakReference(rootView);
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() {
            View view = (View) this.f31034a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(view.width,…t, Bitmap.Config.RGB_565)");
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(outputStr…eArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    /* JADX INFO: renamed from: l1.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                Activity activity = (Activity) C8155l.m35138c(C8155l.this).get();
                View viewM39159d = C9105h.m39159d(activity);
                if (activity != null && viewM39159d != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    if (C8148e.m35104h()) {
                        if (C6111G.m25936b()) {
                            C8252e.m35335a();
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(viewM39159d));
                        C8155l.m35140e(C8155l.this).post(futureTask);
                        String str = "";
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception e10) {
                            Log.e(C8155l.m35139d(), "Failed to take screenshot.", e10);
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(C8253f.m35342d(viewM39159d));
                            jSONObject.put("view", jSONArray);
                        } catch (JSONException unused) {
                            Log.e(C8155l.m35139d(), "Failed to create JSONObject");
                        }
                        String string = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "viewTree.toString()");
                        C8155l.m35141f(C8155l.this, string);
                    }
                }
            } catch (Exception e11) {
                Log.e(C8155l.m35139d(), "UI Component tree indexing failure!", e11);
            }
        }
    }

    static {
        String canonicalName = C8155l.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        f31028f = canonicalName;
    }

    public C8155l(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f31031b = new WeakReference(activity);
        this.f31033d = null;
        this.f31030a = new Handler(Looper.getMainLooper());
        f31029g = this;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ WeakReference m35138c(C8155l c8155l) {
        if (C7754a.m33777c(C8155l.class)) {
            return null;
        }
        try {
            return c8155l.f31031b;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8155l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ String m35139d() {
        if (C7754a.m33777c(C8155l.class)) {
            return null;
        }
        try {
            return f31028f;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8155l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ Handler m35140e(C8155l c8155l) {
        if (C7754a.m33777c(C8155l.class)) {
            return null;
        }
        try {
            return c8155l.f31030a;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8155l.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ void m35141f(C8155l c8155l, String str) {
        if (C7754a.m33777c(C8155l.class)) {
            return;
        }
        try {
            c8155l.m35143j(str);
        } catch (Throwable th) {
            C7754a.m33776b(th, C8155l.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m35142i(C8155l this$0, TimerTask indexingTask) {
        if (C7754a.m33777c(C8155l.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(indexingTask, "$indexingTask");
            try {
                Timer timer = this$0.f31032c;
                if (timer != null) {
                    timer.cancel();
                }
                this$0.f31033d = null;
                Timer timer2 = new Timer();
                timer2.scheduleAtFixedRate(indexingTask, 0L, 1000L);
                this$0.f31032c = timer2;
            } catch (Exception e10) {
                Log.e(f31028f, "Error scheduling indexing job", e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8155l.class);
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m35143j(final String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C4322M.m19022u().execute(new Runnable() { // from class: l1.j
                @Override // java.lang.Runnable
                public final void run() {
                    C8155l.m35144k(str, this);
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m35144k(String tree, C8155l this$0) {
        if (C7754a.m33777c(C8155l.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(tree, "$tree");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            String strM26111o0 = C6124U.m26111o0(tree);
            C4335a c4335aM19206e = C4335a.f17341r.m19206e();
            if (strM26111o0 == null || !Intrinsics.m34617b(strM26111o0, this$0.f31033d)) {
                this$0.m35145g(f31027e.m35150b(tree, c4335aM19206e, C4322M.m19015n(), "app_indexing"), strM26111o0);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8155l.class);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m35145g(C4326Q c4326q, String str) {
        if (C7754a.m33777c(this) || c4326q == null) {
            return;
        }
        try {
            C4331W c4331wM19059k = c4326q.m19059k();
            try {
                JSONObject jSONObjectM19159c = c4331wM19059k.m19159c();
                if (jSONObjectM19159c == null) {
                    Log.e(f31028f, "Error sending UI component tree to Facebook: " + c4331wM19059k.m19158b());
                    return;
                }
                if (Intrinsics.m34617b("true", jSONObjectM19159c.optString(FirebaseAnalytics.Param.SUCCESS))) {
                    C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, f31028f, "Successfully send UI component tree to server");
                    this.f31033d = str;
                }
                if (jSONObjectM19159c.has("is_app_indexing_enabled")) {
                    C8148e.m35110n(jSONObjectM19159c.getBoolean("is_app_indexing_enabled"));
                }
            } catch (JSONException e10) {
                Log.e(f31028f, "Error decoding server response.", e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m35146h() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            final c cVar = new c();
            try {
                C4322M.m19022u().execute(new Runnable() { // from class: l1.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8155l.m35142i(this.f31023a, cVar);
                    }
                });
            } catch (RejectedExecutionException e10) {
                Log.e(f31028f, "Error scheduling indexing job", e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m35147l() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (((Activity) this.f31031b.get()) == null) {
                return;
            }
            try {
                Timer timer = this.f31032c;
                if (timer != null) {
                    timer.cancel();
                }
                this.f31032c = null;
            } catch (Exception e10) {
                Log.e(f31028f, "Error unscheduling indexing job", e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
