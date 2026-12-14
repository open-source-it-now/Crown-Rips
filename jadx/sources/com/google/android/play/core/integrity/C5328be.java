package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractC5410j;
import com.google.android.play.integrity.internal.AbstractRunnableC5394X;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.be */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5328be extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Context f21506a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5337bn f21507b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5328be(C5337bn c5337bn, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f21506a = context;
        this.f21507b = c5337bn;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    protected final void mo23763b() {
        this.f21507b.f21533d.trySetResult(Integer.valueOf(AbstractC5410j.m23868a(this.f21506a)));
    }
}
