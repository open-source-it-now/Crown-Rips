package p521q5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: q5.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ServiceConnectionC8737s implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C8738t f32715a;

    /* synthetic */ ServiceConnectionC8737s(C8738t c8738t, AbstractC8736r abstractC8736r) {
        this.f32715a = c8738t;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f32715a.f32718b.m37430d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        C8738t c8738t = this.f32715a;
        c8738t.m37449c().post(new C8734p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f32715a.f32718b.m37430d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        C8738t c8738t = this.f32715a;
        c8738t.m37449c().post(new C8735q(this));
    }
}
