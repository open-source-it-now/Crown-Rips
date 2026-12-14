package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC3724F;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.C3727I;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3717z extends AbstractC3724F {

    /* JADX INFO: renamed from: k */
    private static final C3725G.b f14828k = new a();

    /* JADX INFO: renamed from: g */
    private final boolean f14832g;

    /* JADX INFO: renamed from: d */
    private final HashMap f14829d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final HashMap f14830e = new HashMap();

    /* JADX INFO: renamed from: f */
    private final HashMap f14831f = new HashMap();

    /* JADX INFO: renamed from: h */
    private boolean f14833h = false;

    /* JADX INFO: renamed from: i */
    private boolean f14834i = false;

    /* JADX INFO: renamed from: j */
    private boolean f14835j = false;

    /* JADX INFO: renamed from: androidx.fragment.app.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C3725G.b {
        a() {
        }

        @Override // androidx.lifecycle.C3725G.b
        /* JADX INFO: renamed from: a */
        public AbstractC3724F mo16166a(Class cls) {
            return new C3717z(true);
        }
    }

    C3717z(boolean z10) {
        this.f14832g = z10;
    }

    /* JADX INFO: renamed from: i */
    private void m16152i(String str) {
        C3717z c3717z = (C3717z) this.f14830e.get(str);
        if (c3717z != null) {
            c3717z.mo16154d();
            this.f14830e.remove(str);
        }
        C3727I c3727i = (C3727I) this.f14831f.get(str);
        if (c3727i != null) {
            c3727i.m16200a();
            this.f14831f.remove(str);
        }
    }

    /* JADX INFO: renamed from: l */
    static C3717z m16153l(C3727I c3727i) {
        return (C3717z) new C3725G(c3727i, f14828k).m16189a(C3717z.class);
    }

    @Override // androidx.lifecycle.AbstractC3724F
    /* JADX INFO: renamed from: d */
    protected void mo16154d() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f14833h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3717z.class == obj.getClass()) {
            C3717z c3717z = (C3717z) obj;
            if (this.f14829d.equals(c3717z.f14829d) && this.f14830e.equals(c3717z.f14830e) && this.f14831f.equals(c3717z.f14831f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    void m16155f(Fragment fragment) {
        if (this.f14835j) {
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f14829d.containsKey(fragment.mWho)) {
                return;
            }
            this.f14829d.put(fragment.mWho, fragment);
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m16156g(Fragment fragment) {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m16152i(fragment.mWho);
    }

    /* JADX INFO: renamed from: h */
    void m16157h(String str) {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m16152i(str);
    }

    public int hashCode() {
        return (((this.f14829d.hashCode() * 31) + this.f14830e.hashCode()) * 31) + this.f14831f.hashCode();
    }

    /* JADX INFO: renamed from: j */
    Fragment m16158j(String str) {
        return (Fragment) this.f14829d.get(str);
    }

    /* JADX INFO: renamed from: k */
    C3717z m16159k(Fragment fragment) {
        C3717z c3717z = (C3717z) this.f14830e.get(fragment.mWho);
        if (c3717z != null) {
            return c3717z;
        }
        C3717z c3717z2 = new C3717z(this.f14832g);
        this.f14830e.put(fragment.mWho, c3717z2);
        return c3717z2;
    }

    /* JADX INFO: renamed from: m */
    Collection m16160m() {
        return new ArrayList(this.f14829d.values());
    }

    /* JADX INFO: renamed from: n */
    C3727I m16161n(Fragment fragment) {
        C3727I c3727i = (C3727I) this.f14831f.get(fragment.mWho);
        if (c3727i != null) {
            return c3727i;
        }
        C3727I c3727i2 = new C3727I();
        this.f14831f.put(fragment.mWho, c3727i2);
        return c3727i2;
    }

    /* JADX INFO: renamed from: o */
    boolean m16162o() {
        return this.f14833h;
    }

    /* JADX INFO: renamed from: p */
    void m16163p(Fragment fragment) {
        if (this.f14835j) {
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f14829d.remove(fragment.mWho) == null || !AbstractC3714w.m16005I0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: renamed from: q */
    void m16164q(boolean z10) {
        this.f14835j = z10;
    }

    /* JADX INFO: renamed from: r */
    boolean m16165r(Fragment fragment) {
        if (this.f14829d.containsKey(fragment.mWho)) {
            return this.f14832g ? this.f14833h : !this.f14834i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f14829d.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f14830e.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f14831f.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
