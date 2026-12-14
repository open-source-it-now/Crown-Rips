package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3716y implements Parcelable {
    public static final Parcelable.Creator<C3716y> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    ArrayList f14820a;

    /* JADX INFO: renamed from: b */
    ArrayList f14821b;

    /* JADX INFO: renamed from: c */
    C3693b[] f14822c;

    /* JADX INFO: renamed from: d */
    int f14823d;

    /* JADX INFO: renamed from: e */
    String f14824e;

    /* JADX INFO: renamed from: f */
    ArrayList f14825f;

    /* JADX INFO: renamed from: i */
    ArrayList f14826i;

    /* JADX INFO: renamed from: n */
    ArrayList f14827n;

    /* JADX INFO: renamed from: androidx.fragment.app.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3716y createFromParcel(Parcel parcel) {
            return new C3716y(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3716y[] newArray(int i10) {
            return new C3716y[i10];
        }
    }

    public C3716y() {
        this.f14824e = null;
        this.f14825f = new ArrayList();
        this.f14826i = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f14820a);
        parcel.writeStringList(this.f14821b);
        parcel.writeTypedArray(this.f14822c, i10);
        parcel.writeInt(this.f14823d);
        parcel.writeString(this.f14824e);
        parcel.writeStringList(this.f14825f);
        parcel.writeTypedList(this.f14826i);
        parcel.writeTypedList(this.f14827n);
    }

    public C3716y(Parcel parcel) {
        this.f14824e = null;
        this.f14825f = new ArrayList();
        this.f14826i = new ArrayList();
        this.f14820a = parcel.createStringArrayList();
        this.f14821b = parcel.createStringArrayList();
        this.f14822c = (C3693b[]) parcel.createTypedArray(C3693b.CREATOR);
        this.f14823d = parcel.readInt();
        this.f14824e = parcel.readString();
        this.f14825f = parcel.createStringArrayList();
        this.f14826i = parcel.createTypedArrayList(C3694c.CREATOR);
        this.f14827n = parcel.createTypedArrayList(AbstractC3714w.l.CREATOR);
    }
}
