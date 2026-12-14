package androidx.lifecycle;

import java.util.Map;
import p453l.C8140c;
import p464m.C8244b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData {

    /* JADX INFO: renamed from: k */
    static final Object f14885k = new Object();

    /* JADX INFO: renamed from: a */
    final Object f14886a = new Object();

    /* JADX INFO: renamed from: b */
    private C8244b f14887b = new C8244b();

    /* JADX INFO: renamed from: c */
    int f14888c = 0;

    /* JADX INFO: renamed from: d */
    private boolean f14889d;

    /* JADX INFO: renamed from: e */
    private volatile Object f14890e;

    /* JADX INFO: renamed from: f */
    volatile Object f14891f;

    /* JADX INFO: renamed from: g */
    private int f14892g;

    /* JADX INFO: renamed from: h */
    private boolean f14893h;

    /* JADX INFO: renamed from: i */
    private boolean f14894i;

    /* JADX INFO: renamed from: j */
    private final Runnable f14895j;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements InterfaceC3748i {

        /* JADX INFO: renamed from: e */
        final InterfaceC3752m f14896e;

        LifecycleBoundObserver(InterfaceC3752m interfaceC3752m, InterfaceC3759t interfaceC3759t) {
            super(interfaceC3759t);
            this.f14896e = interfaceC3752m;
        }

        @Override // androidx.lifecycle.InterfaceC3748i
        /* JADX INFO: renamed from: a */
        public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
            AbstractC3745f.b bVarMo16259b = this.f14896e.getLifecycle().mo16259b();
            if (bVarMo16259b == AbstractC3745f.b.DESTROYED) {
                LiveData.this.mo16223m(this.f14900a);
                return;
            }
            AbstractC3745f.b bVar = null;
            while (bVar != bVarMo16259b) {
                m16229b(m16227e());
                bVar = bVarMo16259b;
                bVarMo16259b = this.f14896e.getLifecycle().mo16259b();
            }
        }

        /* JADX INFO: renamed from: c */
        void m16225c() {
            this.f14896e.getLifecycle().mo16261d(this);
        }

        /* JADX INFO: renamed from: d */
        boolean m16226d(InterfaceC3752m interfaceC3752m) {
            return this.f14896e == interfaceC3752m;
        }

        /* JADX INFO: renamed from: e */
        boolean m16227e() {
            return this.f14896e.getLifecycle().mo16259b().m16270b(AbstractC3745f.b.STARTED);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveData$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3733a implements Runnable {
        RunnableC3733a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f14886a) {
                obj = LiveData.this.f14891f;
                LiveData.this.f14891f = LiveData.f14885k;
            }
            LiveData.this.mo16224n(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveData$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C3734b extends AbstractC3735c {
        C3734b(InterfaceC3759t interfaceC3759t) {
            super(interfaceC3759t);
        }

        @Override // androidx.lifecycle.LiveData.AbstractC3735c
        /* JADX INFO: renamed from: e */
        boolean mo16228e() {
            return true;
        }
    }

    public LiveData() {
        Object obj = f14885k;
        this.f14891f = obj;
        this.f14895j = new RunnableC3733a();
        this.f14890e = obj;
        this.f14892g = -1;
    }

    /* JADX INFO: renamed from: b */
    static void m16212b(String str) {
        if (C8140c.m35077g().mo35079b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: d */
    private void m16213d(AbstractC3735c abstractC3735c) {
        if (abstractC3735c.f14901b) {
            if (!abstractC3735c.mo16228e()) {
                abstractC3735c.m16229b(false);
                return;
            }
            int i10 = abstractC3735c.f14902c;
            int i11 = this.f14892g;
            if (i10 >= i11) {
                return;
            }
            abstractC3735c.f14902c = i11;
            abstractC3735c.f14900a.mo13913a(this.f14890e);
        }
    }

    /* JADX INFO: renamed from: c */
    void m16214c(int i10) {
        int i11 = this.f14888c;
        this.f14888c = i10 + i11;
        if (this.f14889d) {
            return;
        }
        this.f14889d = true;
        while (true) {
            try {
                int i12 = this.f14888c;
                if (i11 == i12) {
                    this.f14889d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    mo16220j();
                } else if (z11) {
                    mo16221k();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f14889d = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m16215e(AbstractC3735c abstractC3735c) {
        if (this.f14893h) {
            this.f14894i = true;
            return;
        }
        this.f14893h = true;
        do {
            this.f14894i = false;
            if (abstractC3735c != null) {
                m16213d(abstractC3735c);
                abstractC3735c = null;
            } else {
                C8244b.d dVarM35291d = this.f14887b.m35291d();
                while (dVarM35291d.hasNext()) {
                    m16213d((AbstractC3735c) ((Map.Entry) dVarM35291d.next()).getValue());
                    if (this.f14894i) {
                        break;
                    }
                }
            }
        } while (this.f14894i);
        this.f14893h = false;
    }

    /* JADX INFO: renamed from: f */
    public Object m16216f() {
        Object obj = this.f14890e;
        if (obj != f14885k) {
            return obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m16217g() {
        return this.f14888c > 0;
    }

    /* JADX INFO: renamed from: h */
    public void m16218h(InterfaceC3752m interfaceC3752m, InterfaceC3759t interfaceC3759t) {
        m16212b("observe");
        if (interfaceC3752m.getLifecycle().mo16259b() == AbstractC3745f.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(interfaceC3752m, interfaceC3759t);
        AbstractC3735c abstractC3735c = (AbstractC3735c) this.f14887b.mo35287g(interfaceC3759t, lifecycleBoundObserver);
        if (abstractC3735c != null && !abstractC3735c.m16231d(interfaceC3752m)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC3735c != null) {
            return;
        }
        interfaceC3752m.getLifecycle().mo16258a(lifecycleBoundObserver);
    }

    /* JADX INFO: renamed from: i */
    public void m16219i(InterfaceC3759t interfaceC3759t) {
        m16212b("observeForever");
        C3734b c3734b = new C3734b(interfaceC3759t);
        AbstractC3735c abstractC3735c = (AbstractC3735c) this.f14887b.mo35287g(interfaceC3759t, c3734b);
        if (abstractC3735c instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC3735c != null) {
            return;
        }
        c3734b.m16229b(true);
    }

    /* JADX INFO: renamed from: l */
    protected void mo16222l(Object obj) {
        boolean z10;
        synchronized (this.f14886a) {
            z10 = this.f14891f == f14885k;
            this.f14891f = obj;
        }
        if (z10) {
            C8140c.m35077g().mo35080c(this.f14895j);
        }
    }

    /* JADX INFO: renamed from: m */
    public void mo16223m(InterfaceC3759t interfaceC3759t) {
        m16212b("removeObserver");
        AbstractC3735c abstractC3735c = (AbstractC3735c) this.f14887b.mo35288i(interfaceC3759t);
        if (abstractC3735c == null) {
            return;
        }
        abstractC3735c.m16230c();
        abstractC3735c.m16229b(false);
    }

    /* JADX INFO: renamed from: n */
    protected void mo16224n(Object obj) {
        m16212b("setValue");
        this.f14892g++;
        this.f14890e = obj;
        m16215e(null);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveData$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private abstract class AbstractC3735c {

        /* JADX INFO: renamed from: a */
        final InterfaceC3759t f14900a;

        /* JADX INFO: renamed from: b */
        boolean f14901b;

        /* JADX INFO: renamed from: c */
        int f14902c = -1;

        AbstractC3735c(InterfaceC3759t interfaceC3759t) {
            this.f14900a = interfaceC3759t;
        }

        /* JADX INFO: renamed from: b */
        void m16229b(boolean z10) {
            if (z10 == this.f14901b) {
                return;
            }
            this.f14901b = z10;
            LiveData.this.m16214c(z10 ? 1 : -1);
            if (this.f14901b) {
                LiveData.this.m16215e(this);
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m16231d(InterfaceC3752m interfaceC3752m) {
            return false;
        }

        /* JADX INFO: renamed from: e */
        abstract boolean mo16228e();

        /* JADX INFO: renamed from: c */
        void m16230c() {
        }
    }

    /* JADX INFO: renamed from: j */
    protected void mo16220j() {
    }

    /* JADX INFO: renamed from: k */
    protected void mo16221k() {
    }
}
