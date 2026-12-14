package io.sentry;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: io.sentry.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7405d0 {
    /* JADX INFO: renamed from: a */
    void mo30824a(long j10);

    /* JADX INFO: renamed from: b */
    void mo30825b();

    /* JADX INFO: renamed from: c */
    Future mo30826c(Runnable runnable, long j10);

    boolean isClosed();

    Future submit(Runnable runnable);
}
