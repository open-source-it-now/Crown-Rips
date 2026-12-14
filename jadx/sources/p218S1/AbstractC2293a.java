package p218S1;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: S1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2293a implements InterfaceC2295c {

    /* JADX INFO: renamed from: a */
    private Map f7855a;

    /* JADX INFO: renamed from: d */
    private Object f7858d = null;

    /* JADX INFO: renamed from: e */
    private Throwable f7859e = null;

    /* JADX INFO: renamed from: f */
    private float f7860f = 0.0f;

    /* JADX INFO: renamed from: c */
    private boolean f7857c = false;

    /* JADX INFO: renamed from: b */
    private d f7856b = d.IN_PROGRESS;

    /* JADX INFO: renamed from: g */
    private final ConcurrentLinkedQueue f7861g = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: S1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f7862a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2297e f7863b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f7864c;

        a(boolean z10, InterfaceC2297e interfaceC2297e, boolean z11) {
            this.f7862a = z10;
            this.f7863b = interfaceC2297e;
            this.f7864c = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7862a) {
                this.f7863b.mo8975c(AbstractC2293a.this);
            } else if (this.f7864c) {
                this.f7863b.mo8974b(AbstractC2293a.this);
            } else {
                this.f7863b.mo8973a(AbstractC2293a.this);
            }
        }
    }

    /* JADX INFO: renamed from: S1.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2297e f7866a;

        b(InterfaceC2297e interfaceC2297e) {
            this.f7866a = interfaceC2297e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7866a.mo8976d(AbstractC2293a.this);
        }
    }

    /* JADX INFO: renamed from: S1.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
    }

    /* JADX INFO: renamed from: S1.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum d {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    protected AbstractC2293a() {
    }

    /* JADX INFO: renamed from: h */
    public static c m8952h() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    private void m8953l() {
        boolean zM8964i = m8964i();
        boolean zM8957v = m8957v();
        for (Pair pair : this.f7861g) {
            m8966k((InterfaceC2297e) pair.first, (Executor) pair.second, zM8964i, zM8957v);
        }
    }

    /* JADX INFO: renamed from: q */
    private synchronized boolean m8954q(Throwable th, Map map) {
        if (!this.f7857c && this.f7856b == d.IN_PROGRESS) {
            this.f7856b = d.FAILURE;
            this.f7859e = th;
            this.f7855a = map;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    private synchronized boolean m8955s(float f10) {
        if (!this.f7857c && this.f7856b == d.IN_PROGRESS) {
            if (f10 < this.f7860f) {
                return false;
            }
            this.f7860f = f10;
            return true;
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: u */
    private boolean m8956u(Object obj, boolean z10) {
        Object obj2;
        Object obj3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.f7857c && this.f7856b == d.IN_PROGRESS) {
                            if (z10) {
                                this.f7856b = d.SUCCESS;
                                this.f7860f = 1.0f;
                            }
                            Object obj4 = this.f7858d;
                            if (obj4 != obj) {
                                try {
                                    this.f7858d = obj;
                                    obj2 = obj4;
                                } catch (Throwable th) {
                                    th = th;
                                    obj3 = obj4;
                                    throw th;
                                }
                            } else {
                                obj2 = null;
                            }
                            if (obj2 != null) {
                                mo6573g(obj2);
                            }
                            return true;
                        }
                        if (obj != null) {
                            mo6573g(obj);
                        }
                        return false;
                    } catch (Throwable th2) {
                        obj3 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (obj3 != null) {
                mo6573g(obj3);
            }
            throw th4;
        }
    }

    /* JADX INFO: renamed from: v */
    private synchronized boolean m8957v() {
        return m8965j() && !mo8958a();
    }

    @Override // p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo8958a() {
        return this.f7856b != d.IN_PROGRESS;
    }

    @Override // p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: b */
    public synchronized boolean mo8959b() {
        return this.f7858d != null;
    }

    @Override // p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: c */
    public synchronized Throwable mo8960c() {
        return this.f7859e;
    }

    @Override // p218S1.InterfaceC2295c
    public boolean close() {
        synchronized (this) {
            try {
                if (this.f7857c) {
                    return false;
                }
                this.f7857c = true;
                Object obj = this.f7858d;
                this.f7858d = null;
                if (obj != null) {
                    mo6573g(obj);
                }
                if (!mo8958a()) {
                    m8953l();
                }
                synchronized (this) {
                    this.f7861g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: d */
    public synchronized float mo8961d() {
        return this.f7860f;
    }

    @Override // p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: e */
    public void mo8962e(InterfaceC2297e interfaceC2297e, Executor executor) {
        AbstractC0924k.m3502g(interfaceC2297e);
        AbstractC0924k.m3502g(executor);
        synchronized (this) {
            try {
                if (this.f7857c) {
                    return;
                }
                if (this.f7856b == d.IN_PROGRESS) {
                    this.f7861g.add(Pair.create(interfaceC2297e, executor));
                }
                boolean z10 = mo8959b() || mo8958a() || m8957v();
                if (z10) {
                    m8966k(interfaceC2297e, executor, m8964i(), m8957v());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p218S1.InterfaceC2295c
    /* JADX INFO: renamed from: f */
    public boolean mo8963f() {
        return false;
    }

    @Override // p218S1.InterfaceC2295c
    public Map getExtras() {
        return this.f7855a;
    }

    @Override // p218S1.InterfaceC2295c
    public synchronized Object getResult() {
        return this.f7858d;
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m8964i() {
        return this.f7856b == d.FAILURE;
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m8965j() {
        return this.f7857c;
    }

    /* JADX INFO: renamed from: k */
    protected void m8966k(InterfaceC2297e interfaceC2297e, Executor executor, boolean z10, boolean z11) {
        a aVar = new a(z10, interfaceC2297e, z11);
        m8952h();
        executor.execute(aVar);
    }

    /* JADX INFO: renamed from: m */
    protected void m8967m() {
        for (Pair pair : this.f7861g) {
            ((Executor) pair.second).execute(new b((InterfaceC2297e) pair.first));
        }
    }

    /* JADX INFO: renamed from: n */
    protected void m8968n(Map map) {
        this.f7855a = map;
    }

    /* JADX INFO: renamed from: o */
    protected boolean mo8969o(Throwable th) {
        return m8970p(th, null);
    }

    /* JADX INFO: renamed from: p */
    protected boolean m8970p(Throwable th, Map map) {
        boolean zM8954q = m8954q(th, map);
        if (zM8954q) {
            m8953l();
        }
        return zM8954q;
    }

    /* JADX INFO: renamed from: r */
    protected boolean m8971r(float f10) {
        boolean zM8955s = m8955s(f10);
        if (zM8955s) {
            m8967m();
        }
        return zM8955s;
    }

    /* JADX INFO: renamed from: t */
    protected boolean m8972t(Object obj, boolean z10, Map map) {
        m8968n(map);
        boolean zM8956u = m8956u(obj, z10);
        if (zM8956u) {
            m8953l();
        }
        return zM8956u;
    }

    /* JADX INFO: renamed from: g */
    protected void mo6573g(Object obj) {
    }
}
