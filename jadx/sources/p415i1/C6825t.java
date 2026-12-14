package p415i1;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C4322M;
import com.facebook.C4335a;
import com.facebook.C4455j0;
import com.facebook.C5106z;
import com.facebook.EnumC4334Z;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6110F;
import p366e3.C6114J;
import p366e3.C6124U;
import p366e3.C6125V;
import p366e3.C6149s;
import p366e3.C6152v;
import p430j3.C7754a;
import p505p1.C8576b;
import p517q1.C8687C;
import p542s1.C8907a;
import p542s1.C8922p;
import p542s1.C8925s;
import p553t1.C9024a;
import p553t1.C9025b;
import p553t1.C9027d;
import p553t1.C9028e;
import p553t1.C9030g;
import p553t1.C9031h;
import p553t1.C9032i;
import p566u1.C9104g;
import p566u1.C9108k;
import p590w1.C9288c;

/* JADX INFO: renamed from: i1.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6825t {

    /* JADX INFO: renamed from: c */
    public static final a f27080c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final String f27081d;

    /* JADX INFO: renamed from: e */
    private static ScheduledThreadPoolExecutor f27082e;

    /* JADX INFO: renamed from: f */
    private static C6821p.b f27083f;

    /* JADX INFO: renamed from: g */
    private static final Object f27084g;

    /* JADX INFO: renamed from: h */
    private static volatile String f27085h;

    /* JADX INFO: renamed from: i */
    private static boolean f27086i;

    /* JADX INFO: renamed from: j */
    private static String f27087j;

    /* JADX INFO: renamed from: k */
    private static final C6110F.a f27088k;

    /* JADX INFO: renamed from: a */
    private final String f27089a;

    /* JADX INFO: renamed from: b */
    private C6806a f27090b;

    /* JADX INFO: renamed from: i1.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final void m29885p(Context context, C6825t logger) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(logger, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i10 = 0;
            for (int i11 = 0; i11 < 11; i11++) {
                String str = strArr[i11];
                String str2 = strArr2[i11];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i10 |= 1 << i11;
                } catch (ClassNotFoundException unused) {
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i10) {
                sharedPreferences.edit().putInt("kitsBitmask", i10).apply();
                logger.m29876w("fb_sdk_initialize", null, bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public final void m29886q() {
            synchronized (C6825t.m29857g()) {
                if (C6825t.m29853c() != null) {
                    return;
                }
                C6825t.m29861k(new ScheduledThreadPoolExecutor(1));
                Unit unit = Unit.f30640a;
                Runnable runnable = new Runnable() { // from class: i1.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6825t.a.m29887r();
                    }
                };
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM29853c = C6825t.m29853c();
                if (scheduledThreadPoolExecutorM29853c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorM29853c.scheduleAtFixedRate(runnable, 0L, 86400L, TimeUnit.SECONDS);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final void m29887r() {
            HashSet hashSet = new HashSet();
            Iterator it = C6819n.m29813p().iterator();
            while (it.hasNext()) {
                hashSet.add(((C6806a) it.next()).m29770b());
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                C6105A.m25914v((String) it2.next(), true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public final void m29888s(C6810e c6810e, C6806a c6806a) {
            C6819n.m29804g(c6806a, c6810e);
            if (C6149s.m26313g(C6149s.b.OnDevicePostInstallEventProcessing) && C9288c.m39785d()) {
                C9288c.m39786e(c6806a.m29770b(), c6810e);
            }
            if (C6149s.m26313g(C6149s.b.GPSARATriggers)) {
                C8576b.f32370a.m37084i(c6806a.m29770b(), c6810e);
            }
            if (C6149s.m26313g(C6149s.b.GPSPACAProcessing)) {
                C8687C.f32681a.m37382d(c6806a.m29770b(), c6810e);
            }
            if (c6810e.m29783b() || C6825t.m29858h()) {
                return;
            }
            if (Intrinsics.m34617b(c6810e.m29786f(), "fb_mobile_activate_app")) {
                C6825t.m29859i(true);
            } else {
                C6114J.f23131e.m25948b(EnumC4334Z.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public final void m29889t(String str) {
            C6114J.f23131e.m25948b(EnumC4334Z.DEVELOPER_ERRORS, "AppEvents", str);
        }

        /* JADX INFO: renamed from: v */
        private final String m29890v() {
            return C4322M.m19014m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        /* JADX INFO: renamed from: f */
        public final void m29891f(Application application, String str) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (!C4322M.m18979J()) {
                throw new C5106z("The Facebook sdk must be initialized before calling activateApp");
            }
            C6809d.m29775e();
            C6805Y.m29758f();
            if (str == null) {
                str = C4322M.m19015n();
            }
            C4322M.m18984O(application, str);
            C9104g.m39155z(application, str);
            if (C6149s.m26313g(C6149s.b.GPSPACAProcessing)) {
                C8687C.f32681a.m37383e(str, "fb_mobile_app_install");
            }
            if (C6149s.m26313g(C6149s.b.GPSARATriggers)) {
                C8576b.f32370a.m37084i(str, new C6810e("unknown", "MOBILE_INSTALL_EVENT", null, null, false, C9104g.m39145p(), C9104g.m39143n(), null));
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005a  */
        /* JADX INFO: renamed from: g */
        public final Pair m29892g(Bundle bundle, C6798Q c6798q, boolean z10) {
            C6798Q.a aVar;
            EnumC6799S enumC6799S;
            String str = C9108k.m39182g() ? "1" : "0";
            C6798Q.a aVar2 = C6798Q.f26981b;
            EnumC6799S enumC6799S2 = EnumC6799S.IAPParameters;
            Pair pairM29739b = aVar2.m29739b(enumC6799S2, "is_implicit_purchase_logging_enabled", str, bundle, c6798q);
            Object objM29740c = aVar2.m29740c(enumC6799S2, "fb_iap_product_id", bundle, c6798q);
            String str2 = objM29740c instanceof String ? (String) objM29740c : null;
            if (z10) {
                aVar = aVar2;
                enumC6799S = enumC6799S2;
            } else {
                if ((bundle != null ? bundle.getString("fb_content_id") : null) != null || str2 == null) {
                    aVar = aVar2;
                    enumC6799S = enumC6799S2;
                } else {
                    aVar = aVar2;
                    enumC6799S = enumC6799S2;
                    Pair pairM29739b2 = aVar.m29739b(enumC6799S, "fb_content_id", str2, bundle, c6798q);
                    pairM29739b = aVar.m29739b(enumC6799S, "android_dynamic_ads_content_id", "client_manual", (Bundle) pairM29739b2.m34239c(), (C6798Q) pairM29739b2.m34240d());
                }
            }
            Pair pairM29739b3 = aVar.m29739b(enumC6799S, "is_autolog_app_events_enabled", C4455j0.m19813g() ? "1" : "0", (Bundle) pairM29739b.m34239c(), (C6798Q) pairM29739b.m34240d());
            return new Pair((Bundle) pairM29739b3.m34239c(), (C6798Q) pairM29739b3.m34240d());
        }

        /* JADX INFO: renamed from: h */
        public final void m29893h() {
            if (m29896k() != C6821p.b.EXPLICIT_ONLY) {
                C6819n.m29809l(EnumC6794M.EAGER_FLUSHING_EVENT);
            }
        }

        /* JADX INFO: renamed from: i */
        public final Executor m29894i() {
            if (C6825t.m29853c() == null) {
                m29886q();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM29853c = C6825t.m29853c();
            if (scheduledThreadPoolExecutorM29853c != null) {
                return scheduledThreadPoolExecutorM29853c;
            }
            throw new IllegalStateException("Required value was null.");
        }

        /* JADX INFO: renamed from: j */
        public final String m29895j(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C6825t.m29852b() == null) {
                synchronized (C6825t.m29857g()) {
                    try {
                        if (C6825t.m29852b() == null) {
                            C6825t.m29860j(context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));
                            if (C6825t.m29852b() == null) {
                                C6825t.m29860j("XZ" + UUID.randomUUID());
                                context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", C6825t.m29852b()).apply();
                            }
                        }
                        Unit unit = Unit.f30640a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            String strM29852b = C6825t.m29852b();
            if (strM29852b != null) {
                return strM29852b;
            }
            throw new IllegalStateException("Required value was null.");
        }

        /* JADX INFO: renamed from: k */
        public final C6821p.b m29896k() {
            C6821p.b bVarM29854d;
            synchronized (C6825t.m29857g()) {
                bVarM29854d = C6825t.m29854d();
            }
            return bVarM29854d;
        }

        /* JADX INFO: renamed from: l */
        public final String m29897l() {
            C6110F.m25931e(C6825t.m29855e());
            return m29890v();
        }

        /* JADX INFO: renamed from: m */
        public final String m29898m() {
            C6110F.m25932f(C6825t.m29855e());
            return m29890v();
        }

        /* JADX INFO: renamed from: n */
        public final String m29899n() {
            String strM29856f;
            synchronized (C6825t.m29857g()) {
                strM29856f = C6825t.m29856f();
            }
            return strM29856f;
        }

        /* JADX INFO: renamed from: o */
        public final void m29900o(final Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C4322M.m19018q()) {
                final C6825t c6825t = new C6825t(context, str, (C4335a) null);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM29853c = C6825t.m29853c();
                if (scheduledThreadPoolExecutorM29853c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorM29853c.execute(new Runnable() { // from class: i1.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6825t.a.m29885p(context, c6825t);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: u */
        public final void m29901u() {
            C6819n.m29816s();
        }

        /* JADX INFO: renamed from: w */
        public final void m29902w(C6821p.b flushBehavior) {
            Intrinsics.checkNotNullParameter(flushBehavior, "flushBehavior");
            synchronized (C6825t.m29857g()) {
                C6825t.m29862l(flushBehavior);
                Unit unit = Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: x */
        public final void m29903x(String str) {
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (str != null) {
                sharedPreferences.edit().putString("install_referrer", str).apply();
            }
        }

        /* JADX INFO: renamed from: y */
        public final void m29904y(String str) {
            synchronized (C6825t.m29857g()) {
                try {
                    if (!C6124U.m26065K0(C6825t.m29856f(), str)) {
                        C6825t.m29863m(str);
                        C6825t c6825t = new C6825t(C4322M.m19014m(), (String) null, (C4335a) null);
                        c6825t.m29871q("fb_mobile_obtain_push_token");
                        if (C6825t.f27080c.m29896k() != C6821p.b.EXPLICIT_ONLY) {
                            c6825t.m29870n();
                        }
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private a() {
        }
    }

    static {
        String canonicalName = C6825t.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f27081d = canonicalName;
        f27083f = C6821p.b.AUTO;
        f27084g = new Object();
        f27088k = new C6110F.a() { // from class: i1.q
            @Override // p366e3.C6110F.a
            /* JADX INFO: renamed from: a */
            public final void mo25934a(String str) {
                C6825t.m29865p(str);
            }
        };
    }

    public C6825t(String activityName, String str, C4335a c4335a) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        C6125V.m26151o();
        this.f27089a = activityName;
        c4335a = c4335a == null ? C4335a.f17341r.m19206e() : c4335a;
        if (c4335a == null || c4335a.m19196o() || !(str == null || Intrinsics.m34617b(str, c4335a.m19185c()))) {
            str = str == null ? C6124U.m26064K(C4322M.m19014m()) : str;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.f27090b = new C6806a(null, str);
        } else {
            this.f27090b = new C6806a(c4335a);
        }
        f27080c.m29886q();
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m29850B(C6825t c6825t, BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z10, C6798Q c6798q, int i10, Object obj) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        if ((i10 & 16) != 0) {
            c6798q = null;
        }
        try {
            c6825t.m29867A(bigDecimal, currency, bundle, z10, c6798q);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ String m29852b() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27085h;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ ScheduledThreadPoolExecutor m29853c() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27082e;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ C6821p.b m29854d() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27083f;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ C6110F.a m29855e() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27088k;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ String m29856f() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27087j;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ Object m29857g() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27084g;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ boolean m29858h() {
        if (C7754a.m33777c(C6825t.class)) {
            return false;
        }
        try {
            return f27086i;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ void m29859i(boolean z10) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        try {
            f27086i = z10;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ void m29860j(String str) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        try {
            f27085h = str;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ void m29861k(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        try {
            f27082e = scheduledThreadPoolExecutor;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ void m29862l(C6821p.b bVar) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        try {
            f27083f = bVar;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ void m29863m(String str) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        try {
            f27087j = str;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final String m29864o() {
        if (C7754a.m33777c(C6825t.class)) {
            return null;
        }
        try {
            return f27080c.m29898m();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m29865p(String str) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        try {
            f27080c.m29903x(str);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m29866u(C6825t c6825t, String str, Double d10, Bundle bundle, boolean z10, UUID uuid, C6798Q c6798q, int i10, Object obj) {
        if (C7754a.m33777c(C6825t.class)) {
            return;
        }
        if ((i10 & 32) != 0) {
            c6798q = null;
        }
        try {
            c6825t.m29874t(str, d10, bundle, z10, uuid, c6798q);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6825t.class);
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m29867A(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z10, C6798Q c6798q) {
        Throwable th;
        C6825t c6825t;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                f27080c.m29889t("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                f27080c.m29889t("currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                c6825t = this;
                try {
                    c6825t.m29874t("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, z10, C9104g.m39143n(), c6798q);
                    f27080c.m29893h();
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    C7754a.m33776b(th, c6825t);
                }
            } catch (Throwable th3) {
                th = th3;
                c6825t = this;
            }
        } catch (Throwable th4) {
            th = th4;
            c6825t = this;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m29868C(BigDecimal bigDecimal, Currency currency, Bundle bundle, C6798Q c6798q) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m29867A(bigDecimal, currency, bundle, true, c6798q);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m29869D(Bundle payload, String str) {
        String string;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(payload, "payload");
            try {
                String string2 = payload.getString("fb_push_payload");
                if (C6124U.m26091e0(string2)) {
                    return;
                } else {
                    string = new JSONObject(string2).getString("campaign");
                }
            } catch (JSONException unused) {
                string = null;
            }
            if (string == null) {
                C6114J.f23131e.m25948b(EnumC4334Z.DEVELOPER_ERRORS, f27081d, "Malformed payload specified for logging a push notification open.");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_push_campaign", string);
            if (str != null) {
                bundle.putString("fb_push_action", str);
            }
            m29873s("fb_mobile_push_opened", bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m29870n() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            C6819n.m29809l(EnumC6794M.EXPLICIT);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m29871q(String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m29873s(str, null);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m29872r(String str, double d10, Bundle bundle) {
        C6825t c6825t;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            c6825t = this;
            try {
                m29866u(c6825t, str, Double.valueOf(d10), bundle, false, C9104g.m39143n(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                C7754a.m33776b(th, c6825t);
            }
        } catch (Throwable th2) {
            th = th2;
            c6825t = this;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m29873s(String str, Bundle bundle) {
        C6825t c6825t;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            c6825t = this;
            try {
                m29866u(c6825t, str, null, bundle, false, C9104g.m39143n(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                C7754a.m33776b(th, c6825t);
            }
        } catch (Throwable th2) {
            th = th2;
            c6825t = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX INFO: renamed from: t */
    public final void m29874t(String str, Double d10, Bundle bundle, boolean z10, UUID uuid, C6798Q c6798q) {
        Bundle bundle2;
        C6798Q c6798q2 = c6798q;
        if (C7754a.m33777c(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z10 && C9108k.m39182g() && (Intrinsics.m34617b(str, "fb_mobile_purchase") || Intrinsics.m34617b(str, "Subscribe") || Intrinsics.m34617b(str, "StartTrial"))) {
                Log.w(f27081d, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
                if ((C6149s.m26313g(C6149s.b.AndroidManualImplicitPurchaseDedupe) && Intrinsics.m34617b(str, "fb_mobile_purchase")) || (C6149s.m26313g(C6149s.b.AndroidManualImplicitSubsDedupe) && (Intrinsics.m34617b(str, "Subscribe") || Intrinsics.m34617b(str, "StartTrial")))) {
                    C8922p c8922p = C8922p.f33426a;
                    Double dM38153g = c8922p.m38153g(d10, bundle);
                    Currency currencyM38148b = c8922p.m38148b(bundle);
                    if (dM38153g == null || currencyM38148b == null) {
                        bundle2 = bundle;
                    } else {
                        Pair pairM38147a = c8922p.m38147a(C8925s.m38185f(CollectionsKt.m34519e(new C8907a(str, dM38153g.doubleValue(), currencyM38148b)), System.currentTimeMillis(), false, CollectionsKt.m34519e(new Pair(bundle, c6798q2))), bundle, c6798q2);
                        Bundle bundle3 = (Bundle) pairM38147a.getFirst();
                        c6798q2 = (C6798Q) pairM38147a.getSecond();
                        bundle2 = bundle3;
                    }
                } else {
                    bundle2 = bundle;
                }
            } else {
                bundle2 = bundle;
            }
            if (C6152v.m26323d("app_events_killswitch", C4322M.m19015n(), false)) {
                C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            if (C9025b.m38675b(str)) {
                return;
            }
            a aVar = f27080c;
            Pair pairM29892g = aVar.m29892g(bundle2, c6798q2, z10);
            Bundle bundle4 = (Bundle) pairM29892g.getFirst();
            C6798Q c6798q3 = (C6798Q) pairM29892g.getSecond();
            try {
                try {
                    if (!C9028e.f33859a.m38697g(bundle4)) {
                        C9030g.m38705c(bundle4, str);
                    }
                    C9024a.m38673d(bundle4);
                    C9027d.m38688h(bundle4, str);
                    C9031h.m38713g(bundle4);
                    C9028e.m38695f(bundle4);
                    C9032i.m38719i(str, bundle4);
                    aVar.m29888s(new C6810e(this.f27089a, str, d10, bundle4, z10, C9104g.m39145p(), uuid, c6798q3), this.f27090b);
                } catch (C5106z e10) {
                    C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEvents", "Invalid app event: %s", e10.toString());
                }
            } catch (JSONException e11) {
                C6114J.f23131e.m25949c(EnumC4334Z.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e11.toString());
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m29875v(String str, String str2) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            m29873s(str, bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m29876w(String str, Double d10, Bundle bundle) {
        C6825t c6825t;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            c6825t = this;
            try {
                m29866u(c6825t, str, d10, bundle, true, C9104g.m39143n(), null, 32, null);
            } catch (Throwable th) {
                th = th;
                C7754a.m33776b(th, c6825t);
            }
        } catch (Throwable th2) {
            th = th2;
            c6825t = this;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m29877x(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle, C6798Q c6798q) {
        Throwable th;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (bigDecimal == null || currency == null) {
                C6124U.m26105l0(f27081d, "purchaseAmount and currency cannot be null");
                return;
            }
            if (bundle == null) {
                try {
                    bundle = new Bundle();
                } catch (Throwable th2) {
                    th = th2;
                    C7754a.m33776b(th, this);
                }
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                m29874t(str, Double.valueOf(bigDecimal.doubleValue()), bundle2, true, C9104g.m39143n(), c6798q);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                C7754a.m33776b(th, this);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m29878y(String str, C6821p.c cVar, C6821p.d dVar, String str2, String str3, String str4, String str5, BigDecimal bigDecimal, Currency currency, String str6, String str7, String str8, Bundle bundle) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (str == null) {
                f27080c.m29889t("itemID cannot be null");
                return;
            }
            if (cVar == null) {
                f27080c.m29889t("availability cannot be null");
                return;
            }
            if (dVar == null) {
                f27080c.m29889t("condition cannot be null");
                return;
            }
            if (str2 == null) {
                f27080c.m29889t("description cannot be null");
                return;
            }
            if (str3 == null) {
                f27080c.m29889t("imageLink cannot be null");
                return;
            }
            if (str4 == null) {
                f27080c.m29889t("link cannot be null");
                return;
            }
            if (str5 == null) {
                f27080c.m29889t("title cannot be null");
                return;
            }
            if (bigDecimal == null) {
                f27080c.m29889t("priceAmount cannot be null");
                return;
            }
            if (currency == null) {
                f27080c.m29889t("currency cannot be null");
                return;
            }
            if (str6 == null && str7 == null && str8 == null) {
                f27080c.m29889t("Either gtin, mpn or brand is required");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("fb_product_item_id", str);
            bundle.putString("fb_product_availability", cVar.name());
            bundle.putString("fb_product_condition", dVar.name());
            bundle.putString("fb_product_description", str2);
            bundle.putString("fb_product_image_link", str3);
            bundle.putString("fb_product_link", str4);
            bundle.putString("fb_product_title", str5);
            bundle.putString("fb_product_price_amount", bigDecimal.setScale(3, RoundingMode.HALF_UP).toString());
            bundle.putString("fb_product_price_currency", currency.getCurrencyCode());
            if (str6 != null) {
                bundle.putString("fb_product_gtin", str6);
            }
            if (str7 != null) {
                bundle.putString("fb_product_mpn", str7);
            }
            if (str8 != null) {
                bundle.putString("fb_product_brand", str8);
            }
            m29873s("fb_mobile_catalog_update", bundle);
            f27080c.m29893h();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m29879z(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m29850B(this, bigDecimal, currency, bundle, false, null, 16, null);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public C6825t(Context context, String str, C4335a c4335a) {
        this(C6124U.m26122u(context), str, c4335a);
    }
}
