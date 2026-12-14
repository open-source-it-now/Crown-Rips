package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class FragmentManager$6 implements InterfaceC3748i {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f14595a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AbstractC3745f f14596b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ AbstractC3714w f14597c;

    @Override // androidx.lifecycle.InterfaceC3748i
    /* JADX INFO: renamed from: a */
    public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
        if (aVar == AbstractC3745f.a.ON_START && ((Bundle) this.f14597c.f14788k.get(this.f14595a)) != null) {
            throw null;
        }
        if (aVar == AbstractC3745f.a.ON_DESTROY) {
            this.f14596b.mo16261d(this);
            this.f14597c.f14789l.remove(this.f14595a);
        }
    }
}
