package p459l5;

/* JADX INFO: renamed from: l5.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8186u extends AbstractRunnableC8182q {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C8163A f31101b;

    C8186u(C8163A c8163a) {
        this.f31101b = c8163a;
    }

    @Override // p459l5.AbstractRunnableC8182q
    /* JADX INFO: renamed from: a */
    public final void mo34089a() {
        synchronized (this.f31101b.f31068f) {
            try {
                if (this.f31101b.f31073k.get() > 0 && this.f31101b.f31073k.decrementAndGet() > 0) {
                    this.f31101b.f31064b.m35212c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C8163A c8163a = this.f31101b;
                if (c8163a.f31075m != null) {
                    c8163a.f31064b.m35212c("Unbind from service.", new Object[0]);
                    C8163A c8163a2 = this.f31101b;
                    c8163a2.f31063a.unbindService(c8163a2.f31074l);
                    this.f31101b.f31069g = false;
                    this.f31101b.f31075m = null;
                    this.f31101b.f31074l = null;
                }
                this.f31101b.m35189w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
