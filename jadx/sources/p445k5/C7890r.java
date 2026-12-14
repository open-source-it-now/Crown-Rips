package p445k5;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p459l5.AbstractRunnableC8182q;

/* JADX INFO: renamed from: k5.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7890r extends AbstractRunnableC8182q {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f30436b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f30437c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C7893u f30438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C7890r(C7893u c7893u, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f30438d = c7893u;
        this.f30436b = str;
        this.f30437c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, l5.k] */
    @Override // p459l5.AbstractRunnableC8182q
    /* JADX INFO: renamed from: a */
    protected final void mo34089a() {
        try {
            ?? M35191e = this.f30438d.f30446a.m35191e();
            C7893u c7893u = this.f30438d;
            M35191e.mo35206s(c7893u.f30447b, C7893u.m34092b(c7893u, this.f30436b), new BinderC7892t(this.f30438d, this.f30437c, this.f30436b));
        } catch (RemoteException e10) {
            C7893u.f30444e.m35211b(e10, "requestUpdateInfo(%s)", this.f30436b);
            this.f30437c.trySetException(new RuntimeException(e10));
        }
    }
}
