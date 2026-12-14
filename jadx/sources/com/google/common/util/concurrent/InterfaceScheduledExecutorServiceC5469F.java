package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.common.util.concurrent.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceScheduledExecutorServiceC5469F extends ScheduledExecutorService, InterfaceExecutorServiceC5468E, AutoCloseable {
    @Override // java.util.concurrent.ScheduledExecutorService
    InterfaceScheduledFutureC5467D schedule(Runnable runnable, long j10, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    InterfaceScheduledFutureC5467D schedule(Callable callable, long j10, TimeUnit timeUnit);
}
