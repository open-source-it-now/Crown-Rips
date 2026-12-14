package io.sentry;

import io.sentry.cache.C7366f;
import io.sentry.cache.InterfaceC7367g;

/* JADX INFO: renamed from: io.sentry.G0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class RunnableC6946G0 implements Runnable {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f27595a;

    RunnableC6946G0(C7725w3 c7725w3) {
        this.f27595a = c7725w3;
    }

    @Override // java.lang.Runnable
    public void run() {
        String cacheDirPath = this.f27595a.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f27595a.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, not moving the previous session.", new Object[0]);
            return;
        }
        if (!this.f27595a.isEnableAutoSessionTracking()) {
            this.f27595a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Session tracking is disabled, bailing from previous session mover.", new Object[0]);
            return;
        }
        InterfaceC7367g envelopeDiskCache = this.f27595a.getEnvelopeDiskCache();
        if (envelopeDiskCache instanceof C7366f) {
            C7366f c7366f = (C7366f) envelopeDiskCache;
            c7366f.m31942C(C7366f.m31940y(cacheDirPath), C7366f.m31930A(cacheDirPath));
            c7366f.m31945x();
        }
    }
}
