package p509p5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: p5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8597b implements Parcelable {
    public static final Parcelable.Creator<AbstractC8597b> CREATOR = new C8601f();

    /* JADX INFO: renamed from: a */
    abstract PendingIntent mo37139a();

    /* JADX INFO: renamed from: b */
    abstract boolean mo37140b();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(mo37139a(), 0);
        parcel.writeInt(mo37140b() ? 1 : 0);
    }
}
