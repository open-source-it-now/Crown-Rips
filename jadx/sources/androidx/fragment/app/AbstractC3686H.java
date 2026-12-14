package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p096I.C0899d;
import p156N.AbstractC1618W;
import p156N.ViewTreeObserverOnPreDrawListenerC1599I;

/* JADX INFO: renamed from: androidx.fragment.app.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3686H {

    /* JADX INFO: renamed from: androidx.fragment.app.H$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f14614a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f14615b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ArrayList f14616c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f14617d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ArrayList f14618e;

        a(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f14614a = i10;
            this.f14615b = arrayList;
            this.f14616c = arrayList2;
            this.f14617d = arrayList3;
            this.f14618e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < this.f14614a; i10++) {
                AbstractC1618W.m6134x0((View) this.f14615b.get(i10), (String) this.f14616c.get(i10));
                AbstractC1618W.m6134x0((View) this.f14617d.get(i10), (String) this.f14618e.get(i10));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected static void m15862d(List list, View view) {
        int size = list.size();
        if (m15863g(list, view, size)) {
            return;
        }
        if (AbstractC1618W.m6066F(view) != null) {
            list.add(view);
        }
        for (int i10 = size; i10 < list.size(); i10++) {
            View view2 = (View) list.get(i10);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (!m15863g(list, childAt, size) && AbstractC1618W.m6066F(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m15863g(List list, View view, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (list.get(i11) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    protected static boolean m15864i(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15844a(Object obj, View view);

    /* JADX INFO: renamed from: b */
    public abstract void mo15845b(Object obj, ArrayList arrayList);

    /* JADX INFO: renamed from: c */
    public abstract void mo15846c(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo15847e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Object mo15848f(Object obj);

    /* JADX INFO: renamed from: h */
    protected void m15865h(View view, Rect rect) {
        if (AbstractC1618W.m6074N(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo15849j(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: k */
    public abstract Object mo15850k(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: l */
    ArrayList m15866l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) arrayList.get(i10);
            arrayList2.add(AbstractC1618W.m6066F(view));
            AbstractC1618W.m6134x0(view, null);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo15851m(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: n */
    public abstract void mo15852n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    /* JADX INFO: renamed from: o */
    public abstract void mo15853o(Object obj, Rect rect);

    /* JADX INFO: renamed from: p */
    public abstract void mo15854p(Object obj, View view);

    /* JADX INFO: renamed from: q */
    public abstract void mo15855q(Fragment fragment, Object obj, C0899d c0899d, Runnable runnable);

    /* JADX INFO: renamed from: r */
    void m15867r(View view, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Map map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) arrayList.get(i10);
            String strM6066F = AbstractC1618W.m6066F(view2);
            arrayList4.add(strM6066F);
            if (strM6066F != null) {
                AbstractC1618W.m6134x0(view2, null);
                String str = (String) map.get(strM6066F);
                for (int i11 = 0; i11 < size; i11++) {
                    if (str.equals(arrayList3.get(i11))) {
                        AbstractC1618W.m6134x0((View) arrayList2.get(i11), strM6066F);
                        break;
                    }
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC1599I.m6002a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo15856s(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: t */
    public abstract void mo15857t(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* JADX INFO: renamed from: u */
    public abstract Object mo15858u(Object obj);
}
