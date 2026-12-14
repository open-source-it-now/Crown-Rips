package p521q5;

/* JADX INFO: renamed from: q5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8732n extends AbstractRunnableC8728j {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C8738t f32711b;

    C8732n(C8738t c8738t) {
        this.f32711b = c8738t;
    }

    @Override // p521q5.AbstractRunnableC8728j
    /* JADX INFO: renamed from: a */
    public final void mo37144a() {
        C8738t c8738t = this.f32711b;
        if (c8738t.f32729m != null) {
            c8738t.f32718b.m37430d("Unbind from service.", new Object[0]);
            C8738t c8738t2 = this.f32711b;
            c8738t2.f32717a.unbindService(c8738t2.f32728l);
            this.f32711b.f32723g = false;
            this.f32711b.f32729m = null;
            this.f32711b.f32728l = null;
        }
        this.f32711b.m37448t();
    }
}
