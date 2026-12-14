package p521q5;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: q5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8725g extends AbstractBinderC8720b implements InterfaceC8726h {
    public AbstractBinderC8725g() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // p521q5.AbstractBinderC8720b
    /* JADX INFO: renamed from: y */
    protected final boolean mo37419y(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC8721c.m37420a(parcel, Bundle.CREATOR);
        AbstractC8721c.m37421b(parcel);
        zzb(bundle);
        return true;
    }
}
