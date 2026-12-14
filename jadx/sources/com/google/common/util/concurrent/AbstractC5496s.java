package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p546s5.InterfaceC8976e;

/* JADX INFO: renamed from: com.google.common.util.concurrent.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5496s extends AbstractC5503z {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class a extends AbstractC5496s implements AbstractC5479b.i {
        a() {
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, com.google.common.util.concurrent.ListenableFuture
        public final void addListener(Runnable runnable, Executor executor) {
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
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b, java.util.concurrent.Future
        public final Object get(long j10, TimeUnit timeUnit) {
            return super.get(j10, timeUnit);
        }
    }

    AbstractC5496s() {
    }

    /* JADX INFO: renamed from: o */
    public static AbstractC5496s m24168o(ListenableFuture listenableFuture) {
        return listenableFuture instanceof AbstractC5496s ? (AbstractC5496s) listenableFuture : new C5497t(listenableFuture);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC5496s m24169n(Class cls, InterfaceC8976e interfaceC8976e, Executor executor) {
        return (AbstractC5496s) AbstractC5502y.m24175b(this, cls, interfaceC8976e, executor);
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC5496s m24170p(InterfaceC8976e interfaceC8976e, Executor executor) {
        return (AbstractC5496s) AbstractC5502y.m24185l(this, interfaceC8976e, executor);
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC5496s m24171q(InterfaceC5488k interfaceC5488k, Executor executor) {
        return (AbstractC5496s) AbstractC5502y.m24186m(this, interfaceC5488k, executor);
    }
}
