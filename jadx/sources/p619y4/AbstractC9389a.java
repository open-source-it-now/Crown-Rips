package p619y4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: y4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9389a implements IInterface {

    /* JADX INFO: renamed from: a */
    private final IBinder f35244a;

    /* JADX INFO: renamed from: b */
    private final String f35245b = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    protected AbstractC9389a(IBinder iBinder) {
        this.f35244a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f35244a;
    }

    /* JADX INFO: renamed from: y */
    protected final Parcel m40025y() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f35245b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: z */
    protected final Parcel m40026z(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f35244a.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }
}
