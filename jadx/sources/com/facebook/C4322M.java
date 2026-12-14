package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6113I;
import p366e3.C6114J;
import p366e3.C6117M;
import p366e3.C6120P;
import p366e3.C6124U;
import p366e3.C6125V;
import p366e3.C6132b;
import p366e3.C6133c;
import p366e3.C6149s;
import p366e3.C6152v;
import p393g3.C6658g;
import p415i1.C6793L;
import p415i1.C6821p;
import p415i1.C6825t;
import p430j3.C7754a;
import p542s1.C8924r;
import p566u1.C9104g;
import p566u1.C9106i;
import p566u1.C9107j;
import p590w1.C9288c;

/* JADX INFO: renamed from: com.facebook.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4322M {

    /* JADX INFO: renamed from: d */
    private static Executor f17243d;

    /* JADX INFO: renamed from: e */
    private static volatile String f17244e;

    /* JADX INFO: renamed from: f */
    private static volatile String f17245f;

    /* JADX INFO: renamed from: g */
    private static String f17246g;

    /* JADX INFO: renamed from: h */
    private static String f17247h;

    /* JADX INFO: renamed from: i */
    private static volatile String f17248i;

    /* JADX INFO: renamed from: j */
    private static volatile Boolean f17249j;

    /* JADX INFO: renamed from: l */
    private static volatile boolean f17251l;

    /* JADX INFO: renamed from: m */
    private static boolean f17252m;

    /* JADX INFO: renamed from: n */
    private static C6113I f17253n;

    /* JADX INFO: renamed from: o */
    private static Context f17254o;

    /* JADX INFO: renamed from: s */
    public static boolean f17258s;

    /* JADX INFO: renamed from: t */
    public static boolean f17259t;

    /* JADX INFO: renamed from: u */
    public static boolean f17260u;

    /* JADX INFO: renamed from: z */
    private static boolean f17265z;

    /* JADX INFO: renamed from: a */
    public static final C4322M f17240a = new C4322M();

    /* JADX INFO: renamed from: b */
    private static final String f17241b = C4322M.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static final HashSet f17242c = AbstractC7953V.m34365f(EnumC4334Z.DEVELOPER_ERRORS);

    /* JADX INFO: renamed from: k */
    private static AtomicLong f17250k = new AtomicLong(65536);

    /* JADX INFO: renamed from: p */
    private static int f17255p = 64206;

    /* JADX INFO: renamed from: q */
    private static final ReentrantLock f17256q = new ReentrantLock();

    /* JADX INFO: renamed from: r */
    private static String f17257r = C6120P.m26031a();

    /* JADX INFO: renamed from: v */
    private static final AtomicBoolean f17261v = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    private static volatile String f17262w = "instagram.com";

    /* JADX INFO: renamed from: x */
    private static volatile String f17263x = "facebook.com";

    /* JADX INFO: renamed from: y */
    private static a f17264y = new a() { // from class: com.facebook.D
        @Override // com.facebook.C4322M.a
        /* JADX INFO: renamed from: a */
        public final C4326Q mo18965a(C4335a c4335a, String str, JSONObject jSONObject, C4326Q.b bVar) {
            return C4322M.m18975F(c4335a, str, jSONObject, bVar);
        }
    };

    /* JADX INFO: renamed from: com.facebook.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        C4326Q mo18965a(C4335a c4335a, String str, JSONObject jSONObject, C4326Q.b bVar);
    }

    /* JADX INFO: renamed from: com.facebook.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m19028a();
    }

    private C4322M() {
    }

    /* JADX INFO: renamed from: A */
    public static final String m18970A() {
        C6125V.m26151o();
        String str = f17247h;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: B */
    public static final boolean m18971B(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6125V.m26151o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    /* JADX INFO: renamed from: C */
    public static final long m18972C() {
        C6125V.m26151o();
        return f17250k.get();
    }

    /* JADX INFO: renamed from: D */
    public static final String m18973D() {
        C6125V.m26151o();
        String str = f17246g;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: E */
    public static final String m18974E() {
        return "18.3.0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final C4326Q m18975F(C4335a c4335a, String str, JSONObject jSONObject, C4326Q.b bVar) {
        return C4326Q.f17270n.m19097A(c4335a, str, jSONObject, bVar);
    }

    /* JADX INFO: renamed from: G */
    public static final boolean m18976G() {
        return f17251l;
    }

    /* JADX INFO: renamed from: H */
    public static final boolean m18977H(int i10) {
        int i11 = f17255p;
        return i10 >= i11 && i10 < i11 + 100;
    }

    /* JADX INFO: renamed from: I */
    public static final synchronized boolean m18978I() {
        return f17265z;
    }

    /* JADX INFO: renamed from: J */
    public static final boolean m18979J() {
        return f17261v.get();
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m18980K() {
        return f17252m;
    }

    /* JADX INFO: renamed from: L */
    public static final boolean m18981L(EnumC4334Z behavior) {
        boolean z10;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        HashSet hashSet = f17242c;
        synchronized (hashSet) {
            z10 = m18976G() && hashSet.contains(behavior);
        }
        return z10;
    }

    /* JADX INFO: renamed from: M */
    public static final void m18982M(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "try {\n                co…     return\n            }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f17244e == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (StringsKt.m35015K(lowerCase, "fb", false, 2, null)) {
                        String strSubstring = str.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                        f17244e = strSubstring;
                    } else {
                        f17244e = str;
                    }
                } else if (obj instanceof Number) {
                    throw new C5106z("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            f17246g = applicationInfo.metaData.getString("com.facebook.sdk.RedirectURI");
            f17247h = applicationInfo.metaData.getString("com.facebook.sdk.IntentUriPackageTarget");
            if (f17245f == null) {
                f17245f = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f17248i == null) {
                f17248i = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f17255p == 64206) {
                f17255p = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f17249j == null) {
                f17249j = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m18983N(Context context, String str) {
        try {
            if (C7754a.m33777c(this)) {
                return;
            }
            try {
                C6132b c6132bM26229e = C6132b.f23234f.m26229e(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String str2 = str + "ping";
                long j10 = sharedPreferences.getLong(str2, 0L);
                try {
                    JSONObject jSONObjectM39162a = C9106i.m39162a(C9106i.a.MOBILE_INSTALL_EVENT, c6132bM26229e, C6821p.f27062b.m29837c(context), m18971B(context), context);
                    String strM29897l = C6825t.f27080c.m29897l();
                    if (strM29897l != null) {
                        jSONObjectM39162a.put("install_referrer", strM29897l);
                    }
                    C8014J c8014j = C8014J.f30729a;
                    String str3 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
                    C4326Q c4326qMo18965a = f17264y.mo18965a(null, str3, jSONObjectM39162a, null);
                    if (j10 == 0 && c4326qMo18965a.m19059k().m19158b() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(str2, System.currentTimeMillis());
                        editorEdit.apply();
                        C6114J.a aVar = C6114J.f23131e;
                        EnumC4334Z enumC4334Z = EnumC4334Z.APP_EVENTS;
                        String TAG = f17241b;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        aVar.m25948b(enumC4334Z, TAG, "MOBILE_APP_INSTALL has been logged");
                    }
                } catch (JSONException e10) {
                    throw new C5106z("An error occurred while publishing install.", e10);
                }
            } catch (Exception e11) {
                C6124U.m26103k0("Facebook-publish", e11);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: O */
    public static final void m18984O(Context context, final String applicationId) {
        if (C7754a.m33777c(C4322M.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            final Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            if (!C6152v.m26323d("app_events_killswitch", m19015n(), false)) {
                m19022u().execute(new Runnable() { // from class: com.facebook.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4322M.m18985P(applicationContext, applicationId);
                    }
                });
            }
            if (C6149s.m26313g(C6149s.b.OnDeviceEventProcessing) && C9288c.m39785d()) {
                C9288c.m39788g(applicationId, "com.facebook.sdk.attributionTracking");
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C4322M.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final void m18985P(Context applicationContext, String applicationId) {
        Intrinsics.checkNotNullParameter(applicationContext, "$applicationContext");
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        f17240a.m18983N(applicationContext, applicationId);
    }

    /* JADX INFO: renamed from: Q */
    public static final synchronized void m18986Q(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        m18987R(applicationContext, null);
    }

    /* JADX INFO: renamed from: R */
    public static final synchronized void m18987R(Context applicationContext, final b bVar) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (f17261v.get()) {
            if (bVar != null) {
                bVar.m19028a();
            }
            return;
        }
        try {
            FacebookActivity.Companion c4315a = FacebookActivity.INSTANCE;
            C6125V.m26143g(applicationContext, false);
        } catch (ClassNotFoundException unused) {
        }
        C6125V.m26145i(applicationContext, false);
        Context applicationContext2 = applicationContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext.applicationContext");
        f17254o = applicationContext2;
        C6821p.f27062b.m29837c(applicationContext);
        Context context = f17254o;
        Context context2 = null;
        if (context == null) {
            Intrinsics.m34635t("applicationContext");
            context = null;
        }
        m18982M(context);
        String str = f17244e;
        if (str == null || str.length() == 0) {
            throw new C5106z("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = f17248i;
        if (str2 == null || str2.length() == 0) {
            throw new C5106z("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        f17261v.set(true);
        if (m19017p()) {
            m19011j();
        }
        Context context3 = f17254o;
        if (context3 == null) {
            Intrinsics.m34635t("applicationContext");
            context3 = null;
        }
        if ((context3 instanceof Application) && C4455j0.m19813g()) {
            Context context4 = f17254o;
            if (context4 == null) {
                Intrinsics.m34635t("applicationContext");
                context4 = null;
            }
            C9104g.m39155z((Application) context4, f17244e);
        } else {
            C8924r.m38178i();
        }
        C9107j c9107jM39174a = C9107j.f34242b.m39174a();
        if (c9107jM39174a != null) {
            Context context5 = f17254o;
            if (context5 == null) {
                Intrinsics.m34635t("applicationContext");
                context5 = null;
            }
            c9107jM39174a.m39173j((Application) context5);
        }
        C6105A.m25901h();
        C6117M.m25976G();
        C6133c.a aVar = C6133c.f23246b;
        Context context6 = f17254o;
        if (context6 == null) {
            Intrinsics.m34635t("applicationContext");
        } else {
            context2 = context6;
        }
        aVar.m26239a(context2);
        f17253n = new C6113I(new Callable() { // from class: com.facebook.E
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C4322M.m18988S();
            }
        });
        C6149s.m26307a(C6149s.b.Instrument, new C6149s.a() { // from class: com.facebook.F
            @Override // p366e3.C6149s.a
            /* JADX INFO: renamed from: a */
            public final void mo18966a(boolean z10) {
                C4322M.m18989T(z10);
            }
        });
        C6149s.m26307a(C6149s.b.AppEvents, new C6149s.a() { // from class: com.facebook.G
            @Override // p366e3.C6149s.a
            /* JADX INFO: renamed from: a */
            public final void mo18966a(boolean z10) {
                C4322M.m18990U(z10);
            }
        });
        C6149s.m26307a(C6149s.b.ChromeCustomTabsPrefetching, new C6149s.a() { // from class: com.facebook.H
            @Override // p366e3.C6149s.a
            /* JADX INFO: renamed from: a */
            public final void mo18966a(boolean z10) {
                C4322M.m18991V(z10);
            }
        });
        C6149s.m26307a(C6149s.b.IgnoreAppSwitchToLoggedOut, new C6149s.a() { // from class: com.facebook.I
            @Override // p366e3.C6149s.a
            /* JADX INFO: renamed from: a */
            public final void mo18966a(boolean z10) {
                C4322M.m18992W(z10);
            }
        });
        C6149s.m26307a(C6149s.b.BypassAppSwitch, new C6149s.a() { // from class: com.facebook.J
            @Override // p366e3.C6149s.a
            /* JADX INFO: renamed from: a */
            public final void mo18966a(boolean z10) {
                C4322M.m18993X(z10);
            }
        });
        m19022u().execute(new FutureTask(new Callable(bVar) { // from class: com.facebook.K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C4322M.m18994Y(null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final File m18988S() {
        Context context = f17254o;
        if (context == null) {
            Intrinsics.m34635t("applicationContext");
            context = null;
        }
        return context.getCacheDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final void m18989T(boolean z10) {
        if (z10) {
            C6658g.m29167d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final void m18990U(boolean z10) {
        if (z10) {
            C6793L.m29676a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final void m18991V(boolean z10) {
        if (z10) {
            f17258s = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m18992W(boolean z10) {
        if (z10) {
            f17259t = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final void m18993X(boolean z10) {
        if (z10) {
            f17260u = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Void m18994Y(b bVar) {
        C4457k.f18041f.m19871e().m19863n();
        C4340c0.f17375d.m19253a().m19251d();
        if (C4335a.f17341r.m19208g()) {
            C4336a0.b bVar2 = C4336a0.f17358n;
            if (bVar2.m19224b() == null) {
                bVar2.m19223a();
            }
        }
        if (bVar != null) {
            bVar.m19028a();
        }
        C6821p.a aVar = C6821p.f27062b;
        aVar.m29840f(m19014m(), f17244e);
        C4455j0.m19821o();
        Context applicationContext = m19014m().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext().applicationContext");
        aVar.m29841g(applicationContext).m29829b();
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static final void m18995Z(boolean z10) {
        C4455j0.m19826t(z10);
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m18997a0(String applicationId) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        C6125V.m26146j(applicationId, "applicationId");
        f17244e = applicationId;
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m18999b0(String str) {
        f17245f = str;
    }

    /* JADX INFO: renamed from: c0 */
    public static final void m19001c0(boolean z10) {
        C4455j0.m19827u(z10);
        if (z10) {
            Context contextM19014m = m19014m();
            Intrinsics.m34620e(contextM19014m, "null cannot be cast to non-null type android.app.Application");
            C9104g.m39155z((Application) contextM19014m, m19015n());
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static final void m19003d0(String str) {
        f17248i = str;
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m19005e0(String[] strArr, int i10, int i11) {
        if (C7754a.m33777c(C4322M.class)) {
            return;
        }
        if (strArr == null) {
            try {
                strArr = new String[0];
            } catch (Throwable th) {
                C7754a.m33776b(th, C4322M.class);
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_processing_options", new JSONArray((Collection) AbstractC7967j.m34449I0(strArr)));
            jSONObject.put("data_processing_options_country", i10);
            jSONObject.put("data_processing_options_state", i11);
            Context context = f17254o;
            if (context == null) {
                Intrinsics.m34635t("applicationContext");
                context = null;
            }
            context.getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).edit().putString("data_processing_options", jSONObject.toString()).apply();
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m19007f0(String graphApiVersion) {
        Intrinsics.checkNotNullParameter(graphApiVersion, "graphApiVersion");
        Log.w(f17241b, "WARNING: Calling setGraphApiVersion from non-DEBUG code.");
        if (C6124U.m26091e0(graphApiVersion) || Intrinsics.m34617b(f17257r, graphApiVersion)) {
            return;
        }
        f17257r = graphApiVersion;
    }

    /* JADX INFO: renamed from: j */
    public static final void m19011j() {
        f17265z = true;
    }

    /* JADX INFO: renamed from: k */
    public static final Boolean m19012k() {
        return C4455j0.m19810d();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m19013l() {
        return C4455j0.m19811e();
    }

    /* JADX INFO: renamed from: m */
    public static final Context m19014m() {
        C6125V.m26151o();
        Context context = f17254o;
        if (context != null) {
            return context;
        }
        Intrinsics.m34635t("applicationContext");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final String m19015n() {
        C6125V.m26151o();
        String str = f17244e;
        if (str != null) {
            return str;
        }
        throw new C5106z("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    /* JADX INFO: renamed from: o */
    public static final String m19016o() {
        C6125V.m26151o();
        return f17245f;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m19017p() {
        return C4455j0.m19812f();
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m19018q() {
        return C4455j0.m19813g();
    }

    /* JADX INFO: renamed from: r */
    public static final int m19019r() {
        C6125V.m26151o();
        return f17255p;
    }

    /* JADX INFO: renamed from: s */
    public static final String m19020s() {
        C6125V.m26151o();
        String str = f17248i;
        if (str != null) {
            return str;
        }
        throw new C5106z("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m19021t() {
        return C4455j0.m19814h();
    }

    /* JADX INFO: renamed from: u */
    public static final Executor m19022u() {
        ReentrantLock reentrantLock = f17256q;
        reentrantLock.lock();
        try {
            if (f17243d == null) {
                f17243d = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.f30640a;
            reentrantLock.unlock();
            Executor executor = f17243d;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public static final String m19023v() {
        return f17263x;
    }

    /* JADX INFO: renamed from: w */
    public static final String m19024w() {
        return "fb.gg";
    }

    /* JADX INFO: renamed from: x */
    public static final String m19025x() {
        String str = f17241b;
        C8014J c8014j = C8014J.f30729a;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{f17257r}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        C6124U.m26105l0(str, str2);
        return f17257r;
    }

    /* JADX INFO: renamed from: y */
    public static final String m19026y() {
        C4335a c4335aM19206e = C4335a.f17341r.m19206e();
        return C6124U.m26055F(c4335aM19206e != null ? c4335aM19206e.m19190i() : null);
    }

    /* JADX INFO: renamed from: z */
    public static final String m19027z() {
        return f17262w;
    }
}
