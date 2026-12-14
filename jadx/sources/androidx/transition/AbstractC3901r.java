package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.C3487a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.transition.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3901r {

    /* JADX INFO: renamed from: a */
    private static AbstractC3894k f15872a = new C3884a();

    /* JADX INFO: renamed from: b */
    private static ThreadLocal f15873b = new ThreadLocal();

    /* JADX INFO: renamed from: c */
    static ArrayList f15874c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static void m17641a(ViewGroup viewGroup, AbstractC3894k abstractC3894k) {
        if (f15874c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f15874c.add(viewGroup);
        if (abstractC3894k == null) {
            abstractC3894k = f15872a;
        }
        AbstractC3894k abstractC3894kClone = abstractC3894k.clone();
        m17644d(viewGroup, abstractC3894kClone);
        AbstractC3893j.m17584b(viewGroup, null);
        m17643c(viewGroup, abstractC3894kClone);
    }

    /* JADX INFO: renamed from: b */
    static C3487a m17642b() {
        C3487a c3487a;
        WeakReference weakReference = (WeakReference) f15873b.get();
        if (weakReference != null && (c3487a = (C3487a) weakReference.get()) != null) {
            return c3487a;
        }
        C3487a c3487a2 = new C3487a();
        f15873b.set(new WeakReference(c3487a2));
        return c3487a2;
    }

    /* JADX INFO: renamed from: c */
    private static void m17643c(ViewGroup viewGroup, AbstractC3894k abstractC3894k) {
        if (abstractC3894k == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC3894k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: renamed from: d */
    private static void m17644d(ViewGroup viewGroup, AbstractC3894k abstractC3894k) {
        ArrayList arrayList = (ArrayList) m17642b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC3894k) it.next()).mo17605R(viewGroup);
            }
        }
        if (abstractC3894k != null) {
            abstractC3894k.m17623l(viewGroup, true);
        }
        AbstractC3893j.m17583a(viewGroup);
    }

    /* JADX INFO: renamed from: androidx.transition.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        AbstractC3894k f15875a;

        /* JADX INFO: renamed from: b */
        ViewGroup f15876b;

        /* JADX INFO: renamed from: androidx.transition.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9564a extends AbstractC3900q {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C3487a f15877a;

            C9564a(C3487a c3487a) {
                this.f15877a = c3487a;
            }

            @Override // androidx.transition.AbstractC3894k.f
            /* JADX INFO: renamed from: d */
            public void mo17553d(AbstractC3894k abstractC3894k) {
                ((ArrayList) this.f15877a.get(a.this.f15876b)).remove(abstractC3894k);
                abstractC3894k.mo17607T(this);
            }
        }

        a(AbstractC3894k abstractC3894k, ViewGroup viewGroup) {
            this.f15875a = abstractC3894k;
            this.f15876b = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        private void m17645a() {
            this.f15876b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f15876b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m17645a();
            if (!AbstractC3901r.f15874c.remove(this.f15876b)) {
                return true;
            }
            C3487a c3487aM17642b = AbstractC3901r.m17642b();
            ArrayList arrayList = (ArrayList) c3487aM17642b.get(this.f15876b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c3487aM17642b.put(this.f15876b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f15875a);
            this.f15875a.mo17613a(new C9564a(c3487aM17642b));
            this.f15875a.m17623l(this.f15876b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC3894k) it.next()).mo17609V(this.f15876b);
                }
            }
            this.f15875a.m17606S(this.f15876b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m17645a();
            AbstractC3901r.f15874c.remove(this.f15876b);
            ArrayList arrayList = (ArrayList) AbstractC3901r.m17642b().get(this.f15876b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC3894k) it.next()).mo17609V(this.f15876b);
                }
            }
            this.f15875a.m17624m(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
