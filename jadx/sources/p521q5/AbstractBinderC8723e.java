package p521q5;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: q5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8723e extends AbstractBinderC8720b implements InterfaceC8724f {
    /* JADX INFO: renamed from: z */
    public static InterfaceC8724f m37425z(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC8724f ? (InterfaceC8724f) iInterfaceQueryLocalInterface : new C8722d(iBinder);
    }
}
