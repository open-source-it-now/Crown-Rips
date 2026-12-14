package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.InterfaceC3366j;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1591E;
import p156N.C1669x0;
import p156N.InterfaceC1587C;
import p156N.InterfaceC1589D;
import p376f.AbstractC6390a;
import p376f.AbstractC6395f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC3389F, InterfaceC1587C, InterfaceC1589D {

    /* JADX INFO: renamed from: M */
    static final int[] f12271M = {AbstractC6390a.f24269b, R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: N */
    private static final C1669x0 f12272N = new C1669x0.a().m6419d(C0226e.m889b(0, 1, 0, 1)).m6416a();

    /* JADX INFO: renamed from: O */
    private static final Rect f12273O = new Rect();

    /* JADX INFO: renamed from: A */
    private C1669x0 f12274A;

    /* JADX INFO: renamed from: B */
    private C1669x0 f12275B;

    /* JADX INFO: renamed from: C */
    private C1669x0 f12276C;

    /* JADX INFO: renamed from: D */
    private C1669x0 f12277D;

    /* JADX INFO: renamed from: E */
    private InterfaceC3376d f12278E;

    /* JADX INFO: renamed from: F */
    private OverScroller f12279F;

    /* JADX INFO: renamed from: G */
    ViewPropertyAnimator f12280G;

    /* JADX INFO: renamed from: H */
    final AnimatorListenerAdapter f12281H;

    /* JADX INFO: renamed from: I */
    private final Runnable f12282I;

    /* JADX INFO: renamed from: J */
    private final Runnable f12283J;

    /* JADX INFO: renamed from: K */
    private final C1591E f12284K;

    /* JADX INFO: renamed from: L */
    private final C3378f f12285L;

    /* JADX INFO: renamed from: a */
    private int f12286a;

    /* JADX INFO: renamed from: b */
    private int f12287b;

    /* JADX INFO: renamed from: c */
    private ContentFrameLayout f12288c;

    /* JADX INFO: renamed from: d */
    ActionBarContainer f12289d;

    /* JADX INFO: renamed from: e */
    private InterfaceC3390G f12290e;

    /* JADX INFO: renamed from: f */
    private Drawable f12291f;

    /* JADX INFO: renamed from: i */
    private boolean f12292i;

    /* JADX INFO: renamed from: n */
    private boolean f12293n;

    /* JADX INFO: renamed from: o */
    private boolean f12294o;

    /* JADX INFO: renamed from: p */
    boolean f12295p;

    /* JADX INFO: renamed from: q */
    private int f12296q;

    /* JADX INFO: renamed from: r */
    private int f12297r;

    /* JADX INFO: renamed from: s */
    private final Rect f12298s;

    /* JADX INFO: renamed from: t */
    private final Rect f12299t;

    /* JADX INFO: renamed from: u */
    private final Rect f12300u;

    /* JADX INFO: renamed from: v */
    private final Rect f12301v;

    /* JADX INFO: renamed from: w */
    private final Rect f12302w;

    /* JADX INFO: renamed from: x */
    private final Rect f12303x;

    /* JADX INFO: renamed from: y */
    private final Rect f12304y;

    /* JADX INFO: renamed from: z */
    private final Rect f12305z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3373a extends AnimatorListenerAdapter {
        C3373a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f12280G = null;
            actionBarOverlayLayout.f12295p = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f12280G = null;
            actionBarOverlayLayout.f12295p = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3374b implements Runnable {
        RunnableC3374b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m13295v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f12280G = actionBarOverlayLayout.f12289d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f12281H);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3375c implements Runnable {
        RunnableC3375c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m13295v();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f12280G = actionBarOverlayLayout.f12289d.animate().translationY(-ActionBarOverlayLayout.this.f12289d.getHeight()).setListener(ActionBarOverlayLayout.this.f12281H);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3376d {
        /* JADX INFO: renamed from: a */
        void mo13027a();

        /* JADX INFO: renamed from: b */
        void mo13028b();

        /* JADX INFO: renamed from: c */
        void mo13029c(boolean z10);

        /* JADX INFO: renamed from: d */
        void mo13030d();

        /* JADX INFO: renamed from: e */
        void mo13031e();

        void onWindowVisibilityChanged(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3377e extends ViewGroup.MarginLayoutParams {
        public C3377e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C3377e(int i10, int i11) {
            super(i10, i11);
        }

        public C3377e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C3378f extends View {
        C3378f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12287b = 0;
        this.f12298s = new Rect();
        this.f12299t = new Rect();
        this.f12300u = new Rect();
        this.f12301v = new Rect();
        this.f12302w = new Rect();
        this.f12303x = new Rect();
        this.f12304y = new Rect();
        this.f12305z = new Rect();
        C1669x0 c1669x0 = C1669x0.f5461b;
        this.f12274A = c1669x0;
        this.f12275B = c1669x0;
        this.f12276C = c1669x0;
        this.f12277D = c1669x0;
        this.f12281H = new C3373a();
        this.f12282I = new RunnableC3374b();
        this.f12283J = new RunnableC3375c();
        m13280w(context);
        this.f12284K = new C1591E(this);
        C3378f c3378f = new C3378f(context);
        this.f12285L = c3378f;
        addView(c3378f);
    }

    /* JADX INFO: renamed from: B */
    private void m13274B() {
        m13295v();
        this.f12282I.run();
    }

    /* JADX INFO: renamed from: C */
    private boolean m13275C(float f10) {
        this.f12279F.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this.f12279F.getFinalY() > this.f12289d.getHeight();
    }

    /* JADX INFO: renamed from: p */
    private void m13276p() {
        m13295v();
        this.f12283J.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    private boolean m13277q(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        C3377e c3377e = (C3377e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) c3377e).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) c3377e).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) c3377e).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) c3377e).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) c3377e).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) c3377e).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) c3377e).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) c3377e).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    /* JADX INFO: renamed from: r */
    private boolean m13278r() {
        AbstractC1618W.m6097f(this.f12285L, f12272N, this.f12301v);
        return !this.f12301v.equals(f12273O);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    private InterfaceC3390G m13279u(View view) {
        if (view instanceof InterfaceC3390G) {
            return (InterfaceC3390G) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: w */
    private void m13280w(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f12271M);
        this.f12286a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f12291f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f12279F = new OverScroller(context);
    }

    /* JADX INFO: renamed from: y */
    private void m13281y() {
        m13295v();
        postDelayed(this.f12283J, 600L);
    }

    /* JADX INFO: renamed from: z */
    private void m13282z() {
        m13295v();
        postDelayed(this.f12282I, 600L);
    }

    /* JADX INFO: renamed from: A */
    void m13283A() {
        if (this.f12288c == null) {
            this.f12288c = (ContentFrameLayout) findViewById(AbstractC6395f.f24359b);
            this.f12289d = (ActionBarContainer) findViewById(AbstractC6395f.f24360c);
            this.f12290e = m13279u(findViewById(AbstractC6395f.f24358a));
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: a */
    public void mo13284a(Menu menu, InterfaceC3366j.a aVar) {
        m13283A();
        this.f12290e.mo13414a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: b */
    public boolean mo13285b() {
        m13283A();
        return this.f12290e.mo13415b();
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: c */
    public void mo13286c() {
        m13283A();
        this.f12290e.mo13416c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3377e;
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: d */
    public boolean mo13287d() {
        m13283A();
        return this.f12290e.mo13417d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f12291f != null) {
            int bottom = this.f12289d.getVisibility() == 0 ? (int) (this.f12289d.getBottom() + this.f12289d.getTranslationY() + 0.5f) : 0;
            this.f12291f.setBounds(0, bottom, getWidth(), this.f12291f.getIntrinsicHeight() + bottom);
            this.f12291f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: e */
    public boolean mo13288e() {
        m13283A();
        return this.f12290e.mo13418e();
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: f */
    public boolean mo13289f() {
        m13283A();
        return this.f12290e.mo13419f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: g */
    public boolean mo13290g() {
        m13283A();
        return this.f12290e.mo13420g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f12289d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f12284K.m5991a();
    }

    public CharSequence getTitle() {
        m13283A();
        return this.f12290e.getTitle();
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: h */
    public void mo13291h(int i10) {
        m13283A();
        if (i10 == 2) {
            this.f12290e.mo13431r();
        } else if (i10 == 5) {
            this.f12290e.mo13432s();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    /* JADX INFO: renamed from: i */
    public void mo13292i() {
        m13283A();
        this.f12290e.mo13421h();
    }

    @Override // p156N.InterfaceC1589D
    /* JADX INFO: renamed from: j */
    public void mo5989j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        mo5983k(view, i10, i11, i12, i13, i14);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: k */
    public void mo5983k(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: l */
    public boolean mo5984l(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: m */
    public void mo5985m(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: n */
    public void mo5986n(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p156N.InterfaceC1587C
    /* JADX INFO: renamed from: o */
    public void mo5987o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m13283A();
        C1669x0 c1669x0M6394x = C1669x0.m6394x(windowInsets, this);
        boolean zM13277q = m13277q(this.f12289d, new Rect(c1669x0M6394x.m6404j(), c1669x0M6394x.m6406l(), c1669x0M6394x.m6405k(), c1669x0M6394x.m6403i()), true, true, false, true);
        AbstractC1618W.m6097f(this, c1669x0M6394x, this.f12298s);
        Rect rect = this.f12298s;
        C1669x0 c1669x0M6407m = c1669x0M6394x.m6407m(rect.left, rect.top, rect.right, rect.bottom);
        this.f12274A = c1669x0M6407m;
        boolean z10 = true;
        if (!this.f12275B.equals(c1669x0M6407m)) {
            this.f12275B = this.f12274A;
            zM13277q = true;
        }
        if (this.f12299t.equals(this.f12298s)) {
            z10 = zM13277q;
        } else {
            this.f12299t.set(this.f12298s);
        }
        if (z10) {
            requestLayout();
        }
        return c1669x0M6394x.m6395a().m6397c().m6396b().m6415v();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m13280w(getContext());
        AbstractC1618W.m6098f0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m13295v();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C3377e c3377e = (C3377e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) c3377e).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) c3377e).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        m13283A();
        measureChildWithMargins(this.f12289d, i10, 0, i11, 0);
        C3377e c3377e = (C3377e) this.f12289d.getLayoutParams();
        int iMax = Math.max(0, this.f12289d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3377e).leftMargin + ((ViewGroup.MarginLayoutParams) c3377e).rightMargin);
        int iMax2 = Math.max(0, this.f12289d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3377e).topMargin + ((ViewGroup.MarginLayoutParams) c3377e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f12289d.getMeasuredState());
        boolean z10 = (AbstractC1618W.m6069I(this) & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0;
        if (z10) {
            measuredHeight = this.f12286a;
            if (this.f12293n && this.f12289d.getTabContainer() != null) {
                measuredHeight += this.f12286a;
            }
        } else {
            measuredHeight = this.f12289d.getVisibility() != 8 ? this.f12289d.getMeasuredHeight() : 0;
        }
        this.f12300u.set(this.f12298s);
        this.f12276C = this.f12274A;
        if (this.f12292i || z10 || !m13278r()) {
            this.f12276C = new C1669x0.a(this.f12276C).m6419d(C0226e.m889b(this.f12276C.m6404j(), this.f12276C.m6406l() + measuredHeight, this.f12276C.m6405k(), this.f12276C.m6403i())).m6416a();
        } else {
            Rect rect = this.f12300u;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f12276C = this.f12276C.m6407m(0, measuredHeight, 0, 0);
        }
        m13277q(this.f12288c, this.f12300u, true, true, true, true);
        if (!this.f12277D.equals(this.f12276C)) {
            C1669x0 c1669x0 = this.f12276C;
            this.f12277D = c1669x0;
            AbstractC1618W.m6099g(this.f12288c, c1669x0);
        }
        measureChildWithMargins(this.f12288c, i10, 0, i11, 0);
        C3377e c3377e2 = (C3377e) this.f12288c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f12288c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3377e2).leftMargin + ((ViewGroup.MarginLayoutParams) c3377e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f12288c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3377e2).topMargin + ((ViewGroup.MarginLayoutParams) c3377e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f12288c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f12294o || !z10) {
            return false;
        }
        if (m13275C(f11)) {
            m13276p();
        } else {
            m13274B();
        }
        this.f12295p = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f12296q + i11;
        this.f12296q = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f12284K.m5992b(view, view2, i10);
        this.f12296q = getActionBarHideOffset();
        m13295v();
        InterfaceC3376d interfaceC3376d = this.f12278E;
        if (interfaceC3376d != null) {
            interfaceC3376d.mo13031e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f12289d.getVisibility() != 0) {
            return false;
        }
        return this.f12294o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f12294o && !this.f12295p) {
            if (this.f12296q <= this.f12289d.getHeight()) {
                m13282z();
            } else {
                m13281y();
            }
        }
        InterfaceC3376d interfaceC3376d = this.f12278E;
        if (interfaceC3376d != null) {
            interfaceC3376d.mo13028b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        m13283A();
        int i11 = this.f12297r ^ i10;
        this.f12297r = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0;
        InterfaceC3376d interfaceC3376d = this.f12278E;
        if (interfaceC3376d != null) {
            interfaceC3376d.mo13029c(!z11);
            if (z10 || !z11) {
                this.f12278E.mo13027a();
            } else {
                this.f12278E.mo13030d();
            }
        }
        if ((i11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0 || this.f12278E == null) {
            return;
        }
        AbstractC1618W.m6098f0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f12287b = i10;
        InterfaceC3376d interfaceC3376d = this.f12278E;
        if (interfaceC3376d != null) {
            interfaceC3376d.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C3377e generateDefaultLayoutParams() {
        return new C3377e(-1, -1);
    }

    public void setActionBarHideOffset(int i10) {
        m13295v();
        this.f12289d.setTranslationY(-Math.max(0, Math.min(i10, this.f12289d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC3376d interfaceC3376d) {
        this.f12278E = interfaceC3376d;
        if (getWindowToken() != null) {
            this.f12278E.onWindowVisibilityChanged(this.f12287b);
            int i10 = this.f12297r;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                AbstractC1618W.m6098f0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f12293n = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f12294o) {
            this.f12294o = z10;
            if (z10) {
                return;
            }
            m13295v();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        m13283A();
        this.f12290e.setIcon(i10);
    }

    public void setLogo(int i10) {
        m13283A();
        this.f12290e.mo13425l(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f12292i = z10;
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    public void setWindowCallback(Window.Callback callback) {
        m13283A();
        this.f12290e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.InterfaceC3389F
    public void setWindowTitle(CharSequence charSequence) {
        m13283A();
        this.f12290e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C3377e generateLayoutParams(AttributeSet attributeSet) {
        return new C3377e(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: v */
    void m13295v() {
        removeCallbacks(this.f12282I);
        removeCallbacks(this.f12283J);
        ViewPropertyAnimator viewPropertyAnimator = this.f12280G;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: x */
    public boolean m13296x() {
        return this.f12292i;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C3377e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m13283A();
        this.f12290e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}
