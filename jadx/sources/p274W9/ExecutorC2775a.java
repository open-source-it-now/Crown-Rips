package p274W9;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p190P9.AbstractC1965T;
import p190P9.AbstractC1985c;
import p250U9.C2571E;
import p250U9.C2611z;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: W9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorC2775a implements Executor, Closeable {

    /* JADX INFO: renamed from: n */
    public static final a f9854n = new a(null);

    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ AtomicLongFieldUpdater f9855o = AtomicLongFieldUpdater.newUpdater(ExecutorC2775a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ AtomicLongFieldUpdater f9856p = AtomicLongFieldUpdater.newUpdater(ExecutorC2775a.class, "controlState$volatile");

    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9857q = AtomicIntegerFieldUpdater.newUpdater(ExecutorC2775a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: r */
    public static final C2571E f9858r = new C2571E("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a */
    public final int f9859a;

    /* JADX INFO: renamed from: b */
    public final int f9860b;

    /* JADX INFO: renamed from: c */
    public final long f9861c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d */
    public final String f9862d;

    /* JADX INFO: renamed from: e */
    public final C2778d f9863e;

    /* JADX INFO: renamed from: f */
    public final C2778d f9864f;

    /* JADX INFO: renamed from: i */
    public final C2611z f9865i;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: W9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: W9.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9866a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9866a = iArr;
        }
    }

    /* JADX INFO: renamed from: W9.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f9882i = AbstractC8800a.m37687a(m10798a());
    }

    public ExecutorC2775a(int i10, int i11, long j10, String str) {
        this.f9859a = i10;
        this.f9860b = i11;
        this.f9861c = j10;
        this.f9862d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 > 0) {
            this.f9863e = new C2778d();
            this.f9864f = new C2778d();
            this.f9865i = new C2611z((i10 + 1) * 2);
            this.controlState$volatile = ((long) i10) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m10756A(ExecutorC2775a executorC2775a, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        executorC2775a.m10777v(runnable, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ AtomicLongFieldUpdater m10757B() {
        return f9856p;
    }

    /* JADX INFO: renamed from: C0 */
    private final c m10758C0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9855o;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f9865i.m10140b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iM10770x0 = this.m10770x0(cVar);
            if (iM10770x0 >= 0) {
                ExecutorC2775a executorC2775a = this;
                if (f9855o.compareAndSet(executorC2775a, j10, ((long) iM10770x0) | j11)) {
                    cVar.m10796o(f9858r);
                    return cVar;
                }
                this = executorC2775a;
            }
        }
    }

    /* JADX INFO: renamed from: H1 */
    private final boolean m10760H1(long j10) {
        if (AbstractC8056f.m34708c(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f9859a) {
            int iM10766i = m10766i();
            if (iM10766i == 1 && this.f9859a > 1) {
                m10766i();
            }
            if (iM10766i > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I1 */
    static /* synthetic */ boolean m10761I1(ExecutorC2775a executorC2775a, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f9856p.get(executorC2775a);
        }
        return executorC2775a.m10760H1(j10);
    }

    /* JADX INFO: renamed from: J1 */
    private final boolean m10762J1() {
        c cVarM10758C0;
        do {
            cVarM10758C0 = m10758C0();
            if (cVarM10758C0 == null) {
                return false;
            }
        } while (!c.f9867o.compareAndSet(cVarM10758C0, -1, 0));
        LockSupport.unpark(cVarM10758C0);
        return true;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m10765h(AbstractRunnableC2782h abstractRunnableC2782h) {
        return abstractRunnableC2782h.f9893b ? this.f9864f.m10108a(abstractRunnableC2782h) : this.f9863e.m10108a(abstractRunnableC2782h);
    }

    /* JADX INFO: renamed from: i */
    private final int m10766i() {
        synchronized (this.f9865i) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f9856p.get(this);
                int i10 = (int) (j10 & 2097151);
                int iC = AbstractC8056f.m34708c(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iC >= this.f9859a) {
                    return 0;
                }
                if (i10 >= this.f9860b) {
                    return 0;
                }
                int i11 = ((int) (m10757B().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f9865i.m10140b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.f9865i.m10141c(i11, cVar);
                if (i11 != ((int) (2097151 & f9856p.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iC + 1;
                cVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    private final void m10767m1(long j10) {
        if (m10762J1() || m10760H1(j10)) {
            return;
        }
        m10762J1();
    }

    /* JADX INFO: renamed from: p */
    private final c m10768p() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.m34617b(ExecutorC2775a.this, this)) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: v1 */
    private final AbstractRunnableC2782h m10769v1(c cVar, AbstractRunnableC2782h abstractRunnableC2782h, boolean z10) {
        d dVar;
        if (cVar == null || (dVar = cVar.f9870c) == d.TERMINATED) {
            return abstractRunnableC2782h;
        }
        if (!abstractRunnableC2782h.f9893b && dVar == d.BLOCKING) {
            return abstractRunnableC2782h;
        }
        cVar.f9874i = true;
        return cVar.f9868a.m10818a(abstractRunnableC2782h, z10);
    }

    /* JADX INFO: renamed from: x0 */
    private final int m10770x0(c cVar) {
        Object objM10793g = cVar.m10793g();
        while (objM10793g != f9858r) {
            if (objM10793g == null) {
                return 0;
            }
            c cVar2 = (c) objM10793g;
            int iM10792f = cVar2.m10792f();
            if (iM10792f != 0) {
                return iM10792f;
            }
            objM10793g = cVar2.m10793g();
        }
        return -1;
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m10771Y0(c cVar) {
        if (cVar.m10793g() != f9858r) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9855o;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM10792f = cVar.m10792f();
            cVar.m10796o(this.f9865i.m10140b((int) (2097151 & j10)));
            long j11 = ((2097152 + j10) & (-2097152)) | ((long) iM10792f);
            ExecutorC2775a executorC2775a = this;
            if (f9855o.compareAndSet(executorC2775a, j10, j11)) {
                return true;
            }
            this = executorC2775a;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m10774k1(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m10756A(this, runnable, false, false, 6, null);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m10772f1(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9855o;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM10770x0 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iM10770x0 == i10) {
                iM10770x0 = i11 == 0 ? this.m10770x0(cVar) : i11;
            }
            if (iM10770x0 >= 0) {
                ExecutorC2775a executorC2775a = this;
                if (f9855o.compareAndSet(executorC2775a, j10, j11 | ((long) iM10770x0))) {
                    return;
                } else {
                    this = executorC2775a;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m10773g1(AbstractRunnableC2782h abstractRunnableC2782h) {
        try {
            abstractRunnableC2782h.run();
            AbstractC1985c.m7703a();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractC1985c.m7703a();
            }
        }
    }

    public final boolean isTerminated() {
        return f9857q.get(this) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: k1 */
    public final void m10774k1(long j10) throws InterruptedException {
        int i10;
        AbstractRunnableC2782h abstractRunnableC2782hM10791e;
        if (f9857q.compareAndSet(this, 0, 1)) {
            c cVarM10768p = m10768p();
            synchronized (this.f9865i) {
                i10 = (int) (m10757B().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objM10140b = this.f9865i.m10140b(i11);
                    Intrinsics.m34619d(objM10140b);
                    c cVar = (c) objM10140b;
                    if (cVar != cVarM10768p) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f9868a.m10820j(this.f9864f);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f9864f.m10109b();
            this.f9863e.m10109b();
            while (true) {
                if (cVarM10768p == null) {
                    abstractRunnableC2782hM10791e = (AbstractRunnableC2782h) this.f9863e.m10111e();
                    if (abstractRunnableC2782hM10791e == null && (abstractRunnableC2782hM10791e = (AbstractRunnableC2782h) this.f9864f.m10111e()) == null) {
                        break;
                    }
                } else {
                    abstractRunnableC2782hM10791e = cVarM10768p.m10791e(true);
                    if (abstractRunnableC2782hM10791e == null) {
                        abstractRunnableC2782hM10791e = (AbstractRunnableC2782h) this.f9863e.m10111e();
                        if (abstractRunnableC2782hM10791e == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m10773g1(abstractRunnableC2782hM10791e);
            }
            if (cVarM10768p != null) {
                cVarM10768p.m10797r(d.TERMINATED);
            }
            f9855o.set(this, 0L);
            f9856p.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: o */
    public final AbstractRunnableC2782h m10775o(Runnable runnable, boolean z10) {
        long jMo10799a = AbstractC2784j.f9900f.mo10799a();
        if (!(runnable instanceof AbstractRunnableC2782h)) {
            return AbstractC2784j.m10803b(runnable, jMo10799a, z10);
        }
        AbstractRunnableC2782h abstractRunnableC2782h = (AbstractRunnableC2782h) runnable;
        abstractRunnableC2782h.f9892a = jMo10799a;
        abstractRunnableC2782h.f9893b = z10;
        return abstractRunnableC2782h;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m10776q1() {
        if (m10762J1() || m10761I1(this, 0L, 1, null)) {
            return;
        }
        m10762J1();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM10139a = this.f9865i.m10139a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iM10139a; i15++) {
            c cVar = (c) this.f9865i.m10140b(i15);
            if (cVar != null) {
                int iM10819i = cVar.f9868a.m10819i();
                int i16 = b.f9866a[cVar.f9870c.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM10819i);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iM10819i);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iM10819i > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iM10819i);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        throw new C8206k();
                    }
                    i14++;
                }
            }
        }
        long j10 = f9856p.get(this);
        return this.f9862d + '@' + AbstractC1965T.m7665b(this) + "[Pool Size {core = " + this.f9859a + ", max = " + this.f9860b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f9863e.m10110c() + ", global blocking queue size = " + this.f9864f.m10110c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f9859a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: v */
    public final void m10777v(Runnable runnable, boolean z10, boolean z11) {
        AbstractC1985c.m7703a();
        AbstractRunnableC2782h abstractRunnableC2782hM10775o = m10775o(runnable, z10);
        boolean z12 = abstractRunnableC2782hM10775o.f9893b;
        long jAddAndGet = z12 ? f9856p.addAndGet(this, 2097152L) : 0L;
        AbstractRunnableC2782h abstractRunnableC2782hM10769v1 = m10769v1(m10768p(), abstractRunnableC2782hM10775o, z11);
        if (abstractRunnableC2782hM10769v1 != null && !m10765h(abstractRunnableC2782hM10769v1)) {
            throw new RejectedExecutionException(this.f9862d + " was terminated");
        }
        if (z12) {
            m10767m1(jAddAndGet);
        } else {
            m10776q1();
        }
    }

    /* JADX INFO: renamed from: W9.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class c extends Thread {

        /* JADX INFO: renamed from: o */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f9867o = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a */
        public final C2786l f9868a;

        /* JADX INFO: renamed from: b */
        private final C8009E f9869b;

        /* JADX INFO: renamed from: c */
        public d f9870c;

        /* JADX INFO: renamed from: d */
        private long f9871d;

        /* JADX INFO: renamed from: e */
        private long f9872e;

        /* JADX INFO: renamed from: f */
        private int f9873f;

        /* JADX INFO: renamed from: i */
        public boolean f9874i;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(ExecutorC2775a.this.getClass().getClassLoader());
            this.f9868a = new C2786l();
            this.f9869b = new C8009E();
            this.f9870c = d.DORMANT;
            this.nextParkedWorker = ExecutorC2775a.f9858r;
            int iNanoTime = (int) System.nanoTime();
            this.f9873f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        /* JADX INFO: renamed from: b */
        private final void m10779b(AbstractRunnableC2782h abstractRunnableC2782h) {
            this.f9871d = 0L;
            if (this.f9870c == d.PARKING) {
                this.f9870c = d.BLOCKING;
            }
            if (!abstractRunnableC2782h.f9893b) {
                ExecutorC2775a.this.m10773g1(abstractRunnableC2782h);
                return;
            }
            if (m10797r(d.BLOCKING)) {
                ExecutorC2775a.this.m10776q1();
            }
            ExecutorC2775a.this.m10773g1(abstractRunnableC2782h);
            ExecutorC2775a.m10757B().addAndGet(ExecutorC2775a.this, -2097152L);
            if (this.f9870c != d.TERMINATED) {
                this.f9870c = d.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        private final AbstractRunnableC2782h m10780c(boolean z10) {
            AbstractRunnableC2782h abstractRunnableC2782hM10785l;
            AbstractRunnableC2782h abstractRunnableC2782hM10785l2;
            if (z10) {
                boolean z11 = m10794j(ExecutorC2775a.this.f9859a * 2) == 0;
                if (z11 && (abstractRunnableC2782hM10785l2 = m10785l()) != null) {
                    return abstractRunnableC2782hM10785l2;
                }
                AbstractRunnableC2782h abstractRunnableC2782hM10821k = this.f9868a.m10821k();
                if (abstractRunnableC2782hM10821k != null) {
                    return abstractRunnableC2782hM10821k;
                }
                if (!z11 && (abstractRunnableC2782hM10785l = m10785l()) != null) {
                    return abstractRunnableC2782hM10785l;
                }
            } else {
                AbstractRunnableC2782h abstractRunnableC2782hM10785l3 = m10785l();
                if (abstractRunnableC2782hM10785l3 != null) {
                    return abstractRunnableC2782hM10785l3;
                }
            }
            return m10789s(3);
        }

        /* JADX INFO: renamed from: d */
        private final AbstractRunnableC2782h m10781d() {
            AbstractRunnableC2782h abstractRunnableC2782hM10822l = this.f9868a.m10822l();
            return (abstractRunnableC2782hM10822l == null && (abstractRunnableC2782hM10822l = (AbstractRunnableC2782h) ExecutorC2775a.this.f9864f.m10111e()) == null) ? m10789s(1) : abstractRunnableC2782hM10822l;
        }

        /* JADX INFO: renamed from: i */
        private final boolean m10783i() {
            return this.nextParkedWorker != ExecutorC2775a.f9858r;
        }

        /* JADX INFO: renamed from: k */
        private final void m10784k() {
            if (this.f9871d == 0) {
                this.f9871d = System.nanoTime() + ExecutorC2775a.this.f9861c;
            }
            LockSupport.parkNanos(ExecutorC2775a.this.f9861c);
            if (System.nanoTime() - this.f9871d >= 0) {
                this.f9871d = 0L;
                m10790t();
            }
        }

        /* JADX INFO: renamed from: l */
        private final AbstractRunnableC2782h m10785l() {
            if (m10794j(2) == 0) {
                AbstractRunnableC2782h abstractRunnableC2782h = (AbstractRunnableC2782h) ExecutorC2775a.this.f9863e.m10111e();
                return abstractRunnableC2782h != null ? abstractRunnableC2782h : (AbstractRunnableC2782h) ExecutorC2775a.this.f9864f.m10111e();
            }
            AbstractRunnableC2782h abstractRunnableC2782h2 = (AbstractRunnableC2782h) ExecutorC2775a.this.f9864f.m10111e();
            return abstractRunnableC2782h2 != null ? abstractRunnableC2782h2 : (AbstractRunnableC2782h) ExecutorC2775a.this.f9863e.m10111e();
        }

        /* JADX INFO: renamed from: m */
        private final void m10786m() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (ExecutorC2775a.this.isTerminated() || this.f9870c == d.TERMINATED) {
                        break loop0;
                    }
                    AbstractRunnableC2782h abstractRunnableC2782hM10791e = m10791e(this.f9874i);
                    if (abstractRunnableC2782hM10791e != null) {
                        this.f9872e = 0L;
                        m10779b(abstractRunnableC2782hM10791e);
                        break;
                    }
                    this.f9874i = false;
                    if (this.f9872e == 0) {
                        m10788q();
                    } else {
                        if (z10) {
                            m10797r(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f9872e);
                            this.f9872e = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            m10797r(d.TERMINATED);
        }

        /* JADX INFO: renamed from: p */
        private final boolean m10787p() {
            long j10;
            if (this.f9870c == d.CPU_ACQUIRED) {
                return true;
            }
            ExecutorC2775a executorC2775a = ExecutorC2775a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM10757B = ExecutorC2775a.m10757B();
            do {
                j10 = atomicLongFieldUpdaterM10757B.get(executorC2775a);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC2775a.m10757B().compareAndSet(executorC2775a, j10, j10 - 4398046511104L));
            this.f9870c = d.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: q */
        private final void m10788q() {
            if (!m10783i()) {
                ExecutorC2775a.this.m10771Y0(this);
                return;
            }
            f9867o.set(this, -1);
            while (m10783i() && f9867o.get(this) == -1 && !ExecutorC2775a.this.isTerminated() && this.f9870c != d.TERMINATED) {
                m10797r(d.PARKING);
                Thread.interrupted();
                m10784k();
            }
        }

        /* JADX INFO: renamed from: s */
        private final AbstractRunnableC2782h m10789s(int i10) {
            int i11 = (int) (ExecutorC2775a.m10757B().get(ExecutorC2775a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iM10794j = m10794j(i11);
            ExecutorC2775a executorC2775a = ExecutorC2775a.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iM10794j++;
                if (iM10794j > i11) {
                    iM10794j = 1;
                }
                c cVar = (c) executorC2775a.f9865i.m10140b(iM10794j);
                if (cVar != null && cVar != this) {
                    long jM10823r = cVar.f9868a.m10823r(i10, this.f9869b);
                    if (jM10823r == -1) {
                        C8009E c8009e = this.f9869b;
                        AbstractRunnableC2782h abstractRunnableC2782h = (AbstractRunnableC2782h) c8009e.f30725a;
                        c8009e.f30725a = null;
                        return abstractRunnableC2782h;
                    }
                    if (jM10823r > 0) {
                        jMin = Math.min(jMin, jM10823r);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f9872e = jMin;
            return null;
        }

        /* JADX INFO: renamed from: t */
        private final void m10790t() {
            ExecutorC2775a executorC2775a = ExecutorC2775a.this;
            synchronized (executorC2775a.f9865i) {
                try {
                    if (executorC2775a.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC2775a.m10757B().get(executorC2775a) & 2097151)) <= executorC2775a.f9859a) {
                        return;
                    }
                    if (f9867o.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        m10795n(0);
                        executorC2775a.m10772f1(this, i10, 0);
                        int andDecrement = (int) (ExecutorC2775a.m10757B().getAndDecrement(executorC2775a) & 2097151);
                        if (andDecrement != i10) {
                            Object objM10140b = executorC2775a.f9865i.m10140b(andDecrement);
                            Intrinsics.m34619d(objM10140b);
                            c cVar = (c) objM10140b;
                            executorC2775a.f9865i.m10141c(i10, cVar);
                            cVar.m10795n(i10);
                            executorC2775a.m10772f1(cVar, andDecrement, i10);
                        }
                        executorC2775a.f9865i.m10141c(andDecrement, null);
                        Unit unit = Unit.f30640a;
                        this.f9870c = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final AbstractRunnableC2782h m10791e(boolean z10) {
            return m10787p() ? m10780c(z10) : m10781d();
        }

        /* JADX INFO: renamed from: f */
        public final int m10792f() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: g */
        public final Object m10793g() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: j */
        public final int m10794j(int i10) {
            int i11 = this.f9873f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f9873f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i15 & i14 : (Integer.MAX_VALUE & i14) % i10;
        }

        /* JADX INFO: renamed from: n */
        public final void m10795n(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ExecutorC2775a.this.f9862d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        /* JADX INFO: renamed from: o */
        public final void m10796o(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m10797r(d dVar) {
            d dVar2 = this.f9870c;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                ExecutorC2775a.m10757B().addAndGet(ExecutorC2775a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f9870c = dVar;
            }
            return z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m10786m();
        }

        public c(ExecutorC2775a executorC2775a, int i10) {
            this();
            m10795n(i10);
        }
    }
}
