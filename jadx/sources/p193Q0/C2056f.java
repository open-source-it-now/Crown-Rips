package p193Q0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: Q0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2056f {

    /* JADX INFO: renamed from: i */
    public static final ExecutorService f7091i = C2052b.m7892a();

    /* JADX INFO: renamed from: j */
    private static final Executor f7092j = C2052b.m7893b();

    /* JADX INFO: renamed from: k */
    public static final Executor f7093k = C2051a.m7891c();

    /* JADX INFO: renamed from: l */
    private static C2056f f7094l = new C2056f((Object) null);

    /* JADX INFO: renamed from: m */
    private static C2056f f7095m = new C2056f(Boolean.TRUE);

    /* JADX INFO: renamed from: n */
    private static C2056f f7096n = new C2056f(Boolean.FALSE);

    /* JADX INFO: renamed from: o */
    private static C2056f f7097o = new C2056f(true);

    /* JADX INFO: renamed from: b */
    private boolean f7099b;

    /* JADX INFO: renamed from: c */
    private boolean f7100c;

    /* JADX INFO: renamed from: d */
    private Object f7101d;

    /* JADX INFO: renamed from: e */
    private Exception f7102e;

    /* JADX INFO: renamed from: f */
    private boolean f7103f;

    /* JADX INFO: renamed from: g */
    private AbstractC2058h f7104g;

    /* JADX INFO: renamed from: a */
    private final Object f7098a = new Object();

    /* JADX INFO: renamed from: h */
    private List f7105h = new ArrayList();

    /* JADX INFO: renamed from: Q0.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC2054d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2057g f7106a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2054d f7107b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Executor f7108c;

        a(C2057g c2057g, InterfaceC2054d interfaceC2054d, Executor executor, AbstractC2053c abstractC2053c) {
            this.f7106a = c2057g;
            this.f7107b = interfaceC2054d;
            this.f7108c = executor;
        }

        @Override // p193Q0.InterfaceC2054d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void mo7897a(C2056f c2056f) {
            C2056f.m7901d(this.f7106a, this.f7107b, c2056f, this.f7108c, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: Q0.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2057g f7110a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2054d f7111b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2056f f7112c;

        b(AbstractC2053c abstractC2053c, C2057g c2057g, InterfaceC2054d interfaceC2054d, C2056f c2056f) {
            this.f7110a = c2057g;
            this.f7111b = interfaceC2054d;
            this.f7112c = c2056f;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7110a.m7920d(this.f7111b.mo7897a(this.f7112c));
            } catch (CancellationException unused) {
                this.f7110a.m7918b();
            } catch (Exception e10) {
                this.f7110a.m7919c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: Q0.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2057g f7113a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Callable f7114b;

        c(AbstractC2053c abstractC2053c, C2057g c2057g, Callable callable) {
            this.f7113a = c2057g;
            this.f7114b = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f7113a.m7920d(this.f7114b.call());
            } catch (CancellationException unused) {
                this.f7113a.m7918b();
            } catch (Exception e10) {
                this.f7113a.m7919c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: Q0.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
    }

    C2056f() {
    }

    /* JADX INFO: renamed from: b */
    public static C2056f m7899b(Callable callable, Executor executor) {
        return m7900c(callable, executor, null);
    }

    /* JADX INFO: renamed from: c */
    public static C2056f m7900c(Callable callable, Executor executor, AbstractC2053c abstractC2053c) {
        C2057g c2057g = new C2057g();
        try {
            executor.execute(new c(abstractC2053c, c2057g, callable));
        } catch (Exception e10) {
            c2057g.m7919c(new C2055e(e10));
        }
        return c2057g.m7917a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m7901d(C2057g c2057g, InterfaceC2054d interfaceC2054d, C2056f c2056f, Executor executor, AbstractC2053c abstractC2053c) {
        try {
            executor.execute(new b(abstractC2053c, c2057g, interfaceC2054d, c2056f));
        } catch (Exception e10) {
            c2057g.m7919c(new C2055e(e10));
        }
    }

    /* JADX INFO: renamed from: g */
    public static C2056f m7902g(Exception exc) {
        C2057g c2057g = new C2057g();
        c2057g.m7919c(exc);
        return c2057g.m7917a();
    }

    /* JADX INFO: renamed from: h */
    public static C2056f m7903h(Object obj) {
        if (obj == null) {
            return f7094l;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? f7095m : f7096n;
        }
        C2057g c2057g = new C2057g();
        c2057g.m7920d(obj);
        return c2057g.m7917a();
    }

    /* JADX INFO: renamed from: k */
    public static d m7904k() {
        return null;
    }

    /* JADX INFO: renamed from: o */
    private void m7905o() {
        synchronized (this.f7098a) {
            Iterator it = this.f7105h.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC2054d) it.next()).mo7897a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f7105h = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public C2056f m7906e(InterfaceC2054d interfaceC2054d) {
        return m7907f(interfaceC2054d, f7092j, null);
    }

    /* JADX INFO: renamed from: f */
    public C2056f m7907f(InterfaceC2054d interfaceC2054d, Executor executor, AbstractC2053c abstractC2053c) {
        boolean zM7911m;
        C2056f c2056f;
        InterfaceC2054d interfaceC2054d2;
        Executor executor2;
        AbstractC2053c abstractC2053c2;
        C2057g c2057g = new C2057g();
        synchronized (this.f7098a) {
            try {
                zM7911m = m7911m();
                if (zM7911m) {
                    c2056f = this;
                    interfaceC2054d2 = interfaceC2054d;
                    executor2 = executor;
                    abstractC2053c2 = abstractC2053c;
                } else {
                    c2056f = this;
                    interfaceC2054d2 = interfaceC2054d;
                    executor2 = executor;
                    abstractC2053c2 = abstractC2053c;
                    this.f7105h.add(c2056f.new a(c2057g, interfaceC2054d2, executor2, abstractC2053c2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM7911m) {
            m7901d(c2057g, interfaceC2054d2, c2056f, executor2, abstractC2053c2);
        }
        return c2057g.m7917a();
    }

    /* JADX INFO: renamed from: i */
    public Exception m7908i() {
        Exception exc;
        synchronized (this.f7098a) {
            try {
                if (this.f7102e != null) {
                    this.f7103f = true;
                }
                exc = this.f7102e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    /* JADX INFO: renamed from: j */
    public Object m7909j() {
        Object obj;
        synchronized (this.f7098a) {
            obj = this.f7101d;
        }
        return obj;
    }

    /* JADX INFO: renamed from: l */
    public boolean m7910l() {
        boolean z10;
        synchronized (this.f7098a) {
            z10 = this.f7100c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: m */
    public boolean m7911m() {
        boolean z10;
        synchronized (this.f7098a) {
            z10 = this.f7099b;
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public boolean m7912n() {
        boolean z10;
        synchronized (this.f7098a) {
            z10 = m7908i() != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: p */
    boolean m7913p() {
        synchronized (this.f7098a) {
            try {
                if (this.f7099b) {
                    return false;
                }
                this.f7099b = true;
                this.f7100c = true;
                this.f7098a.notifyAll();
                m7905o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    boolean m7914q(Exception exc) {
        synchronized (this.f7098a) {
            try {
                if (this.f7099b) {
                    return false;
                }
                this.f7099b = true;
                this.f7102e = exc;
                this.f7103f = false;
                this.f7098a.notifyAll();
                m7905o();
                if (!this.f7103f) {
                    m7904k();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m7915r(Object obj) {
        synchronized (this.f7098a) {
            try {
                if (this.f7099b) {
                    return false;
                }
                this.f7099b = true;
                this.f7101d = obj;
                this.f7098a.notifyAll();
                m7905o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C2056f(Object obj) {
        m7915r(obj);
    }

    private C2056f(boolean z10) {
        if (z10) {
            m7913p();
        } else {
            m7915r(null);
        }
    }
}
