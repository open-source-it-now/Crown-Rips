package p492o3;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.Fragment;
import com.facebook.C4322M;
import com.facebook.C4335a;
import com.facebook.C4469n;
import com.facebook.C5106z;
import com.facebook.CustomTabMainActivity;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p050E1.AbstractC0508e;
import p366e3.C6124U;
import p366e3.C6125V;
import p366e3.C6135e;

/* JADX INFO: renamed from: o3.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8442v implements Parcelable {

    /* JADX INFO: renamed from: a */
    private AbstractC8405F[] f32067a;

    /* JADX INFO: renamed from: b */
    private int f32068b;

    /* JADX INFO: renamed from: c */
    private Fragment f32069c;

    /* JADX INFO: renamed from: d */
    private d f32070d;

    /* JADX INFO: renamed from: e */
    private a f32071e;

    /* JADX INFO: renamed from: f */
    private boolean f32072f;

    /* JADX INFO: renamed from: i */
    private e f32073i;

    /* JADX INFO: renamed from: n */
    private Map f32074n;

    /* JADX INFO: renamed from: o */
    private Map f32075o;

    /* JADX INFO: renamed from: p */
    private C8401B f32076p;

    /* JADX INFO: renamed from: q */
    private int f32077q;

    /* JADX INFO: renamed from: r */
    private int f32078r;

    /* JADX INFO: renamed from: s */
    public static final c f32065s = new c(null);

    /* JADX INFO: renamed from: t */
    private static final String f32066t = C8442v.class.getSimpleName();
    public static final Parcelable.Creator<C8442v> CREATOR = new b();

    /* JADX INFO: renamed from: o3.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo36534a();

        /* JADX INFO: renamed from: b */
        void mo36535b();
    }

    /* JADX INFO: renamed from: o3.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8442v createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8442v(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8442v[] newArray(int i10) {
            return new C8442v[i10];
        }
    }

    /* JADX INFO: renamed from: o3.v$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m36538a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException e10) {
                C6124U.m26107m0(C8442v.f32066t, "Failed to create e2e JSON", e10);
            }
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "e2e.toString()");
            return string;
        }

        /* JADX INFO: renamed from: b */
        public final int m36539b() {
            return C6135e.c.Login.m26250b();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: o3.v$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo36540a(f fVar);
    }

    /* JADX INFO: renamed from: o3.v$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Parcelable {

        /* JADX INFO: renamed from: C */
        public static final b f32079C = new b(null);
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: A */
        private final String f32080A;

        /* JADX INFO: renamed from: B */
        private final EnumC8421a f32081B;

        /* JADX INFO: renamed from: a */
        private final EnumC8441u f32082a;

        /* JADX INFO: renamed from: b */
        private Set f32083b;

        /* JADX INFO: renamed from: c */
        private final EnumC8425e f32084c;

        /* JADX INFO: renamed from: d */
        private final String f32085d;

        /* JADX INFO: renamed from: e */
        private String f32086e;

        /* JADX INFO: renamed from: f */
        private String f32087f;

        /* JADX INFO: renamed from: i */
        private String f32088i;

        /* JADX INFO: renamed from: n */
        private boolean f32089n;

        /* JADX INFO: renamed from: o */
        private String f32090o;

        /* JADX INFO: renamed from: p */
        private String f32091p;

        /* JADX INFO: renamed from: q */
        private String f32092q;

        /* JADX INFO: renamed from: r */
        private String f32093r;

        /* JADX INFO: renamed from: s */
        private boolean f32094s;

        /* JADX INFO: renamed from: t */
        private final EnumC8407H f32095t;

        /* JADX INFO: renamed from: u */
        private boolean f32096u;

        /* JADX INFO: renamed from: v */
        private boolean f32097v;

        /* JADX INFO: renamed from: w */
        private boolean f32098w;

        /* JADX INFO: renamed from: x */
        private String f32099x;

        /* JADX INFO: renamed from: y */
        private final String f32100y;

        /* JADX INFO: renamed from: z */
        private final String f32101z;

        /* JADX INFO: renamed from: o3.v$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new e(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: renamed from: o3.v$e$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public /* synthetic */ e(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        /* JADX INFO: renamed from: A */
        public final void m36541A(String str) {
            this.f32093r = str;
        }

        /* JADX INFO: renamed from: B */
        public final void m36542B(Set set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.f32083b = set;
        }

        /* JADX INFO: renamed from: C */
        public final void m36543C(boolean z10) {
            this.f32089n = z10;
        }

        /* JADX INFO: renamed from: D */
        public final void m36544D(boolean z10) {
            this.f32094s = z10;
        }

        /* JADX INFO: renamed from: E */
        public final void m36545E(boolean z10) {
            this.f32097v = z10;
        }

        /* JADX INFO: renamed from: F */
        public final boolean m36546F() {
            return this.f32097v;
        }

        /* JADX INFO: renamed from: a */
        public final String m36547a() {
            return this.f32099x;
        }

        /* JADX INFO: renamed from: b */
        public final String m36548b() {
            return this.f32085d;
        }

        /* JADX INFO: renamed from: c */
        public final String m36549c() {
            return this.f32088i;
        }

        /* JADX INFO: renamed from: d */
        public final String m36550d() {
            return this.f32091p;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public final String m36551e() {
            return this.f32080A;
        }

        /* JADX INFO: renamed from: f */
        public final EnumC8421a m36552f() {
            return this.f32081B;
        }

        /* JADX INFO: renamed from: g */
        public final String m36553g() {
            return this.f32101z;
        }

        /* JADX INFO: renamed from: h */
        public final EnumC8425e m36554h() {
            return this.f32084c;
        }

        /* JADX INFO: renamed from: i */
        public final String m36555i() {
            return this.f32092q;
        }

        /* JADX INFO: renamed from: j */
        public final String m36556j() {
            return this.f32090o;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m36557k() {
            return this.f32098w;
        }

        /* JADX INFO: renamed from: l */
        public final String m36558l() {
            return this.f32087f;
        }

        /* JADX INFO: renamed from: m */
        public final EnumC8441u m36559m() {
            return this.f32082a;
        }

        /* JADX INFO: renamed from: n */
        public final EnumC8407H m36560n() {
            return this.f32095t;
        }

        /* JADX INFO: renamed from: o */
        public final String m36561o() {
            return this.f32093r;
        }

        /* JADX INFO: renamed from: p */
        public final String m36562p() {
            return this.f32100y;
        }

        /* JADX INFO: renamed from: q */
        public final Set m36563q() {
            return this.f32083b;
        }

        /* JADX INFO: renamed from: r */
        public final String m36564r() {
            return this.f32086e;
        }

        /* JADX INFO: renamed from: s */
        public final boolean m36565s() {
            return this.f32094s;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m36566t() {
            Iterator it = this.f32083b.iterator();
            while (it.hasNext()) {
                if (C8404E.f31831j.m36338e((String) it.next())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: u */
        public final boolean m36567u() {
            return this.f32096u;
        }

        /* JADX INFO: renamed from: v */
        public final boolean m36568v() {
            return this.f32095t == EnumC8407H.INSTAGRAM;
        }

        /* JADX INFO: renamed from: w */
        public final boolean m36569w() {
            return this.f32089n;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.f32082a.name());
            dest.writeStringList(new ArrayList(this.f32083b));
            dest.writeString(this.f32084c.name());
            dest.writeString(this.f32085d);
            dest.writeString(this.f32086e);
            dest.writeString(this.f32087f);
            dest.writeString(this.f32088i);
            dest.writeByte(this.f32089n ? (byte) 1 : (byte) 0);
            dest.writeString(this.f32090o);
            dest.writeString(this.f32091p);
            dest.writeString(this.f32092q);
            dest.writeString(this.f32093r);
            dest.writeByte(this.f32094s ? (byte) 1 : (byte) 0);
            dest.writeString(this.f32095t.name());
            dest.writeByte(this.f32096u ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f32097v ? (byte) 1 : (byte) 0);
            dest.writeByte(this.f32098w ? (byte) 1 : (byte) 0);
            dest.writeString(this.f32099x);
            dest.writeString(this.f32100y);
            dest.writeString(this.f32101z);
            dest.writeString(this.f32080A);
            EnumC8421a enumC8421a = this.f32081B;
            dest.writeString(enumC8421a != null ? enumC8421a.name() : null);
        }

        /* JADX INFO: renamed from: x */
        public final void m36570x(String str) {
            this.f32099x = str;
        }

        /* JADX INFO: renamed from: y */
        public final void m36571y(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f32088i = str;
        }

        /* JADX INFO: renamed from: z */
        public final void m36572z(boolean z10) {
            this.f32096u = z10;
        }

        public /* synthetic */ e(EnumC8441u enumC8441u, Set set, EnumC8425e enumC8425e, String str, String str2, String str3, EnumC8407H enumC8407H, String str4, String str5, String str6, EnumC8421a enumC8421a, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(enumC8441u, set, enumC8425e, str, str2, str3, (i10 & 64) != 0 ? EnumC8407H.FACEBOOK : enumC8407H, (i10 & 128) != 0 ? null : str4, (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : str5, (i10 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str6, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : enumC8421a, (i10 & 2048) != 0 ? null : str7, (i10 & 4096) != 0 ? null : str8);
        }

        public e(EnumC8441u loginBehavior, Set set, EnumC8425e defaultAudience, String authType, String applicationId, String authId, EnumC8407H enumC8407H, String str, String str2, String str3, EnumC8421a enumC8421a, String str4, String str5) {
            Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
            Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
            Intrinsics.checkNotNullParameter(authType, "authType");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(authId, "authId");
            this.f32082a = loginBehavior;
            this.f32083b = set == null ? new HashSet() : set;
            this.f32084c = defaultAudience;
            this.f32091p = authType;
            this.f32085d = applicationId;
            this.f32086e = str4;
            this.f32087f = str5;
            this.f32088i = authId;
            this.f32095t = enumC8407H == null ? EnumC8407H.FACEBOOK : enumC8407H;
            if (str != null && str.length() != 0) {
                this.f32100y = str;
            } else {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                this.f32100y = string;
            }
            this.f32101z = str2;
            this.f32080A = str3;
            this.f32081B = enumC8421a;
        }

        private e(Parcel parcel) {
            EnumC8425e enumC8425eValueOf;
            EnumC8407H enumC8407HValueOf;
            this.f32082a = EnumC8441u.valueOf(C6125V.m26150n(parcel.readString(), "loginBehavior"));
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f32083b = new HashSet(arrayList);
            String string = parcel.readString();
            if (string != null) {
                enumC8425eValueOf = EnumC8425e.valueOf(string);
            } else {
                enumC8425eValueOf = EnumC8425e.NONE;
            }
            this.f32084c = enumC8425eValueOf;
            this.f32085d = C6125V.m26150n(parcel.readString(), "applicationId");
            this.f32086e = parcel.readString();
            this.f32087f = parcel.readString();
            this.f32088i = C6125V.m26150n(parcel.readString(), "authId");
            this.f32089n = parcel.readByte() != 0;
            this.f32090o = parcel.readString();
            this.f32091p = C6125V.m26150n(parcel.readString(), "authType");
            this.f32092q = parcel.readString();
            this.f32093r = parcel.readString();
            this.f32094s = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 != null) {
                enumC8407HValueOf = EnumC8407H.valueOf(string2);
            } else {
                enumC8407HValueOf = EnumC8407H.FACEBOOK;
            }
            this.f32095t = enumC8407HValueOf;
            this.f32096u = parcel.readByte() != 0;
            this.f32097v = parcel.readByte() != 0;
            this.f32098w = parcel.readByte() != 0;
            this.f32099x = parcel.readString();
            this.f32100y = C6125V.m26150n(parcel.readString(), "nonce");
            this.f32101z = parcel.readString();
            this.f32080A = parcel.readString();
            String string3 = parcel.readString();
            this.f32081B = string3 != null ? EnumC8421a.valueOf(string3) : null;
        }
    }

    /* JADX INFO: renamed from: o3.v$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Parcelable {

        /* JADX INFO: renamed from: a */
        public final a f32103a;

        /* JADX INFO: renamed from: b */
        public final C4335a f32104b;

        /* JADX INFO: renamed from: c */
        public final C4469n f32105c;

        /* JADX INFO: renamed from: d */
        public final String f32106d;

        /* JADX INFO: renamed from: e */
        public final String f32107e;

        /* JADX INFO: renamed from: f */
        public final e f32108f;

        /* JADX INFO: renamed from: i */
        public Map f32109i;

        /* JADX INFO: renamed from: n */
        public Map f32110n;

        /* JADX INFO: renamed from: o */
        public static final c f32102o = new c(null);
        public static final Parcelable.Creator<f> CREATOR = new b();

        /* JADX INFO: renamed from: o3.v$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum a {
            SUCCESS(FirebaseAnalytics.Param.SUCCESS),
            CANCEL("cancel"),
            ERROR(Constants.IPC_BUNDLE_KEY_SEND_ERROR);


            /* JADX INFO: renamed from: a */
            private final String f32115a;

            a(String str) {
                this.f32115a = str;
            }

            /* JADX INFO: renamed from: b */
            public final String m36576b() {
                return this.f32115a;
            }
        }

        /* JADX INFO: renamed from: o3.v$f$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b implements Parcelable.Creator {
            b() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new f(source, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i10) {
                return new f[i10];
            }
        }

        /* JADX INFO: renamed from: o3.v$f$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c {
            public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: d */
            public static /* synthetic */ f m36579d(c cVar, e eVar, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 8) != 0) {
                    str3 = null;
                }
                return cVar.m36582c(eVar, str, str2, str3);
            }

            /* JADX INFO: renamed from: a */
            public final f m36580a(e eVar, String str) {
                return new f(eVar, a.CANCEL, null, str, null);
            }

            /* JADX INFO: renamed from: b */
            public final f m36581b(e eVar, C4335a c4335a, C4469n c4469n) {
                return new f(eVar, a.SUCCESS, c4335a, c4469n, null, null);
            }

            /* JADX INFO: renamed from: c */
            public final f m36582c(e eVar, String str, String str2, String str3) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    arrayList.add(str);
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
                return new f(eVar, a.ERROR, null, TextUtils.join(": ", arrayList), str3);
            }

            /* JADX INFO: renamed from: e */
            public final f m36583e(e eVar, C4335a token) {
                Intrinsics.checkNotNullParameter(token, "token");
                return new f(eVar, a.SUCCESS, token, null, null);
            }

            private c() {
            }
        }

        public /* synthetic */ f(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
            this(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.f32103a.name());
            dest.writeParcelable(this.f32104b, i10);
            dest.writeParcelable(this.f32105c, i10);
            dest.writeString(this.f32106d);
            dest.writeString(this.f32107e);
            dest.writeParcelable(this.f32108f, i10);
            C6124U.m26067L0(dest, this.f32109i);
            C6124U.m26067L0(dest, this.f32110n);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public f(e eVar, a code, C4335a c4335a, String str, String str2) {
            this(eVar, code, c4335a, null, str, str2);
            Intrinsics.checkNotNullParameter(code, "code");
        }

        public f(e eVar, a code, C4335a c4335a, C4469n c4469n, String str, String str2) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.f32108f = eVar;
            this.f32104b = c4335a;
            this.f32105c = c4469n;
            this.f32106d = str;
            this.f32103a = code;
            this.f32107e = str2;
        }

        private f(Parcel parcel) {
            String string = parcel.readString();
            this.f32103a = a.valueOf(string == null ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : string);
            this.f32104b = (C4335a) parcel.readParcelable(C4335a.class.getClassLoader());
            this.f32105c = (C4469n) parcel.readParcelable(C4469n.class.getClassLoader());
            this.f32106d = parcel.readString();
            this.f32107e = parcel.readString();
            this.f32108f = (e) parcel.readParcelable(e.class.getClassLoader());
            this.f32109i = C6124U.m26125v0(parcel);
            this.f32110n = C6124U.m26125v0(parcel);
        }
    }

    public C8442v(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f32068b = -1;
        m36531x(fragment);
    }

    /* JADX INFO: renamed from: b */
    private final void m36506b(String str, String str2, boolean z10) {
        Map map = this.f32074n;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f32074n == null) {
            this.f32074n = map;
        }
        if (map.containsKey(str) && z10) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: i */
    private final void m36507i() {
        m36519g(f.c.m36579d(f.f32102o, this.f32073i, "Login attempt failed.", null, null, 8, null));
    }

    /* JADX INFO: renamed from: o */
    private final C8401B m36508o() {
        String strM19015n;
        C8401B c8401b = this.f32076p;
        if (c8401b != null) {
            String strM36281b = c8401b.m36281b();
            e eVar = this.f32073i;
            if (Intrinsics.m34617b(strM36281b, eVar != null ? eVar.m36548b() : null)) {
                return c8401b;
            }
        }
        Context contextM36521j = m36521j();
        if (contextM36521j == null) {
            contextM36521j = C4322M.m19014m();
        }
        e eVar2 = this.f32073i;
        if (eVar2 == null || (strM19015n = eVar2.m36548b()) == null) {
            strM19015n = C4322M.m19015n();
        }
        C8401B c8401b2 = new C8401B(contextM36521j, strM19015n);
        this.f32076p = c8401b2;
        return c8401b2;
    }

    /* JADX INFO: renamed from: q */
    private final void m36509q(String str, String str2, String str3, String str4, Map map) {
        e eVar = this.f32073i;
        if (eVar == null) {
            m36508o().m36287k("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            m36508o().m36282d(eVar.m36549c(), str, str2, str3, str4, map, eVar.m36567u() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m36510r(String str, f fVar, Map map) {
        m36509q(str, fVar.f32103a.m36576b(), fVar.f32106d, fVar.f32107e, map);
    }

    /* JADX INFO: renamed from: u */
    private final void m36511u(f fVar) {
        d dVar = this.f32070d;
        if (dVar != null) {
            dVar.mo36540a(fVar);
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m36512A() {
        AbstractC8405F abstractC8405FM36522k = m36522k();
        if (abstractC8405FM36522k == null) {
            return false;
        }
        if (abstractC8405FM36522k.mo36351i() && !m36517e()) {
            m36506b("no_internet_permission", "1", false);
            return false;
        }
        e eVar = this.f32073i;
        if (eVar == null) {
            return false;
        }
        int iMo36357o = abstractC8405FM36522k.mo36357o(eVar);
        this.f32077q = 0;
        if (iMo36357o > 0) {
            m36508o().m36284f(eVar.m36549c(), abstractC8405FM36522k.mo36348f(), eVar.m36567u() ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start");
            this.f32078r = iMo36357o;
        } else {
            m36508o().m36283e(eVar.m36549c(), abstractC8405FM36522k.mo36348f(), eVar.m36567u() ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried");
            m36506b("not_tried", abstractC8405FM36522k.mo36348f(), true);
        }
        return iMo36357o > 0;
    }

    /* JADX INFO: renamed from: B */
    public final void m36513B() {
        C8442v c8442v;
        AbstractC8405F abstractC8405FM36522k = m36522k();
        if (abstractC8405FM36522k != null) {
            c8442v = this;
            c8442v.m36509q(abstractC8405FM36522k.mo36348f(), "skipped", null, null, abstractC8405FM36522k.m36347e());
        } else {
            c8442v = this;
        }
        AbstractC8405F[] abstractC8405FArr = c8442v.f32067a;
        while (abstractC8405FArr != null) {
            int i10 = c8442v.f32068b;
            if (i10 >= abstractC8405FArr.length - 1) {
                break;
            }
            c8442v.f32068b = i10 + 1;
            if (c8442v.m36512A()) {
                return;
            }
        }
        if (c8442v.f32073i != null) {
            c8442v.m36507i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:6:0x0013, B:8:0x0021, B:12:0x0040, B:11:0x0031), top: B:18:0x0013 }] */
    /* JADX INFO: renamed from: C */
    public final void m36514C(f pendingResult) {
        f fVarM36581b;
        Intrinsics.checkNotNullParameter(pendingResult, "pendingResult");
        if (pendingResult.f32104b == null) {
            throw new C5106z("Can't validate without a token");
        }
        C4335a c4335aM19206e = C4335a.f17341r.m19206e();
        C4335a c4335a = pendingResult.f32104b;
        if (c4335aM19206e != null) {
            try {
                if (Intrinsics.m34617b(c4335aM19206e.m19195n(), c4335a.m19195n())) {
                    fVarM36581b = f.f32102o.m36581b(this.f32073i, pendingResult.f32104b, pendingResult.f32105c);
                } else {
                    fVarM36581b = f.c.m36579d(f.f32102o, this.f32073i, "User logged in as different Facebook user.", null, null, 8, null);
                }
            } catch (Exception e10) {
                m36519g(f.c.m36579d(f.f32102o, this.f32073i, "Caught exception", e10.getMessage(), null, 8, null));
                return;
            }
        } else {
            fVarM36581b = f.c.m36579d(f.f32102o, this.f32073i, "User logged in as different Facebook user.", null, null, 8, null);
        }
        m36519g(fVarM36581b);
    }

    /* JADX INFO: renamed from: c */
    public final void m36515c(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f32073i != null) {
            throw new C5106z("Attempted to authorize while a request is pending.");
        }
        if (!C4335a.f17341r.m19208g() || m36517e()) {
            this.f32073i = eVar;
            this.f32067a = m36524m(eVar);
            m36513B();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m36516d() {
        AbstractC8405F abstractC8405FM36522k = m36522k();
        if (abstractC8405FM36522k != null) {
            abstractC8405FM36522k.mo36344b();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m36517e() {
        if (this.f32072f) {
            return true;
        }
        if (m36518f("android.permission.INTERNET") == 0) {
            this.f32072f = true;
            return true;
        }
        AbstractActivityC3701j abstractActivityC3701jM36521j = m36521j();
        m36519g(f.c.m36579d(f.f32102o, this.f32073i, abstractActivityC3701jM36521j != null ? abstractActivityC3701jM36521j.getString(AbstractC0508e.f1657c) : null, abstractActivityC3701jM36521j != null ? abstractActivityC3701jM36521j.getString(AbstractC0508e.f1656b) : null, null, 8, null));
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m36518f(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        AbstractActivityC3701j abstractActivityC3701jM36521j = m36521j();
        if (abstractActivityC3701jM36521j != null) {
            return abstractActivityC3701jM36521j.checkCallingOrSelfPermission(permission);
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public final void m36519g(f outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        AbstractC8405F abstractC8405FM36522k = m36522k();
        if (abstractC8405FM36522k != null) {
            m36510r(abstractC8405FM36522k.mo36348f(), outcome, abstractC8405FM36522k.m36347e());
        }
        Map map = this.f32074n;
        if (map != null) {
            outcome.f32109i = map;
        }
        Map map2 = this.f32075o;
        if (map2 != null) {
            outcome.f32110n = map2;
        }
        this.f32067a = null;
        this.f32068b = -1;
        this.f32073i = null;
        this.f32074n = null;
        this.f32077q = 0;
        this.f32078r = 0;
        m36511u(outcome);
    }

    /* JADX INFO: renamed from: h */
    public final void m36520h(f outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (outcome.f32104b == null || !C4335a.f17341r.m19208g()) {
            m36519g(outcome);
        } else {
            m36514C(outcome);
        }
    }

    /* JADX INFO: renamed from: j */
    public final AbstractActivityC3701j m36521j() {
        Fragment fragment = this.f32069c;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC8405F m36522k() {
        AbstractC8405F[] abstractC8405FArr;
        int i10 = this.f32068b;
        if (i10 < 0 || (abstractC8405FArr = this.f32067a) == null) {
            return null;
        }
        return abstractC8405FArr[i10];
    }

    /* JADX INFO: renamed from: l */
    public final Fragment m36523l() {
        return this.f32069c;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC8405F[] m36524m(e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ArrayList arrayList = new ArrayList();
        EnumC8441u enumC8441uM36559m = request.m36559m();
        if (!request.m36568v()) {
            if (enumC8441uM36559m.m36501d()) {
                arrayList.add(new C8438r(this));
            }
            if (!C4322M.f17260u && enumC8441uM36559m.m36503f()) {
                arrayList.add(new C8440t(this));
            }
        } else if (!C4322M.f17260u && enumC8441uM36559m.m36502e()) {
            arrayList.add(new C8439s(this));
        }
        if (enumC8441uM36559m.m36499b()) {
            arrayList.add(new C8423c(this));
        }
        if (enumC8441uM36559m.m36504h()) {
            arrayList.add(new C8420V(this));
        }
        if (!request.m36568v() && enumC8441uM36559m.m36500c()) {
            arrayList.add(new C8434n(this));
        }
        return (AbstractC8405F[]) arrayList.toArray(new AbstractC8405F[0]);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m36525n() {
        return this.f32073i != null && this.f32068b >= 0;
    }

    /* JADX INFO: renamed from: p */
    public final e m36526p() {
        return this.f32073i;
    }

    /* JADX INFO: renamed from: s */
    public final void m36527s() {
        a aVar = this.f32071e;
        if (aVar != null) {
            aVar.mo36534a();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m36528t() {
        a aVar = this.f32071e;
        if (aVar != null) {
            aVar.mo36535b();
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m36529v(int i10, int i11, Intent intent) {
        this.f32077q++;
        if (this.f32073i != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f17230p, false)) {
                m36513B();
                return false;
            }
            AbstractC8405F abstractC8405FM36522k = m36522k();
            if (abstractC8405FM36522k != null && (!abstractC8405FM36522k.mo36356n() || intent != null || this.f32077q >= this.f32078r)) {
                return abstractC8405FM36522k.mo36352j(i10, i11, intent);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final void m36530w(a aVar) {
        this.f32071e = aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelableArray(this.f32067a, i10);
        dest.writeInt(this.f32068b);
        dest.writeParcelable(this.f32073i, i10);
        C6124U.m26067L0(dest, this.f32074n);
        C6124U.m26067L0(dest, this.f32075o);
    }

    /* JADX INFO: renamed from: x */
    public final void m36531x(Fragment fragment) {
        if (this.f32069c != null) {
            throw new C5106z("Can't set fragment once it is already set.");
        }
        this.f32069c = fragment;
    }

    /* JADX INFO: renamed from: y */
    public final void m36532y(d dVar) {
        this.f32070d = dVar;
    }

    /* JADX INFO: renamed from: z */
    public final void m36533z(e eVar) {
        if (m36525n()) {
            return;
        }
        m36515c(eVar);
    }

    public C8442v(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f32068b = -1;
        Parcelable[] parcelableArray = source.readParcelableArray(AbstractC8405F.class.getClassLoader());
        parcelableArray = parcelableArray == null ? new Parcelable[0] : parcelableArray;
        ArrayList arrayList = new ArrayList();
        int length = parcelableArray.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Parcelable parcelable = parcelableArray[i10];
            AbstractC8405F abstractC8405F = parcelable instanceof AbstractC8405F ? (AbstractC8405F) parcelable : null;
            if (abstractC8405F != null) {
                abstractC8405F.m36355m(this);
            }
            if (abstractC8405F != null) {
                arrayList.add(abstractC8405F);
            }
            i10++;
        }
        this.f32067a = (AbstractC8405F[]) arrayList.toArray(new AbstractC8405F[0]);
        this.f32068b = source.readInt();
        this.f32073i = (e) source.readParcelable(e.class.getClassLoader());
        Map mapM26125v0 = C6124U.m26125v0(source);
        this.f32074n = mapM26125v0 != null ? AbstractC7944L.m34346v(mapM26125v0) : null;
        Map mapM26125v1 = C6124U.m26125v0(source);
        this.f32075o = mapM26125v1 != null ? AbstractC7944L.m34346v(mapM26125v1) : null;
    }
}
