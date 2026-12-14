package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8030l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8547f extends C8539G {
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int STATE_CANCELED = 3;
    private static final int STATE_IDLE = 0;
    private static final int STATE_IN_QUEUE = 1;
    private static final int STATE_TIMED_OUT = 2;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static final Condition condition;
    private static C8547f idleSentinel;
    private static final ReentrantLock lock;
    public int index = -1;
    private int state;
    private long timeoutAt;
    private static final a Companion = new a(null);
    private static final C8566y queue = new C8566y();

    /* JADX INFO: renamed from: okio.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final void m36933g(C8547f c8547f, long j10, boolean z10) {
            if (m36936d() == null) {
                m36939h(new C8547f());
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                c8547f.timeoutAt = jNanoTime + Math.min(j10, c8547f.deadlineNanoTime() - jNanoTime);
            } else if (j10 != 0) {
                c8547f.timeoutAt = jNanoTime + j10;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                c8547f.timeoutAt = c8547f.deadlineNanoTime();
            }
            m36938f().m37072a(c8547f);
            if (c8547f.index == 1) {
                m36935c().signal();
            }
        }

        /* JADX INFO: renamed from: b */
        public final C8547f m36934b() throws InterruptedException {
            C8547f c8547fM37073b = m36938f().m37073b();
            if (c8547fM37073b == null) {
                long jNanoTime = System.nanoTime();
                m36935c().await(C8547f.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
                if (m36938f().m37073b() != null || System.nanoTime() - jNanoTime < C8547f.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return m36936d();
            }
            long jRemainingNanos$okio = c8547fM37073b.remainingNanos$okio(System.nanoTime());
            if (jRemainingNanos$okio > 0) {
                m36935c().await(jRemainingNanos$okio, TimeUnit.NANOSECONDS);
                return null;
            }
            m36938f().m37074e(c8547fM37073b);
            c8547fM37073b.state = 2;
            return c8547fM37073b;
        }

        /* JADX INFO: renamed from: c */
        public final Condition m36935c() {
            return C8547f.condition;
        }

        /* JADX INFO: renamed from: d */
        public final C8547f m36936d() {
            return C8547f.idleSentinel;
        }

        /* JADX INFO: renamed from: e */
        public final ReentrantLock m36937e() {
            return C8547f.lock;
        }

        /* JADX INFO: renamed from: f */
        public final C8566y m36938f() {
            return C8547f.queue;
        }

        /* JADX INFO: renamed from: h */
        public final void m36939h(C8547f c8547f) {
            C8547f.idleSentinel = c8547f;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: okio.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockM36937e = C8547f.Companion.m36937e();
                    reentrantLockM36937e.lock();
                    try {
                        C8547f c8547fM36934b = C8547f.Companion.m36934b();
                        if (c8547fM36934b == C8547f.Companion.m36936d()) {
                            C8547f.Companion.m36939h(null);
                            reentrantLockM36937e.unlock();
                            return;
                        } else {
                            Unit unit = Unit.f30640a;
                            reentrantLockM36937e.unlock();
                            if (c8547fM36934b != null) {
                                c8547fM36934b.timedOut();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockM36937e.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: okio.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC8537E {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC8537E f32274b;

        c(InterfaceC8537E interfaceC8537E) {
            this.f32274b = interfaceC8537E;
        }

        @Override // okio.InterfaceC8537E
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C8547f timeout() {
            return C8547f.this;
        }

        @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C8547f c8547f = C8547f.this;
            InterfaceC8537E interfaceC8537E = this.f32274b;
            c8547f.enter();
            try {
                try {
                    interfaceC8537E.close();
                    Unit unit = Unit.f30640a;
                    if (c8547f.exit()) {
                        throw c8547f.access$newTimeoutException(null);
                    }
                } catch (IOException e10) {
                    if (!c8547f.exit()) {
                        throw e10;
                    }
                    throw c8547f.access$newTimeoutException(e10);
                }
            } catch (Throwable th) {
                c8547f.exit();
                throw th;
            }
        }

        @Override // okio.InterfaceC8537E, java.io.Flushable
        public void flush() throws IOException {
            C8547f c8547f = C8547f.this;
            InterfaceC8537E interfaceC8537E = this.f32274b;
            c8547f.enter();
            try {
                try {
                    interfaceC8537E.flush();
                    Unit unit = Unit.f30640a;
                    if (c8547f.exit()) {
                        throw c8547f.access$newTimeoutException(null);
                    }
                } catch (IOException e10) {
                    if (!c8547f.exit()) {
                        throw e10;
                    }
                    throw c8547f.access$newTimeoutException(e10);
                }
            } catch (Throwable th) {
                c8547f.exit();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f32274b + ')';
        }

        @Override // okio.InterfaceC8537E
        public void write(C8549h source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            AbstractC8546e.m36922b(source.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                C8534B c8534b = source.f32277a;
                Intrinsics.m34619d(c8534b);
                while (j11 < 65536) {
                    j11 += (long) (c8534b.f32253c - c8534b.f32252b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        c8534b = c8534b.f32256f;
                        Intrinsics.m34619d(c8534b);
                    }
                }
                C8547f c8547f = C8547f.this;
                InterfaceC8537E interfaceC8537E = this.f32274b;
                c8547f.enter();
                try {
                    try {
                        interfaceC8537E.write(source, j11);
                        Unit unit = Unit.f30640a;
                        if (c8547f.exit()) {
                            throw c8547f.access$newTimeoutException(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!c8547f.exit()) {
                            throw e10;
                        }
                        throw c8547f.access$newTimeoutException(e10);
                    }
                } catch (Throwable th) {
                    c8547f.exit();
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: okio.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements InterfaceC8538F {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC8538F f32276b;

        d(InterfaceC8538F interfaceC8538F) {
            this.f32276b = interfaceC8538F;
        }

        @Override // okio.InterfaceC8538F
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C8547f timeout() {
            return C8547f.this;
        }

        @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C8547f c8547f = C8547f.this;
            InterfaceC8538F interfaceC8538F = this.f32276b;
            c8547f.enter();
            try {
                try {
                    interfaceC8538F.close();
                    Unit unit = Unit.f30640a;
                    if (c8547f.exit()) {
                        throw c8547f.access$newTimeoutException(null);
                    }
                } catch (IOException e10) {
                    if (!c8547f.exit()) {
                        throw e10;
                    }
                    throw c8547f.access$newTimeoutException(e10);
                }
            } catch (Throwable th) {
                c8547f.exit();
                throw th;
            }
        }

        @Override // okio.InterfaceC8538F
        public long read(C8549h sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            C8547f c8547f = C8547f.this;
            InterfaceC8538F interfaceC8538F = this.f32276b;
            c8547f.enter();
            try {
                try {
                    long j11 = interfaceC8538F.read(sink, j10);
                    if (c8547f.exit()) {
                        throw c8547f.access$newTimeoutException(null);
                    }
                    return j11;
                } catch (IOException e10) {
                    if (c8547f.exit()) {
                        throw c8547f.access$newTimeoutException(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                c8547f.exit();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f32276b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        condition = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    @Override // okio.C8539G
    public void cancel() {
        super.cancel();
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            if (this.state == 1) {
                queue.m37074e(this);
                this.state = 3;
            }
            Unit unit = Unit.f30640a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void enter() {
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            ReentrantLock reentrantLock = lock;
            reentrantLock.lock();
            try {
                if (this.state != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.state = 1;
                Companion.m36933g(this, jTimeoutNanos, zHasDeadline);
                Unit unit = Unit.f30640a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean exit() {
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            int i10 = this.state;
            this.state = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            queue.m37074e(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final long remainingNanos$okio(long j10) {
        return this.timeoutAt - j10;
    }

    public final InterfaceC8537E sink(InterfaceC8537E sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new c(sink);
    }

    public final InterfaceC8538F source(InterfaceC8538F source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new d(source);
    }

    public final <T> T withTimeout(Function0<? extends T> block) throws IOException {
        Intrinsics.checkNotNullParameter(block, "block");
        enter();
        try {
            try {
                T t10 = (T) block.invoke();
                AbstractC8030l.m34672b(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                AbstractC8030l.m34671a(1);
                return t10;
            } catch (IOException e10) {
                if (exit()) {
                    throw access$newTimeoutException(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            AbstractC8030l.m34672b(1);
            exit();
            AbstractC8030l.m34671a(1);
            throw th;
        }
    }

    protected void timedOut() {
    }
}
