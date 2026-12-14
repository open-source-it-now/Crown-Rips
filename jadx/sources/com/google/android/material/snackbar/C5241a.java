package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3267b;

/* JADX INFO: renamed from: com.google.android.material.snackbar.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5241a {

    /* JADX INFO: renamed from: c */
    private static C5241a f21139c;

    /* JADX INFO: renamed from: a */
    private final Object f21140a = new Object();

    /* JADX INFO: renamed from: b */
    private final Handler f21141b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C5241a c5241a = C5241a.this;
            AbstractC3267b.m12643a(message.obj);
            c5241a.m23372c(null);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {
    }

    private C5241a() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m23369a(c cVar, int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    static C5241a m23370b() {
        if (f21139c == null) {
            f21139c = new C5241a();
        }
        return f21139c;
    }

    /* JADX INFO: renamed from: d */
    private boolean m23371d(b bVar) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    void m23372c(c cVar) {
        synchronized (this.f21140a) {
            m23369a(cVar, 2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m23373e(b bVar) {
        synchronized (this.f21140a) {
            try {
                if (m23371d(bVar)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m23374f(b bVar) {
        synchronized (this.f21140a) {
            try {
                if (m23371d(bVar)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
