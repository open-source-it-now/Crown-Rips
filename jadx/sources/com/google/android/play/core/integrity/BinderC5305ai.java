package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractBinderC5389S;
import com.google.android.play.integrity.internal.C5393W;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ai */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class BinderC5305ai extends AbstractBinderC5389S {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5306aj f21465a;

    /* JADX INFO: renamed from: b */
    private final C5393W f21466b = new C5393W("OnRequestIntegrityTokenCallback");

    /* JADX INFO: renamed from: c */
    private final TaskCompletionSource f21467c;

    BinderC5305ai(C5306aj c5306aj, TaskCompletionSource taskCompletionSource) {
        this.f21465a = c5306aj;
        this.f21467c = taskCompletionSource;
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5390T
    /* JADX INFO: renamed from: b */
    public final void mo23765b(Bundle bundle) {
        this.f21465a.f21468a.m23865v(this.f21467c);
        this.f21466b.m23837d("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionMo23804a = this.f21465a.f21473f.mo23804a(bundle);
        if (apiExceptionMo23804a != null) {
            this.f21467c.trySetException(apiExceptionMo23804a);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f21467c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        C5304ah c5304ah = new C5304ah(this, this.f21465a.f21470c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.f21467c;
        C5296a c5296a = new C5296a();
        c5296a.mo23757b(string);
        c5296a.mo23756a(c5304ah);
        taskCompletionSource.trySetResult(c5296a.mo23758c());
    }
}
