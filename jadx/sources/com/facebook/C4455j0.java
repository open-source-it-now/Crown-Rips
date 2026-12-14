package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6132b;
import p366e3.C6153w;
import p415i1.C6797P;
import p430j3.C7754a;

/* JADX INFO: renamed from: com.facebook.j0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4455j0 {

    /* JADX INFO: renamed from: a */
    public static final C4455j0 f18027a = new C4455j0();

    /* JADX INFO: renamed from: b */
    private static final String f18028b = C4455j0.class.getName();

    /* JADX INFO: renamed from: c */
    private static final AtomicBoolean f18029c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private static final AtomicBoolean f18030d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    private static final a f18031e = new a(true, "com.facebook.sdk.AutoInitEnabled");

    /* JADX INFO: renamed from: f */
    private static final a f18032f = new a(true, "com.facebook.sdk.AutoLogAppEventsEnabled");

    /* JADX INFO: renamed from: g */
    private static final a f18033g = new a(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");

    /* JADX INFO: renamed from: h */
    private static final a f18034h = new a(false, "auto_event_setup_enabled");

    /* JADX INFO: renamed from: i */
    private static final a f18035i = new a(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: renamed from: j */
    private static SharedPreferences f18036j;

    /* JADX INFO: renamed from: com.facebook.j0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f18037a;

        /* JADX INFO: renamed from: b */
        private String f18038b;

        /* JADX INFO: renamed from: c */
        private Boolean f18039c;

        /* JADX INFO: renamed from: d */
        private long f18040d;

        public a(boolean z10, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f18037a = z10;
            this.f18038b = key;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m19830a() {
            return this.f18037a;
        }

        /* JADX INFO: renamed from: b */
        public final String m19831b() {
            return this.f18038b;
        }

        /* JADX INFO: renamed from: c */
        public final long m19832c() {
            return this.f18040d;
        }

        /* JADX INFO: renamed from: d */
        public final Boolean m19833d() {
            return this.f18039c;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m19834e() {
            Boolean bool = this.f18039c;
            return bool != null ? bool.booleanValue() : this.f18037a;
        }

        /* JADX INFO: renamed from: f */
        public final void m19835f(long j10) {
            this.f18040d = j10;
        }

        /* JADX INFO: renamed from: g */
        public final void m19836g(Boolean bool) {
            this.f18039c = bool;
        }
    }

    private C4455j0() {
    }

    /* JADX INFO: renamed from: b */
    private final boolean m19808b() {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            Map mapM25900g = C6105A.m25900g();
            if (mapM25900g != null && !mapM25900g.isEmpty()) {
                Boolean bool = (Boolean) mapM25900g.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) mapM25900g.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean boolM19809c = m19809c();
                if (boolM19809c != null) {
                    return boolM19809c.booleanValue();
                }
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return true;
            }
            return f18032f.m19834e();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private final Boolean m19809c() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Boolean boolM19824r = m19824r();
            if (boolM19824r != null) {
                return boolM19824r;
            }
            Boolean boolM19819m = m19819m();
            if (boolM19819m != null) {
                return boolM19819m;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Boolean m19810d() {
        if (C7754a.m33777c(C4455j0.class)) {
            return null;
        }
        try {
            f18027a.m19817k();
            SharedPreferences sharedPreferences = f18036j;
            if (sharedPreferences == null) {
                Intrinsics.m34635t("userSettingPref");
                sharedPreferences = null;
            }
            if (!sharedPreferences.contains("com.facebook.sdk.AddToMessagingCustomerBaseForWhatsApp")) {
                return null;
            }
            SharedPreferences sharedPreferences2 = f18036j;
            if (sharedPreferences2 == null) {
                Intrinsics.m34635t("userSettingPref");
                sharedPreferences2 = null;
            }
            return Boolean.valueOf(sharedPreferences2.getBoolean("com.facebook.sdk.AddToMessagingCustomerBaseForWhatsApp", false));
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m19811e() {
        if (C7754a.m33777c(C4455j0.class)) {
            return false;
        }
        try {
            f18027a.m19817k();
            return f18033g.m19834e();
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m19812f() {
        if (C7754a.m33777c(C4455j0.class)) {
            return false;
        }
        try {
            f18027a.m19817k();
            return f18031e.m19834e();
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m19813g() {
        if (C7754a.m33777c(C4455j0.class)) {
            return false;
        }
        try {
            C4455j0 c4455j0 = f18027a;
            c4455j0.m19817k();
            return c4455j0.m19808b();
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m19814h() {
        if (C7754a.m33777c(C4455j0.class)) {
            return false;
        }
        try {
            f18027a.m19817k();
            return f18034h.m19834e();
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m19815i() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            a aVar = f18034h;
            m19825s(aVar);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.m19833d() == null || jCurrentTimeMillis - aVar.m19832c() >= 604800000) {
                aVar.m19836g(null);
                aVar.m19835f(0L);
                if (f18030d.compareAndSet(false, true)) {
                    C4322M.m19022u().execute(new Runnable() { // from class: com.facebook.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4455j0.m19816j(jCurrentTimeMillis);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m19816j(long j10) {
        C6153w c6153wM25914v;
        if (C7754a.m33777c(C4455j0.class)) {
            return;
        }
        try {
            if (f18033g.m19834e() && (c6153wM25914v = C6105A.m25914v(C4322M.m19015n(), false)) != null && c6153wM25914v.m26340d()) {
                C6132b c6132bM26229e = C6132b.f23234f.m26229e(C4322M.m19014m());
                String strM26219h = (c6132bM26229e == null || c6132bM26229e.m26219h() == null) ? null : c6132bM26229e.m26219h();
                if (strM26219h != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("advertiser_id", strM26219h);
                    bundle.putString("fields", "auto_event_setup_enabled");
                    C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(null, "app", null);
                    c4326qM19111x.m19056J(bundle);
                    JSONObject jSONObjectM19159c = c4326qM19111x.m19059k().m19159c();
                    if (jSONObjectM19159c != null) {
                        a aVar = f18034h;
                        aVar.m19836g(Boolean.valueOf(jSONObjectM19159c.optBoolean("auto_event_setup_enabled", false)));
                        aVar.m19835f(j10);
                        f18027a.m19829w(aVar);
                    }
                }
            }
            f18030d.set(false);
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m19817k() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (C4322M.m18979J() && f18029c.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext()\n…GS, Context.MODE_PRIVATE)");
                f18036j = sharedPreferences;
                m19818l(f18032f, f18033g, f18031e);
                m19815i();
                m19823q();
                m19822p();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m19818l(a... aVarArr) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            for (a aVar : aVarArr) {
                if (aVar == f18034h) {
                    m19815i();
                } else if (aVar.m19833d() == null) {
                    m19825s(aVar);
                    if (aVar.m19833d() == null) {
                        m19820n(aVar);
                    }
                } else {
                    m19829w(aVar);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: m */
    private final Boolean m19819m() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            m19828v();
            try {
                Context contextM19014m = C4322M.m19014m();
                ApplicationInfo applicationInfo = contextM19014m.getPackageManager().getApplicationInfo(contextM19014m.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    a aVar = f18032f;
                    if (bundle.containsKey(aVar.m19831b())) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.m19831b()));
                    }
                }
            } catch (PackageManager.NameNotFoundException e10) {
                C6124U.m26103k0(f18028b, e10);
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m19820n(a aVar) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m19828v();
            try {
                Context contextM19014m = C4322M.m19014m();
                ApplicationInfo applicationInfo = contextM19014m.getPackageManager().getApplicationInfo(contextM19014m.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(aVar.m19831b())) {
                    return;
                }
                aVar.m19836g(Boolean.valueOf(applicationInfo.metaData.getBoolean(aVar.m19831b(), aVar.m19830a())));
                return;
            } catch (PackageManager.NameNotFoundException e10) {
                C6124U.m26103k0(f18028b, e10);
                return;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
        C7754a.m33776b(th, this);
    }

    /* JADX INFO: renamed from: o */
    public static final void m19821o() {
        if (C7754a.m33777c(C4455j0.class)) {
            return;
        }
        try {
            Context contextM19014m = C4322M.m19014m();
            ApplicationInfo applicationInfo = contextM19014m.getPackageManager().getApplicationInfo(contextM19014m.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            C6797P c6797p = new C6797P(contextM19014m);
            Bundle bundle2 = new Bundle();
            if (!C6124U.m26078W()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                Log.w(f18028b, "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            c6797p.m29720d("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m19822p() {
        int i10;
        int i11;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (f18029c.get() && C4322M.m18979J()) {
                Context contextM19014m = C4322M.m19014m();
                int i12 = (f18031e.m19834e() ? 1 : 0) | ((f18032f.m19834e() ? 1 : 0) << 1) | ((f18033g.m19834e() ? 1 : 0) << 2) | ((f18035i.m19834e() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f18036j;
                SharedPreferences sharedPreferences2 = null;
                if (sharedPreferences == null) {
                    Intrinsics.m34635t("userSettingPref");
                    sharedPreferences = null;
                }
                int i13 = 0;
                int i14 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i14 != i12) {
                    SharedPreferences sharedPreferences3 = f18036j;
                    if (sharedPreferences3 == null) {
                        Intrinsics.m34635t("userSettingPref");
                    } else {
                        sharedPreferences2 = sharedPreferences3;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i12).apply();
                    try {
                        ApplicationInfo applicationInfo = contextM19014m.getPackageManager().getApplicationInfo(contextM19014m.getPackageName(), 128);
                        Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i11 = 0;
                            i10 = 0;
                            while (i13 < 4) {
                                try {
                                    i10 |= (applicationInfo.metaData.containsKey(strArr[i13]) ? 1 : 0) << i13;
                                    i11 |= (applicationInfo.metaData.getBoolean(strArr[i13], zArr[i13]) ? 1 : 0) << i13;
                                    i13++;
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i13 = i11;
                                    i11 = i13;
                                    i13 = i10;
                                    C6797P c6797p = new C6797P(contextM19014m);
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("usage", i13);
                                    bundle.putInt("initial", i11);
                                    bundle.putInt("previous", i14);
                                    bundle.putInt("current", i12);
                                    c6797p.m29718b(bundle);
                                }
                            }
                            i13 = i10;
                        } else {
                            i11 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i10 = 0;
                    }
                    C6797P c6797p2 = new C6797P(contextM19014m);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("usage", i13);
                    bundle2.putInt("initial", i11);
                    bundle2.putInt("previous", i14);
                    bundle2.putInt("current", i12);
                    c6797p2.m29718b(bundle2);
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m19823q() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Context contextM19014m = C4322M.m19014m();
            ApplicationInfo applicationInfo = contextM19014m.getPackageManager().getApplicationInfo(contextM19014m.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w(f18028b, "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (m19811e()) {
                    return;
                }
                Log.w(f18028b, "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: r */
    private static final Boolean m19824r() {
        String str = "";
        if (C7754a.m33777c(C4455j0.class)) {
            return null;
        }
        try {
            f18027a.m19828v();
            try {
                SharedPreferences sharedPreferences = f18036j;
                if (sharedPreferences == null) {
                    Intrinsics.m34635t("userSettingPref");
                    sharedPreferences = null;
                }
                String string = sharedPreferences.getString(f18032f.m19831b(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                }
            } catch (JSONException e10) {
                C6124U.m26103k0(f18028b, e10);
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m19825s(a aVar) {
        String str = "";
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m19828v();
            try {
                SharedPreferences sharedPreferences = f18036j;
                if (sharedPreferences == null) {
                    Intrinsics.m34635t("userSettingPref");
                    sharedPreferences = null;
                }
                String string = sharedPreferences.getString(aVar.m19831b(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    aVar.m19836g(Boolean.valueOf(jSONObject.getBoolean("value")));
                    aVar.m19835f(jSONObject.getLong("last_timestamp"));
                }
            } catch (JSONException e10) {
                C6124U.m26103k0(f18028b, e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m19826t(boolean z10) {
        if (C7754a.m33777c(C4455j0.class)) {
            return;
        }
        try {
            a aVar = f18033g;
            aVar.m19836g(Boolean.valueOf(z10));
            aVar.m19835f(System.currentTimeMillis());
            if (f18029c.get()) {
                f18027a.m19829w(aVar);
            } else {
                f18027a.m19817k();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m19827u(boolean z10) {
        if (C7754a.m33777c(C4455j0.class)) {
            return;
        }
        try {
            a aVar = f18032f;
            aVar.m19836g(Boolean.valueOf(z10));
            aVar.m19835f(System.currentTimeMillis());
            if (f18029c.get()) {
                f18027a.m19829w(aVar);
            } else {
                f18027a.m19817k();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C4455j0.class);
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m19828v() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (f18029c.get()) {
            } else {
                throw new C4323N("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m19829w(a aVar) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m19828v();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", aVar.m19833d());
                jSONObject.put("last_timestamp", aVar.m19832c());
                SharedPreferences sharedPreferences = f18036j;
                if (sharedPreferences == null) {
                    Intrinsics.m34635t("userSettingPref");
                    sharedPreferences = null;
                }
                sharedPreferences.edit().putString(aVar.m19831b(), jSONObject.toString()).apply();
                m19822p();
            } catch (Exception e10) {
                C6124U.m26103k0(f18028b, e10);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
