package p532r4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p545s4.AbstractC8962e;

/* JADX INFO: renamed from: r4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8871j extends AbstractC8962e {

    /* JADX INFO: renamed from: i */
    private final String f33214i;

    /* JADX INFO: renamed from: n */
    private final String f33215n;

    /* JADX INFO: renamed from: o */
    private final String f33216o;

    /* JADX INFO: renamed from: p */
    private final String f33217p;

    /* JADX INFO: renamed from: q */
    private final String f33218q;

    /* JADX INFO: renamed from: r */
    private final String f33219r;

    /* JADX INFO: renamed from: s */
    private final String f33220s;

    /* JADX INFO: renamed from: t */
    public static final b f33213t = new b(null);
    public static final Parcelable.Creator<C8871j> CREATOR = new a();

    /* JADX INFO: renamed from: r4.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8871j createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8871j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8871j[] newArray(int i10) {
            return new C8871j[i10];
        }
    }

    /* JADX INFO: renamed from: r4.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8871j(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33214i = parcel.readString();
        this.f33215n = parcel.readString();
        this.f33216o = parcel.readString();
        this.f33217p = parcel.readString();
        this.f33218q = parcel.readString();
        this.f33219r = parcel.readString();
        this.f33220s = parcel.readString();
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final String m37941h() {
        return this.f33215n;
    }

    /* JADX INFO: renamed from: i */
    public final String m37942i() {
        return this.f33217p;
    }

    /* JADX INFO: renamed from: j */
    public final String m37943j() {
        return this.f33218q;
    }

    /* JADX INFO: renamed from: k */
    public final String m37944k() {
        return this.f33216o;
    }

    /* JADX INFO: renamed from: l */
    public final String m37945l() {
        return this.f33220s;
    }

    /* JADX INFO: renamed from: m */
    public final String m37946m() {
        return this.f33219r;
    }

    /* JADX INFO: renamed from: n */
    public final String m37947n() {
        return this.f33214i;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f33214i);
        out.writeString(this.f33215n);
        out.writeString(this.f33216o);
        out.writeString(this.f33217p);
        out.writeString(this.f33218q);
        out.writeString(this.f33219r);
        out.writeString(this.f33220s);
    }
}
