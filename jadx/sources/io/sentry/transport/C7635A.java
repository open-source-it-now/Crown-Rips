package io.sentry.transport;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* JADX INFO: renamed from: io.sentry.transport.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7635A {

    /* JADX INFO: renamed from: a */
    private final a f29767a;

    /* JADX INFO: renamed from: io.sentry.transport.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractQueuedSynchronizer {
        private static final long serialVersionUID = 5970133580157457018L;

        a(int i10) {
            setState(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m33259d() {
            releaseShared(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public int m33260e() {
            return getState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m33261f() {
            int state;
            do {
                state = getState();
            } while (!compareAndSetState(state, state + 1));
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public int tryAcquireShared(int i10) {
            return getState() == 0 ? 1 : -1;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean tryReleaseShared(int i10) {
            int state;
            int i11;
            do {
                state = getState();
                if (state == 0) {
                    return false;
                }
                i11 = state - 1;
            } while (!compareAndSetState(state, i11));
            return i11 == 0;
        }
    }

    public C7635A(int i10) {
        if (i10 >= 0) {
            this.f29767a = new a(i10);
            return;
        }
        throw new IllegalArgumentException("negative initial count '" + i10 + "' is not allowed");
    }

    /* JADX INFO: renamed from: a */
    public void m33252a() {
        this.f29767a.m33259d();
    }

    /* JADX INFO: renamed from: b */
    public int m33253b() {
        return this.f29767a.m33260e();
    }

    /* JADX INFO: renamed from: c */
    public void m33254c() {
        this.f29767a.m33261f();
    }

    /* JADX INFO: renamed from: d */
    public boolean m33255d(long j10, TimeUnit timeUnit) {
        return this.f29767a.tryAcquireSharedNanos(1, timeUnit.toNanos(j10));
    }

    public C7635A() {
        this(0);
    }
}
