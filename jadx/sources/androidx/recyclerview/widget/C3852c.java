package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3852c extends AbstractC3862m {

    /* JADX INFO: renamed from: s */
    private static TimeInterpolator f15430s;

    /* JADX INFO: renamed from: h */
    private ArrayList f15431h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private ArrayList f15432i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private ArrayList f15433j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private ArrayList f15434k = new ArrayList();

    /* JADX INFO: renamed from: l */
    ArrayList f15435l = new ArrayList();

    /* JADX INFO: renamed from: m */
    ArrayList f15436m = new ArrayList();

    /* JADX INFO: renamed from: n */
    ArrayList f15437n = new ArrayList();

    /* JADX INFO: renamed from: o */
    ArrayList f15438o = new ArrayList();

    /* JADX INFO: renamed from: p */
    ArrayList f15439p = new ArrayList();

    /* JADX INFO: renamed from: q */
    ArrayList f15440q = new ArrayList();

    /* JADX INFO: renamed from: r */
    ArrayList f15441r = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f15442a;

        a(ArrayList arrayList) {
            this.f15442a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f15442a) {
                C3852c.this.m17237S(jVar.f15476a, jVar.f15477b, jVar.f15478c, jVar.f15479d, jVar.f15480e);
            }
            this.f15442a.clear();
            C3852c.this.f15436m.remove(this.f15442a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f15444a;

        b(ArrayList arrayList) {
            this.f15444a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f15444a.iterator();
            while (it.hasNext()) {
                C3852c.this.m17236R((i) it.next());
            }
            this.f15444a.clear();
            C3852c.this.f15437n.remove(this.f15444a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f15446a;

        c(ArrayList arrayList) {
            this.f15446a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f15446a.iterator();
            while (it.hasNext()) {
                C3852c.this.m17235Q((RecyclerView.AbstractC3817D) it.next());
            }
            this.f15446a.clear();
            C3852c.this.f15435l.remove(this.f15446a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC3817D f15448a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f15449b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f15450c;

        d(RecyclerView.AbstractC3817D abstractC3817D, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15448a = abstractC3817D;
            this.f15449b = viewPropertyAnimator;
            this.f15450c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15449b.setListener(null);
            this.f15450c.setAlpha(1.0f);
            C3852c.this.m17342G(this.f15448a);
            C3852c.this.f15440q.remove(this.f15448a);
            C3852c.this.m17239V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3852c.this.m17343H(this.f15448a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC3817D f15452a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f15453b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ViewPropertyAnimator f15454c;

        e(RecyclerView.AbstractC3817D abstractC3817D, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15452a = abstractC3817D;
            this.f15453b = view;
            this.f15454c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15453b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15454c.setListener(null);
            C3852c.this.m17336A(this.f15452a);
            C3852c.this.f15438o.remove(this.f15452a);
            C3852c.this.m17239V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3852c.this.m17337B(this.f15452a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC3817D f15456a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f15457b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f15458c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f15459d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ViewPropertyAnimator f15460e;

        f(RecyclerView.AbstractC3817D abstractC3817D, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f15456a = abstractC3817D;
            this.f15457b = i10;
            this.f15458c = view;
            this.f15459d = i11;
            this.f15460e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f15457b != 0) {
                this.f15458c.setTranslationX(0.0f);
            }
            if (this.f15459d != 0) {
                this.f15458c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15460e.setListener(null);
            C3852c.this.m17340E(this.f15456a);
            C3852c.this.f15439p.remove(this.f15456a);
            C3852c.this.m17239V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3852c.this.m17341F(this.f15456a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ i f15462a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f15463b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f15464c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15462a = iVar;
            this.f15463b = viewPropertyAnimator;
            this.f15464c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15463b.setListener(null);
            this.f15464c.setAlpha(1.0f);
            this.f15464c.setTranslationX(0.0f);
            this.f15464c.setTranslationY(0.0f);
            C3852c.this.m17338C(this.f15462a.f15470a, true);
            C3852c.this.f15441r.remove(this.f15462a.f15470a);
            C3852c.this.m17239V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3852c.this.m17339D(this.f15462a.f15470a, true);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ i f15466a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f15467b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f15468c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f15466a = iVar;
            this.f15467b = viewPropertyAnimator;
            this.f15468c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15467b.setListener(null);
            this.f15468c.setAlpha(1.0f);
            this.f15468c.setTranslationX(0.0f);
            this.f15468c.setTranslationY(0.0f);
            C3852c.this.m17338C(this.f15466a.f15471b, false);
            C3852c.this.f15441r.remove(this.f15466a.f15471b);
            C3852c.this.m17239V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3852c.this.m17339D(this.f15466a.f15471b, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class j {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC3817D f15476a;

        /* JADX INFO: renamed from: b */
        public int f15477b;

        /* JADX INFO: renamed from: c */
        public int f15478c;

        /* JADX INFO: renamed from: d */
        public int f15479d;

        /* JADX INFO: renamed from: e */
        public int f15480e;

        j(RecyclerView.AbstractC3817D abstractC3817D, int i10, int i11, int i12, int i13) {
            this.f15476a = abstractC3817D;
            this.f15477b = i10;
            this.f15478c = i11;
            this.f15479d = i12;
            this.f15480e = i13;
        }
    }

    /* JADX INFO: renamed from: T */
    private void m17230T(RecyclerView.AbstractC3817D abstractC3817D) {
        View view = abstractC3817D.f15255a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15440q.add(abstractC3817D);
        viewPropertyAnimatorAnimate.setDuration(m16859o()).alpha(0.0f).setListener(new d(abstractC3817D, viewPropertyAnimatorAnimate, view)).start();
    }

    /* JADX INFO: renamed from: W */
    private void m17231W(List list, RecyclerView.AbstractC3817D abstractC3817D) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (m17233Y(iVar, abstractC3817D) && iVar.f15470a == null && iVar.f15471b == null) {
                list.remove(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private void m17232X(i iVar) {
        RecyclerView.AbstractC3817D abstractC3817D = iVar.f15470a;
        if (abstractC3817D != null) {
            m17233Y(iVar, abstractC3817D);
        }
        RecyclerView.AbstractC3817D abstractC3817D2 = iVar.f15471b;
        if (abstractC3817D2 != null) {
            m17233Y(iVar, abstractC3817D2);
        }
    }

    /* JADX INFO: renamed from: Y */
    private boolean m17233Y(i iVar, RecyclerView.AbstractC3817D abstractC3817D) {
        boolean z10 = false;
        if (iVar.f15471b == abstractC3817D) {
            iVar.f15471b = null;
        } else {
            if (iVar.f15470a != abstractC3817D) {
                return false;
            }
            iVar.f15470a = null;
            z10 = true;
        }
        abstractC3817D.f15255a.setAlpha(1.0f);
        abstractC3817D.f15255a.setTranslationX(0.0f);
        abstractC3817D.f15255a.setTranslationY(0.0f);
        m17338C(abstractC3817D, z10);
        return true;
    }

    /* JADX INFO: renamed from: Z */
    private void m17234Z(RecyclerView.AbstractC3817D abstractC3817D) {
        if (f15430s == null) {
            f15430s = new ValueAnimator().getInterpolator();
        }
        abstractC3817D.f15255a.animate().setInterpolator(f15430s);
        mo16854j(abstractC3817D);
    }

    /* JADX INFO: renamed from: Q */
    void m17235Q(RecyclerView.AbstractC3817D abstractC3817D) {
        View view = abstractC3817D.f15255a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15438o.add(abstractC3817D);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m16856l()).setListener(new e(abstractC3817D, view, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: R */
    void m17236R(i iVar) {
        RecyclerView.AbstractC3817D abstractC3817D = iVar.f15470a;
        View view = abstractC3817D == null ? null : abstractC3817D.f15255a;
        RecyclerView.AbstractC3817D abstractC3817D2 = iVar.f15471b;
        View view2 = abstractC3817D2 != null ? abstractC3817D2.f15255a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m16857m());
            this.f15441r.add(iVar.f15470a);
            duration.translationX(iVar.f15474e - iVar.f15472c);
            duration.translationY(iVar.f15475f - iVar.f15473d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f15441r.add(iVar.f15471b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m16857m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    /* JADX INFO: renamed from: S */
    void m17237S(RecyclerView.AbstractC3817D abstractC3817D, int i10, int i11, int i12, int i13) {
        View view = abstractC3817D.f15255a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f15439p.add(abstractC3817D);
        viewPropertyAnimatorAnimate.setDuration(m16858n()).setListener(new f(abstractC3817D, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: U */
    void m17238U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.AbstractC3817D) list.get(size)).f15255a.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: V */
    void m17239V() {
        if (mo16860p()) {
            return;
        }
        m16853i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: g */
    public boolean mo16851g(RecyclerView.AbstractC3817D abstractC3817D, List list) {
        return !list.isEmpty() || super.mo16851g(abstractC3817D, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: j */
    public void mo16854j(RecyclerView.AbstractC3817D abstractC3817D) {
        View view = abstractC3817D.f15255a;
        view.animate().cancel();
        int size = this.f15433j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f15433j.get(size)).f15476a == abstractC3817D) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m17340E(abstractC3817D);
                this.f15433j.remove(size);
            }
        }
        m17231W(this.f15434k, abstractC3817D);
        if (this.f15431h.remove(abstractC3817D)) {
            view.setAlpha(1.0f);
            m17342G(abstractC3817D);
        }
        if (this.f15432i.remove(abstractC3817D)) {
            view.setAlpha(1.0f);
            m17336A(abstractC3817D);
        }
        for (int size2 = this.f15437n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f15437n.get(size2);
            m17231W(arrayList, abstractC3817D);
            if (arrayList.isEmpty()) {
                this.f15437n.remove(size2);
            }
        }
        for (int size3 = this.f15436m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f15436m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f15476a == abstractC3817D) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m17340E(abstractC3817D);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f15436m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f15435l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f15435l.get(size5);
            if (arrayList3.remove(abstractC3817D)) {
                view.setAlpha(1.0f);
                m17336A(abstractC3817D);
                if (arrayList3.isEmpty()) {
                    this.f15435l.remove(size5);
                }
            }
        }
        this.f15440q.remove(abstractC3817D);
        this.f15438o.remove(abstractC3817D);
        this.f15441r.remove(abstractC3817D);
        this.f15439p.remove(abstractC3817D);
        m17239V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: k */
    public void mo16855k() {
        int size = this.f15433j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f15433j.get(size);
            View view = jVar.f15476a.f15255a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m17340E(jVar.f15476a);
            this.f15433j.remove(size);
        }
        for (int size2 = this.f15431h.size() - 1; size2 >= 0; size2--) {
            m17342G((RecyclerView.AbstractC3817D) this.f15431h.get(size2));
            this.f15431h.remove(size2);
        }
        int size3 = this.f15432i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC3817D abstractC3817D = (RecyclerView.AbstractC3817D) this.f15432i.get(size3);
            abstractC3817D.f15255a.setAlpha(1.0f);
            m17336A(abstractC3817D);
            this.f15432i.remove(size3);
        }
        for (int size4 = this.f15434k.size() - 1; size4 >= 0; size4--) {
            m17232X((i) this.f15434k.get(size4));
        }
        this.f15434k.clear();
        if (mo16860p()) {
            for (int size5 = this.f15436m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f15436m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f15476a.f15255a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m17340E(jVar2.f15476a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f15436m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f15435l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f15435l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC3817D abstractC3817D2 = (RecyclerView.AbstractC3817D) arrayList2.get(size8);
                    abstractC3817D2.f15255a.setAlpha(1.0f);
                    m17336A(abstractC3817D2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f15435l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f15437n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f15437n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m17232X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f15437n.remove(arrayList3);
                    }
                }
            }
            m17238U(this.f15440q);
            m17238U(this.f15439p);
            m17238U(this.f15438o);
            m17238U(this.f15441r);
            m16853i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: p */
    public boolean mo16860p() {
        return (this.f15432i.isEmpty() && this.f15434k.isEmpty() && this.f15433j.isEmpty() && this.f15431h.isEmpty() && this.f15439p.isEmpty() && this.f15440q.isEmpty() && this.f15438o.isEmpty() && this.f15441r.isEmpty() && this.f15436m.isEmpty() && this.f15435l.isEmpty() && this.f15437n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: u */
    public void mo16865u() {
        boolean zIsEmpty = this.f15431h.isEmpty();
        boolean zIsEmpty2 = this.f15433j.isEmpty();
        boolean zIsEmpty3 = this.f15434k.isEmpty();
        boolean zIsEmpty4 = this.f15432i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator it = this.f15431h.iterator();
        while (it.hasNext()) {
            m17230T((RecyclerView.AbstractC3817D) it.next());
        }
        this.f15431h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f15433j);
            this.f15436m.add(arrayList);
            this.f15433j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                AbstractC1618W.m6090b0(((j) arrayList.get(0)).f15476a.f15255a, aVar, m16859o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f15434k);
            this.f15437n.add(arrayList2);
            this.f15434k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                AbstractC1618W.m6090b0(((i) arrayList2.get(0)).f15470a.f15255a, bVar, m16859o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(this.f15432i);
        this.f15435l.add(arrayList3);
        this.f15432i.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            AbstractC1618W.m6090b0(((RecyclerView.AbstractC3817D) arrayList3.get(0)).f15255a, cVar, (!zIsEmpty ? m16859o() : 0L) + Math.max(!zIsEmpty2 ? m16858n() : 0L, zIsEmpty3 ? 0L : m16857m()));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC3862m
    /* JADX INFO: renamed from: w */
    public boolean mo17240w(RecyclerView.AbstractC3817D abstractC3817D) {
        m17234Z(abstractC3817D);
        abstractC3817D.f15255a.setAlpha(0.0f);
        this.f15432i.add(abstractC3817D);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC3862m
    /* JADX INFO: renamed from: x */
    public boolean mo17241x(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3817D abstractC3817D2, int i10, int i11, int i12, int i13) {
        if (abstractC3817D == abstractC3817D2) {
            return mo17242y(abstractC3817D, i10, i11, i12, i13);
        }
        float translationX = abstractC3817D.f15255a.getTranslationX();
        float translationY = abstractC3817D.f15255a.getTranslationY();
        float alpha = abstractC3817D.f15255a.getAlpha();
        m17234Z(abstractC3817D);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        abstractC3817D.f15255a.setTranslationX(translationX);
        abstractC3817D.f15255a.setTranslationY(translationY);
        abstractC3817D.f15255a.setAlpha(alpha);
        if (abstractC3817D2 != null) {
            m17234Z(abstractC3817D2);
            abstractC3817D2.f15255a.setTranslationX(-i14);
            abstractC3817D2.f15255a.setTranslationY(-i15);
            abstractC3817D2.f15255a.setAlpha(0.0f);
        }
        this.f15434k.add(new i(abstractC3817D, abstractC3817D2, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC3862m
    /* JADX INFO: renamed from: y */
    public boolean mo17242y(RecyclerView.AbstractC3817D abstractC3817D, int i10, int i11, int i12, int i13) {
        View view = abstractC3817D.f15255a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) abstractC3817D.f15255a.getTranslationY());
        m17234Z(abstractC3817D);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            m17340E(abstractC3817D);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f15433j.add(new j(abstractC3817D, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC3862m
    /* JADX INFO: renamed from: z */
    public boolean mo17243z(RecyclerView.AbstractC3817D abstractC3817D) {
        m17234Z(abstractC3817D);
        this.f15431h.add(abstractC3817D);
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC3817D f15470a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC3817D f15471b;

        /* JADX INFO: renamed from: c */
        public int f15472c;

        /* JADX INFO: renamed from: d */
        public int f15473d;

        /* JADX INFO: renamed from: e */
        public int f15474e;

        /* JADX INFO: renamed from: f */
        public int f15475f;

        private i(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3817D abstractC3817D2) {
            this.f15470a = abstractC3817D;
            this.f15471b = abstractC3817D2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f15470a + ", newHolder=" + this.f15471b + ", fromX=" + this.f15472c + ", fromY=" + this.f15473d + ", toX=" + this.f15474e + ", toY=" + this.f15475f + '}';
        }

        i(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3817D abstractC3817D2, int i10, int i11, int i12, int i13) {
            this(abstractC3817D, abstractC3817D2);
            this.f15472c = i10;
            this.f15473d = i11;
            this.f15474e = i12;
            this.f15475f = i13;
        }
    }
}
