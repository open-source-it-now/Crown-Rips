package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5399b extends AbstractRunnableC5394X {

    /* JADX INFO: renamed from: i */
    final /* synthetic */ IBinder f21592i;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ServiceConnectionC5405e f21593n;

    C5399b(ServiceConnectionC5405e serviceConnectionC5405e, IBinder iBinder) {
        this.f21592i = iBinder;
        this.f21593n = serviceConnectionC5405e;
    }

    @Override // com.google.android.play.integrity.internal.AbstractRunnableC5394X
    /* JADX INFO: renamed from: b */
    public final void mo23763b() {
        this.f21593n.f21596a.f21611n = (IInterface) this.f21593n.f21596a.f21606i.mo23761a(this.f21592i);
        C5406f.m23857r(this.f21593n.f21596a);
        this.f21593n.f21596a.f21604g = false;
        Iterator it = this.f21593n.f21596a.f21601d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f21593n.f21596a.f21601d.clear();
    }
}
