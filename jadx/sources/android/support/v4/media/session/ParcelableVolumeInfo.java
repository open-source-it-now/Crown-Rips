package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C3263a();

    /* JADX INFO: renamed from: a */
    public int f11555a;

    /* JADX INFO: renamed from: b */
    public int f11556b;

    /* JADX INFO: renamed from: c */
    public int f11557c;

    /* JADX INFO: renamed from: d */
    public int f11558d;

    /* JADX INFO: renamed from: e */
    public int f11559e;

    /* JADX INFO: renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3263a implements Parcelable.Creator {
        C3263a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f11555a = parcel.readInt();
        this.f11557c = parcel.readInt();
        this.f11558d = parcel.readInt();
        this.f11559e = parcel.readInt();
        this.f11556b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f11555a);
        parcel.writeInt(this.f11557c);
        parcel.writeInt(this.f11558d);
        parcel.writeInt(this.f11559e);
        parcel.writeInt(this.f11556b);
    }
}
