package p073G0;

import android.os.Handler;
import android.os.Looper;
import androidx.work.InterfaceC3961u;
import p096I.AbstractC0902g;

/* JADX INFO: renamed from: G0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0761a implements InterfaceC3961u {

    /* JADX INFO: renamed from: a */
    private final Handler f2450a = AbstractC0902g.m3446a(Looper.getMainLooper());

    @Override // androidx.work.InterfaceC3961u
    /* JADX INFO: renamed from: a */
    public void mo2999a(long j10, Runnable runnable) {
        this.f2450a.postDelayed(runnable, j10);
    }

    @Override // androidx.work.InterfaceC3961u
    /* JADX INFO: renamed from: b */
    public void mo3000b(Runnable runnable) {
        this.f2450a.removeCallbacks(runnable);
    }
}
