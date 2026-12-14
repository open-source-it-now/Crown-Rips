package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8556o extends C8539G {

    /* JADX INFO: renamed from: a */
    private C8539G f32296a;

    public C8556o(C8539G delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f32296a = delegate;
    }

    /* JADX INFO: renamed from: a */
    public final C8539G m37028a() {
        return this.f32296a;
    }

    @Override // okio.C8539G
    public void awaitSignal(Condition condition) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.f32296a.awaitSignal(condition);
    }

    /* JADX INFO: renamed from: b */
    public final C8556o m37029b(C8539G delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f32296a = delegate;
        return this;
    }

    @Override // okio.C8539G
    public C8539G clearDeadline() {
        return this.f32296a.clearDeadline();
    }

    @Override // okio.C8539G
    public C8539G clearTimeout() {
        return this.f32296a.clearTimeout();
    }

    @Override // okio.C8539G
    public long deadlineNanoTime() {
        return this.f32296a.deadlineNanoTime();
    }

    @Override // okio.C8539G
    public boolean hasDeadline() {
        return this.f32296a.hasDeadline();
    }

    @Override // okio.C8539G
    public void throwIfReached() throws InterruptedIOException {
        this.f32296a.throwIfReached();
    }

    @Override // okio.C8539G
    public C8539G timeout(long j10, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f32296a.timeout(j10, unit);
    }

    @Override // okio.C8539G
    public long timeoutNanos() {
        return this.f32296a.timeoutNanos();
    }

    @Override // okio.C8539G
    public void waitUntilNotified(Object monitor) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.f32296a.waitUntilNotified(monitor);
    }

    @Override // okio.C8539G
    public C8539G deadlineNanoTime(long j10) {
        return this.f32296a.deadlineNanoTime(j10);
    }
}
