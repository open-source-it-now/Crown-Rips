package p445k5;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import p459l5.AbstractBinderC8177l;
import p459l5.C8181p;

/* JADX INFO: renamed from: k5.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractBinderC7891s extends AbstractBinderC8177l {

    /* JADX INFO: renamed from: a */
    final C8181p f30439a;

    /* JADX INFO: renamed from: b */
    final TaskCompletionSource f30440b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C7893u f30441c;

    AbstractBinderC7891s(C7893u c7893u, C8181p c8181p, TaskCompletionSource taskCompletionSource) {
        this.f30441c = c7893u;
        this.f30439a = c8181p;
        this.f30440b = taskCompletionSource;
    }

    @Override // p459l5.InterfaceC8178m
    /* JADX INFO: renamed from: l */
    public void mo34090l(Bundle bundle) {
        this.f30441c.f30446a.m35194u(this.f30440b);
        this.f30439a.m35212c("onRequestInfo", new Object[0]);
    }

    @Override // p459l5.InterfaceC8178m
    public void zzb(Bundle bundle) {
        this.f30441c.f30446a.m35194u(this.f30440b);
        this.f30439a.m35212c("onCompleteUpdate", new Object[0]);
    }
}
