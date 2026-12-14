package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.AbstractC6108D;
import p366e3.C6124U;
import p366e3.C6125V;

/* JADX INFO: renamed from: com.facebook.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4336a0 implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final String f17360a;

    /* JADX INFO: renamed from: b */
    private final String f17361b;

    /* JADX INFO: renamed from: c */
    private final String f17362c;

    /* JADX INFO: renamed from: d */
    private final String f17363d;

    /* JADX INFO: renamed from: e */
    private final String f17364e;

    /* JADX INFO: renamed from: f */
    private final Uri f17365f;

    /* JADX INFO: renamed from: i */
    private final Uri f17366i;

    /* JADX INFO: renamed from: n */
    public static final b f17358n = new b(null);

    /* JADX INFO: renamed from: o */
    private static final String f17359o = C4336a0.class.getSimpleName();
    public static final Parcelable.Creator<C4336a0> CREATOR = new a();

    /* JADX INFO: renamed from: com.facebook.a0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4336a0 createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C4336a0(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4336a0[] newArray(int i10) {
            return new C4336a0[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.a0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: com.facebook.a0$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements C6124U.a {
            a() {
            }

            @Override // p366e3.C6124U.a
            /* JADX INFO: renamed from: a */
            public void mo19226a(JSONObject jSONObject) {
                String strOptString = jSONObject != null ? jSONObject.optString("id") : null;
                if (strOptString == null) {
                    Log.w(C4336a0.f17359o, "No user ID returned on Me request");
                    return;
                }
                String strOptString2 = jSONObject.optString("link");
                String strOptString3 = jSONObject.optString("profile_picture", null);
                C4336a0.f17358n.m19225c(new C4336a0(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME), strOptString2 != null ? Uri.parse(strOptString2) : null, strOptString3 != null ? Uri.parse(strOptString3) : null));
            }

            @Override // p366e3.C6124U.a
            /* JADX INFO: renamed from: b */
            public void mo19227b(C5106z c5106z) {
                Log.e(C4336a0.f17359o, "Got unexpected exception: " + c5106z);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m19223a() {
            C4335a.c cVar = C4335a.f17341r;
            C4335a c4335aM19206e = cVar.m19206e();
            if (c4335aM19206e == null) {
                return;
            }
            if (cVar.m19208g()) {
                C6124U.m26059H(c4335aM19206e.m19194m(), new a());
            } else {
                m19225c(null);
            }
        }

        /* JADX INFO: renamed from: b */
        public final C4336a0 m19224b() {
            return C4340c0.f17375d.m19253a().m19250c();
        }

        /* JADX INFO: renamed from: c */
        public final void m19225c(C4336a0 c4336a0) {
            C4340c0.f17375d.m19253a().m19252f(c4336a0);
        }

        private b() {
        }
    }

    public /* synthetic */ C4336a0(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    /* JADX INFO: renamed from: b */
    public static final C4336a0 m19212b() {
        return f17358n.m19224b();
    }

    /* JADX INFO: renamed from: c */
    public final String m19213c() {
        return this.f17361b;
    }

    /* JADX INFO: renamed from: d */
    public final String m19214d() {
        return this.f17360a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m19215e() {
        return this.f17363d;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4336a0)) {
            return false;
        }
        String str5 = this.f17360a;
        return ((str5 == null && ((C4336a0) obj).f17360a == null) || Intrinsics.m34617b(str5, ((C4336a0) obj).f17360a)) && (((str = this.f17361b) == null && ((C4336a0) obj).f17361b == null) || Intrinsics.m34617b(str, ((C4336a0) obj).f17361b)) && ((((str2 = this.f17362c) == null && ((C4336a0) obj).f17362c == null) || Intrinsics.m34617b(str2, ((C4336a0) obj).f17362c)) && ((((str3 = this.f17363d) == null && ((C4336a0) obj).f17363d == null) || Intrinsics.m34617b(str3, ((C4336a0) obj).f17363d)) && ((((str4 = this.f17364e) == null && ((C4336a0) obj).f17364e == null) || Intrinsics.m34617b(str4, ((C4336a0) obj).f17364e)) && ((((uri = this.f17365f) == null && ((C4336a0) obj).f17365f == null) || Intrinsics.m34617b(uri, ((C4336a0) obj).f17365f)) && (((uri2 = this.f17366i) == null && ((C4336a0) obj).f17366i == null) || Intrinsics.m34617b(uri2, ((C4336a0) obj).f17366i))))));
    }

    /* JADX INFO: renamed from: f */
    public final Uri m19216f() {
        return this.f17365f;
    }

    /* JADX INFO: renamed from: g */
    public final String m19217g() {
        return this.f17362c;
    }

    /* JADX INFO: renamed from: h */
    public final String m19218h() {
        return this.f17364e;
    }

    public int hashCode() {
        String str = this.f17360a;
        int iHashCode = 527 + (str != null ? str.hashCode() : 0);
        String str2 = this.f17361b;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.f17362c;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.f17363d;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        String str5 = this.f17364e;
        if (str5 != null) {
            iHashCode = (iHashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f17365f;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f17366i;
        return uri2 != null ? (iHashCode * 31) + uri2.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Uri m19219i(int i10, int i11) {
        String strM19194m;
        Uri uri = this.f17366i;
        if (uri != null) {
            return uri;
        }
        C4335a.c cVar = C4335a.f17341r;
        if (cVar.m19208g()) {
            C4335a c4335aM19206e = cVar.m19206e();
            strM19194m = c4335aM19206e != null ? c4335aM19206e.m19194m() : null;
        } else {
            strM19194m = "";
        }
        return AbstractC6108D.f23119a.m25925a(this.f17360a, i10, i11, strM19194m);
    }

    /* JADX INFO: renamed from: j */
    public final JSONObject m19220j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f17360a);
            jSONObject.put("first_name", this.f17361b);
            jSONObject.put("middle_name", this.f17362c);
            jSONObject.put("last_name", this.f17363d);
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f17364e);
            Uri uri = this.f17365f;
            if (uri != null) {
                jSONObject.put("link_uri", uri.toString());
            }
            Uri uri2 = this.f17366i;
            if (uri2 != null) {
                jSONObject.put("picture_uri", uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f17360a);
        dest.writeString(this.f17361b);
        dest.writeString(this.f17362c);
        dest.writeString(this.f17363d);
        dest.writeString(this.f17364e);
        Uri uri = this.f17365f;
        dest.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.f17366i;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public C4336a0(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        C6125V.m26150n(str, "id");
        this.f17360a = str;
        this.f17361b = str2;
        this.f17362c = str3;
        this.f17363d = str4;
        this.f17364e = str5;
        this.f17365f = uri;
        this.f17366i = uri2;
    }

    public C4336a0(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.f17360a = jsonObject.optString("id", null);
        this.f17361b = jsonObject.optString("first_name", null);
        this.f17362c = jsonObject.optString("middle_name", null);
        this.f17363d = jsonObject.optString("last_name", null);
        this.f17364e = jsonObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME, null);
        String strOptString = jsonObject.optString("link_uri", null);
        this.f17365f = strOptString == null ? null : Uri.parse(strOptString);
        String strOptString2 = jsonObject.optString("picture_uri", null);
        this.f17366i = strOptString2 != null ? Uri.parse(strOptString2) : null;
    }

    private C4336a0(Parcel parcel) {
        this.f17360a = parcel.readString();
        this.f17361b = parcel.readString();
        this.f17362c = parcel.readString();
        this.f17363d = parcel.readString();
        this.f17364e = parcel.readString();
        String string = parcel.readString();
        this.f17365f = string == null ? null : Uri.parse(string);
        String string2 = parcel.readString();
        this.f17366i = string2 != null ? Uri.parse(string2) : null;
    }
}
