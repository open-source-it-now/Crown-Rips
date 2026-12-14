package p492o3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4324O;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.C4469n;
import com.facebook.C5106z;
import com.facebook.EnumC4458l;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p415i1.C6797P;

/* JADX INFO: renamed from: o3.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8405F implements Parcelable {

    /* JADX INFO: renamed from: c */
    public static final a f31852c = new a(null);

    /* JADX INFO: renamed from: a */
    private Map f31853a;

    /* JADX INFO: renamed from: b */
    public C8442v f31854b;

    /* JADX INFO: renamed from: o3.F$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4335a m36358a(Bundle bundle, EnumC4458l enumC4458l, String applicationId) {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Date dateM26129y = C6124U.m26129y(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date dateM26129y2 = C6124U.m26129y(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
                return null;
            }
            return new C4335a(string2, applicationId, string, stringArrayList, null, null, enumC4458l, dateM26129y, new Date(), dateM26129y2, bundle.getString("graph_domain"));
        }

        /* JADX INFO: renamed from: b */
        public final C4335a m36359b(Collection collection, Bundle bundle, EnumC4458l enumC4458l, String applicationId) {
            Collection collectionH;
            ArrayList arrayListH;
            ArrayList arrayListH2;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Date dateM26129y = C6124U.m26129y(bundle, "expires_in", new Date());
            String string = bundle.getString("access_token");
            if (string == null) {
                return null;
            }
            Date dateM26129y2 = C6124U.m26129y(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 == null || string2.length() <= 0) {
                collectionH = collection;
            } else {
                String[] strArr = (String[]) StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                collectionH = CollectionsKt.m34522h(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayListH = null;
            } else {
                String[] strArr2 = (String[]) StringsKt.split$default(string3, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                arrayListH = CollectionsKt.m34522h(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayListH2 = null;
            } else {
                String[] strArr3 = (String[]) StringsKt.split$default(string4, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                arrayListH2 = CollectionsKt.m34522h(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (C6124U.m26091e0(string)) {
                return null;
            }
            return new C4335a(string, applicationId, m36362e(bundle.getString("signed_request")), collectionH, arrayListH, arrayListH2, enumC4458l, dateM26129y, new Date(), dateM26129y2, bundle.getString("graph_domain"));
        }

        /* JADX INFO: renamed from: c */
        public final C4469n m36360c(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new C4469n(string, str);
            } catch (Exception e10) {
                throw new C5106z(e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: d */
        public final C4469n m36361d(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                return null;
            }
            try {
                return new C4469n(string, str);
            } catch (Exception e10) {
                throw new C5106z(e10.getMessage(), e10);
            }
        }

        /* JADX INFO: renamed from: e */
        public final String m36362e(String str) {
            if (str == null || str.length() == 0) {
                throw new C5106z("Authorization response does not contain the signed_request");
            }
            try {
                String[] strArr = (String[]) StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
                if (strArr.length == 2) {
                    byte[] data = Base64.decode(strArr[1], 0);
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    String string = new JSONObject(new String(data, Charsets.UTF_8)).getString("user_id");
                    Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(\"user_id\")");
                    return string;
                }
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            throw new C5106z("Failed to retrieve user_id from signed_request");
        }

        private a() {
        }
    }

    public AbstractC8405F(C8442v loginClient) {
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        m36355m(loginClient);
    }

    /* JADX INFO: renamed from: a */
    protected void m36343a(String str, Object obj) {
        if (this.f31853a == null) {
            this.f31853a = new HashMap();
        }
        Map map = this.f31853a;
        if (map != null) {
        }
    }

    /* JADX INFO: renamed from: c */
    protected String m36345c(String authId) {
        Intrinsics.checkNotNullParameter(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", mo36348f());
            mo36354l(jSONObject);
        } catch (JSONException e10) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e10.getMessage());
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "param.toString()");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final C8442v m36346d() {
        C8442v c8442v = this.f31854b;
        if (c8442v != null) {
            return c8442v;
        }
        Intrinsics.m34635t("loginClient");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final Map m36347e() {
        return this.f31853a;
    }

    /* JADX INFO: renamed from: f */
    public abstract String mo36348f();

    /* JADX INFO: renamed from: g */
    protected String mo36349g() {
        return "fb" + C4322M.m19015n() + "://authorize/";
    }

    /* JADX INFO: renamed from: h */
    protected void m36350h(String str) {
        String strM19015n;
        C8442v.e eVarM36526p = m36346d().m36526p();
        if (eVarM36526p == null || (strM19015n = eVarM36526p.m36548b()) == null) {
            strM19015n = C4322M.m19015n();
        }
        C6797P c6797p = new C6797P(m36346d().m36521j(), strM19015n);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strM19015n);
        c6797p.m29724h("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo36351i() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo36352j(int i10, int i11, Intent intent) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    protected Bundle m36353k(C8442v.e request, Bundle values) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(values, "values");
        String string = values.getString("code");
        if (C6124U.m26091e0(string)) {
            throw new C5106z("No code param found from the request");
        }
        if (string != null) {
            String strMo36349g = mo36349g();
            String strM36553g = request.m36553g();
            if (strM36553g == null) {
                strM36553g = "";
            }
            C4326Q c4326qM36381a = C8411L.m36381a(string, strMo36349g, strM36553g);
            if (c4326qM36381a != null) {
                C4331W c4331wM19059k = c4326qM36381a.m19059k();
                C4306C c4306cM19158b = c4331wM19059k.m19158b();
                if (c4306cM19158b != null) {
                    throw new C4324O(c4306cM19158b, c4306cM19158b.m18946d());
                }
                try {
                    JSONObject jSONObjectM19159c = c4331wM19059k.m19159c();
                    String string2 = jSONObjectM19159c != null ? jSONObjectM19159c.getString("access_token") : null;
                    if (jSONObjectM19159c == null || C6124U.m26091e0(string2)) {
                        throw new C5106z("No access token found from result");
                    }
                    values.putString("access_token", string2);
                    if (jSONObjectM19159c.has("id_token")) {
                        values.putString("id_token", jSONObjectM19159c.getString("id_token"));
                    }
                    return values;
                } catch (JSONException e10) {
                    throw new C5106z("Fail to process code exchange response: " + e10.getMessage());
                }
            }
        }
        throw new C5106z("Failed to create code exchange request");
    }

    /* JADX INFO: renamed from: l */
    public void mo36354l(JSONObject param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    /* JADX INFO: renamed from: m */
    public final void m36355m(C8442v c8442v) {
        Intrinsics.checkNotNullParameter(c8442v, "<set-?>");
        this.f31854b = c8442v;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo36356n() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo36357o(C8442v.e eVar);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        C6124U.m26069M0(dest, this.f31853a);
    }

    protected AbstractC8405F(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Map mapM26128x0 = C6124U.m26128x0(source);
        this.f31853a = mapM26128x0 != null ? AbstractC7944L.m34346v(mapM26128x0) : null;
    }

    /* JADX INFO: renamed from: b */
    public void mo36344b() {
    }
}
