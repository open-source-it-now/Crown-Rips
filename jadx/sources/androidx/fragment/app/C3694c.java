package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3694c implements Parcelable {
    public static final Parcelable.Creator<C3694c> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    final List f14674a;

    /* JADX INFO: renamed from: b */
    final List f14675b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3694c createFromParcel(Parcel parcel) {
            return new C3694c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3694c[] newArray(int i10) {
            return new C3694c[i10];
        }
    }

    C3694c(Parcel parcel) {
        this.f14674a = parcel.createStringArrayList();
        this.f14675b = parcel.createTypedArrayList(C3693b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f14674a);
        parcel.writeTypedList(this.f14675b);
    }
}
