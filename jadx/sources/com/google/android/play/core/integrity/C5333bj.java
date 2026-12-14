package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bj */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5333bj extends AbstractC5370y {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BinderC5334bk f21523a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5333bj(BinderC5334bk binderC5334bk, String str, long j10) {
        super(str, j10);
        this.f21523a = binderC5334bk;
    }

    @Override // com.google.android.play.core.integrity.AbstractC5370y
    /* JADX INFO: renamed from: b */
    final Task mo23764b(Activity activity, Bundle bundle) {
        bundle.putLong("cloud.prj", this.f21523a.f21526e);
        return this.f21523a.f21524c.m23799c(activity, bundle);
    }
}
