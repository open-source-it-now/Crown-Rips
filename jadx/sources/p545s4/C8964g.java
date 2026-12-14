package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8964g extends AbstractC8962e {

    /* JADX INFO: renamed from: i */
    private final String f33660i;

    /* JADX INFO: renamed from: n */
    public static final c f33659n = new c(null);
    public static final Parcelable.Creator<C8964g> CREATOR = new b();

    /* JADX INFO: renamed from: s4.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8962e.a {

        /* JADX INFO: renamed from: g */
        private String f33661g;

        /* JADX INFO: renamed from: n */
        public C8964g m38383n() {
            return new C8964g(this, null);
        }

        /* JADX INFO: renamed from: o */
        public final String m38384o() {
            return this.f33661g;
        }

        /* JADX INFO: renamed from: p */
        public final a m38385p(String str) {
            this.f33661g = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8964g createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8964g(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8964g[] newArray(int i10) {
            return new C8964g[i10];
        }
    }

    /* JADX INFO: renamed from: s4.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8964g(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final String m38382h() {
        return this.f33660i;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f33660i);
    }

    private C8964g(a aVar) {
        super(aVar);
        this.f33660i = aVar.m38384o();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8964g(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f33660i = source.readString();
    }
}
