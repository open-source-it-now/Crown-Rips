package p545s4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8958a implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final Bundle f33607a;

    /* JADX INFO: renamed from: b */
    public static final c f33606b = new c(null);
    public static final Parcelable.Creator<C8958a> CREATOR = new b();

    /* JADX INFO: renamed from: s4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Bundle f33608a = new Bundle();

        /* JADX INFO: renamed from: a */
        public C8958a m38302a() {
            return new C8958a(this, null);
        }

        /* JADX INFO: renamed from: b */
        public final Bundle m38303b() {
            return this.f33608a;
        }

        /* JADX INFO: renamed from: c */
        public final a m38304c(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return m38305d((C8958a) parcel.readParcelable(C8958a.class.getClassLoader()));
        }

        /* JADX INFO: renamed from: d */
        public a m38305d(C8958a c8958a) {
            if (c8958a != null) {
                this.f33608a.putAll(c8958a.f33607a);
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: s4.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8958a createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C8958a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8958a[] newArray(int i10) {
            return new C8958a[i10];
        }
    }

    /* JADX INFO: renamed from: s4.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public /* synthetic */ C8958a(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final Object m38300b(String str) {
        Bundle bundle = this.f33607a;
        if (bundle != null) {
            return bundle.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Set m38301c() {
        Bundle bundle = this.f33607a;
        Set<String> setKeySet = bundle != null ? bundle.keySet() : null;
        return setKeySet == null ? AbstractC7953V.m34364e() : setKeySet;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i10) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeBundle(this.f33607a);
    }

    private C8958a(a aVar) {
        this.f33607a = aVar.m38303b();
    }

    public C8958a(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f33607a = parcel.readBundle(C8958a.class.getClassLoader());
    }
}
