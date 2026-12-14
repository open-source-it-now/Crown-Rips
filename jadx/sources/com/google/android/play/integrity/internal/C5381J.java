package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5381J extends AbstractC5397a implements InterfaceC5383L {
    C5381J(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC5383L
    /* JADX INFO: renamed from: a */
    public final void mo23826a(Bundle bundle, InterfaceC5392V interfaceC5392V) {
        Parcel parcelM23840y = m23840y();
        AbstractC5377F.m23820c(parcelM23840y, bundle);
        parcelM23840y.writeStrongBinder(interfaceC5392V);
        m23841z(6, parcelM23840y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC5383L
    /* JADX INFO: renamed from: k */
    public final void mo23827k(Bundle bundle, InterfaceC5385N interfaceC5385N) {
        Parcel parcelM23840y = m23840y();
        AbstractC5377F.m23820c(parcelM23840y, bundle);
        parcelM23840y.writeStrongBinder(interfaceC5385N);
        m23841z(2, parcelM23840y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.InterfaceC5383L
    /* JADX INFO: renamed from: o */
    public final void mo23828o(Bundle bundle, InterfaceC5385N interfaceC5385N) {
        Parcel parcelM23840y = m23840y();
        AbstractC5377F.m23820c(parcelM23840y, bundle);
        parcelM23840y.writeStrongBinder(interfaceC5385N);
        m23841z(3, parcelM23840y);
    }
}
