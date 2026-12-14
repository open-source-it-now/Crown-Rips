package p521q5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: q5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8722d extends AbstractC8719a implements InterfaceC8724f {
    C8722d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // p521q5.InterfaceC8724f
    /* JADX INFO: renamed from: d */
    public final void mo37424d(String str, Bundle bundle, InterfaceC8726h interfaceC8726h) {
        Parcel parcelM37417y = m37417y();
        parcelM37417y.writeString(str);
        AbstractC8721c.m37422c(parcelM37417y, bundle);
        AbstractC8721c.m37423d(parcelM37417y, interfaceC8726h);
        m37418z(2, parcelM37417y);
    }
}
