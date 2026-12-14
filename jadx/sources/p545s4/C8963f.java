package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8963f implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final String f33657a;

    /* JADX INFO: renamed from: b */
    public static final c f33656b = new c(null);
    public static final Parcelable.Creator<C8963f> CREATOR = new b();

    /* JADX INFO: renamed from: s4.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f33658a;

        /* JADX INFO: renamed from: a */
        public C8963f m38375a() {
            return new C8963f(this, null);
        }

        /* JADX INFO: renamed from: b */
        public final String m38376b() {
            return this.f33658a;
        }

        /* JADX INFO: renamed from: c */
        public a m38377c(C8963f c8963f) {
            return c8963f == null ? this : m38379e(c8963f.m38374a());
        }

        /* JADX INFO: renamed from: d */
        public final a m38378d(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m38377c((C8963f) parcel.readParcelable(C8963f.class.getClassLoader()));
        }

        /* JADX INFO: renamed from: e */
        public final a m38379e(String str) {
            this.f33658a = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8963f createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8963f(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8963f[] newArray(int i10) {
            return new C8963f[i10];
        }
    }

    /* JADX INFO: renamed from: s4.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8963f(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    /* JADX INFO: renamed from: a */
    public final String m38374a() {
        return this.f33657a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f33657a);
    }

    private C8963f(a aVar) {
        this.f33657a = aVar.m38376b();
    }

    public C8963f(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33657a = parcel.readString();
    }
}
