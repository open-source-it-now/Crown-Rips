package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p096I.C0899d;

/* JADX INFO: renamed from: androidx.fragment.app.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3685G extends AbstractC3686H {

    /* JADX INFO: renamed from: androidx.fragment.app.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f14598a;

        a(Rect rect) {
            this.f14598a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f14598a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f14612a;

        e(Rect rect) {
            this.f14612a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f14612a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f14612a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class f {
        /* JADX INFO: renamed from: a */
        static void m15860a(Transition transition, Transition.TransitionListener transitionListener) {
            transition.addListener(transitionListener);
        }

        /* JADX INFO: renamed from: b */
        static void m15861b(Transition transition, Transition.TransitionListener transitionListener) {
            transition.removeListener(transitionListener);
        }
    }

    C3685G() {
    }

    /* JADX INFO: renamed from: v */
    private static boolean m15843v(Transition transition) {
        return (AbstractC3686H.m15864i(transition.getTargetIds()) && AbstractC3686H.m15864i(transition.getTargetNames()) && AbstractC3686H.m15864i(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: a */
    public void mo15844a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: b */
    public void mo15845b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                mo15845b(transitionSet.getTransitionAt(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m15843v(transition) || !AbstractC3686H.m15864i(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.addTarget((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: c */
    public void mo15846c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: e */
    public boolean mo15847e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: f */
    public Object mo15848f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: j */
    public Object mo15849j(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: k */
    public Object mo15850k(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: m */
    public void mo15851m(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: n */
    public void mo15852n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: o */
    public void mo15853o(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: p */
    public void mo15854p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m15865h(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: q */
    public void mo15855q(Fragment fragment, Object obj, C0899d c0899d, Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: s */
    public void mo15856s(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC3686H.m15862d(targets, (View) arrayList.get(i10));
        }
        targets.add(view);
        arrayList.add(view);
        mo15845b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: t */
    public void mo15857t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m15859w(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: u */
    public Object mo15858u(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: w */
    public void m15859w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                m15859w(transitionSet.getTransitionAt(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m15843v(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i10 < size) {
            transition.addTarget((View) arrayList2.get(i10));
            i10++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f14600a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f14601b;

        b(View view, ArrayList arrayList) {
            this.f14600a = view;
            this.f14601b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            f.m15861b(transition, this);
            this.f14600a.setVisibility(8);
            int size = this.f14601b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f14601b.get(i10)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            f.m15861b(transition, this);
            f.m15860a(transition, this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f14603a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f14604b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f14605c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f14606d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Object f14607e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArrayList f14608f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f14603a = obj;
            this.f14604b = arrayList;
            this.f14605c = obj2;
            this.f14606d = arrayList2;
            this.f14607e = obj3;
            this.f14608f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            f.m15861b(transition, this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f14603a;
            if (obj != null) {
                C3685G.this.m15859w(obj, this.f14604b, null);
            }
            Object obj2 = this.f14605c;
            if (obj2 != null) {
                C3685G.this.m15859w(obj2, this.f14606d, null);
            }
            Object obj3 = this.f14607e;
            if (obj3 != null) {
                C3685G.this.m15859w(obj3, this.f14608f, null);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.G$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f14610a;

        d(Runnable runnable) {
            this.f14610a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f14610a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
