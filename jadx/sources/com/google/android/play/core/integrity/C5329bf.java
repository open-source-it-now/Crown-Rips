package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.InterfaceC5383L;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bf */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5329bf extends AbstractC5336bm {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ long f21508a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskCompletionSource f21509b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C5337bn f21510c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5329bf(C5337bn c5337bn, TaskCompletionSource taskCompletionSource, int i10, long j10, TaskCompletionSource taskCompletionSource2) {
        super(c5337bn, taskCompletionSource);
        this.f21508a = j10;
        this.f21509b = taskCompletionSource2;
        this.f21510c = c5337bn;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    protected final void mo23763b() {
        if (C5337bn.m23798l(this.f21510c)) {
            super.mo23762a(new StandardIntegrityException(-2, null));
            return;
        }
        if (C5337bn.m23797k(this.f21510c, 0)) {
            super.mo23762a(new StandardIntegrityException(-14, null));
            return;
        }
        try {
            C5337bn c5337bn = this.f21510c;
            ((InterfaceC5383L) c5337bn.f21530a.m23862e()).mo23827k(C5337bn.m23791b(c5337bn, this.f21508a, 0), new BinderC5335bl(this.f21510c, this.f21509b));
        } catch (RemoteException e10) {
            this.f21510c.f21531b.m23836c(e10, "warmUpIntegrityToken(%s)", Long.valueOf(this.f21508a));
            this.f21509b.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}
