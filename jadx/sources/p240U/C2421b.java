package p240U;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: U.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2421b {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f8311a;

    public C2421b(int i10) {
        this.f8311a = new AtomicInteger(i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m9376a() {
        return this.f8311a.decrementAndGet();
    }

    /* JADX INFO: renamed from: b */
    public final int m9377b() {
        return this.f8311a.get();
    }

    /* JADX INFO: renamed from: c */
    public final int m9378c() {
        return this.f8311a.getAndIncrement();
    }

    /* JADX INFO: renamed from: d */
    public final int m9379d() {
        return this.f8311a.incrementAndGet();
    }
}
