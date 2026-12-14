package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractRunnableC5394X;
import com.google.android.play.integrity.internal.InterfaceC5388Q;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ag */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5303ag extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Bundle f21459a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Activity f21460b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f21461c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ int f21462d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C5306aj f21463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5303ag(C5306aj c5306aj, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i10) {
        super(taskCompletionSource);
        this.f21459a = bundle;
        this.f21460b = activity;
        this.f21461c = taskCompletionSource2;
        this.f21462d = i10;
        this.f21463e = c5306aj;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    protected final void mo23763b() {
        try {
            InterfaceC5388Q interfaceC5388Q = (InterfaceC5388Q) this.f21463e.f21468a.m23862e();
            Bundle bundle = this.f21459a;
            C5306aj c5306aj = this.f21463e;
            interfaceC5388Q.mo23830a(bundle, c5306aj.f21472e.m23775a(this.f21460b, this.f21461c, c5306aj.f21468a));
        } catch (RemoteException e10) {
            this.f21463e.f21469b.m23836c(e10, "requestAndShowDialog(%s)", Integer.valueOf(this.f21462d));
            this.f21461c.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}
