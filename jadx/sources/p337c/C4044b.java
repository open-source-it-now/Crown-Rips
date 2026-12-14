package p337c;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: c.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4044b implements Parcelable {
    public static final Parcelable.Creator<C4044b> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    final boolean f16626a = false;

    /* JADX INFO: renamed from: b */
    final Handler f16627b = null;

    /* JADX INFO: renamed from: c */
    InterfaceC4043a f16628c;

    /* JADX INFO: renamed from: c.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4044b createFromParcel(Parcel parcel) {
            return new C4044b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4044b[] newArray(int i10) {
            return new C4044b[i10];
        }
    }

    /* JADX INFO: renamed from: c.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends InterfaceC4043a.a {
        b() {
        }

        @Override // p337c.InterfaceC4043a
        /* JADX INFO: renamed from: x */
        public void mo18270x(int i10, Bundle bundle) {
            C4044b c4044b = C4044b.this;
            Handler handler = c4044b.f16627b;
            if (handler != null) {
                handler.post(c4044b.new c(i10, bundle));
            } else {
                c4044b.mo12590a(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: c.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final int f16630a;

        /* JADX INFO: renamed from: b */
        final Bundle f16631b;

        c(int i10, Bundle bundle) {
            this.f16630a = i10;
            this.f16631b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4044b.this.mo12590a(this.f16630a, this.f16631b);
        }
    }

    C4044b(Parcel parcel) {
        this.f16628c = InterfaceC4043a.a.m18271y(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f16628c == null) {
                    this.f16628c = new b();
                }
                parcel.writeStrongBinder(this.f16628c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo12590a(int i10, Bundle bundle) {
    }
}
