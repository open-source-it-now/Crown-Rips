package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6125V;
import p480n3.C8329b;

/* JADX INFO: renamed from: com.facebook.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4469n implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final String f18141a;

    /* JADX INFO: renamed from: b */
    private final String f18142b;

    /* JADX INFO: renamed from: c */
    private final C4472q f18143c;

    /* JADX INFO: renamed from: d */
    private final C4471p f18144d;

    /* JADX INFO: renamed from: e */
    private final String f18145e;

    /* JADX INFO: renamed from: f */
    public static final b f18140f = new b(null);
    public static final Parcelable.Creator<C4469n> CREATOR = new a();

    /* JADX INFO: renamed from: com.facebook.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4469n createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C4469n(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4469n[] newArray(int i10) {
            return new C4469n[i10];
        }
    }

    /* JADX INFO: renamed from: com.facebook.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m19967a(C4469n c4469n) {
            AuthenticationTokenManager.f17190d.m18942a().m18941e(c4469n);
        }

        private b() {
        }
    }

    public C4469n(String token, String expectedNonce) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(expectedNonce, "expectedNonce");
        C6125V.m26146j(token, "token");
        C6125V.m26146j(expectedNonce, "expectedNonce");
        List listSplit$default = StringsKt.split$default(token, new String[]{"."}, false, 0, 6, null);
        if (listSplit$default.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str = (String) listSplit$default.get(0);
        String str2 = (String) listSplit$default.get(1);
        String str3 = (String) listSplit$default.get(2);
        this.f18141a = token;
        this.f18142b = expectedNonce;
        C4472q c4472q = new C4472q(str);
        this.f18143c = c4472q;
        this.f18144d = new C4471p(str2, expectedNonce);
        if (!m19963a(str, str2, str3, c4472q.m19976a())) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f18145e = str3;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m19963a(String str, String str2, String str3, String str4) {
        try {
            String strM35864c = C8329b.m35864c(str4);
            if (strM35864c == null) {
                return false;
            }
            return C8329b.m35866e(C8329b.m35863b(strM35864c), str + '.' + str2, str3);
        } catch (IOException | InvalidKeySpecException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m19964b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f18141a);
        jSONObject.put("expected_nonce", this.f18142b);
        jSONObject.put("header", this.f18143c.m19977c());
        jSONObject.put("claims", this.f18144d.m19971b());
        jSONObject.put("signature", this.f18145e);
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
        if (!(obj instanceof C4469n)) {
            return false;
        }
        C4469n c4469n = (C4469n) obj;
        return Intrinsics.m34617b(this.f18141a, c4469n.f18141a) && Intrinsics.m34617b(this.f18142b, c4469n.f18142b) && Intrinsics.m34617b(this.f18143c, c4469n.f18143c) && Intrinsics.m34617b(this.f18144d, c4469n.f18144d) && Intrinsics.m34617b(this.f18145e, c4469n.f18145e);
    }

    public int hashCode() {
        return ((((((((527 + this.f18141a.hashCode()) * 31) + this.f18142b.hashCode()) * 31) + this.f18143c.hashCode()) * 31) + this.f18144d.hashCode()) * 31) + this.f18145e.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f18141a);
        dest.writeString(this.f18142b);
        dest.writeParcelable(this.f18143c, i10);
        dest.writeParcelable(this.f18144d, i10);
        dest.writeString(this.f18145e);
    }

    public C4469n(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f18141a = C6125V.m26150n(parcel.readString(), "token");
        this.f18142b = C6125V.m26150n(parcel.readString(), "expectedNonce");
        Parcelable parcelable = parcel.readParcelable(C4472q.class.getClassLoader());
        if (parcelable != null) {
            this.f18143c = (C4472q) parcelable;
            Parcelable parcelable2 = parcel.readParcelable(C4471p.class.getClassLoader());
            if (parcelable2 != null) {
                this.f18144d = (C4471p) parcelable2;
                this.f18145e = C6125V.m26150n(parcel.readString(), "signature");
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
