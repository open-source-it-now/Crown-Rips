package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6125V;

/* JADX INFO: renamed from: com.facebook.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4472q implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final String f18170a;

    /* JADX INFO: renamed from: b */
    private final String f18171b;

    /* JADX INFO: renamed from: c */
    private final String f18172c;

    /* JADX INFO: renamed from: d */
    public static final b f18169d = new b(null);
    public static final Parcelable.Creator<C4472q> CREATOR = new a();

    /* JADX INFO: renamed from: com.facebook.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4472q createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C4472q(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4472q[] newArray(int i10) {
            return new C4472q[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C4472q(String encodedHeaderString) throws JSONException {
        Intrinsics.checkNotNullParameter(encodedHeaderString, "encodedHeaderString");
        if (!m19975b(encodedHeaderString)) {
            throw new IllegalArgumentException("Invalid Header");
        }
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        Intrinsics.checkNotNullExpressionValue(decodedBytes, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decodedBytes, Charsets.UTF_8));
        String string = jSONObject.getString("alg");
        Intrinsics.checkNotNullExpressionValue(string, "jsonObj.getString(\"alg\")");
        this.f18170a = string;
        String string2 = jSONObject.getString(ClientData.KEY_TYPE);
        Intrinsics.checkNotNullExpressionValue(string2, "jsonObj.getString(\"typ\")");
        this.f18171b = string2;
        String string3 = jSONObject.getString("kid");
        Intrinsics.checkNotNullExpressionValue(string3, "jsonObj.getString(\"kid\")");
        this.f18172c = string3;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m19975b(String str) {
        C6125V.m26146j(str, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(str, 0);
        Intrinsics.checkNotNullExpressionValue(decodedBytes, "decodedBytes");
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, Charsets.UTF_8));
            String alg = jSONObject.optString("alg");
            Intrinsics.checkNotNullExpressionValue(alg, "alg");
            boolean z10 = alg.length() > 0 && Intrinsics.m34617b(alg, "RS256");
            String strOptString = jSONObject.optString("kid");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObj.optString(\"kid\")");
            boolean z11 = strOptString.length() > 0;
            String strOptString2 = jSONObject.optString(ClientData.KEY_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObj.optString(\"typ\")");
            return z10 && z11 && (strOptString2.length() > 0);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m19976a() {
        return this.f18172c;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m19977c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f18170a);
        jSONObject.put(ClientData.KEY_TYPE, this.f18171b);
        jSONObject.put("kid", this.f18172c);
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
        if (!(obj instanceof C4472q)) {
            return false;
        }
        C4472q c4472q = (C4472q) obj;
        return Intrinsics.m34617b(this.f18170a, c4472q.f18170a) && Intrinsics.m34617b(this.f18171b, c4472q.f18171b) && Intrinsics.m34617b(this.f18172c, c4472q.f18172c);
    }

    public int hashCode() {
        return ((((527 + this.f18170a.hashCode()) * 31) + this.f18171b.hashCode()) * 31) + this.f18172c.hashCode();
    }

    public String toString() {
        String string = m19977c().toString();
        Intrinsics.checkNotNullExpressionValue(string, "headerJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f18170a);
        dest.writeString(this.f18171b);
        dest.writeString(this.f18172c);
    }

    public C4472q(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f18170a = C6125V.m26150n(parcel.readString(), "alg");
        this.f18171b = C6125V.m26150n(parcel.readString(), ClientData.KEY_TYPE);
        this.f18172c = C6125V.m26150n(parcel.readString(), "kid");
    }
}
