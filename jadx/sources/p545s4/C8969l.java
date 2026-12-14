package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8969l extends AbstractC8962e {

    /* JADX INFO: renamed from: i */
    private final AbstractC8965h f33685i;

    /* JADX INFO: renamed from: n */
    private final C8967j f33686n;

    /* JADX INFO: renamed from: o */
    private final List f33687o;

    /* JADX INFO: renamed from: p */
    private final String f33688p;

    /* JADX INFO: renamed from: q */
    public static final b f33684q = new b(null);
    public static final Parcelable.Creator<C8969l> CREATOR = new a();

    /* JADX INFO: renamed from: s4.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8969l createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8969l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8969l[] newArray(int i10) {
            return new C8969l[i10];
        }
    }

    /* JADX INFO: renamed from: s4.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8969l(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33685i = (AbstractC8965h) parcel.readParcelable(AbstractC8965h.class.getClassLoader());
        this.f33686n = (C8967j) parcel.readParcelable(C8967j.class.getClassLoader());
        this.f33687o = m38426g(parcel);
        this.f33688p = parcel.readString();
    }

    /* JADX INFO: renamed from: g */
    private final List m38426g(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return CollectionsKt.m34262T0(arrayList);
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final String m38427h() {
        return this.f33688p;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC8965h m38428i() {
        return this.f33685i;
    }

    /* JADX INFO: renamed from: j */
    public final List m38429j() {
        List list = this.f33687o;
        if (list != null) {
            return CollectionsKt.m34262T0(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final C8967j m38430k() {
        return this.f33686n;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeParcelable(this.f33685i, 0);
        out.writeParcelable(this.f33686n, 0);
        out.writeStringList(m38429j());
        out.writeString(this.f33688p);
    }
}
