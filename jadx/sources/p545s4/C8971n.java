package p545s4;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8971n extends AbstractC8962e implements Parcelable {

    /* JADX INFO: renamed from: i */
    private final String f33694i;

    /* JADX INFO: renamed from: n */
    private final String f33695n;

    /* JADX INFO: renamed from: o */
    private final C8967j f33696o;

    /* JADX INFO: renamed from: p */
    private final C8970m f33697p;

    /* JADX INFO: renamed from: q */
    public static final c f33693q = new c(null);
    public static final Parcelable.Creator<C8971n> CREATOR = new b();

    /* JADX INFO: renamed from: s4.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8962e.a {

        /* JADX INFO: renamed from: g */
        private String f33698g;

        /* JADX INFO: renamed from: h */
        private String f33699h;

        /* JADX INFO: renamed from: i */
        private C8967j f33700i;

        /* JADX INFO: renamed from: j */
        private C8970m f33701j;

        /* JADX INFO: renamed from: n */
        public C8971n m38445n() {
            return new C8971n(this, null);
        }

        /* JADX INFO: renamed from: o */
        public final String m38446o() {
            return this.f33698g;
        }

        /* JADX INFO: renamed from: p */
        public final String m38447p() {
            return this.f33699h;
        }

        /* JADX INFO: renamed from: q */
        public final C8967j m38448q() {
            return this.f33700i;
        }

        /* JADX INFO: renamed from: r */
        public final C8970m m38449r() {
            return this.f33701j;
        }

        /* JADX INFO: renamed from: s */
        public final a m38450s(String str) {
            this.f33698g = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public final a m38451t(String str) {
            this.f33699h = str;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public final a m38452u(C8967j c8967j) {
            this.f33700i = c8967j != null ? new C8967j.a().m38407i(c8967j).m38402d() : null;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public final a m38453v(C8970m c8970m) {
            if (c8970m == null) {
                return this;
            }
            this.f33701j = new C8970m.a().m38436f(c8970m).m38434d();
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8971n createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8971n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8971n[] newArray(int i10) {
            return new C8971n[i10];
        }
    }

    /* JADX INFO: renamed from: s4.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8971n(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final String m38441h() {
        return this.f33694i;
    }

    /* JADX INFO: renamed from: i */
    public final String m38442i() {
        return this.f33695n;
    }

    /* JADX INFO: renamed from: j */
    public final C8967j m38443j() {
        return this.f33696o;
    }

    /* JADX INFO: renamed from: k */
    public final C8970m m38444k() {
        return this.f33697p;
    }

    @Override // p545s4.AbstractC8962e, android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        super.writeToParcel(out, i10);
        out.writeString(this.f33694i);
        out.writeString(this.f33695n);
        out.writeParcelable(this.f33696o, 0);
        out.writeParcelable(this.f33697p, 0);
    }

    private C8971n(a aVar) {
        super(aVar);
        this.f33694i = aVar.m38446o();
        this.f33695n = aVar.m38447p();
        this.f33696o = aVar.m38448q();
        this.f33697p = aVar.m38449r();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8971n(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33694i = parcel.readString();
        this.f33695n = parcel.readString();
        C8967j.a aVarM38408j = new C8967j.a().m38408j(parcel);
        this.f33696o = (aVarM38408j.m38405g() == null && aVarM38408j.m38403e() == null) ? null : aVarM38408j.m38402d();
        this.f33697p = new C8970m.a().m38437g(parcel).m38434d();
    }
}
