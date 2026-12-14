package io.sentry.android.core.internal.util;

import io.sentry.transport.InterfaceC7651o;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.android.core.internal.util.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7189n {

    /* JADX INFO: renamed from: a */
    private final long f28308a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7651o f28309b;

    /* JADX INFO: renamed from: d */
    private final int f28311d;

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f28310c = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    private final AtomicLong f28312e = new AtomicLong(0);

    public C7189n(InterfaceC7651o interfaceC7651o, long j10, int i10) {
        this.f28309b = interfaceC7651o;
        this.f28308a = j10;
        this.f28311d = i10 <= 0 ? 1 : i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m31320a() {
        long jMo31068a = this.f28309b.mo31068a();
        if (this.f28312e.get() == 0 || this.f28312e.get() + this.f28308a <= jMo31068a) {
            this.f28310c.set(0);
            this.f28312e.set(jMo31068a);
            return false;
        }
        if (this.f28310c.incrementAndGet() < this.f28311d) {
            return false;
        }
        this.f28310c.set(0);
        return true;
    }
}
