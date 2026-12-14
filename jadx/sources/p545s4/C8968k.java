package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8968k extends AbstractC8962e {

    /* JADX INFO: renamed from: i */
    private final List f33682i;

    /* JADX INFO: renamed from: n */
    public static final c f33681n = new c(null);
    public static final Parcelable.Creator<C8968k> CREATOR = new b();

    /* JADX INFO: renamed from: s4.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8962e.a {

        /* JADX INFO: renamed from: g */
        private final List f33683g = new ArrayList();

        /* JADX INFO: renamed from: n */
        public final a m38418n(C8967j c8967j) {
            if (c8967j != null) {
                this.f33683g.add(new C8967j.a().m38407i(c8967j).m38402d());
            }
            return this;
        }

        /* JADX INFO: renamed from: o */
        public final a m38419o(List list) {
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m38418n((C8967j) it.next());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: p */
        public C8968k m38420p() {
            return new C8968k(this, null);
        }

        /* JADX INFO: renamed from: q */
        public final List m38421q() {
            return this.f33683g;
        }

        /* JADX INFO: renamed from: r */
        public a m38422r(C8968k c8968k) {
            return c8968k == null ? this : ((a) super.m38367g(c8968k)).m38419o(c8968k.m38417h());
        }

        /* JADX INFO: renamed from: s */
        public final a m38423s(List list) {
            this.f33683g.clear();
            m38419o(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8968k createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8968k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8968k[] newArray(int i10) {
            return new C8968k[i10];
        }
    }

    /* JADX INFO: renamed from: s4.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8968k(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final List m38417h() {
        return this.f33682i;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        C8967j.a.f33676g.m38414b(out, i10, this.f33682i);
    }

    private C8968k(a aVar) {
        super(aVar);
        this.f33682i = CollectionsKt.m34262T0(aVar.m38421q());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8968k(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33682i = CollectionsKt.m34262T0(C8967j.a.f33676g.m38413a(parcel));
    }
}
