package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p096I.C0899d;
import p156N.AbstractC1618W;
import p377f0.AbstractC6401b;

/* JADX INFO: renamed from: androidx.fragment.app.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3689K {

    /* JADX INFO: renamed from: a */
    private final ViewGroup f14627a;

    /* JADX INFO: renamed from: b */
    final ArrayList f14628b = new ArrayList();

    /* JADX INFO: renamed from: c */
    final ArrayList f14629c = new ArrayList();

    /* JADX INFO: renamed from: d */
    boolean f14630d = false;

    /* JADX INFO: renamed from: e */
    boolean f14631e = false;

    /* JADX INFO: renamed from: androidx.fragment.app.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f14632a;

        a(d dVar) {
            this.f14632a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC3689K.this.f14628b.contains(this.f14632a)) {
                this.f14632a.m15898e().m15907a(this.f14632a.m15899f().mView);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.K$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f14634a;

        b(d dVar) {
            this.f14634a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3689K.this.f14628b.remove(this.f14634a);
            AbstractC3689K.this.f14629c.remove(this.f14634a);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.K$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14636a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f14637b;

        static {
            int[] iArr = new int[e.b.values().length];
            f14637b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14637b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14637b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f14636a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14636a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14636a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14636a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.K$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends e {

        /* JADX INFO: renamed from: h */
        private final C3665C f14638h;

        d(e.c cVar, e.b bVar, C3665C c3665c, C0899d c0899d) {
            super(cVar, bVar, c3665c.m15769k(), c0899d);
            this.f14638h = c3665c;
        }

        @Override // androidx.fragment.app.AbstractC3689K.e
        /* JADX INFO: renamed from: c */
        public void mo15893c() {
            super.mo15893c();
            this.f14638h.m15770m();
        }

        @Override // androidx.fragment.app.AbstractC3689K.e
        /* JADX INFO: renamed from: l */
        void mo15894l() {
            if (m15900g() != e.b.ADDING) {
                if (m15900g() == e.b.REMOVING) {
                    Fragment fragmentM15769k = this.f14638h.m15769k();
                    View viewRequireView = fragmentM15769k.requireView();
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragmentM15769k);
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentM15769k2 = this.f14638h.m15769k();
            View viewFindFocus = fragmentM15769k2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentM15769k2.setFocusedView(viewFindFocus);
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentM15769k2);
                }
            }
            View viewRequireView2 = m15899f().requireView();
            if (viewRequireView2.getParent() == null) {
                this.f14638h.m15760b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentM15769k2.getPostOnViewCreatedAlpha());
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.K$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e {

        /* JADX INFO: renamed from: a */
        private c f14639a;

        /* JADX INFO: renamed from: b */
        private b f14640b;

        /* JADX INFO: renamed from: c */
        private final Fragment f14641c;

        /* JADX INFO: renamed from: d */
        private final List f14642d = new ArrayList();

        /* JADX INFO: renamed from: e */
        private final HashSet f14643e = new HashSet();

        /* JADX INFO: renamed from: f */
        private boolean f14644f = false;

        /* JADX INFO: renamed from: g */
        private boolean f14645g = false;

        /* JADX INFO: renamed from: androidx.fragment.app.K$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements C0899d.a {
            a() {
            }

            @Override // p096I.C0899d.a
            public void onCancel() {
                e.this.m15896b();
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.K$e$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: renamed from: androidx.fragment.app.K$e$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            /* JADX INFO: renamed from: b */
            static c m15905b(int i10) {
                if (i10 == 0) {
                    return VISIBLE;
                }
                if (i10 == 4) {
                    return INVISIBLE;
                }
                if (i10 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i10);
            }

            /* JADX INFO: renamed from: c */
            static c m15906c(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : m15905b(view.getVisibility());
            }

            /* JADX INFO: renamed from: a */
            void m15907a(View view) {
                int i10 = c.f14636a[ordinal()];
                if (i10 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (AbstractC3714w.m16005I0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i10 != 4) {
                    return;
                }
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        e(c cVar, b bVar, Fragment fragment, C0899d c0899d) {
            this.f14639a = cVar;
            this.f14640b = bVar;
            this.f14641c = fragment;
            c0899d.m3443c(new a());
        }

        /* JADX INFO: renamed from: a */
        final void m15895a(Runnable runnable) {
            this.f14642d.add(runnable);
        }

        /* JADX INFO: renamed from: b */
        final void m15896b() {
            if (m15901h()) {
                return;
            }
            this.f14644f = true;
            if (this.f14643e.isEmpty()) {
                mo15893c();
                return;
            }
            Iterator it = new ArrayList(this.f14643e).iterator();
            while (it.hasNext()) {
                ((C0899d) it.next()).m3441a();
            }
        }

        /* JADX INFO: renamed from: c */
        public void mo15893c() {
            if (this.f14645g) {
                return;
            }
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f14645g = true;
            Iterator it = this.f14642d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m15897d(C0899d c0899d) {
            if (this.f14643e.remove(c0899d) && this.f14643e.isEmpty()) {
                mo15893c();
            }
        }

        /* JADX INFO: renamed from: e */
        public c m15898e() {
            return this.f14639a;
        }

        /* JADX INFO: renamed from: f */
        public final Fragment m15899f() {
            return this.f14641c;
        }

        /* JADX INFO: renamed from: g */
        b m15900g() {
            return this.f14640b;
        }

        /* JADX INFO: renamed from: h */
        final boolean m15901h() {
            return this.f14644f;
        }

        /* JADX INFO: renamed from: i */
        final boolean m15902i() {
            return this.f14645g;
        }

        /* JADX INFO: renamed from: j */
        public final void m15903j(C0899d c0899d) {
            mo15894l();
            this.f14643e.add(c0899d);
        }

        /* JADX INFO: renamed from: k */
        final void m15904k(c cVar, b bVar) {
            int i10 = c.f14637b[bVar.ordinal()];
            if (i10 == 1) {
                if (this.f14639a == c.REMOVED) {
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f14641c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f14640b + " to ADDING.");
                    }
                    this.f14639a = c.VISIBLE;
                    this.f14640b = b.ADDING;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f14641c + " mFinalState = " + this.f14639a + " -> REMOVED. mLifecycleImpact  = " + this.f14640b + " to REMOVING.");
                }
                this.f14639a = c.REMOVED;
                this.f14640b = b.REMOVING;
                return;
            }
            if (i10 == 3 && this.f14639a != c.REMOVED) {
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f14641c + " mFinalState = " + this.f14639a + " -> " + cVar + ". ");
                }
                this.f14639a = cVar;
            }
        }

        /* JADX INFO: renamed from: l */
        abstract void mo15894l();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f14639a + "} {mLifecycleImpact = " + this.f14640b + "} {mFragment = " + this.f14641c + "}";
        }
    }

    AbstractC3689K(ViewGroup viewGroup) {
        this.f14627a = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    private void m15875a(e.c cVar, e.b bVar, C3665C c3665c) {
        synchronized (this.f14628b) {
            try {
                C0899d c0899d = new C0899d();
                e eVarM15876h = m15876h(c3665c.m15769k());
                if (eVarM15876h != null) {
                    eVarM15876h.m15904k(cVar, bVar);
                    return;
                }
                d dVar = new d(cVar, bVar, c3665c, c0899d);
                this.f14628b.add(dVar);
                dVar.m15895a(new a(dVar));
                dVar.m15895a(new b(dVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private e m15876h(Fragment fragment) {
        for (e eVar : this.f14628b) {
            if (eVar.m15899f().equals(fragment) && !eVar.m15901h()) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private e m15877i(Fragment fragment) {
        for (e eVar : this.f14629c) {
            if (eVar.m15899f().equals(fragment) && !eVar.m15901h()) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    static AbstractC3689K m15878n(ViewGroup viewGroup, AbstractC3714w abstractC3714w) {
        return m15879o(viewGroup, abstractC3714w.m16044A0());
    }

    /* JADX INFO: renamed from: o */
    static AbstractC3689K m15879o(ViewGroup viewGroup, InterfaceC3690L interfaceC3690L) {
        Object tag = viewGroup.getTag(AbstractC6401b.f24667b);
        if (tag instanceof AbstractC3689K) {
            return (AbstractC3689K) tag;
        }
        AbstractC3689K abstractC3689KMo15908a = interfaceC3690L.mo15908a(viewGroup);
        viewGroup.setTag(AbstractC6401b.f24667b, abstractC3689KMo15908a);
        return abstractC3689KMo15908a;
    }

    /* JADX INFO: renamed from: q */
    private void m15880q() {
        for (e eVar : this.f14628b) {
            if (eVar.m15900g() == e.b.ADDING) {
                eVar.m15904k(e.c.m15905b(eVar.m15899f().requireView().getVisibility()), e.b.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m15881b(e.c cVar, C3665C c3665c) {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + c3665c.m15769k());
        }
        m15875a(cVar, e.b.ADDING, c3665c);
    }

    /* JADX INFO: renamed from: c */
    void m15882c(C3665C c3665c) {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + c3665c.m15769k());
        }
        m15875a(e.c.GONE, e.b.NONE, c3665c);
    }

    /* JADX INFO: renamed from: d */
    void m15883d(C3665C c3665c) {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + c3665c.m15769k());
        }
        m15875a(e.c.REMOVED, e.b.REMOVING, c3665c);
    }

    /* JADX INFO: renamed from: e */
    void m15884e(C3665C c3665c) {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + c3665c.m15769k());
        }
        m15875a(e.c.VISIBLE, e.b.NONE, c3665c);
    }

    /* JADX INFO: renamed from: f */
    abstract void mo15885f(List list, boolean z10);

    /* JADX INFO: renamed from: g */
    void m15886g() {
        if (this.f14631e) {
            return;
        }
        if (!AbstractC1618W.m6074N(this.f14627a)) {
            m15887j();
            this.f14630d = false;
            return;
        }
        synchronized (this.f14628b) {
            try {
                if (!this.f14628b.isEmpty()) {
                    ArrayList<e> arrayList = new ArrayList(this.f14629c);
                    this.f14629c.clear();
                    for (e eVar : arrayList) {
                        if (AbstractC3714w.m16005I0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                        }
                        eVar.m15896b();
                        if (!eVar.m15902i()) {
                            this.f14629c.add(eVar);
                        }
                    }
                    m15880q();
                    ArrayList arrayList2 = new ArrayList(this.f14628b);
                    this.f14628b.clear();
                    this.f14629c.addAll(arrayList2);
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).mo15894l();
                    }
                    mo15885f(arrayList2, this.f14630d);
                    this.f14630d = false;
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    void m15887j() {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zM6074N = AbstractC1618W.m6074N(this.f14627a);
        synchronized (this.f14628b) {
            try {
                m15880q();
                Iterator it = this.f14628b.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).mo15894l();
                }
                for (e eVar : new ArrayList(this.f14629c)) {
                    if (AbstractC3714w.m16005I0(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        sb2.append(zM6074N ? "" : "Container " + this.f14627a + " is not attached to window. ");
                        sb2.append("Cancelling running operation ");
                        sb2.append(eVar);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    eVar.m15896b();
                }
                for (e eVar2 : new ArrayList(this.f14628b)) {
                    if (AbstractC3714w.m16005I0(2)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("SpecialEffectsController: ");
                        sb3.append(zM6074N ? "" : "Container " + this.f14627a + " is not attached to window. ");
                        sb3.append("Cancelling pending operation ");
                        sb3.append(eVar2);
                        Log.v("FragmentManager", sb3.toString());
                    }
                    eVar2.m15896b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    void m15888k() {
        if (this.f14631e) {
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f14631e = false;
            m15886g();
        }
    }

    /* JADX INFO: renamed from: l */
    e.b m15889l(C3665C c3665c) {
        e eVarM15876h = m15876h(c3665c.m15769k());
        e.b bVarM15900g = eVarM15876h != null ? eVarM15876h.m15900g() : null;
        e eVarM15877i = m15877i(c3665c.m15769k());
        return (eVarM15877i == null || !(bVarM15900g == null || bVarM15900g == e.b.NONE)) ? bVarM15900g : eVarM15877i.m15900g();
    }

    /* JADX INFO: renamed from: m */
    public ViewGroup m15890m() {
        return this.f14627a;
    }

    /* JADX INFO: renamed from: p */
    void m15891p() {
        synchronized (this.f14628b) {
            try {
                m15880q();
                this.f14631e = false;
                for (int size = this.f14628b.size() - 1; size >= 0; size--) {
                    e eVar = (e) this.f14628b.get(size);
                    e.c cVarM15906c = e.c.m15906c(eVar.m15899f().mView);
                    e.c cVarM15898e = eVar.m15898e();
                    e.c cVar = e.c.VISIBLE;
                    if (cVarM15898e == cVar && cVarM15906c != cVar) {
                        this.f14631e = eVar.m15899f().isPostponed();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    void m15892r(boolean z10) {
        this.f14630d = z10;
    }
}
