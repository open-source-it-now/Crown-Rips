package p366e3;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.C4305B;
import com.facebook.C4322M;
import com.facebook.C5106z;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p430j3.C7754a;
import p492o3.EnumC8407H;
import p492o3.EnumC8425e;

/* JADX INFO: renamed from: e3.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6117M {

    /* JADX INFO: renamed from: a */
    public static final C6117M f23147a;

    /* JADX INFO: renamed from: b */
    private static final String f23148b;

    /* JADX INFO: renamed from: c */
    private static final List f23149c;

    /* JADX INFO: renamed from: d */
    private static final List f23150d;

    /* JADX INFO: renamed from: e */
    private static final Map f23151e;

    /* JADX INFO: renamed from: f */
    private static final AtomicBoolean f23152f;

    /* JADX INFO: renamed from: g */
    private static final Integer[] f23153g;

    /* JADX INFO: renamed from: e3.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends e {
        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ String mo26006c() {
            return (String) m26008g();
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: d */
        public String mo26007d() {
            return "com.facebook.arstudio.player";
        }

        /* JADX INFO: renamed from: g */
        public Void m26008g() {
            return null;
        }
    }

    /* JADX INFO: renamed from: e3.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends e {
        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: c */
        public String mo26006c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: d */
        public String mo26007d() {
            return "com.instagram.android";
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: e */
        public String mo26009e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    /* JADX INFO: renamed from: e3.M$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends e {
        /* JADX INFO: renamed from: g */
        private final boolean m26010g() {
            return C4322M.m19014m().getApplicationInfo().targetSdkVersion >= 30;
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: c */
        public String mo26006c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: d */
        public String mo26007d() {
            return "com.facebook.katana";
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: f */
        public void mo26011f() {
            if (m26010g()) {
                Log.w(C6117M.m25982c(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            }
        }
    }

    /* JADX INFO: renamed from: e3.M$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends e {
        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ String mo26006c() {
            return (String) m26012g();
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: d */
        public String mo26007d() {
            return "com.facebook.orca";
        }

        /* JADX INFO: renamed from: g */
        public Void m26012g() {
            return null;
        }
    }

    /* JADX INFO: renamed from: e3.M$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f {

        /* JADX INFO: renamed from: c */
        public static final a f23155c = new a(null);

        /* JADX INFO: renamed from: a */
        private e f23156a;

        /* JADX INFO: renamed from: b */
        private int f23157b;

        /* JADX INFO: renamed from: e3.M$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final f m26019a(e eVar, int i10) {
                f fVar = new f(null);
                fVar.f23156a = eVar;
                fVar.f23157b = i10;
                return fVar;
            }

            /* JADX INFO: renamed from: b */
            public final f m26020b() {
                f fVar = new f(null);
                fVar.f23157b = -1;
                return fVar;
            }

            private a() {
            }
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final e m26017c() {
            return this.f23156a;
        }

        /* JADX INFO: renamed from: d */
        public final int m26018d() {
            return this.f23157b;
        }

        private f() {
        }
    }

    /* JADX INFO: renamed from: e3.M$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g extends e {
        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: c */
        public String mo26006c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // p366e3.C6117M.e
        /* JADX INFO: renamed from: d */
        public String mo26007d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        C6117M c6117m = new C6117M();
        f23147a = c6117m;
        f23148b = C6117M.class.getName();
        f23149c = c6117m.m25985f();
        f23150d = c6117m.m25984e();
        f23151e = c6117m.m25983d();
        f23152f = new AtomicBoolean(false);
        f23153g = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    private C6117M() {
    }

    /* JADX INFO: renamed from: A */
    public static final Bundle m25970A(Intent intent) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return !m25974E(m25971B(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static final int m25971B(Intent intent) {
        if (C7754a.m33777c(C6117M.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return 0;
        }
    }

    /* JADX INFO: renamed from: C */
    public static final Bundle m25972C(Intent resultIntent) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
            int iM25971B = m25971B(resultIntent);
            Bundle extras = resultIntent.getExtras();
            if (m25974E(iM25971B) && extras != null) {
                return extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
            }
            return extras;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m25973D(Intent resultIntent) {
        if (C7754a.m33777c(C6117M.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
            Bundle bundleM25998s = m25998s(resultIntent);
            return bundleM25998s != null ? bundleM25998s.containsKey(Constants.IPC_BUNDLE_KEY_SEND_ERROR) : resultIntent.hasExtra("com.facebook.platform.status.ERROR_TYPE");
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m25974E(int i10) {
        if (C7754a.m33777c(C6117M.class)) {
            return false;
        }
        try {
            return AbstractC7967j.m34436C(f23153g, Integer.valueOf(i10)) && i10 >= 20140701;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: F */
    public static final void m25975F(Intent intent, String str, String str2, int i10, Bundle bundle) {
        if (C7754a.m33777c(C6117M.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            String strM19015n = C4322M.m19015n();
            String strM19016o = C4322M.m19016o();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i10).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", strM19015n);
            if (!m25974E(i10)) {
                intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
                if (!C6124U.m26091e0(strM19016o)) {
                    intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", strM19016o);
                }
                if (bundle != null) {
                    intent.putExtras(bundle);
                    return;
                }
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", str);
            C6124U.m26121t0(bundle2, "app_name", strM19016o);
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
        }
    }

    /* JADX INFO: renamed from: G */
    public static final void m25976G() {
        if (C7754a.m33777c(C6117M.class)) {
            return;
        }
        try {
            if (f23152f.compareAndSet(false, true)) {
                C4322M.m19022u().execute(new Runnable() { // from class: e3.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6117M.m25977H();
                    }
                });
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final void m25977H() {
        if (C7754a.m33777c(C6117M.class)) {
            return;
        }
        try {
            try {
                Iterator it = f23149c.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).m26013a(true);
                }
                f23152f.set(false);
            } catch (Throwable th) {
                f23152f.set(false);
                throw th;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, C6117M.class);
        }
    }

    /* JADX INFO: renamed from: I */
    public static final Intent m25978I(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveActivity;
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (intent == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
                return null;
            }
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "resolveInfo.activityInfo.packageName");
            if (C6146p.m26303a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: J */
    public static final Intent m25979J(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveService;
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (intent == null || (resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
                return null;
            }
            String str = resolveInfoResolveService.serviceInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "resolveInfo.serviceInfo.packageName");
            if (C6146p.m26303a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ TreeSet m25981b(C6117M c6117m, e eVar) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            return c6117m.m25997r(eVar);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ String m25982c() {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            return f23148b;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final Map m25983d() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d());
            List list = f23149c;
            map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
            map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
            map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
            map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
            map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.CAMERA_EFFECT", f23150d);
            map.put("com.facebook.platform.action.request.SHARE_STORY", list);
            return map;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final List m25984e() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ArrayList arrayListH = CollectionsKt.m34522h(new a());
            arrayListH.addAll(m25985f());
            return arrayListH;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private final List m25985f() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return CollectionsKt.m34522h(new c(), new g());
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private final String m25986g(String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return "intent://" + str;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private final Uri m25987h(e eVar) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + eVar.mo26007d() + ".provider.PlatformProvider/versions");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)");
            return uri;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final int m25988i(TreeSet treeSet, int i10, int[] versionSpec) {
        if (C7754a.m33777c(C6117M.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(versionSpec, "versionSpec");
            if (treeSet == null) {
                return -1;
            }
            int length = versionSpec.length - 1;
            Iterator itDescendingIterator = treeSet.descendingIterator();
            int iMax = -1;
            while (itDescendingIterator.hasNext()) {
                Integer fbAppVersion = (Integer) itDescendingIterator.next();
                Intrinsics.checkNotNullExpressionValue(fbAppVersion, "fbAppVersion");
                iMax = Math.max(iMax, fbAppVersion.intValue());
                while (length >= 0 && versionSpec[length] > fbAppVersion.intValue()) {
                    length--;
                }
                if (length < 0) {
                    return -1;
                }
                if (versionSpec[length] == fbAppVersion.intValue()) {
                    if (length % 2 != 0) {
                        break;
                    }
                    return Math.min(iMax, i10);
                }
            }
            return -1;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final Bundle m25989j(C5106z c5106z) {
        if (C7754a.m33777c(C6117M.class) || c5106z == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("error_description", c5106z.toString());
            if (!(c5106z instanceof C4305B)) {
                return bundle;
            }
            bundle.putString("error_type", "UserCanceled");
            return bundle;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final Intent m25990k(Context context, String applicationId, Collection permissions, String e2e, boolean z10, boolean z11, EnumC8425e defaultAudience, String clientState, String authType, String str, boolean z12, boolean z13, boolean z14) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(e2e, "e2e");
            Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
            Intrinsics.checkNotNullParameter(clientState, "clientState");
            Intrinsics.checkNotNullParameter(authType, "authType");
            b bVar = new b();
            return m25978I(context, m25992m(f23147a, bVar, applicationId, permissions, e2e, z11, defaultAudience, clientState, authType, false, str, z12, EnumC8407H.INSTAGRAM, z13, z14, "", null, null, null, null, false, null, null, 3670016, null), bVar);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    private final Intent m25991l(e eVar, String str, Collection collection, String str2, boolean z10, EnumC8425e enumC8425e, String str3, String str4, boolean z11, String str5, boolean z12, EnumC8407H enumC8407H, boolean z13, boolean z14, String str6, String str7, String str8, String str9, String str10, boolean z15, String str11, String str12) {
        String strMo26006c;
        if (C7754a.m33777c(this)) {
            return null;
        }
        if (str11 == null) {
            try {
                strMo26006c = eVar.mo26006c();
                if (strMo26006c == null) {
                    return null;
                }
            } catch (Throwable th) {
                C7754a.m33776b(th, this);
                return null;
            }
        } else {
            strMo26006c = str11;
        }
        Intent intentPutExtra = new Intent().setClassName(eVar.mo26007d(), strMo26006c).putExtra("client_id", str);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent()\n            .se…PP_ID_KEY, applicationId)");
        intentPutExtra.putExtra("facebook_sdk_version", C4322M.m18974E());
        if (!C6124U.m26093f0(collection)) {
            intentPutExtra.putExtra("scope", TextUtils.join(",", collection));
        }
        if (!C6124U.m26091e0(str2)) {
            intentPutExtra.putExtra("e2e", str2);
        }
        intentPutExtra.putExtra("state", str3);
        intentPutExtra.putExtra("response_type", eVar.mo26009e());
        intentPutExtra.putExtra("nonce", str6);
        intentPutExtra.putExtra("return_scopes", "true");
        if (z10) {
            intentPutExtra.putExtra("default_audience", enumC8425e.m36427b());
        }
        intentPutExtra.putExtra("legacy_override", C4322M.m19025x());
        intentPutExtra.putExtra("auth_type", str4);
        if (z11) {
            intentPutExtra.putExtra("fail_on_logged_out", true);
        }
        intentPutExtra.putExtra("messenger_page_id", str5);
        intentPutExtra.putExtra("reset_messenger_state", z12);
        if (z13) {
            intentPutExtra.putExtra("fx_app", enumC8407H.toString());
        }
        if (z14) {
            intentPutExtra.putExtra("skip_dedupe", true);
        }
        if (z15) {
            intentPutExtra.putExtra("force_confirmation", true);
        }
        if (str9 != null && str9.length() != 0) {
            intentPutExtra.putExtra("https_redirect_uri", str9);
        } else if (str10 != null && str10.length() != 0) {
            intentPutExtra.putExtra("intent_uri_package_target", m25986g(str10));
        }
        if (str12 != null && str12.length() != 0) {
            intentPutExtra.putExtra("android_sso_context", str12);
        }
        return intentPutExtra;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ Intent m25992m(C6117M c6117m, e eVar, String str, Collection collection, String str2, boolean z10, EnumC8425e enumC8425e, String str3, String str4, boolean z11, String str5, boolean z12, EnumC8407H enumC8407H, boolean z13, boolean z14, String str6, String str7, String str8, String str9, String str10, boolean z15, String str11, String str12, int i10, Object obj) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            return c6117m.m25991l(eVar, str, collection, str2, z10, enumC8425e, str3, str4, z11, str5, z12, enumC8407H, z13, z14, str6, str7, str8, str9, str10, (i10 & 524288) != 0 ? false : z15, (i10 & 1048576) != 0 ? null : str11, (i10 & 2097152) != 0 ? null : str12);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final Intent m25993n(Context context, String str, String str2, f fVar, Bundle bundle) {
        e eVarM26017c;
        Intent intentM25978I;
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            if (fVar == null || (eVarM26017c = fVar.m26017c()) == null || (intentM25978I = m25978I(context, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(eVarM26017c.mo26007d()).addCategory("android.intent.category.DEFAULT"), eVarM26017c)) == null) {
                return null;
            }
            m25975F(intentM25978I, str, str2, fVar.m26018d(), bundle);
            return intentM25978I;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public static final Intent m25994o(Context context) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            for (e eVar : f23149c) {
                Intent intentM25979J = m25979J(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.mo26007d()).addCategory("android.intent.category.DEFAULT"), eVar);
                if (intentM25979J != null) {
                    return intentM25979J;
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static final Intent m25995p(Intent requestIntent, Bundle bundle, C5106z c5106z) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(requestIntent, "requestIntent");
            UUID uuidM25999t = m25999t(requestIntent);
            if (uuidM25999t == null) {
                return null;
            }
            Intent intent = new Intent();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", m25971B(requestIntent));
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", uuidM25999t.toString());
            if (c5106z != null) {
                bundle2.putBundle(Constants.IPC_BUNDLE_KEY_SEND_ERROR, m25989j(c5106z));
            }
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle != null) {
                intent.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
            }
            return intent;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final List m25996q(Context context, String str, Collection collection, String str2, boolean z10, boolean z11, EnumC8425e enumC8425e, String str3, String str4, boolean z12, String str5, boolean z13, boolean z14, boolean z15, String str6, String str7, String str8, String str9, String str10, boolean z16, String str11) {
        List list;
        List list2 = null;
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            String applicationId = str;
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Collection permissions = collection;
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            String e2e = str2;
            Intrinsics.checkNotNullParameter(e2e, "e2e");
            EnumC8425e defaultAudience = enumC8425e;
            Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
            String clientState = str3;
            Intrinsics.checkNotNullParameter(clientState, "clientState");
            String authType = str4;
            Intrinsics.checkNotNullParameter(authType, "authType");
            List list3 = f23149c;
            ArrayList arrayList = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                list = list2;
                try {
                    Intent intentM25992m = m25992m(f23147a, (e) it.next(), applicationId, permissions, e2e, z11, defaultAudience, clientState, authType, z12, str5, z13, EnumC8407H.FACEBOOK, z14, z15, str6, str7, str8, str9, str10, z16, null, str11, 1048576, null);
                    if (intentM25992m != null) {
                        arrayList2.add(intentM25992m);
                    }
                    applicationId = str;
                    permissions = collection;
                    e2e = str2;
                    defaultAudience = enumC8425e;
                    clientState = str3;
                    authType = str4;
                    arrayList = arrayList2;
                    list2 = list;
                } catch (Throwable th) {
                    th = th;
                    C7754a.m33776b(th, C6117M.class);
                    return list;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            list = list2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[Catch: all -> 0x0091, TryCatch #1 {all -> 0x0091, blocks: (B:5:0x000c, B:39:0x0097, B:40:0x009a, B:34:0x008d), top: B:43:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:53:? A[Catch: all -> 0x0091, SYNTHETIC, TRY_LEAVE, TryCatch #1 {all -> 0x0091, blocks: (B:5:0x000c, B:39:0x0097, B:40:0x009a, B:34:0x008d), top: B:43:0x000c }] */
    /* JADX INFO: renamed from: r */
    private final TreeSet m25997r(e eVar) {
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = C4322M.m19014m().getContentResolver();
            String[] strArr = {"version"};
            Uri uriM25987h = m25987h(eVar);
            try {
                try {
                    providerInfoResolveContentProvider = C4322M.m19014m().getPackageManager().resolveContentProvider(eVar.mo26007d() + ".provider.PlatformProvider", 0);
                } catch (RuntimeException e10) {
                    Log.e(f23148b, "Failed to query content resolver.", e10);
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        try {
                            cursorQuery = contentResolver.query(uriM25987h, strArr, null, null, null);
                        } catch (NullPointerException unused) {
                            Log.e(f23148b, "Failed to query content resolver.");
                            cursorQuery = null;
                        }
                    } catch (IllegalArgumentException unused2) {
                        Log.e(f23148b, "Failed to query content resolver.");
                        cursorQuery = null;
                    } catch (SecurityException unused3) {
                        Log.e(f23148b, "Failed to query content resolver.");
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th2) {
                                cursor = cursorQuery;
                                th = th2;
                                if (cursor != null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (Throwable th4) {
            C7754a.m33776b(th4, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static final Bundle m25998s(Intent intent) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (m25974E(m25971B(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static final UUID m25999t(Intent intent) {
        String stringExtra;
        if (C7754a.m33777c(C6117M.class) || intent == null) {
            return null;
        }
        try {
            if (m25974E(m25971B(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra != null) {
                try {
                    return UUID.fromString(stringExtra);
                } catch (IllegalArgumentException e10) {
                    C6124U.m26107m0(f23148b, "Failed to parse call ID from string: " + stringExtra, e10);
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public static final Bundle m26000u(Intent resultIntent) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(resultIntent, "resultIntent");
            if (!m25973D(resultIntent)) {
                return null;
            }
            Bundle bundleM25998s = m25998s(resultIntent);
            return bundleM25998s != null ? bundleM25998s.getBundle(Constants.IPC_BUNDLE_KEY_SEND_ERROR) : resultIntent.getExtras();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static final C5106z m26001v(Bundle bundle) {
        if (C7754a.m33777c(C6117M.class) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = bundle.getString("error_description");
            if (string2 == null) {
                string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !StringsKt.m35022w(string, "UserCanceled", true)) ? new C5106z(string2) : new C4305B(string2);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static final f m26002w(String action, int[] versionSpec) {
        if (C7754a.m33777c(C6117M.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(versionSpec, "versionSpec");
            List listM = (List) f23151e.get(action);
            if (listM == null) {
                listM = CollectionsKt.m34527m();
            }
            return f23147a.m26003x(listM, versionSpec);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    private final f m26003x(List list, int[] iArr) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            m25976G();
            if (list == null) {
                return f.f23155c.m26020b();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                int iM25988i = m25988i(eVar.m26014b(), m26005z(), iArr);
                if (iM25988i != -1) {
                    return f.f23155c.m26019a(eVar, iM25988i);
                }
            }
            return f.f23155c.m26020b();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static final int m26004y(int i10) {
        if (C7754a.m33777c(C6117M.class)) {
            return 0;
        }
        try {
            return f23147a.m26003x(f23149c, new int[]{i10}).m26018d();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return 0;
        }
    }

    /* JADX INFO: renamed from: z */
    public static final int m26005z() {
        if (C7754a.m33777c(C6117M.class)) {
            return 0;
        }
        try {
            return f23153g[0].intValue();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6117M.class);
            return 0;
        }
    }

    /* JADX INFO: renamed from: e3.M$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        private TreeSet f23154a;

        /* JADX WARN: Code duplicated, block: B:12:0x0012 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:7:0x0009, B:13:0x001a, B:15:0x001e, B:17:0x0024, B:12:0x0012), top: B:22:0x0003 }] */
        /* JADX INFO: renamed from: a */
        public final synchronized void m26013a(boolean z10) {
            if (z10) {
                this.f23154a = C6117M.m25981b(C6117M.f23147a, this);
            } else {
                try {
                    TreeSet treeSet = this.f23154a;
                    if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                        this.f23154a = C6117M.m25981b(C6117M.f23147a, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            TreeSet treeSet2 = this.f23154a;
            if (treeSet2 == null || treeSet2.isEmpty()) {
                mo26011f();
            }
        }

        /* JADX INFO: renamed from: b */
        public final TreeSet m26014b() {
            TreeSet treeSet = this.f23154a;
            if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                m26013a(false);
            }
            return this.f23154a;
        }

        /* JADX INFO: renamed from: c */
        public abstract String mo26006c();

        /* JADX INFO: renamed from: d */
        public abstract String mo26007d();

        /* JADX INFO: renamed from: e */
        public String mo26009e() {
            return "id_token,token,signed_request,graph_domain";
        }

        /* JADX INFO: renamed from: f */
        public void mo26011f() {
        }
    }
}
