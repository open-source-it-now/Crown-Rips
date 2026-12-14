package io.sentry.util;

import io.sentry.InterfaceC7411e0;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: io.sentry.util.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7678a extends ReentrantLock {
    private static final long serialVersionUID = -3283069816958445549L;

    /* JADX INFO: renamed from: io.sentry.util.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements InterfaceC7411e0 {

        /* JADX INFO: renamed from: a */
        private final ReentrantLock f29834a;

        a(ReentrantLock reentrantLock) {
            this.f29834a = reentrantLock;
        }

        @Override // io.sentry.InterfaceC7411e0, java.lang.AutoCloseable
        public void close() {
            this.f29834a.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7411e0 m33360a() {
        lock();
        return new a(this);
    }
}
