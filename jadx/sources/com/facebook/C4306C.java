package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.messaging.Constants;
import java.net.HttpURLConnection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6145o;
import p366e3.C6153w;

/* JADX INFO: renamed from: com.facebook.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4306C implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final int f17198a;

    /* JADX INFO: renamed from: b */
    private final int f17199b;

    /* JADX INFO: renamed from: c */
    private final int f17200c;

    /* JADX INFO: renamed from: d */
    private final String f17201d;

    /* JADX INFO: renamed from: e */
    private final String f17202e;

    /* JADX INFO: renamed from: f */
    private final String f17203f;

    /* JADX INFO: renamed from: i */
    private final JSONObject f17204i;

    /* JADX INFO: renamed from: n */
    private final JSONObject f17205n;

    /* JADX INFO: renamed from: o */
    private final Object f17206o;

    /* JADX INFO: renamed from: p */
    private final HttpURLConnection f17207p;

    /* JADX INFO: renamed from: q */
    private final String f17208q;

    /* JADX INFO: renamed from: r */
    private C5106z f17209r;

    /* JADX INFO: renamed from: s */
    private final a f17210s;

    /* JADX INFO: renamed from: t */
    private final String f17211t;

    /* JADX INFO: renamed from: u */
    public static final c f17196u = new c(null);

    /* JADX INFO: renamed from: v */
    private static final d f17197v = new d(200, 299);
    public static final Parcelable.Creator<C4306C> CREATOR = new b();

    /* JADX INFO: renamed from: com.facebook.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT
    }

    /* JADX INFO: renamed from: com.facebook.C$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4306C createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C4306C(parcel, (DefaultConstructorMarker) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4306C[] newArray(int i10) {
            return new C4306C[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.C$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4306C m18958a(JSONObject singleResult, Object obj, HttpURLConnection httpURLConnection) {
            String strOptString;
            int iOptInt;
            String str;
            boolean zOptBoolean;
            String strOptString2;
            String strOptString3;
            String str2 = "body";
            Intrinsics.checkNotNullParameter(singleResult, "singleResult");
            try {
                if (singleResult.has("code")) {
                    int i10 = singleResult.getInt("code");
                    Object objM26072P = C6124U.m26072P(singleResult, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (objM26072P == null || !(objM26072P instanceof JSONObject)) {
                        str2 = "body";
                    } else {
                        boolean z10 = true;
                        int iOptInt2 = -1;
                        if (((JSONObject) objM26072P).has(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                            JSONObject jSONObject = (JSONObject) C6124U.m26072P((JSONObject) objM26072P, Constants.IPC_BUNDLE_KEY_SEND_ERROR, null);
                            String strOptString4 = jSONObject != null ? jSONObject.optString("type", null) : null;
                            strOptString = jSONObject != null ? jSONObject.optString("message", null) : null;
                            int iOptInt3 = jSONObject != null ? jSONObject.optInt("code", -1) : -1;
                            iOptInt2 = jSONObject != null ? jSONObject.optInt("error_subcode", -1) : -1;
                            strOptString3 = jSONObject != null ? jSONObject.optString("error_user_msg", null) : null;
                            iOptInt = iOptInt2;
                            iOptInt2 = iOptInt3;
                            str = strOptString4;
                            strOptString2 = jSONObject != null ? jSONObject.optString("error_user_title", null) : null;
                            zOptBoolean = jSONObject != null ? jSONObject.optBoolean("is_transient", false) : false;
                        } else if (((JSONObject) objM26072P).has("error_code") || ((JSONObject) objM26072P).has("error_msg") || ((JSONObject) objM26072P).has("error_reason")) {
                            String strOptString5 = ((JSONObject) objM26072P).optString("error_reason", null);
                            strOptString = ((JSONObject) objM26072P).optString("error_msg", null);
                            iOptInt2 = ((JSONObject) objM26072P).optInt("error_code", -1);
                            iOptInt = ((JSONObject) objM26072P).optInt("error_subcode", -1);
                            str = strOptString5;
                            zOptBoolean = false;
                            strOptString2 = null;
                            strOptString3 = null;
                        } else {
                            z10 = false;
                            zOptBoolean = false;
                            iOptInt = -1;
                            str = null;
                            strOptString2 = null;
                            strOptString = null;
                            strOptString3 = null;
                        }
                        if (z10) {
                            return new C4306C(i10, iOptInt2, iOptInt, str, strOptString, strOptString2, strOptString3, (JSONObject) objM26072P, singleResult, obj, httpURLConnection, null, zOptBoolean, null);
                        }
                    }
                    if (!m18960c().m18961a(i10)) {
                        return new C4306C(i10, -1, -1, null, null, null, null, singleResult.has(str2) ? (JSONObject) C6124U.m26072P(singleResult, str2, "FACEBOOK_NON_JSON_RESULT") : null, singleResult, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized C6145o m18959b() {
            C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
            if (c6153wM25899f == null) {
                return C6145o.f23295g.m26302b();
            }
            return c6153wM25899f.m26344h();
        }

        /* JADX INFO: renamed from: c */
        public final d m18960c() {
            return C4306C.f17197v;
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.C$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final int f17216a;

        /* JADX INFO: renamed from: b */
        private final int f17217b;

        public d(int i10, int i11) {
            this.f17216a = i10;
            this.f17217b = i11;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m18961a(int i10) {
            return i10 <= this.f17217b && this.f17216a <= i10;
        }
    }

    public /* synthetic */ C4306C(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, C5106z c5106z, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, c5106z, z10);
    }

    /* JADX INFO: renamed from: b */
    public final Object m18944b() {
        return this.f17206o;
    }

    /* JADX INFO: renamed from: c */
    public final int m18945c() {
        return this.f17199b;
    }

    /* JADX INFO: renamed from: d */
    public final String m18946d() {
        String str = this.f17208q;
        if (str != null) {
            return str;
        }
        C5106z c5106z = this.f17209r;
        if (c5106z != null) {
            return c5106z.getLocalizedMessage();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m18947e() {
        return this.f17201d;
    }

    /* JADX INFO: renamed from: f */
    public final String m18948f() {
        return this.f17203f;
    }

    /* JADX INFO: renamed from: g */
    public final String m18949g() {
        return this.f17202e;
    }

    /* JADX INFO: renamed from: h */
    public final C5106z m18950h() {
        return this.f17209r;
    }

    /* JADX INFO: renamed from: i */
    public final JSONObject m18951i() {
        return this.f17205n;
    }

    /* JADX INFO: renamed from: j */
    public final JSONObject m18952j() {
        return this.f17204i;
    }

    /* JADX INFO: renamed from: k */
    public final int m18953k() {
        return this.f17198a;
    }

    /* JADX INFO: renamed from: l */
    public final int m18954l() {
        return this.f17200c;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.f17198a + ", errorCode: " + this.f17199b + ", subErrorCode: " + this.f17200c + ", errorType: " + this.f17201d + ", errorMessage: " + m18946d() + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder(\"{HttpStat…(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.f17198a);
        out.writeInt(this.f17199b);
        out.writeInt(this.f17200c);
        out.writeString(this.f17201d);
        out.writeString(m18946d());
        out.writeString(this.f17202e);
        out.writeString(this.f17203f);
    }

    public /* synthetic */ C4306C(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    private C4306C(int i10, int i11, int i12, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, C5106z c5106z, boolean z10) {
        a aVarM26297c;
        this.f17198a = i10;
        this.f17199b = i11;
        this.f17200c = i12;
        this.f17201d = str;
        this.f17202e = str3;
        this.f17203f = str4;
        this.f17204i = jSONObject;
        this.f17205n = jSONObject2;
        this.f17206o = obj;
        this.f17207p = httpURLConnection;
        this.f17208q = str2;
        if (c5106z != null) {
            this.f17209r = c5106z;
            aVarM26297c = a.OTHER;
        } else {
            this.f17209r = new C4324O(this, m18946d());
            aVarM26297c = f17196u.m18959b().m26297c(i11, i12, z10);
        }
        this.f17210s = aVarM26297c;
        this.f17211t = f17196u.m18959b().m26298d(aVarM26297c);
    }

    public C4306C(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof C5106z ? (C5106z) exc : new C5106z(exc), false);
    }

    public C4306C(int i10, String str, String str2) {
        this(-1, i10, -1, str, str2, null, null, null, null, null, null, null, false);
    }

    private C4306C(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
