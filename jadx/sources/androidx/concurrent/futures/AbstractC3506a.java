package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.concurrent.futures.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3506a implements ListenableFuture {
    static final b ATOMIC_HELPER;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    volatile e listeners;
    volatile Object value;
    volatile i waiters;
    static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger log = Logger.getLogger(AbstractC3506a.class.getName());

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo14226a(AbstractC3506a abstractC3506a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo14227b(AbstractC3506a abstractC3506a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo14228c(AbstractC3506a abstractC3506a, i iVar, i iVar2);

        /* JADX INFO: renamed from: d */
        abstract void mo14229d(i iVar, i iVar2);

        /* JADX INFO: renamed from: e */
        abstract void mo14230e(i iVar, Thread thread);
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: c */
        static final c f13046c;

        /* JADX INFO: renamed from: d */
        static final c f13047d;

        /* JADX INFO: renamed from: a */
        final boolean f13048a;

        /* JADX INFO: renamed from: b */
        final Throwable f13049b;

        static {
            if (AbstractC3506a.GENERATE_CANCELLATION_CAUSES) {
                f13047d = null;
                f13046c = null;
            } else {
                f13047d = new c(false, null);
                f13046c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f13048a = z10;
            this.f13049b = th;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d {

        /* JADX INFO: renamed from: b */
        static final d f13050b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        final Throwable f13051a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends Throwable {
            a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f13051a = (Throwable) AbstractC3506a.checkNotNull(th);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e {

        /* JADX INFO: renamed from: d */
        static final e f13052d = new e(null, null);

        /* JADX INFO: renamed from: a */
        final Runnable f13053a;

        /* JADX INFO: renamed from: b */
        final Executor f13054b;

        /* JADX INFO: renamed from: c */
        e f13055c;

        e(Runnable runnable, Executor executor) {
            this.f13053a = runnable;
            this.f13054b = executor;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f13056a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f13057b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f13058c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f13059d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f13060e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f13056a = atomicReferenceFieldUpdater;
            this.f13057b = atomicReferenceFieldUpdater2;
            this.f13058c = atomicReferenceFieldUpdater3;
            this.f13059d = atomicReferenceFieldUpdater4;
            this.f13060e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: a */
        boolean mo14226a(AbstractC3506a abstractC3506a, e eVar, e eVar2) {
            return AbstractC3507b.m14233a(this.f13059d, abstractC3506a, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: b */
        boolean mo14227b(AbstractC3506a abstractC3506a, Object obj, Object obj2) {
            return AbstractC3507b.m14233a(this.f13060e, abstractC3506a, obj, obj2);
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: c */
        boolean mo14228c(AbstractC3506a abstractC3506a, i iVar, i iVar2) {
            return AbstractC3507b.m14233a(this.f13058c, abstractC3506a, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: d */
        void mo14229d(i iVar, i iVar2) {
            this.f13057b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: e */
        void mo14230e(i iVar, Thread thread) {
            this.f13056a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final AbstractC3506a f13061a;

        /* JADX INFO: renamed from: b */
        final ListenableFuture f13062b;

        g(AbstractC3506a abstractC3506a, ListenableFuture listenableFuture) {
            this.f13061a = abstractC3506a;
            this.f13062b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13061a.value != this) {
                return;
            }
            if (AbstractC3506a.ATOMIC_HELPER.mo14227b(this.f13061a, this, AbstractC3506a.getFutureValue(this.f13062b))) {
                AbstractC3506a.complete(this.f13061a);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: a */
        boolean mo14226a(AbstractC3506a abstractC3506a, e eVar, e eVar2) {
            synchronized (abstractC3506a) {
                try {
                    if (abstractC3506a.listeners != eVar) {
                        return false;
                    }
                    abstractC3506a.listeners = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: b */
        boolean mo14227b(AbstractC3506a abstractC3506a, Object obj, Object obj2) {
            synchronized (abstractC3506a) {
                try {
                    if (abstractC3506a.value != obj) {
                        return false;
                    }
                    abstractC3506a.value = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: c */
        boolean mo14228c(AbstractC3506a abstractC3506a, i iVar, i iVar2) {
            synchronized (abstractC3506a) {
                try {
                    if (abstractC3506a.waiters != iVar) {
                        return false;
                    }
                    abstractC3506a.waiters = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: d */
        void mo14229d(i iVar, i iVar2) {
            iVar.f13065b = iVar2;
        }

        @Override // androidx.concurrent.futures.AbstractC3506a.b
        /* JADX INFO: renamed from: e */
        void mo14230e(i iVar, Thread thread) {
            iVar.f13064a = thread;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class i {

        /* JADX INFO: renamed from: c */
        static final i f13063c = new i(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f13064a;

        /* JADX INFO: renamed from: b */
        volatile i f13065b;

        i(boolean z10) {
        }

        /* JADX INFO: renamed from: a */
        void m14231a(i iVar) {
            AbstractC3506a.ATOMIC_HELPER.mo14229d(this, iVar);
        }

        /* JADX INFO: renamed from: b */
        void m14232b() {
            Thread thread = this.f13064a;
            if (thread != null) {
                this.f13064a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            AbstractC3506a.ATOMIC_HELPER.mo14230e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3506a.class, i.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3506a.class, e.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3506a.class, Object.class, "value"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        ATOMIC_HELPER = hVar;
        if (th != null) {
            log.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        NULL = new Object();
    }

    protected AbstractC3506a() {
    }

    /* JADX INFO: renamed from: a */
    private void m14218a(StringBuilder sb2) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m14225j(uninterruptibly));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    /* JADX INFO: renamed from: b */
    private static CancellationException m14219b(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: c */
    private e m14220c(e eVar) {
        e eVar2;
        do {
            eVar2 = this.listeners;
        } while (!ATOMIC_HELPER.mo14226a(this, eVar2, e.f13052d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f13055c;
            eVar.f13055c = eVar3;
        }
    }

    static <T> T checkNotNull(T t10) {
        t10.getClass();
        return t10;
    }

    static void complete(AbstractC3506a abstractC3506a) {
        e eVar = null;
        while (true) {
            abstractC3506a.m14223f();
            abstractC3506a.afterDone();
            e eVarM14220c = abstractC3506a.m14220c(eVar);
            while (eVarM14220c != null) {
                eVar = eVarM14220c.f13055c;
                Runnable runnable = eVarM14220c.f13053a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC3506a = gVar.f13061a;
                    if (abstractC3506a.value == gVar) {
                        if (ATOMIC_HELPER.mo14227b(abstractC3506a, gVar, getFutureValue(gVar.f13062b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m14221d(runnable, eVarM14220c.f13054b);
                }
                eVarM14220c = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m14221d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            log.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: e */
    private Object m14222e(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m14219b("Task was cancelled.", ((c) obj).f13049b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f13051a);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    private void m14223f() {
        i iVar;
        do {
            iVar = this.waiters;
        } while (!ATOMIC_HELPER.mo14228c(this, iVar, i.f13063c));
        while (iVar != null) {
            iVar.m14232b();
            iVar = iVar.f13065b;
        }
    }

    static Object getFutureValue(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractC3506a) {
            Object obj = ((AbstractC3506a) listenableFuture).value;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f13048a) {
                return cVar.f13049b != null ? new c(false, cVar.f13049b) : c.f13047d;
            }
            return obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            return c.f13047d;
        }
        try {
            Object uninterruptibly = getUninterruptibly(listenableFuture);
            return uninterruptibly == null ? NULL : uninterruptibly;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    static <V> V getUninterruptibly(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    /* JADX INFO: renamed from: h */
    private void m14224h(i iVar) {
        iVar.f13064a = null;
        while (true) {
            i iVar2 = this.waiters;
            if (iVar2 == i.f13063c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f13065b;
                if (iVar2.f13064a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f13065b = iVar4;
                    if (iVar3.f13064a == null) {
                    }
                } else if (!ATOMIC_HELPER.mo14228c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: j */
    private String m14225j(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        checkNotNull(runnable);
        checkNotNull(executor);
        e eVar = this.listeners;
        if (eVar != e.f13052d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f13055c = eVar;
                if (ATOMIC_HELPER.mo14226a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.listeners;
                }
            } while (eVar != e.f13052d);
        }
        m14221d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f13046c : c.f13047d;
        }
        boolean z11 = false;
        while (true) {
            if (ATOMIC_HELPER.mo14227b(this, obj, cVar)) {
                if (z10) {
                    this.interruptTask();
                }
                complete(this);
                if (obj instanceof g) {
                    ListenableFuture listenableFuture = ((g) obj).f13062b;
                    if (listenableFuture instanceof AbstractC3506a) {
                        this = (AbstractC3506a) listenableFuture;
                        obj = this.value;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        listenableFuture.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.value;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof g))) {
            return m14222e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= SPIN_THRESHOLD_NANOS) {
            i iVar = this.waiters;
            if (iVar != i.f13063c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.m14231a(iVar);
                    if (ATOMIC_HELPER.mo14228c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m14224h(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m14222e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= SPIN_THRESHOLD_NANOS);
                        m14224h(iVar2);
                        break;
                    }
                    iVar = this.waiters;
                    if (iVar == i.f13063c) {
                    }
                }
            }
            return m14222e(this.value);
        }
        while (nanos > 0) {
            Object obj3 = this.value;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m14222e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + SPIN_THRESHOLD_NANOS < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > SPIN_THRESHOLD_NANOS;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.value;
        return (!(obj instanceof g)) & (obj != null);
    }

    final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String pendingToString() {
        Object obj = this.value;
        if (obj instanceof g) {
            return "setFuture=[" + m14225j(((g) obj).f13062b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.mo14227b(this, null, obj)) {
            return false;
        }
        complete(this);
        return true;
    }

    protected boolean setException(Throwable th) {
        if (!ATOMIC_HELPER.mo14227b(this, null, new d((Throwable) checkNotNull(th)))) {
            return false;
        }
        complete(this);
        return true;
    }

    protected boolean setFuture(ListenableFuture listenableFuture) {
        d dVar;
        checkNotNull(listenableFuture);
        Object obj = this.value;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!ATOMIC_HELPER.mo14227b(this, null, getFutureValue(listenableFuture))) {
                    return false;
                }
                complete(this);
                return true;
            }
            g gVar = new g(this, listenableFuture);
            if (ATOMIC_HELPER.mo14227b(this, null, gVar)) {
                try {
                    listenableFuture.addListener(gVar, EnumC3509d.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f13050b;
                    }
                    ATOMIC_HELPER.mo14227b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f13048a);
        }
        return false;
    }

    public String toString() {
        String strPendingToString;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m14218a(sb2);
        } else {
            try {
                strPendingToString = pendingToString();
            } catch (RuntimeException e10) {
                strPendingToString = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strPendingToString != null && !strPendingToString.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strPendingToString);
                sb2.append("]");
            } else if (isDone()) {
                m14218a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof c) && ((c) obj).f13048a;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m14222e(obj2);
            }
            i iVar = this.waiters;
            if (iVar != i.f13063c) {
                i iVar2 = new i();
                do {
                    iVar2.m14231a(iVar);
                    if (ATOMIC_HELPER.mo14228c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                m14224h(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m14222e(obj);
                    }
                    iVar = this.waiters;
                } while (iVar != i.f13063c);
            }
            return m14222e(this.value);
        }
        throw new InterruptedException();
    }

    protected void afterDone() {
    }

    protected void interruptTask() {
    }
}
