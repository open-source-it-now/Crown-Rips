package p509p5;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p521q5.AbstractRunnableC8728j;

/* JADX INFO: renamed from: p5.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8605j extends AbstractRunnableC8728j {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskCompletionSource f32444b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C8608m f32445c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C8605j(C8608m c8608m, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f32445c = c8608m;
        this.f32444b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, q5.f] */
    @Override // p521q5.AbstractRunnableC8728j
    /* JADX INFO: renamed from: a */
    protected final void mo37144a() {
        try {
            ?? M37450e = this.f32445c.f32451a.m37450e();
            String str = this.f32445c.f32452b;
            Bundle bundleM37148a = AbstractC8609n.m37148a();
            C8608m c8608m = this.f32445c;
            M37450e.mo37424d(str, bundleM37148a, new BinderC8607l(c8608m, this.f32444b, c8608m.f32452b));
        } catch (RemoteException e10) {
            C8608m.f32450c.m37429c(e10, "error requesting in-app review for %s", this.f32445c.f32452b);
            this.f32444b.trySetException(new RuntimeException(e10));
        }
    }
}
