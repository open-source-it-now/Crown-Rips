package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8960c implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final String f33613a;

    /* JADX INFO: renamed from: b */
    private final String f33614b;

    /* JADX INFO: renamed from: c */
    private final List f33615c;

    /* JADX INFO: renamed from: d */
    private final String f33616d;

    /* JADX INFO: renamed from: e */
    private final String f33617e;

    /* JADX INFO: renamed from: f */
    private final a f33618f;

    /* JADX INFO: renamed from: i */
    private final String f33619i;

    /* JADX INFO: renamed from: n */
    private final e f33620n;

    /* JADX INFO: renamed from: o */
    private final List f33621o;

    /* JADX INFO: renamed from: p */
    public static final d f33612p = new d(null);
    public static final Parcelable.Creator<C8960c> CREATOR = new c();

    /* JADX INFO: renamed from: s4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        SEND,
        ASKFOR,
        TURN,
        INVITE
    }

    /* JADX INFO: renamed from: s4.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private String f33627a;

        /* JADX INFO: renamed from: b */
        private String f33628b;

        /* JADX INFO: renamed from: c */
        private List f33629c;

        /* JADX INFO: renamed from: d */
        private String f33630d;

        /* JADX INFO: renamed from: e */
        private String f33631e;

        /* JADX INFO: renamed from: f */
        private a f33632f;

        /* JADX INFO: renamed from: g */
        private String f33633g;

        /* JADX INFO: renamed from: h */
        private e f33634h;

        /* JADX INFO: renamed from: i */
        private List f33635i;

        /* JADX INFO: renamed from: a */
        public C8960c m38328a() {
            return new C8960c(this, null);
        }

        /* JADX INFO: renamed from: b */
        public final a m38329b() {
            return this.f33632f;
        }

        /* JADX INFO: renamed from: c */
        public final String m38330c() {
            return this.f33628b;
        }

        /* JADX INFO: renamed from: d */
        public final String m38331d() {
            return this.f33630d;
        }

        /* JADX INFO: renamed from: e */
        public final e m38332e() {
            return this.f33634h;
        }

        /* JADX INFO: renamed from: f */
        public final String m38333f() {
            return this.f33627a;
        }

        /* JADX INFO: renamed from: g */
        public final String m38334g() {
            return this.f33633g;
        }

        /* JADX INFO: renamed from: h */
        public final List m38335h() {
            return this.f33629c;
        }

        /* JADX INFO: renamed from: i */
        public final List m38336i() {
            return this.f33635i;
        }

        /* JADX INFO: renamed from: j */
        public final String m38337j() {
            return this.f33631e;
        }

        /* JADX INFO: renamed from: k */
        public final b m38338k(a aVar) {
            this.f33632f = aVar;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final b m38339l(String str) {
            this.f33630d = str;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final b m38340m(e eVar) {
            this.f33634h = eVar;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public final b m38341n(String str) {
            this.f33627a = str;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public final b m38342o(String str) {
            this.f33633g = str;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public final b m38343p(List list) {
            this.f33629c = list;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public final b m38344q(List list) {
            this.f33635i = list;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public final b m38345r(String str) {
            this.f33631e = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8960c createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8960c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8960c[] newArray(int i10) {
            return new C8960c[i10];
        }
    }

    /* JADX INFO: renamed from: s4.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: renamed from: s4.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum e {
        APP_USERS,
        APP_NON_USERS,
        EVERYBODY
    }

    public /* synthetic */ C8960c(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final a m38318a() {
        return this.f33618f;
    }

    /* JADX INFO: renamed from: b */
    public final String m38319b() {
        return this.f33614b;
    }

    /* JADX INFO: renamed from: c */
    public final String m38320c() {
        return this.f33617e;
    }

    /* JADX INFO: renamed from: d */
    public final e m38321d() {
        return this.f33620n;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final String m38322e() {
        return this.f33613a;
    }

    /* JADX INFO: renamed from: f */
    public final String m38323f() {
        return this.f33619i;
    }

    /* JADX INFO: renamed from: g */
    public final List m38324g() {
        return this.f33615c;
    }

    /* JADX INFO: renamed from: h */
    public final List m38325h() {
        return this.f33621o;
    }

    /* JADX INFO: renamed from: i */
    public final String m38326i() {
        return this.f33616d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f33613a);
        out.writeString(this.f33614b);
        out.writeStringList(this.f33615c);
        out.writeString(this.f33616d);
        out.writeString(this.f33617e);
        out.writeSerializable(this.f33618f);
        out.writeString(this.f33619i);
        out.writeSerializable(this.f33620n);
        out.writeStringList(this.f33621o);
    }

    private C8960c(b bVar) {
        this.f33613a = bVar.m38333f();
        this.f33614b = bVar.m38330c();
        this.f33615c = bVar.m38335h();
        this.f33616d = bVar.m38337j();
        this.f33617e = bVar.m38331d();
        this.f33618f = bVar.m38329b();
        this.f33619i = bVar.m38334g();
        this.f33620n = bVar.m38332e();
        this.f33621o = bVar.m38336i();
    }

    public C8960c(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33613a = parcel.readString();
        this.f33614b = parcel.readString();
        this.f33615c = parcel.createStringArrayList();
        this.f33616d = parcel.readString();
        this.f33617e = parcel.readString();
        this.f33618f = (a) parcel.readSerializable();
        this.f33619i = parcel.readString();
        this.f33620n = (e) parcel.readSerializable();
        this.f33621o = parcel.createStringArrayList();
    }
}
