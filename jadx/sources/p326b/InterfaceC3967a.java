package p326b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: b.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3967a extends IInterface {

    /* JADX INFO: renamed from: i */
    public static final String f16267i = "android$support$customtabs$ICustomTabsCallback".replace('$', '.');

    /* JADX INFO: renamed from: b.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Object m18018c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static void m18019d(Parcel parcel, Parcelable parcelable, int i10) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i10);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    Bundle mo14061g(String str, Bundle bundle);

    /* JADX INFO: renamed from: m */
    void mo14062m(int i10, int i11, Bundle bundle);

    /* JADX INFO: renamed from: n */
    void mo14063n(String str, Bundle bundle);

    /* JADX INFO: renamed from: q */
    void mo14064q(int i10, Bundle bundle);

    /* JADX INFO: renamed from: r */
    void mo14065r(String str, Bundle bundle);

    /* JADX INFO: renamed from: u */
    void mo14066u(Bundle bundle);

    /* JADX INFO: renamed from: v */
    void mo14067v(int i10, Uri uri, boolean z10, Bundle bundle);

    /* JADX INFO: renamed from: b.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends Binder implements InterfaceC3967a {
        public a() {
            attachInterface(this, InterfaceC3967a.f16267i);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = InterfaceC3967a.f16267i;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i10) {
                case 2:
                    mo14064q(parcel.readInt(), (Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    return true;
                case 3:
                    mo14063n(parcel.readString(), (Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    return true;
                case 4:
                    mo14066u((Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    mo14065r(parcel.readString(), (Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    mo14067v(parcel.readInt(), (Uri) b.m18018c(parcel, Uri.CREATOR), parcel.readInt() != 0, (Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    return true;
                case 7:
                    Bundle bundleMo14061g = mo14061g(parcel.readString(), (Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.m18019d(parcel2, bundleMo14061g, 1);
                    return true;
                case 8:
                    mo14062m(parcel.readInt(), parcel.readInt(), (Bundle) b.m18018c(parcel, Bundle.CREATOR));
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
