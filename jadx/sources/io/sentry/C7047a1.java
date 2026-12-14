package io.sentry;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.sentry.a1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7047a1 implements InterfaceC7405d0 {

    /* JADX INFO: renamed from: a */
    private static final C7047a1 f27814a = new C7047a1();

    private C7047a1() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m30832d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m30833e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC7405d0 m30834f() {
        return f27814a;
    }

    @Override // io.sentry.InterfaceC7405d0
    /* JADX INFO: renamed from: c */
    public Future mo30826c(Runnable runnable, long j10) {
        return new FutureTask(new Callable() { // from class: io.sentry.Y0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7047a1.m30833e();
            }
        });
    }

    @Override // io.sentry.InterfaceC7405d0
    public boolean isClosed() {
        return false;
    }

    @Override // io.sentry.InterfaceC7405d0
    public Future submit(Runnable runnable) {
        return new FutureTask(new Callable() { // from class: io.sentry.Z0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7047a1.m30832d();
            }
        });
    }

    @Override // io.sentry.InterfaceC7405d0
    /* JADX INFO: renamed from: a */
    public void mo30824a(long j10) {
    }

    @Override // io.sentry.InterfaceC7405d0
    /* JADX INFO: renamed from: b */
    public void mo30825b() {
    }
}
