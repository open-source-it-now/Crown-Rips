package p492o3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC3701j;
import com.facebook.C4322M;
import com.facebook.C5080x;
import com.facebook.C5106z;
import com.facebook.EnumC4458l;
import com.google.firebase.messaging.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p366e3.C6120P;
import p366e3.C6124U;
import p366e3.C6144n;
import p366e3.DialogC6129Z;

/* JADX INFO: renamed from: o3.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8420V extends AbstractC8419U {

    /* JADX INFO: renamed from: f */
    private DialogC6129Z f31952f;

    /* JADX INFO: renamed from: i */
    private String f31953i;

    /* JADX INFO: renamed from: n */
    private final String f31954n;

    /* JADX INFO: renamed from: o */
    private final EnumC4458l f31955o;

    /* JADX INFO: renamed from: p */
    public static final c f31951p = new c(null);
    public static final Parcelable.Creator<C8420V> CREATOR = new b();

    /* JADX INFO: renamed from: o3.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class a extends DialogC6129Z.a {

        /* JADX INFO: renamed from: h */
        private String f31956h;

        /* JADX INFO: renamed from: i */
        private EnumC8441u f31957i;

        /* JADX INFO: renamed from: j */
        private EnumC8407H f31958j;

        /* JADX INFO: renamed from: k */
        private boolean f31959k;

        /* JADX INFO: renamed from: l */
        private boolean f31960l;

        /* JADX INFO: renamed from: m */
        private C8442v.e f31961m;

        /* JADX INFO: renamed from: n */
        public String f31962n;

        /* JADX INFO: renamed from: o */
        public String f31963o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C8420V f31964p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C8420V c8420v, Context context, String applicationId, Bundle parameters, C8442v.e request) {
            super(context, applicationId, "oauth", parameters);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(request, "request");
            this.f31964p = c8420v;
            this.f31956h = "fbconnect://success";
            this.f31957i = EnumC8441u.NATIVE_WITH_FALLBACK;
            this.f31958j = EnumC8407H.FACEBOOK;
            this.f31961m = request;
        }

        @Override // p366e3.DialogC6129Z.a
        /* JADX INFO: renamed from: a */
        public DialogC6129Z mo26183a() {
            Bundle bundleM26187f = m26187f();
            Intrinsics.m34620e(bundleM26187f, "null cannot be cast to non-null type android.os.Bundle");
            String strM36564r = this.f31961m.m36564r();
            boolean z10 = strM36564r == null || strM36564r.length() == 0;
            if (!bundleM26187f.containsKey("redirect_uri")) {
                bundleM26187f.putString("redirect_uri", this.f31956h);
            }
            bundleM26187f.putString("client_id", m26184c());
            bundleM26187f.putString("e2e", m36394j());
            bundleM26187f.putString("response_type", this.f31958j == EnumC8407H.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
            bundleM26187f.putString("return_scopes", "true");
            bundleM26187f.putString("auth_type", m36393i());
            bundleM26187f.putString("login_behavior", this.f31957i.name());
            if (this.f31959k) {
                bundleM26187f.putString("fx_app", this.f31958j.toString());
            }
            if (this.f31960l) {
                bundleM26187f.putString("skip_dedupe", "true");
            }
            if (z10) {
                DialogC6129Z.b bVar = DialogC6129Z.f23197s;
                Context contextM26185d = m26185d();
                Intrinsics.m34620e(contextM26185d, "null cannot be cast to non-null type android.content.Context");
                return bVar.m26193d(contextM26185d, "oauth", bundleM26187f, m26188g(), this.f31958j, m26186e());
            }
            d.a aVar = d.f31965w;
            Context contextM26185d2 = m26185d();
            Intrinsics.m34620e(contextM26185d2, "null cannot be cast to non-null type android.content.Context");
            int iM26188g = m26188g();
            EnumC8407H enumC8407H = this.f31958j;
            DialogC6129Z.d dVarM26186e = m26186e();
            String strM36564r2 = this.f31961m.m36564r();
            Intrinsics.m34619d(strM36564r2);
            return aVar.m36407a(contextM26185d2, "oauth", bundleM26187f, iM26188g, enumC8407H, dVarM26186e, strM36564r2);
        }

        /* JADX INFO: renamed from: i */
        public final String m36393i() {
            String str = this.f31963o;
            if (str != null) {
                return str;
            }
            Intrinsics.m34635t("authType");
            return null;
        }

        /* JADX INFO: renamed from: j */
        public final String m36394j() {
            String str = this.f31962n;
            if (str != null) {
                return str;
            }
            Intrinsics.m34635t("e2e");
            return null;
        }

        /* JADX INFO: renamed from: k */
        public final a m36395k(String authType) {
            Intrinsics.checkNotNullParameter(authType, "authType");
            m36396l(authType);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final void m36396l(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f31963o = str;
        }

        /* JADX INFO: renamed from: m */
        public final a m36397m(String e2e) {
            Intrinsics.checkNotNullParameter(e2e, "e2e");
            m36398n(e2e);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final void m36398n(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f31962n = str;
        }

        /* JADX INFO: renamed from: o */
        public final a m36399o(boolean z10) {
            this.f31959k = z10;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public final a m36400p(boolean z10) {
            this.f31956h = z10 ? "fbconnect://chrome_os_success" : "fbconnect://success";
            return this;
        }

        /* JADX INFO: renamed from: q */
        public final a m36401q(EnumC8441u loginBehavior) {
            Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
            this.f31957i = loginBehavior;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public final a m36402r(EnumC8407H targetApp) {
            Intrinsics.checkNotNullParameter(targetApp, "targetApp");
            this.f31958j = targetApp;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public final a m36403s(boolean z10) {
            this.f31960l = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: o3.V$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8420V createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8420V(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8420V[] newArray(int i10) {
            return new C8420V[i10];
        }
    }

    /* JADX INFO: renamed from: o3.V$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: o3.V$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends DialogC6129Z {

        /* JADX INFO: renamed from: w */
        public static final a f31965w = new a(null);

        /* JADX INFO: renamed from: v */
        private final String f31966v;

        /* JADX INFO: renamed from: o3.V$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {

            /* JADX INFO: renamed from: o3.V$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public /* synthetic */ class C9632a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f31967a;

                static {
                    int[] iArr = new int[EnumC8407H.values().length];
                    try {
                        iArr[EnumC8407H.INSTAGRAM.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f31967a = iArr;
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final DialogC6129Z m36407a(Context context, String str, Bundle bundle, int i10, EnumC8407H targetApp, DialogC6129Z.d dVar, String customRedirectUri) {
                Uri uriM26094g;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(targetApp, "targetApp");
                Intrinsics.checkNotNullParameter(customRedirectUri, "customRedirectUri");
                if (bundle == null) {
                    bundle = new Bundle();
                }
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
                bundle2.putString("client_id", C4322M.m19015n());
                bundle2.putString("sdk", "android-" + C4322M.m18974E());
                if (C9632a.f31967a[targetApp.ordinal()] == 1) {
                    uriM26094g = C6124U.m26094g(C6120P.m26041k(), "oauth/authorize", bundle2);
                } else {
                    uriM26094g = C6124U.m26094g(C6120P.m26032b(), C4322M.m19025x() + "/dialog/" + str, bundle2);
                }
                DialogC6129Z.b bVar = DialogC6129Z.f23197s;
                DialogC6129Z.m26171s(context);
                String string = uriM26094g.toString();
                Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                d dVar2 = new d(context, string, customRedirectUri);
                dVar2.m26174B(dVar);
                return dVar2;
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, String url, String customRedirectUri) {
            super(context, url);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(customRedirectUri, "customRedirectUri");
            this.f31966v = customRedirectUri;
            m26173A(customRedirectUri);
        }

        @Override // p366e3.DialogC6129Z
        /* JADX INFO: renamed from: w */
        public Bundle mo26178w(String str) {
            if (str == null || this.f31966v.length() <= 0 || !StringsKt.m35015K(str, this.f31966v, false, 2, null)) {
                return super.mo26178w(str);
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                getContext().startActivity(intent);
                dismiss();
            } catch (Exception e10) {
                m26180y(new C5080x("Failed to launch custom redirect: " + e10.getMessage(), -1, str));
            }
            return new Bundle();
        }
    }

    /* JADX INFO: renamed from: o3.V$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements DialogC6129Z.d {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8442v.e f31969b;

        e(C8442v.e eVar) {
            this.f31969b = eVar;
        }

        @Override // p366e3.DialogC6129Z.d
        /* JADX INFO: renamed from: a */
        public void mo26195a(Bundle bundle, C5106z c5106z) {
            C8420V.this.m36392w(this.f31969b, bundle, c5106z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8420V(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f31954n = "web_view";
        this.f31955o = EnumC4458l.WEB_VIEW;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: b */
    public void mo36344b() {
        DialogC6129Z dialogC6129Z = this.f31952f;
        if (dialogC6129Z != null) {
            if (dialogC6129Z != null) {
                dialogC6129Z.cancel();
            }
            this.f31952f = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: f */
    public String mo36348f() {
        return this.f31954n;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: i */
    public boolean mo36351i() {
        return true;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: o */
    public int mo36357o(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundleMo36387p = mo36387p(m36388q(request), request);
        e eVar = new e(request);
        String strM36538a = C8442v.f32065s.m36538a();
        this.f31953i = strM36538a;
        m36343a("e2e", strM36538a);
        AbstractActivityC3701j abstractActivityC3701jM36521j = m36346d().m36521j();
        if (abstractActivityC3701jM36521j == null) {
            return 0;
        }
        boolean zM26080Y = C6124U.m26080Y(abstractActivityC3701jM36521j);
        a aVar = new a(this, abstractActivityC3701jM36521j, request.m36548b(), bundleMo36387p, request);
        String str = this.f31953i;
        Intrinsics.m34620e(str, "null cannot be cast to non-null type kotlin.String");
        this.f31952f = aVar.m36397m(str).m36400p(zM26080Y).m36395k(request.m36550d()).m36401q(request.m36559m()).m36402r(request.m36560n()).m36399o(request.m36567u()).m36403s(request.m36546F()).m26189h(eVar).mo26183a();
        C6144n c6144n = new C6144n();
        c6144n.setRetainInstance(true);
        c6144n.m26294q(this.f31952f);
        c6144n.show(abstractActivityC3701jM36521j.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // p492o3.AbstractC8419U
    /* JADX INFO: renamed from: s */
    public EnumC4458l mo36390s() {
        return this.f31955o;
    }

    /* JADX INFO: renamed from: w */
    public final void m36392w(C8442v.e request, Bundle bundle, C5106z c5106z) {
        Intrinsics.checkNotNullParameter(request, "request");
        super.m36391u(request, bundle, c5106z);
    }

    @Override // p492o3.AbstractC8405F, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f31953i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8420V(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f31954n = "web_view";
        this.f31955o = EnumC4458l.WEB_VIEW;
        this.f31953i = source.readString();
    }
}
