package io.sentry.android.core;

import com.facebook.react.modules.appstate.AppStateModule;
import io.sentry.C6974L3;
import io.sentry.C7410e;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.transport.C7649m;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.C7678a;
import io.sentry.util.C7694p;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.android.core.H0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7073H0 implements AppState.InterfaceC7058a {

    /* JADX INFO: renamed from: a */
    private final AtomicLong f27910a;

    /* JADX INFO: renamed from: b */
    private final long f27911b;

    /* JADX INFO: renamed from: c */
    private TimerTask f27912c;

    /* JADX INFO: renamed from: d */
    private final C7694p f27913d;

    /* JADX INFO: renamed from: e */
    private final C7678a f27914e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC7046a0 f27915f;

    /* JADX INFO: renamed from: i */
    private final boolean f27916i;

    /* JADX INFO: renamed from: n */
    private final boolean f27917n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC7651o f27918o;

    /* JADX INFO: renamed from: io.sentry.android.core.H0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C7073H0.this.f27916i) {
                C7073H0.this.f27915f.mo30561m();
            }
            C7073H0.this.f27915f.mo30559j().getReplayController().stop();
            C7073H0.this.f27915f.mo30559j().getContinuousProfiler().mo30533a(false);
        }
    }

    C7073H0(InterfaceC7046a0 interfaceC7046a0, long j10, boolean z10, boolean z11) {
        this(interfaceC7046a0, j10, z10, z11, C7649m.m33294b());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30945a(C7073H0 c7073h0, InterfaceC7035Y interfaceC7035Y) {
        C6974L3 c6974l3Mo30422u;
        if (c7073h0.f27910a.get() != 0 || (c6974l3Mo30422u = interfaceC7035Y.mo30422u()) == null || c6974l3Mo30422u.m30583k() == null) {
            return;
        }
        c7073h0.f27910a.set(c6974l3Mo30422u.m30583k().getTime());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Timer m30946b() {
        return new Timer(true);
    }

    /* JADX INFO: renamed from: f */
    private void m30949f(String str) {
        if (this.f27917n) {
            C7410e c7410e = new C7410e();
            c7410e.m32103C("navigation");
            c7410e.m32116x("state", str);
            c7410e.m32115w("app.lifecycle");
            c7410e.m32117y(EnumC7422f3.INFO);
            this.f27915f.mo30552c(c7410e);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m30950h() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27914e.m33360a();
        try {
            TimerTask timerTask = this.f27912c;
            if (timerTask != null) {
                timerTask.cancel();
                this.f27912c = null;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m30951i() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27914e.m33360a();
        try {
            m30950h();
            this.f27912c = new a();
            ((Timer) this.f27913d.m33419a()).schedule(this.f27912c, this.f27911b);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m30952j() {
        m30950h();
        long jMo31068a = this.f27918o.mo31068a();
        this.f27915f.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.core.G0
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                C7073H0.m30945a(this.f27908a, interfaceC7035Y);
            }
        });
        long j10 = this.f27910a.get();
        if (j10 == 0 || j10 + this.f27911b <= jMo31068a) {
            if (this.f27916i) {
                this.f27915f.mo30562n();
            }
            this.f27915f.mo30559j().getReplayController().start();
        }
        this.f27915f.mo30559j().getReplayController().resume();
        this.f27910a.set(jMo31068a);
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: c */
    public void mo30851c() {
        m30952j();
        m30949f("foreground");
    }

    @Override // io.sentry.android.core.AppState.InterfaceC7058a
    /* JADX INFO: renamed from: g */
    public void mo30852g() {
        this.f27910a.set(this.f27918o.mo31068a());
        this.f27915f.mo30559j().getReplayController().pause();
        m30951i();
        m30949f(AppStateModule.APP_STATE_BACKGROUND);
    }

    C7073H0(InterfaceC7046a0 interfaceC7046a0, long j10, boolean z10, boolean z11, InterfaceC7651o interfaceC7651o) {
        this.f27910a = new AtomicLong(0L);
        this.f27913d = new C7694p(new C7694p.a() { // from class: io.sentry.android.core.F0
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7073H0.m30946b();
            }
        });
        this.f27914e = new C7678a();
        this.f27911b = j10;
        this.f27916i = z10;
        this.f27917n = z11;
        this.f27915f = interfaceC7046a0;
        this.f27918o = interfaceC7651o;
    }
}
