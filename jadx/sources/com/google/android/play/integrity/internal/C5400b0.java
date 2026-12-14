package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.b0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5400b0 extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: i */
    final /* synthetic */ C5406f f21594i;

    C5400b0(C5406f c5406f) {
        this.f21594i = c5406f;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    public final void mo23763b() {
        synchronized (this.f21594i.f21603f) {
            try {
                if (this.f21594i.f21609l.get() > 0 && this.f21594i.f21609l.decrementAndGet() > 0) {
                    this.f21594i.f21599b.m23837d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C5406f c5406f = this.f21594i;
                if (c5406f.f21611n != null) {
                    c5406f.f21599b.m23837d("Unbind from service.", new Object[0]);
                    C5406f c5406f2 = this.f21594i;
                    c5406f2.f21598a.unbindService(c5406f2.f21610m);
                    this.f21594i.f21604g = false;
                    this.f21594i.f21611n = null;
                    this.f21594i.f21610m = null;
                }
                this.f21594i.m23860x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
