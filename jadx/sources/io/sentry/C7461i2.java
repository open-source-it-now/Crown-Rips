package io.sentry;

import io.sentry.util.AbstractC7708y;

/* JADX INFO: renamed from: io.sentry.i2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7461i2 implements InterfaceC7529p2 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7529p2 f29175a;

    public C7461i2() {
        if (m32274a()) {
            this.f29175a = new C7359c3();
        } else {
            this.f29175a = new C7530p3();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m32274a() {
        return AbstractC7708y.m33463c() && AbstractC7708y.m33462b();
    }

    @Override // io.sentry.InterfaceC7529p2
    public AbstractC7523o2 now() {
        return this.f29175a.now();
    }
}
