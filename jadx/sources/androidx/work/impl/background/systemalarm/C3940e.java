package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p073G0.C0764d;
import p073G0.C0769i;
import p073G0.InterfaceC0762b;
import p169O0.AbstractC1775m;
import p169O0.C1779q;
import p169O0.ExecutorC1772j;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3940e implements InterfaceC0762b {

    /* JADX INFO: renamed from: q */
    static final String f16139q = AbstractC3953m.m17986f("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a */
    final Context f16140a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1894a f16141b;

    /* JADX INFO: renamed from: c */
    private final C1779q f16142c;

    /* JADX INFO: renamed from: d */
    private final C0764d f16143d;

    /* JADX INFO: renamed from: e */
    private final C0769i f16144e;

    /* JADX INFO: renamed from: f */
    final C3937b f16145f;

    /* JADX INFO: renamed from: i */
    private final Handler f16146i;

    /* JADX INFO: renamed from: n */
    final List f16147n;

    /* JADX INFO: renamed from: o */
    Intent f16148o;

    /* JADX INFO: renamed from: p */
    private c f16149p;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3940e c3940e;
            d dVar;
            synchronized (C3940e.this.f16147n) {
                C3940e c3940e2 = C3940e.this;
                c3940e2.f16148o = (Intent) c3940e2.f16147n.get(0);
            }
            Intent intent = C3940e.this.f16148o;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = C3940e.this.f16148o.getIntExtra("KEY_START_ID", 0);
                AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
                String str = C3940e.f16139q;
                abstractC3953mM17984c.mo17987a(str, String.format("Processing command %s, %s", C3940e.this.f16148o, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockM7007b = AbstractC1775m.m7007b(C3940e.this.f16140a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    AbstractC3953m.m17984c().mo17987a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockM7007b), new Throwable[0]);
                    wakeLockM7007b.acquire();
                    C3940e c3940e3 = C3940e.this;
                    c3940e3.f16145f.m17907o(c3940e3.f16148o, intExtra, c3940e3);
                    AbstractC3953m.m17984c().mo17987a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM7007b), new Throwable[0]);
                    wakeLockM7007b.release();
                    c3940e = C3940e.this;
                    dVar = new d(c3940e);
                } catch (Throwable th) {
                    try {
                        AbstractC3953m abstractC3953mM17984c2 = AbstractC3953m.m17984c();
                        String str2 = C3940e.f16139q;
                        abstractC3953mM17984c2.mo17988b(str2, "Unexpected error in onHandleIntent", th);
                        AbstractC3953m.m17984c().mo17987a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM7007b), new Throwable[0]);
                        wakeLockM7007b.release();
                        c3940e = C3940e.this;
                        dVar = new d(c3940e);
                    } catch (Throwable th2) {
                        AbstractC3953m.m17984c().mo17987a(C3940e.f16139q, String.format("Releasing operation wake lock (%s) %s", action, wakeLockM7007b), new Throwable[0]);
                        wakeLockM7007b.release();
                        C3940e c3940e4 = C3940e.this;
                        c3940e4.m17922k(new d(c3940e4));
                        throw th2;
                    }
                }
                c3940e.m17922k(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C3940e f16151a;

        /* JADX INFO: renamed from: b */
        private final Intent f16152b;

        /* JADX INFO: renamed from: c */
        private final int f16153c;

        b(C3940e c3940e, Intent intent, int i10) {
            this.f16151a = c3940e;
            this.f16152b = intent;
            this.f16153c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16151a.m17915a(this.f16152b, this.f16153c);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface c {
        /* JADX INFO: renamed from: a */
        void mo17889a();
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C3940e f16154a;

        d(C3940e c3940e) {
            this.f16154a = c3940e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16154a.m17916c();
        }
    }

    C3940e(Context context) {
        this(context, null, null);
    }

    /* JADX INFO: renamed from: b */
    private void m17912b() {
        if (this.f16146i.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m17913i(String str) {
        m17912b();
        synchronized (this.f16147n) {
            try {
                Iterator it = this.f16147n.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m17914l() {
        m17912b();
        PowerManager.WakeLock wakeLockM7007b = AbstractC1775m.m7007b(this.f16140a, "ProcessCommand");
        try {
            wakeLockM7007b.acquire();
            this.f16144e.m3059t().mo7360b(new a());
        } finally {
            wakeLockM7007b.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m17915a(Intent intent, int i10) {
        AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
        String str = f16139q;
        abstractC3953mM17984c.mo17987a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        m17912b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            AbstractC3953m.m17984c().mo17991h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m17913i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f16147n) {
            try {
                boolean zIsEmpty = this.f16147n.isEmpty();
                this.f16147n.add(intent);
                if (zIsEmpty) {
                    m17914l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    void m17916c() {
        AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
        String str = f16139q;
        abstractC3953mM17984c.mo17987a(str, "Checking if commands are complete.", new Throwable[0]);
        m17912b();
        synchronized (this.f16147n) {
            try {
                if (this.f16148o != null) {
                    AbstractC3953m.m17984c().mo17987a(str, String.format("Removing command %s", this.f16148o), new Throwable[0]);
                    if (!((Intent) this.f16147n.remove(0)).equals(this.f16148o)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f16148o = null;
                }
                ExecutorC1772j backgroundExecutor = this.f16141b.getBackgroundExecutor();
                if (!this.f16145f.m17906n() && this.f16147n.isEmpty() && !backgroundExecutor.m7004a()) {
                    AbstractC3953m.m17984c().mo17987a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f16149p;
                    if (cVar != null) {
                        cVar.mo17889a();
                    }
                } else if (!this.f16147n.isEmpty()) {
                    m17914l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        m17922k(new b(this, C3937b.m17896c(this.f16140a, str, z10), 0));
    }

    /* JADX INFO: renamed from: e */
    C0764d m17917e() {
        return this.f16143d;
    }

    /* JADX INFO: renamed from: f */
    InterfaceC1894a m17918f() {
        return this.f16141b;
    }

    /* JADX INFO: renamed from: g */
    C0769i m17919g() {
        return this.f16144e;
    }

    /* JADX INFO: renamed from: h */
    C1779q m17920h() {
        return this.f16142c;
    }

    /* JADX INFO: renamed from: j */
    void m17921j() {
        AbstractC3953m.m17984c().mo17987a(f16139q, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f16143d.m3011i(this);
        this.f16142c.m7011a();
        this.f16149p = null;
    }

    /* JADX INFO: renamed from: k */
    void m17922k(Runnable runnable) {
        this.f16146i.post(runnable);
    }

    /* JADX INFO: renamed from: m */
    void m17923m(c cVar) {
        if (this.f16149p != null) {
            AbstractC3953m.m17984c().mo17988b(f16139q, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f16149p = cVar;
        }
    }

    C3940e(Context context, C0764d c0764d, C0769i c0769i) {
        Context applicationContext = context.getApplicationContext();
        this.f16140a = applicationContext;
        this.f16145f = new C3937b(applicationContext);
        this.f16142c = new C1779q();
        c0769i = c0769i == null ? C0769i.m3042o(context) : c0769i;
        this.f16144e = c0769i;
        c0764d = c0764d == null ? c0769i.m3056q() : c0764d;
        this.f16143d = c0764d;
        this.f16141b = c0769i.m3059t();
        c0764d.m3007c(this);
        this.f16147n = new ArrayList();
        this.f16148o = null;
        this.f16146i = new Handler(Looper.getMainLooper());
    }
}
