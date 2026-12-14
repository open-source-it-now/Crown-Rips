package p492o3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.Fragment;
import com.facebook.C4305B;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4324O;
import com.facebook.C5106z;
import com.facebook.CustomTabMainActivity;
import com.facebook.EnumC4458l;
import com.google.firebase.messaging.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6109E;
import p366e3.C6124U;
import p366e3.C6136f;
import p366e3.C6137g;

/* JADX INFO: renamed from: o3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8423c extends AbstractC8419U {

    /* JADX INFO: renamed from: r */
    public static boolean f31977r;

    /* JADX INFO: renamed from: f */
    private String f31978f;

    /* JADX INFO: renamed from: i */
    private String f31979i;

    /* JADX INFO: renamed from: n */
    private String f31980n;

    /* JADX INFO: renamed from: o */
    private final String f31981o;

    /* JADX INFO: renamed from: p */
    private final EnumC4458l f31982p;

    /* JADX INFO: renamed from: q */
    public static final b f31976q = new b(null);
    public static final Parcelable.Creator<C8423c> CREATOR = new a();

    /* JADX INFO: renamed from: o3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8423c createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8423c(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8423c[] newArray(int i10) {
            return new C8423c[i10];
        }
    }

    /* JADX INFO: renamed from: o3.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8423c(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f31981o = "custom_tab";
        this.f31982p = EnumC4458l.CHROME_CUSTOM_TAB;
        this.f31979i = C6124U.m26120t(20);
        f31977r = false;
        this.f31980n = C6137g.m26256c(m36415z());
    }

    /* JADX INFO: renamed from: A */
    private final void m36409A(String str, final C8442v.e eVar) {
        int i10;
        if (str != null) {
            if (StringsKt.m35015K(str, "fbconnect://cct.", false, 2, null) || StringsKt.m35015K(str, super.mo36349g(), false, 2, null)) {
                Uri uri = Uri.parse(str);
                final Bundle bundleM26115q0 = C6124U.m26115q0(uri.getQuery());
                bundleM26115q0.putAll(C6124U.m26115q0(uri.getFragment()));
                if (!m36411C(bundleM26115q0)) {
                    super.m36391u(eVar, null, new C5106z("Invalid state parameter"));
                    return;
                }
                String string = bundleM26115q0.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                if (string == null) {
                    string = bundleM26115q0.getString("error_type");
                }
                String string2 = bundleM26115q0.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleM26115q0.getString("error_message");
                }
                if (string2 == null) {
                    string2 = bundleM26115q0.getString("error_description");
                }
                String string3 = bundleM26115q0.getString("error_code");
                if (string3 != null) {
                    try {
                        i10 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused) {
                        i10 = -1;
                    }
                } else {
                    i10 = -1;
                }
                if (C6124U.m26091e0(string) && C6124U.m26091e0(string2) && i10 == -1) {
                    if (bundleM26115q0.containsKey("access_token")) {
                        super.m36391u(eVar, bundleM26115q0, null);
                        return;
                    } else {
                        C4322M.m19022u().execute(new Runnable() { // from class: o3.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                C8423c.m36410B(this.f31973a, eVar, bundleM26115q0);
                            }
                        });
                        return;
                    }
                }
                if (string != null && (Intrinsics.m34617b(string, "access_denied") || Intrinsics.m34617b(string, "OAuthAccessDeniedException"))) {
                    super.m36391u(eVar, null, new C4305B());
                } else if (i10 == 4201) {
                    super.m36391u(eVar, null, new C4305B());
                } else {
                    super.m36391u(eVar, null, new C4324O(new C4306C(i10, string, string2), string2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final void m36410B(C8423c this$0, C8442v.e request, Bundle values) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(values, "$values");
        try {
            this$0.m36391u(request, this$0.m36353k(request, values), null);
        } catch (C5106z e10) {
            this$0.m36391u(request, null, e10);
        }
    }

    /* JADX INFO: renamed from: C */
    private final boolean m36411C(Bundle bundle) {
        try {
            String string = bundle.getString("state");
            if (string == null) {
                return false;
            }
            return Intrinsics.m34617b(new JSONObject(string).getString("7_challenge"), this.f31979i);
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    private final String m36413x(String str) {
        return "intent://" + str;
    }

    /* JADX INFO: renamed from: y */
    private final String m36414y() {
        String str = this.f31978f;
        if (str != null) {
            return str;
        }
        String strM26254a = C6137g.m26254a();
        this.f31978f = strM26254a;
        return strM26254a;
    }

    /* JADX INFO: renamed from: z */
    private final String m36415z() {
        return super.mo36349g();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: f */
    public String mo36348f() {
        return this.f31981o;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: g */
    protected String mo36349g() {
        return this.f31980n;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: j */
    public boolean mo36352j(int i10, int i11, Intent intent) {
        if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f17230p, false)) {
            return super.mo36352j(i10, i11, intent);
        }
        if (i10 != 1) {
            return super.mo36352j(i10, i11, intent);
        }
        C8442v.e eVarM36526p = m36346d().m36526p();
        if (eVarM36526p == null) {
            return false;
        }
        if (i11 == -1) {
            m36409A(intent != null ? intent.getStringExtra(CustomTabMainActivity.f17227i) : null, eVarM36526p);
            return true;
        }
        super.m36391u(eVarM36526p, null, new C4305B());
        return false;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: l */
    public void mo36354l(JSONObject param) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
        param.put("7_challenge", this.f31979i);
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: o */
    public int mo36357o(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C8442v c8442vM36346d = m36346d();
        if (mo36349g().length() == 0) {
            return 0;
        }
        Bundle bundleMo36387p = mo36387p(m36388q(request), request);
        if (f31977r) {
            bundleMo36387p.putString("cct_over_app_switch", "1");
        }
        if (C4322M.f17258s) {
            if (request.m36568v()) {
                C8424d.f31983b.m36425c(C6109E.f23120c.m25926a("oauth", bundleMo36387p));
            } else {
                C8424d.f31983b.m36425c(C6136f.f23274b.m26253a("oauth", bundleMo36387p));
            }
        }
        AbstractActivityC3701j abstractActivityC3701jM36521j = c8442vM36346d.m36521j();
        if (abstractActivityC3701jM36521j == null) {
            return 0;
        }
        Intent intent = new Intent(abstractActivityC3701jM36521j, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f17224d, "oauth");
        intent.putExtra(CustomTabMainActivity.f17225e, bundleMo36387p);
        intent.putExtra(CustomTabMainActivity.f17226f, m36414y());
        intent.putExtra(CustomTabMainActivity.f17228n, request.m36560n().toString());
        Fragment fragmentM36523l = c8442vM36346d.m36523l();
        if (fragmentM36523l != null) {
            fragmentM36523l.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // p492o3.AbstractC8419U
    /* JADX INFO: renamed from: p */
    protected Bundle mo36387p(Bundle parameters, C8442v.e request) {
        String strMo36349g;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundleMo36387p = super.mo36387p(parameters, request);
        String strM36564r = request.m36564r();
        if (strM36564r == null || strM36564r.length() == 0) {
            String strM36558l = request.m36558l();
            if (strM36558l == null || strM36558l.length() == 0) {
                strMo36349g = mo36349g();
            } else {
                String strM36558l2 = request.m36558l();
                Intrinsics.m34619d(strM36558l2);
                strMo36349g = m36413x(strM36558l2);
            }
        } else {
            strMo36349g = request.m36564r();
        }
        bundleMo36387p.putString("redirect_uri", strMo36349g);
        return bundleMo36387p;
    }

    @Override // p492o3.AbstractC8419U
    /* JADX INFO: renamed from: r */
    protected String mo36389r() {
        return "chrome_custom_tab";
    }

    @Override // p492o3.AbstractC8419U
    /* JADX INFO: renamed from: s */
    public EnumC4458l mo36390s() {
        return this.f31982p;
    }

    @Override // p492o3.AbstractC8405F, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f31979i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8423c(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f31981o = "custom_tab";
        this.f31982p = EnumC4458l.CHROME_CUSTOM_TAB;
        this.f31979i = source.readString();
        this.f31980n = C6137g.m26256c(m36415z());
    }
}
