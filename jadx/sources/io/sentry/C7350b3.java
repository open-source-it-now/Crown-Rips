package io.sentry;

import java.time.Instant;

/* JADX INFO: renamed from: io.sentry.b3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7350b3 extends AbstractC7523o2 {

    /* JADX INFO: renamed from: a */
    private final Instant f28950a;

    public C7350b3() {
        this(Instant.now());
    }

    @Override // io.sentry.AbstractC7523o2
    /* JADX INFO: renamed from: f */
    public long mo31898f() {
        return AbstractC7487l.m32417n(this.f28950a.getEpochSecond()) + ((long) this.f28950a.getNano());
    }

    public C7350b3(Instant instant) {
        this.f28950a = instant;
    }
}
