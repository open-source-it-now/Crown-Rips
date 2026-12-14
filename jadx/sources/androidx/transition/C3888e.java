package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC3686H;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import p096I.C0899d;

/* JADX INFO: renamed from: androidx.transition.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3888e extends AbstractC3686H {

    /* JADX INFO: renamed from: androidx.transition.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3894k.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f15799a;

        a(Rect rect) {
            this.f15799a = rect;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC3900q {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f15804a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f15805b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f15806c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f15807d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Object f15808e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArrayList f15809f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f15804a = obj;
            this.f15805b = arrayList;
            this.f15806c = obj2;
            this.f15807d = arrayList2;
            this.f15808e = obj3;
            this.f15809f = arrayList3;
        }

        @Override // androidx.transition.AbstractC3900q, androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
            Object obj = this.f15804a;
            if (obj != null) {
                C3888e.this.m17577x(obj, this.f15805b, null);
            }
            Object obj2 = this.f15806c;
            if (obj2 != null) {
                C3888e.this.m17577x(obj2, this.f15807d, null);
            }
            Object obj3 = this.f15808e;
            if (obj3 != null) {
                C3888e.this.m17577x(obj3, this.f15809f, null);
            }
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            abstractC3894k.mo17607T(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AbstractC3894k.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f15813a;

        e(Rect rect) {
            this.f15813a = rect;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m17575v(Runnable runnable, AbstractC3894k abstractC3894k, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC3894k.cancel();
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: w */
    private static boolean m17576w(AbstractC3894k abstractC3894k) {
        return (AbstractC3686H.m15864i(abstractC3894k.m17598B()) && AbstractC3686H.m15864i(abstractC3894k.m17599C()) && AbstractC3686H.m15864i(abstractC3894k.m17600D())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: a */
    public void mo15844a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC3894k) obj).mo17615b(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: b */
    public void mo15845b(Object obj, ArrayList arrayList) {
        AbstractC3894k abstractC3894k = (AbstractC3894k) obj;
        if (abstractC3894k == null) {
            return;
        }
        int i10 = 0;
        if (abstractC3894k instanceof C3903t) {
            C3903t c3903t = (C3903t) abstractC3894k;
            int iM17652l0 = c3903t.m17652l0();
            while (i10 < iM17652l0) {
                mo15845b(c3903t.m17651k0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m17576w(abstractC3894k) || !AbstractC3686H.m15864i(abstractC3894k.m17601E())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            abstractC3894k.mo17615b((View) arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: c */
    public void mo15846c(ViewGroup viewGroup, Object obj) {
        AbstractC3901r.m17641a(viewGroup, (AbstractC3894k) obj);
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: e */
    public boolean mo15847e(Object obj) {
        return obj instanceof AbstractC3894k;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: f */
    public Object mo15848f(Object obj) {
        if (obj != null) {
            return ((AbstractC3894k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: j */
    public Object mo15849j(Object obj, Object obj2, Object obj3) {
        AbstractC3894k abstractC3894kM17657q0 = (AbstractC3894k) obj;
        AbstractC3894k abstractC3894k = (AbstractC3894k) obj2;
        AbstractC3894k abstractC3894k2 = (AbstractC3894k) obj3;
        if (abstractC3894kM17657q0 != null && abstractC3894k != null) {
            abstractC3894kM17657q0 = new C3903t().m17650i0(abstractC3894kM17657q0).m17650i0(abstractC3894k).m17657q0(1);
        } else if (abstractC3894kM17657q0 == null) {
            abstractC3894kM17657q0 = abstractC3894k != null ? abstractC3894k : null;
        }
        if (abstractC3894k2 == null) {
            return abstractC3894kM17657q0;
        }
        C3903t c3903t = new C3903t();
        if (abstractC3894kM17657q0 != null) {
            c3903t.m17650i0(abstractC3894kM17657q0);
        }
        c3903t.m17650i0(abstractC3894k2);
        return c3903t;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: k */
    public Object mo15850k(Object obj, Object obj2, Object obj3) {
        C3903t c3903t = new C3903t();
        if (obj != null) {
            c3903t.m17650i0((AbstractC3894k) obj);
        }
        if (obj2 != null) {
            c3903t.m17650i0((AbstractC3894k) obj2);
        }
        if (obj3 != null) {
            c3903t.m17650i0((AbstractC3894k) obj3);
        }
        return c3903t;
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: m */
    public void mo15851m(Object obj, View view, ArrayList arrayList) {
        ((AbstractC3894k) obj).mo17613a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: n */
    public void mo15852n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((AbstractC3894k) obj).mo17613a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: o */
    public void mo15853o(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC3894k) obj).mo17612Z(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: p */
    public void mo15854p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m15865h(view, rect);
            ((AbstractC3894k) obj).mo17612Z(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: q */
    public void mo15855q(Fragment fragment, Object obj, C0899d c0899d, Runnable runnable) {
        m17578y(fragment, obj, c0899d, null, runnable);
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: s */
    public void mo15856s(Object obj, View view, ArrayList arrayList) {
        C3903t c3903t = (C3903t) obj;
        List listM17601E = c3903t.m17601E();
        listM17601E.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC3686H.m15862d(listM17601E, (View) arrayList.get(i10));
        }
        listM17601E.add(view);
        arrayList.add(view);
        mo15845b(c3903t, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: t */
    public void mo15857t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C3903t c3903t = (C3903t) obj;
        if (c3903t != null) {
            c3903t.m17601E().clear();
            c3903t.m17601E().addAll(arrayList2);
            m17577x(c3903t, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC3686H
    /* JADX INFO: renamed from: u */
    public Object mo15858u(Object obj) {
        if (obj == null) {
            return null;
        }
        C3903t c3903t = new C3903t();
        c3903t.m17650i0((AbstractC3894k) obj);
        return c3903t;
    }

    /* JADX INFO: renamed from: x */
    public void m17577x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC3894k abstractC3894k = (AbstractC3894k) obj;
        int i10 = 0;
        if (abstractC3894k instanceof C3903t) {
            C3903t c3903t = (C3903t) abstractC3894k;
            int iM17652l0 = c3903t.m17652l0();
            while (i10 < iM17652l0) {
                m17577x(c3903t.m17651k0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m17576w(abstractC3894k)) {
            return;
        }
        List listM17601E = abstractC3894k.m17601E();
        if (listM17601E.size() == arrayList.size() && listM17601E.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                abstractC3894k.mo17615b((View) arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC3894k.mo17608U((View) arrayList.get(size2));
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m17578y(Fragment fragment, Object obj, C0899d c0899d, final Runnable runnable, final Runnable runnable2) {
        final AbstractC3894k abstractC3894k = (AbstractC3894k) obj;
        c0899d.m3443c(new C0899d.a() { // from class: androidx.transition.d
            @Override // p096I.C0899d.a
            public final void onCancel() {
                C3888e.m17575v(runnable, abstractC3894k, runnable2);
            }
        });
        abstractC3894k.mo17613a(new d(runnable2));
    }

    /* JADX INFO: renamed from: androidx.transition.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements AbstractC3894k.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f15801a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f15802b;

        b(View view, ArrayList arrayList) {
            this.f15801a = view;
            this.f15802b = arrayList;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
            abstractC3894k.mo17607T(this);
            abstractC3894k.mo17613a(this);
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            abstractC3894k.mo17607T(this);
            this.f15801a.setVisibility(8);
            int size = this.f15802b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f15802b.get(i10)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements AbstractC3894k.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f15811a;

        d(Runnable runnable) {
            this.f15811a = runnable;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            this.f15811a.run();
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: b */
        public void mo17552b(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: e */
        public void mo17554e(AbstractC3894k abstractC3894k) {
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: g */
        public void mo17555g(AbstractC3894k abstractC3894k) {
        }
    }
}
