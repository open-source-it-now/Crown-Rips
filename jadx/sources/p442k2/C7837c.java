package p442k2;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p182P1.InterfaceC1897b;

/* JADX INFO: renamed from: k2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C7837c extends AbstractC7836b {

    /* JADX INFO: renamed from: f */
    private final InterfaceC1897b f30381f;

    /* JADX INFO: renamed from: g */
    private final ScheduledExecutorService f30382g;

    /* JADX INFO: renamed from: h */
    private boolean f30383h;

    /* JADX INFO: renamed from: i */
    private long f30384i;

    /* JADX INFO: renamed from: j */
    private long f30385j;

    /* JADX INFO: renamed from: k */
    private long f30386k;

    /* JADX INFO: renamed from: l */
    private b f30387l;

    /* JADX INFO: renamed from: m */
    private final Runnable f30388m;

    /* JADX INFO: renamed from: k2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C7837c.this) {
                try {
                    C7837c.this.f30383h = false;
                    if (!C7837c.this.m34046t()) {
                        C7837c.this.m34047u();
                    } else if (C7837c.this.f30387l != null) {
                        C7837c.this.f30387l.mo34048f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: k2.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: f */
        void mo34048f();
    }

    private C7837c(InterfaceC7835a interfaceC7835a, b bVar, InterfaceC1897b interfaceC1897b, ScheduledExecutorService scheduledExecutorService) {
        super(interfaceC7835a);
        this.f30383h = false;
        this.f30385j = 2000L;
        this.f30386k = 1000L;
        this.f30388m = new a();
        this.f30387l = bVar;
        this.f30381f = interfaceC1897b;
        this.f30382g = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC7836b m34044r(InterfaceC7835a interfaceC7835a, InterfaceC1897b interfaceC1897b, ScheduledExecutorService scheduledExecutorService) {
        return m34045s(interfaceC7835a, (b) interfaceC7835a, interfaceC1897b, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC7836b m34045s(InterfaceC7835a interfaceC7835a, b bVar, InterfaceC1897b interfaceC1897b, ScheduledExecutorService scheduledExecutorService) {
        return new C7837c(interfaceC7835a, bVar, interfaceC1897b, scheduledExecutorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public boolean m34046t() {
        return this.f30381f.now() - this.f30384i > this.f30385j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public synchronized void m34047u() {
        if (!this.f30383h) {
            this.f30383h = true;
            this.f30382g.schedule(this.f30388m, this.f30386k, TimeUnit.MILLISECONDS);
        }
    }

    @Override // p442k2.AbstractC7836b, p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: n */
    public boolean mo34033n(Drawable drawable, Canvas canvas, int i10) {
        this.f30384i = this.f30381f.now();
        boolean zMo34033n = super.mo34033n(drawable, canvas, i10);
        m34047u();
        return zMo34033n;
    }
}
