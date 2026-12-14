package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AbstractServiceC3755p;
import androidx.work.AbstractC3953m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends AbstractServiceC3755p implements C3944a.b {

    /* JADX INFO: renamed from: f */
    private static final String f16159f = AbstractC3953m.m17986f("SystemFgService");

    /* JADX INFO: renamed from: i */
    private static SystemForegroundService f16160i = null;

    /* JADX INFO: renamed from: b */
    private Handler f16161b;

    /* JADX INFO: renamed from: c */
    private boolean f16162c;

    /* JADX INFO: renamed from: d */
    C3944a f16163d;

    /* JADX INFO: renamed from: e */
    NotificationManager f16164e;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3941a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f16165a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Notification f16166b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f16167c;

        RunnableC3941a(int i10, Notification notification, int i11) {
            this.f16165a = i10;
            this.f16166b = notification;
            this.f16167c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.startForeground(this.f16165a, this.f16166b, this.f16167c);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3942b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f16169a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Notification f16170b;

        RunnableC3942b(int i10, Notification notification) {
            this.f16169a = i10;
            this.f16170b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f16164e.notify(this.f16169a, this.f16170b);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3943c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f16172a;

        RunnableC3943c(int i10) {
            this.f16172a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f16164e.cancel(this.f16172a);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m17925e() {
        this.f16161b = new Handler(Looper.getMainLooper());
        this.f16164e = (NotificationManager) getApplicationContext().getSystemService("notification");
        C3944a c3944a = new C3944a(getApplicationContext());
        this.f16163d = c3944a;
        c3944a.m17938m(this);
    }

    @Override // androidx.work.impl.foreground.C3944a.b
    /* JADX INFO: renamed from: b */
    public void mo17926b(int i10, int i11, Notification notification) {
        this.f16161b.post(new RunnableC3941a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.C3944a.b
    /* JADX INFO: renamed from: c */
    public void mo17927c(int i10, Notification notification) {
        this.f16161b.post(new RunnableC3942b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.C3944a.b
    /* JADX INFO: renamed from: d */
    public void mo17928d(int i10) {
        this.f16161b.post(new RunnableC3943c(i10));
    }

    @Override // androidx.lifecycle.AbstractServiceC3755p, android.app.Service
    public void onCreate() {
        super.onCreate();
        f16160i = this;
        m17925e();
    }

    @Override // androidx.lifecycle.AbstractServiceC3755p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f16163d.m17936k();
    }

    @Override // androidx.lifecycle.AbstractServiceC3755p, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f16162c) {
            AbstractC3953m.m17984c().mo17989d(f16159f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f16163d.m17936k();
            m17925e();
            this.f16162c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f16163d.m17937l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.C3944a.b
    public void stop() {
        this.f16162c = true;
        AbstractC3953m.m17984c().mo17987a(f16159f, "All commands completed.", new Throwable[0]);
        stopForeground(true);
        f16160i = null;
        stopSelf();
    }
}
