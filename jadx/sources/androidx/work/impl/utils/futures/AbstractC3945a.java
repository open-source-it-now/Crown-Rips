package androidx.work.impl.utils.futures;

import androidx.concurrent.futures.AbstractC3507b;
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

/* JADX INFO: renamed from: androidx.work.impl.utils.futures.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3945a implements ListenableFuture {

    /* JADX INFO: renamed from: d */
    static final boolean f16194d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    private static final Logger f16195e = Logger.getLogger(AbstractC3945a.class.getName());

    /* JADX INFO: renamed from: f */
    static final b f16196f;

    /* JADX INFO: renamed from: i */
    private static final Object f16197i;

    /* JADX INFO: renamed from: a */
    volatile Object f16198a;

    /* JADX INFO: renamed from: b */
    volatile e f16199b;

    /* JADX INFO: renamed from: c */
    volatile i f16200c;

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo17966a(AbstractC3945a abstractC3945a, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo17967b(AbstractC3945a abstractC3945a, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo17968c(AbstractC3945a abstractC3945a, i iVar, i iVar2);

        /* JADX INFO: renamed from: d */
        abstract void mo17969d(i iVar, i iVar2);

        /* JADX INFO: renamed from: e */
        abstract void mo17970e(i iVar, Thread thread);
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: c */
        static final c f16201c;

        /* JADX INFO: renamed from: d */
        static final c f16202d;

        /* JADX INFO: renamed from: a */
        final boolean f16203a;

        /* JADX INFO: renamed from: b */
        final Throwable f16204b;

        static {
            if (AbstractC3945a.f16194d) {
                f16202d = null;
                f16201c = null;
            } else {
                f16202d = new c(false, null);
                f16201c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f16203a = z10;
            this.f16204b = th;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d {

        /* JADX INFO: renamed from: b */
        static final d f16205b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        final Throwable f16206a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a */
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
            this.f16206a = (Throwable) AbstractC3945a.m17950d(th);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e {

        /* JADX INFO: renamed from: d */
        static final e f16207d = new e(null, null);

        /* JADX INFO: renamed from: a */
        final Runnable f16208a;

        /* JADX INFO: renamed from: b */
        final Executor f16209b;

        /* JADX INFO: renamed from: c */
        e f16210c;

        e(Runnable runnable, Executor executor) {
            this.f16208a = runnable;
            this.f16209b = executor;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f16211a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f16212b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f16213c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f16214d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f16215e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f16211a = atomicReferenceFieldUpdater;
            this.f16212b = atomicReferenceFieldUpdater2;
            this.f16213c = atomicReferenceFieldUpdater3;
            this.f16214d = atomicReferenceFieldUpdater4;
            this.f16215e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: a */
        boolean mo17966a(AbstractC3945a abstractC3945a, e eVar, e eVar2) {
            return AbstractC3507b.m14233a(this.f16214d, abstractC3945a, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: b */
        boolean mo17967b(AbstractC3945a abstractC3945a, Object obj, Object obj2) {
            return AbstractC3507b.m14233a(this.f16215e, abstractC3945a, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: c */
        boolean mo17968c(AbstractC3945a abstractC3945a, i iVar, i iVar2) {
            return AbstractC3507b.m14233a(this.f16213c, abstractC3945a, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: d */
        void mo17969d(i iVar, i iVar2) {
            this.f16212b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: e */
        void mo17970e(i iVar, Thread thread) {
            this.f16211a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final AbstractC3945a f16216a;

        /* JADX INFO: renamed from: b */
        final ListenableFuture f16217b;

        g(AbstractC3945a abstractC3945a, ListenableFuture listenableFuture) {
            this.f16216a = abstractC3945a;
            this.f16217b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f16216a.f16198a != this) {
                return;
            }
            if (AbstractC3945a.f16196f.mo17967b(this.f16216a, this, AbstractC3945a.m17955i(this.f16217b))) {
                AbstractC3945a.m17952f(this.f16216a);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: a */
        boolean mo17966a(AbstractC3945a abstractC3945a, e eVar, e eVar2) {
            synchronized (abstractC3945a) {
                try {
                    if (abstractC3945a.f16199b != eVar) {
                        return false;
                    }
                    abstractC3945a.f16199b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: b */
        boolean mo17967b(AbstractC3945a abstractC3945a, Object obj, Object obj2) {
            synchronized (abstractC3945a) {
                try {
                    if (abstractC3945a.f16198a != obj) {
                        return false;
                    }
                    abstractC3945a.f16198a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: c */
        boolean mo17968c(AbstractC3945a abstractC3945a, i iVar, i iVar2) {
            synchronized (abstractC3945a) {
                try {
                    if (abstractC3945a.f16200c != iVar) {
                        return false;
                    }
                    abstractC3945a.f16200c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: d */
        void mo17969d(i iVar, i iVar2) {
            iVar.f16220b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.AbstractC3945a.b
        /* JADX INFO: renamed from: e */
        void mo17970e(i iVar, Thread thread) {
            iVar.f16219a = thread;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class i {

        /* JADX INFO: renamed from: c */
        static final i f16218c = new i(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f16219a;

        /* JADX INFO: renamed from: b */
        volatile i f16220b;

        i(boolean z10) {
        }

        /* JADX INFO: renamed from: a */
        void m17971a(i iVar) {
            AbstractC3945a.f16196f.mo17969d(this, iVar);
        }

        /* JADX INFO: renamed from: b */
        void m17972b() {
            Thread thread = this.f16219a;
            if (thread != null) {
                this.f16219a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            AbstractC3945a.f16196f.mo17970e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3945a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3945a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC3945a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f16196f = hVar;
        if (th != null) {
            f16195e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f16197i = new Object();
    }

    protected AbstractC3945a() {
    }

    /* JADX INFO: renamed from: a */
    private void m17948a(StringBuilder sb2) {
        try {
            Object objM17956j = m17956j(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(m17959r(objM17956j));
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

    /* JADX INFO: renamed from: c */
    private static CancellationException m17949c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: d */
    static Object m17950d(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: e */
    private e m17951e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f16199b;
        } while (!f16196f.mo17966a(this, eVar2, e.f16207d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f16210c;
            eVar.f16210c = eVar3;
        }
    }

    /* JADX INFO: renamed from: f */
    static void m17952f(AbstractC3945a abstractC3945a) {
        e eVar = null;
        while (true) {
            abstractC3945a.m17957m();
            abstractC3945a.m17960b();
            e eVarM17951e = abstractC3945a.m17951e(eVar);
            while (eVarM17951e != null) {
                eVar = eVarM17951e.f16210c;
                Runnable runnable = eVarM17951e.f16208a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    abstractC3945a = gVar.f16216a;
                    if (abstractC3945a.f16198a == gVar) {
                        if (f16196f.mo17967b(abstractC3945a, gVar, m17955i(gVar.f16217b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    m17953g(runnable, eVarM17951e.f16209b);
                }
                eVarM17951e = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m17953g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f16195e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: h */
    private Object m17954h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m17949c("Task was cancelled.", ((c) obj).f16204b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f16206a);
        }
        if (obj == f16197i) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: i */
    static Object m17955i(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof AbstractC3945a) {
            Object obj = ((AbstractC3945a) listenableFuture).f16198a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f16203a) {
                return cVar.f16204b != null ? new c(false, cVar.f16204b) : c.f16202d;
            }
            return obj;
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!f16194d) && zIsCancelled) {
            return c.f16202d;
        }
        try {
            Object objM17956j = m17956j(listenableFuture);
            return objM17956j == null ? f16197i : objM17956j;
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

    /* JADX INFO: renamed from: j */
    private static Object m17956j(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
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
        return obj;
    }

    /* JADX INFO: renamed from: m */
    private void m17957m() {
        i iVar;
        do {
            iVar = this.f16200c;
        } while (!f16196f.mo17968c(this, iVar, i.f16218c));
        while (iVar != null) {
            iVar.m17972b();
            iVar = iVar.f16220b;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m17958n(i iVar) {
        iVar.f16219a = null;
        while (true) {
            i iVar2 = this.f16200c;
            if (iVar2 == i.f16218c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f16220b;
                if (iVar2.f16219a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f16220b = iVar4;
                    if (iVar3.f16219a == null) {
                    }
                } else if (!f16196f.mo17968c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: r */
    private String m17959r(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        m17950d(runnable);
        m17950d(executor);
        e eVar = this.f16199b;
        if (eVar != e.f16207d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f16210c = eVar;
                if (f16196f.mo17966a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f16199b;
                }
            } while (eVar != e.f16207d);
        }
        m17953g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f16198a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f16194d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f16201c : c.f16202d;
        }
        boolean z11 = false;
        while (true) {
            if (f16196f.mo17967b(this, obj, cVar)) {
                if (z10) {
                    this.m17961k();
                }
                m17952f(this);
                if (obj instanceof g) {
                    ListenableFuture listenableFuture = ((g) obj).f16217b;
                    if (listenableFuture instanceof AbstractC3945a) {
                        this = (AbstractC3945a) listenableFuture;
                        obj = this.f16198a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        listenableFuture.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f16198a;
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
        Object obj = this.f16198a;
        if ((obj != null) && (!(obj instanceof g))) {
            return m17954h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f16200c;
            if (iVar != i.f16218c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.m17971a(iVar);
                    if (f16196f.mo17968c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                m17958n(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f16198a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m17954h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        m17958n(iVar2);
                        break;
                    }
                    iVar = this.f16200c;
                    if (iVar == i.f16218c) {
                    }
                }
            }
            return m17954h(this.f16198a);
        }
        while (nanos > 0) {
            Object obj3 = this.f16198a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return m17954h(obj3);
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
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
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
        return this.f16198a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f16198a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    protected String m17962l() {
        Object obj = this.f16198a;
        if (obj instanceof g) {
            return "setFuture=[" + m17959r(((g) obj).f16217b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: o */
    protected boolean mo17963o(Object obj) {
        if (obj == null) {
            obj = f16197i;
        }
        if (!f16196f.mo17967b(this, null, obj)) {
            return false;
        }
        m17952f(this);
        return true;
    }

    /* JADX INFO: renamed from: p */
    protected boolean mo17964p(Throwable th) {
        if (!f16196f.mo17967b(this, null, new d((Throwable) m17950d(th)))) {
            return false;
        }
        m17952f(this);
        return true;
    }

    /* JADX INFO: renamed from: q */
    protected boolean mo17965q(ListenableFuture listenableFuture) {
        d dVar;
        m17950d(listenableFuture);
        Object obj = this.f16198a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f16196f.mo17967b(this, null, m17955i(listenableFuture))) {
                    return false;
                }
                m17952f(this);
                return true;
            }
            g gVar = new g(this, listenableFuture);
            if (f16196f.mo17967b(this, null, gVar)) {
                try {
                    listenableFuture.addListener(gVar, EnumC3946b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f16205b;
                    }
                    f16196f.mo17967b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f16198a;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f16203a);
        }
        return false;
    }

    public String toString() {
        String strM17962l;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m17948a(sb2);
        } else {
            try {
                strM17962l = m17962l();
            } catch (RuntimeException e10) {
                strM17962l = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strM17962l != null && !strM17962l.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strM17962l);
                sb2.append("]");
            } else if (isDone()) {
                m17948a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f16198a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m17954h(obj2);
            }
            i iVar = this.f16200c;
            if (iVar != i.f16218c) {
                i iVar2 = new i();
                do {
                    iVar2.m17971a(iVar);
                    if (f16196f.mo17968c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f16198a;
                            } else {
                                m17958n(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m17954h(obj);
                    }
                    iVar = this.f16200c;
                } while (iVar != i.f16218c);
            }
            return m17954h(this.f16198a);
        }
        throw new InterruptedException();
    }

    /* JADX INFO: renamed from: b */
    protected void m17960b() {
    }

    /* JADX INFO: renamed from: k */
    protected void m17961k() {
    }
}
