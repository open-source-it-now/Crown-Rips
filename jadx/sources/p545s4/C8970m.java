package p545s4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8970m extends AbstractC8965h {

    /* JADX INFO: renamed from: b */
    private final Uri f33690b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8965h.b f33691c;

    /* JADX INFO: renamed from: d */
    public static final c f33689d = new c(null);
    public static final Parcelable.Creator<C8970m> CREATOR = new b();

    /* JADX INFO: renamed from: s4.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8965h.a {

        /* JADX INFO: renamed from: c */
        private Uri f33692c;

        /* JADX INFO: renamed from: d */
        public C8970m m38434d() {
            return new C8970m(this, null);
        }

        /* JADX INFO: renamed from: e */
        public final Uri m38435e() {
            return this.f33692c;
        }

        /* JADX INFO: renamed from: f */
        public a m38436f(C8970m c8970m) {
            return c8970m == null ? this : m38438h(c8970m.m38433c());
        }

        /* JADX INFO: renamed from: g */
        public final a m38437g(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m38436f((C8970m) parcel.readParcelable(C8970m.class.getClassLoader()));
        }

        /* JADX INFO: renamed from: h */
        public final a m38438h(Uri uri) {
            this.f33692c = uri;
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8970m createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8970m(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8970m[] newArray(int i10) {
            return new C8970m[i10];
        }
    }

    /* JADX INFO: renamed from: s4.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8970m(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // p545s4.AbstractC8965h
    /* JADX INFO: renamed from: b */
    public AbstractC8965h.b mo38389b() {
        return this.f33691c;
    }

    /* JADX INFO: renamed from: c */
    public final Uri m38433c() {
        return this.f33690b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p545s4.AbstractC8965h, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f33690b, 0);
    }

    private C8970m(a aVar) {
        super(aVar);
        this.f33691c = AbstractC8965h.b.VIDEO;
        this.f33690b = aVar.m38435e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8970m(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33691c = AbstractC8965h.b.VIDEO;
        this.f33690b = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
