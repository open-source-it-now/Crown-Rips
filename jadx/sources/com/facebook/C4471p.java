package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.C8031m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p366e3.C6125V;

/* JADX INFO: renamed from: com.facebook.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4471p implements Parcelable {

    /* JADX INFO: renamed from: A */
    public static final b f18148A = new b(null);
    public static final Parcelable.Creator<C4471p> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final String f18149a;

    /* JADX INFO: renamed from: b */
    private final String f18150b;

    /* JADX INFO: renamed from: c */
    private final String f18151c;

    /* JADX INFO: renamed from: d */
    private final String f18152d;

    /* JADX INFO: renamed from: e */
    private final long f18153e;

    /* JADX INFO: renamed from: f */
    private final long f18154f;

    /* JADX INFO: renamed from: i */
    private final String f18155i;

    /* JADX INFO: renamed from: n */
    private final String f18156n;

    /* JADX INFO: renamed from: o */
    private final String f18157o;

    /* JADX INFO: renamed from: p */
    private final String f18158p;

    /* JADX INFO: renamed from: q */
    private final String f18159q;

    /* JADX INFO: renamed from: r */
    private final String f18160r;

    /* JADX INFO: renamed from: s */
    private final String f18161s;

    /* JADX INFO: renamed from: t */
    private final Set f18162t;

    /* JADX INFO: renamed from: u */
    private final String f18163u;

    /* JADX INFO: renamed from: v */
    private final Map f18164v;

    /* JADX INFO: renamed from: w */
    private final Map f18165w;

    /* JADX INFO: renamed from: x */
    private final Map f18166x;

    /* JADX INFO: renamed from: y */
    private final String f18167y;

    /* JADX INFO: renamed from: z */
    private final String f18168z;

    /* JADX INFO: renamed from: com.facebook.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4471p createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C4471p(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4471p[] newArray(int i10) {
            return new C4471p[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m19974a(JSONObject jSONObject, String name) {
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            Intrinsics.checkNotNullParameter(name, "name");
            if (jSONObject.has(name)) {
                return jSONObject.getString(name);
            }
            return null;
        }

        private b() {
        }
    }

    public C4471p(String encodedClaims, String expectedNonce) throws JSONException {
        Intrinsics.checkNotNullParameter(encodedClaims, "encodedClaims");
        Intrinsics.checkNotNullParameter(expectedNonce, "expectedNonce");
        C6125V.m26146j(encodedClaims, "encodedClaims");
        byte[] decodedBytes = Base64.decode(encodedClaims, 8);
        Intrinsics.checkNotNullExpressionValue(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, Charsets.UTF_8));
        if (!m19970a(jSONObject, expectedNonce)) {
            throw new IllegalArgumentException("Invalid claims");
        }
        String string = jSONObject.getString("jti");
        Intrinsics.checkNotNullExpressionValue(string, "jsonObj.getString(JSON_KEY_JIT)");
        this.f18149a = string;
        String string2 = jSONObject.getString("iss");
        Intrinsics.checkNotNullExpressionValue(string2, "jsonObj.getString(JSON_KEY_ISS)");
        this.f18150b = string2;
        String string3 = jSONObject.getString("aud");
        Intrinsics.checkNotNullExpressionValue(string3, "jsonObj.getString(JSON_KEY_AUD)");
        this.f18151c = string3;
        String string4 = jSONObject.getString("nonce");
        Intrinsics.checkNotNullExpressionValue(string4, "jsonObj.getString(JSON_KEY_NONCE)");
        this.f18152d = string4;
        this.f18153e = jSONObject.getLong("exp");
        this.f18154f = jSONObject.getLong("iat");
        String string5 = jSONObject.getString("sub");
        Intrinsics.checkNotNullExpressionValue(string5, "jsonObj.getString(JSON_KEY_SUB)");
        this.f18155i = string5;
        b bVar = f18148A;
        this.f18156n = bVar.m19974a(jSONObject, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f18157o = bVar.m19974a(jSONObject, "given_name");
        this.f18158p = bVar.m19974a(jSONObject, "middle_name");
        this.f18159q = bVar.m19974a(jSONObject, "family_name");
        this.f18160r = bVar.m19974a(jSONObject, Scopes.EMAIL);
        this.f18161s = bVar.m19974a(jSONObject, "picture");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
        this.f18162t = jSONArrayOptJSONArray == null ? null : Collections.unmodifiableSet(C6124U.m26097h0(jSONArrayOptJSONArray));
        this.f18163u = bVar.m19974a(jSONObject, "user_birthday");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
        this.f18164v = jSONObjectOptJSONObject == null ? null : Collections.unmodifiableMap(C6124U.m26110o(jSONObjectOptJSONObject));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
        this.f18165w = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(C6124U.m26112p(jSONObjectOptJSONObject2));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
        this.f18166x = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(C6124U.m26112p(jSONObjectOptJSONObject3)) : null;
        this.f18167y = bVar.m19974a(jSONObject, "user_gender");
        this.f18168z = bVar.m19974a(jSONObject, "user_link");
    }

    /* JADX INFO: renamed from: a */
    private final boolean m19970a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return false;
        }
        String jti = jSONObject.optString("jti");
        Intrinsics.checkNotNullExpressionValue(jti, "jti");
        if (jti.length() == 0) {
            return false;
        }
        try {
            String iss = jSONObject.optString("iss");
            Intrinsics.checkNotNullExpressionValue(iss, "iss");
            if (iss.length() != 0 && (Intrinsics.m34617b(new URL(iss).getHost(), "facebook.com") || Intrinsics.m34617b(new URL(iss).getHost(), "www.facebook.com"))) {
                String aud = jSONObject.optString("aud");
                Intrinsics.checkNotNullExpressionValue(aud, "aud");
                if (aud.length() == 0 || !Intrinsics.m34617b(aud, C4322M.m19015n())) {
                    return false;
                }
                long j10 = 1000;
                if (new Date().after(new Date(jSONObject.optLong("exp") * j10))) {
                    return false;
                }
                if (new Date().after(new Date((jSONObject.optLong("iat") * j10) + 600000))) {
                    return false;
                }
                String sub = jSONObject.optString("sub");
                Intrinsics.checkNotNullExpressionValue(sub, "sub");
                if (sub.length() == 0) {
                    return false;
                }
                String nonce = jSONObject.optString("nonce");
                Intrinsics.checkNotNullExpressionValue(nonce, "nonce");
                return nonce.length() != 0 && Intrinsics.m34617b(nonce, str);
            }
            return false;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m19971b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f18149a);
        jSONObject.put("iss", this.f18150b);
        jSONObject.put("aud", this.f18151c);
        jSONObject.put("nonce", this.f18152d);
        jSONObject.put("exp", this.f18153e);
        jSONObject.put("iat", this.f18154f);
        String str = this.f18155i;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f18156n;
        if (str2 != null) {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str2);
        }
        String str3 = this.f18157o;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.f18158p;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.f18159q;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f18160r;
        if (str6 != null) {
            jSONObject.put(Scopes.EMAIL, str6);
        }
        String str7 = this.f18161s;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.f18162t != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) this.f18162t));
        }
        String str8 = this.f18163u;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        if (this.f18164v != null) {
            jSONObject.put("user_age_range", new JSONObject(this.f18164v));
        }
        if (this.f18165w != null) {
            jSONObject.put("user_hometown", new JSONObject(this.f18165w));
        }
        if (this.f18166x != null) {
            jSONObject.put("user_location", new JSONObject(this.f18166x));
        }
        String str9 = this.f18167y;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f18168z;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4471p)) {
            return false;
        }
        C4471p c4471p = (C4471p) obj;
        return Intrinsics.m34617b(this.f18149a, c4471p.f18149a) && Intrinsics.m34617b(this.f18150b, c4471p.f18150b) && Intrinsics.m34617b(this.f18151c, c4471p.f18151c) && Intrinsics.m34617b(this.f18152d, c4471p.f18152d) && this.f18153e == c4471p.f18153e && this.f18154f == c4471p.f18154f && Intrinsics.m34617b(this.f18155i, c4471p.f18155i) && Intrinsics.m34617b(this.f18156n, c4471p.f18156n) && Intrinsics.m34617b(this.f18157o, c4471p.f18157o) && Intrinsics.m34617b(this.f18158p, c4471p.f18158p) && Intrinsics.m34617b(this.f18159q, c4471p.f18159q) && Intrinsics.m34617b(this.f18160r, c4471p.f18160r) && Intrinsics.m34617b(this.f18161s, c4471p.f18161s) && Intrinsics.m34617b(this.f18162t, c4471p.f18162t) && Intrinsics.m34617b(this.f18163u, c4471p.f18163u) && Intrinsics.m34617b(this.f18164v, c4471p.f18164v) && Intrinsics.m34617b(this.f18165w, c4471p.f18165w) && Intrinsics.m34617b(this.f18166x, c4471p.f18166x) && Intrinsics.m34617b(this.f18167y, c4471p.f18167y) && Intrinsics.m34617b(this.f18168z, c4471p.f18168z);
    }

    public int hashCode() {
        int iHashCode = (((((((((((((527 + this.f18149a.hashCode()) * 31) + this.f18150b.hashCode()) * 31) + this.f18151c.hashCode()) * 31) + this.f18152d.hashCode()) * 31) + Long.hashCode(this.f18153e)) * 31) + Long.hashCode(this.f18154f)) * 31) + this.f18155i.hashCode()) * 31;
        String str = this.f18156n;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f18157o;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f18158p;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f18159q;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f18160r;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f18161s;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set set = this.f18162t;
        int iHashCode8 = (iHashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.f18163u;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map map = this.f18164v;
        int iHashCode10 = (iHashCode9 + (map != null ? map.hashCode() : 0)) * 31;
        Map map2 = this.f18165w;
        int iHashCode11 = (iHashCode10 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map map3 = this.f18166x;
        int iHashCode12 = (iHashCode11 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.f18167y;
        int iHashCode13 = (iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.f18168z;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        String string = m19971b().toString();
        Intrinsics.checkNotNullExpressionValue(string, "claimsJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f18149a);
        dest.writeString(this.f18150b);
        dest.writeString(this.f18151c);
        dest.writeString(this.f18152d);
        dest.writeLong(this.f18153e);
        dest.writeLong(this.f18154f);
        dest.writeString(this.f18155i);
        dest.writeString(this.f18156n);
        dest.writeString(this.f18157o);
        dest.writeString(this.f18158p);
        dest.writeString(this.f18159q);
        dest.writeString(this.f18160r);
        dest.writeString(this.f18161s);
        if (this.f18162t == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(this.f18162t));
        }
        dest.writeString(this.f18163u);
        dest.writeMap(this.f18164v);
        dest.writeMap(this.f18165w);
        dest.writeMap(this.f18166x);
        dest.writeString(this.f18167y);
        dest.writeString(this.f18168z);
    }

    public C4471p(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f18149a = C6125V.m26150n(parcel.readString(), "jti");
        this.f18150b = C6125V.m26150n(parcel.readString(), "iss");
        this.f18151c = C6125V.m26150n(parcel.readString(), "aud");
        this.f18152d = C6125V.m26150n(parcel.readString(), "nonce");
        this.f18153e = parcel.readLong();
        this.f18154f = parcel.readLong();
        this.f18155i = C6125V.m26150n(parcel.readString(), "sub");
        this.f18156n = parcel.readString();
        this.f18157o = parcel.readString();
        this.f18158p = parcel.readString();
        this.f18159q = parcel.readString();
        this.f18160r = parcel.readString();
        this.f18161s = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.f18162t = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.f18163u = parcel.readString();
        HashMap hashMap = parcel.readHashMap(C8031m.f30753a.getClass().getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.f18164v = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        C8014J c8014j = C8014J.f30729a;
        HashMap hashMap2 = parcel.readHashMap(c8014j.getClass().getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.f18165w = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(c8014j.getClass().getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.f18166x = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.f18167y = parcel.readString();
        this.f18168z = parcel.readString();
    }
}
