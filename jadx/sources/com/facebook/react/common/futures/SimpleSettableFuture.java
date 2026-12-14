package com.facebook.react.common.futures;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class SimpleSettableFuture implements Future {

    /* JADX INFO: renamed from: a */
    private final CountDownLatch f18361a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b */
    private Object f18362b;

    /* JADX INFO: renamed from: c */
    private Exception f18363c;

    /* JADX INFO: renamed from: a */
    private final void m20144a() {
        if (this.f18361a.getCount() == 0) {
            throw new RuntimeException("Result has already been set!");
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m20145b() {
        try {
            return get();
        } catch (InterruptedException e10) {
            throw new RuntimeException(e10);
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20146c(Object obj) {
        m20144a();
        this.f18362b = obj;
        this.f18361a.countDown();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: d */
    public final void m20147d(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        m20144a();
        this.f18363c = exception;
        this.f18361a.countDown();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        this.f18361a.await();
        if (this.f18363c == null) {
            return this.f18362b;
        }
        throw new ExecutionException(this.f18363c);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f18361a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit unit) throws ExecutionException, TimeoutException {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (this.f18361a.await(j10, unit)) {
            if (this.f18363c == null) {
                return this.f18362b;
            }
            throw new ExecutionException(this.f18363c);
        }
        throw new TimeoutException("Timed out waiting for result");
    }
}
