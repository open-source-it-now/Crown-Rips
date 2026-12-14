package p459l5;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: renamed from: l5.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8188w extends AbstractRunnableC8182q {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ IBinder f31102b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ServiceConnectionC8191z f31103c;

    C8188w(ServiceConnectionC8191z serviceConnectionC8191z, IBinder iBinder) {
        this.f31103c = serviceConnectionC8191z;
        this.f31102b = iBinder;
    }

    @Override // p459l5.AbstractRunnableC8182q
    /* JADX INFO: renamed from: a */
    public final void mo34089a() {
        this.f31103c.f31105a.f31075m = AbstractBinderC8175j.m35207z(this.f31102b);
        C8163A.m35186q(this.f31103c.f31105a);
        this.f31103c.f31105a.f31069g = false;
        Iterator it = this.f31103c.f31105a.f31066d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f31103c.f31105a.f31066d.clear();
    }
}
