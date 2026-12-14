package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractC3507b;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import p546s5.AbstractC8985n;
import p546s5.AbstractC8989r;
import p546s5.AbstractC8992u;
import p620y5.AbstractC9392a;
import p620y5.AbstractC9393b;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.util.concurrent.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5479b extends AbstractC9392a implements ListenableFuture {
    private static final b ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final Logger log;
    private volatile e listeners;
    private volatile Object value;
    private volatile l waiters;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        abstract boolean mo24108a(AbstractC5479b abstractC5479b, e eVar, e eVar2);

        /* JADX INFO: renamed from: b */
        abstract boolean mo24109b(AbstractC5479b abstractC5479b, Object obj, Object obj2);

        /* JADX INFO: renamed from: c */
        abstract boolean mo24110c(AbstractC5479b abstractC5479b, l lVar, l lVar2);

        /* JADX INFO: renamed from: d */
        abstract e mo24111d(AbstractC5479b abstractC5479b, e eVar);

        /* JADX INFO: renamed from: e */
        abstract l mo24112e(AbstractC5479b abstractC5479b, l lVar);

        /* JADX INFO: renamed from: f */
        abstract void mo24113f(l lVar, l lVar2);

        /* JADX INFO: renamed from: g */
        abstract void mo24114g(l lVar, Thread thread);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: c */
        static final c f21743c;

        /* JADX INFO: renamed from: d */
        static final c f21744d;

        /* JADX INFO: renamed from: a */
        final boolean f21745a;

        /* JADX INFO: renamed from: b */
        final Throwable f21746b;

        static {
            if (AbstractC5479b.GENERATE_CANCELLATION_CAUSES) {
                f21744d = null;
                f21743c = null;
            } else {
                f21744d = new c(false, null);
                f21743c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f21745a = z10;
            this.f21746b = th;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d {

        /* JADX INFO: renamed from: b */
        static final d f21747b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a */
        final Throwable f21748a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.b$d$a */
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
            this.f21748a = (Throwable) AbstractC8985n.m38504j(th);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f21753a;

        /* JADX INFO: renamed from: b */
        final AtomicReferenceFieldUpdater f21754b;

        /* JADX INFO: renamed from: c */
        final AtomicReferenceFieldUpdater f21755c;

        /* JADX INFO: renamed from: d */
        final AtomicReferenceFieldUpdater f21756d;

        /* JADX INFO: renamed from: e */
        final AtomicReferenceFieldUpdater f21757e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f21753a = atomicReferenceFieldUpdater;
            this.f21754b = atomicReferenceFieldUpdater2;
            this.f21755c = atomicReferenceFieldUpdater3;
            this.f21756d = atomicReferenceFieldUpdater4;
            this.f21757e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: a */
        boolean mo24108a(AbstractC5479b abstractC5479b, e eVar, e eVar2) {
            return AbstractC3507b.m14233a(this.f21756d, abstractC5479b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: b */
        boolean mo24109b(AbstractC5479b abstractC5479b, Object obj, Object obj2) {
            return AbstractC3507b.m14233a(this.f21757e, abstractC5479b, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: c */
        boolean mo24110c(AbstractC5479b abstractC5479b, l lVar, l lVar2) {
            return AbstractC3507b.m14233a(this.f21755c, abstractC5479b, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: d */
        e mo24111d(AbstractC5479b abstractC5479b, e eVar) {
            return (e) this.f21756d.getAndSet(abstractC5479b, eVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: e */
        l mo24112e(AbstractC5479b abstractC5479b, l lVar) {
            return (l) this.f21755c.getAndSet(abstractC5479b, lVar);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: f */
        void mo24113f(l lVar, l lVar2) {
            this.f21754b.lazySet(lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: g */
        void mo24114g(l lVar, Thread thread) {
            this.f21753a.lazySet(lVar, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final AbstractC5479b f21758a;

        /* JADX INFO: renamed from: b */
        final ListenableFuture f21759b;

        g(AbstractC5479b abstractC5479b, ListenableFuture listenableFuture) {
            this.f21758a = abstractC5479b;
            this.f21759b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21758a.value != this) {
                return;
            }
            if (AbstractC5479b.ATOMIC_HELPER.mo24109b(this.f21758a, this, AbstractC5479b.m24104j(this.f21759b))) {
                AbstractC5479b.m24101g(this.f21758a);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class h extends b {
        private h() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: a */
        boolean mo24108a(AbstractC5479b abstractC5479b, e eVar, e eVar2) {
            synchronized (abstractC5479b) {
                try {
                    if (abstractC5479b.listeners != eVar) {
                        return false;
                    }
                    abstractC5479b.listeners = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: b */
        boolean mo24109b(AbstractC5479b abstractC5479b, Object obj, Object obj2) {
            synchronized (abstractC5479b) {
                try {
                    if (abstractC5479b.value != obj) {
                        return false;
                    }
                    abstractC5479b.value = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: c */
        boolean mo24110c(AbstractC5479b abstractC5479b, l lVar, l lVar2) {
            synchronized (abstractC5479b) {
                try {
                    if (abstractC5479b.waiters != lVar) {
                        return false;
                    }
                    abstractC5479b.waiters = lVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: d */
        e mo24111d(AbstractC5479b abstractC5479b, e eVar) {
            e eVar2;
            synchronized (abstractC5479b) {
                try {
                    eVar2 = abstractC5479b.listeners;
                    if (eVar2 != eVar) {
                        abstractC5479b.listeners = eVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: e */
        l mo24112e(AbstractC5479b abstractC5479b, l lVar) {
            l lVar2;
            synchronized (abstractC5479b) {
                try {
                    lVar2 = abstractC5479b.waiters;
                    if (lVar2 != lVar) {
                        abstractC5479b.waiters = lVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: f */
        void mo24113f(l lVar, l lVar2) {
            lVar.f21768b = lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: g */
        void mo24114g(l lVar, Thread thread) {
            lVar.f21767a = thread;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface i extends ListenableFuture {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class j extends AbstractC5479b implements i {
        j() {
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public final Object get() {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public final Object get(long j10, TimeUnit timeUnit) {
            return super.get(j10, timeUnit);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class k extends b {

        /* JADX INFO: renamed from: a */
        static final Unsafe f21760a;

        /* JADX INFO: renamed from: b */
        static final long f21761b;

        /* JADX INFO: renamed from: c */
        static final long f21762c;

        /* JADX INFO: renamed from: d */
        static final long f21763d;

        /* JADX INFO: renamed from: e */
        static final long f21764e;

        /* JADX INFO: renamed from: f */
        static final long f21765f;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.b$k$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements PrivilegedExceptionAction {
            a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f21762c = unsafe.objectFieldOffset(AbstractC5479b.class.getDeclaredField("waiters"));
                f21761b = unsafe.objectFieldOffset(AbstractC5479b.class.getDeclaredField("listeners"));
                f21763d = unsafe.objectFieldOffset(AbstractC5479b.class.getDeclaredField("value"));
                f21764e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f21765f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f21760a = unsafe;
            } catch (Exception e11) {
                AbstractC8992u.m38547f(e11);
                throw new RuntimeException(e11);
            }
        }

        private k() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: a */
        boolean mo24108a(AbstractC5479b abstractC5479b, e eVar, e eVar2) {
            return AbstractC5480c.m24118a(f21760a, abstractC5479b, f21761b, eVar, eVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: b */
        boolean mo24109b(AbstractC5479b abstractC5479b, Object obj, Object obj2) {
            return AbstractC5480c.m24118a(f21760a, abstractC5479b, f21763d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: c */
        boolean mo24110c(AbstractC5479b abstractC5479b, l lVar, l lVar2) {
            return AbstractC5480c.m24118a(f21760a, abstractC5479b, f21762c, lVar, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: d */
        e mo24111d(AbstractC5479b abstractC5479b, e eVar) {
            e eVar2;
            do {
                eVar2 = abstractC5479b.listeners;
                if (eVar == eVar2) {
                    break;
                }
            } while (!mo24108a(abstractC5479b, eVar2, eVar));
            return eVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: e */
        l mo24112e(AbstractC5479b abstractC5479b, l lVar) {
            l lVar2;
            do {
                lVar2 = abstractC5479b.waiters;
                if (lVar == lVar2) {
                    break;
                }
            } while (!mo24110c(abstractC5479b, lVar2, lVar));
            return lVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: f */
        void mo24113f(l lVar, l lVar2) {
            f21760a.putObject(lVar, f21765f, lVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b.b
        /* JADX INFO: renamed from: g */
        void mo24114g(l lVar, Thread thread) {
            f21760a.putObject(lVar, f21764e, thread);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class l {

        /* JADX INFO: renamed from: c */
        static final l f21766c = new l(false);

        /* JADX INFO: renamed from: a */
        volatile Thread f21767a;

        /* JADX INFO: renamed from: b */
        volatile l f21768b;

        l(boolean z10) {
        }

        /* JADX INFO: renamed from: a */
        void m24116a(l lVar) {
            AbstractC5479b.ATOMIC_HELPER.mo24113f(this, lVar);
        }

        /* JADX INFO: renamed from: b */
        void m24117b() {
            Thread thread = this.f21767a;
            if (thread != null) {
                this.f21767a = null;
                LockSupport.unpark(thread);
            }
        }

        l() {
            AbstractC5479b.ATOMIC_HELPER.mo24114g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.b$a] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    static {
        boolean z10;
        Throwable th;
        b fVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        GENERATE_CANCELLATION_CAUSES = z10;
        log = Logger.getLogger(AbstractC5479b.class.getName());
        ?? r10 = 0;
        r10 = 0;
        try {
            fVar = new k();
            th = null;
        } catch (Throwable th2) {
            th = th2;
            try {
                fVar = new f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC5479b.class, l.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractC5479b.class, e.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractC5479b.class, Object.class, "value"));
            } catch (Throwable th3) {
                h hVar = new h();
                r10 = th3;
                fVar = hVar;
            }
        }
        ATOMIC_HELPER = fVar;
        if (r10 != 0) {
            ?? r11 = log;
            Level level = Level.SEVERE;
            r11.log(level, "UnsafeAtomicHelper is broken!", th);
            r11.log(level, "SafeAtomicHelper is broken!", r10);
        }
        NULL = new Object();
    }

    protected AbstractC5479b() {
    }

    /* JADX INFO: renamed from: a */
    private void m24095a(StringBuilder sb2) {
        try {
            Object objM24105k = m24105k(this);
            sb2.append("SUCCESS, result=[");
            m24097c(sb2, objM24105k);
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
    private void m24096b(StringBuilder sb2) {
        String string;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.value;
        if (obj instanceof g) {
            sb2.append(", setFuture=[");
            m24098d(sb2, ((g) obj).f21759b);
            sb2.append("]");
        } else {
            try {
                string = AbstractC8989r.m38535a(pendingToString());
            } catch (RuntimeException | StackOverflowError e10) {
                String strValueOf = String.valueOf(e10.getClass());
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 38);
                sb3.append("Exception thrown from implementation: ");
                sb3.append(strValueOf);
                string = sb3.toString();
            }
            if (string != null) {
                sb2.append(", info=[");
                sb2.append(string);
                sb2.append("]");
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            m24095a(sb2);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m24097c(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m24098d(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (RuntimeException | StackOverflowError e10) {
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e10.getClass());
        }
    }

    /* JADX INFO: renamed from: e */
    private static CancellationException m24099e(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX INFO: renamed from: f */
    private e m24100f(e eVar) {
        e eVarMo24111d = ATOMIC_HELPER.mo24111d(this, e.f21749d);
        e eVar2 = eVar;
        while (eVarMo24111d != null) {
            e eVar3 = eVarMo24111d.f21752c;
            eVarMo24111d.f21752c = eVar2;
            eVar2 = eVarMo24111d;
            eVarMo24111d = eVar3;
        }
        return eVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m24101g(AbstractC5479b abstractC5479b) {
        e eVar = null;
        while (true) {
            abstractC5479b.m24106l();
            abstractC5479b.afterDone();
            e eVarM24100f = abstractC5479b.m24100f(eVar);
            while (eVarM24100f != null) {
                eVar = eVarM24100f.f21752c;
                Runnable runnable = eVarM24100f.f21750a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    abstractC5479b = gVar.f21758a;
                    if (abstractC5479b.value == gVar) {
                        if (ATOMIC_HELPER.mo24109b(abstractC5479b, gVar, m24104j(gVar.f21759b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarM24100f.f21751b;
                    Objects.requireNonNull(executor);
                    m24102h(runnable2, executor);
                }
                eVarM24100f = eVar;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m24102h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Logger logger = log;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            logger.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: i */
    private Object m24103i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw m24099e("Task was cancelled.", ((c) obj).f21746b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f21748a);
        }
        return obj == NULL ? AbstractC5471H.m24071b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static Object m24104j(ListenableFuture listenableFuture) {
        Throwable thM40029a;
        if (listenableFuture instanceof i) {
            Object cVar = ((AbstractC5479b) listenableFuture).value;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f21745a) {
                    cVar = cVar2.f21746b != null ? new c(false, cVar2.f21746b) : c.f21744d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((listenableFuture instanceof AbstractC9392a) && (thM40029a = AbstractC9393b.m40029a((AbstractC9392a) listenableFuture)) != null) {
            return new d(thM40029a);
        }
        boolean zIsCancelled = listenableFuture.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            c cVar3 = c.f21744d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objM24105k = m24105k(listenableFuture);
            if (!zIsCancelled) {
                return objM24105k == null ? NULL : objM24105k;
            }
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 84);
            sb2.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb2.append(strValueOf);
            return new c(false, new IllegalArgumentException(sb2.toString()));
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            String strValueOf2 = String.valueOf(listenableFuture);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 77);
            sb3.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb3.append(strValueOf2);
            return new d(new IllegalArgumentException(sb3.toString(), e10));
        } catch (ExecutionException e11) {
            if (!zIsCancelled) {
                return new d(e11.getCause());
            }
            String strValueOf3 = String.valueOf(listenableFuture);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 84);
            sb4.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb4.append(strValueOf3);
            return new c(false, new IllegalArgumentException(sb4.toString(), e11));
        } catch (Throwable th) {
            return new d(th);
        }
    }

    /* JADX INFO: renamed from: k */
    private static Object m24105k(Future future) {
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

    /* JADX INFO: renamed from: l */
    private void m24106l() {
        for (l lVarMo24112e = ATOMIC_HELPER.mo24112e(this, l.f21766c); lVarMo24112e != null; lVarMo24112e = lVarMo24112e.f21768b) {
            lVarMo24112e.m24117b();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m24107m(l lVar) {
        lVar.f21767a = null;
        while (true) {
            l lVar2 = this.waiters;
            if (lVar2 == l.f21766c) {
                return;
            }
            l lVar3 = null;
            while (lVar2 != null) {
                l lVar4 = lVar2.f21768b;
                if (lVar2.f21767a != null) {
                    lVar3 = lVar2;
                } else if (lVar3 != null) {
                    lVar3.f21768b = lVar4;
                    if (lVar3.f21767a == null) {
                    }
                } else if (!ATOMIC_HELPER.mo24110c(this, lVar2, lVar4)) {
                }
                lVar2 = lVar4;
            }
            return;
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        e eVar;
        AbstractC8985n.m38505k(runnable, "Runnable was null.");
        AbstractC8985n.m38505k(executor, "Executor was null.");
        if (!isDone() && (eVar = this.listeners) != e.f21749d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f21752c = eVar;
                if (ATOMIC_HELPER.mo24108a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.listeners;
                }
            } while (eVar != e.f21749d);
        }
        m24102h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f21743c : c.f21744d;
            Objects.requireNonNull(cVar);
        }
        boolean z11 = false;
        while (true) {
            if (ATOMIC_HELPER.mo24109b(this, obj, cVar)) {
                if (z10) {
                    this.interruptTask();
                }
                m24101g(this);
                if (obj instanceof g) {
                    ListenableFuture listenableFuture = ((g) obj).f21759b;
                    if (listenableFuture instanceof i) {
                        this = (AbstractC5479b) listenableFuture;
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
    public Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof g))) {
            return m24103i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= SPIN_THRESHOLD_NANOS) {
            l lVar = this.waiters;
            if (lVar != l.f21766c) {
                l lVar2 = new l();
                while (true) {
                    lVar2.m24116a(lVar);
                    if (ATOMIC_HELPER.mo24110c(this, lVar, lVar2)) {
                        do {
                            AbstractC5472I.m24072a(this, nanos);
                            if (Thread.interrupted()) {
                                m24107m(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return m24103i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= SPIN_THRESHOLD_NANOS);
                        m24107m(lVar2);
                        break;
                    }
                    lVar = this.waiters;
                    if (lVar == l.f21766c) {
                    }
                }
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return m24103i(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.value;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return m24103i(obj4);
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
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
        sb2.append("Waited ");
        sb2.append(j10);
        sb2.append(" ");
        sb2.append(lowerCase2);
        String string3 = sb2.toString();
        if (nanos + SPIN_THRESHOLD_NANOS < 0) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > SPIN_THRESHOLD_NANOS;
            if (jConvert > 0) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 21 + String.valueOf(lowerCase).length());
                sb3.append(strValueOf);
                sb3.append(jConvert);
                sb3.append(" ");
                sb3.append(lowerCase);
                String string4 = sb3.toString();
                if (z10) {
                    string4 = String.valueOf(string4).concat(",");
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z10) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb4 = new StringBuilder(strValueOf2.length() + 33);
                sb4.append(strValueOf2);
                sb4.append(nanos2);
                sb4.append(" nanoseconds ");
                strConcat = sb4.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        StringBuilder sb5 = new StringBuilder(String.valueOf(string3).length() + 5 + String.valueOf(string).length());
        sb5.append(string3);
        sb5.append(" for ");
        sb5.append(string);
        throw new TimeoutException(sb5.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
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
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    protected boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.mo24109b(this, null, obj)) {
            return false;
        }
        m24101g(this);
        return true;
    }

    protected boolean setException(Throwable th) {
        if (!ATOMIC_HELPER.mo24109b(this, null, new d((Throwable) AbstractC8985n.m38504j(th)))) {
            return false;
        }
        m24101g(this);
        return true;
    }

    protected boolean setFuture(ListenableFuture listenableFuture) {
        d dVar;
        AbstractC8985n.m38504j(listenableFuture);
        Object obj = this.value;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!ATOMIC_HELPER.mo24109b(this, null, m24104j(listenableFuture))) {
                    return false;
                }
                m24101g(this);
                return true;
            }
            g gVar = new g(this, listenableFuture);
            if (ATOMIC_HELPER.mo24109b(this, null, gVar)) {
                try {
                    listenableFuture.addListener(gVar, EnumC5492o.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f21747b;
                    }
                    ATOMIC_HELPER.mo24109b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof c) {
            listenableFuture.cancel(((c) obj).f21745a);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m24095a(sb2);
        } else {
            m24096b(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // p620y5.AbstractC9392a
    protected final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof d) {
            return ((d) obj).f21748a;
        }
        return null;
    }

    protected final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof c) && ((c) obj).f21745a;
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e {

        /* JADX INFO: renamed from: d */
        static final e f21749d = new e();

        /* JADX INFO: renamed from: a */
        final Runnable f21750a;

        /* JADX INFO: renamed from: b */
        final Executor f21751b;

        /* JADX INFO: renamed from: c */
        e f21752c;

        e(Runnable runnable, Executor executor) {
            this.f21750a = runnable;
            this.f21751b = executor;
        }

        e() {
            this.f21750a = null;
            this.f21751b = null;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return m24103i(obj2);
            }
            l lVar = this.waiters;
            if (lVar != l.f21766c) {
                l lVar2 = new l();
                do {
                    lVar2.m24116a(lVar);
                    if (ATOMIC_HELPER.mo24110c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                m24107m(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return m24103i(obj);
                    }
                    lVar = this.waiters;
                } while (lVar != l.f21766c);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return m24103i(obj3);
        }
        throw new InterruptedException();
    }

    protected void afterDone() {
    }

    protected void interruptTask() {
    }
}
