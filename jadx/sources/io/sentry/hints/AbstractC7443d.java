package io.sentry.hints;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.hints.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7443d implements InterfaceC7445f, InterfaceC7448i {

    /* JADX INFO: renamed from: a */
    private final CountDownLatch f29171a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b */
    private final long f29172b;

    /* JADX INFO: renamed from: c */
    private final ILogger f29173c;

    public AbstractC7443d(long j10, ILogger iLogger) {
        this.f29172b = j10;
        this.f29173c = iLogger;
    }

    @Override // io.sentry.hints.InterfaceC7445f
    /* JADX INFO: renamed from: c */
    public void mo32271c() {
        this.f29171a.countDown();
    }

    @Override // io.sentry.hints.InterfaceC7448i
    /* JADX INFO: renamed from: e */
    public boolean mo31484e() {
        try {
            return this.f29171a.await(this.f29172b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f29173c.mo30529b(EnumC7422f3.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e10);
            return false;
        }
    }
}
