package p459l5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: l5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8166a implements IInterface {

    /* JADX INFO: renamed from: a */
    private final IBinder f31077a;

    /* JADX INFO: renamed from: b */
    private final String f31078b = "com.google.android.play.core.appupdate.protocol.IAppUpdateService";

    protected AbstractC8166a(IBinder iBinder, String str) {
        this.f31077a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f31077a;
    }

    /* JADX INFO: renamed from: y */
    protected final Parcel m35196y() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f31078b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: z */
    protected final void m35197z(int i10, Parcel parcel) {
        try {
            this.f31077a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
