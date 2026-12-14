package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.C5393W;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bk */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class BinderC5334bk extends BinderC5332bi {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C5337bn f21524c;

    /* JADX INFO: renamed from: d */
    private final C5393W f21525d;

    /* JADX INFO: renamed from: e */
    private final long f21526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BinderC5334bk(C5337bn c5337bn, TaskCompletionSource taskCompletionSource, long j10) {
        super(c5337bn, taskCompletionSource);
        this.f21524c = c5337bn;
        this.f21525d = new C5393W("OnRequestIntegrityTokenCallback");
        this.f21526e = j10;
    }

    @Override // com.google.android.play.core.integrity.BinderC5332bi, com.google.android.play.integrity.internal.InterfaceC5385N
    /* JADX INFO: renamed from: c */
    public final void mo23786c(Bundle bundle) {
        super.mo23786c(bundle);
        this.f21525d.m23837d("onRequestExpressIntegrityToken", new Object[0]);
        ApiException apiExceptionMo23804a = this.f21524c.f21535f.mo23804a(bundle);
        if (apiExceptionMo23804a != null) {
            this.f21521a.trySetException(apiExceptionMo23804a);
            return;
        }
        C5333bj c5333bj = new C5333bj(this, this.f21524c.f21532c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.f21521a;
        C5323b c5323b = new C5323b();
        c5323b.mo23782b(bundle.getString("token"));
        c5323b.mo23781a(c5333bj);
        taskCompletionSource.trySetResult(c5323b.mo23783c());
    }
}
