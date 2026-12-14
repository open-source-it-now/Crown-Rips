package com.google.android.play.integrity.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ServiceConnectionC5405e implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5406f f21596a;

    /* synthetic */ ServiceConnectionC5405e(C5406f c5406f, AbstractC5403d abstractC5403d) {
        this.f21596a = c5406f;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f21596a.f21599b.m23837d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f21596a.m23861c().post(new C5399b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f21596a.f21599b.m23837d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f21596a.m23861c().post(new C5401c(this));
    }
}
