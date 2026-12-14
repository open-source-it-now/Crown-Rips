package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractBinderC5384M;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bi */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class BinderC5332bi extends AbstractBinderC5384M {

    /* JADX INFO: renamed from: a */
    final TaskCompletionSource f21521a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5337bn f21522b;

    BinderC5332bi(C5337bn c5337bn, TaskCompletionSource taskCompletionSource) {
        this.f21522b = c5337bn;
        this.f21521a = taskCompletionSource;
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5385N
    /* JADX INFO: renamed from: b */
    public final void mo23785b(Bundle bundle) {
        this.f21522b.f21530a.m23865v(this.f21521a);
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5385N
    /* JADX INFO: renamed from: c */
    public void mo23786c(Bundle bundle) {
        this.f21522b.f21530a.m23865v(this.f21521a);
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5385N
    /* JADX INFO: renamed from: d */
    public final void mo23787d(Bundle bundle) {
        this.f21522b.f21530a.m23865v(this.f21521a);
    }

    @Override // com.google.android.play.integrity.internal.InterfaceC5385N
    /* JADX INFO: renamed from: e */
    public void mo23788e(Bundle bundle) {
        this.f21522b.f21530a.m23865v(this.f21521a);
    }
}
