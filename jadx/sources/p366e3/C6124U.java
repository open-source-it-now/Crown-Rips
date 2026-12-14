package p366e3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.EnumC4332X;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import p415i1.C6805Y;
import p430j3.C7754a;
import p566u1.C9107j;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: e3.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6124U {

    /* JADX INFO: renamed from: b */
    private static volatile int f23184b;

    /* JADX INFO: renamed from: j */
    private static volatile Locale f23192j;

    /* JADX INFO: renamed from: a */
    public static final C6124U f23183a = new C6124U();

    /* JADX INFO: renamed from: c */
    private static volatile long f23185c = -1;

    /* JADX INFO: renamed from: d */
    private static volatile long f23186d = -1;

    /* JADX INFO: renamed from: e */
    private static volatile long f23187e = -1;

    /* JADX INFO: renamed from: f */
    private static volatile String f23188f = "";

    /* JADX INFO: renamed from: g */
    private static volatile String f23189g = "";

    /* JADX INFO: renamed from: h */
    private static volatile String f23190h = "NoCarrier";

    /* JADX INFO: renamed from: i */
    private static volatile String f23191i = "";

    /* JADX INFO: renamed from: e3.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo19226a(JSONObject jSONObject);

        /* JADX INFO: renamed from: b */
        void mo19227b(C5106z c5106z);
    }

    private C6124U() {
    }

    /* JADX INFO: renamed from: A */
    public static final long m26046A(Uri contentUri) {
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        Cursor cursorQuery = null;
        try {
            cursorQuery = C4322M.m19014m().getContentResolver().query(contentUri, null, null, null, null);
            if (cursorQuery == null) {
                return 0L;
            }
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            long j10 = cursorQuery.getLong(columnIndex);
            cursorQuery.close();
            return j10;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final boolean m26047A0(File file, String str) {
        return Pattern.matches("cpu[0-9]+", str);
    }

    /* JADX INFO: renamed from: B */
    public static final Locale m26048B() {
        Locale localeM26071O = m26071O();
        if (localeM26071O != null) {
            return localeM26071O;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        return locale;
    }

    /* JADX INFO: renamed from: B0 */
    private final void m26049B0(Context context) {
        if (Intrinsics.m34617b(f23190h, "NoCarrier")) {
            try {
                Object systemService = context.getSystemService("phone");
                Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
                Intrinsics.checkNotNullExpressionValue(networkOperatorName, "telephonyManager.networkOperatorName");
                f23190h = networkOperatorName;
            } catch (Exception e10) {
                m26107m0("FacebookSDK", "Failed to refresh carrier name", e10);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private final String m26050C() {
        C4335a c4335aM19206e = C4335a.f17341r.m19206e();
        return (c4335aM19206e == null || c4335aM19206e.m19190i() == null) ? "facebook" : c4335aM19206e.m19190i();
    }

    /* JADX INFO: renamed from: C0 */
    private final void m26051C0(Context context) {
        if (f23185c == -1 || System.currentTimeMillis() - f23185c >= 1800000) {
            f23185c = System.currentTimeMillis();
            m26053D0();
            m26049B0(context);
            m26054E0();
            m26130y0();
        }
    }

    /* JADX INFO: renamed from: D */
    public static final JSONObject m26052D() {
        if (C7754a.m33777c(C6124U.class)) {
            return null;
        }
        try {
            String string = C4322M.m19014m().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
            if (string != null) {
                try {
                    return new JSONObject(string);
                } catch (JSONException e10) {
                    m26107m0("FacebookSDK", "Failed to parse data processing options", e10);
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6124U.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: D0 */
    private final void m26053D0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            Intrinsics.checkNotNullExpressionValue(displayName, "tz.getDisplayName(tz.inD…(Date()), TimeZone.SHORT)");
            f23188f = displayName;
            String id = timeZone.getID();
            Intrinsics.checkNotNullExpressionValue(id, "tz.id");
            f23189g = id;
        } catch (AssertionError unused) {
        } catch (Exception e10) {
            m26107m0("FacebookSDK", "Failed to refresh timezone", e10);
        }
    }

    /* JADX INFO: renamed from: E0 */
    private final void m26054E0() {
        try {
            if (m26118s()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f23186d = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            f23186d = m26104l(f23186d);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: F */
    public static final String m26055F(String str) {
        String strM19023v = C4322M.m19023v();
        if (str != null) {
            if (Intrinsics.m34617b(str, "gaming")) {
                return StringsKt.m35009E(strM19023v, "facebook.com", "fb.gg", false, 4, null);
            }
            if (Intrinsics.m34617b(str, "instagram")) {
                return StringsKt.m35009E(strM19023v, "facebook.com", "instagram.com", false, 4, null);
            }
        }
        return strM19023v;
    }

    /* JADX INFO: renamed from: F0 */
    public static final void m26056F0(Runnable runnable) {
        try {
            C4322M.m19022u().execute(runnable);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: G */
    private final C4326Q m26057G(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", m26070N(m26050C()));
        bundle.putString("access_token", str);
        C4326Q c4326qM19112y = C4326Q.f17270n.m19112y(null, null);
        c4326qM19112y.m19056J(bundle);
        c4326qM19112y.m19055I(EnumC4332X.GET);
        return c4326qM19112y;
    }

    /* JADX INFO: renamed from: G0 */
    public static final void m26058G0(JSONObject params, C6132b c6132b, String str, boolean z10, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C6149s.b bVar = C6149s.b.ServiceUpdateCompliance;
        if (!C6149s.m26313g(bVar)) {
            params.put("anon_id", str);
        }
        params.put("application_tracking_enabled", !z10);
        params.put("advertiser_id_collection_enabled", C4322M.m19013l());
        Boolean boolM19012k = C4322M.m19012k();
        if (boolM19012k != null) {
            params.put("add_to_messaging_customer_base_for_whatsapp", boolM19012k.booleanValue() ? "1" : "0");
        }
        if (c6132b != null) {
            if (C6149s.m26313g(bVar)) {
                f23183a.m26086c(params, c6132b, str, context);
            }
            if (c6132b.m26221j() != null) {
                if (C6149s.m26313g(bVar)) {
                    f23183a.m26088d(params, c6132b, context);
                } else {
                    params.put("attribution", c6132b.m26221j());
                }
            }
            if (c6132b.m26219h() != null) {
                params.put("advertiser_id", c6132b.m26219h());
                params.put("advertiser_tracking_enabled", !c6132b.m26222l());
            }
            if (!c6132b.m26222l()) {
                String strM29755c = C6805Y.m29755c();
                if (strM29755c.length() != 0) {
                    params.put("ud", strM29755c);
                }
            }
            if (c6132b.m26220i() != null) {
                params.put("installer_package", c6132b.m26220i());
            }
        }
        C9107j.a aVar = C9107j.f34242b;
        C9107j c9107jM39174a = aVar.m39174a();
        Object objM39169e = c9107jM39174a != null ? c9107jM39174a.m39169e("campaign_ids") : null;
        if (objM39169e != null) {
            params.put("campaign_ids", objM39169e);
        }
        C9107j c9107jM39174a2 = aVar.m39174a();
        Object objM39169e2 = c9107jM39174a2 != null ? c9107jM39174a2.m39169e("click_id") : null;
        if (objM39169e2 != null) {
            params.put("click_id", objM39169e2);
        }
    }

    /* JADX INFO: renamed from: H */
    public static final void m26059H(final String accessToken, final a callback) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObjectM26029a = C6119O.m26029a(accessToken);
        if (jSONObjectM26029a != null) {
            callback.mo19226a(jSONObjectM26029a);
            return;
        }
        C4326Q.b bVar = new C4326Q.b() { // from class: e3.T
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C6124U.m26061I(callback, accessToken, c4331w);
            }
        };
        C4326Q c4326qM26057G = f23183a.m26057G(accessToken);
        c4326qM26057G.m19051E(bVar);
        c4326qM26057G.m19060l();
    }

    /* JADX INFO: renamed from: H0 */
    public static final void m26060H0(JSONObject params, Context appContext) throws JSONException {
        Locale locale;
        int i10;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        f23183a.m26051C0(appContext);
        String packageName = appContext.getPackageName();
        int i11 = 0;
        int i12 = -1;
        try {
            PackageInfo packageInfo = appContext.getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo == null) {
                return;
            }
            i12 = packageInfo.versionCode;
            f23191i = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONArray.put(packageName);
        jSONArray.put(i12);
        jSONArray.put(f23191i);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = appContext.getResources().getConfiguration().getLocales().get(0);
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        f23192j = locale;
        StringBuilder sb2 = new StringBuilder();
        Locale locale2 = f23192j;
        String language = locale2 != null ? locale2.getLanguage() : null;
        if (language == null) {
            language = "";
        }
        sb2.append(language);
        sb2.append('_');
        Locale locale3 = f23192j;
        String country = locale3 != null ? locale3.getCountry() : null;
        sb2.append(country != null ? country : "");
        jSONArray.put(sb2.toString());
        jSONArray.put(f23188f);
        jSONArray.put(f23190h);
        double d10 = 0.0d;
        try {
            Object systemService = appContext.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getMetrics(displayMetrics);
                int i13 = displayMetrics.widthPixels;
                try {
                    i11 = displayMetrics.heightPixels;
                    d10 = displayMetrics.density;
                } catch (Exception unused3) {
                }
                i10 = i11;
                i11 = i13;
            } else {
                i10 = 0;
            }
        } catch (Exception unused4) {
        }
        jSONArray.put(i11);
        jSONArray.put(i10);
        jSONArray.put(new DecimalFormat("#.##").format(d10));
        jSONArray.put(f23183a.m26131z0());
        jSONArray.put(f23186d);
        jSONArray.put(f23187e);
        jSONArray.put(f23189g);
        params.put("extinfo", jSONArray.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final void m26061I(a callback, String accessToken, C4331W response) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.m19158b() != null) {
            callback.mo19227b(response.m19158b().m18950h());
            return;
        }
        JSONObject jSONObjectM19160d = response.m19160d();
        if (jSONObjectM19160d == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C6119O.m26030b(accessToken, jSONObjectM19160d);
        callback.mo19226a(response.m19160d());
    }

    /* JADX INFO: renamed from: I0 */
    public static final String m26062I0(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return f23183a.m26076U("SHA-1", bytes);
    }

    /* JADX INFO: renamed from: J0 */
    public static final String m26063J0(String str) {
        if (str == null) {
            return null;
        }
        return f23183a.m26075T("SHA-256", str);
    }

    /* JADX INFO: renamed from: K */
    public static final String m26064K(Context context) {
        C6125V.m26149m(context, "context");
        return C4322M.m19015n();
    }

    /* JADX INFO: renamed from: K0 */
    public static final boolean m26065K0(String str, String str2) {
        boolean z10 = str == null || str.length() == 0;
        boolean z11 = str2 == null || str2.length() == 0;
        if (z10 && z11) {
            return true;
        }
        if (z10 || z11) {
            return false;
        }
        return Intrinsics.m34617b(str, str2);
    }

    /* JADX INFO: renamed from: L */
    public static final Method m26066L(Class clazz, String methodName, Class... parameterTypes) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: L0 */
    public static final void m26067L0(Parcel parcel, Map map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    /* JADX INFO: renamed from: M */
    public static final Method m26068M(String className, String methodName, Class... parameterTypes) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        try {
            Class<?> clazz = Class.forName(className);
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            return m26066L(clazz, methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: M0 */
    public static final void m26069M0(Parcel parcel, Map map) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    /* JADX INFO: renamed from: N */
    private final String m26070N(String str) {
        return Intrinsics.m34617b(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name";
    }

    /* JADX INFO: renamed from: O */
    public static final Locale m26071O() {
        try {
            return C4322M.m19014m().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: P */
    public static final Object m26072P(JSONObject jsonObject, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Object objOpt = jsonObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new C5106z("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(str2, objOpt);
        return jSONObject;
    }

    /* JADX INFO: renamed from: Q */
    public static final String m26073Q(Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    private final String m26074S(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNullExpressionValue(digest, "digest");
        for (byte b10 : digest) {
            sb2.append(Integer.toHexString((b10 >> 4) & 15));
            sb2.append(Integer.toHexString(b10 & 15));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    /* JADX INFO: renamed from: T */
    private final String m26075T(String str, String str2) {
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return m26076U(str, bytes);
    }

    /* JADX INFO: renamed from: U */
    private final String m26076U(String str, byte[] bArr) {
        try {
            MessageDigest hash = MessageDigest.getInstance(str);
            Intrinsics.checkNotNullExpressionValue(hash, "hash");
            return m26074S(hash, bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: V */
    public static final Object m26077V(Object obj, Method method, Object... args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: W */
    public static final boolean m26078W() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            C8014J c8014j = C8014J.f30729a;
            String str = String.format("fb%s://applinks", Arrays.copyOf(new Object[]{C4322M.m19015n()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            intent.setData(Uri.parse(str));
            Context contextM19014m = C4322M.m19014m();
            PackageManager packageManager = contextM19014m.getPackageManager();
            String packageName = contextM19014m.getPackageName();
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m34617b(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: X */
    public static final boolean m26079X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        return autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled();
    }

    /* JADX INFO: renamed from: Y */
    public static final boolean m26080Y(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
    }

    /* JADX INFO: renamed from: Z */
    public static final boolean m26081Z(Uri uri) {
        return uri != null && StringsKt.m35022w(FirebaseAnalytics.Param.CONTENT, uri.getScheme(), true);
    }

    /* JADX INFO: renamed from: a0 */
    public static final boolean m26083a0(C4335a c4335a) {
        return c4335a != null && Intrinsics.m34617b(c4335a, C4335a.f17341r.m19206e());
    }

    /* JADX INFO: renamed from: b0 */
    public static final boolean m26085b0() {
        if (C7754a.m33777c(C6124U.class)) {
            return false;
        }
        try {
            JSONObject jSONObjectM26052D = m26052D();
            if (jSONObjectM26052D == null) {
                return false;
            }
            try {
                JSONArray jSONArray = jSONObjectM26052D.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String string = jSONArray.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "options.getString(i)");
                    String lowerCase = string.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                    if (Intrinsics.m34617b(lowerCase, "ldu")) {
                        return true;
                    }
                }
            } catch (Exception e10) {
                m26107m0("FacebookSDK", "Failed to check data processing restriction", e10);
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6124U.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m26086c(JSONObject jSONObject, C6132b c6132b, String str, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !m26089d0(context)) {
            jSONObject.put("anon_id", str);
        } else {
            if (c6132b.m26222l()) {
                return;
            }
            jSONObject.put("anon_id", str);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static final boolean m26087c0(Uri uri) {
        return uri != null && StringsKt.m35022w("file", uri.getScheme(), true);
    }

    /* JADX INFO: renamed from: d */
    private final void m26088d(JSONObject jSONObject, C6132b c6132b, Context context) throws JSONException {
        if (Build.VERSION.SDK_INT < 31 || !m26089d0(context)) {
            jSONObject.put("attribution", c6132b.m26221j());
        } else {
            if (c6132b.m26222l()) {
                return;
            }
            jSONObject.put("attribution", c6132b.m26221j());
        }
    }

    /* JADX INFO: renamed from: d0 */
    private final boolean m26089d0(Context context) {
        Method methodM26068M = m26068M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodM26068M == null) {
            return false;
        }
        Object objM26077V = m26077V(null, methodM26068M, context);
        return (objM26077V instanceof Integer) && Intrinsics.m34617b(objM26077V, 0);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m26090e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return Intrinsics.m34617b(obj, obj2);
    }

    /* JADX INFO: renamed from: e0 */
    public static final boolean m26091e0(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: renamed from: f */
    public static final JSONObject m26092f(String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        JSONObject jSONObjectM26029a = C6119O.m26029a(accessToken);
        if (jSONObjectM26029a != null) {
            return jSONObjectM26029a;
        }
        C4331W c4331wM19059k = f23183a.m26057G(accessToken).m19059k();
        if (c4331wM19059k.m19158b() != null) {
            return null;
        }
        return c4331wM19059k.m19160d();
    }

    /* JADX INFO: renamed from: f0 */
    public static final boolean m26093f0(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public static final Uri m26094g(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri uriBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }

    /* JADX INFO: renamed from: g0 */
    public static final boolean m26095g0(Uri uri) {
        if (uri != null) {
            return StringsKt.m35022w("http", uri.getScheme(), true) || StringsKt.m35022w("https", uri.getScheme(), true) || StringsKt.m35022w("fbstaging", uri.getScheme(), true);
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private final void m26096h(Context context, String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : (String[]) StringsKt.split$default(cookie, new String[]{";"}, false, 0, 6, null).toArray(new String[0])) {
            String[] strArr = (String[]) StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
            if (strArr.length > 0) {
                StringBuilder sb2 = new StringBuilder();
                String str3 = strArr[0];
                int length = str3.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.m34621f(str3.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                sb2.append(str3.subSequence(i10, length + 1).toString());
                sb2.append("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
                cookieManager.setCookie(str, sb2.toString());
            }
        }
        cookieManager.flush();
    }

    /* JADX INFO: renamed from: h0 */
    public static final Set m26097h0(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        HashSet hashSet = new HashSet();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jsonArray.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: i */
    public static final void m26098i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C6124U c6124u = f23183a;
            c6124u.m26096h(context, "facebook.com");
            c6124u.m26096h(context, ".facebook.com");
            c6124u.m26096h(context, "https://facebook.com");
            c6124u.m26096h(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static final List m26099i0(JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(jsonArray.getString(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static final void m26100j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public static final Map m26101j0(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String string = jSONObject.getString(key);
                Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(key)");
                map.put(key, string);
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: k */
    public static final String m26102k(String str, String str2) {
        return m26091e0(str) ? str2 : str;
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m26103k0(String str, Exception exc) {
        if (!C4322M.m18976G() || str == null || exc == null) {
            return;
        }
        Log.d(str, exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    /* JADX INFO: renamed from: l */
    private final long m26104l(double d10) {
        return Math.round(d10 / 1.073741824E9d);
    }

    /* JADX INFO: renamed from: l0 */
    public static final void m26105l0(String str, String str2) {
        if (!C4322M.m18976G() || str == null || str2 == null) {
            return;
        }
        Log.d(str, str2);
    }

    /* JADX INFO: renamed from: m */
    public static final HashSet m26106m(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jSONArray.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
            hashSet.add(string);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: m0 */
    public static final void m26107m0(String str, String str2, Throwable th) {
        if (!C4322M.m18976G() || m26091e0(str)) {
            return;
        }
        Log.d(str, str2, th);
    }

    /* JADX INFO: renamed from: n */
    public static final List m26108n(JSONArray jsonArray) {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        try {
            ArrayList arrayList = new ArrayList();
            int length = jsonArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String string = jsonArray.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static final String m26109n0(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String string = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            string = jSONObject.toString();
        } catch (JSONException unused) {
        }
        Intrinsics.checkNotNullExpressionValue(string, "{\n      try {\n        va…\n        \"\"\n      }\n    }");
        return string;
    }

    /* JADX INFO: renamed from: o */
    public static final Map m26110o(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = jsonObject.names();
        if (jSONArrayNames != null) {
            int length = jSONArrayNames.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArrayNames.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = m26110o((JSONObject) value);
                    }
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    map.put(string, value);
                } catch (JSONException e10) {
                    m26107m0("FacebookSDK", "Failed to convert JSONObject to HashMap", e10);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: o0 */
    public static final String m26111o0(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return f23183a.m26075T("MD5", key);
    }

    /* JADX INFO: renamed from: p */
    public static final Map m26112p(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String strOptString = jsonObject.optString(key);
            if (strOptString != null) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                map.put(key, strOptString);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: p0 */
    public static final boolean m26113p0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m26079X(context);
    }

    /* JADX INFO: renamed from: q */
    public static final int m26114q(InputStream inputStream, OutputStream outputStream) throws IOException {
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            byte[] bArr = new byte[8192];
            int i10 = 0;
            while (true) {
                int i11 = bufferedInputStream.read(bArr);
                if (i11 == -1) {
                    Unit unit = Unit.f30640a;
                    AbstractC9148c.m39313a(bufferedInputStream, null);
                    return i10;
                }
                outputStream.write(bArr, 0, i11);
                i10 += i11;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public static final Bundle m26115q0(String str) {
        Bundle bundle = new Bundle();
        if (!m26091e0(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            for (String str2 : (String[]) StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, null).toArray(new String[0]);
                try {
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), URLDecoder.decode(strArr[1], "UTF-8"));
                    } else if (strArr.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr[0], "UTF-8"), "");
                    }
                } catch (UnsupportedEncodingException e10) {
                    m26103k0("FacebookSDK", e10);
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: r */
    public static final void m26116r(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    /* JADX INFO: renamed from: r0 */
    public static final void m26117r0(Bundle b10, String str, List list) {
        Intrinsics.checkNotNullParameter(b10, "b");
        if (list != null) {
            b10.putString(str, TextUtils.join(",", list));
        }
    }

    /* JADX INFO: renamed from: s */
    private final boolean m26118s() {
        return Intrinsics.m34617b("mounted", Environment.getExternalStorageState());
    }

    /* JADX INFO: renamed from: s0 */
    public static final boolean m26119s0(Bundle bundle, String str, Object obj) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (obj == null) {
            bundle.remove(str);
            return true;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Number) obj).doubleValue());
            return true;
        }
        if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Number) obj).intValue());
            return true;
        }
        if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Number) obj).longValue());
            return true;
        }
        if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        }
        if (obj instanceof JSONArray) {
            bundle.putString(str, ((JSONArray) obj).toString());
            return true;
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        bundle.putString(str, ((JSONObject) obj).toString());
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static final String m26120t(int i10) {
        String string = new BigInteger(i10 * 5, new SecureRandom()).toString(32);
        Intrinsics.checkNotNullExpressionValue(string, "BigInteger(length * 5, r).toString(32)");
        return string;
    }

    /* JADX INFO: renamed from: t0 */
    public static final void m26121t0(Bundle b10, String str, String str2) {
        Intrinsics.checkNotNullParameter(b10, "b");
        if (m26091e0(str2)) {
            return;
        }
        b10.putString(str, str2);
    }

    /* JADX INFO: renamed from: u */
    public static final String m26122u(Context context) {
        if (context == null) {
            return "null";
        }
        if (context == context.getApplicationContext()) {
            return "unknown";
        }
        String simpleName = context.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "{\n      context.javaClass.simpleName\n    }");
        return simpleName;
    }

    /* JADX INFO: renamed from: u0 */
    public static final void m26123u0(Bundle b10, String str, Uri uri) {
        Intrinsics.checkNotNullParameter(b10, "b");
        if (uri != null) {
            m26121t0(b10, str, uri.toString());
        }
    }

    /* JADX INFO: renamed from: v */
    public static final String m26124v(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String strM19016o = C4322M.m19016o();
            if (strM19016o != null) {
                return strM19016o;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 == 0) {
                return applicationInfo.nonLocalizedLabel.toString();
            }
            String string = context.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "context.getString(stringId)");
            return string;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: v0 */
    public static final Map m26125v0(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (string != null && string2 != null) {
                map.put(string, string2);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: w */
    public static final String m26126w() {
        Context contextM19014m = C4322M.m19014m();
        if (contextM19014m == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = contextM19014m.getPackageManager().getPackageInfo(contextM19014m.getPackageName(), 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public static final String m26127w0(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(new BufferedInputStream(inputStream));
        try {
            StringBuilder sb2 = new StringBuilder();
            char[] cArr = new char[2048];
            while (true) {
                int i10 = inputStreamReader.read(cArr);
                if (i10 == -1) {
                    String string = sb2.toString();
                    AbstractC9148c.m39313a(inputStreamReader, null);
                    Intrinsics.checkNotNullExpressionValue(string, "InputStreamReader(buffer…gBuilder.toString()\n    }");
                    return string;
                }
                sb2.append(cArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public static final Map m26128x0(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            map.put(parcel.readString(), parcel.readString());
        }
        return map;
    }

    /* JADX INFO: renamed from: y */
    public static final Date m26129y(Bundle bundle, String str, Date dateBase) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dateBase, "dateBase");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            jLongValue = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return jLongValue == 0 ? new Date(Long.MAX_VALUE) : new Date(dateBase.getTime() + (jLongValue * 1000));
    }

    /* JADX INFO: renamed from: y0 */
    private final void m26130y0() {
        try {
            if (m26118s()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f23187e = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            f23187e = m26104l(f23187e);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: z0 */
    private final int m26131z0() {
        if (f23184b > 0) {
            return f23184b;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FilenameFilter() { // from class: e3.S
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return C6124U.m26047A0(file, str);
                }
            });
            if (fileArrListFiles != null) {
                f23184b = fileArrListFiles.length;
            }
        } catch (Exception e10) {
            m26107m0("FacebookSDK", "Failed to enumerate CPU cores", e10);
        }
        if (f23184b <= 0) {
            f23184b = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return f23184b;
    }

    /* JADX INFO: renamed from: E */
    public final String m26132E() {
        return f23189g;
    }

    /* JADX INFO: renamed from: J */
    public final Locale m26133J() {
        return f23192j;
    }

    /* JADX INFO: renamed from: R */
    public final String m26134R() {
        return f23191i;
    }

    /* JADX INFO: renamed from: x */
    public final long m26135x() {
        return f23187e;
    }

    /* JADX INFO: renamed from: z */
    public final String m26136z() {
        return f23190h;
    }
}
