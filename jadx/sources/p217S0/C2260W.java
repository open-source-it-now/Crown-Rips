package p217S0;

import android.os.Handler;
import android.os.Looper;
import androidx.privacysandbox.ads.adservices.measurement.ExecutorC3782k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p378f1.AbstractC6407e;
import p378f1.ThreadFactoryC6408f;

/* JADX INFO: renamed from: S0.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2260W {

    /* JADX INFO: renamed from: e */
    public static Executor f7703e;

    /* JADX INFO: renamed from: a */
    private final Set f7704a;

    /* JADX INFO: renamed from: b */
    private final Set f7705b;

    /* JADX INFO: renamed from: c */
    private final Handler f7706c;

    /* JADX INFO: renamed from: d */
    private volatile C2258U f7707d;

    /* JADX INFO: renamed from: S0.W$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends FutureTask {

        /* JADX INFO: renamed from: a */
        private C2260W f7708a;

        a(C2260W c2260w, Callable callable) {
            super(callable);
            this.f7708a = c2260w;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                if (isCancelled()) {
                    this.f7708a = null;
                    return;
                }
                try {
                    this.f7708a.m8825l((C2258U) get());
                } catch (InterruptedException | ExecutionException e10) {
                    this.f7708a.m8825l(new C2258U(e10));
                }
                this.f7708a = null;
            } catch (Throwable th) {
                this.f7708a = null;
                throw th;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f7703e = new ExecutorC3782k();
        } else {
            f7703e = Executors.newCachedThreadPool(new ThreadFactoryC6408f());
        }
    }

    public C2260W(Callable callable) {
        this(callable, false);
    }

    /* JADX INFO: renamed from: f */
    private synchronized void m8821f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f7705b);
        if (arrayList.isEmpty()) {
            AbstractC6407e.m27307d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2254P) it.next()).onResult(th);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m8822g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m8823h();
        } else {
            this.f7706c.post(new Runnable() { // from class: S0.V
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7702a.m8823h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m8823h() {
        C2258U c2258u = this.f7707d;
        if (c2258u == null) {
            return;
        }
        if (c2258u.m8818b() != null) {
            m8824i(c2258u.m8818b());
        } else {
            m8821f(c2258u.m8817a());
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m8824i(Object obj) {
        Iterator it = new ArrayList(this.f7704a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2254P) it.next()).onResult(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m8825l(C2258U c2258u) {
        if (this.f7707d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f7707d = c2258u;
        m8822g();
    }

    /* JADX INFO: renamed from: c */
    public synchronized C2260W m8826c(InterfaceC2254P interfaceC2254P) {
        try {
            C2258U c2258u = this.f7707d;
            if (c2258u != null && c2258u.m8817a() != null) {
                interfaceC2254P.onResult(c2258u.m8817a());
            }
            this.f7705b.add(interfaceC2254P);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C2260W m8827d(InterfaceC2254P interfaceC2254P) {
        try {
            C2258U c2258u = this.f7707d;
            if (c2258u != null && c2258u.m8818b() != null) {
                interfaceC2254P.onResult(c2258u.m8818b());
            }
            this.f7704a.add(interfaceC2254P);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C2258U m8828e() {
        return this.f7707d;
    }

    /* JADX INFO: renamed from: j */
    public synchronized C2260W m8829j(InterfaceC2254P interfaceC2254P) {
        this.f7705b.remove(interfaceC2254P);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public synchronized C2260W m8830k(InterfaceC2254P interfaceC2254P) {
        this.f7704a.remove(interfaceC2254P);
        return this;
    }

    public C2260W(Object obj) {
        this.f7704a = new LinkedHashSet(1);
        this.f7705b = new LinkedHashSet(1);
        this.f7706c = new Handler(Looper.getMainLooper());
        this.f7707d = null;
        m8825l(new C2258U(obj));
    }

    C2260W(Callable callable, boolean z10) {
        this.f7704a = new LinkedHashSet(1);
        this.f7705b = new LinkedHashSet(1);
        this.f7706c = new Handler(Looper.getMainLooper());
        this.f7707d = null;
        if (z10) {
            try {
                m8825l((C2258U) callable.call());
                return;
            } catch (Throwable th) {
                m8825l(new C2258U(th));
                return;
            }
        }
        f7703e.execute(new a(this, callable));
    }
}
