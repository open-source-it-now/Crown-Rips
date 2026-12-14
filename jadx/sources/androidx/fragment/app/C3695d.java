package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.C3487a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p096I.C0899d;
import p144M.AbstractC1455f;
import p156N.AbstractC1618W;
import p156N.AbstractC1625b0;
import p156N.ViewTreeObserverOnPreDrawListenerC1599I;

/* JADX INFO: renamed from: androidx.fragment.app.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3695d extends AbstractC3689K {

    /* JADX INFO: renamed from: androidx.fragment.app.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14676a;

        static {
            int[] iArr = new int[AbstractC3689K.e.c.values().length];
            f14676a = iArr;
            try {
                iArr[AbstractC3689K.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14676a[AbstractC3689K.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14676a[AbstractC3689K.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14676a[AbstractC3689K.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f14677a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC3689K.e f14678b;

        b(List list, AbstractC3689K.e eVar) {
            this.f14677a = list;
            this.f14678b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f14677a.contains(this.f14678b)) {
                this.f14677a.remove(this.f14678b);
                C3695d.this.m15929s(this.f14678b);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f14680a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f14681b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f14682c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC3689K.e f14683d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ k f14684e;

        c(ViewGroup viewGroup, View view, boolean z10, AbstractC3689K.e eVar, k kVar) {
            this.f14680a = viewGroup;
            this.f14681b = view;
            this.f14682c = z10;
            this.f14683d = eVar;
            this.f14684e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f14680a.endViewTransition(this.f14681b);
            if (this.f14682c) {
                this.f14683d.m15898e().m15907a(this.f14681b);
            }
            this.f14684e.m15934a();
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f14683d + " has ended.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements C0899d.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Animator f14686a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC3689K.e f14687b;

        d(Animator animator, AbstractC3689K.e eVar) {
            this.f14686a = animator;
            this.f14687b = eVar;
        }

        @Override // p096I.C0899d.a
        public void onCancel() {
            this.f14686a.end();
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f14687b + " has been canceled.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f implements C0899d.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f14695a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f14696b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ k f14697c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC3689K.e f14698d;

        f(View view, ViewGroup viewGroup, k kVar, AbstractC3689K.e eVar) {
            this.f14695a = view;
            this.f14696b = viewGroup;
            this.f14697c = kVar;
            this.f14698d = eVar;
        }

        @Override // p096I.C0899d.a
        public void onCancel() {
            this.f14695a.clearAnimation();
            this.f14696b.endViewTransition(this.f14695a);
            this.f14697c.m15934a();
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f14698d + " has been cancelled.");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3689K.e f14700a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC3689K.e f14701b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f14702c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C3487a f14703d;

        g(AbstractC3689K.e eVar, AbstractC3689K.e eVar2, boolean z10, C3487a c3487a) {
            this.f14700a = eVar;
            this.f14701b = eVar2;
            this.f14702c = z10;
            this.f14703d = c3487a;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3668F.m15821a(this.f14700a.m15899f(), this.f14701b.m15899f(), this.f14702c, this.f14703d, false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3686H f14705a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f14706b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Rect f14707c;

        h(AbstractC3686H abstractC3686H, View view, Rect rect) {
            this.f14705a = abstractC3686H;
            this.f14706b = view;
            this.f14707c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14705a.m15865h(this.f14706b, this.f14707c);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f14709a;

        i(ArrayList arrayList) {
            this.f14709a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3668F.m15824d(this.f14709a, 4);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ m f14711a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC3689K.e f14712b;

        j(m mVar, AbstractC3689K.e eVar) {
            this.f14711a = mVar;
            this.f14712b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14711a.m15934a();
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.f14712b + "has completed");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class k extends l {

        /* JADX INFO: renamed from: c */
        private boolean f14714c;

        /* JADX INFO: renamed from: d */
        private boolean f14715d;

        /* JADX INFO: renamed from: e */
        private AbstractC3702k.a f14716e;

        k(AbstractC3689K.e eVar, C0899d c0899d, boolean z10) {
            super(eVar, c0899d);
            this.f14715d = false;
            this.f14714c = z10;
        }

        /* JADX INFO: renamed from: e */
        AbstractC3702k.a m15933e(Context context) {
            if (this.f14715d) {
                return this.f14716e;
            }
            AbstractC3702k.a aVarM15961b = AbstractC3702k.m15961b(context, m15935b().m15899f(), m15935b().m15898e() == AbstractC3689K.e.c.VISIBLE, this.f14714c);
            this.f14716e = aVarM15961b;
            this.f14715d = true;
            return aVarM15961b;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class l {

        /* JADX INFO: renamed from: a */
        private final AbstractC3689K.e f14717a;

        /* JADX INFO: renamed from: b */
        private final C0899d f14718b;

        l(AbstractC3689K.e eVar, C0899d c0899d) {
            this.f14717a = eVar;
            this.f14718b = c0899d;
        }

        /* JADX INFO: renamed from: a */
        void m15934a() {
            this.f14717a.m15897d(this.f14718b);
        }

        /* JADX INFO: renamed from: b */
        AbstractC3689K.e m15935b() {
            return this.f14717a;
        }

        /* JADX INFO: renamed from: c */
        C0899d m15936c() {
            return this.f14718b;
        }

        /* JADX INFO: renamed from: d */
        boolean m15937d() {
            AbstractC3689K.e.c cVarM15906c = AbstractC3689K.e.c.m15906c(this.f14717a.m15899f().mView);
            AbstractC3689K.e.c cVarM15898e = this.f14717a.m15898e();
            if (cVarM15906c == cVarM15898e) {
                return true;
            }
            AbstractC3689K.e.c cVar = AbstractC3689K.e.c.VISIBLE;
            return (cVarM15906c == cVar || cVarM15898e == cVar) ? false : true;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class m extends l {

        /* JADX INFO: renamed from: c */
        private final Object f14719c;

        /* JADX INFO: renamed from: d */
        private final boolean f14720d;

        /* JADX INFO: renamed from: e */
        private final Object f14721e;

        m(AbstractC3689K.e eVar, C0899d c0899d, boolean z10, boolean z11) {
            super(eVar, c0899d);
            if (eVar.m15898e() == AbstractC3689K.e.c.VISIBLE) {
                this.f14719c = z10 ? eVar.m15899f().getReenterTransition() : eVar.m15899f().getEnterTransition();
                this.f14720d = z10 ? eVar.m15899f().getAllowReturnTransitionOverlap() : eVar.m15899f().getAllowEnterTransitionOverlap();
            } else {
                this.f14719c = z10 ? eVar.m15899f().getReturnTransition() : eVar.m15899f().getExitTransition();
                this.f14720d = true;
            }
            if (!z11) {
                this.f14721e = null;
            } else if (z10) {
                this.f14721e = eVar.m15899f().getSharedElementReturnTransition();
            } else {
                this.f14721e = eVar.m15899f().getSharedElementEnterTransition();
            }
        }

        /* JADX INFO: renamed from: f */
        private AbstractC3686H m15938f(Object obj) {
            if (obj == null) {
                return null;
            }
            AbstractC3686H abstractC3686H = AbstractC3668F.f14549a;
            if (abstractC3686H != null && abstractC3686H.mo15847e(obj)) {
                return abstractC3686H;
            }
            AbstractC3686H abstractC3686H2 = AbstractC3668F.f14550b;
            if (abstractC3686H2 != null && abstractC3686H2.mo15847e(obj)) {
                return abstractC3686H2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + m15935b().m15899f() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* JADX INFO: renamed from: e */
        AbstractC3686H m15939e() {
            AbstractC3686H abstractC3686HM15938f = m15938f(this.f14719c);
            AbstractC3686H abstractC3686HM15938f2 = m15938f(this.f14721e);
            if (abstractC3686HM15938f == null || abstractC3686HM15938f2 == null || abstractC3686HM15938f == abstractC3686HM15938f2) {
                return abstractC3686HM15938f != null ? abstractC3686HM15938f : abstractC3686HM15938f2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m15935b().m15899f() + " returned Transition " + this.f14719c + " which uses a different Transition  type than its shared element transition " + this.f14721e);
        }

        /* JADX INFO: renamed from: g */
        public Object m15940g() {
            return this.f14721e;
        }

        /* JADX INFO: renamed from: h */
        Object m15941h() {
            return this.f14719c;
        }

        /* JADX INFO: renamed from: i */
        public boolean m15942i() {
            return this.f14721e != null;
        }

        /* JADX INFO: renamed from: j */
        boolean m15943j() {
            return this.f14720d;
        }
    }

    C3695d(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX INFO: renamed from: w */
    private void m15926w(List list, List list2, boolean z10, Map map) {
        AbstractC3689K.e eVar;
        k kVar;
        View view;
        ViewGroup viewGroupM15890m = m15890m();
        Context context = viewGroupM15890m.getContext();
        ArrayList<k> arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            if (kVar2.m15937d()) {
                kVar2.m15934a();
            } else {
                AbstractC3702k.a aVarM15933e = kVar2.m15933e(context);
                if (aVarM15933e == null) {
                    kVar2.m15934a();
                } else {
                    Animator animator = aVarM15933e.f14734b;
                    if (animator == null) {
                        arrayList.add(kVar2);
                    } else {
                        AbstractC3689K.e eVarM15935b = kVar2.m15935b();
                        Fragment fragmentM15899f = eVarM15935b.m15899f();
                        if (Boolean.TRUE.equals(map.get(eVarM15935b))) {
                            if (AbstractC3714w.m16005I0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentM15899f + " as this Fragment was involved in a Transition.");
                            }
                            kVar2.m15934a();
                        } else {
                            boolean z12 = eVarM15935b.m15898e() == AbstractC3689K.e.c.GONE;
                            if (z12) {
                                list2.remove(eVarM15935b);
                            }
                            View view2 = fragmentM15899f.mView;
                            viewGroupM15890m.startViewTransition(view2);
                            ViewGroup viewGroup = viewGroupM15890m;
                            viewGroupM15890m = viewGroup;
                            animator.addListener(new c(viewGroup, view2, z12, eVarM15935b, kVar2));
                            animator.setTarget(view2);
                            animator.start();
                            if (AbstractC3714w.m16005I0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + eVarM15935b + " has started.");
                            }
                            kVar2.m15936c().m3443c(new d(animator, eVarM15935b));
                            z11 = true;
                        }
                    }
                }
            }
        }
        for (k kVar3 : arrayList) {
            AbstractC3689K.e eVarM15935b2 = kVar3.m15935b();
            Fragment fragmentM15899f2 = eVarM15935b2.m15899f();
            if (z10) {
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM15899f2 + " as Animations cannot run alongside Transitions.");
                }
                kVar3.m15934a();
            } else if (z11) {
                if (AbstractC3714w.m16005I0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM15899f2 + " as Animations cannot run alongside Animators.");
                }
                kVar3.m15934a();
            } else {
                View view3 = fragmentM15899f2.mView;
                Animation animation = (Animation) AbstractC1455f.m5377g(((AbstractC3702k.a) AbstractC1455f.m5377g(kVar3.m15933e(context))).f14733a);
                if (eVarM15935b2.m15898e() != AbstractC3689K.e.c.REMOVED) {
                    view3.startAnimation(animation);
                    kVar3.m15934a();
                    eVar = eVarM15935b2;
                    kVar = kVar3;
                    view = view3;
                } else {
                    viewGroupM15890m.startViewTransition(view3);
                    AbstractC3702k.b bVar = new AbstractC3702k.b(animation, viewGroupM15890m, view3);
                    eVar = eVarM15935b2;
                    kVar = kVar3;
                    view = view3;
                    bVar.setAnimationListener(new e(eVar, viewGroupM15890m, view, kVar));
                    view.startAnimation(bVar);
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + eVar + " has started.");
                    }
                }
                kVar.m15936c().m3443c(new f(view, viewGroupM15890m, kVar, eVar));
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private Map m15927x(List list, List list2, boolean z10, AbstractC3689K.e eVar, AbstractC3689K.e eVar2) {
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        View view;
        View view2;
        ArrayList arrayList3;
        Object obj;
        Rect rect;
        String str3;
        Object objMo15850k;
        Object objMo15850k2;
        AbstractC3689K.e eVar3;
        View view3;
        Rect rect2;
        ArrayList arrayList4;
        View view4;
        int i10;
        View view5;
        C3695d c3695d = this;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        AbstractC3686H abstractC3686H = null;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (!mVar.m15937d()) {
                AbstractC3686H abstractC3686HM15939e = mVar.m15939e();
                if (abstractC3686H == null) {
                    abstractC3686H = abstractC3686HM15939e;
                } else if (abstractC3686HM15939e != null && abstractC3686H != abstractC3686HM15939e) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.m15935b().m15899f() + " returned Transition " + mVar.m15941h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (abstractC3686H == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m mVar2 = (m) it2.next();
                map.put(mVar2.m15935b(), Boolean.FALSE);
                mVar2.m15934a();
            }
        } else {
            View view6 = new View(c3695d.m15890m().getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            C3487a c3487a = new C3487a();
            Iterator it3 = list.iterator();
            Object obj2 = null;
            View view7 = null;
            boolean z11 = false;
            while (true) {
                str = "FragmentManager";
                if (!it3.hasNext()) {
                    break;
                }
                m mVar3 = (m) it3.next();
                if (!mVar3.m15942i() || eVar == null || eVar2 == null) {
                    view3 = view6;
                    rect2 = rect3;
                    arrayList4 = arrayList5;
                    view4 = view7;
                } else {
                    Object objMo15858u = abstractC3686H.mo15858u(abstractC3686H.mo15848f(mVar3.m15940g()));
                    ArrayList<String> sharedElementSourceNames = eVar2.m15899f().getSharedElementSourceNames();
                    ArrayList<String> sharedElementSourceNames2 = eVar.m15899f().getSharedElementSourceNames();
                    ArrayList<String> sharedElementTargetNames = eVar.m15899f().getSharedElementTargetNames();
                    int i11 = 0;
                    while (i11 < sharedElementTargetNames.size()) {
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i11));
                        ArrayList<String> arrayList7 = sharedElementTargetNames;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i11));
                        }
                        i11++;
                        sharedElementTargetNames = arrayList7;
                    }
                    ArrayList<String> sharedElementTargetNames2 = eVar2.m15899f().getSharedElementTargetNames();
                    if (z10 == 0) {
                        eVar.m15899f().getExitTransitionCallback();
                        eVar2.m15899f().getEnterTransitionCallback();
                    } else {
                        eVar.m15899f().getEnterTransitionCallback();
                        eVar2.m15899f().getExitTransitionCallback();
                    }
                    int i12 = 0;
                    for (int size = sharedElementSourceNames.size(); i12 < size; size = size) {
                        c3487a.put(sharedElementSourceNames.get(i12), sharedElementTargetNames2.get(i12));
                        i12++;
                    }
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        for (Iterator<String> it4 = sharedElementTargetNames2.iterator(); it4.hasNext(); it4 = it4) {
                            Log.v("FragmentManager", "Name: " + it4.next());
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        for (Iterator<String> it5 = sharedElementSourceNames.iterator(); it5.hasNext(); it5 = it5) {
                            Log.v("FragmentManager", "Name: " + it5.next());
                        }
                    }
                    C3487a c3487a2 = new C3487a();
                    c3695d.m15931u(c3487a2, eVar.m15899f().mView);
                    c3487a2.m14122o(sharedElementSourceNames);
                    c3487a.m14122o(c3487a2.keySet());
                    C3487a c3487a3 = new C3487a();
                    c3695d.m15931u(c3487a3, eVar2.m15899f().mView);
                    c3487a3.m14122o(sharedElementTargetNames2);
                    c3487a3.m14122o(c3487a.values());
                    AbstractC3668F.m15823c(c3487a, c3487a3);
                    c3695d.m15932v(c3487a2, c3487a.keySet());
                    c3695d.m15932v(c3487a3, c3487a.values());
                    if (c3487a.isEmpty()) {
                        arrayList5.clear();
                        arrayList6.clear();
                        view3 = view6;
                        rect2 = rect3;
                        arrayList4 = arrayList5;
                        c3487a = c3487a;
                        arrayList6 = arrayList6;
                        obj2 = null;
                    } else {
                        AbstractC3668F.m15821a(eVar2.m15899f(), eVar.m15899f(), z10, c3487a2, true);
                        c3695d = this;
                        view4 = view7;
                        ViewTreeObserverOnPreDrawListenerC1599I.m6002a(m15890m(), c3695d.new g(eVar2, eVar, z10, c3487a3));
                        arrayList5.addAll(c3487a2.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            i10 = 0;
                        } else {
                            i10 = 0;
                            View view8 = (View) c3487a2.get(sharedElementSourceNames.get(0));
                            abstractC3686H.mo15854p(objMo15858u, view8);
                            view4 = view8;
                        }
                        arrayList6.addAll(c3487a3.values());
                        if (!sharedElementTargetNames2.isEmpty() && (view5 = (View) c3487a3.get(sharedElementTargetNames2.get(i10))) != null) {
                            ViewTreeObserverOnPreDrawListenerC1599I.m6002a(c3695d.m15890m(), c3695d.new h(abstractC3686H, view5, rect3));
                            z11 = true;
                        }
                        abstractC3686H.mo15856s(objMo15858u, view6, arrayList5);
                        ArrayList arrayList8 = arrayList5;
                        view3 = view6;
                        rect2 = rect3;
                        abstractC3686H.mo15852n(objMo15858u, null, null, null, null, objMo15858u, arrayList6);
                        Boolean bool = Boolean.TRUE;
                        map.put(eVar, bool);
                        map.put(eVar2, bool);
                        arrayList4 = arrayList8;
                        obj2 = objMo15858u;
                    }
                    arrayList5 = arrayList4;
                    arrayList6 = arrayList6;
                    c3487a = c3487a;
                    rect3 = rect2;
                    view6 = view3;
                }
                view7 = view4;
                arrayList5 = arrayList4;
                arrayList6 = arrayList6;
                c3487a = c3487a;
                rect3 = rect2;
                view6 = view3;
            }
            AbstractC3689K.e eVar4 = eVar;
            AbstractC3689K.e eVar5 = eVar2;
            View view9 = view6;
            ArrayList arrayList9 = arrayList5;
            C3487a c3487a4 = c3487a;
            View view10 = view7;
            Rect rect4 = rect3;
            ArrayList arrayList10 = arrayList6;
            ArrayList arrayList11 = new ArrayList();
            Iterator it6 = list.iterator();
            Object obj3 = null;
            Object obj4 = null;
            while (it6.hasNext()) {
                m mVar4 = (m) it6.next();
                if (mVar4.m15937d()) {
                    map.put(mVar4.m15935b(), Boolean.FALSE);
                    mVar4.m15934a();
                } else {
                    Object objMo15848f = abstractC3686H.mo15848f(mVar4.m15941h());
                    AbstractC3689K.e eVarM15935b = mVar4.m15935b();
                    boolean z12 = obj2 != null && (eVarM15935b == eVar4 || eVarM15935b == eVar5);
                    if (objMo15848f == null) {
                        if (!z12) {
                            map.put(eVarM15935b, Boolean.FALSE);
                            mVar4.m15934a();
                        }
                        str3 = str;
                        view = view9;
                        arrayList = arrayList10;
                        rect = rect4;
                        arrayList2 = arrayList11;
                        view2 = view10;
                        arrayList3 = arrayList9;
                    } else {
                        Rect rect5 = rect4;
                        ArrayList arrayList12 = new ArrayList();
                        ArrayList arrayList13 = arrayList11;
                        c3695d.m15930t(arrayList12, eVarM15935b.m15899f().mView);
                        if (z12) {
                            if (eVarM15935b == eVar4) {
                                arrayList12.removeAll(arrayList9);
                            } else {
                                arrayList12.removeAll(arrayList10);
                            }
                        }
                        if (arrayList12.isEmpty()) {
                            abstractC3686H.mo15844a(objMo15848f, view9);
                            view = view9;
                            arrayList = arrayList10;
                            objMo15850k2 = obj3;
                            objMo15850k = obj4;
                            eVar3 = eVarM15935b;
                            view2 = view10;
                            arrayList3 = arrayList9;
                            obj = objMo15848f;
                            rect = rect5;
                            str3 = str;
                            arrayList2 = arrayList13;
                        } else {
                            abstractC3686H.mo15845b(objMo15848f, arrayList12);
                            arrayList = arrayList10;
                            String str4 = str;
                            arrayList2 = arrayList13;
                            view = view9;
                            view2 = view10;
                            arrayList3 = arrayList9;
                            obj = objMo15848f;
                            rect = rect5;
                            str3 = str4;
                            objMo15850k = obj4;
                            objMo15850k2 = obj3;
                            abstractC3686H.mo15852n(obj, objMo15848f, arrayList12, null, null, null, null);
                            if (eVarM15935b.m15898e() == AbstractC3689K.e.c.GONE) {
                                eVar3 = eVarM15935b;
                                list2.remove(eVar3);
                                ArrayList arrayList14 = new ArrayList(arrayList12);
                                arrayList14.remove(eVar3.m15899f().mView);
                                abstractC3686H.mo15851m(obj, eVar3.m15899f().mView, arrayList14);
                                ViewTreeObserverOnPreDrawListenerC1599I.m6002a(c3695d.m15890m(), c3695d.new i(arrayList12));
                            } else {
                                eVar3 = eVarM15935b;
                            }
                        }
                        if (eVar3.m15898e() == AbstractC3689K.e.c.VISIBLE) {
                            arrayList2.addAll(arrayList12);
                            if (z11) {
                                abstractC3686H.mo15853o(obj, rect);
                            }
                        } else {
                            abstractC3686H.mo15854p(obj, view2);
                        }
                        map.put(eVar3, Boolean.TRUE);
                        if (mVar4.m15943j()) {
                            objMo15850k2 = abstractC3686H.mo15850k(objMo15850k2, obj, null);
                        } else {
                            objMo15850k = abstractC3686H.mo15850k(objMo15850k, obj, null);
                        }
                        obj4 = objMo15850k;
                        obj3 = objMo15850k2;
                    }
                    eVar4 = eVar;
                    eVar5 = eVar2;
                    arrayList11 = arrayList2;
                    rect4 = rect;
                    arrayList9 = arrayList3;
                    str = str3;
                    arrayList10 = arrayList;
                    view10 = view2;
                    view9 = view;
                }
            }
            String str5 = str;
            ArrayList<View> arrayList15 = arrayList9;
            ArrayList<View> arrayList16 = arrayList10;
            ArrayList arrayList17 = arrayList11;
            Object objMo15849j = abstractC3686H.mo15849j(obj3, obj4, obj2);
            if (objMo15849j != null) {
                Iterator it7 = list.iterator();
                while (it7.hasNext()) {
                    m mVar5 = (m) it7.next();
                    if (!mVar5.m15937d()) {
                        Object objM15941h = mVar5.m15941h();
                        AbstractC3689K.e eVarM15935b2 = mVar5.m15935b();
                        boolean z13 = obj2 != null && (eVarM15935b2 == eVar || eVarM15935b2 == eVar2);
                        if (objM15941h == null && !z13) {
                            str2 = str5;
                        } else if (AbstractC1618W.m6075O(c3695d.m15890m())) {
                            str2 = str5;
                            abstractC3686H.mo15855q(mVar5.m15935b().m15899f(), objMo15849j, mVar5.m15936c(), c3695d.new j(mVar5, eVarM15935b2));
                        } else {
                            if (AbstractC3714w.m16005I0(2)) {
                                str2 = str5;
                                Log.v(str2, "SpecialEffectsController: Container " + c3695d.m15890m() + " has not been laid out. Completing operation " + eVarM15935b2);
                            } else {
                                str2 = str5;
                            }
                            mVar5.m15934a();
                        }
                        str5 = str2;
                    }
                }
                String str6 = str5;
                if (AbstractC1618W.m6075O(c3695d.m15890m())) {
                    AbstractC3668F.m15824d(arrayList17, 4);
                    ArrayList arrayListM15866l = abstractC3686H.m15866l(arrayList16);
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v(str6, ">>>>> Beginning transition <<<<<");
                        Log.v(str6, ">>>>> SharedElementFirstOutViews <<<<<");
                        for (View view11 : arrayList15) {
                            Log.v(str6, "View: " + view11 + " Name: " + AbstractC1618W.m6066F(view11));
                        }
                        Log.v(str6, ">>>>> SharedElementLastInViews <<<<<");
                        for (View view12 : arrayList16) {
                            Log.v(str6, "View: " + view12 + " Name: " + AbstractC1618W.m6066F(view12));
                        }
                    }
                    abstractC3686H.mo15846c(c3695d.m15890m(), objMo15849j);
                    abstractC3686H.m15867r(c3695d.m15890m(), arrayList15, arrayList16, arrayListM15866l, c3487a4);
                    AbstractC3668F.m15824d(arrayList17, 0);
                    abstractC3686H.mo15857t(obj2, arrayList15, arrayList16);
                    return map;
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: y */
    private void m15928y(List list) {
        Fragment fragmentM15899f = ((AbstractC3689K.e) list.get(list.size() - 1)).m15899f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3689K.e eVar = (AbstractC3689K.e) it.next();
            eVar.m15899f().mAnimationInfo.f14571c = fragmentM15899f.mAnimationInfo.f14571c;
            eVar.m15899f().mAnimationInfo.f14572d = fragmentM15899f.mAnimationInfo.f14572d;
            eVar.m15899f().mAnimationInfo.f14573e = fragmentM15899f.mAnimationInfo.f14573e;
            eVar.m15899f().mAnimationInfo.f14574f = fragmentM15899f.mAnimationInfo.f14574f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    @Override // androidx.fragment.app.AbstractC3689K
    /* JADX INFO: renamed from: f */
    void mo15885f(List list, boolean z10) {
        Iterator it = list.iterator();
        AbstractC3689K.e eVar = null;
        AbstractC3689K.e eVar2 = null;
        while (it.hasNext()) {
            AbstractC3689K.e eVar3 = (AbstractC3689K.e) it.next();
            AbstractC3689K.e.c cVarM15906c = AbstractC3689K.e.c.m15906c(eVar3.m15899f().mView);
            int i10 = a.f14676a[eVar3.m15898e().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                if (cVarM15906c == AbstractC3689K.e.c.VISIBLE && eVar == null) {
                    eVar = eVar3;
                }
            } else if (i10 == 4 && cVarM15906c != AbstractC3689K.e.c.VISIBLE) {
                eVar2 = eVar3;
            }
        }
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Executing operations from " + eVar + " to " + eVar2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        m15928y(list);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC3689K.e eVar4 = (AbstractC3689K.e) it2.next();
            C0899d c0899d = new C0899d();
            eVar4.m15903j(c0899d);
            arrayList.add(new k(eVar4, c0899d, z10));
            C0899d c0899d2 = new C0899d();
            eVar4.m15903j(c0899d2);
            boolean z11 = false;
            if (z10) {
                if (eVar4 == eVar) {
                    z11 = true;
                }
            } else if (eVar4 == eVar2) {
                z11 = true;
            }
            arrayList2.add(new m(eVar4, c0899d2, z10, z11));
            eVar4.m15895a(new b(arrayList3, eVar4));
        }
        Map mapM15927x = m15927x(arrayList2, arrayList3, z10, eVar, eVar2);
        m15926w(arrayList, arrayList3, mapM15927x.containsValue(Boolean.TRUE), mapM15927x);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            m15929s((AbstractC3689K.e) it3.next());
        }
        arrayList3.clear();
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + eVar + " to " + eVar2);
        }
    }

    /* JADX INFO: renamed from: s */
    void m15929s(AbstractC3689K.e eVar) {
        eVar.m15898e().m15907a(eVar.m15899f().mView);
    }

    /* JADX INFO: renamed from: t */
    void m15930t(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (AbstractC1625b0.m6240c(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                m15930t(arrayList, childAt);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    void m15931u(Map map, View view) {
        String strM6066F = AbstractC1618W.m6066F(view);
        if (strM6066F != null) {
            map.put(strM6066F, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    m15931u(map, childAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    void m15932v(C3487a c3487a, Collection collection) {
        Iterator it = c3487a.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(AbstractC1618W.m6066F((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3689K.e f14689a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f14690b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f14691c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ k f14692d;

        /* JADX INFO: renamed from: androidx.fragment.app.d$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f14690b.endViewTransition(eVar.f14691c);
                e.this.f14692d.m15934a();
            }
        }

        e(AbstractC3689K.e eVar, ViewGroup viewGroup, View view, k kVar) {
            this.f14689a = eVar;
            this.f14690b = viewGroup;
            this.f14691c = view;
            this.f14692d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f14690b.post(new a());
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f14689a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f14689a + " has reached onAnimationStart.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
