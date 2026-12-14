package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractRunnableC5394X;
import com.google.android.play.integrity.internal.C5407g;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bm */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5336bm extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: f */
    final /* synthetic */ C5337bn f21529f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractC5336bm(C5337bn c5337bn, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f21529f = c5337bn;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: a */
    public final void mo23762a(Exception exc) {
        if (!(exc instanceof C5407g)) {
            super.mo23762a(exc);
        } else if (C5337bn.m23798l(this.f21529f)) {
            super.mo23762a(new StandardIntegrityException(-2, exc));
        } else {
            super.mo23762a(new StandardIntegrityException(-9, exc));
        }
    }
}
