package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.collection.C3487a;
import androidx.collection.C3495i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: androidx.transition.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3894k implements Cloneable {

    /* JADX INFO: renamed from: O */
    private static final Animator[] f15820O = new Animator[0];

    /* JADX INFO: renamed from: P */
    private static final int[] f15821P = {2, 1, 3, 4};

    /* JADX INFO: renamed from: Q */
    private static final AbstractC3890g f15822Q = new a();

    /* JADX INFO: renamed from: R */
    private static ThreadLocal f15823R = new ThreadLocal();

    /* JADX INFO: renamed from: A */
    private ArrayList f15824A;

    /* JADX INFO: renamed from: B */
    private f[] f15825B;

    /* JADX INFO: renamed from: L */
    private e f15835L;

    /* JADX INFO: renamed from: M */
    private C3487a f15836M;

    /* JADX INFO: renamed from: z */
    private ArrayList f15857z;

    /* JADX INFO: renamed from: a */
    private String f15838a = getClass().getName();

    /* JADX INFO: renamed from: b */
    private long f15839b = -1;

    /* JADX INFO: renamed from: c */
    long f15840c = -1;

    /* JADX INFO: renamed from: d */
    private TimeInterpolator f15841d = null;

    /* JADX INFO: renamed from: e */
    ArrayList f15842e = new ArrayList();

    /* JADX INFO: renamed from: f */
    ArrayList f15843f = new ArrayList();

    /* JADX INFO: renamed from: i */
    private ArrayList f15844i = null;

    /* JADX INFO: renamed from: n */
    private ArrayList f15845n = null;

    /* JADX INFO: renamed from: o */
    private ArrayList f15846o = null;

    /* JADX INFO: renamed from: p */
    private ArrayList f15847p = null;

    /* JADX INFO: renamed from: q */
    private ArrayList f15848q = null;

    /* JADX INFO: renamed from: r */
    private ArrayList f15849r = null;

    /* JADX INFO: renamed from: s */
    private ArrayList f15850s = null;

    /* JADX INFO: renamed from: t */
    private ArrayList f15851t = null;

    /* JADX INFO: renamed from: u */
    private ArrayList f15852u = null;

    /* JADX INFO: renamed from: v */
    private C3906w f15853v = new C3906w();

    /* JADX INFO: renamed from: w */
    private C3906w f15854w = new C3906w();

    /* JADX INFO: renamed from: x */
    C3903t f15855x = null;

    /* JADX INFO: renamed from: y */
    private int[] f15856y = f15821P;

    /* JADX INFO: renamed from: C */
    boolean f15826C = false;

    /* JADX INFO: renamed from: D */
    ArrayList f15827D = new ArrayList();

    /* JADX INFO: renamed from: E */
    private Animator[] f15828E = f15820O;

    /* JADX INFO: renamed from: F */
    int f15829F = 0;

    /* JADX INFO: renamed from: G */
    private boolean f15830G = false;

    /* JADX INFO: renamed from: H */
    boolean f15831H = false;

    /* JADX INFO: renamed from: I */
    private AbstractC3894k f15832I = null;

    /* JADX INFO: renamed from: J */
    private ArrayList f15833J = null;

    /* JADX INFO: renamed from: K */
    ArrayList f15834K = new ArrayList();

    /* JADX INFO: renamed from: N */
    private AbstractC3890g f15837N = f15822Q;

    /* JADX INFO: renamed from: androidx.transition.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3890g {
        a() {
        }

        @Override // androidx.transition.AbstractC3890g
        /* JADX INFO: renamed from: a */
        public Path mo17581a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3487a f15858a;

        b(C3487a c3487a) {
            this.f15858a = c3487a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f15858a.remove(animator);
            AbstractC3894k.this.f15827D.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC3894k.this.f15827D.add(animator);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC3894k.this.m17627q();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d {

        /* JADX INFO: renamed from: a */
        View f15861a;

        /* JADX INFO: renamed from: b */
        String f15862b;

        /* JADX INFO: renamed from: c */
        C3905v f15863c;

        /* JADX INFO: renamed from: d */
        WindowId f15864d;

        /* JADX INFO: renamed from: e */
        AbstractC3894k f15865e;

        /* JADX INFO: renamed from: f */
        Animator f15866f;

        d(View view, String str, AbstractC3894k abstractC3894k, WindowId windowId, C3905v c3905v, Animator animator) {
            this.f15861a = view;
            this.f15862b = str;
            this.f15863c = c3905v;
            this.f15864d = windowId;
            this.f15865e = abstractC3894k;
            this.f15866f = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: androidx.transition.k$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo17551a(AbstractC3894k abstractC3894k);

        /* JADX INFO: renamed from: b */
        void mo17552b(AbstractC3894k abstractC3894k);

        /* JADX INFO: renamed from: c */
        default void m17636c(AbstractC3894k abstractC3894k, boolean z10) {
            mo17553d(abstractC3894k);
        }

        /* JADX INFO: renamed from: d */
        void mo17553d(AbstractC3894k abstractC3894k);

        /* JADX INFO: renamed from: e */
        void mo17554e(AbstractC3894k abstractC3894k);

        /* JADX INFO: renamed from: f */
        default void mo17574f(AbstractC3894k abstractC3894k, boolean z10) {
            mo17551a(abstractC3894k);
        }

        /* JADX INFO: renamed from: g */
        void mo17555g(AbstractC3894k abstractC3894k);
    }

    /* JADX INFO: renamed from: androidx.transition.k$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface g {

        /* JADX INFO: renamed from: a */
        public static final g f15867a = new g() { // from class: androidx.transition.l
            @Override // androidx.transition.AbstractC3894k.g
            /* JADX INFO: renamed from: a */
            public final void mo17640a(AbstractC3894k.f fVar, AbstractC3894k abstractC3894k, boolean z10) {
                fVar.mo17574f(abstractC3894k, z10);
            }
        };

        /* JADX INFO: renamed from: b */
        public static final g f15868b = new g() { // from class: androidx.transition.m
            @Override // androidx.transition.AbstractC3894k.g
            /* JADX INFO: renamed from: a */
            public final void mo17640a(AbstractC3894k.f fVar, AbstractC3894k abstractC3894k, boolean z10) {
                fVar.m17636c(abstractC3894k, z10);
            }
        };

        /* JADX INFO: renamed from: c */
        public static final g f15869c = new g() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC3894k.g
            /* JADX INFO: renamed from: a */
            public final void mo17640a(AbstractC3894k.f fVar, AbstractC3894k abstractC3894k, boolean z10) {
                fVar.mo17554e(abstractC3894k);
            }
        };

        /* JADX INFO: renamed from: d */
        public static final g f15870d = new g() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC3894k.g
            /* JADX INFO: renamed from: a */
            public final void mo17640a(AbstractC3894k.f fVar, AbstractC3894k abstractC3894k, boolean z10) {
                fVar.mo17552b(abstractC3894k);
            }
        };

        /* JADX INFO: renamed from: e */
        public static final g f15871e = new g() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC3894k.g
            /* JADX INFO: renamed from: a */
            public final void mo17640a(AbstractC3894k.f fVar, AbstractC3894k abstractC3894k, boolean z10) {
                fVar.mo17555g(abstractC3894k);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo17640a(f fVar, AbstractC3894k abstractC3894k, boolean z10);
    }

    /* JADX INFO: renamed from: J */
    private static boolean m17585J(C3905v c3905v, C3905v c3905v2, String str) {
        Object obj = c3905v.f15888a.get(str);
        Object obj2 = c3905v2.f15888a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: K */
    private void m17586K(C3487a c3487a, C3487a c3487a2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) sparseArray.valueAt(i10);
            if (view2 != null && m17603I(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i10))) != null && m17603I(view)) {
                C3905v c3905v = (C3905v) c3487a.get(view2);
                C3905v c3905v2 = (C3905v) c3487a2.get(view);
                if (c3905v != null && c3905v2 != null) {
                    this.f15857z.add(c3905v);
                    this.f15824A.add(c3905v2);
                    c3487a.remove(view2);
                    c3487a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private void m17587L(C3487a c3487a, C3487a c3487a2) {
        C3905v c3905v;
        for (int size = c3487a.size() - 1; size >= 0; size--) {
            View view = (View) c3487a.m14196g(size);
            if (view != null && m17603I(view) && (c3905v = (C3905v) c3487a2.remove(view)) != null && m17603I(c3905v.f15889b)) {
                this.f15857z.add((C3905v) c3487a.m14198i(size));
                this.f15824A.add(c3905v);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private void m17588M(C3487a c3487a, C3487a c3487a2, C3495i c3495i, C3495i c3495i2) {
        View view;
        int iM14160l = c3495i.m14160l();
        for (int i10 = 0; i10 < iM14160l; i10++) {
            View view2 = (View) c3495i.m14161m(i10);
            if (view2 != null && m17603I(view2) && (view = (View) c3495i2.m14154d(c3495i.m14156f(i10))) != null && m17603I(view)) {
                C3905v c3905v = (C3905v) c3487a.get(view2);
                C3905v c3905v2 = (C3905v) c3487a2.get(view);
                if (c3905v != null && c3905v2 != null) {
                    this.f15857z.add(c3905v);
                    this.f15824A.add(c3905v2);
                    c3487a.remove(view2);
                    c3487a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private void m17589N(C3487a c3487a, C3487a c3487a2, C3487a c3487a3, C3487a c3487a4) {
        View view;
        int size = c3487a3.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) c3487a3.m14200k(i10);
            if (view2 != null && m17603I(view2) && (view = (View) c3487a4.get(c3487a3.m14196g(i10))) != null && m17603I(view)) {
                C3905v c3905v = (C3905v) c3487a.get(view2);
                C3905v c3905v2 = (C3905v) c3487a2.get(view);
                if (c3905v != null && c3905v2 != null) {
                    this.f15857z.add(c3905v);
                    this.f15824A.add(c3905v2);
                    c3487a.remove(view2);
                    c3487a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private void m17590O(C3906w c3906w, C3906w c3906w2) {
        C3487a c3487a = new C3487a(c3906w.f15891a);
        C3487a c3487a2 = new C3487a(c3906w2.f15891a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f15856y;
            if (i10 >= iArr.length) {
                m17593c(c3487a, c3487a2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                m17587L(c3487a, c3487a2);
            } else if (i11 == 2) {
                m17589N(c3487a, c3487a2, c3906w.f15894d, c3906w2.f15894d);
            } else if (i11 == 3) {
                m17586K(c3487a, c3487a2, c3906w.f15892b, c3906w2.f15892b);
            } else if (i11 == 4) {
                m17588M(c3487a, c3487a2, c3906w.f15893c, c3906w2.f15893c);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: P */
    private void m17591P(AbstractC3894k abstractC3894k, g gVar, boolean z10) {
        AbstractC3894k abstractC3894k2 = this.f15832I;
        if (abstractC3894k2 != null) {
            abstractC3894k2.m17591P(abstractC3894k, gVar, z10);
        }
        ArrayList arrayList = this.f15833J;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f15833J.size();
        f[] fVarArr = this.f15825B;
        if (fVarArr == null) {
            fVarArr = new f[size];
        }
        this.f15825B = null;
        f[] fVarArr2 = (f[]) this.f15833J.toArray(fVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            gVar.mo17640a(fVarArr2[i10], abstractC3894k, z10);
            fVarArr2[i10] = null;
        }
        this.f15825B = fVarArr2;
    }

    /* JADX INFO: renamed from: W */
    private void m17592W(Animator animator, C3487a c3487a) {
        if (animator != null) {
            animator.addListener(new b(c3487a));
            m17619e(animator);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m17593c(C3487a c3487a, C3487a c3487a2) {
        for (int i10 = 0; i10 < c3487a.size(); i10++) {
            C3905v c3905v = (C3905v) c3487a.m14200k(i10);
            if (m17603I(c3905v.f15889b)) {
                this.f15857z.add(c3905v);
                this.f15824A.add(null);
            }
        }
        for (int i11 = 0; i11 < c3487a2.size(); i11++) {
            C3905v c3905v2 = (C3905v) c3487a2.m14200k(i11);
            if (m17603I(c3905v2.f15889b)) {
                this.f15824A.add(c3905v2);
                this.f15857z.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m17594d(C3906w c3906w, View view, C3905v c3905v) {
        c3906w.f15891a.put(view, c3905v);
        int id = view.getId();
        if (id >= 0) {
            if (c3906w.f15892b.indexOfKey(id) >= 0) {
                c3906w.f15892b.put(id, null);
            } else {
                c3906w.f15892b.put(id, view);
            }
        }
        String strM6066F = AbstractC1618W.m6066F(view);
        if (strM6066F != null) {
            if (c3906w.f15894d.containsKey(strM6066F)) {
                c3906w.f15894d.put(strM6066F, null);
            } else {
                c3906w.f15894d.put(strM6066F, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c3906w.f15893c.m14155e(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c3906w.f15893c.m14157h(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c3906w.f15893c.m14154d(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c3906w.f15893c.m14157h(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m17595h(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f15846o;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f15847p;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f15848q;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (((Class) this.f15848q.get(i10)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C3905v c3905v = new C3905v(view);
                    if (z10) {
                        mo17544k(c3905v);
                    } else {
                        mo17541f(c3905v);
                    }
                    c3905v.f15890c.add(this);
                    mo17622j(c3905v);
                    if (z10) {
                        m17594d(this.f15853v, view, c3905v);
                    } else {
                        m17594d(this.f15854w, view, c3905v);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f15850s;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f15851t;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f15852u;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (((Class) this.f15852u.get(i11)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                m17595h(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private static C3487a m17596z() {
        C3487a c3487a = (C3487a) f15823R.get();
        if (c3487a != null) {
            return c3487a;
        }
        C3487a c3487a2 = new C3487a();
        f15823R.set(c3487a2);
        return c3487a2;
    }

    /* JADX INFO: renamed from: A */
    public long m17597A() {
        return this.f15839b;
    }

    /* JADX INFO: renamed from: B */
    public List m17598B() {
        return this.f15842e;
    }

    /* JADX INFO: renamed from: C */
    public List m17599C() {
        return this.f15844i;
    }

    /* JADX INFO: renamed from: D */
    public List m17600D() {
        return this.f15845n;
    }

    /* JADX INFO: renamed from: E */
    public List m17601E() {
        return this.f15843f;
    }

    /* JADX INFO: renamed from: F */
    public String[] mo17539F() {
        return null;
    }

    /* JADX INFO: renamed from: G */
    public C3905v m17602G(View view, boolean z10) {
        C3903t c3903t = this.f15855x;
        if (c3903t != null) {
            return c3903t.m17602G(view, z10);
        }
        return (C3905v) (z10 ? this.f15853v : this.f15854w).f15891a.get(view);
    }

    /* JADX INFO: renamed from: H */
    public boolean mo17540H(C3905v c3905v, C3905v c3905v2) {
        if (c3905v != null && c3905v2 != null) {
            String[] strArrMo17539F = mo17539F();
            if (strArrMo17539F != null) {
                for (String str : strArrMo17539F) {
                    if (m17585J(c3905v, c3905v2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c3905v.f15888a.keySet().iterator();
                while (it.hasNext()) {
                    if (m17585J(c3905v, c3905v2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    boolean m17603I(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f15846o;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f15847p;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f15848q;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((Class) this.f15848q.get(i10)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f15849r != null && AbstractC1618W.m6066F(view) != null && this.f15849r.contains(AbstractC1618W.m6066F(view))) {
            return false;
        }
        if ((this.f15842e.size() == 0 && this.f15843f.size() == 0 && (((arrayList = this.f15845n) == null || arrayList.isEmpty()) && ((arrayList2 = this.f15844i) == null || arrayList2.isEmpty()))) || this.f15842e.contains(Integer.valueOf(id)) || this.f15843f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f15844i;
        if (arrayList6 != null && arrayList6.contains(AbstractC1618W.m6066F(view))) {
            return true;
        }
        if (this.f15845n != null) {
            for (int i11 = 0; i11 < this.f15845n.size(); i11++) {
                if (((Class) this.f15845n.get(i11)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    void m17604Q(g gVar, boolean z10) {
        m17591P(this, gVar, z10);
    }

    /* JADX INFO: renamed from: R */
    public void mo17605R(View view) {
        if (this.f15831H) {
            return;
        }
        int size = this.f15827D.size();
        Animator[] animatorArr = (Animator[]) this.f15827D.toArray(this.f15828E);
        this.f15828E = f15820O;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f15828E = animatorArr;
        m17604Q(g.f15870d, false);
        this.f15830G = true;
    }

    /* JADX INFO: renamed from: S */
    void m17606S(ViewGroup viewGroup) {
        d dVar;
        this.f15857z = new ArrayList();
        this.f15824A = new ArrayList();
        m17590O(this.f15853v, this.f15854w);
        C3487a c3487aM17596z = m17596z();
        int size = c3487aM17596z.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = (Animator) c3487aM17596z.m14196g(i10);
            if (animator != null && (dVar = (d) c3487aM17596z.get(animator)) != null && dVar.f15861a != null && windowId.equals(dVar.f15864d)) {
                C3905v c3905v = dVar.f15863c;
                View view = dVar.f15861a;
                C3905v c3905vM17602G = m17602G(view, true);
                C3905v c3905vM17631u = m17631u(view, true);
                if (c3905vM17602G == null && c3905vM17631u == null) {
                    c3905vM17631u = (C3905v) this.f15854w.f15891a.get(view);
                }
                if ((c3905vM17602G != null || c3905vM17631u != null) && dVar.f15865e.mo17540H(c3905v, c3905vM17631u)) {
                    dVar.f15865e.m17635y().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        c3487aM17596z.remove(animator);
                    }
                }
            }
        }
        mo17626p(viewGroup, this.f15853v, this.f15854w, this.f15857z, this.f15824A);
        mo17610X();
    }

    /* JADX INFO: renamed from: T */
    public AbstractC3894k mo17607T(f fVar) {
        AbstractC3894k abstractC3894k;
        ArrayList arrayList = this.f15833J;
        if (arrayList != null) {
            if (!arrayList.remove(fVar) && (abstractC3894k = this.f15832I) != null) {
                abstractC3894k.mo17607T(fVar);
            }
            if (this.f15833J.size() == 0) {
                this.f15833J = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: U */
    public AbstractC3894k mo17608U(View view) {
        this.f15843f.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: V */
    public void mo17609V(View view) {
        if (this.f15830G) {
            if (!this.f15831H) {
                int size = this.f15827D.size();
                Animator[] animatorArr = (Animator[]) this.f15827D.toArray(this.f15828E);
                this.f15828E = f15820O;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f15828E = animatorArr;
                m17604Q(g.f15871e, false);
            }
            this.f15830G = false;
        }
    }

    /* JADX INFO: renamed from: X */
    protected void mo17610X() {
        m17620e0();
        C3487a c3487aM17596z = m17596z();
        for (Animator animator : this.f15834K) {
            if (c3487aM17596z.containsKey(animator)) {
                m17620e0();
                m17592W(animator, c3487aM17596z);
            }
        }
        this.f15834K.clear();
        m17627q();
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC3894k mo17611Y(long j10) {
        this.f15840c = j10;
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public void mo17612Z(e eVar) {
        this.f15835L = eVar;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3894k mo17613a(f fVar) {
        if (this.f15833J == null) {
            this.f15833J = new ArrayList();
        }
        this.f15833J.add(fVar);
        return this;
    }

    /* JADX INFO: renamed from: a0 */
    public AbstractC3894k mo17614a0(TimeInterpolator timeInterpolator) {
        this.f15841d = timeInterpolator;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC3894k mo17615b(View view) {
        this.f15843f.add(view);
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    public void mo17616b0(AbstractC3890g abstractC3890g) {
        if (abstractC3890g == null) {
            this.f15837N = f15822Q;
        } else {
            this.f15837N = abstractC3890g;
        }
    }

    protected void cancel() {
        int size = this.f15827D.size();
        Animator[] animatorArr = (Animator[]) this.f15827D.toArray(this.f15828E);
        this.f15828E = f15820O;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f15828E = animatorArr;
        m17604Q(g.f15869c, false);
    }

    /* JADX INFO: renamed from: d0 */
    public AbstractC3894k mo17618d0(long j10) {
        this.f15839b = j10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    protected void m17619e(Animator animator) {
        if (animator == null) {
            m17627q();
            return;
        }
        if (m17628r() >= 0) {
            animator.setDuration(m17628r());
        }
        if (m17597A() >= 0) {
            animator.setStartDelay(m17597A() + animator.getStartDelay());
        }
        if (m17630t() != null) {
            animator.setInterpolator(m17630t());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: renamed from: e0 */
    protected void m17620e0() {
        if (this.f15829F == 0) {
            m17604Q(g.f15867a, false);
            this.f15831H = false;
        }
        this.f15829F++;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo17541f(C3905v c3905v);

    /* JADX INFO: renamed from: f0 */
    String mo17621f0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f15840c != -1) {
            sb2.append("dur(");
            sb2.append(this.f15840c);
            sb2.append(") ");
        }
        if (this.f15839b != -1) {
            sb2.append("dly(");
            sb2.append(this.f15839b);
            sb2.append(") ");
        }
        if (this.f15841d != null) {
            sb2.append("interp(");
            sb2.append(this.f15841d);
            sb2.append(") ");
        }
        if (this.f15842e.size() > 0 || this.f15843f.size() > 0) {
            sb2.append("tgts(");
            if (this.f15842e.size() > 0) {
                for (int i10 = 0; i10 < this.f15842e.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f15842e.get(i10));
                }
            }
            if (this.f15843f.size() > 0) {
                for (int i11 = 0; i11 < this.f15843f.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f15843f.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo17544k(C3905v c3905v);

    /* JADX INFO: renamed from: l */
    void m17623l(ViewGroup viewGroup, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C3487a c3487a;
        m17624m(z10);
        if ((this.f15842e.size() > 0 || this.f15843f.size() > 0) && (((arrayList = this.f15844i) == null || arrayList.isEmpty()) && ((arrayList2 = this.f15845n) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f15842e.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f15842e.get(i10)).intValue());
                if (viewFindViewById != null) {
                    C3905v c3905v = new C3905v(viewFindViewById);
                    if (z10) {
                        mo17544k(c3905v);
                    } else {
                        mo17541f(c3905v);
                    }
                    c3905v.f15890c.add(this);
                    mo17622j(c3905v);
                    if (z10) {
                        m17594d(this.f15853v, viewFindViewById, c3905v);
                    } else {
                        m17594d(this.f15854w, viewFindViewById, c3905v);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f15843f.size(); i11++) {
                View view = (View) this.f15843f.get(i11);
                C3905v c3905v2 = new C3905v(view);
                if (z10) {
                    mo17544k(c3905v2);
                } else {
                    mo17541f(c3905v2);
                }
                c3905v2.f15890c.add(this);
                mo17622j(c3905v2);
                if (z10) {
                    m17594d(this.f15853v, view, c3905v2);
                } else {
                    m17594d(this.f15854w, view, c3905v2);
                }
            }
        } else {
            m17595h(viewGroup, z10);
        }
        if (z10 || (c3487a = this.f15836M) == null) {
            return;
        }
        int size = c3487a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add((View) this.f15853v.f15894d.remove((String) this.f15836M.m14196g(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f15853v.f15894d.put((String) this.f15836M.m14200k(i13), view2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    void m17624m(boolean z10) {
        if (z10) {
            this.f15853v.f15891a.clear();
            this.f15853v.f15892b.clear();
            this.f15853v.f15893c.m14151a();
        } else {
            this.f15854w.f15891a.clear();
            this.f15854w.f15892b.clear();
            this.f15854w.f15893c.m14151a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: n */
    public AbstractC3894k clone() {
        try {
            AbstractC3894k abstractC3894k = (AbstractC3894k) super.clone();
            abstractC3894k.f15834K = new ArrayList();
            abstractC3894k.f15853v = new C3906w();
            abstractC3894k.f15854w = new C3906w();
            abstractC3894k.f15857z = null;
            abstractC3894k.f15824A = null;
            abstractC3894k.f15832I = this;
            abstractC3894k.f15833J = null;
            return abstractC3894k;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public Animator mo17548o(ViewGroup viewGroup, C3905v c3905v, C3905v c3905v2) {
        return null;
    }

    /* JADX INFO: renamed from: p */
    void mo17626p(ViewGroup viewGroup, C3906w c3906w, C3906w c3906w2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        C3905v c3905v;
        View view2;
        Animator animator2;
        C3487a c3487aM17596z = m17596z();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        m17635y().getClass();
        for (int i10 = 0; i10 < size; i10++) {
            C3905v c3905v2 = (C3905v) arrayList.get(i10);
            C3905v c3905v3 = (C3905v) arrayList2.get(i10);
            if (c3905v2 != null && !c3905v2.f15890c.contains(this)) {
                c3905v2 = null;
            }
            if (c3905v3 != null && !c3905v3.f15890c.contains(this)) {
                c3905v3 = null;
            }
            if ((c3905v2 != null || c3905v3 != null) && (c3905v2 == null || c3905v3 == null || mo17540H(c3905v2, c3905v3))) {
                Animator animatorMo17548o = mo17548o(viewGroup, c3905v2, c3905v3);
                if (animatorMo17548o != null) {
                    if (c3905v3 != null) {
                        View view3 = c3905v3.f15889b;
                        String[] strArrMo17539F = mo17539F();
                        if (strArrMo17539F != null && strArrMo17539F.length > 0) {
                            c3905v = new C3905v(view3);
                            C3905v c3905v4 = (C3905v) c3906w2.f15891a.get(view3);
                            if (c3905v4 != null) {
                                int i11 = 0;
                                while (i11 < strArrMo17539F.length) {
                                    Map map = c3905v.f15888a;
                                    String[] strArr = strArrMo17539F;
                                    String str = strArr[i11];
                                    map.put(str, c3905v4.f15888a.get(str));
                                    i11++;
                                    strArrMo17539F = strArr;
                                }
                            }
                            int size2 = c3487aM17596z.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorMo17548o;
                                    break;
                                }
                                d dVar = (d) c3487aM17596z.get((Animator) c3487aM17596z.m14196g(i12));
                                if (dVar.f15863c != null && dVar.f15861a == view3) {
                                    view2 = view3;
                                    if (dVar.f15862b.equals(m17632v()) && dVar.f15863c.equals(c3905v)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i12++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorMo17548o;
                            c3905v = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = c3905v2.f15889b;
                        animator = animatorMo17548o;
                        c3905v = null;
                    }
                    if (animator != null) {
                        c3487aM17596z.put(animator, new d(view, m17632v(), this, viewGroup.getWindowId(), c3905v, animator));
                        this.f15834K.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                d dVar2 = (d) c3487aM17596z.get((Animator) this.f15834K.get(sparseIntArray.keyAt(i13)));
                dVar2.f15866f.setStartDelay((((long) sparseIntArray.valueAt(i13)) - Long.MAX_VALUE) + dVar2.f15866f.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    protected void m17627q() {
        int i10 = this.f15829F - 1;
        this.f15829F = i10;
        if (i10 == 0) {
            m17604Q(g.f15868b, false);
            for (int i11 = 0; i11 < this.f15853v.f15893c.m14160l(); i11++) {
                View view = (View) this.f15853v.f15893c.m14161m(i11);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f15854w.f15893c.m14160l(); i12++) {
                View view2 = (View) this.f15854w.f15893c.m14161m(i12);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f15831H = true;
        }
    }

    /* JADX INFO: renamed from: r */
    public long m17628r() {
        return this.f15840c;
    }

    /* JADX INFO: renamed from: s */
    public e m17629s() {
        return this.f15835L;
    }

    /* JADX INFO: renamed from: t */
    public TimeInterpolator m17630t() {
        return this.f15841d;
    }

    public String toString() {
        return mo17621f0("");
    }

    /* JADX INFO: renamed from: u */
    C3905v m17631u(View view, boolean z10) {
        C3903t c3903t = this.f15855x;
        if (c3903t != null) {
            return c3903t.m17631u(view, z10);
        }
        ArrayList arrayList = z10 ? this.f15857z : this.f15824A;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            C3905v c3905v = (C3905v) arrayList.get(i10);
            if (c3905v == null) {
                return null;
            }
            if (c3905v.f15889b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (C3905v) (z10 ? this.f15824A : this.f15857z).get(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public String m17632v() {
        return this.f15838a;
    }

    /* JADX INFO: renamed from: w */
    public AbstractC3890g m17633w() {
        return this.f15837N;
    }

    /* JADX INFO: renamed from: x */
    public AbstractC3902s m17634x() {
        return null;
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC3894k m17635y() {
        C3903t c3903t = this.f15855x;
        return c3903t != null ? c3903t.m17635y() : this;
    }

    /* JADX INFO: renamed from: c0 */
    public void mo17617c0(AbstractC3902s abstractC3902s) {
    }

    /* JADX INFO: renamed from: j */
    void mo17622j(C3905v c3905v) {
    }
}
