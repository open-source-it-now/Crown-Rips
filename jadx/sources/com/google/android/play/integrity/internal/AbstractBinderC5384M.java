package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC5384M extends AbstractBinderC5373B implements InterfaceC5385N {
    public AbstractBinderC5384M() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }

    @Override // com.google.android.play.integrity.internal.AbstractBinderC5373B
    /* JADX INFO: renamed from: a */
    protected final boolean mo23816a(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            Bundle bundle = (Bundle) AbstractC5377F.m23818a(parcel, Bundle.CREATOR);
            AbstractC5377F.m23819b(parcel);
            mo23788e(bundle);
            return true;
        }
        if (i10 == 3) {
            Bundle bundle2 = (Bundle) AbstractC5377F.m23818a(parcel, Bundle.CREATOR);
            AbstractC5377F.m23819b(parcel);
            mo23786c(bundle2);
            return true;
        }
        if (i10 == 4) {
            Bundle bundle3 = (Bundle) AbstractC5377F.m23818a(parcel, Bundle.CREATOR);
            AbstractC5377F.m23819b(parcel);
            mo23787d(bundle3);
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        Bundle bundle4 = (Bundle) AbstractC5377F.m23818a(parcel, Bundle.CREATOR);
        AbstractC5377F.m23819b(parcel);
        mo23785b(bundle4);
        return true;
    }
}
