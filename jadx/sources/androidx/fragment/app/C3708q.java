package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3708q {

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f14750a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private final AbstractC3714w f14751b;

    /* JADX INFO: renamed from: androidx.fragment.app.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        final AbstractC3714w.k f14752a;

        /* JADX INFO: renamed from: b */
        final boolean f14753b;

        a(AbstractC3714w.k kVar, boolean z10) {
            this.f14752a = kVar;
            this.f14753b = z10;
        }
    }

    C3708q(AbstractC3714w abstractC3714w) {
        this.f14751b = abstractC3714w;
    }

    /* JADX INFO: renamed from: a */
    void m15989a(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15989a(fragment, bundle, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16134a(this.f14751b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m15990b(Fragment fragment, boolean z10) {
        Context contextM15984f = this.f14751b.m16118v0().m15984f();
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15990b(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16135b(this.f14751b, fragment, contextM15984f);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m15991c(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15991c(fragment, bundle, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16136c(this.f14751b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m15992d(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15992d(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16137d(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m15993e(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15993e(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16138e(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    void m15994f(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15994f(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16139f(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m15995g(Fragment fragment, boolean z10) {
        Context contextM15984f = this.f14751b.m16118v0().m15984f();
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15995g(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16140g(this.f14751b, fragment, contextM15984f);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m15996h(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15996h(fragment, bundle, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16141h(this.f14751b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    void m15997i(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15997i(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16142i(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    void m15998j(Fragment fragment, Bundle bundle, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15998j(fragment, bundle, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16143j(this.f14751b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    void m15999k(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m15999k(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16144k(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m16000l(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m16000l(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.m16145l(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    void m16001m(Fragment fragment, View view, Bundle bundle, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m16001m(fragment, view, bundle, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.mo16146m(this.f14751b, fragment, view, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    void m16002n(Fragment fragment, boolean z10) {
        Fragment fragmentM16124y0 = this.f14751b.m16124y0();
        if (fragmentM16124y0 != null) {
            fragmentM16124y0.getParentFragmentManager().m16122x0().m16002n(fragment, true);
        }
        for (a aVar : this.f14750a) {
            if (!z10 || aVar.f14753b) {
                aVar.f14752a.mo16147n(this.f14751b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m16003o(AbstractC3714w.k kVar, boolean z10) {
        this.f14750a.add(new a(kVar, z10));
    }
}
