package p073G0;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.AbstractC3953m;
import androidx.work.C3923b;
import androidx.work.C3929h;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C3944a;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import p145M0.InterfaceC1459a;
import p169O0.AbstractC1775m;
import p181P0.InterfaceC1894a;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: G0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0764d implements InterfaceC0762b, InterfaceC1459a {

    /* JADX INFO: renamed from: r */
    private static final String f2453r = AbstractC3953m.m17986f("Processor");

    /* JADX INFO: renamed from: b */
    private Context f2455b;

    /* JADX INFO: renamed from: c */
    private C3923b f2456c;

    /* JADX INFO: renamed from: d */
    private InterfaceC1894a f2457d;

    /* JADX INFO: renamed from: e */
    private WorkDatabase f2458e;

    /* JADX INFO: renamed from: n */
    private List f2461n;

    /* JADX INFO: renamed from: i */
    private Map f2460i = new HashMap();

    /* JADX INFO: renamed from: f */
    private Map f2459f = new HashMap();

    /* JADX INFO: renamed from: o */
    private Set f2462o = new HashSet();

    /* JADX INFO: renamed from: p */
    private final List f2463p = new ArrayList();

    /* JADX INFO: renamed from: a */
    private PowerManager.WakeLock f2454a = null;

    /* JADX INFO: renamed from: q */
    private final Object f2464q = new Object();

    /* JADX INFO: renamed from: G0.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private InterfaceC0762b f2465a;

        /* JADX INFO: renamed from: b */
        private String f2466b;

        /* JADX INFO: renamed from: c */
        private ListenableFuture f2467c;

        a(InterfaceC0762b interfaceC0762b, String str, ListenableFuture listenableFuture) {
            this.f2465a = interfaceC0762b;
            this.f2466b = str;
            this.f2467c = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.f2467c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f2465a.mo3001d(this.f2466b, zBooleanValue);
        }
    }

    public C0764d(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a, WorkDatabase workDatabase, List list) {
        this.f2455b = context;
        this.f2456c = c3923b;
        this.f2457d = interfaceC1894a;
        this.f2458e = workDatabase;
        this.f2461n = list;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m3003e(String str, RunnableC0770j runnableC0770j) {
        if (runnableC0770j == null) {
            AbstractC3953m.m17984c().mo17987a(f2453r, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        runnableC0770j.m3077d();
        AbstractC3953m.m17984c().mo17987a(f2453r, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    /* JADX INFO: renamed from: m */
    private void m3004m() {
        synchronized (this.f2464q) {
            try {
                if (this.f2459f.isEmpty()) {
                    try {
                        this.f2455b.startService(C3944a.m17931e(this.f2455b));
                    } catch (Throwable th) {
                        AbstractC3953m.m17984c().mo17988b(f2453r, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f2454a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f2454a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p145M0.InterfaceC1459a
    /* JADX INFO: renamed from: a */
    public void mo3005a(String str, C3929h c3929h) {
        synchronized (this.f2464q) {
            try {
                AbstractC3953m.m17984c().mo17989d(f2453r, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                RunnableC0770j runnableC0770j = (RunnableC0770j) this.f2460i.remove(str);
                if (runnableC0770j != null) {
                    if (this.f2454a == null) {
                        PowerManager.WakeLock wakeLockM7007b = AbstractC1775m.m7007b(this.f2455b, "ProcessorForegroundLck");
                        this.f2454a = wakeLockM7007b;
                        wakeLockM7007b.acquire();
                    }
                    this.f2459f.put(str, runnableC0770j);
                    AbstractC9471b.m40268q(this.f2455b, C3944a.m17930c(this.f2455b, str, c3929h));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p145M0.InterfaceC1459a
    /* JADX INFO: renamed from: b */
    public void mo3006b(String str) {
        synchronized (this.f2464q) {
            this.f2459f.remove(str);
            m3004m();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3007c(InterfaceC0762b interfaceC0762b) {
        synchronized (this.f2464q) {
            this.f2463p.add(interfaceC0762b);
        }
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        synchronized (this.f2464q) {
            try {
                this.f2460i.remove(str);
                AbstractC3953m.m17984c().mo17987a(f2453r, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z10)), new Throwable[0]);
                Iterator it = this.f2463p.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0762b) it.next()).mo3001d(str, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m3008f(String str) {
        boolean zContains;
        synchronized (this.f2464q) {
            zContains = this.f2462o.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: g */
    public boolean m3009g(String str) {
        boolean z10;
        synchronized (this.f2464q) {
            try {
                z10 = this.f2460i.containsKey(str) || this.f2459f.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public boolean m3010h(String str) {
        boolean zContainsKey;
        synchronized (this.f2464q) {
            zContainsKey = this.f2459f.containsKey(str);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: i */
    public void m3011i(InterfaceC0762b interfaceC0762b) {
        synchronized (this.f2464q) {
            this.f2463p.remove(interfaceC0762b);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m3012j(String str) {
        return m3013k(str, null);
    }

    /* JADX INFO: renamed from: k */
    public boolean m3013k(String str, WorkerParameters.C3921a c3921a) {
        synchronized (this.f2464q) {
            try {
                if (m3009g(str)) {
                    AbstractC3953m.m17984c().mo17987a(f2453r, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                RunnableC0770j runnableC0770jM3080a = new RunnableC0770j.c(this.f2455b, this.f2456c, this.f2457d, this, this.f2458e, str).m3082c(this.f2461n).m3081b(c3921a).m3080a();
                ListenableFuture listenableFutureM3076b = runnableC0770jM3080a.m3076b();
                listenableFutureM3076b.addListener(new a(this, str, listenableFutureM3076b), this.f2457d.mo7359a());
                this.f2460i.put(str, runnableC0770jM3080a);
                this.f2457d.getBackgroundExecutor().execute(runnableC0770jM3080a);
                AbstractC3953m.m17984c().mo17987a(f2453r, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m3014l(String str) {
        boolean zM3003e;
        synchronized (this.f2464q) {
            try {
                AbstractC3953m.m17984c().mo17987a(f2453r, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f2462o.add(str);
                RunnableC0770j runnableC0770j = (RunnableC0770j) this.f2459f.remove(str);
                boolean z10 = runnableC0770j != null;
                if (runnableC0770j == null) {
                    runnableC0770j = (RunnableC0770j) this.f2460i.remove(str);
                }
                zM3003e = m3003e(str, runnableC0770j);
                if (z10) {
                    m3004m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM3003e;
    }

    /* JADX INFO: renamed from: n */
    public boolean m3015n(String str) {
        boolean zM3003e;
        synchronized (this.f2464q) {
            AbstractC3953m.m17984c().mo17987a(f2453r, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zM3003e = m3003e(str, (RunnableC0770j) this.f2459f.remove(str));
        }
        return zM3003e;
    }

    /* JADX INFO: renamed from: o */
    public boolean m3016o(String str) {
        boolean zM3003e;
        synchronized (this.f2464q) {
            AbstractC3953m.m17984c().mo17987a(f2453r, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zM3003e = m3003e(str, (RunnableC0770j) this.f2460i.remove(str));
        }
        return zM3003e;
    }
}
