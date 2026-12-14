package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.C5393W;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bl */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class BinderC5335bl extends BinderC5332bi {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C5337bn f21527c;

    /* JADX INFO: renamed from: d */
    private final C5393W f21528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BinderC5335bl(C5337bn c5337bn, TaskCompletionSource taskCompletionSource) {
        super(c5337bn, taskCompletionSource);
        this.f21527c = c5337bn;
        this.f21528d = new C5393W("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.BinderC5332bi, com.google.android.play.integrity.internal.InterfaceC5385N
    /* JADX INFO: renamed from: e */
    public final void mo23788e(Bundle bundle) {
        super.mo23788e(bundle);
        this.f21528d.m23837d("onWarmUpExpressIntegrityToken", new Object[0]);
        ApiException apiExceptionMo23804a = this.f21527c.f21535f.mo23804a(bundle);
        if (apiExceptionMo23804a != null) {
            this.f21521a.trySetException(apiExceptionMo23804a);
        } else {
            this.f21521a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
