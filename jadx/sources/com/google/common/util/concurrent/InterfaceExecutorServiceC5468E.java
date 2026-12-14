package com.google.common.util.concurrent;

import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.google.common.util.concurrent.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceExecutorServiceC5468E extends ExecutorService, AutoCloseable {
    @Override // java.util.concurrent.ExecutorService
    ListenableFuture submit(Runnable runnable);
}
