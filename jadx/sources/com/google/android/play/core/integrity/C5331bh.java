package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.C5406f;
import com.google.android.play.integrity.internal.InterfaceC5383L;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bh */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5331bh extends AbstractC5336bm {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Bundle f21516a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Activity f21517b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f21518c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ int f21519d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C5337bn f21520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5331bh(C5337bn c5337bn, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i10) {
        super(c5337bn, taskCompletionSource);
        this.f21516a = bundle;
        this.f21517b = activity;
        this.f21518c = taskCompletionSource2;
        this.f21519d = i10;
        this.f21520e = c5337bn;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    protected final void mo23763b() {
        if (C5337bn.m23798l(this.f21520e)) {
            super.mo23762a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            C5337bn c5337bn = this.f21520e;
            C5406f c5406f = c5337bn.f21530a;
            ((InterfaceC5383L) c5406f.m23862e()).mo23826a(this.f21516a, c5337bn.f21534e.m23775a(this.f21517b, this.f21518c, c5406f));
        } catch (RemoteException e10) {
            this.f21520e.f21531b.m23836c(e10, "requestAndShowDialog(%s)", Integer.valueOf(this.f21519d));
            this.f21518c.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}
