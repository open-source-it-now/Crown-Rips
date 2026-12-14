package p521q5;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: renamed from: q5.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8734p extends AbstractRunnableC8728j {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ IBinder f32712b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ServiceConnectionC8737s f32713c;

    C8734p(ServiceConnectionC8737s serviceConnectionC8737s, IBinder iBinder) {
        this.f32713c = serviceConnectionC8737s;
        this.f32712b = iBinder;
    }

    @Override // p521q5.AbstractRunnableC8728j
    /* JADX INFO: renamed from: a */
    public final void mo37144a() {
        this.f32713c.f32715a.f32729m = AbstractBinderC8723e.m37425z(this.f32712b);
        C8738t.m37445n(this.f32713c.f32715a);
        this.f32713c.f32715a.f32723g = false;
        Iterator it = this.f32713c.f32715a.f32720d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f32713c.f32715a.f32720d.clear();
    }
}
