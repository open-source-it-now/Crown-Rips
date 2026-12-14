package p338c0;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.C3503q;
import java.util.ArrayList;

/* JADX INFO: renamed from: c0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4047c {

    /* JADX INFO: renamed from: j */
    private static final ThreadLocal f16634j = new ThreadLocal();

    /* JADX INFO: renamed from: e */
    private InterfaceC4054j f16639e;

    /* JADX INFO: renamed from: i */
    public e f16643i;

    /* JADX INFO: renamed from: a */
    private final C3503q f16635a = new C3503q();

    /* JADX INFO: renamed from: b */
    final ArrayList f16636b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final b f16637c = new b();

    /* JADX INFO: renamed from: d */
    private final Runnable f16638d = new Runnable() { // from class: c0.b
        @Override // java.lang.Runnable
        public final void run() {
            this.f16633a.f16637c.m18288a();
        }
    };

    /* JADX INFO: renamed from: f */
    long f16640f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f16641g = false;

    /* JADX INFO: renamed from: h */
    public float f16642h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: a */
        public void m18288a() {
            C4047c.this.f16640f = SystemClock.uptimeMillis();
            C4047c c4047c = C4047c.this;
            c4047c.m18284f(c4047c.f16640f);
            if (C4047c.this.f16636b.size() > 0) {
                C4047c.this.f16639e.mo18293a(C4047c.this.f16638d);
            }
        }
    }

    /* JADX INFO: renamed from: c0.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface c {
        /* JADX INFO: renamed from: a */
        boolean mo18289a(long j10);
    }

    /* JADX INFO: renamed from: c0.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class d implements e {

        /* JADX INFO: renamed from: a */
        ValueAnimator.DurationScaleChangeListener f16645a;

        public d() {
        }

        @Override // p338c0.C4047c.e
        /* JADX INFO: renamed from: a */
        public boolean mo18291a() {
            if (this.f16645a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: c0.f
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f10) {
                    C4047c.this.f16642h = f10;
                }
            };
            this.f16645a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }

        @Override // p338c0.C4047c.e
        public boolean unregister() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f16645a);
            this.f16645a = null;
            return zUnregisterDurationScaleChangeListener;
        }
    }

    /* JADX INFO: renamed from: c0.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo18291a();

        boolean unregister();
    }

    /* JADX INFO: renamed from: c0.c$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f implements InterfaceC4054j {

        /* JADX INFO: renamed from: a */
        private final Choreographer f16647a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b */
        private final Looper f16648b = Looper.myLooper();

        f() {
        }

        @Override // p338c0.InterfaceC4054j
        /* JADX INFO: renamed from: a */
        public void mo18293a(final Runnable runnable) {
            this.f16647a.postFrameCallback(new Choreographer.FrameCallback() { // from class: c0.g
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    runnable.run();
                }
            });
        }

        @Override // p338c0.InterfaceC4054j
        /* JADX INFO: renamed from: b */
        public boolean mo18294b() {
            return Thread.currentThread() == this.f16648b.getThread();
        }
    }

    public C4047c(InterfaceC4054j interfaceC4054j) {
        this.f16639e = interfaceC4054j;
    }

    /* JADX INFO: renamed from: e */
    private void m18280e() {
        if (this.f16641g) {
            for (int size = this.f16636b.size() - 1; size >= 0; size--) {
                if (this.f16636b.get(size) == null) {
                    this.f16636b.remove(size);
                }
            }
            if (this.f16636b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f16643i.unregister();
            }
            this.f16641g = false;
        }
    }

    /* JADX INFO: renamed from: h */
    static C4047c m18281h() {
        ThreadLocal threadLocal = f16634j;
        if (threadLocal.get() == null) {
            threadLocal.set(new C4047c(new f()));
        }
        return (C4047c) threadLocal.get();
    }

    /* JADX INFO: renamed from: i */
    private boolean m18282i(c cVar, long j10) {
        Long l10 = (Long) this.f16635a.get(cVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f16635a.remove(cVar);
        return true;
    }

    /* JADX INFO: renamed from: d */
    void m18283d(c cVar, long j10) {
        if (this.f16636b.size() == 0) {
            this.f16639e.mo18293a(this.f16638d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f16642h = ValueAnimator.getDurationScale();
                if (this.f16643i == null) {
                    this.f16643i = new d();
                }
                this.f16643i.mo18291a();
            }
        }
        if (!this.f16636b.contains(cVar)) {
            this.f16636b.add(cVar);
        }
        if (j10 > 0) {
            this.f16635a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    /* JADX INFO: renamed from: f */
    void m18284f(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f16636b.size(); i10++) {
            c cVar = (c) this.f16636b.get(i10);
            if (cVar != null && m18282i(cVar, jUptimeMillis)) {
                cVar.mo18289a(j10);
            }
        }
        m18280e();
    }

    /* JADX INFO: renamed from: g */
    public float m18285g() {
        return this.f16642h;
    }

    /* JADX INFO: renamed from: j */
    boolean m18286j() {
        return this.f16639e.mo18294b();
    }

    /* JADX INFO: renamed from: k */
    void m18287k(c cVar) {
        this.f16635a.remove(cVar);
        int iIndexOf = this.f16636b.indexOf(cVar);
        if (iIndexOf >= 0) {
            this.f16636b.set(iIndexOf, null);
            this.f16641g = true;
        }
    }
}
