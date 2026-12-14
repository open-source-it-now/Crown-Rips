package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$5 implements InterfaceC3748i {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Handler f16009a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Runnable f16010b;

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
        if (aVar == AbstractC3745f.a.ON_DESTROY) {
            this.f16009a.removeCallbacks(this.f16010b);
            interfaceC3752m.getLifecycle().mo16261d(this);
        }
    }
}
