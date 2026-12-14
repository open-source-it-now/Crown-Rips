package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5499v extends AbstractFutureC5498u implements ListenableFuture {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends AbstractC5499v {

        /* JADX INFO: renamed from: a */
        private final ListenableFuture f21820a;

        protected a(ListenableFuture listenableFuture) {
            this.f21820a = (ListenableFuture) AbstractC8985n.m38504j(listenableFuture);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.AbstractFutureC5498u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final ListenableFuture mo24172b() {
            return this.f21820a;
        }
    }

    protected AbstractC5499v() {
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        mo23907a().addListener(runnable, executor);
    }

    /* JADX INFO: renamed from: c */
    protected abstract ListenableFuture mo23907a();
}
