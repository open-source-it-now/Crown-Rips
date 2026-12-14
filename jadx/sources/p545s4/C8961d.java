package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8961d extends AbstractC8962e {

    /* JADX INFO: renamed from: i */
    private String f33641i;

    /* JADX INFO: renamed from: n */
    private C8958a f33642n;

    /* JADX INFO: renamed from: o */
    private C8959b f33643o;

    /* JADX INFO: renamed from: p */
    public static final b f33640p = new b(null);
    public static final Parcelable.Creator<C8961d> CREATOR = new a();

    /* JADX INFO: renamed from: s4.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8961d createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8961d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8961d[] newArray(int i10) {
            return new C8961d[i10];
        }
    }

    /* JADX INFO: renamed from: s4.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8961d(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33641i = parcel.readString();
        this.f33642n = new C8958a.a().m38304c(parcel).m38302a();
        this.f33643o = new C8959b.a().m38314c(parcel).m38312a();
    }

    /* JADX INFO: renamed from: h */
    public final C8958a m38349h() {
        return this.f33642n;
    }

    /* JADX INFO: renamed from: i */
    public final String m38350i() {
        return this.f33641i;
    }

    /* JADX INFO: renamed from: j */
    public final C8959b m38351j() {
        return this.f33643o;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f33641i);
        out.writeParcelable(this.f33642n, 0);
        out.writeParcelable(this.f33643o, 0);
    }
}
