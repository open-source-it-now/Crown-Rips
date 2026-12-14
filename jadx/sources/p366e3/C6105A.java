package p366e3;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC3749j;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p466m1.C8252e;
import p566u1.C9108k;
import p566u1.C9109l;

/* JADX INFO: renamed from: e3.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6105A {

    /* JADX INFO: renamed from: a */
    public static final C6105A f23100a = new C6105A();

    /* JADX INFO: renamed from: b */
    private static final String f23101b = C6105A.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static final List f23102c = CollectionsKt.m34530p("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", "app_events_config.os_version(" + Build.VERSION.RELEASE + ')');

    /* JADX INFO: renamed from: d */
    private static final Map f23103d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private static final AtomicReference f23104e = new AtomicReference(a.NOT_LOADED);

    /* JADX INFO: renamed from: f */
    private static final ConcurrentLinkedQueue f23105f = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: g */
    private static volatile boolean f23106g;

    /* JADX INFO: renamed from: h */
    private static volatile JSONArray f23107h;

    /* JADX INFO: renamed from: e3.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }

    /* JADX INFO: renamed from: e3.A$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo25917a();

        /* JADX INFO: renamed from: b */
        void mo25918b(C6153w c6153w);
    }

    private C6105A() {
    }

    /* JADX INFO: renamed from: d */
    public static final void m25897d(b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        f23105f.add(callback);
        m25901h();
    }

    /* JADX INFO: renamed from: e */
    private final JSONObject m25898e(String str) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f23102c);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(null, "app", null);
        c4326qM19111x.m19052F(true);
        c4326qM19111x.m19056J(bundle);
        JSONObject jSONObjectM19160d = c4326qM19111x.m19059k().m19160d();
        return jSONObjectM19160d == null ? new JSONObject() : jSONObjectM19160d;
    }

    /* JADX INFO: renamed from: f */
    public static final C6153w m25899f(String str) {
        if (str != null) {
            return (C6153w) f23103d.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final Map m25900g() {
        JSONObject jSONObject;
        Context contextM19014m = C4322M.m19014m();
        String strM19015n = C4322M.m19015n();
        C8014J c8014j = C8014J.f30729a;
        String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strM19015n}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        String string = contextM19014m.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(str, null);
        if (!C6124U.m26091e0(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                C6124U.m26103k0("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                return f23100a.m25908p(jSONObject);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final void m25901h() {
        final Context contextM19014m = C4322M.m19014m();
        final String strM19015n = C4322M.m19015n();
        if (C6124U.m26091e0(strM19015n)) {
            f23104e.set(a.ERROR);
            f23100a.m25911s();
            return;
        }
        if (f23103d.containsKey(strM19015n)) {
            f23104e.set(a.SUCCESS);
            f23100a.m25911s();
            return;
        }
        AtomicReference atomicReference = f23104e;
        a aVar = a.NOT_LOADED;
        a aVar2 = a.LOADING;
        if (!AbstractC3749j.m16272a(atomicReference, aVar, aVar2) && !AbstractC3749j.m16272a(atomicReference, a.ERROR, aVar2)) {
            f23100a.m25911s();
            return;
        }
        C8014J c8014j = C8014J.f30729a;
        final String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strM19015n}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        C4322M.m19022u().execute(new Runnable() { // from class: e3.x
            @Override // java.lang.Runnable
            public final void run() {
                C6105A.m25902i(contextM19014m, str, strM19015n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m25902i(Context context, String settingsKey, String applicationId) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(settingsKey, "$settingsKey");
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        C6153w c6153wM25915j = null;
        String string = sharedPreferences.getString(settingsKey, null);
        if (!C6124U.m26091e0(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                C6124U.m26103k0("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                c6153wM25915j = f23100a.m25915j(applicationId, jSONObject);
            }
        }
        C6105A c6105a = f23100a;
        JSONObject jSONObjectM25898e = c6105a.m25898e(applicationId);
        if (jSONObjectM25898e != null) {
            c6105a.m25915j(applicationId, jSONObjectM25898e);
            sharedPreferences.edit().putString(settingsKey, jSONObjectM25898e.toString()).apply();
        }
        if (c6153wM25915j != null) {
            String strM26357u = c6153wM25915j.m26357u();
            if (!f23106g && strM26357u != null && strM26357u.length() > 0) {
                f23106g = true;
                Log.w(f23101b, strM26357u);
            }
        }
        C6152v.m26331n(applicationId, true);
        C9108k.m39183h();
        f23104e.set(f23103d.containsKey(applicationId) ? a.SUCCESS : a.ERROR);
        c6105a.m25911s();
    }

    /* JADX INFO: renamed from: k */
    private final List m25903k(JSONObject jSONObject, String str) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (Intrinsics.m34617b(jSONObject2.getString("key"), "prod_keys")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                    if (Intrinsics.m34617b(jSONObject3.getString("key"), str)) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i12 = 0; i12 < length3; i12++) {
                            arrayList.add(jSONArray3.getJSONObject(i12).getString("value"));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(arrayList);
                        return arrayList2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private final ArrayList m25904l(JSONObject jSONObject, boolean z10) {
        JSONArray jSONArray;
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
                return arrayList2;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList3 = null;
        int i10 = 0;
        while (i10 < length) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            String string = jSONObject2.getString("key");
            if ((!Intrinsics.m34617b(string, "prod_keys") || !z10) && (!Intrinsics.m34617b(string, "test_keys") || z10)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                int i11 = 0;
                while (i11 < length2) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                    String string2 = jSONObject3.getString("key");
                    if (Intrinsics.m34617b(string2, "_valueToSum") || Intrinsics.m34617b(string2, "fb_currency")) {
                        arrayList = arrayList2;
                    } else {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList4 = new ArrayList();
                        int length3 = jSONArray3.length();
                        int i12 = 0;
                        while (i12 < length3) {
                            ArrayList arrayList5 = arrayList2;
                            try {
                                arrayList4.add(jSONArray3.getJSONObject(i12).getString("value"));
                                i12++;
                                arrayList2 = arrayList5;
                            } catch (Exception unused2) {
                                return arrayList5;
                            }
                        }
                        arrayList = arrayList2;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(new Pair(string2, arrayList4));
                    }
                    i11++;
                    arrayList2 = arrayList;
                }
            }
            i10++;
            arrayList2 = arrayList2;
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ ArrayList m25905m(C6105A c6105a, JSONObject jSONObject, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c6105a.m25904l(jSONObject, z10);
    }

    /* JADX INFO: renamed from: n */
    private final Long m25906n(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return Long.valueOf(jSONObject.optLong("iap_manual_and_auto_log_dedup_window_millis"));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private final Map m25907o(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                C6153w.b.a aVar = C6153w.b.f23411e;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "dialogConfigData.optJSONObject(i)");
                C6153w.b bVarM26368a = aVar.m26368a(jSONObjectOptJSONObject);
                if (bVarM26368a != null) {
                    String strM26364a = bVarM26368a.m26364a();
                    Map map2 = (Map) map.get(strM26364a);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(strM26364a, map2);
                    }
                    map2.put(bVarM26368a.m26365b(), bVarM26368a);
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: p */
    private final Map m25908p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException e10) {
                C6124U.m26103k0("FacebookSDK", e10);
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException e11) {
                C6124U.m26103k0("FacebookSDK", e11);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: renamed from: q */
    private final JSONArray m25909q(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private final String m25910r(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isNull("vvp_config")) {
            return null;
        }
        return jSONObject.optString("vvp_config", null);
    }

    /* JADX INFO: renamed from: s */
    private final synchronized void m25911s() {
        a aVar = (a) f23104e.get();
        if (a.NOT_LOADED != aVar && a.LOADING != aVar) {
            final C6153w c6153w = (C6153w) f23103d.get(C4322M.m19015n());
            Handler handler = new Handler(Looper.getMainLooper());
            if (a.ERROR == aVar) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f23105f;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    final b bVar = (b) concurrentLinkedQueue.poll();
                    handler.post(new Runnable() { // from class: e3.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            C6105A.m25912t(bVar);
                        }
                    });
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f23105f;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    final b bVar2 = (b) concurrentLinkedQueue2.poll();
                    handler.post(new Runnable() { // from class: e3.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            C6105A.m25913u(bVar2, c6153w);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m25912t(b bVar) {
        bVar.mo25917a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m25913u(b bVar, C6153w c6153w) {
        bVar.mo25918b(c6153w);
    }

    /* JADX INFO: renamed from: v */
    public static final C6153w m25914v(String applicationId, boolean z10) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        if (!z10) {
            Map map = f23103d;
            if (map.containsKey(applicationId)) {
                return (C6153w) map.get(applicationId);
            }
        }
        C6105A c6105a = f23100a;
        C6153w c6153wM25915j = c6105a.m25915j(applicationId, c6105a.m25898e(applicationId));
        if (Intrinsics.m34617b(applicationId, C4322M.m19015n())) {
            f23104e.set(a.SUCCESS);
            c6105a.m25911s();
        }
        return c6153wM25915j;
    }

    /* JADX INFO: renamed from: j */
    public final C6153w m25915j(String applicationId, JSONObject settingsJSON) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(settingsJSON, "settingsJSON");
        JSONArray jSONArrayOptJSONArray = settingsJSON.optJSONArray("android_sdk_error_categories");
        C6145o.a aVar = C6145o.f23295g;
        C6145o c6145oM26301a = aVar.m26301a(jSONArrayOptJSONArray);
        if (c6145oM26301a == null) {
            c6145oM26301a = aVar.m26302b();
        }
        C6145o c6145o = c6145oM26301a;
        int iOptInt = settingsJSON.optInt("app_events_feature_bitmask", 0);
        boolean z10 = (iOptInt & 8) != 0;
        boolean z11 = (iOptInt & 16) != 0;
        boolean z12 = (iOptInt & 32) != 0;
        boolean z13 = (iOptInt & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0;
        boolean z14 = (iOptInt & Http2.INITIAL_MAX_FRAME_SIZE) != 0;
        JSONArray jSONArrayOptJSONArray2 = settingsJSON.optJSONArray("auto_event_mapping_android");
        f23107h = jSONArrayOptJSONArray2;
        if (f23107h != null && C6111G.m25936b()) {
            C8252e.m35337c(jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.toString() : null);
        }
        JSONObject jSONObjectOptJSONObject = settingsJSON.optJSONObject("app_events_config");
        boolean zOptBoolean = settingsJSON.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString = settingsJSON.optString("gdpv4_nux_content", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = settingsJSON.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = settingsJSON.optInt("app_events_session_timeout", C9109l.m39191a());
        EnumSet enumSetM26045a = EnumC6121Q.f23174b.m26045a(settingsJSON.optLong("seamless_login"));
        Map mapM25907o = m25907o(settingsJSON.optJSONObject("android_dialog_configs"));
        String strOptString2 = settingsJSON.optString("smart_login_bookmark_icon_url");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString3 = settingsJSON.optString("smart_login_menu_icon_url");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString4 = settingsJSON.optString("sdk_update_message");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        C6153w c6153w = new C6153w(zOptBoolean, strOptString, zOptBoolean2, iOptInt2, enumSetM26045a, mapM25907o, z10, c6145o, strOptString2, strOptString3, z11, z12, jSONArrayOptJSONArray2, strOptString4, z13, z14, settingsJSON.optString("aam_rules"), settingsJSON.optString("suggested_events_setting"), settingsJSON.optString("restrictive_data_filter_params"), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params"), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "maca_rules"), m25908p(settingsJSON), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "blocklist_events"), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "redacted_events"), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "sensitive_params"), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params_schema"), m25909q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params_blocked"), m25910r(settingsJSON.optJSONObject("protected_mode_rules")), m25903k(jSONObjectOptJSONObject, "fb_currency"), m25903k(jSONObjectOptJSONObject, "_valueToSum"), m25905m(this, jSONObjectOptJSONObject, false, 2, null), m25904l(jSONObjectOptJSONObject, true), m25906n(settingsJSON.optJSONObject("app_events_config")));
        f23103d.put(applicationId, c6153w);
        return c6153w;
    }
}
