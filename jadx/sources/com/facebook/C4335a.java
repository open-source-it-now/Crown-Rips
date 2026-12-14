package com.facebook;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p366e3.C6125V;

/* JADX INFO: renamed from: com.facebook.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4335a implements Parcelable {
    public static final Parcelable.Creator<C4335a> CREATOR;

    /* JADX INFO: renamed from: r */
    public static final c f17341r = new c(null);

    /* JADX INFO: renamed from: s */
    private static final Date f17342s;

    /* JADX INFO: renamed from: t */
    private static final Date f17343t;

    /* JADX INFO: renamed from: u */
    private static final Date f17344u;

    /* JADX INFO: renamed from: v */
    private static final EnumC4458l f17345v;

    /* JADX INFO: renamed from: a */
    private final Date f17346a;

    /* JADX INFO: renamed from: b */
    private final Set f17347b;

    /* JADX INFO: renamed from: c */
    private final Set f17348c;

    /* JADX INFO: renamed from: d */
    private final Set f17349d;

    /* JADX INFO: renamed from: e */
    private final String f17350e;

    /* JADX INFO: renamed from: f */
    private final EnumC4458l f17351f;

    /* JADX INFO: renamed from: i */
    private final Date f17352i;

    /* JADX INFO: renamed from: n */
    private final String f17353n;

    /* JADX INFO: renamed from: o */
    private final String f17354o;

    /* JADX INFO: renamed from: p */
    private final Date f17355p;

    /* JADX INFO: renamed from: q */
    private final String f17356q;

    /* JADX INFO: renamed from: com.facebook.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo19198a(C5106z c5106z);

        /* JADX INFO: renamed from: b */
        void mo19199b(C4335a c4335a);
    }

    /* JADX INFO: renamed from: com.facebook.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4335a createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C4335a(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4335a[] newArray(int i10) {
            return new C4335a[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4335a m19202a(C4335a current) {
            Intrinsics.checkNotNullParameter(current, "current");
            return new C4335a(current.m19194m(), current.m19185c(), current.m19195n(), current.m19192k(), current.m19187f(), current.m19188g(), current.m19193l(), new Date(), new Date(), current.m19186e(), null, UserVerificationMethods.USER_VERIFY_ALL, null);
        }

        /* JADX INFO: renamed from: b */
        public final C4335a m19203b(JSONObject jsonObject) throws JSONException {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            if (jsonObject.getInt("version") > 1) {
                throw new C5106z("Unknown AccessToken serialization format.");
            }
            String token = jsonObject.getString("token");
            Date date = new Date(jsonObject.getLong("expires_at"));
            JSONArray permissionsArray = jsonObject.getJSONArray("permissions");
            JSONArray declinedPermissionsArray = jsonObject.getJSONArray("declined_permissions");
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("expired_permissions");
            Date date2 = new Date(jsonObject.getLong("last_refresh"));
            String string = jsonObject.getString("source");
            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(SOURCE_KEY)");
            EnumC4458l enumC4458lValueOf = EnumC4458l.valueOf(string);
            String applicationId = jsonObject.getString("application_id");
            String userId = jsonObject.getString("user_id");
            Date date3 = new Date(jsonObject.optLong("data_access_expiration_time", 0L));
            String strOptString = jsonObject.optString("graph_domain", null);
            Intrinsics.checkNotNullExpressionValue(token, "token");
            Intrinsics.checkNotNullExpressionValue(applicationId, "applicationId");
            Intrinsics.checkNotNullExpressionValue(userId, "userId");
            Intrinsics.checkNotNullExpressionValue(permissionsArray, "permissionsArray");
            List listM26099i0 = C6124U.m26099i0(permissionsArray);
            Intrinsics.checkNotNullExpressionValue(declinedPermissionsArray, "declinedPermissionsArray");
            return new C4335a(token, applicationId, userId, listM26099i0, C6124U.m26099i0(declinedPermissionsArray), jSONArrayOptJSONArray == null ? new ArrayList() : C6124U.m26099i0(jSONArrayOptJSONArray), enumC4458lValueOf, date, date2, date3, strOptString);
        }

        /* JADX INFO: renamed from: c */
        public final C4335a m19204c(Bundle bundle) throws JSONException {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            List listM19207f = m19207f(bundle, "com.facebook.TokenCachingStrategy.Permissions");
            List listM19207f2 = m19207f(bundle, "com.facebook.TokenCachingStrategy.DeclinedPermissions");
            List listM19207f3 = m19207f(bundle, "com.facebook.TokenCachingStrategy.ExpiredPermissions");
            C4333Y.a aVar = C4333Y.f17328c;
            String strM19172a = aVar.m19172a(bundle);
            if (C6124U.m26091e0(strM19172a)) {
                strM19172a = C4322M.m19015n();
            }
            String str = strM19172a;
            String strM19176f = aVar.m19176f(bundle);
            if (strM19176f == null) {
                return null;
            }
            JSONObject jSONObjectM26092f = C6124U.m26092f(strM19176f);
            if (jSONObjectM26092f != null) {
                try {
                    string = jSONObjectM26092f.getString("id");
                } catch (JSONException unused) {
                    return null;
                }
            } else {
                string = null;
            }
            if (str == null || string == null) {
                return null;
            }
            return new C4335a(strM19176f, str, string, listM19207f, listM19207f2, listM19207f3, aVar.m19175e(bundle), aVar.m19173c(bundle), aVar.m19174d(bundle), null, null, UserVerificationMethods.USER_VERIFY_ALL, null);
        }

        /* JADX INFO: renamed from: d */
        public final void m19205d() {
            C4335a c4335aM19862m = C4457k.f18041f.m19871e().m19862m();
            if (c4335aM19862m != null) {
                m19210i(m19202a(c4335aM19862m));
            }
        }

        /* JADX INFO: renamed from: e */
        public final C4335a m19206e() {
            return C4457k.f18041f.m19871e().m19862m();
        }

        /* JADX INFO: renamed from: f */
        public final List m19207f(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
            if (stringArrayList == null) {
                return CollectionsKt.m34527m();
            }
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(stringArrayList));
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "{\n            Collection…Permissions))\n          }");
            return listUnmodifiableList;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m19208g() {
            C4335a c4335aM19862m = C4457k.f18041f.m19871e().m19862m();
            return (c4335aM19862m == null || c4335aM19862m.m19196o()) ? false : true;
        }

        /* JADX INFO: renamed from: h */
        public final void m19209h(a aVar) {
            C4457k.f18041f.m19871e().m19864o(aVar);
        }

        /* JADX INFO: renamed from: i */
        public final void m19210i(C4335a c4335a) {
            C4457k.f18041f.m19871e().m19865y(c4335a);
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17357a;

        static {
            int[] iArr = new int[EnumC4458l.values().length];
            try {
                iArr[EnumC4458l.FACEBOOK_APPLICATION_WEB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4458l.CHROME_CUSTOM_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4458l.WEB_VIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17357a = iArr;
        }
    }

    static {
        Date date = new Date(Long.MAX_VALUE);
        f17342s = date;
        f17343t = date;
        f17344u = new Date();
        f17345v = EnumC4458l.FACEBOOK_APPLICATION_WEB;
        CREATOR = new b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4335a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC4458l enumC4458l, Date date, Date date2, Date date3) {
        this(accessToken, applicationId, userId, collection, collection2, collection3, enumC4458l, date, date2, date3, null, UserVerificationMethods.USER_VERIFY_ALL, null);
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
    }

    /* JADX INFO: renamed from: a */
    private final void m19179a(StringBuilder sb2) {
        sb2.append(" permissions:");
        sb2.append("[");
        sb2.append(TextUtils.join(", ", this.f17347b));
        sb2.append("]");
    }

    /* JADX INFO: renamed from: b */
    private final EnumC4458l m19180b(EnumC4458l enumC4458l, String str) {
        if (str == null || !str.equals("instagram")) {
            return enumC4458l;
        }
        int i10 = d.f17357a[enumC4458l.ordinal()];
        if (i10 == 1) {
            return EnumC4458l.INSTAGRAM_APPLICATION_WEB;
        }
        if (i10 != 2) {
            return i10 != 3 ? enumC4458l : EnumC4458l.INSTAGRAM_WEB_VIEW;
        }
        return EnumC4458l.INSTAGRAM_CUSTOM_CHROME_TAB;
    }

    /* JADX INFO: renamed from: d */
    public static final C4335a m19181d() {
        return f17341r.m19206e();
    }

    /* JADX INFO: renamed from: p */
    public static final void m19182p(a aVar) {
        f17341r.m19209h(aVar);
    }

    /* JADX INFO: renamed from: q */
    public static final void m19183q(C4335a c4335a) {
        f17341r.m19210i(c4335a);
    }

    /* JADX INFO: renamed from: s */
    private final String m19184s() {
        return C4322M.m18981L(EnumC4334Z.INCLUDE_ACCESS_TOKENS) ? this.f17350e : "ACCESS_TOKEN_REMOVED";
    }

    /* JADX INFO: renamed from: c */
    public final String m19185c() {
        return this.f17353n;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final Date m19186e() {
        return this.f17355p;
    }

    public boolean equals(Object obj) {
        boolean zM34617b;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4335a)) {
            return false;
        }
        C4335a c4335a = (C4335a) obj;
        if (Intrinsics.m34617b(this.f17346a, c4335a.f17346a) && Intrinsics.m34617b(this.f17347b, c4335a.f17347b) && Intrinsics.m34617b(this.f17348c, c4335a.f17348c) && Intrinsics.m34617b(this.f17349d, c4335a.f17349d) && Intrinsics.m34617b(this.f17350e, c4335a.f17350e) && this.f17351f == c4335a.f17351f && Intrinsics.m34617b(this.f17352i, c4335a.f17352i) && Intrinsics.m34617b(this.f17353n, c4335a.f17353n) && Intrinsics.m34617b(this.f17354o, c4335a.f17354o) && Intrinsics.m34617b(this.f17355p, c4335a.f17355p)) {
            String str = this.f17356q;
            if (str == null) {
                zM34617b = c4335a.f17356q == null;
            } else {
                zM34617b = Intrinsics.m34617b(str, c4335a.f17356q);
            }
            if (zM34617b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Set m19187f() {
        return this.f17348c;
    }

    /* JADX INFO: renamed from: g */
    public final Set m19188g() {
        return this.f17349d;
    }

    /* JADX INFO: renamed from: h */
    public final Date m19189h() {
        return this.f17346a;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((((((((527 + this.f17346a.hashCode()) * 31) + this.f17347b.hashCode()) * 31) + this.f17348c.hashCode()) * 31) + this.f17349d.hashCode()) * 31) + this.f17350e.hashCode()) * 31) + this.f17351f.hashCode()) * 31) + this.f17352i.hashCode()) * 31) + this.f17353n.hashCode()) * 31) + this.f17354o.hashCode()) * 31) + this.f17355p.hashCode()) * 31;
        String str = this.f17356q;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final String m19190i() {
        return this.f17356q;
    }

    /* JADX INFO: renamed from: j */
    public final Date m19191j() {
        return this.f17352i;
    }

    /* JADX INFO: renamed from: k */
    public final Set m19192k() {
        return this.f17347b;
    }

    /* JADX INFO: renamed from: l */
    public final EnumC4458l m19193l() {
        return this.f17351f;
    }

    /* JADX INFO: renamed from: m */
    public final String m19194m() {
        return this.f17350e;
    }

    /* JADX INFO: renamed from: n */
    public final String m19195n() {
        return this.f17354o;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m19196o() {
        return new Date().after(this.f17346a);
    }

    /* JADX INFO: renamed from: r */
    public final JSONObject m19197r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f17350e);
        jSONObject.put("expires_at", this.f17346a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f17347b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f17348c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f17349d));
        jSONObject.put("last_refresh", this.f17352i.getTime());
        jSONObject.put("source", this.f17351f.name());
        jSONObject.put("application_id", this.f17353n);
        jSONObject.put("user_id", this.f17354o);
        jSONObject.put("data_access_expiration_time", this.f17355p.getTime());
        String str = this.f17356q;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{AccessToken");
        sb2.append(" token:");
        sb2.append(m19184s());
        m19179a(sb2);
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f17346a.getTime());
        dest.writeStringList(new ArrayList(this.f17347b));
        dest.writeStringList(new ArrayList(this.f17348c));
        dest.writeStringList(new ArrayList(this.f17349d));
        dest.writeString(this.f17350e);
        dest.writeString(this.f17351f.name());
        dest.writeLong(this.f17352i.getTime());
        dest.writeString(this.f17353n);
        dest.writeString(this.f17354o);
        dest.writeLong(this.f17355p.getTime());
        dest.writeString(this.f17356q);
    }

    public /* synthetic */ C4335a(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC4458l enumC4458l, Date date, Date date2, Date date3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, collection, collection2, collection3, enumC4458l, date, date2, date3, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "facebook" : str4);
    }

    public C4335a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC4458l enumC4458l, Date date, Date date2, Date date3, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        C6125V.m26146j(accessToken, "accessToken");
        C6125V.m26146j(applicationId, "applicationId");
        C6125V.m26146j(userId, "userId");
        this.f17346a = date == null ? f17343t : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(if (perm…missions) else HashSet())");
        this.f17347b = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f17348c = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(\n       …missions) else HashSet())");
        this.f17349d = setUnmodifiableSet3;
        this.f17350e = accessToken;
        this.f17351f = m19180b(enumC4458l == null ? f17345v : enumC4458l, str);
        this.f17352i = date2 == null ? f17344u : date2;
        this.f17353n = applicationId;
        this.f17354o = userId;
        this.f17355p = (date3 == null || date3.getTime() == 0) ? f17343t : date3;
        this.f17356q = str == null ? "facebook" : str;
    }

    public C4335a(Parcel parcel) {
        EnumC4458l enumC4458lValueOf;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f17346a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f17347b = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f17348c = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f17349d = setUnmodifiableSet3;
        this.f17350e = C6125V.m26150n(parcel.readString(), "token");
        String string = parcel.readString();
        if (string != null) {
            enumC4458lValueOf = EnumC4458l.valueOf(string);
        } else {
            enumC4458lValueOf = f17345v;
        }
        this.f17351f = enumC4458lValueOf;
        this.f17352i = new Date(parcel.readLong());
        this.f17353n = C6125V.m26150n(parcel.readString(), "applicationId");
        this.f17354o = C6125V.m26150n(parcel.readString(), "userId");
        this.f17355p = new Date(parcel.readLong());
        this.f17356q = parcel.readString();
    }
}
