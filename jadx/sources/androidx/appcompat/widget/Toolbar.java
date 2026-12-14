package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AbstractC3323a;
import androidx.appcompat.view.C3352g;
import androidx.appcompat.view.InterfaceC3348c;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.C3363g;
import androidx.appcompat.view.menu.InterfaceC3366j;
import androidx.appcompat.view.menu.SubMenuC3369m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p156N.AbstractC1618W;
import p156N.AbstractC1656r;
import p156N.C1668x;
import p156N.InterfaceC1662u;
import p156N.InterfaceC1672z;
import p204R.AbstractC2105a;
import p376f.AbstractC6390a;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1662u {

    /* JADX INFO: renamed from: A */
    private int f12508A;

    /* JADX INFO: renamed from: B */
    private int f12509B;

    /* JADX INFO: renamed from: C */
    private int f12510C;

    /* JADX INFO: renamed from: D */
    private CharSequence f12511D;

    /* JADX INFO: renamed from: E */
    private CharSequence f12512E;

    /* JADX INFO: renamed from: F */
    private ColorStateList f12513F;

    /* JADX INFO: renamed from: G */
    private ColorStateList f12514G;

    /* JADX INFO: renamed from: H */
    private boolean f12515H;

    /* JADX INFO: renamed from: I */
    private boolean f12516I;

    /* JADX INFO: renamed from: J */
    private final ArrayList f12517J;

    /* JADX INFO: renamed from: K */
    private final ArrayList f12518K;

    /* JADX INFO: renamed from: L */
    private final int[] f12519L;

    /* JADX INFO: renamed from: M */
    final C1668x f12520M;

    /* JADX INFO: renamed from: N */
    private ArrayList f12521N;

    /* JADX INFO: renamed from: O */
    private final ActionMenuView.InterfaceC3383e f12522O;

    /* JADX INFO: renamed from: P */
    private C3427d0 f12523P;

    /* JADX INFO: renamed from: Q */
    private C3424c f12524Q;

    /* JADX INFO: renamed from: R */
    private C3409f f12525R;

    /* JADX INFO: renamed from: S */
    private InterfaceC3366j.a f12526S;

    /* JADX INFO: renamed from: T */
    C3361e.a f12527T;

    /* JADX INFO: renamed from: U */
    private boolean f12528U;

    /* JADX INFO: renamed from: V */
    private OnBackInvokedCallback f12529V;

    /* JADX INFO: renamed from: W */
    private OnBackInvokedDispatcher f12530W;

    /* JADX INFO: renamed from: a */
    ActionMenuView f12531a;

    /* JADX INFO: renamed from: a0 */
    private boolean f12532a0;

    /* JADX INFO: renamed from: b */
    private TextView f12533b;

    /* JADX INFO: renamed from: b0 */
    private final Runnable f12534b0;

    /* JADX INFO: renamed from: c */
    private TextView f12535c;

    /* JADX INFO: renamed from: d */
    private ImageButton f12536d;

    /* JADX INFO: renamed from: e */
    private ImageView f12537e;

    /* JADX INFO: renamed from: f */
    private Drawable f12538f;

    /* JADX INFO: renamed from: i */
    private CharSequence f12539i;

    /* JADX INFO: renamed from: n */
    ImageButton f12540n;

    /* JADX INFO: renamed from: o */
    View f12541o;

    /* JADX INFO: renamed from: p */
    private Context f12542p;

    /* JADX INFO: renamed from: q */
    private int f12543q;

    /* JADX INFO: renamed from: r */
    private int f12544r;

    /* JADX INFO: renamed from: s */
    private int f12545s;

    /* JADX INFO: renamed from: t */
    int f12546t;

    /* JADX INFO: renamed from: u */
    private int f12547u;

    /* JADX INFO: renamed from: v */
    private int f12548v;

    /* JADX INFO: renamed from: w */
    private int f12549w;

    /* JADX INFO: renamed from: x */
    private int f12550x;

    /* JADX INFO: renamed from: y */
    private int f12551y;

    /* JADX INFO: renamed from: z */
    private C3401S f12552z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3404a implements ActionMenuView.InterfaceC3383e {
        C3404a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3383e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f12520M.m6388h(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3405b implements Runnable {
        RunnableC3405b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m13606P();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3406c implements C3361e.a {
        C3406c() {
        }

        @Override // androidx.appcompat.view.menu.C3361e.a
        /* JADX INFO: renamed from: a */
        public boolean mo12917a(C3361e c3361e, MenuItem menuItem) {
            C3361e.a aVar = Toolbar.this.f12527T;
            return aVar != null && aVar.mo12917a(c3361e, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C3361e.a
        /* JADX INFO: renamed from: b */
        public void mo12919b(C3361e c3361e) {
            if (!Toolbar.this.f12531a.m13306H()) {
                Toolbar.this.f12520M.m6389i(c3361e);
            }
            C3361e.a aVar = Toolbar.this.f12527T;
            if (aVar != null) {
                aVar.mo12919b(c3361e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnClickListenerC3407d implements View.OnClickListener {
        ViewOnClickListenerC3407d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m13610e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3408e {
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m13620a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        static OnBackInvokedCallback m13621b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.c0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* JADX INFO: renamed from: c */
        static void m13622c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: d */
        static void m13623d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3411h {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24267M);
    }

    /* JADX INFO: renamed from: C */
    private int m13577C(View view, int i10, int[] iArr, int i11) {
        C3410g c3410g = (C3410g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c3410g).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iM13593q = m13593q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM13593q, iMax + measuredWidth, view.getMeasuredHeight() + iM13593q);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c3410g).rightMargin;
    }

    /* JADX INFO: renamed from: D */
    private int m13578D(View view, int i10, int[] iArr, int i11) {
        C3410g c3410g = (C3410g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c3410g).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iM13593q = m13593q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM13593q, iMax, view.getMeasuredHeight() + iM13593q);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c3410g).leftMargin);
    }

    /* JADX INFO: renamed from: E */
    private int m13579E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: F */
    private void m13580F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: G */
    private void m13581G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f12520M.m6386f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f12521N = currentMenuItems2;
    }

    /* JADX INFO: renamed from: H */
    private void m13582H() {
        removeCallbacks(this.f12534b0);
        post(this.f12534b0);
    }

    /* JADX INFO: renamed from: N */
    private boolean m13583N() {
        if (!this.f12528U) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m13584O(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: O */
    private boolean m13584O(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private void m13585b(List list, int i10) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM6370b = AbstractC1656r.m6370b(i10, getLayoutDirection());
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C3410g c3410g = (C3410g) childAt.getLayoutParams();
                if (c3410g.f12560b == 0 && m13584O(childAt) && m13592p(c3410g.f11787a) == iM6370b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            C3410g c3410g2 = (C3410g) childAt2.getLayoutParams();
            if (c3410g2.f12560b == 0 && m13584O(childAt2) && m13592p(c3410g2.f11787a) == iM6370b) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13586c(View view, boolean z10) {
        C3410g c3410gGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c3410gGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            c3410gGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C3410g) layoutParams;
        }
        c3410gGenerateLayoutParams.f12560b = 1;
        if (!z10 || this.f12541o == null) {
            addView(view, c3410gGenerateLayoutParams);
        } else {
            view.setLayoutParams(c3410gGenerateLayoutParams);
            this.f12518K.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C3352g(getContext());
    }

    /* JADX INFO: renamed from: h */
    private void m13587h() {
        if (this.f12552z == null) {
            this.f12552z = new C3401S();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m13588i() {
        if (this.f12537e == null) {
            this.f12537e = new AppCompatImageView(getContext());
        }
    }

    /* JADX INFO: renamed from: j */
    private void m13589j() {
        m13590k();
        if (this.f12531a.m13308L() == null) {
            C3361e c3361e = (C3361e) this.f12531a.getMenu();
            if (this.f12525R == null) {
                this.f12525R = new C3409f();
            }
            this.f12531a.setExpandedActionViewsExclusive(true);
            c3361e.m13193c(this.f12525R, this.f12542p);
            m13607Q();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m13590k() {
        if (this.f12531a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f12531a = actionMenuView;
            actionMenuView.setPopupTheme(this.f12543q);
            this.f12531a.setOnMenuItemClickListener(this.f12522O);
            this.f12531a.m13309M(this.f12526S, new C3406c());
            C3410g c3410gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c3410gGenerateDefaultLayoutParams.f11787a = (this.f12546t & 112) | 8388613;
            this.f12531a.setLayoutParams(c3410gGenerateDefaultLayoutParams);
            m13586c(this.f12531a, false);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m13591l() {
        if (this.f12536d == null) {
            this.f12536d = new C3442p(getContext(), null, AbstractC6390a.f24266L);
            C3410g c3410gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c3410gGenerateDefaultLayoutParams.f11787a = (this.f12546t & 112) | 8388611;
            this.f12536d.setLayoutParams(c3410gGenerateDefaultLayoutParams);
        }
    }

    /* JADX INFO: renamed from: p */
    private int m13592p(int i10) {
        int layoutDirection = getLayoutDirection();
        int iM6370b = AbstractC1656r.m6370b(i10, layoutDirection) & 7;
        if (iM6370b == 1 || iM6370b == 3 || iM6370b == 5) {
            return iM6370b;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: q */
    private int m13593q(View view, int i10) {
        C3410g c3410g = (C3410g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iM13594r = m13594r(c3410g.f11787a);
        if (iM13594r == 48) {
            return getPaddingTop() - i11;
        }
        if (iM13594r == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c3410g).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) c3410g).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) c3410g).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: r */
    private int m13594r(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f12510C & 112;
    }

    /* JADX INFO: renamed from: s */
    private int m13595s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    /* JADX INFO: renamed from: t */
    private int m13596t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: u */
    private int m13597u(List list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = (View) list.get(i12);
            C3410g c3410g = (C3410g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) c3410g).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) c3410g).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: z */
    private boolean m13598z(View view) {
        return view.getParent() == this || this.f12518K.contains(view);
    }

    /* JADX INFO: renamed from: A */
    public boolean m13599A() {
        ActionMenuView actionMenuView = this.f12531a;
        return actionMenuView != null && actionMenuView.m13305G();
    }

    /* JADX INFO: renamed from: B */
    public boolean m13600B() {
        ActionMenuView actionMenuView = this.f12531a;
        return actionMenuView != null && actionMenuView.m13306H();
    }

    /* JADX INFO: renamed from: I */
    void m13601I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C3410g) childAt.getLayoutParams()).f12560b != 2 && childAt != this.f12531a) {
                removeViewAt(childCount);
                this.f12518K.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m13602J(int i10, int i11) {
        m13587h();
        this.f12552z.m13575g(i10, i11);
    }

    /* JADX INFO: renamed from: K */
    public void m13603K(C3361e c3361e, C3424c c3424c) {
        if (c3361e == null && this.f12531a == null) {
            return;
        }
        m13590k();
        C3361e c3361eM13308L = this.f12531a.m13308L();
        if (c3361eM13308L == c3361e) {
            return;
        }
        if (c3361eM13308L != null) {
            c3361eM13308L.m13179P(this.f12524Q);
            c3361eM13308L.m13179P(this.f12525R);
        }
        if (this.f12525R == null) {
            this.f12525R = new C3409f();
        }
        c3424c.m13704G(true);
        if (c3361e != null) {
            c3361e.m13193c(c3424c, this.f12542p);
            c3361e.m13193c(this.f12525R, this.f12542p);
        } else {
            c3424c.mo13118h(this.f12542p, null);
            this.f12525R.mo13118h(this.f12542p, null);
            c3424c.mo13114c(true);
            this.f12525R.mo13114c(true);
        }
        this.f12531a.setPopupTheme(this.f12543q);
        this.f12531a.setPresenter(c3424c);
        this.f12524Q = c3424c;
        m13607Q();
    }

    /* JADX INFO: renamed from: L */
    public void m13604L(Context context, int i10) {
        this.f12545s = i10;
        TextView textView = this.f12535c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m13605M(Context context, int i10) {
        this.f12544r = i10;
        TextView textView = this.f12533b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m13606P() {
        ActionMenuView actionMenuView = this.f12531a;
        return actionMenuView != null && actionMenuView.m13310N();
    }

    /* JADX INFO: renamed from: Q */
    void m13607Q() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM13620a = C3408e.m13620a(this);
            boolean z10 = m13616v() && onBackInvokedDispatcherM13620a != null && isAttachedToWindow() && this.f12532a0;
            if (z10 && this.f12530W == null) {
                if (this.f12529V == null) {
                    this.f12529V = C3408e.m13621b(new Runnable() { // from class: androidx.appcompat.widget.a0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f12647a.m13610e();
                        }
                    });
                }
                C3408e.m13622c(onBackInvokedDispatcherM13620a, this.f12529V);
                this.f12530W = onBackInvokedDispatcherM13620a;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f12530W) == null) {
                return;
            }
            C3408e.m13623d(onBackInvokedDispatcher, this.f12529V);
            this.f12530W = null;
        }
    }

    /* JADX INFO: renamed from: a */
    void m13608a() {
        for (int size = this.f12518K.size() - 1; size >= 0; size--) {
            addView((View) this.f12518K.get(size));
        }
        this.f12518K.clear();
    }

    @Override // p156N.InterfaceC1662u
    public void addMenuProvider(InterfaceC1672z interfaceC1672z) {
        this.f12520M.m6383c(interfaceC1672z);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C3410g);
    }

    /* JADX INFO: renamed from: d */
    public boolean m13609d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f12531a) != null && actionMenuView.m13307I();
    }

    /* JADX INFO: renamed from: e */
    public void m13610e() {
        C3409f c3409f = this.f12525R;
        C3363g c3363g = c3409f == null ? null : c3409f.f12558b;
        if (c3363g != null) {
            c3363g.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m13611f() {
        ActionMenuView actionMenuView = this.f12531a;
        if (actionMenuView != null) {
            actionMenuView.m13314z();
        }
    }

    /* JADX INFO: renamed from: g */
    void m13612g() {
        if (this.f12540n == null) {
            C3442p c3442p = new C3442p(getContext(), null, AbstractC6390a.f24266L);
            this.f12540n = c3442p;
            c3442p.setImageDrawable(this.f12538f);
            this.f12540n.setContentDescription(this.f12539i);
            C3410g c3410gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c3410gGenerateDefaultLayoutParams.f11787a = (this.f12546t & 112) | 8388611;
            c3410gGenerateDefaultLayoutParams.f12560b = 2;
            this.f12540n.setLayoutParams(c3410gGenerateDefaultLayoutParams);
            this.f12540n.setOnClickListener(new ViewOnClickListenerC3407d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f12540n;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f12540n;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C3401S c3401s = this.f12552z;
        if (c3401s != null) {
            return c3401s.m13569a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f12509B;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C3401S c3401s = this.f12552z;
        if (c3401s != null) {
            return c3401s.m13570b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C3401S c3401s = this.f12552z;
        if (c3401s != null) {
            return c3401s.m13571c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C3401S c3401s = this.f12552z;
        if (c3401s != null) {
            return c3401s.m13572d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f12508A;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C3361e c3361eM13308L;
        ActionMenuView actionMenuView = this.f12531a;
        return (actionMenuView == null || (c3361eM13308L = actionMenuView.m13308L()) == null || !c3361eM13308L.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f12509B, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f12508A, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f12537e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f12537e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m13589j();
        return this.f12531a.getMenu();
    }

    View getNavButtonView() {
        return this.f12536d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f12536d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f12536d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C3424c getOuterActionMenuPresenter() {
        return this.f12524Q;
    }

    public Drawable getOverflowIcon() {
        m13589j();
        return this.f12531a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f12542p;
    }

    public int getPopupTheme() {
        return this.f12543q;
    }

    public CharSequence getSubtitle() {
        return this.f12512E;
    }

    final TextView getSubtitleTextView() {
        return this.f12535c;
    }

    public CharSequence getTitle() {
        return this.f12511D;
    }

    public int getTitleMarginBottom() {
        return this.f12551y;
    }

    public int getTitleMarginEnd() {
        return this.f12549w;
    }

    public int getTitleMarginStart() {
        return this.f12548v;
    }

    public int getTitleMarginTop() {
        return this.f12550x;
    }

    final TextView getTitleTextView() {
        return this.f12533b;
    }

    public InterfaceC3390G getWrapper() {
        if (this.f12523P == null) {
            this.f12523P = new C3427d0(this, true);
        }
        return this.f12523P;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3410g generateDefaultLayoutParams() {
        return new C3410g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C3410g generateLayoutParams(AttributeSet attributeSet) {
        return new C3410g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C3410g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C3410g) {
            return new C3410g((C3410g) layoutParams);
        }
        if (layoutParams instanceof AbstractC3323a.a) {
            return new C3410g((AbstractC3323a.a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3410g((ViewGroup.MarginLayoutParams) layoutParams) : new C3410g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m13607Q();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f12534b0);
        m13607Q();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f12516I = false;
        }
        if (!this.f12516I) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f12516I = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f12516I = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iM13577C;
        int iM13578D;
        int iMax;
        int iMin;
        boolean zM13584O;
        boolean zM13584O2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        C3410g c3410g;
        C3410g c3410g2;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iMax2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int iM13577C2;
        int i29;
        int size2;
        int i30;
        int i31;
        int i32;
        int size3;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f12519L;
        iArr[1] = 0;
        iArr[0] = 0;
        int iM6133x = AbstractC1618W.m6133x(this);
        int iMin2 = iM6133x >= 0 ? Math.min(iM6133x, i13 - i11) : 0;
        if (m13584O(this.f12536d)) {
            if (z12) {
                iM13578D = m13578D(this.f12536d, i33, iArr, iMin2);
                iM13577C = paddingLeft;
            } else {
                iM13577C = m13577C(this.f12536d, paddingLeft, iArr, iMin2);
            }
            if (m13584O(this.f12540n)) {
                if (z12) {
                    iM13578D = m13578D(this.f12540n, iM13578D, iArr, iMin2);
                } else {
                    iM13577C = m13577C(this.f12540n, iM13577C, iArr, iMin2);
                }
            }
            if (m13584O(this.f12531a)) {
                if (z12) {
                    iM13577C = m13577C(this.f12531a, iM13577C, iArr, iMin2);
                } else {
                    iM13578D = m13578D(this.f12531a, iM13578D, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM13577C);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iM13578D));
            iMax = Math.max(iM13577C, currentContentInsetLeft);
            iMin = Math.min(iM13578D, i33 - currentContentInsetRight);
            if (m13584O(this.f12541o)) {
                if (z12) {
                    iMin = m13578D(this.f12541o, iMin, iArr, iMin2);
                } else {
                    iMax = m13577C(this.f12541o, iMax, iArr, iMin2);
                }
            }
            if (m13584O(this.f12537e)) {
                if (z12) {
                    iMin = m13578D(this.f12537e, iMin, iArr, iMin2);
                } else {
                    iMax = m13577C(this.f12537e, iMax, iArr, iMin2);
                }
            }
            zM13584O = m13584O(this.f12533b);
            zM13584O2 = m13584O(this.f12535c);
            if (zM13584O) {
                C3410g c3410g3 = (C3410g) this.f12533b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) c3410g3).bottomMargin + ((ViewGroup.MarginLayoutParams) c3410g3).topMargin + this.f12533b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zM13584O2) {
                C3410g c3410g4 = (C3410g) this.f12535c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) c3410g4).topMargin + this.f12535c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3410g4).bottomMargin;
            }
            if (!zM13584O || zM13584O2) {
                if (zM13584O) {
                    textView = this.f12533b;
                } else {
                    textView = this.f12535c;
                }
                if (zM13584O2) {
                    textView2 = this.f12535c;
                } else {
                    textView2 = this.f12533b;
                }
                c3410g = (C3410g) textView.getLayoutParams();
                c3410g2 = (C3410g) textView2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zM13584O && this.f12533b.getMeasuredWidth() > 0) || (zM13584O2 && this.f12535c.getMeasuredWidth() > 0);
                i15 = this.f12510C & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3410g).topMargin + this.f12550x;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i24 = ((ViewGroup.MarginLayoutParams) c3410g).topMargin;
                    i25 = this.f12550x;
                    if (iMax2 < i24 + i25) {
                        iMax2 = i24 + i25;
                    } else {
                        i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) c3410g).bottomMargin;
                        i28 = this.f12551y;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c3410g2).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c3410g2).bottomMargin) - this.f12551y) - i14;
                }
                if (z12) {
                    if (z11) {
                        i21 = this.f12548v;
                    } else {
                        i21 = 0;
                    }
                    int i34 = i21 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zM13584O) {
                        C3410g c3410g5 = (C3410g) this.f12533b.getLayoutParams();
                        int measuredWidth = iMin - this.f12533b.getMeasuredWidth();
                        int measuredHeight2 = this.f12533b.getMeasuredHeight() + paddingTop;
                        this.f12533b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i22 = measuredWidth - this.f12549w;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c3410g5).bottomMargin;
                    } else {
                        i22 = iMin;
                    }
                    if (zM13584O2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3410g) this.f12535c.getLayoutParams())).topMargin;
                        this.f12535c.layout(iMin - this.f12535c.getMeasuredWidth(), i35, iMin, this.f12535c.getMeasuredHeight() + i35);
                        i23 = iMin - this.f12549w;
                    } else {
                        i23 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i22, i23);
                    }
                    iMax = i16;
                    i18 = 0;
                } else {
                    if (z11) {
                        i17 = this.f12548v;
                    } else {
                        i17 = 0;
                    }
                    i18 = 0;
                    int i36 = i17 - iArr[0];
                    iMax = i16 + Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zM13584O) {
                        C3410g c3410g6 = (C3410g) this.f12533b.getLayoutParams();
                        int measuredWidth2 = this.f12533b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f12533b.getMeasuredHeight() + paddingTop;
                        this.f12533b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i19 = measuredWidth2 + this.f12549w;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c3410g6).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zM13584O2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3410g) this.f12535c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f12535c.getMeasuredWidth() + iMax;
                        this.f12535c.layout(iMax, i37, measuredWidth3, this.f12535c.getMeasuredHeight() + i37);
                        i20 = measuredWidth3 + this.f12549w;
                    } else {
                        i20 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i20);
                    }
                }
            } else {
                i18 = 0;
            }
            m13585b(this.f12517J, 3);
            size = this.f12517J.size();
            iM13577C2 = iMax;
            for (i29 = i18; i29 < size; i29++) {
                iM13577C2 = m13577C((View) this.f12517J.get(i29), iM13577C2, iArr, iMin2);
            }
            m13585b(this.f12517J, 5);
            size2 = this.f12517J.size();
            for (i30 = i18; i30 < size2; i30++) {
                iMin = m13578D((View) this.f12517J.get(i30), iMin, iArr, iMin2);
            }
            m13585b(this.f12517J, 1);
            int iM13597u = m13597u(this.f12517J, iArr);
            i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM13597u / 2);
            i32 = iM13597u + i31;
            if (i31 >= iM13577C2) {
                if (i32 > iMin) {
                    iM13577C2 = i31 - (i32 - iMin);
                } else {
                    iM13577C2 = i31;
                }
            }
            size3 = this.f12517J.size();
            while (i18 < size3) {
                iM13577C2 = m13577C((View) this.f12517J.get(i18), iM13577C2, iArr, iMin2);
                i18++;
            }
            this.f12517J.clear();
        }
        iM13577C = paddingLeft;
        iM13578D = i33;
        if (m13584O(this.f12540n)) {
            if (z12) {
                iM13578D = m13578D(this.f12540n, iM13578D, iArr, iMin2);
            } else {
                iM13577C = m13577C(this.f12540n, iM13577C, iArr, iMin2);
            }
        }
        if (m13584O(this.f12531a)) {
            if (z12) {
                iM13577C = m13577C(this.f12531a, iM13577C, iArr, iMin2);
            } else {
                iM13578D = m13578D(this.f12531a, iM13578D, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM13577C);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iM13578D));
        iMax = Math.max(iM13577C, currentContentInsetLeft2);
        iMin = Math.min(iM13578D, i33 - currentContentInsetRight2);
        if (m13584O(this.f12541o)) {
            if (z12) {
                iMin = m13578D(this.f12541o, iMin, iArr, iMin2);
            } else {
                iMax = m13577C(this.f12541o, iMax, iArr, iMin2);
            }
        }
        if (m13584O(this.f12537e)) {
            if (z12) {
                iMin = m13578D(this.f12537e, iMin, iArr, iMin2);
            } else {
                iMax = m13577C(this.f12537e, iMax, iArr, iMin2);
            }
        }
        zM13584O = m13584O(this.f12533b);
        zM13584O2 = m13584O(this.f12535c);
        if (zM13584O) {
            C3410g c3410g7 = (C3410g) this.f12533b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) c3410g7).bottomMargin + ((ViewGroup.MarginLayoutParams) c3410g7).topMargin + this.f12533b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zM13584O2) {
            C3410g c3410g8 = (C3410g) this.f12535c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) c3410g8).topMargin + this.f12535c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3410g8).bottomMargin;
        }
        if (zM13584O) {
            if (zM13584O) {
                textView = this.f12533b;
            } else {
                textView = this.f12535c;
            }
            if (zM13584O2) {
                textView2 = this.f12535c;
            } else {
                textView2 = this.f12533b;
            }
            c3410g = (C3410g) textView.getLayoutParams();
            c3410g2 = (C3410g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zM13584O) {
            }
            i15 = this.f12510C & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3410g).topMargin + this.f12550x;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) c3410g).topMargin;
                i25 = this.f12550x;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c3410g).bottomMargin;
                    i28 = this.f12551y;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c3410g2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c3410g2).bottomMargin) - this.f12551y) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f12548v;
                } else {
                    i21 = 0;
                }
                int i38 = i21 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zM13584O) {
                    C3410g c3410g9 = (C3410g) this.f12533b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f12533b.getMeasuredWidth();
                    int measuredHeight4 = this.f12533b.getMeasuredHeight() + paddingTop;
                    this.f12533b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i22 = measuredWidth4 - this.f12549w;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c3410g9).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zM13584O2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3410g) this.f12535c.getLayoutParams())).topMargin;
                    this.f12535c.layout(iMin - this.f12535c.getMeasuredWidth(), i39, iMin, this.f12535c.getMeasuredHeight() + i39);
                    i23 = iMin - this.f12549w;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f12548v;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i310 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zM13584O) {
                    C3410g c3410g10 = (C3410g) this.f12533b.getLayoutParams();
                    int measuredWidth5 = this.f12533b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f12533b.getMeasuredHeight() + paddingTop;
                    this.f12533b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i19 = measuredWidth5 + this.f12549w;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c3410g10).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM13584O2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3410g) this.f12535c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f12535c.getMeasuredWidth() + iMax;
                    this.f12535c.layout(iMax, i311, measuredWidth6, this.f12535c.getMeasuredHeight() + i311);
                    i20 = measuredWidth6 + this.f12549w;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        } else {
            if (zM13584O) {
                textView = this.f12533b;
            } else {
                textView = this.f12535c;
            }
            if (zM13584O2) {
                textView2 = this.f12535c;
            } else {
                textView2 = this.f12533b;
            }
            c3410g = (C3410g) textView.getLayoutParams();
            c3410g2 = (C3410g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zM13584O) {
            }
            i15 = this.f12510C & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3410g).topMargin + this.f12550x;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) c3410g).topMargin;
                i25 = this.f12550x;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c3410g).bottomMargin;
                    i28 = this.f12551y;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c3410g2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c3410g2).bottomMargin) - this.f12551y) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f12548v;
                } else {
                    i21 = 0;
                }
                int i312 = i21 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zM13584O) {
                    C3410g c3410g11 = (C3410g) this.f12533b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f12533b.getMeasuredWidth();
                    int measuredHeight6 = this.f12533b.getMeasuredHeight() + paddingTop;
                    this.f12533b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i22 = measuredWidth7 - this.f12549w;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c3410g11).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zM13584O2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3410g) this.f12535c.getLayoutParams())).topMargin;
                    this.f12535c.layout(iMin - this.f12535c.getMeasuredWidth(), i313, iMin, this.f12535c.getMeasuredHeight() + i313);
                    i23 = iMin - this.f12549w;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f12548v;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i314 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zM13584O) {
                    C3410g c3410g12 = (C3410g) this.f12533b.getLayoutParams();
                    int measuredWidth8 = this.f12533b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f12533b.getMeasuredHeight() + paddingTop;
                    this.f12533b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i19 = measuredWidth8 + this.f12549w;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c3410g12).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM13584O2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3410g) this.f12535c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f12535c.getMeasuredWidth() + iMax;
                    this.f12535c.layout(iMax, i315, measuredWidth9, this.f12535c.getMeasuredHeight() + i315);
                    i20 = measuredWidth9 + this.f12549w;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        }
        m13585b(this.f12517J, 3);
        size = this.f12517J.size();
        iM13577C2 = iMax;
        while (i29 < size) {
            iM13577C2 = m13577C((View) this.f12517J.get(i29), iM13577C2, iArr, iMin2);
        }
        m13585b(this.f12517J, 5);
        size2 = this.f12517J.size();
        while (i30 < size2) {
            iMin = m13578D((View) this.f12517J.get(i30), iMin, iArr, iMin2);
        }
        m13585b(this.f12517J, 1);
        int iM13597u2 = m13597u(this.f12517J, iArr);
        i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM13597u2 / 2);
        i32 = iM13597u2 + i31;
        if (i31 >= iM13577C2) {
            if (i32 > iMin) {
                iM13577C2 = i31 - (i32 - iMin);
            } else {
                iM13577C2 = i31;
            }
        }
        size3 = this.f12517J.size();
        while (i18 < size3) {
            iM13577C2 = m13577C((View) this.f12517J.get(i18), iM13577C2, iArr, iMin2);
            i18++;
        }
        this.f12517J.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f12519L;
        boolean zM13740b = AbstractC3433g0.m13740b(this);
        int i12 = !zM13740b ? 1 : 0;
        if (m13584O(this.f12536d)) {
            m13580F(this.f12536d, i10, 0, i11, 0, this.f12547u);
            measuredWidth = this.f12536d.getMeasuredWidth() + m13595s(this.f12536d);
            iMax = Math.max(0, this.f12536d.getMeasuredHeight() + m13596t(this.f12536d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f12536d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m13584O(this.f12540n)) {
            m13580F(this.f12540n, i10, 0, i11, 0, this.f12547u);
            measuredWidth = this.f12540n.getMeasuredWidth() + m13595s(this.f12540n);
            iMax = Math.max(iMax, this.f12540n.getMeasuredHeight() + m13596t(this.f12540n));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f12540n.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM13740b ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m13584O(this.f12531a)) {
            m13580F(this.f12531a, i10, iMax3, i11, 0, this.f12547u);
            measuredWidth2 = this.f12531a.getMeasuredWidth() + m13595s(this.f12531a);
            iMax = Math.max(iMax, this.f12531a.getMeasuredHeight() + m13596t(this.f12531a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f12531a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m13584O(this.f12541o)) {
            iArr = iArr2;
            iMax4 += m13579E(this.f12541o, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f12541o.getMeasuredHeight() + m13596t(this.f12541o));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f12541o.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (m13584O(this.f12537e)) {
            iMax4 += m13579E(this.f12537e, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f12537e.getMeasuredHeight() + m13596t(this.f12537e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f12537e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((C3410g) childAt.getLayoutParams()).f12560b == 0 && m13584O(childAt)) {
                iMax4 += m13579E(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + m13596t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f12550x + this.f12551y;
        int i16 = this.f12548v + this.f12549w;
        if (m13584O(this.f12533b)) {
            m13579E(this.f12533b, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f12533b.getMeasuredWidth() + m13595s(this.f12533b);
            int measuredHeight2 = this.f12533b.getMeasuredHeight() + m13596t(this.f12533b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f12533b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (m13584O(this.f12535c)) {
            iMax2 = Math.max(iMax2, m13579E(this.f12535c, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f12535c.getMeasuredHeight() + m13596t(this.f12535c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f12535c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), m13583N() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C3412i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3412i c3412i = (C3412i) parcelable;
        super.onRestoreInstanceState(c3412i.m8120a());
        ActionMenuView actionMenuView = this.f12531a;
        C3361e c3361eM13308L = actionMenuView != null ? actionMenuView.m13308L() : null;
        int i10 = c3412i.f12561c;
        if (i10 != 0 && this.f12525R != null && c3361eM13308L != null && (menuItemFindItem = c3361eM13308L.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c3412i.f12562d) {
            m13582H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        m13587h();
        this.f12552z.m13574f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C3363g c3363g;
        C3412i c3412i = new C3412i(super.onSaveInstanceState());
        C3409f c3409f = this.f12525R;
        if (c3409f != null && (c3363g = c3409f.f12558b) != null) {
            c3412i.f12561c = c3363g.getItemId();
        }
        c3412i.f12562d = m13600B();
        return c3412i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f12515H = false;
        }
        if (!this.f12515H) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f12515H = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f12515H = false;
        }
        return true;
    }

    @Override // p156N.InterfaceC1662u
    public void removeMenuProvider(InterfaceC1672z interfaceC1672z) {
        this.f12520M.m6390j(interfaceC1672z);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f12532a0 != z10) {
            this.f12532a0 = z10;
            m13607Q();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f12528U = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f12509B) {
            this.f12509B = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f12508A) {
            this.f12508A = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(AbstractC6628a.m29023b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m13591l();
        this.f12536d.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        m13589j();
        this.f12531a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f12543q != i10) {
            this.f12543q = i10;
            if (i10 == 0) {
                this.f12542p = getContext();
            } else {
                this.f12542p = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f12551y = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f12549w = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f12548v = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f12550x = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* JADX INFO: renamed from: v */
    public boolean m13616v() {
        C3409f c3409f = this.f12525R;
        return (c3409f == null || c3409f.f12558b == null) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public boolean m13617w() {
        ActionMenuView actionMenuView = this.f12531a;
        return actionMenuView != null && actionMenuView.m13304F();
    }

    /* JADX INFO: renamed from: x */
    public void m13618x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    /* JADX INFO: renamed from: y */
    public void m13619y() {
        Iterator it = this.f12521N.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        m13581G();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3410g extends AbstractC3323a.a {

        /* JADX INFO: renamed from: b */
        int f12560b;

        public C3410g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f12560b = 0;
        }

        /* JADX INFO: renamed from: a */
        void m13624a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C3410g(int i10, int i11) {
            super(i10, i11);
            this.f12560b = 0;
            this.f11787a = 8388627;
        }

        public C3410g(C3410g c3410g) {
            super((AbstractC3323a.a) c3410g);
            this.f12560b = 0;
            this.f12560b = c3410g.f12560b;
        }

        public C3410g(AbstractC3323a.a aVar) {
            super(aVar);
            this.f12560b = 0;
        }

        public C3410g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f12560b = 0;
            m13624a(marginLayoutParams);
        }

        public C3410g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f12560b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12510C = 8388627;
        this.f12517J = new ArrayList();
        this.f12518K = new ArrayList();
        this.f12519L = new int[2];
        this.f12520M = new C1668x(new Runnable() { // from class: androidx.appcompat.widget.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f12649a.m13619y();
            }
        });
        this.f12521N = new ArrayList();
        this.f12522O = new C3404a();
        this.f12534b0 = new RunnableC3405b();
        C3419Z c3419zM13661v = C3419Z.m13661v(getContext(), attributeSet, AbstractC6399j.f24501S2, i10, 0);
        AbstractC1618W.m6100g0(this, context, AbstractC6399j.f24501S2, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        this.f12544r = c3419zM13661v.m13675n(AbstractC6399j.f24634u3, 0);
        this.f12545s = c3419zM13661v.m13675n(AbstractC6399j.f24589l3, 0);
        this.f12510C = c3419zM13661v.m13673l(AbstractC6399j.f24505T2, this.f12510C);
        this.f12546t = c3419zM13661v.m13673l(AbstractC6399j.f24509U2, 48);
        int iM13666e = c3419zM13661v.m13666e(AbstractC6399j.f24604o3, 0);
        iM13666e = c3419zM13661v.m13680s(AbstractC6399j.f24629t3) ? c3419zM13661v.m13666e(AbstractC6399j.f24629t3, iM13666e) : iM13666e;
        this.f12551y = iM13666e;
        this.f12550x = iM13666e;
        this.f12549w = iM13666e;
        this.f12548v = iM13666e;
        int iM13666e2 = c3419zM13661v.m13666e(AbstractC6399j.f24619r3, -1);
        if (iM13666e2 >= 0) {
            this.f12548v = iM13666e2;
        }
        int iM13666e3 = c3419zM13661v.m13666e(AbstractC6399j.f24614q3, -1);
        if (iM13666e3 >= 0) {
            this.f12549w = iM13666e3;
        }
        int iM13666e4 = c3419zM13661v.m13666e(AbstractC6399j.f24624s3, -1);
        if (iM13666e4 >= 0) {
            this.f12550x = iM13666e4;
        }
        int iM13666e5 = c3419zM13661v.m13666e(AbstractC6399j.f24609p3, -1);
        if (iM13666e5 >= 0) {
            this.f12551y = iM13666e5;
        }
        this.f12547u = c3419zM13661v.m13667f(AbstractC6399j.f24559f3, -1);
        int iM13666e6 = c3419zM13661v.m13666e(AbstractC6399j.f24539b3, Integer.MIN_VALUE);
        int iM13666e7 = c3419zM13661v.m13666e(AbstractC6399j.f24521X2, Integer.MIN_VALUE);
        int iM13667f = c3419zM13661v.m13667f(AbstractC6399j.f24529Z2, 0);
        int iM13667f2 = c3419zM13661v.m13667f(AbstractC6399j.f24534a3, 0);
        m13587h();
        this.f12552z.m13573e(iM13667f, iM13667f2);
        if (iM13666e6 != Integer.MIN_VALUE || iM13666e7 != Integer.MIN_VALUE) {
            this.f12552z.m13575g(iM13666e6, iM13666e7);
        }
        this.f12508A = c3419zM13661v.m13666e(AbstractC6399j.f24544c3, Integer.MIN_VALUE);
        this.f12509B = c3419zM13661v.m13666e(AbstractC6399j.f24525Y2, Integer.MIN_VALUE);
        this.f12538f = c3419zM13661v.m13668g(AbstractC6399j.f24517W2);
        this.f12539i = c3419zM13661v.m13677p(AbstractC6399j.f24513V2);
        CharSequence charSequenceM13677p = c3419zM13661v.m13677p(AbstractC6399j.f24599n3);
        if (!TextUtils.isEmpty(charSequenceM13677p)) {
            setTitle(charSequenceM13677p);
        }
        CharSequence charSequenceM13677p2 = c3419zM13661v.m13677p(AbstractC6399j.f24584k3);
        if (!TextUtils.isEmpty(charSequenceM13677p2)) {
            setSubtitle(charSequenceM13677p2);
        }
        this.f12542p = getContext();
        setPopupTheme(c3419zM13661v.m13675n(AbstractC6399j.f24579j3, 0));
        Drawable drawableM13668g = c3419zM13661v.m13668g(AbstractC6399j.f24574i3);
        if (drawableM13668g != null) {
            setNavigationIcon(drawableM13668g);
        }
        CharSequence charSequenceM13677p3 = c3419zM13661v.m13677p(AbstractC6399j.f24569h3);
        if (!TextUtils.isEmpty(charSequenceM13677p3)) {
            setNavigationContentDescription(charSequenceM13677p3);
        }
        Drawable drawableM13668g2 = c3419zM13661v.m13668g(AbstractC6399j.f24549d3);
        if (drawableM13668g2 != null) {
            setLogo(drawableM13668g2);
        }
        CharSequence charSequenceM13677p4 = c3419zM13661v.m13677p(AbstractC6399j.f24554e3);
        if (!TextUtils.isEmpty(charSequenceM13677p4)) {
            setLogoDescription(charSequenceM13677p4);
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24639v3)) {
            setTitleTextColor(c3419zM13661v.m13664c(AbstractC6399j.f24639v3));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24594m3)) {
            setSubtitleTextColor(c3419zM13661v.m13664c(AbstractC6399j.f24594m3));
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24564g3)) {
            m13618x(c3419zM13661v.m13675n(AbstractC6399j.f24564g3, 0));
        }
        c3419zM13661v.m13682x();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m13612g();
        }
        ImageButton imageButton = this.f12540n;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m13612g();
            this.f12540n.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f12540n;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f12538f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m13588i();
            if (!m13598z(this.f12537e)) {
                m13586c(this.f12537e, true);
            }
        } else {
            ImageView imageView = this.f12537e;
            if (imageView != null && m13598z(imageView)) {
                removeView(this.f12537e);
                this.f12518K.remove(this.f12537e);
            }
        }
        ImageView imageView2 = this.f12537e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m13588i();
        }
        ImageView imageView = this.f12537e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m13591l();
        }
        ImageButton imageButton = this.f12536d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            AbstractC3429e0.m13735a(this.f12536d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m13591l();
            if (!m13598z(this.f12536d)) {
                m13586c(this.f12536d, true);
            }
        } else {
            ImageButton imageButton = this.f12536d;
            if (imageButton != null && m13598z(imageButton)) {
                removeView(this.f12536d);
                this.f12518K.remove(this.f12536d);
            }
        }
        ImageButton imageButton2 = this.f12536d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f12535c;
            if (textView != null && m13598z(textView)) {
                removeView(this.f12535c);
                this.f12518K.remove(this.f12535c);
            }
        } else {
            if (this.f12535c == null) {
                Context context = getContext();
                C3385C c3385c = new C3385C(context);
                this.f12535c = c3385c;
                c3385c.setSingleLine();
                this.f12535c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f12545s;
                if (i10 != 0) {
                    this.f12535c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f12514G;
                if (colorStateList != null) {
                    this.f12535c.setTextColor(colorStateList);
                }
            }
            if (!m13598z(this.f12535c)) {
                m13586c(this.f12535c, true);
            }
        }
        TextView textView2 = this.f12535c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f12512E = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f12514G = colorStateList;
        TextView textView = this.f12535c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f12533b;
            if (textView != null && m13598z(textView)) {
                removeView(this.f12533b);
                this.f12518K.remove(this.f12533b);
            }
        } else {
            if (this.f12533b == null) {
                Context context = getContext();
                C3385C c3385c = new C3385C(context);
                this.f12533b = c3385c;
                c3385c.setSingleLine();
                this.f12533b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f12544r;
                if (i10 != 0) {
                    this.f12533b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f12513F;
                if (colorStateList != null) {
                    this.f12533b.setTextColor(colorStateList);
                }
            }
            if (!m13598z(this.f12533b)) {
                m13586c(this.f12533b, true);
            }
        }
        TextView textView2 = this.f12533b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f12511D = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f12513F = colorStateList;
        TextView textView = this.f12533b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3412i extends AbstractC2105a {
        public static final Parcelable.Creator<C3412i> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        int f12561c;

        /* JADX INFO: renamed from: d */
        boolean f12562d;

        /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3412i createFromParcel(Parcel parcel) {
                return new C3412i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3412i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3412i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C3412i[] newArray(int i10) {
                return new C3412i[i10];
            }
        }

        public C3412i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f12561c = parcel.readInt();
            this.f12562d = parcel.readInt() != 0;
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f12561c);
            parcel.writeInt(this.f12562d ? 1 : 0);
        }

        public C3412i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C3409f implements InterfaceC3366j {

        /* JADX INFO: renamed from: a */
        C3361e f12557a;

        /* JADX INFO: renamed from: b */
        C3363g f12558b;

        C3409f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: c */
        public void mo13114c(boolean z10) {
            if (this.f12558b != null) {
                C3361e c3361e = this.f12557a;
                if (c3361e != null) {
                    int size = c3361e.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f12557a.getItem(i10) == this.f12558b) {
                            return;
                        }
                    }
                }
                mo13115e(this.f12557a, this.f12558b);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: d */
        public boolean mo13136d() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: e */
        public boolean mo13115e(C3361e c3361e, C3363g c3363g) {
            KeyEvent.Callback callback = Toolbar.this.f12541o;
            if (callback instanceof InterfaceC3348c) {
                ((InterfaceC3348c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f12541o);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f12540n);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f12541o = null;
            toolbar3.m13608a();
            this.f12558b = null;
            Toolbar.this.requestLayout();
            c3363g.m13234r(false);
            Toolbar.this.m13607Q();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: f */
        public boolean mo13116f(C3361e c3361e, C3363g c3363g) {
            Toolbar.this.m13612g();
            ViewParent parent = Toolbar.this.f12540n.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f12540n);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f12540n);
            }
            Toolbar.this.f12541o = c3363g.getActionView();
            this.f12558b = c3363g;
            ViewParent parent2 = Toolbar.this.f12541o.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f12541o);
                }
                C3410g c3410gGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c3410gGenerateDefaultLayoutParams.f11787a = (toolbar4.f12546t & 112) | 8388611;
                c3410gGenerateDefaultLayoutParams.f12560b = 2;
                toolbar4.f12541o.setLayoutParams(c3410gGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f12541o);
            }
            Toolbar.this.m13601I();
            Toolbar.this.requestLayout();
            c3363g.m13234r(true);
            KeyEvent.Callback callback = Toolbar.this.f12541o;
            if (callback instanceof InterfaceC3348c) {
                ((InterfaceC3348c) callback).onActionViewExpanded();
            }
            Toolbar.this.m13607Q();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: h */
        public void mo13118h(Context context, C3361e c3361e) {
            C3363g c3363g;
            C3361e c3361e2 = this.f12557a;
            if (c3361e2 != null && (c3363g = this.f12558b) != null) {
                c3361e2.mo13198f(c3363g);
            }
            this.f12557a = c3361e;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: j */
        public boolean mo13120j(SubMenuC3369m subMenuC3369m) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j
        /* JADX INFO: renamed from: b */
        public void mo13113b(C3361e c3361e, boolean z10) {
        }
    }

    public void setOnMenuItemClickListener(InterfaceC3411h interfaceC3411h) {
    }
}
