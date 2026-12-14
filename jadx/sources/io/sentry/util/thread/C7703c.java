package io.sentry.util.thread;

/* JADX INFO: renamed from: io.sentry.util.thread.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7703c implements InterfaceC7701a {

    /* JADX INFO: renamed from: a */
    private static final long f29849a = Thread.currentThread().getId();

    /* JADX INFO: renamed from: b */
    private static final C7703c f29850b = new C7703c();

    private C7703c() {
    }

    /* JADX INFO: renamed from: d */
    public static C7703c m33431d() {
        return f29850b;
    }

    @Override // io.sentry.util.thread.InterfaceC7701a
    /* JADX INFO: renamed from: a */
    public String mo31309a() {
        return Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.InterfaceC7701a
    /* JADX INFO: renamed from: b */
    public long mo31310b() {
        return Thread.currentThread().getId();
    }

    @Override // io.sentry.util.thread.InterfaceC7701a
    /* JADX INFO: renamed from: c */
    public boolean mo31311c() {
        return m33433f(Thread.currentThread());
    }

    /* JADX INFO: renamed from: e */
    public boolean m33432e(long j10) {
        return f29849a == j10;
    }

    /* JADX INFO: renamed from: f */
    public boolean m33433f(Thread thread) {
        return m33432e(thread.getId());
    }
}
