package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5497t extends AbstractC5496s {

    /* JADX INFO: renamed from: a */
    private final ListenableFuture f21819a;

    C5497t(ListenableFuture listenableFuture) {
        this.f21819a = (ListenableFuture) AbstractC8985n.m38504j(listenableFuture);
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b, com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.f21819a.addListener(runnable, executor);
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f21819a.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
    public Object get() {
        return this.f21819a.get();
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f21819a.isCancelled();
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
    public boolean isDone() {
        return this.f21819a.isDone();
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    public String toString() {
        return this.f21819a.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return this.f21819a.get(j10, timeUnit);
    }
}
