package com.google.android.play.core.integrity;

import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractRunnableC5394X;
import com.google.android.play.integrity.internal.C5407g;
import com.google.android.play.integrity.internal.InterfaceC5388Q;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.af */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5302af extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ byte[] f21453a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Long f21454b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Parcelable f21455c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ TaskCompletionSource f21456d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ IntegrityTokenRequest f21457e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ C5306aj f21458f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5302af(C5306aj c5306aj, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l10, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f21453a = bArr;
        this.f21454b = l10;
        this.f21455c = parcelable;
        this.f21456d = taskCompletionSource2;
        this.f21457e = integrityTokenRequest;
        this.f21458f = c5306aj;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: a */
    public final void mo23762a(Exception exc) {
        if (exc instanceof C5407g) {
            super.mo23762a(new IntegrityServiceException(-9, exc));
        } else {
            super.mo23762a(exc);
        }
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    protected final void mo23763b() {
        try {
            ((InterfaceC5388Q) this.f21458f.f21468a.m23862e()).mo23831b(C5306aj.m23766a(this.f21458f, this.f21453a, this.f21454b, this.f21455c), new BinderC5305ai(this.f21458f, this.f21456d));
        } catch (RemoteException e10) {
            this.f21458f.f21469b.m23836c(e10, "requestIntegrityToken(%s)", this.f21457e);
            this.f21456d.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}
