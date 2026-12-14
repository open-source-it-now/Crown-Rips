package p190P9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p250U9.C2582P;
import p250U9.C2603r;
import p250U9.InterfaceC2583Q;

/* JADX INFO: renamed from: P9.m0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2012m0 extends AbstractC2014n0 implements InterfaceC1975Y {

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7000f = AtomicReferenceFieldUpdater.newUpdater(AbstractC2012m0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7001i = AtomicReferenceFieldUpdater.newUpdater(AbstractC2012m0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7002n = AtomicIntegerFieldUpdater.newUpdater(AbstractC2012m0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: P9.m0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends c {

        /* JADX INFO: renamed from: c */
        private final InterfaceC2013n f7003c;

        public a(long j10, InterfaceC2013n interfaceC2013n) {
            super(j10);
            this.f7003c = interfaceC2013n;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7003c.mo7791e(AbstractC2012m0.this, Unit.f30640a);
        }

        @Override // p190P9.AbstractC2012m0.c
        public String toString() {
            return super.toString() + this.f7003c;
        }
    }

    /* JADX INFO: renamed from: P9.m0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends c {

        /* JADX INFO: renamed from: c */
        private final Runnable f7005c;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.f7005c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7005c.run();
        }

        @Override // p190P9.AbstractC2012m0.c
        public String toString() {
            return super.toString() + this.f7005c;
        }
    }

    /* JADX INFO: renamed from: P9.m0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c implements Runnable, Comparable, InterfaceC2001h0, InterfaceC2583Q {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a */
        public long f7006a;

        /* JADX INFO: renamed from: b */
        private int f7007b = -1;

        public c(long j10) {
            this.f7006a = j10;
        }

        @Override // p190P9.InterfaceC2001h0
        /* JADX INFO: renamed from: a */
        public final void mo7529a() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == AbstractC2018p0.f7015a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m10039h(this);
                    }
                    this._heap = AbstractC2018p0.f7015a;
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p250U9.InterfaceC2583Q
        /* JADX INFO: renamed from: b */
        public void mo7785b(C2582P c2582p) {
            if (this._heap == AbstractC2018p0.f7015a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = c2582p;
        }

        @Override // p250U9.InterfaceC2583Q
        /* JADX INFO: renamed from: d */
        public C2582P mo7786d() {
            Object obj = this._heap;
            if (obj instanceof C2582P) {
                return (C2582P) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j10 = this.f7006a - cVar.f7006a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        /* JADX INFO: renamed from: f */
        public final int m7788f(long j10, d dVar, AbstractC2012m0 abstractC2012m0) {
            synchronized (this) {
                if (this._heap == AbstractC2018p0.f7015a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.m10035b();
                        if (abstractC2012m0.isCompleted()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f7008c = j10;
                        } else {
                            long j11 = cVar.f7006a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f7008c > 0) {
                                dVar.f7008c = j10;
                            }
                        }
                        long j12 = this.f7006a;
                        long j13 = dVar.f7008c;
                        if (j12 - j13 < 0) {
                            this.f7006a = j13;
                        }
                        dVar.m10034a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // p250U9.InterfaceC2583Q
        public int getIndex() {
            return this.f7007b;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m7789h(long j10) {
            return j10 - this.f7006a >= 0;
        }

        @Override // p250U9.InterfaceC2583Q
        public void setIndex(int i10) {
            this.f7007b = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f7006a + ']';
        }
    }

    /* JADX INFO: renamed from: P9.m0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends C2582P {

        /* JADX INFO: renamed from: c */
        public long f7008c;

        public d(long j10) {
            this.f7008c = j10;
        }
    }

    /* JADX INFO: renamed from: T1 */
    private final void m7770T1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7000f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (AbstractC3507b.m14233a(f7000f, this, null, AbstractC2018p0.f7016b)) {
                    return;
                }
            } else if (obj instanceof C2603r) {
                ((C2603r) obj).m10121d();
                return;
            } else {
                if (obj == AbstractC2018p0.f7016b) {
                    return;
                }
                C2603r c2603r = new C2603r(8, true);
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c2603r.m10120a((Runnable) obj);
                if (AbstractC3507b.m14233a(f7000f, this, obj, c2603r)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: U1 */
    private final Runnable m7771U1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7000f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C2603r) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C2603r c2603r = (C2603r) obj;
                Object objM10125m = c2603r.m10125m();
                if (objM10125m != C2603r.f9193h) {
                    return (Runnable) objM10125m;
                }
                AbstractC3507b.m14233a(f7000f, this, obj, c2603r.m10124l());
            } else {
                if (obj == AbstractC2018p0.f7016b) {
                    return null;
                }
                if (AbstractC3507b.m14233a(f7000f, this, obj, null)) {
                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: W1 */
    private final void m7772W1() {
        InterfaceC2583Q interfaceC2583QM10040i;
        d dVar = (d) f7001i.get(this);
        if (dVar == null || dVar.m10037e()) {
            return;
        }
        AbstractC1985c.m7703a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    InterfaceC2583Q interfaceC2583QM10035b = dVar.m10035b();
                    interfaceC2583QM10040i = null;
                    if (interfaceC2583QM10035b != null) {
                        c cVar = (c) interfaceC2583QM10035b;
                        interfaceC2583QM10040i = cVar.m7789h(jNanoTime) ? m7773X1(cVar) : false ? dVar.m10040i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) interfaceC2583QM10040i) != null);
    }

    /* JADX INFO: renamed from: X1 */
    private final boolean m7773X1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7000f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (isCompleted()) {
                return false;
            }
            if (obj == null) {
                if (AbstractC3507b.m14233a(f7000f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C2603r) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C2603r c2603r = (C2603r) obj;
                int iM10120a = c2603r.m10120a(runnable);
                if (iM10120a == 0) {
                    return true;
                }
                if (iM10120a == 1) {
                    AbstractC3507b.m14233a(f7000f, this, obj, c2603r.m10124l());
                } else if (iM10120a == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC2018p0.f7016b) {
                    return false;
                }
                C2603r c2603r2 = new C2603r(8, true);
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c2603r2.m10120a((Runnable) obj);
                c2603r2.m10120a(runnable);
                if (AbstractC3507b.m14233a(f7000f, this, obj, c2603r2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c2 */
    private final void m7777c2() {
        c cVar;
        AbstractC1985c.m7703a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f7001i.get(this);
            if (dVar == null || (cVar = (c) dVar.m10041j()) == null) {
                return;
            } else {
                mo7674Q1(jNanoTime, cVar);
            }
        }
    }

    /* JADX INFO: renamed from: f2 */
    private final int m7778f2(long j10, c cVar) {
        if (isCompleted()) {
            return 1;
        }
        d dVar = (d) f7001i.get(this);
        if (dVar == null) {
            AbstractC3507b.m14233a(f7001i, this, null, new d(j10));
            Object obj = f7001i.get(this);
            Intrinsics.m34619d(obj);
            dVar = (d) obj;
        }
        return cVar.m7788f(j10, dVar, this);
    }

    /* JADX INFO: renamed from: h2 */
    private final void m7779h2(boolean z10) {
        f7002n.set(this, z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: i2 */
    private final boolean m7780i2(c cVar) {
        d dVar = (d) f7001i.get(this);
        return (dVar != null ? (c) dVar.m10038f() : null) == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCompleted() {
        return f7002n.get(this) == 1;
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public final void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        mo7675V1(runnable);
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: F */
    public void mo7686F(long j10, InterfaceC2013n interfaceC2013n) {
        long jM7833c = AbstractC2018p0.m7833c(j10);
        if (jM7833c < 4611686018427387903L) {
            AbstractC1985c.m7703a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jM7833c + jNanoTime, interfaceC2013n);
            m7783e2(jNanoTime, aVar);
            AbstractC2021r.m7835a(interfaceC2013n, aVar);
        }
    }

    @Override // p190P9.AbstractC2010l0
    /* JADX INFO: renamed from: H1 */
    protected long mo7760H1() {
        c cVar;
        if (super.mo7760H1() == 0) {
            return 0L;
        }
        Object obj = f7000f.get(this);
        if (obj != null) {
            if (!(obj instanceof C2603r)) {
                return obj == AbstractC2018p0.f7016b ? Long.MAX_VALUE : 0L;
            }
            if (!((C2603r) obj).m10123j()) {
                return 0L;
            }
        }
        d dVar = (d) f7001i.get(this);
        if (dVar == null || (cVar = (c) dVar.m10038f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVar.f7006a;
        AbstractC1985c.m7703a();
        return AbstractC8056f.m34709d(j10 - System.nanoTime(), 0L);
    }

    @Override // p190P9.AbstractC2010l0
    /* JADX INFO: renamed from: M1 */
    public long mo7764M1() {
        if (m7765N1()) {
            return 0L;
        }
        m7772W1();
        Runnable runnableM7771U1 = m7771U1();
        if (runnableM7771U1 == null) {
            return mo7760H1();
        }
        runnableM7771U1.run();
        return 0L;
    }

    /* JADX INFO: renamed from: V1 */
    public void mo7675V1(Runnable runnable) {
        m7772W1();
        if (m7773X1(runnable)) {
            m7796R1();
        } else {
            RunnableC1967U.f6946o.mo7675V1(runnable);
        }
    }

    /* JADX INFO: renamed from: b2 */
    protected boolean m7781b2() {
        if (!m7763L1()) {
            return false;
        }
        d dVar = (d) f7001i.get(this);
        if (dVar != null && !dVar.m10037e()) {
            return false;
        }
        Object obj = f7000f.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C2603r) {
            return ((C2603r) obj).m10123j();
        }
        return obj == AbstractC2018p0.f7016b;
    }

    /* JADX INFO: renamed from: d2 */
    protected final void m7782d2() {
        f7000f.set(this, null);
        f7001i.set(this, null);
    }

    /* JADX INFO: renamed from: e2 */
    public final void m7783e2(long j10, c cVar) {
        int iM7778f2 = m7778f2(j10, cVar);
        if (iM7778f2 == 0) {
            if (m7780i2(cVar)) {
                m7796R1();
            }
        } else if (iM7778f2 == 1) {
            mo7674Q1(j10, cVar);
        } else if (iM7778f2 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    /* JADX INFO: renamed from: g2 */
    protected final InterfaceC2001h0 m7784g2(long j10, Runnable runnable) {
        long jM7833c = AbstractC2018p0.m7833c(j10);
        if (jM7833c >= 4611686018427387903L) {
            return C1957O0.f6934a;
        }
        AbstractC1985c.m7703a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jM7833c + jNanoTime, runnable);
        m7783e2(jNanoTime, bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC2001h0 mo7676i(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return InterfaceC1975Y.a.m7687a(this, j10, runnable, coroutineContext);
    }

    @Override // p190P9.AbstractC2010l0
    public void shutdown() {
        C1978Z0.f6950a.m7693c();
        m7779h2(true);
        m7770T1();
        while (mo7764M1() <= 0) {
        }
        m7777c2();
    }
}
