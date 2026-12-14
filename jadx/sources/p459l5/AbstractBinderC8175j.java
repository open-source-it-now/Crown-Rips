package p459l5;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: l5.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8175j extends AbstractBinderC8172g implements InterfaceC8176k {
    /* JADX INFO: renamed from: z */
    public static InterfaceC8176k m35207z(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8176k ? (InterfaceC8176k) iInterfaceQueryLocalInterface : new C8174i(iBinder);
    }
}
