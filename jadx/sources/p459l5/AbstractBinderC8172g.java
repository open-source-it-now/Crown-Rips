package p459l5;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: l5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8172g extends Binder implements IInterface {
    protected AbstractBinderC8172g(String str) {
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        return mo35202y(i10, parcel, parcel2, i11);
    }

    /* JADX INFO: renamed from: y */
    protected abstract boolean mo35202y(int i10, Parcel parcel, Parcel parcel2, int i11);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
