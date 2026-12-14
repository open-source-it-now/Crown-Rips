package p326b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: b.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3968b extends IInterface {

    /* JADX INFO: renamed from: j */
    public static final String f16268j = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* JADX INFO: renamed from: b.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends Binder implements InterfaceC3968b {

        /* JADX INFO: renamed from: b.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class C9566a implements InterfaceC3968b {

            /* JADX INFO: renamed from: a */
            private IBinder f16269a;

            C9566a(IBinder iBinder) {
                this.f16269a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16269a;
            }

            @Override // p326b.InterfaceC3968b
            /* JADX INFO: renamed from: h */
            public boolean mo18020h(InterfaceC3967a interfaceC3967a, Uri uri, Bundle bundle, List list) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3968b.f16268j);
                    parcelObtain.writeStrongInterface(interfaceC3967a);
                    b.m18028d(parcelObtain, uri, 0);
                    b.m18028d(parcelObtain, bundle, 0);
                    b.m18027c(parcelObtain, list, 0);
                    this.f16269a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p326b.InterfaceC3968b
            /* JADX INFO: renamed from: i */
            public boolean mo18021i(long j10) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3968b.f16268j);
                    parcelObtain.writeLong(j10);
                    this.f16269a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p326b.InterfaceC3968b
            /* JADX INFO: renamed from: j */
            public boolean mo18022j(InterfaceC3967a interfaceC3967a) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3968b.f16268j);
                    parcelObtain.writeStrongInterface(interfaceC3967a);
                    this.f16269a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p326b.InterfaceC3968b
            /* JADX INFO: renamed from: p */
            public boolean mo18023p(InterfaceC3967a interfaceC3967a, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC3968b.f16268j);
                    parcelObtain.writeStrongInterface(interfaceC3967a);
                    b.m18028d(parcelObtain, bundle, 0);
                    this.f16269a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: y */
        public static InterfaceC3968b m18024y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC3968b.f16268j);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3968b)) ? new C9566a(iBinder) : (InterfaceC3968b) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: b.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static void m18027c(Parcel parcel, List list, int i10) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i11 = 0; i11 < size; i11++) {
                m18028d(parcel, (Parcelable) list.get(i11), i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m18028d(Parcel parcel, Parcelable parcelable, int i10) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    boolean mo18020h(InterfaceC3967a interfaceC3967a, Uri uri, Bundle bundle, List list);

    /* JADX INFO: renamed from: i */
    boolean mo18021i(long j10);

    /* JADX INFO: renamed from: j */
    boolean mo18022j(InterfaceC3967a interfaceC3967a);

    /* JADX INFO: renamed from: p */
    boolean mo18023p(InterfaceC3967a interfaceC3967a, Bundle bundle);
}
