package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5397a implements IInterface {

    /* JADX INFO: renamed from: a */
    private final IBinder f21587a;

    /* JADX INFO: renamed from: b */
    private final String f21588b;

    protected AbstractC5397a(IBinder iBinder, String str) {
        this.f21587a = iBinder;
        this.f21588b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f21587a;
    }

    /* JADX INFO: renamed from: y */
    protected final Parcel m23840y() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f21588b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: z */
    protected final void m23841z(int i10, Parcel parcel) {
        try {
            this.f21587a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
