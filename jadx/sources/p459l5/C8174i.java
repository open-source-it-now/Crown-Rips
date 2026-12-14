package p459l5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: l5.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8174i extends AbstractC8166a implements InterfaceC8176k {
    C8174i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p459l5.InterfaceC8176k
    /* JADX INFO: renamed from: s */
    public final void mo35206s(String str, Bundle bundle, InterfaceC8178m interfaceC8178m) {
        Parcel parcelM35196y = m35196y();
        parcelM35196y.writeString(str);
        AbstractC8173h.m35205c(parcelM35196y, bundle);
        parcelM35196y.writeStrongBinder(interfaceC8178m);
        m35197z(2, parcelM35196y);
    }
}
