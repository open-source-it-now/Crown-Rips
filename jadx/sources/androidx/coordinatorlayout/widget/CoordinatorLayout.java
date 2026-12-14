package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.imageutils.JfifUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p036D.AbstractC0428a;
import p144M.AbstractC1451b;
import p144M.C1454e;
import p144M.InterfaceC1453d;
import p156N.AbstractC1618W;
import p156N.AbstractC1656r;
import p156N.C1591E;
import p156N.C1669x0;
import p156N.InterfaceC1587C;
import p156N.InterfaceC1589D;
import p156N.InterfaceC1593F;
import p204R.AbstractC2105a;
import p601x.AbstractC9316a;
import p601x.AbstractC9317b;
import p601x.AbstractC9318c;
import p627z.AbstractC9471b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC1587C, InterfaceC1589D {

    /* JADX INFO: renamed from: A */
    static final String f13818A;

    /* JADX INFO: renamed from: B */
    static final Class[] f13819B;

    /* JADX INFO: renamed from: C */
    static final ThreadLocal f13820C;

    /* JADX INFO: renamed from: D */
    static final Comparator f13821D;

    /* JADX INFO: renamed from: E */
    private static final InterfaceC1453d f13822E;

    /* JADX INFO: renamed from: a */
    private final List f13823a;

    /* JADX INFO: renamed from: b */
    private final C3533a f13824b;

    /* JADX INFO: renamed from: c */
    private final List f13825c;

    /* JADX INFO: renamed from: d */
    private final List f13826d;

    /* JADX INFO: renamed from: e */
    private Paint f13827e;

    /* JADX INFO: renamed from: f */
    private final int[] f13828f;

    /* JADX INFO: renamed from: i */
    private final int[] f13829i;

    /* JADX INFO: renamed from: n */
    private boolean f13830n;

    /* JADX INFO: renamed from: o */
    private boolean f13831o;

    /* JADX INFO: renamed from: p */
    private int[] f13832p;

    /* JADX INFO: renamed from: q */
    private View f13833q;

    /* JADX INFO: renamed from: r */
    private View f13834r;

    /* JADX INFO: renamed from: s */
    private ViewTreeObserverOnPreDrawListenerC3530f f13835s;

    /* JADX INFO: renamed from: t */
    private boolean f13836t;

    /* JADX INFO: renamed from: u */
    private C1669x0 f13837u;

    /* JADX INFO: renamed from: v */
    private boolean f13838v;

    /* JADX INFO: renamed from: w */
    private Drawable f13839w;

    /* JADX INFO: renamed from: x */
    ViewGroup.OnHierarchyChangeListener f13840x;

    /* JADX INFO: renamed from: y */
    private InterfaceC1593F f13841y;

    /* JADX INFO: renamed from: z */
    private final C1591E f13842z;

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3525a implements InterfaceC1593F {
        C3525a() {
        }

        @Override // p156N.InterfaceC1593F
        /* JADX INFO: renamed from: a */
        public C1669x0 mo1123a(View view, C1669x0 c1669x0) {
            return CoordinatorLayout.this.m14358U(c1669x0);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3526b {
        public AbstractC3526b() {
        }

        /* JADX INFO: renamed from: A */
        public boolean mo14371A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            if (i11 == 0) {
                return m14400z(coordinatorLayout, view, view2, view3, i10);
            }
            return false;
        }

        /* JADX INFO: renamed from: C */
        public void mo14373C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            if (i10 == 0) {
                m14372B(coordinatorLayout, view, view2);
            }
        }

        /* JADX INFO: renamed from: D */
        public boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: a */
        public boolean m14375a(CoordinatorLayout coordinatorLayout, View view) {
            return m14378d(coordinatorLayout, view) > 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo14376b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public int m14377c(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        /* JADX INFO: renamed from: d */
        public float m14378d(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: e */
        public boolean mo14379e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: h */
        public boolean mo14382h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: k */
        public boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: l */
        public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return false;
        }

        /* JADX INFO: renamed from: m */
        public boolean mo14387m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return false;
        }

        /* JADX INFO: renamed from: n */
        public boolean m14388n(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: o */
        public boolean mo14389o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
            return false;
        }

        /* JADX INFO: renamed from: q */
        public void mo14391q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            if (i12 == 0) {
                m14390p(coordinatorLayout, view, view2, i10, i11, iArr);
            }
        }

        /* JADX INFO: renamed from: s */
        public void m14393s(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                m14392r(coordinatorLayout, view, view2, i10, i11, i12, i13);
            }
        }

        /* JADX INFO: renamed from: t */
        public void mo14394t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            m14393s(coordinatorLayout, view, view2, i10, i11, i12, i13, i14);
        }

        /* JADX INFO: renamed from: v */
        public void m14396v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            if (i11 == 0) {
                m14395u(coordinatorLayout, view, view2, view3, i10);
            }
        }

        /* JADX INFO: renamed from: w */
        public boolean mo14397w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: y */
        public Parcelable mo14399y(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        /* JADX INFO: renamed from: z */
        public boolean m14400z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10) {
            return false;
        }

        public AbstractC3526b(Context context, AttributeSet attributeSet) {
        }

        /* JADX INFO: renamed from: p */
        public void m14390p(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr) {
        }

        /* JADX INFO: renamed from: u */
        public void m14395u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10) {
        }

        /* JADX INFO: renamed from: r */
        public void m14392r(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13) {
        }

        /* JADX INFO: renamed from: g */
        public void mo14381g(C3529e c3529e) {
        }

        /* JADX INFO: renamed from: j */
        public void mo14384j() {
        }

        /* JADX INFO: renamed from: B */
        public void m14372B(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: f */
        public C1669x0 m14380f(CoordinatorLayout coordinatorLayout, View view, C1669x0 c1669x0) {
            return c1669x0;
        }

        /* JADX INFO: renamed from: i */
        public void mo14383i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: x */
        public void mo14398x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC3527c {
        Class value();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class ViewGroupOnHierarchyChangeListenerC3528d implements ViewGroup.OnHierarchyChangeListener {
        ViewGroupOnHierarchyChangeListenerC3528d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f13840x;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m14353F(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f13840x;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewTreeObserverOnPreDrawListenerC3530f implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC3530f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m14353F(0);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3532h implements Comparator {
        C3532h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM6070J = AbstractC1618W.m6070J(view);
            float fM6070J2 = AbstractC1618W.m6070J(view2);
            if (fM6070J > fM6070J2) {
                return -1;
            }
            return fM6070J < fM6070J2 ? 1 : 0;
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        f13818A = r10 != null ? r10.getName() : null;
        f13821D = new C3532h();
        f13819B = new Class[]{Context.class, AttributeSet.class};
        f13820C = new ThreadLocal();
        f13822E = new C1454e(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC9316a.f34935a);
    }

    /* JADX INFO: renamed from: A */
    private void m14329A(View view, int i10) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        Rect rectM14344a = m14344a();
        rectM14344a.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c3529e).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
        if (this.f13837u != null && AbstractC1618W.m6125t(this) && !AbstractC1618W.m6125t(view)) {
            rectM14344a.left += this.f13837u.m6404j();
            rectM14344a.top += this.f13837u.m6406l();
            rectM14344a.right -= this.f13837u.m6405k();
            rectM14344a.bottom -= this.f13837u.m6403i();
        }
        Rect rectM14344a2 = m14344a();
        AbstractC1656r.m6369a(m14339Q(c3529e.f13847c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM14344a, rectM14344a2, i10);
        view.layout(rectM14344a2.left, rectM14344a2.top, rectM14344a2.right, rectM14344a2.bottom);
        m14336M(rectM14344a);
        m14336M(rectM14344a2);
    }

    /* JADX INFO: renamed from: B */
    private void m14330B(View view, View view2, int i10) {
        Rect rectM14344a = m14344a();
        Rect rectM14344a2 = m14344a();
        try {
            m14366r(view2, rectM14344a);
            m14367s(view, i10, rectM14344a, rectM14344a2);
            view.layout(rectM14344a2.left, rectM14344a2.top, rectM14344a2.right, rectM14344a2.bottom);
        } finally {
            m14336M(rectM14344a);
            m14336M(rectM14344a2);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m14331C(View view, int i10, int i11) {
        int i12;
        C3529e c3529e = (C3529e) view.getLayoutParams();
        int iM6370b = AbstractC1656r.m6370b(m14340R(c3529e.f13847c), i11);
        int i13 = iM6370b & 7;
        int i14 = iM6370b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int iM14349u = m14349u(i10) - measuredWidth;
        if (i13 == 1) {
            iM14349u += measuredWidth / 2;
        } else if (i13 == 5) {
            iM14349u += measuredWidth;
        }
        if (i14 != 16) {
            i12 = i14 != 80 ? 0 : measuredHeight;
        } else {
            i12 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin, Math.min(iM14349u, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c3529e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: D */
    private void m14332D(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (AbstractC1618W.m6075O(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C3529e c3529e = (C3529e) view.getLayoutParams();
            AbstractC3526b abstractC3526bM14408e = c3529e.m14408e();
            Rect rectM14344a = m14344a();
            Rect rectM14344a2 = m14344a();
            rectM14344a2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC3526bM14408e == null || !abstractC3526bM14408e.mo14376b(this, view, rectM14344a)) {
                rectM14344a.set(rectM14344a2);
            } else if (!rectM14344a2.contains(rectM14344a)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM14344a.toShortString() + " | Bounds:" + rectM14344a2.toShortString());
            }
            m14336M(rectM14344a2);
            if (rectM14344a.isEmpty()) {
                m14336M(rectM14344a);
                return;
            }
            int iM6370b = AbstractC1656r.m6370b(c3529e.f13852h, i10);
            boolean z12 = true;
            if ((iM6370b & 48) != 48 || (i15 = (rectM14344a.top - ((ViewGroup.MarginLayoutParams) c3529e).topMargin) - c3529e.f13854j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                m14342T(view, i16 - i15);
                z10 = true;
            }
            if ((iM6370b & 80) == 80 && (height = ((getHeight() - rectM14344a.bottom) - ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin) + c3529e.f13854j) < (i14 = rect.bottom)) {
                m14342T(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                m14342T(view, 0);
            }
            if ((iM6370b & 3) != 3 || (i12 = (rectM14344a.left - ((ViewGroup.MarginLayoutParams) c3529e).leftMargin) - c3529e.f13853i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                m14341S(view, i13 - i12);
                z11 = true;
            }
            if ((iM6370b & 5) != 5 || (width = ((getWidth() - rectM14344a.right) - ((ViewGroup.MarginLayoutParams) c3529e).rightMargin) + c3529e.f13853i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                m14341S(view, width - i11);
            }
            if (!z12) {
                m14341S(view, 0);
            }
            m14336M(rectM14344a);
        }
    }

    /* JADX INFO: renamed from: I */
    static AbstractC3526b m14333I(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f13818A;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f13820C;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f13819B);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (AbstractC3526b) constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e10);
        }
    }

    /* JADX INFO: renamed from: J */
    private boolean m14334J(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f13825c;
        m14350x(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo14385k = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) list.get(i11);
            C3529e c3529e = (C3529e) view.getLayoutParams();
            AbstractC3526b abstractC3526bM14408e = c3529e.m14408e();
            if (!(zMo14385k || z10) || actionMasked == 0) {
                if (!zMo14385k && abstractC3526bM14408e != null) {
                    if (i10 == 0) {
                        zMo14385k = abstractC3526bM14408e.mo14385k(this, view, motionEvent);
                    } else if (i10 == 1) {
                        zMo14385k = abstractC3526bM14408e.mo14374D(this, view, motionEvent);
                    }
                    if (zMo14385k) {
                        this.f13833q = view;
                    }
                }
                boolean zM14406c = c3529e.m14406c();
                boolean zM14411h = c3529e.m14411h(this, view);
                z10 = zM14411h && !zM14406c;
                if (zM14411h && !z10) {
                    break;
                }
            } else if (abstractC3526bM14408e != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i10 == 0) {
                    abstractC3526bM14408e.mo14385k(this, view, motionEventObtain);
                } else if (i10 == 1) {
                    abstractC3526bM14408e.mo14374D(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo14385k;
    }

    /* JADX INFO: renamed from: K */
    private void m14335K() {
        this.f13823a.clear();
        this.f13824b.m14429c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C3529e c3529eM14369w = m14369w(childAt);
            c3529eM14369w.m14407d(this, childAt);
            this.f13824b.m14428b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (c3529eM14369w.m14405b(this, childAt, childAt2)) {
                        if (!this.f13824b.m14430d(childAt2)) {
                            this.f13824b.m14428b(childAt2);
                        }
                        this.f13824b.m14427a(childAt2, childAt);
                    }
                }
            }
        }
        this.f13823a.addAll(this.f13824b.m14432h());
        Collections.reverse(this.f13823a);
    }

    /* JADX INFO: renamed from: M */
    private static void m14336M(Rect rect) {
        rect.setEmpty();
        f13822E.mo4846a(rect);
    }

    /* JADX INFO: renamed from: O */
    private void m14337O(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            AbstractC3526b abstractC3526bM14408e = ((C3529e) childAt.getLayoutParams()).m14408e();
            if (abstractC3526bM14408e != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z10) {
                    abstractC3526bM14408e.mo14385k(this, childAt, motionEventObtain);
                } else {
                    abstractC3526bM14408e.mo14374D(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((C3529e) getChildAt(i11).getLayoutParams()).m14415l();
        }
        this.f13833q = null;
        this.f13830n = false;
    }

    /* JADX INFO: renamed from: P */
    private static int m14338P(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    /* JADX INFO: renamed from: Q */
    private static int m14339Q(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        return (i10 & 112) == 0 ? i10 | 48 : i10;
    }

    /* JADX INFO: renamed from: R */
    private static int m14340R(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    /* JADX INFO: renamed from: S */
    private void m14341S(View view, int i10) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        int i11 = c3529e.f13853i;
        if (i11 != i10) {
            AbstractC1618W.m6079S(view, i10 - i11);
            c3529e.f13853i = i10;
        }
    }

    /* JADX INFO: renamed from: T */
    private void m14342T(View view, int i10) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        int i11 = c3529e.f13854j;
        if (i11 != i10) {
            AbstractC1618W.m6080T(view, i10 - i11);
            c3529e.f13854j = i10;
        }
    }

    /* JADX INFO: renamed from: V */
    private void m14343V() {
        if (!AbstractC1618W.m6125t(this)) {
            AbstractC1618W.m6128u0(this, null);
            return;
        }
        if (this.f13841y == null) {
            this.f13841y = new C3525a();
        }
        AbstractC1618W.m6128u0(this, this.f13841y);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: renamed from: a */
    private static Rect m14344a() {
        Rect rect = (Rect) f13822E.mo4847b();
        return rect == null ? new Rect() : rect;
    }

    /* JADX INFO: renamed from: c */
    private static int m14345c(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    /* JADX INFO: renamed from: d */
    private void m14346d(C3529e c3529e, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) c3529e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    /* JADX INFO: renamed from: e */
    private C1669x0 m14347e(C1669x0 c1669x0) {
        AbstractC3526b abstractC3526bM14408e;
        if (c1669x0.m6408o()) {
            return c1669x0;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (AbstractC1618W.m6125t(childAt) && (abstractC3526bM14408e = ((C3529e) childAt.getLayoutParams()).m14408e()) != null) {
                c1669x0 = abstractC3526bM14408e.m14380f(this, childAt, c1669x0);
                if (c1669x0.m6408o()) {
                    return c1669x0;
                }
            }
        }
        return c1669x0;
    }

    /* JADX INFO: renamed from: t */
    private void m14348t(View view, int i10, Rect rect, Rect rect2, C3529e c3529e, int i11, int i12) {
        int iWidth;
        int iHeight;
        int iM6370b = AbstractC1656r.m6370b(m14338P(c3529e.f13847c), i10);
        int iM6370b2 = AbstractC1656r.m6370b(m14339Q(c3529e.f13848d), i10);
        int i13 = iM6370b & 7;
        int i14 = iM6370b & 112;
        int i15 = iM6370b2 & 7;
        int i16 = iM6370b2 & 112;
        if (i15 != 1) {
            iWidth = i15 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i16 != 16) {
            iHeight = i16 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i13 == 1) {
            iWidth -= i11 / 2;
        } else if (i13 != 5) {
            iWidth -= i11;
        }
        if (i14 == 16) {
            iHeight -= i12 / 2;
        } else if (i14 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    /* JADX INFO: renamed from: u */
    private int m14349u(int i10) {
        int[] iArr = this.f13832p;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: x */
    private void m14350x(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator comparator = f13821D;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m14351y(View view) {
        return this.f13824b.m14433i(view);
    }

    /* JADX INFO: renamed from: E */
    void m14352E(View view, int i10) {
        AbstractC3526b abstractC3526bM14408e;
        C3529e c3529e = (C3529e) view.getLayoutParams();
        if (c3529e.f13855k != null) {
            Rect rectM14344a = m14344a();
            Rect rectM14344a2 = m14344a();
            Rect rectM14344a3 = m14344a();
            m14366r(c3529e.f13855k, rectM14344a);
            m14364p(view, false, rectM14344a2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m14348t(view, i10, rectM14344a, rectM14344a3, c3529e, measuredWidth, measuredHeight);
            boolean z10 = (rectM14344a3.left == rectM14344a2.left && rectM14344a3.top == rectM14344a2.top) ? false : true;
            m14346d(c3529e, rectM14344a3, measuredWidth, measuredHeight);
            int i11 = rectM14344a3.left - rectM14344a2.left;
            int i12 = rectM14344a3.top - rectM14344a2.top;
            if (i11 != 0) {
                AbstractC1618W.m6079S(view, i11);
            }
            if (i12 != 0) {
                AbstractC1618W.m6080T(view, i12);
            }
            if (z10 && (abstractC3526bM14408e = c3529e.m14408e()) != null) {
                abstractC3526bM14408e.mo14382h(this, view, c3529e.f13855k);
            }
            m14336M(rectM14344a);
            m14336M(rectM14344a2);
            m14336M(rectM14344a3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX INFO: renamed from: F */
    final void m14353F(int i10) {
        int i11;
        AbstractC3526b abstractC3526bM14408e;
        boolean zMo14382h;
        int iM6131w = AbstractC1618W.m6131w(this);
        int size = this.f13823a.size();
        Rect rectM14344a = m14344a();
        Rect rectM14344a2 = m14344a();
        Rect rectM14344a3 = m14344a();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) this.f13823a.get(i12);
            C3529e c3529e = (C3529e) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (c3529e.f13856l == ((View) this.f13823a.get(i13))) {
                        m14352E(view, iM6131w);
                    }
                }
                m14364p(view, true, rectM14344a2);
                if (c3529e.f13851g != 0 && !rectM14344a2.isEmpty()) {
                    int iM6370b = AbstractC1656r.m6370b(c3529e.f13851g, iM6131w);
                    int i14 = iM6370b & 112;
                    if (i14 == 48) {
                        rectM14344a.top = Math.max(rectM14344a.top, rectM14344a2.bottom);
                    } else if (i14 == 80) {
                        rectM14344a.bottom = Math.max(rectM14344a.bottom, getHeight() - rectM14344a2.top);
                    }
                    int i15 = iM6370b & 7;
                    if (i15 == 3) {
                        rectM14344a.left = Math.max(rectM14344a.left, rectM14344a2.right);
                    } else if (i15 == 5) {
                        rectM14344a.right = Math.max(rectM14344a.right, getWidth() - rectM14344a2.left);
                    }
                }
                if (c3529e.f13852h != 0 && view.getVisibility() == 0) {
                    m14332D(view, rectM14344a, iM6131w);
                }
                if (i10 != 2) {
                    m14368v(view, rectM14344a3);
                    if (!rectM14344a3.equals(rectM14344a2)) {
                        m14356L(view, rectM14344a2);
                        for (i11 = i12 + 1; i11 < size; i11++) {
                            View view2 = (View) this.f13823a.get(i11);
                            C3529e c3529e2 = (C3529e) view2.getLayoutParams();
                            abstractC3526bM14408e = c3529e2.m14408e();
                            if (abstractC3526bM14408e == null && abstractC3526bM14408e.mo14379e(this, view2, view)) {
                                if (i10 == 0 && c3529e2.m14409f()) {
                                    c3529e2.m14413j();
                                } else {
                                    if (i10 != 2) {
                                        zMo14382h = abstractC3526bM14408e.mo14382h(this, view2, view);
                                    } else {
                                        abstractC3526bM14408e.mo14383i(this, view2, view);
                                        zMo14382h = true;
                                    }
                                    if (i10 == 1) {
                                        c3529e2.m14417o(zMo14382h);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i11 < size) {
                        View view3 = (View) this.f13823a.get(i11);
                        C3529e c3529e3 = (C3529e) view3.getLayoutParams();
                        abstractC3526bM14408e = c3529e3.m14408e();
                        if (abstractC3526bM14408e == null) {
                        }
                    }
                }
            }
        }
        m14336M(rectM14344a);
        m14336M(rectM14344a2);
        m14336M(rectM14344a3);
    }

    /* JADX INFO: renamed from: G */
    public void m14354G(View view, int i10) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        if (c3529e.m14404a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c3529e.f13855k;
        if (view2 != null) {
            m14330B(view, view2, i10);
            return;
        }
        int i11 = c3529e.f13849e;
        if (i11 >= 0) {
            m14331C(view, i11, i10);
        } else {
            m14329A(view, i10);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m14355H(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: L */
    void m14356L(View view, Rect rect) {
        ((C3529e) view.getLayoutParams()).m14418p(rect);
    }

    /* JADX INFO: renamed from: N */
    void m14357N() {
        if (this.f13831o && this.f13835s != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f13835s);
        }
        this.f13836t = false;
    }

    /* JADX INFO: renamed from: U */
    final C1669x0 m14358U(C1669x0 c1669x0) {
        if (AbstractC1451b.m5365a(this.f13837u, c1669x0)) {
            return c1669x0;
        }
        this.f13837u = c1669x0;
        boolean z10 = false;
        boolean z11 = c1669x0 != null && c1669x0.m6406l() > 0;
        this.f13838v = z11;
        if (!z11 && getBackground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        C1669x0 c1669x0M14347e = m14347e(c1669x0);
        requestLayout();
        return c1669x0M14347e;
    }

    /* JADX INFO: renamed from: b */
    void m14359b() {
        if (this.f13831o) {
            if (this.f13835s == null) {
                this.f13835s = new ViewTreeObserverOnPreDrawListenerC3530f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f13835s);
        }
        this.f13836t = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3529e) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        AbstractC3526b abstractC3526b = c3529e.f13845a;
        if (abstractC3526b != null) {
            float fM14378d = abstractC3526b.m14378d(this, view);
            if (fM14378d > 0.0f) {
                if (this.f13827e == null) {
                    this.f13827e = new Paint();
                }
                this.f13827e.setColor(c3529e.f13845a.m14377c(this, view));
                this.f13827e.setAlpha(m14345c(Math.round(fM14378d * 255.0f), 0, JfifUtil.MARKER_FIRST_BYTE));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f13827e);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f13839w;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: f */
    void m14360f() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m14351y(getChildAt(i10))) {
                z10 = true;
                break;
            }
        }
        if (z10 != this.f13836t) {
            if (z10) {
                m14359b();
            } else {
                m14357N();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C3529e generateDefaultLayoutParams() {
        return new C3529e(-2, -2);
    }

    final List<View> getDependencySortedChildren() {
        m14335K();
        return Collections.unmodifiableList(this.f13823a);
    }

    public final C1669x0 getLastWindowInsets() {
        return this.f13837u;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f13842z.m5991a();
    }

    public Drawable getStatusBarBackground() {
        return this.f13839w;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C3529e generateLayoutParams(AttributeSet attributeSet) {
        return new C3529e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C3529e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C3529e) {
            return new C3529e((C3529e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3529e((ViewGroup.MarginLayoutParams) layoutParams) : new C3529e(layoutParams);
    }

    @Override // p156N.InterfaceC1589D
    /* JADX INFO: renamed from: j */
    public void mo5989j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        AbstractC3526b abstractC3526bM14408e;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C3529e c3529e = (C3529e) childAt.getLayoutParams();
                if (c3529e.m14412i(i14) && (abstractC3526bM14408e = c3529e.m14408e()) != null) {
                    int[] iArr2 = this.f13828f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC3526bM14408e.mo14394t(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f13828f;
                    iMax = i12 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f13828f;
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            m14353F(1);
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: k */
    public void mo5983k(View view, int i10, int i11, int i12, int i13, int i14) {
        mo5989j(view, i10, i11, i12, i13, 0, this.f13829i);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: l */
    public boolean mo5984l(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C3529e c3529e = (C3529e) childAt.getLayoutParams();
                AbstractC3526b abstractC3526bM14408e = c3529e.m14408e();
                if (abstractC3526bM14408e != null) {
                    boolean zMo14371A = abstractC3526bM14408e.mo14371A(this, childAt, view, view2, i10, i11);
                    z10 |= zMo14371A;
                    c3529e.m14419q(i11, zMo14371A);
                } else {
                    c3529e.m14419q(i11, false);
                }
            }
        }
        return z10;
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: m */
    public void mo5985m(View view, View view2, int i10, int i11) {
        AbstractC3526b abstractC3526bM14408e;
        CoordinatorLayout coordinatorLayout;
        View view3;
        View view4;
        int i12;
        int i13;
        this.f13842z.m5993c(view, view2, i10, i11);
        this.f13834r = view2;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = this.getChildAt(i14);
            C3529e c3529e = (C3529e) childAt.getLayoutParams();
            if (c3529e.m14412i(i11) && (abstractC3526bM14408e = c3529e.m14408e()) != null) {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
                abstractC3526bM14408e.m14396v(coordinatorLayout, childAt, view3, view4, i12, i13);
            } else {
                coordinatorLayout = this;
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
            }
            i14++;
            this = coordinatorLayout;
            view = view3;
            view2 = view4;
            i10 = i12;
            i11 = i13;
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: n */
    public void mo5986n(View view, int i10) {
        this.f13842z.m5995e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C3529e c3529e = (C3529e) childAt.getLayoutParams();
            if (c3529e.m14412i(i10)) {
                AbstractC3526b abstractC3526bM14408e = c3529e.m14408e();
                if (abstractC3526bM14408e != null) {
                    abstractC3526bM14408e.mo14373C(this, childAt, view, i10);
                }
                c3529e.m14414k(i10);
                c3529e.m14413j();
            }
        }
        this.f13834r = null;
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: o */
    public void mo5987o(View view, int i10, int i11, int[] iArr, int i12) {
        AbstractC3526b abstractC3526bM14408e;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C3529e c3529e = (C3529e) childAt.getLayoutParams();
                if (c3529e.m14412i(i12) && (abstractC3526bM14408e = c3529e.m14408e()) != null) {
                    int[] iArr2 = this.f13828f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC3526bM14408e.mo14391q(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f13828f;
                    iMax = i10 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f13828f;
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            m14353F(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m14337O(false);
        if (this.f13836t) {
            if (this.f13835s == null) {
                this.f13835s = new ViewTreeObserverOnPreDrawListenerC3530f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f13835s);
        }
        if (this.f13837u == null && AbstractC1618W.m6125t(this)) {
            AbstractC1618W.m6098f0(this);
        }
        this.f13831o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m14337O(false);
        if (this.f13836t && this.f13835s != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f13835s);
        }
        View view = this.f13834r;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f13831o = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f13838v || this.f13839w == null) {
            return;
        }
        C1669x0 c1669x0 = this.f13837u;
        int iM6406l = c1669x0 != null ? c1669x0.m6406l() : 0;
        if (iM6406l > 0) {
            this.f13839w.setBounds(0, 0, getWidth(), iM6406l);
            this.f13839w.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m14337O(true);
        }
        boolean zM14334J = m14334J(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM14334J;
        }
        m14337O(true);
        return zM14334J;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AbstractC3526b abstractC3526bM14408e;
        int iM6131w = AbstractC1618W.m6131w(this);
        int size = this.f13823a.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) this.f13823a.get(i14);
            if (view.getVisibility() != 8 && ((abstractC3526bM14408e = ((C3529e) view.getLayoutParams()).m14408e()) == null || !abstractC3526bM14408e.mo14386l(this, view, iM6131w))) {
                m14354G(view, iM6131w);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        AbstractC3526b abstractC3526bM14408e;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        int i22;
        int i23;
        boolean zMo14387m;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m14335K();
        coordinatorLayout.m14360f();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iM6131w = AbstractC1618W.m6131w(coordinatorLayout);
        boolean z10 = iM6131w == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f13837u != null && AbstractC1618W.m6125t(coordinatorLayout);
        int size3 = coordinatorLayout.f13823a.size();
        int i26 = 0;
        int iCombineMeasuredStates = 0;
        while (i26 < size3) {
            View view2 = (View) coordinatorLayout.f13823a.get(i26);
            int i27 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i17 = size3;
                i13 = i26;
                i18 = paddingLeft;
                i15 = iM6131w;
                suggestedMinimumWidth = i27;
                i22 = paddingRight;
            } else {
                C3529e c3529e = (C3529e) view2.getLayoutParams();
                int i28 = c3529e.f13849e;
                if (i28 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                } else {
                    int iM14349u = coordinatorLayout.m14349u(i28);
                    int iM6370b = AbstractC1656r.m6370b(m14340R(c3529e.f13847c), iM6131w) & 7;
                    i12 = suggestedMinimumHeight;
                    if ((iM6370b != 3 || z10) && !(iM6370b == 5 && z10)) {
                        if ((iM6370b == 5 && !z10) || (iM6370b == 3 && z10)) {
                            iMax = Math.max(0, iM14349u - paddingLeft);
                        }
                        if (z11 || AbstractC1618W.m6125t(view2)) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int iM6404j = coordinatorLayout.f13837u.m6404j() + coordinatorLayout.f13837u.m6405k();
                            int iM6406l = coordinatorLayout.f13837u.m6406l() + coordinatorLayout.f13837u.m6403i();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM6404j, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM6406l, mode2);
                        }
                        abstractC3526bM14408e = c3529e.m14408e();
                        if (abstractC3526bM14408e != null) {
                            i17 = size3;
                            int i29 = iMakeMeasureSpec;
                            view = view2;
                            int i30 = i12;
                            i15 = iM6131w;
                            i16 = i30;
                            i18 = paddingLeft;
                            i19 = i27;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                            int i31 = iMakeMeasureSpec2;
                            zMo14387m = abstractC3526bM14408e.mo14387m(this, view, i29, i14, i31, 0);
                            i21 = i29;
                            i20 = i31;
                            if (zMo14387m) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin + ((ViewGroup.MarginLayoutParams) c3529e).rightMargin);
                            int iMax2 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin + ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i32 = i12;
                            i15 = iM6131w;
                            i16 = i32;
                            i17 = size3;
                            i18 = paddingLeft;
                            i19 = i27;
                            i20 = iMakeMeasureSpec2;
                            i21 = iMakeMeasureSpec;
                            view = view2;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.m14355H(view3, i21, i14, i20, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin + ((ViewGroup.MarginLayoutParams) c3529e).rightMargin);
                        int iMax3 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin + ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM14349u);
                    }
                    int i33 = i26;
                    i14 = iMax;
                    i13 = i33;
                    if (z11) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    abstractC3526bM14408e = c3529e.m14408e();
                    if (abstractC3526bM14408e != null) {
                        i17 = size3;
                        int i210 = iMakeMeasureSpec;
                        view = view2;
                        int i34 = i12;
                        i15 = iM6131w;
                        i16 = i34;
                        i18 = paddingLeft;
                        i19 = i27;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                        int i35 = iMakeMeasureSpec2;
                        zMo14387m = abstractC3526bM14408e.mo14387m(this, view, i210, i14, i35, 0);
                        i21 = i210;
                        i20 = i35;
                        if (zMo14387m) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin + ((ViewGroup.MarginLayoutParams) c3529e).rightMargin);
                        int iMax4 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin + ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i36 = i12;
                        i15 = iM6131w;
                        i16 = i36;
                        i17 = size3;
                        i18 = paddingLeft;
                        i19 = i27;
                        i20 = iMakeMeasureSpec2;
                        i21 = iMakeMeasureSpec;
                        view = view2;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.m14355H(view4, i21, i14, i20, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin + ((ViewGroup.MarginLayoutParams) c3529e).rightMargin);
                    int iMax5 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin + ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i13 = i26;
                i14 = 0;
                if (z11) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                abstractC3526bM14408e = c3529e.m14408e();
                if (abstractC3526bM14408e != null) {
                    i17 = size3;
                    int i211 = iMakeMeasureSpec;
                    view = view2;
                    int i37 = i12;
                    i15 = iM6131w;
                    i16 = i37;
                    i18 = paddingLeft;
                    i19 = i27;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                    int i38 = iMakeMeasureSpec2;
                    zMo14387m = abstractC3526bM14408e.mo14387m(this, view, i211, i14, i38, 0);
                    i21 = i211;
                    i20 = i38;
                    if (zMo14387m) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin + ((ViewGroup.MarginLayoutParams) c3529e).rightMargin);
                    int iMax6 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin + ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i39 = i12;
                    i15 = iM6131w;
                    i16 = i39;
                    i17 = size3;
                    i18 = paddingLeft;
                    i19 = i27;
                    i20 = iMakeMeasureSpec2;
                    i21 = iMakeMeasureSpec;
                    view = view2;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.m14355H(view5, i21, i14, i20, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin + ((ViewGroup.MarginLayoutParams) c3529e).rightMargin);
                int iMax7 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin + ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i26 = i13 + 1;
            paddingLeft = i18;
            paddingRight = i22;
            iM6131w = i15;
            size3 = i17;
        }
        int i40 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & i40), View.resolveSizeAndState(suggestedMinimumHeight, i11, i40 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        AbstractC3526b abstractC3526bM14408e;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f12;
        float f13;
        boolean z11;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zM14388n = false;
        while (i10 < childCount) {
            View childAt = this.getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f12 = f10;
                f13 = f11;
                z11 = z10;
            } else {
                C3529e c3529e = (C3529e) childAt.getLayoutParams();
                if (c3529e.m14412i(0) && (abstractC3526bM14408e = c3529e.m14408e()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    zM14388n |= abstractC3526bM14408e.m14388n(coordinatorLayout, childAt, view2, f12, f13, z11);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                }
            }
            i10++;
            this = coordinatorLayout;
            view = view2;
            f10 = f12;
            f11 = f13;
            z10 = z11;
        }
        CoordinatorLayout coordinatorLayout2 = this;
        if (zM14388n) {
            coordinatorLayout2.m14353F(1);
        }
        return zM14388n;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        AbstractC3526b abstractC3526bM14408e;
        CoordinatorLayout coordinatorLayout;
        View view2;
        float f12;
        float f13;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zMo14389o = false;
        while (i10 < childCount) {
            View childAt = this.getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                coordinatorLayout = this;
                view2 = view;
                f12 = f10;
                f13 = f11;
            } else {
                C3529e c3529e = (C3529e) childAt.getLayoutParams();
                if (c3529e.m14412i(0) && (abstractC3526bM14408e = c3529e.m14408e()) != null) {
                    coordinatorLayout = this;
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    zMo14389o |= abstractC3526bM14408e.mo14389o(coordinatorLayout, childAt, view2, f12, f13);
                } else {
                    coordinatorLayout = this;
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                }
            }
            i10++;
            this = coordinatorLayout;
            view = view2;
            f10 = f12;
            f11 = f13;
        }
        return zMo14389o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        mo5987o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        mo5983k(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        mo5985m(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C3531g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3531g c3531g = (C3531g) parcelable;
        super.onRestoreInstanceState(c3531g.m8120a());
        SparseArray sparseArray = c3531g.f13864c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            AbstractC3526b abstractC3526bM14408e = m14369w(childAt).m14408e();
            if (id != -1 && abstractC3526bM14408e != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC3526bM14408e.mo14398x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableMo14399y;
        C3531g c3531g = new C3531g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            AbstractC3526b abstractC3526bM14408e = ((C3529e) childAt.getLayoutParams()).m14408e();
            if (id != -1 && abstractC3526bM14408e != null && (parcelableMo14399y = abstractC3526bM14408e.mo14399y(this, childAt)) != null) {
                sparseArray.append(id, parcelableMo14399y);
            }
        }
        c3531g.f13864c = sparseArray;
        return c3531g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return mo5984l(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo5986n(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM14334J;
        boolean zMo14374D;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f13833q == null) {
            zM14334J = m14334J(motionEvent, 1);
            if (!zM14334J) {
                zMo14374D = false;
            }
            motionEventObtain = null;
            if (this.f13833q == null) {
                zMo14374D |= super.onTouchEvent(motionEvent);
            } else if (zM14334J) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zMo14374D;
            }
            m14337O(false);
            return zMo14374D;
        }
        zM14334J = false;
        AbstractC3526b abstractC3526bM14408e = ((C3529e) this.f13833q.getLayoutParams()).m14408e();
        if (abstractC3526bM14408e != null) {
            zMo14374D = abstractC3526bM14408e.mo14374D(this, this.f13833q, motionEvent);
        } else {
            zMo14374D = false;
        }
        motionEventObtain = null;
        if (this.f13833q == null) {
            zMo14374D |= super.onTouchEvent(motionEvent);
        } else if (zM14334J) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        m14337O(false);
        return zMo14374D;
    }

    /* JADX INFO: renamed from: p */
    void m14364p(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            m14366r(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: q */
    public List m14365q(View view) {
        List listM14431g = this.f13824b.m14431g(view);
        this.f13826d.clear();
        if (listM14431g != null) {
            this.f13826d.addAll(listM14431g);
        }
        return this.f13826d;
    }

    /* JADX INFO: renamed from: r */
    void m14366r(View view, Rect rect) {
        AbstractC3534b.m14434a(this, view, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        AbstractC3526b abstractC3526bM14408e = ((C3529e) view.getLayoutParams()).m14408e();
        if (abstractC3526bM14408e == null || !abstractC3526bM14408e.mo14397w(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f13830n) {
            return;
        }
        m14337O(false);
        this.f13830n = true;
    }

    /* JADX INFO: renamed from: s */
    void m14367s(View view, int i10, Rect rect, Rect rect2) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m14348t(view, i10, rect, rect2, c3529e, measuredWidth, measuredHeight);
        m14346d(c3529e, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        m14343V();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f13840x = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f13839w;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f13839w = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f13839w.setState(getDrawableState());
                }
                AbstractC0428a.m1623m(this.f13839w, AbstractC1618W.m6131w(this));
                this.f13839w.setVisible(getVisibility() == 0, false);
                this.f13839w.setCallback(this);
            }
            AbstractC1618W.m6086Z(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? AbstractC9471b.m40257f(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f13839w;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f13839w.setVisible(z10, false);
    }

    /* JADX INFO: renamed from: v */
    void m14368v(View view, Rect rect) {
        rect.set(((C3529e) view.getLayoutParams()).m14410g());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f13839w;
    }

    /* JADX INFO: renamed from: w */
    C3529e m14369w(View view) {
        C3529e c3529e = (C3529e) view.getLayoutParams();
        if (!c3529e.f13846b) {
            InterfaceC3527c interfaceC3527c = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC3527c = (InterfaceC3527c) superclass.getAnnotation(InterfaceC3527c.class);
                if (interfaceC3527c != null) {
                    break;
                }
            }
            if (interfaceC3527c != null) {
                try {
                    c3529e.m14416n((AbstractC3526b) interfaceC3527c.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC3527c.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            c3529e.f13846b = true;
        }
        return c3529e;
    }

    /* JADX INFO: renamed from: z */
    public boolean m14370z(View view, int i10, int i11) {
        Rect rectM14344a = m14344a();
        m14366r(view, rectM14344a);
        try {
            return rectM14344a.contains(i10, i11);
        } finally {
            m14336M(rectM14344a);
        }
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i10);
        this.f13823a = new ArrayList();
        this.f13824b = new C3533a();
        this.f13825c = new ArrayList();
        this.f13826d = new ArrayList();
        this.f13828f = new int[2];
        this.f13829i = new int[2];
        this.f13842z = new C1591E(this);
        TypedArray typedArrayObtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, AbstractC9318c.f34938b, 0, AbstractC9317b.f34936a) : context.obtainStyledAttributes(attributeSet, AbstractC9318c.f34938b, i10, 0);
        if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, AbstractC9318c.f34938b, attributeSet, typedArrayObtainStyledAttributes, 0, AbstractC9317b.f34936a);
        } else {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, AbstractC9318c.f34938b, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC9318c.f34939c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f13832p = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f13832p.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr = coordinatorLayout.f13832p;
                iArr[i11] = (int) (iArr[i11] * f10);
            }
        }
        coordinatorLayout.f13839w = typedArrayObtainStyledAttributes.getDrawable(AbstractC9318c.f34940d);
        typedArrayObtainStyledAttributes.recycle();
        coordinatorLayout.m14343V();
        super.setOnHierarchyChangeListener(coordinatorLayout.new ViewGroupOnHierarchyChangeListenerC3528d());
        if (AbstractC1618W.m6127u(coordinatorLayout) == 0) {
            AbstractC1618W.m6120q0(coordinatorLayout, 1);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class C3531g extends AbstractC2105a {
        public static final Parcelable.Creator<C3531g> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        SparseArray f13864c;

        /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3531g createFromParcel(Parcel parcel) {
                return new C3531g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3531g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3531g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C3531g[] newArray(int i10) {
                return new C3531g[i10];
            }
        }

        public C3531g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f13864c = new SparseArray(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f13864c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray sparseArray = this.f13864c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f13864c.keyAt(i11);
                parcelableArr[i11] = (Parcelable) this.f13864c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public C3531g(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3529e extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        AbstractC3526b f13845a;

        /* JADX INFO: renamed from: b */
        boolean f13846b;

        /* JADX INFO: renamed from: c */
        public int f13847c;

        /* JADX INFO: renamed from: d */
        public int f13848d;

        /* JADX INFO: renamed from: e */
        public int f13849e;

        /* JADX INFO: renamed from: f */
        int f13850f;

        /* JADX INFO: renamed from: g */
        public int f13851g;

        /* JADX INFO: renamed from: h */
        public int f13852h;

        /* JADX INFO: renamed from: i */
        int f13853i;

        /* JADX INFO: renamed from: j */
        int f13854j;

        /* JADX INFO: renamed from: k */
        View f13855k;

        /* JADX INFO: renamed from: l */
        View f13856l;

        /* JADX INFO: renamed from: m */
        private boolean f13857m;

        /* JADX INFO: renamed from: n */
        private boolean f13858n;

        /* JADX INFO: renamed from: o */
        private boolean f13859o;

        /* JADX INFO: renamed from: p */
        private boolean f13860p;

        /* JADX INFO: renamed from: q */
        final Rect f13861q;

        /* JADX INFO: renamed from: r */
        Object f13862r;

        public C3529e(int i10, int i11) {
            super(i10, i11);
            this.f13846b = false;
            this.f13847c = 0;
            this.f13848d = 0;
            this.f13849e = -1;
            this.f13850f = -1;
            this.f13851g = 0;
            this.f13852h = 0;
            this.f13861q = new Rect();
        }

        /* JADX INFO: renamed from: m */
        private void m14401m(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f13850f);
            this.f13855k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f13856l = null;
                    this.f13855k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f13850f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f13856l = null;
                this.f13855k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f13856l = null;
                    this.f13855k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f13856l = viewFindViewById;
        }

        /* JADX INFO: renamed from: r */
        private boolean m14402r(View view, int i10) {
            int iM6370b = AbstractC1656r.m6370b(((C3529e) view.getLayoutParams()).f13851g, i10);
            return iM6370b != 0 && (AbstractC1656r.m6370b(this.f13852h, i10) & iM6370b) == iM6370b;
        }

        /* JADX INFO: renamed from: s */
        private boolean m14403s(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f13855k.getId() != this.f13850f) {
                return false;
            }
            View view2 = this.f13855k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f13856l = null;
                    this.f13855k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f13856l = view2;
            return true;
        }

        /* JADX INFO: renamed from: a */
        boolean m14404a() {
            return this.f13855k == null && this.f13850f != -1;
        }

        /* JADX INFO: renamed from: b */
        boolean m14405b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f13856l || m14402r(view2, AbstractC1618W.m6131w(coordinatorLayout))) {
                return true;
            }
            AbstractC3526b abstractC3526b = this.f13845a;
            return abstractC3526b != null && abstractC3526b.mo14379e(coordinatorLayout, view, view2);
        }

        /* JADX INFO: renamed from: c */
        boolean m14406c() {
            if (this.f13845a == null) {
                this.f13857m = false;
            }
            return this.f13857m;
        }

        /* JADX INFO: renamed from: d */
        View m14407d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f13850f == -1) {
                this.f13856l = null;
                this.f13855k = null;
                return null;
            }
            if (this.f13855k == null || !m14403s(view, coordinatorLayout)) {
                m14401m(view, coordinatorLayout);
            }
            return this.f13855k;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC3526b m14408e() {
            return this.f13845a;
        }

        /* JADX INFO: renamed from: f */
        boolean m14409f() {
            return this.f13860p;
        }

        /* JADX INFO: renamed from: g */
        Rect m14410g() {
            return this.f13861q;
        }

        /* JADX INFO: renamed from: h */
        boolean m14411h(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f13857m;
            if (z10) {
                return true;
            }
            AbstractC3526b abstractC3526b = this.f13845a;
            boolean zM14375a = (abstractC3526b != null ? abstractC3526b.m14375a(coordinatorLayout, view) : false) | z10;
            this.f13857m = zM14375a;
            return zM14375a;
        }

        /* JADX INFO: renamed from: i */
        boolean m14412i(int i10) {
            if (i10 == 0) {
                return this.f13858n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f13859o;
        }

        /* JADX INFO: renamed from: j */
        void m14413j() {
            this.f13860p = false;
        }

        /* JADX INFO: renamed from: k */
        void m14414k(int i10) {
            m14419q(i10, false);
        }

        /* JADX INFO: renamed from: l */
        void m14415l() {
            this.f13857m = false;
        }

        /* JADX INFO: renamed from: n */
        public void m14416n(AbstractC3526b abstractC3526b) {
            AbstractC3526b abstractC3526b2 = this.f13845a;
            if (abstractC3526b2 != abstractC3526b) {
                if (abstractC3526b2 != null) {
                    abstractC3526b2.mo14384j();
                }
                this.f13845a = abstractC3526b;
                this.f13862r = null;
                this.f13846b = true;
                if (abstractC3526b != null) {
                    abstractC3526b.mo14381g(this);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        void m14417o(boolean z10) {
            this.f13860p = z10;
        }

        /* JADX INFO: renamed from: p */
        void m14418p(Rect rect) {
            this.f13861q.set(rect);
        }

        /* JADX INFO: renamed from: q */
        void m14419q(int i10, boolean z10) {
            if (i10 == 0) {
                this.f13858n = z10;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f13859o = z10;
            }
        }

        C3529e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f13846b = false;
            this.f13847c = 0;
            this.f13848d = 0;
            this.f13849e = -1;
            this.f13850f = -1;
            this.f13851g = 0;
            this.f13852h = 0;
            this.f13861q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9318c.f34941e);
            this.f13847c = typedArrayObtainStyledAttributes.getInteger(AbstractC9318c.f34942f, 0);
            this.f13850f = typedArrayObtainStyledAttributes.getResourceId(AbstractC9318c.f34943g, -1);
            this.f13848d = typedArrayObtainStyledAttributes.getInteger(AbstractC9318c.f34944h, 0);
            this.f13849e = typedArrayObtainStyledAttributes.getInteger(AbstractC9318c.f34948l, -1);
            this.f13851g = typedArrayObtainStyledAttributes.getInt(AbstractC9318c.f34947k, 0);
            this.f13852h = typedArrayObtainStyledAttributes.getInt(AbstractC9318c.f34946j, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC9318c.f34945i);
            this.f13846b = zHasValue;
            if (zHasValue) {
                this.f13845a = CoordinatorLayout.m14333I(context, attributeSet, typedArrayObtainStyledAttributes.getString(AbstractC9318c.f34945i));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC3526b abstractC3526b = this.f13845a;
            if (abstractC3526b != null) {
                abstractC3526b.mo14381g(this);
            }
        }

        public C3529e(C3529e c3529e) {
            super((ViewGroup.MarginLayoutParams) c3529e);
            this.f13846b = false;
            this.f13847c = 0;
            this.f13848d = 0;
            this.f13849e = -1;
            this.f13850f = -1;
            this.f13851g = 0;
            this.f13852h = 0;
            this.f13861q = new Rect();
        }

        public C3529e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f13846b = false;
            this.f13847c = 0;
            this.f13848d = 0;
            this.f13849e = -1;
            this.f13850f = -1;
            this.f13851g = 0;
            this.f13852h = 0;
            this.f13861q = new Rect();
        }

        public C3529e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f13846b = false;
            this.f13847c = 0;
            this.f13848d = 0;
            this.f13849e = -1;
            this.f13850f = -1;
            this.f13851g = 0;
            this.f13852h = 0;
            this.f13861q = new Rect();
        }
    }
}
