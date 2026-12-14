package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
import p096I.C0899d;

/* JADX INFO: renamed from: androidx.biometric.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3463g {

    /* JADX INFO: renamed from: a */
    private final c f12899a = new a();

    /* JADX INFO: renamed from: b */
    private CancellationSignal f12900b;

    /* JADX INFO: renamed from: c */
    private C0899d f12901c;

    /* JADX INFO: renamed from: androidx.biometric.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements c {
        a() {
        }

        @Override // androidx.biometric.C3463g.c
        /* JADX INFO: renamed from: a */
        public C0899d mo14003a() {
            return new C0899d();
        }

        @Override // androidx.biometric.C3463g.c
        /* JADX INFO: renamed from: b */
        public CancellationSignal mo14004b() {
            return b.m14006b();
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        static void m14005a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        /* JADX INFO: renamed from: b */
        static CancellationSignal m14006b() {
            return new CancellationSignal();
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface c {
        /* JADX INFO: renamed from: a */
        C0899d mo14003a();

        /* JADX INFO: renamed from: b */
        CancellationSignal mo14004b();
    }

    C3463g() {
    }

    /* JADX INFO: renamed from: a */
    void m14000a() {
        CancellationSignal cancellationSignal = this.f12900b;
        if (cancellationSignal != null) {
            try {
                b.m14005a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f12900b = null;
        }
        C0899d c0899d = this.f12901c;
        if (c0899d != null) {
            try {
                c0899d.m3441a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f12901c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    CancellationSignal m14001b() {
        if (this.f12900b == null) {
            this.f12900b = this.f12899a.mo14004b();
        }
        return this.f12900b;
    }

    /* JADX INFO: renamed from: c */
    C0899d m14002c() {
        if (this.f12901c == null) {
            this.f12901c = this.f12899a.mo14003a();
        }
        return this.f12901c;
    }
}
