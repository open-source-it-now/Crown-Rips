package p288Y;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Y.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2891b {

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f10371a;

    public C2891b(boolean z10) {
        this.f10371a = new AtomicBoolean(z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11310a() {
        return this.f10371a.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m11311b(boolean z10) {
        this.f10371a.set(z10);
    }
}
