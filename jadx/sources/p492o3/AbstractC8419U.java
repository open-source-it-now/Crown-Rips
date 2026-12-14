package p492o3;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.AbstractActivityC3701j;
import com.facebook.C4305B;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4324O;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.EnumC4458l;
import com.google.android.gms.common.Scopes;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;

/* JADX INFO: renamed from: o3.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8419U extends AbstractC8405F {

    /* JADX INFO: renamed from: e */
    public static final a f31949e = new a(null);

    /* JADX INFO: renamed from: d */
    private String f31950d;

    /* JADX INFO: renamed from: o3.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8419U(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
    }

    /* JADX INFO: renamed from: t */
    private final String m36385t() {
        Context contextM36521j = m36346d().m36521j();
        if (contextM36521j == null) {
            contextM36521j = C4322M.m19014m();
        }
        return contextM36521j.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    /* JADX INFO: renamed from: v */
    private final void m36386v(String str) {
        Context contextM36521j = m36346d().m36521j();
        if (contextM36521j == null) {
            contextM36521j = C4322M.m19014m();
        }
        contextM36521j.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
    }

    /* JADX INFO: renamed from: p */
    protected Bundle mo36387p(Bundle parameters, C8442v.e request) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(request, "request");
        String strM36564r = request.m36564r();
        parameters.putString("redirect_uri", (strM36564r == null || strM36564r.length() == 0) ? mo36349g() : request.m36564r());
        if (request.m36568v()) {
            parameters.putString("app_id", request.m36548b());
        } else {
            parameters.putString("client_id", request.m36548b());
        }
        parameters.putString("e2e", C8442v.f32065s.m36538a());
        if (request.m36568v()) {
            parameters.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.m36563q().contains(Scopes.OPEN_ID)) {
                parameters.putString("nonce", request.m36562p());
            }
            parameters.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        parameters.putString("code_challenge", request.m36551e());
        EnumC8421a enumC8421aM36552f = request.m36552f();
        parameters.putString("code_challenge_method", enumC8421aM36552f != null ? enumC8421aM36552f.name() : null);
        parameters.putString("return_scopes", "true");
        parameters.putString("auth_type", request.m36550d());
        parameters.putString("login_behavior", request.m36559m().name());
        parameters.putString("sdk", "android-" + C4322M.m18974E());
        if (mo36389r() != null) {
            parameters.putString("sso", mo36389r());
        }
        parameters.putString("cct_prefetching", C4322M.f17258s ? "1" : "0");
        if (request.m36567u()) {
            parameters.putString("fx_app", request.m36560n().toString());
        }
        if (request.m36546F()) {
            parameters.putString("skip_dedupe", "true");
        }
        if (request.m36557k()) {
            parameters.putString("force_confirmation", "true");
        }
        String strM36547a = request.m36547a();
        if (strM36547a != null && strM36547a.length() != 0) {
            parameters.putString("android_sso_context", request.m36547a());
        }
        if (request.m36561o() != null) {
            parameters.putString("messenger_page_id", request.m36561o());
            parameters.putString("reset_messenger_state", request.m36565s() ? "1" : "0");
        }
        return parameters;
    }

    /* JADX INFO: renamed from: q */
    protected Bundle m36388q(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundle = new Bundle();
        if (!C6124U.m26093f0(request.m36563q())) {
            String strJoin = TextUtils.join(",", request.m36563q());
            bundle.putString("scope", strJoin);
            m36343a("scope", strJoin);
        }
        EnumC8425e enumC8425eM36554h = request.m36554h();
        if (enumC8425eM36554h == null) {
            enumC8425eM36554h = EnumC8425e.NONE;
        }
        bundle.putString("default_audience", enumC8425eM36554h.m36427b());
        bundle.putString("state", m36345c(request.m36549c()));
        C4335a c4335aM19206e = C4335a.f17341r.m19206e();
        String strM19194m = c4335aM19206e != null ? c4335aM19206e.m19194m() : null;
        if (strM19194m == null || !Intrinsics.m34617b(strM19194m, m36385t())) {
            AbstractActivityC3701j abstractActivityC3701jM36521j = m36346d().m36521j();
            if (abstractActivityC3701jM36521j != null) {
                C6124U.m26098i(abstractActivityC3701jM36521j);
            }
            m36343a("access_token", "0");
        } else {
            bundle.putString("access_token", strM19194m);
            m36343a("access_token", "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        bundle.putString("ies", C4322M.m19018q() ? "1" : "0");
        return bundle;
    }

    /* JADX INFO: renamed from: r */
    protected String mo36389r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public abstract EnumC4458l mo36390s();

    /* JADX INFO: renamed from: u */
    public void m36391u(C8442v.e request, Bundle bundle, C5106z c5106z) {
        String strValueOf;
        C8442v.f fVarM36582c;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(request, "request");
        C8442v c8442vM36346d = m36346d();
        this.f31950d = null;
        String strM36564r = request.m36564r();
        if (strM36564r != null && strM36564r.length() != 0 && !Intrinsics.m34617b(request.m36564r(), mo36349g())) {
            if (c5106z instanceof C4305B) {
                c8442vM36346d.m36520h(C8442v.f.f32102o.m36580a(c8442vM36346d.m36526p(), "User canceled log in."));
                return;
            }
            if (c5106z != null) {
                this.f31950d = null;
                String message = c5106z.getMessage();
                if (c5106z instanceof C4324O) {
                    C4306C c4306cM19029c = ((C4324O) c5106z).m19029c();
                    strValueOf2 = String.valueOf(c4306cM19029c.m18945c());
                    message = c4306cM19029c.toString();
                } else {
                    strValueOf2 = null;
                }
                c8442vM36346d.m36520h(C8442v.f.f32102o.m36582c(c8442vM36346d.m36526p(), null, message, strValueOf2));
                return;
            }
            return;
        }
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f31950d = bundle.getString("e2e");
            }
            try {
                AbstractC8405F.a aVar = AbstractC8405F.f31852c;
                C4335a c4335aM36359b = aVar.m36359b(request.m36563q(), bundle, mo36390s(), request.m36548b());
                fVarM36582c = C8442v.f.f32102o.m36581b(c8442vM36346d.m36526p(), c4335aM36359b, aVar.m36361d(bundle, request.m36562p()));
                if (c8442vM36346d.m36521j() != null) {
                    try {
                        CookieSyncManager.createInstance(c8442vM36346d.m36521j()).sync();
                    } catch (Exception unused) {
                    }
                    if (c4335aM36359b != null) {
                        m36386v(c4335aM36359b.m19194m());
                    }
                }
            } catch (C5106z e10) {
                fVarM36582c = C8442v.f.c.m36579d(C8442v.f.f32102o, c8442vM36346d.m36526p(), null, e10.getMessage(), null, 8, null);
            }
        } else if (c5106z instanceof C4305B) {
            fVarM36582c = C8442v.f.f32102o.m36580a(c8442vM36346d.m36526p(), "User canceled log in.");
        } else {
            this.f31950d = null;
            String message2 = c5106z != null ? c5106z.getMessage() : null;
            if (c5106z instanceof C4324O) {
                C4306C c4306cM19029c2 = ((C4324O) c5106z).m19029c();
                strValueOf = String.valueOf(c4306cM19029c2.m18945c());
                message2 = c4306cM19029c2.toString();
            } else {
                strValueOf = null;
            }
            fVarM36582c = C8442v.f.f32102o.m36582c(c8442vM36346d.m36526p(), null, message2, strValueOf);
        }
        if (!C6124U.m26091e0(this.f31950d)) {
            m36350h(this.f31950d);
        }
        c8442vM36346d.m36520h(fVarM36582c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8419U(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
