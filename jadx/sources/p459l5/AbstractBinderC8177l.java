package p459l5;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: l5.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8177l extends AbstractBinderC8172g implements InterfaceC8178m {
    public AbstractBinderC8177l() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // p459l5.AbstractBinderC8172g
    /* JADX INFO: renamed from: y */
    protected final boolean mo35202y(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            Bundle bundle = (Bundle) AbstractC8173h.m35203a(parcel, Bundle.CREATOR);
            AbstractC8173h.m35204b(parcel);
            mo34090l(bundle);
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) AbstractC8173h.m35203a(parcel, Bundle.CREATOR);
        AbstractC8173h.m35204b(parcel);
        zzb(bundle2);
        return true;
    }
}
