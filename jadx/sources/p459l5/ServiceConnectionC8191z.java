package p459l5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: l5.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ServiceConnectionC8191z implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C8163A f31105a;

    /* synthetic */ ServiceConnectionC8191z(C8163A c8163a, AbstractC8190y abstractC8190y) {
        this.f31105a = c8163a;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f31105a.f31064b.m35212c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        C8163A c8163a = this.f31105a;
        c8163a.m35190c().post(new C8188w(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f31105a.f31064b.m35212c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        C8163A c8163a = this.f31105a;
        c8163a.m35190c().post(new C8189x(this));
    }
}
