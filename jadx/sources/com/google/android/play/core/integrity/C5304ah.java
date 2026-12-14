package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ah */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5304ah extends AbstractC5370y {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BinderC5305ai f21464a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5304ah(BinderC5305ai binderC5305ai, String str, long j10) {
        super(str, j10);
        this.f21464a = binderC5305ai;
    }

    @Override // com.google.android.play.core.integrity.AbstractC5370y
    /* JADX INFO: renamed from: b */
    final Task mo23764b(Activity activity, Bundle bundle) {
        return this.f21464a.f21465a.m23771b(activity, bundle);
    }
}
