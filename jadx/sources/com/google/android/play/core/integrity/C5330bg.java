package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.InterfaceC5383L;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bg */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5330bg extends AbstractC5336bm {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ StandardIntegrityManager.StandardIntegrityTokenRequest f21511a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ long f21512b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ long f21513c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ TaskCompletionSource f21514d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C5337bn f21515e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5330bg(C5337bn c5337bn, TaskCompletionSource taskCompletionSource, int i10, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j10, long j11, TaskCompletionSource taskCompletionSource2) {
        super(c5337bn, taskCompletionSource);
        this.f21511a = standardIntegrityTokenRequest;
        this.f21512b = j10;
        this.f21513c = j11;
        this.f21514d = taskCompletionSource2;
        this.f21515e = c5337bn;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    protected final void mo23763b() {
        if (C5337bn.m23798l(this.f21515e)) {
            super.mo23762a(new StandardIntegrityException(-2, null));
            return;
        }
        if (C5337bn.m23797k(this.f21515e, 0)) {
            super.mo23762a(new StandardIntegrityException(-14, null));
            return;
        }
        try {
            C5337bn c5337bn = this.f21515e;
            ((InterfaceC5383L) c5337bn.f21530a.m23862e()).mo23828o(C5337bn.m23790a(c5337bn, this.f21511a, this.f21512b, this.f21513c, 0), new BinderC5334bk(this.f21515e, this.f21514d, this.f21512b));
        } catch (RemoteException e10) {
            this.f21515e.f21531b.m23836c(e10, "requestExpressIntegrityToken(%s, %s, %s)", this.f21511a.requestHash(), this.f21511a.verdictOptOut(), Long.valueOf(this.f21512b));
            this.f21514d.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}
