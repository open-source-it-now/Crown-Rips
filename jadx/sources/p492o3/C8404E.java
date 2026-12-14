package p492o3;

import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.InterfaceC3315d;
import androidx.browser.customtabs.AbstractC3477c;
import com.facebook.C4322M;
import com.facebook.C4335a;
import com.facebook.C4336a0;
import com.facebook.C4469n;
import com.facebook.C5036s;
import com.facebook.C5106z;
import com.facebook.FacebookActivity;
import com.facebook.InterfaceC4473r;
import com.facebook.InterfaceC5078v;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p362e.AbstractC6087a;
import p366e3.C6106B;
import p366e3.C6124U;
import p366e3.C6125V;
import p366e3.C6135e;
import p366e3.C6137g;

/* JADX INFO: renamed from: o3.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8404E {

    /* JADX INFO: renamed from: j */
    public static final b f31831j;

    /* JADX INFO: renamed from: k */
    private static final Set f31832k;

    /* JADX INFO: renamed from: l */
    private static final String f31833l;

    /* JADX INFO: renamed from: m */
    private static volatile C8404E f31834m;

    /* JADX INFO: renamed from: c */
    private final SharedPreferences f31837c;

    /* JADX INFO: renamed from: e */
    private String f31839e;

    /* JADX INFO: renamed from: f */
    private boolean f31840f;

    /* JADX INFO: renamed from: h */
    private boolean f31842h;

    /* JADX INFO: renamed from: i */
    private boolean f31843i;

    /* JADX INFO: renamed from: a */
    private EnumC8441u f31835a = EnumC8441u.NATIVE_WITH_FALLBACK;

    /* JADX INFO: renamed from: b */
    private EnumC8425e f31836b = EnumC8425e.FRIENDS;

    /* JADX INFO: renamed from: d */
    private String f31838d = "rerequest";

    /* JADX INFO: renamed from: g */
    private EnumC8407H f31841g = EnumC8407H.FACEBOOK;

    /* JADX INFO: renamed from: o3.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements InterfaceC8418T {

        /* JADX INFO: renamed from: a */
        private final Activity f31844a;

        public a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f31844a = activity;
        }

        @Override // p492o3.InterfaceC8418T
        /* JADX INFO: renamed from: a */
        public Activity mo36333a() {
            return this.f31844a;
        }

        @Override // p492o3.InterfaceC8418T
        public void startActivityForResult(Intent intent, int i10) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            mo36333a().startActivityForResult(intent, i10);
        }
    }

    /* JADX INFO: renamed from: o3.E$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final Set m36335d() {
            return AbstractC7953V.m34369j("ads_management", "create_event", "rsvp_event");
        }

        /* JADX INFO: renamed from: b */
        public final C8406G m36336b(C8442v.e request, C4335a newToken, C4469n c4469n) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(newToken, "newToken");
            Set setM36563q = request.m36563q();
            Set setX0 = CollectionsKt.m34270X0(CollectionsKt.m34285g0(newToken.m19192k()));
            if (request.m36569w()) {
                setX0.retainAll(setM36563q);
            }
            Set setX1 = CollectionsKt.m34270X0(CollectionsKt.m34285g0(setM36563q));
            setX1.removeAll(setX0);
            return new C8406G(newToken, c4469n, setX0, setX1);
        }

        /* JADX INFO: renamed from: c */
        public C8404E m36337c() {
            if (C8404E.f31834m == null) {
                synchronized (this) {
                    C8404E.f31834m = new C8404E();
                    Unit unit = Unit.f30640a;
                }
            }
            C8404E c8404e = C8404E.f31834m;
            if (c8404e != null) {
                return c8404e;
            }
            Intrinsics.m34635t("instance");
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m36338e(String str) {
            if (str != null) {
                return StringsKt.m35015K(str, "publish", false, 2, null) || StringsKt.m35015K(str, "manage", false, 2, null) || C8404E.f31832k.contains(str);
            }
            return false;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: o3.E$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class c extends AbstractC6087a {

        /* JADX INFO: renamed from: a */
        private InterfaceC4473r f31845a;

        /* JADX INFO: renamed from: b */
        private String f31846b;

        public c(InterfaceC4473r interfaceC4473r, String str) {
            this.f31845a = interfaceC4473r;
            this.f31846b = str;
        }

        @Override // p362e.AbstractC6087a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo16130a(Context context, Collection permissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            C8442v.e eVarM36320j = C8404E.this.m36320j(new C8443w(permissions, null, 2, null));
            String str = this.f31846b;
            if (str != null) {
                eVarM36320j.m36571y(str);
            }
            C8404E.this.m36308y(context, eVarM36320j);
            Intent intentM36323n = C8404E.this.m36323n(eVarM36320j);
            if (C8404E.this.m36292E(intentM36323n)) {
                return intentM36323n;
            }
            C5106z c5106z = new C5106z("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            C8404E.this.m36307q(context, C8442v.f.a.ERROR, null, c5106z, false, eVarM36320j);
            throw c5106z;
        }

        @Override // p362e.AbstractC6087a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InterfaceC4473r.a mo16131c(int i10, Intent intent) {
            C8404E.m36290A(C8404E.this, i10, intent, null, 4, null);
            int iM26250b = C6135e.c.Login.m26250b();
            InterfaceC4473r interfaceC4473r = this.f31845a;
            if (interfaceC4473r != null) {
                interfaceC4473r.mo19980a(iM26250b, i10, intent);
            }
            return new InterfaceC4473r.a(iM26250b, i10, intent);
        }

        /* JADX INFO: renamed from: f */
        public final void m36341f(InterfaceC4473r interfaceC4473r) {
            this.f31845a = interfaceC4473r;
        }
    }

    /* JADX INFO: renamed from: o3.E$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements InterfaceC8418T {

        /* JADX INFO: renamed from: a */
        private final C6106B f31848a;

        /* JADX INFO: renamed from: b */
        private final Activity f31849b;

        public d(C6106B fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.f31848a = fragment;
            this.f31849b = fragment.m25919a();
        }

        @Override // p492o3.InterfaceC8418T
        /* JADX INFO: renamed from: a */
        public Activity mo36333a() {
            return this.f31849b;
        }

        @Override // p492o3.InterfaceC8418T
        public void startActivityForResult(Intent intent, int i10) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.f31848a.m25922d(intent, i10);
        }
    }

    /* JADX INFO: renamed from: o3.E$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e {

        /* JADX INFO: renamed from: a */
        public static final e f31850a = new e();

        /* JADX INFO: renamed from: b */
        private static C8401B f31851b;

        private e() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x000f A[Catch: all -> 0x0008, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:14:0x0013 A[Catch: all -> 0x0008, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:9:0x000c A[DONT_GENERATE] */
        /* JADX WARN: Instruction removed from duplicated block: B:9:0x000c, please report this as an issue */
        /* JADX INFO: renamed from: a */
        public final synchronized C8401B m36342a(Context context) {
            if (context != null) {
                if (context == null) {
                    return null;
                }
                if (f31851b == null) {
                    f31851b = new C8401B(context, C4322M.m19015n());
                }
                return f31851b;
            }
            context = C4322M.m19014m();
            if (context == null) {
                return null;
            }
            if (f31851b == null) {
                f31851b = new C8401B(context, C4322M.m19015n());
            }
            return f31851b;
            throw th;
        }
    }

    static {
        b bVar = new b(null);
        f31831j = bVar;
        f31832k = bVar.m36335d();
        String string = C8404E.class.toString();
        Intrinsics.checkNotNullExpressionValue(string, "LoginManager::class.java.toString()");
        f31833l = string;
    }

    public C8404E() {
        C6125V.m26151o();
        SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.loginManager", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getApplicationContext().…ER, Context.MODE_PRIVATE)");
        this.f31837c = sharedPreferences;
        if (!C4322M.f17258s || C6137g.m26254a() == null) {
            return;
        }
        AbstractC3477c.m14052a(C4322M.m19014m(), "com.android.chrome", new C8424d());
        AbstractC3477c.m14053b(C4322M.m19014m(), C4322M.m19014m().getPackageName());
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ boolean m36290A(C8404E c8404e, int i10, Intent intent, InterfaceC5078v interfaceC5078v, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
        }
        if ((i11 & 4) != 0) {
            interfaceC5078v = null;
        }
        return c8404e.m36332z(i10, intent, interfaceC5078v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final boolean m36291D(C8404E this$0, InterfaceC5078v interfaceC5078v, int i10, Intent intent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.m36332z(i10, intent, interfaceC5078v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final boolean m36292E(Intent intent) {
        return C4322M.m19014m().getPackageManager().resolveActivity(intent, 0) != null;
    }

    /* JADX INFO: renamed from: H */
    private final void m36293H(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f31837c.edit();
        editorEdit.putBoolean("express_login_allowed", z10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: O */
    private final void m36294O(InterfaceC8418T interfaceC8418T, C8442v.e eVar) {
        m36308y(interfaceC8418T.mo36333a(), eVar);
        C6124U.m26105l0(f31833l, "auth_logger_id: " + eVar.m36549c());
        C6135e.f23252b.m26248c(C6135e.c.Login.m26250b(), new C6135e.a() { // from class: o3.D
            @Override // p366e3.C6135e.a
            /* JADX INFO: renamed from: a */
            public final boolean mo26244a(int i10, Intent intent) {
                return C8404E.m36295P(this.f31830a, i10, intent);
            }
        });
        if (m36296Q(interfaceC8418T, eVar)) {
            return;
        }
        C5106z c5106z = new C5106z("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        m36307q(interfaceC8418T.mo36333a(), C8442v.f.a.ERROR, null, c5106z, false, eVar);
        throw c5106z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final boolean m36295P(C8404E this$0, int i10, Intent intent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return m36290A(this$0, i10, intent, null, 4, null);
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m36296Q(InterfaceC8418T interfaceC8418T, C8442v.e eVar) {
        Intent intentM36323n = m36323n(eVar);
        if (!m36292E(intentM36323n)) {
            return false;
        }
        try {
            interfaceC8418T.startActivityForResult(intentM36323n, C8442v.f32065s.m36539b());
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m36305l(C4335a c4335a, C4469n c4469n, C8442v.e eVar, C5106z c5106z, boolean z10, InterfaceC5078v interfaceC5078v) {
        if (c4335a != null) {
            C4335a.f17341r.m19210i(c4335a);
            C4336a0.f17358n.m19223a();
        }
        if (c4469n != null) {
            C4469n.f18140f.m19967a(c4469n);
        }
        if (interfaceC5078v != null) {
            C8406G c8406gM36336b = (c4335a == null || eVar == null) ? null : f31831j.m36336b(eVar, c4335a, c4469n);
            if (z10 || (c8406gM36336b != null && c8406gM36336b.m36365c().isEmpty())) {
                interfaceC5078v.onCancel();
                return;
            }
            if (c5106z != null) {
                interfaceC5078v.mo22012a(c5106z);
            } else {
                if (c4335a == null || c8406gM36336b == null) {
                    return;
                }
                m36293H(true);
                interfaceC5078v.onSuccess(c8406gM36336b);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static C8404E m36306o() {
        return f31831j.m36337c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m36307q(Context context, C8442v.f.a aVar, Map map, Exception exc, boolean z10, C8442v.e eVar) {
        C8401B c8401bM36342a = e.f31850a.m36342a(context);
        if (c8401bM36342a == null) {
            return;
        }
        if (eVar == null) {
            C8401B.m36280l(c8401bM36342a, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z10 ? "1" : "0");
        map2.put("from_sso", "false");
        c8401bM36342a.m36285g(eVar.m36549c(), map2, aVar, map, exc, eVar.m36567u() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m36308y(Context context, C8442v.e eVar) {
        C8401B c8401bM36342a = e.f31850a.m36342a(context);
        if (c8401bM36342a == null || eVar == null) {
            return;
        }
        c8401bM36342a.m36286j(eVar, eVar.m36567u() ? "foa_mobile_login_start" : "fb_mobile_login_start");
    }

    /* JADX INFO: renamed from: B */
    public final void m36309B(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m36294O(new a(activity), m36321k());
    }

    /* JADX INFO: renamed from: C */
    public final void m36310C(InterfaceC4473r interfaceC4473r, final InterfaceC5078v interfaceC5078v) {
        if (!(interfaceC4473r instanceof C6135e)) {
            throw new C5106z("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C6135e) interfaceC4473r).m26243c(C6135e.c.Login.m26250b(), new C6135e.a() { // from class: o3.C
            @Override // p366e3.C6135e.a
            /* JADX INFO: renamed from: a */
            public final boolean mo26244a(int i10, Intent intent) {
                return C8404E.m36291D(this.f31828a, interfaceC5078v, i10, intent);
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public final C8404E m36311F(String authType) {
        Intrinsics.checkNotNullParameter(authType, "authType");
        this.f31838d = authType;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final C8404E m36312G(EnumC8425e defaultAudience) {
        Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
        this.f31836b = defaultAudience;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final C8404E m36313I(boolean z10) {
        this.f31842h = z10;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public final C8404E m36314J(EnumC8441u loginBehavior) {
        Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
        this.f31835a = loginBehavior;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public final C8404E m36315K(EnumC8407H targetApp) {
        Intrinsics.checkNotNullParameter(targetApp, "targetApp");
        this.f31841g = targetApp;
        return this;
    }

    /* JADX INFO: renamed from: L */
    public final C8404E m36316L(String str) {
        this.f31839e = str;
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final C8404E m36317M(boolean z10) {
        this.f31840f = z10;
        return this;
    }

    /* JADX INFO: renamed from: N */
    public final C8404E m36318N(boolean z10) {
        this.f31843i = z10;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final c m36319i(InterfaceC4473r interfaceC4473r, String str) {
        return new c(interfaceC4473r, str);
    }

    /* JADX INFO: renamed from: j */
    protected C8442v.e m36320j(C8443w loginConfig) {
        String strM36584a;
        Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
        EnumC8421a enumC8421a = EnumC8421a.S256;
        try {
            strM36584a = C8411L.m36382b(loginConfig.m36584a(), enumC8421a);
        } catch (C5106z unused) {
            enumC8421a = EnumC8421a.PLAIN;
            strM36584a = loginConfig.m36584a();
        }
        EnumC8421a enumC8421a2 = enumC8421a;
        String str = strM36584a;
        EnumC8441u enumC8441u = this.f31835a;
        Set setY0 = CollectionsKt.m34272Y0(loginConfig.m36586c());
        EnumC8425e enumC8425e = this.f31836b;
        String str2 = this.f31838d;
        String strM19015n = C4322M.m19015n();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        C8442v.e eVar = new C8442v.e(enumC8441u, setY0, enumC8425e, str2, strM19015n, string, this.f31841g, loginConfig.m36585b(), loginConfig.m36584a(), str, enumC8421a2, C4322M.m18973D(), C4322M.m18970A());
        eVar.m36543C(C4335a.f17341r.m19208g());
        eVar.m36541A(this.f31839e);
        eVar.m36544D(this.f31840f);
        eVar.m36572z(this.f31842h);
        eVar.m36545E(this.f31843i);
        AbstractC8435o.a aVar = AbstractC8435o.f32036a;
        String strM36485a = aVar.m36485a();
        if (strM36485a != null) {
            eVar.m36570x(strM36485a);
            aVar.m36486b(null);
        }
        return eVar;
    }

    /* JADX INFO: renamed from: k */
    protected C8442v.e m36321k() {
        EnumC8441u enumC8441u = EnumC8441u.DIALOG_ONLY;
        HashSet hashSet = new HashSet();
        EnumC8425e enumC8425e = this.f31836b;
        String strM19015n = C4322M.m19015n();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        C8442v.e eVar = new C8442v.e(enumC8441u, hashSet, enumC8425e, "reauthorize", strM19015n, string, this.f31841g, null, null, null, null, C4322M.m18973D().toString(), C4322M.m18970A(), 1920, null);
        eVar.m36572z(this.f31842h);
        eVar.m36545E(this.f31843i);
        return eVar;
    }

    /* JADX INFO: renamed from: m */
    public final EnumC8425e m36322m() {
        return this.f31836b;
    }

    /* JADX INFO: renamed from: n */
    protected Intent m36323n(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intent intent = new Intent();
        intent.setClass(C4322M.m19014m(), FacebookActivity.class);
        intent.setAction(request.m36559m().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    /* JADX INFO: renamed from: p */
    public final EnumC8441u m36324p() {
        return this.f31835a;
    }

    /* JADX INFO: renamed from: r */
    public final void m36325r(Activity activity, Collection collection) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m36327t(activity, new C8443w(collection, null, 2, null));
    }

    /* JADX INFO: renamed from: s */
    public final void m36326s(Activity activity, Collection collection, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C8442v.e eVarM36320j = m36320j(new C8443w(collection, null, 2, null));
        if (str != null) {
            eVarM36320j.m36571y(str);
        }
        m36294O(new a(activity), eVarM36320j);
    }

    /* JADX INFO: renamed from: t */
    public final void m36327t(Activity activity, C8443w loginConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loginConfig, "loginConfig");
        if (activity instanceof InterfaceC3315d) {
            Log.w(f31833l, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        m36294O(new a(activity), m36320j(loginConfig));
    }

    /* JADX INFO: renamed from: u */
    public final void m36328u(Fragment fragment, Collection collection, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        m36330w(new C6106B(fragment), collection, str);
    }

    /* JADX INFO: renamed from: v */
    public final void m36329v(androidx.fragment.app.Fragment fragment, Collection collection, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        m36330w(new C6106B(fragment), collection, str);
    }

    /* JADX INFO: renamed from: w */
    public final void m36330w(C6106B fragment, Collection collection, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C8442v.e eVarM36320j = m36320j(new C8443w(collection, null, 2, null));
        if (str != null) {
            eVarM36320j.m36571y(str);
        }
        m36294O(new d(fragment), eVarM36320j);
    }

    /* JADX INFO: renamed from: x */
    public void m36331x() {
        C4335a.f17341r.m19210i(null);
        C4469n.f18140f.m19967a(null);
        C4336a0.f17358n.m19225c(null);
        m36293H(false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX INFO: renamed from: z */
    public boolean m36332z(int i10, Intent intent, InterfaceC5078v interfaceC5078v) {
        C8442v.f.a aVar;
        boolean z10;
        C4335a c4335a;
        C4469n c4469n;
        Map map;
        C8442v.e eVar;
        C4469n c4469n2;
        C8442v.f.a aVar2 = C8442v.f.a.ERROR;
        C5106z c5106z = null;
        boolean z11 = false;
        if (intent != null) {
            intent.setExtrasClassLoader(C8442v.f.class.getClassLoader());
            C8442v.f fVar = (C8442v.f) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (fVar != null) {
                C8442v.e eVar2 = fVar.f32108f;
                C8442v.f.a aVar3 = fVar.f32103a;
                if (i10 != -1) {
                    z11 = i10 == 0;
                    c4335a = null;
                    c4469n2 = null;
                } else if (aVar3 == C8442v.f.a.SUCCESS) {
                    c4335a = fVar.f32104b;
                    c4469n2 = fVar.f32105c;
                } else {
                    c4469n2 = null;
                    c5106z = new C5036s(fVar.f32106d);
                    c4335a = null;
                }
                map = fVar.f32109i;
                eVar = eVar2;
                z10 = z11;
                c4469n = c4469n2;
                aVar = aVar3;
            } else {
                aVar = aVar2;
                c4335a = null;
                c4469n = null;
                map = null;
                eVar = null;
                z10 = false;
            }
        } else if (i10 == 0) {
            aVar = C8442v.f.a.CANCEL;
            z10 = true;
            c4335a = null;
            c4469n = null;
            map = null;
            eVar = null;
        } else {
            aVar = aVar2;
            c4335a = null;
            c4469n = null;
            map = null;
            eVar = null;
            z10 = false;
        }
        if (c5106z == null && c4335a == null && !z10) {
            c5106z = new C5106z("Unexpected call to LoginManager.onActivityResult");
        }
        C5106z c5106z2 = c5106z;
        m36307q(null, aVar, map, c5106z2, true, eVar);
        m36305l(c4335a, c4469n, eVar, c5106z2, z10, interfaceC5078v);
        return true;
    }
}
