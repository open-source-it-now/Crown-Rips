package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.android.play.integrity.internal.AbstractBinderC5391U;
import com.google.android.play.integrity.internal.C5393W;
import com.google.android.play.integrity.internal.C5406f;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.as */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class BinderC5315as extends AbstractBinderC5391U {

    /* JADX INFO: renamed from: a */
    final TaskCompletionSource f21486a;

    /* JADX INFO: renamed from: b */
    final C5406f f21487b;

    /* JADX INFO: renamed from: c */
    private final C5393W f21488c = new C5393W("RequestDialogCallbackImpl");

    /* JADX INFO: renamed from: d */
    private final String f21489d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5354k f21490e;

    /* JADX INFO: renamed from: f */
    private final Activity f21491f;

    BinderC5315as(Context context, InterfaceC5354k interfaceC5354k, Activity activity, TaskCompletionSource taskCompletionSource, C5406f c5406f) {
        this.f21489d = context.getPackageName();
        this.f21490e = interfaceC5354k;
        this.f21486a = taskCompletionSource;
        this.f21491f = activity;
        this.f21487b = c5406f;
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5392V
    /* JADX INFO: renamed from: b */
    public final void mo23774b(Bundle bundle) {
        this.f21487b.m23865v(this.f21486a);
        this.f21488c.m23837d("onRequestDialog(%s)", this.f21489d);
        ApiException apiExceptionMo23804a = this.f21490e.mo23804a(bundle);
        if (apiExceptionMo23804a != null) {
            this.f21486a.trySetException(apiExceptionMo23804a);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            this.f21488c.m23835b("onRequestDialog(%s): got null dialog intent", this.f21489d);
            this.f21486a.trySetResult(0);
            return;
        }
        Intent intent = new Intent(this.f21491f, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new ResultReceiverC5314ar(this, this.f21487b.m23861c()));
        this.f21488c.m23834a("Starting dialog intent...", new Object[0]);
        this.f21491f.startActivityForResult(intent, 0);
    }
}
