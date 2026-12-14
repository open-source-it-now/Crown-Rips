package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: androidx.room.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3869b extends IInterface {

    /* JADX INFO: renamed from: h */
    public static final String f15587h = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    /* JADX INFO: renamed from: e */
    int mo17388e(InterfaceC3868a interfaceC3868a, String str);

    /* JADX INFO: renamed from: t */
    void mo17389t(int i10, String[] strArr);

    /* JADX INFO: renamed from: w */
    void mo17390w(InterfaceC3868a interfaceC3868a, int i10);

    /* JADX INFO: renamed from: androidx.room.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends Binder implements InterfaceC3869b {

        /* JADX INFO: renamed from: androidx.room.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class C9563a implements InterfaceC3869b {

            /* JADX INFO: renamed from: a */
            private IBinder f15588a;

            C9563a(IBinder iBinder) {
                this.f15588a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f15588a;
            }

            @Override // androidx.room.InterfaceC3869b
            /* JADX INFO: renamed from: e */
            public int mo17388e(InterfaceC3868a interfaceC3868a, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3869b.f15587h);
                    parcelObtain.writeStrongInterface(interfaceC3868a);
                    parcelObtain.writeString(str);
                    this.f15588a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC3869b
            /* JADX INFO: renamed from: t */
            public void mo17389t(int i10, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3869b.f15587h);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.f15588a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC3869b.f15587h);
        }

        /* JADX INFO: renamed from: y */
        public static InterfaceC3869b m17394y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3869b.f15587h);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3869b)) ? new C9563a(iBinder) : (InterfaceC3869b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = InterfaceC3869b.f15587h;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 1) {
                int iMo17388e = mo17388e(InterfaceC3868a.a.m17393y(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo17388e);
            } else if (i10 == 2) {
                mo17390w(InterfaceC3868a.a.m17393y(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                mo17389t(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
