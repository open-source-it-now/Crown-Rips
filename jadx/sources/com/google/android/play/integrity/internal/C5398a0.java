package com.google.android.play.integrity.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5398a0 extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: i */
    final /* synthetic */ TaskCompletionSource f21589i;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractRunnableC5394X f21590n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C5406f f21591o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5398a0(C5406f c5406f, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, AbstractRunnableC5394X abstractRunnableC5394X) {
        super(taskCompletionSource);
        this.f21589i = taskCompletionSource2;
        this.f21590n = abstractRunnableC5394X;
        this.f21591o = c5406f;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    public final void mo23763b() {
        synchronized (this.f21591o.f21603f) {
            try {
                C5406f.m23854o(this.f21591o, this.f21589i);
                if (this.f21591o.f21609l.getAndIncrement() > 0) {
                    this.f21591o.f21599b.m23837d("Already connected to the service.", new Object[0]);
                }
                C5406f.m23856q(this.f21591o, this.f21590n);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
