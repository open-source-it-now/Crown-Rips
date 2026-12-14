package p445k5;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import p459l5.C8181p;
import p482n5.C8333a;

/* JADX INFO: renamed from: k5.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class BinderC7892t extends AbstractBinderC7891s {

    /* JADX INFO: renamed from: d */
    private final String f30442d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C7893u f30443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BinderC7892t(C7893u c7893u, TaskCompletionSource taskCompletionSource, String str) {
        super(c7893u, new C8181p("OnRequestInstallCallback"), taskCompletionSource);
        this.f30443e = c7893u;
        this.f30442d = str;
    }

    @Override // p445k5.AbstractBinderC7891s, p459l5.InterfaceC8178m
    /* JADX INFO: renamed from: l */
    public final void mo34090l(Bundle bundle) {
        super.mo34090l(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.f30440b.trySetException(new C8333a(bundle.getInt("error.code", -2)));
        } else {
            this.f30440b.trySetResult(C7893u.m34093d(this.f30443e, bundle, this.f30442d));
        }
    }
}
