package p521q5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: q5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8719a implements IInterface {

    /* JADX INFO: renamed from: a */
    private final IBinder f32701a;

    /* JADX INFO: renamed from: b */
    private final String f32702b = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    protected AbstractC8719a(IBinder iBinder, String str) {
        this.f32701a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f32701a;
    }

    /* JADX INFO: renamed from: y */
    protected final Parcel m37417y() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f32702b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: z */
    protected final void m37418z(int i10, Parcel parcel) {
        try {
            this.f32701a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
