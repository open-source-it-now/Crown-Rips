package p096I;

import android.os.CancellationSignal;

/* JADX INFO: renamed from: I.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0899d {

    /* JADX INFO: renamed from: a */
    private boolean f2899a;

    /* JADX INFO: renamed from: b */
    private a f2900b;

    /* JADX INFO: renamed from: c */
    private Object f2901c;

    /* JADX INFO: renamed from: d */
    private boolean f2902d;

    /* JADX INFO: renamed from: I.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        void onCancel();
    }

    /* JADX INFO: renamed from: d */
    private void m3440d() {
        while (this.f2902d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3441a() {
        synchronized (this) {
            try {
                if (this.f2899a) {
                    return;
                }
                this.f2899a = true;
                this.f2902d = true;
                a aVar = this.f2900b;
                Object obj = this.f2901c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f2902d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f2902d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public Object m3442b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f2901c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f2901c = cancellationSignal;
                    if (this.f2899a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f2901c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public void m3443c(a aVar) {
        synchronized (this) {
            try {
                m3440d();
                if (this.f2900b == aVar) {
                    return;
                }
                this.f2900b = aVar;
                if (this.f2899a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
