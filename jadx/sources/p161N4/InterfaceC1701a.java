package p161N4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p619y4.AbstractBinderC9390b;
import p619y4.AbstractC9389a;
import p619y4.AbstractC9391c;

/* JADX INFO: renamed from: N4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1701a extends IInterface {

    /* JADX INFO: renamed from: N4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends AbstractBinderC9390b implements InterfaceC1701a {

        /* JADX INFO: renamed from: N4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static class C9528a extends AbstractC9389a implements InterfaceC1701a {
            C9528a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // p161N4.InterfaceC1701a
            /* JADX INFO: renamed from: c */
            public final Bundle mo6575c(Bundle bundle) {
                Parcel parcelM40025y = m40025y();
                AbstractC9391c.m40028b(parcelM40025y, bundle);
                Parcel parcelM40026z = m40026z(parcelM40025y);
                Bundle bundle2 = (Bundle) AbstractC9391c.m40027a(parcelM40026z, Bundle.CREATOR);
                parcelM40026z.recycle();
                return bundle2;
            }
        }

        /* JADX INFO: renamed from: y */
        public static InterfaceC1701a m6576y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC1701a ? (InterfaceC1701a) iInterfaceQueryLocalInterface : new C9528a(iBinder);
        }
    }

    /* JADX INFO: renamed from: c */
    Bundle mo6575c(Bundle bundle);
}
