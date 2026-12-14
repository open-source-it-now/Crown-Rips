package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC5443f;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.common.util.concurrent.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractFutureC5498u extends AbstractC5443f implements Future {
    protected AbstractFutureC5498u() {
    }

    /* JADX INFO: renamed from: b */
    protected abstract Future mo24172b();

    public boolean cancel(boolean z10) {
        return mo24172b().cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return mo24172b().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return mo24172b().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo24172b().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return mo24172b().get(j10, timeUnit);
    }
}
