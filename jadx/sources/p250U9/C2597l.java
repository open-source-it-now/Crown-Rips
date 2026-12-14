package p250U9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1948K;
import p190P9.AbstractC1952M;
import p190P9.AbstractC1969V;
import p190P9.InterfaceC1975Y;
import p190P9.InterfaceC2001h0;
import p190P9.InterfaceC2013n;

/* JADX INFO: renamed from: U9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2597l extends AbstractC1948K implements InterfaceC1975Y {

    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9176o = AtomicIntegerFieldUpdater.newUpdater(C2597l.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ InterfaceC1975Y f9177c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1948K f9178d;

    /* JADX INFO: renamed from: e */
    private final int f9179e;

    /* JADX INFO: renamed from: f */
    private final String f9180f;

    /* JADX INFO: renamed from: i */
    private final C2602q f9181i;

    /* JADX INFO: renamed from: n */
    private final Object f9182n;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: U9.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private Runnable f9183a;

        public a(Runnable runnable) {
            this.f9183a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f9183a.run();
                } catch (Throwable th) {
                    AbstractC1952M.m7650a(C7991e.f30709a, th);
                }
                try {
                    Runnable runnableM10082I1 = C2597l.this.m10082I1();
                    if (runnableM10082I1 == null) {
                        return;
                    }
                    this.f9183a = runnableM10082I1;
                    i10++;
                    if (i10 >= 16 && AbstractC2595j.m10077d(C2597l.this.f9178d, C2597l.this)) {
                        AbstractC2595j.m10076c(C2597l.this.f9178d, C2597l.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = C2597l.this.f9182n;
                    C2597l c2597l = C2597l.this;
                    synchronized (obj) {
                        C2597l.m10081H1().decrementAndGet(c2597l);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2597l(AbstractC1948K abstractC1948K, int i10, String str) {
        InterfaceC1975Y interfaceC1975Y = abstractC1948K instanceof InterfaceC1975Y ? (InterfaceC1975Y) abstractC1948K : null;
        this.f9177c = interfaceC1975Y == null ? AbstractC1969V.m7677a() : interfaceC1975Y;
        this.f9178d = abstractC1948K;
        this.f9179e = i10;
        this.f9180f = str;
        this.f9181i = new C2602q(false);
        this.f9182n = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H1 */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m10081H1() {
        return f9176o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I1 */
    public final Runnable m10082I1() {
        while (true) {
            Runnable runnable = (Runnable) this.f9181i.m10111e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f9182n) {
                f9176o.decrementAndGet(this);
                if (this.f9181i.m10110c() == 0) {
                    return null;
                }
                f9176o.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: J1 */
    private final boolean m10083J1() {
        synchronized (this.f9182n) {
            if (f9176o.get(this) >= this.f9179e) {
                return false;
            }
            f9176o.incrementAndGet(this);
            return true;
        }
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableM10082I1;
        this.f9181i.m10108a(runnable);
        if (f9176o.get(this) >= this.f9179e || !m10083J1() || (runnableM10082I1 = m10082I1()) == null) {
            return;
        }
        try {
            AbstractC2595j.m10076c(this.f9178d, this, new a(runnableM10082I1));
        } catch (Throwable th) {
            f9176o.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: F */
    public void mo7686F(long j10, InterfaceC2013n interfaceC2013n) {
        this.f9177c.mo7686F(j10, interfaceC2013n);
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        AbstractC2598m.m10088a(i10);
        return i10 >= this.f9179e ? AbstractC2598m.m10089b(this, str) : super.mo7642f1(i10, str);
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: i */
    public InterfaceC2001h0 mo7676i(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f9177c.mo7676i(j10, runnable, coroutineContext);
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        String str = this.f9180f;
        if (str != null) {
            return str;
        }
        return this.f9178d + ".limitedParallelism(" + this.f9179e + ')';
    }
}
