package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5386O extends AbstractC5397a implements InterfaceC5388Q {
    C5386O(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC5388Q
    /* JADX INFO: renamed from: a */
    public final void mo23830a(Bundle bundle, InterfaceC5392V interfaceC5392V) {
        Parcel parcelM23840y = m23840y();
        AbstractC5377F.m23820c(parcelM23840y, bundle);
        parcelM23840y.writeStrongBinder(interfaceC5392V);
        m23841z(3, parcelM23840y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC5388Q
    /* JADX INFO: renamed from: b */
    public final void mo23831b(Bundle bundle, InterfaceC5390T interfaceC5390T) {
        Parcel parcelM23840y = m23840y();
        AbstractC5377F.m23820c(parcelM23840y, bundle);
        parcelM23840y.writeStrongBinder(interfaceC5390T);
        m23841z(2, parcelM23840y);
    }
}
