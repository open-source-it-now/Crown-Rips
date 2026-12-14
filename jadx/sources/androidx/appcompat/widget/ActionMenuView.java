package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C3361e;
import androidx.appcompat.view.menu.C3363g;
import androidx.appcompat.view.menu.InterfaceC3366j;
import androidx.appcompat.view.menu.InterfaceC3367k;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends AbstractC3395L implements C3361e.b, InterfaceC3367k {

    /* JADX INFO: renamed from: A */
    private InterfaceC3366j.a f12309A;

    /* JADX INFO: renamed from: B */
    C3361e.a f12310B;

    /* JADX INFO: renamed from: C */
    private boolean f12311C;

    /* JADX INFO: renamed from: D */
    private int f12312D;

    /* JADX INFO: renamed from: E */
    private int f12313E;

    /* JADX INFO: renamed from: F */
    private int f12314F;

    /* JADX INFO: renamed from: G */
    InterfaceC3383e f12315G;

    /* JADX INFO: renamed from: v */
    private C3361e f12316v;

    /* JADX INFO: renamed from: w */
    private Context f12317w;

    /* JADX INFO: renamed from: x */
    private int f12318x;

    /* JADX INFO: renamed from: y */
    private boolean f12319y;

    /* JADX INFO: renamed from: z */
    private C3424c f12320z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3379a {
        /* JADX INFO: renamed from: a */
        boolean mo13096a();

        /* JADX INFO: renamed from: c */
        boolean mo13097c();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3381c extends AbstractC3395L.a {

        /* JADX INFO: renamed from: a */
        public boolean f12321a;

        /* JADX INFO: renamed from: b */
        public int f12322b;

        /* JADX INFO: renamed from: c */
        public int f12323c;

        /* JADX INFO: renamed from: d */
        public boolean f12324d;

        /* JADX INFO: renamed from: e */
        public boolean f12325e;

        /* JADX INFO: renamed from: f */
        boolean f12326f;

        public C3381c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C3381c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C3381c(C3381c c3381c) {
            super((ViewGroup.LayoutParams) c3381c);
            this.f12321a = c3381c.f12321a;
        }

        public C3381c(int i10, int i11) {
            super(i10, i11);
            this.f12321a = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C3382d implements C3361e.a {
        C3382d() {
        }

        @Override // androidx.appcompat.view.menu.C3361e.a
        /* JADX INFO: renamed from: a */
        public boolean mo12917a(C3361e c3361e, MenuItem menuItem) {
            InterfaceC3383e interfaceC3383e = ActionMenuView.this.f12315G;
            return interfaceC3383e != null && interfaceC3383e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C3361e.a
        /* JADX INFO: renamed from: b */
        public void mo12919b(C3361e c3361e) {
            C3361e.a aVar = ActionMenuView.this.f12310B;
            if (aVar != null) {
                aVar.mo12919b(c3361e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3383e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX INFO: renamed from: J */
    static int m13297J(View view, int i10, int i11, int i12, int i13) {
        int i14;
        C3381c c3381c = (C3381c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z10 = false;
        boolean z11 = actionMenuItemView != null && actionMenuItemView.m13100t();
        if (i11 > 0) {
            i14 = 2;
            if (!z11 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z11 || i15 >= 2) {
                    i14 = i15;
                }
            } else {
                i14 = 0;
            }
        } else {
            i14 = 0;
        }
        if (!c3381c.f12321a && z11) {
            z10 = true;
        }
        c3381c.f12324d = z10;
        c3381c.f12322b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), iMakeMeasureSpec);
        return i14;
    }

    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX INFO: renamed from: K */
    private void m13298K(int i10, int i11) {
        long j10;
        int i12;
        boolean z10;
        ?? r10;
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i14 = size - paddingLeft;
        int i15 = this.f12313E;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = i15 + (i17 / i16);
        int childCount = getChildCount();
        int iMax = 0;
        int i19 = 0;
        boolean z11 = false;
        int i20 = 0;
        int iMax2 = 0;
        int i21 = 0;
        long j11 = 0;
        while (i19 < childCount) {
            View childAt = getChildAt(i19);
            int i22 = size2;
            if (childAt.getVisibility() == 8) {
                i13 = i18;
            } else {
                boolean z12 = childAt instanceof ActionMenuItemView;
                i20++;
                if (z12) {
                    int i23 = this.f12314F;
                    r10 = 0;
                    childAt.setPadding(i23, 0, i23, 0);
                } else {
                    r10 = 0;
                }
                C3381c c3381c = (C3381c) childAt.getLayoutParams();
                c3381c.f12326f = r10;
                c3381c.f12323c = r10;
                c3381c.f12322b = r10;
                c3381c.f12324d = r10;
                ((LinearLayout.LayoutParams) c3381c).leftMargin = r10;
                ((LinearLayout.LayoutParams) c3381c).rightMargin = r10;
                c3381c.f12325e = z12 && ((ActionMenuItemView) childAt).m13100t();
                int iM13297J = m13297J(childAt, i18, c3381c.f12321a ? 1 : i16, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM13297J);
                i13 = i18;
                if (c3381c.f12324d) {
                    i21++;
                }
                if (c3381c.f12321a) {
                    z11 = true;
                }
                i16 -= iM13297J;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM13297J == 1) {
                    j11 |= (long) (1 << i19);
                }
            }
            i19++;
            size2 = i22;
            i18 = i13;
        }
        int i24 = size2;
        int i25 = i18;
        char c10 = 2;
        boolean z13 = z11 && i20 == 2;
        boolean z14 = false;
        while (true) {
            if (i21 <= 0 || i16 <= 0) {
                j10 = 1;
                break;
            }
            int i26 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            long j12 = 0;
            char c11 = c10;
            int i27 = 0;
            int i28 = 0;
            j10 = 1;
            while (i28 < childCount) {
                C3381c c3381c2 = (C3381c) getChildAt(i28).getLayoutParams();
                boolean z15 = z13;
                if (c3381c2.f12324d) {
                    int i29 = c3381c2.f12322b;
                    if (i29 < i26) {
                        j12 = 1 << i28;
                        i26 = i29;
                        i27 = 1;
                    } else if (i29 == i26) {
                        j12 |= 1 << i28;
                        i27++;
                    }
                }
                i28++;
                z13 = z15;
            }
            boolean z16 = z13;
            j11 |= j12;
            if (i27 > i16) {
                break;
            }
            int i30 = i26 + 1;
            int i31 = 0;
            while (i31 < childCount) {
                View childAt2 = getChildAt(i31);
                C3381c c3381c3 = (C3381c) childAt2.getLayoutParams();
                long j13 = 1 << i31;
                if ((j12 & j13) == 0) {
                    if (c3381c3.f12322b == i30) {
                        j11 |= j13;
                    }
                    i31 = i31;
                } else {
                    if (!z16 || !c3381c3.f12325e) {
                        z10 = true;
                    } else if (i16 == 1) {
                        int i32 = this.f12314F;
                        z10 = true;
                        childAt2.setPadding(i32 + i25, 0, i32, 0);
                    } else {
                        z10 = true;
                    }
                    c3381c3.f12322b++;
                    c3381c3.f12326f = z10;
                    i16--;
                }
                i31++;
            }
            c10 = c11;
            z13 = z16;
            z14 = true;
        }
        boolean z17 = !z11 && i20 == 1;
        if (i16 <= 0 || j11 == 0 || (i16 >= i20 - 1 && !z17 && iMax2 <= 1)) {
            i12 = 0;
        } else {
            float fBitCount = Long.bitCount(j11);
            if (z17) {
                i12 = 0;
            } else {
                if ((j11 & j10) != 0) {
                    i12 = 0;
                    if (!((C3381c) getChildAt(0).getLayoutParams()).f12325e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i12 = 0;
                }
                int i33 = childCount - 1;
                if ((j11 & ((long) (1 << i33))) != 0 && !((C3381c) getChildAt(i33).getLayoutParams()).f12325e) {
                    fBitCount -= 0.5f;
                }
            }
            int i34 = fBitCount > 0.0f ? (int) ((i16 * i25) / fBitCount) : i12;
            boolean z18 = z14;
            for (int i35 = i12; i35 < childCount; i35++) {
                if ((j11 & ((long) (1 << i35))) != 0) {
                    View childAt3 = getChildAt(i35);
                    C3381c c3381c4 = (C3381c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c3381c4.f12323c = i34;
                        c3381c4.f12326f = true;
                        if (i35 == 0 && !c3381c4.f12325e) {
                            ((LinearLayout.LayoutParams) c3381c4).leftMargin = (-i34) / 2;
                        }
                        z18 = true;
                    } else if (c3381c4.f12321a) {
                        c3381c4.f12323c = i34;
                        c3381c4.f12326f = true;
                        ((LinearLayout.LayoutParams) c3381c4).rightMargin = (-i34) / 2;
                        z18 = true;
                    } else {
                        if (i35 != 0) {
                            ((LinearLayout.LayoutParams) c3381c4).leftMargin = i34 / 2;
                        }
                        if (i35 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c3381c4).rightMargin = i34 / 2;
                        }
                    }
                }
            }
            z14 = z18;
        }
        if (z14) {
            for (int i36 = i12; i36 < childCount; i36++) {
                View childAt4 = getChildAt(i36);
                C3381c c3381c5 = (C3381c) childAt4.getLayoutParams();
                if (c3381c5.f12326f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c3381c5.f12322b * i25) + c3381c5.f12323c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i14, mode != 1073741824 ? iMax : i24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AbstractC3395L
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C3381c generateDefaultLayoutParams() {
        C3381c c3381c = new C3381c(-2, -2);
        ((LinearLayout.LayoutParams) c3381c).gravity = 16;
        return c3381c;
    }

    @Override // androidx.appcompat.widget.AbstractC3395L
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C3381c generateLayoutParams(AttributeSet attributeSet) {
        return new C3381c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AbstractC3395L
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C3381c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C3381c c3381c = layoutParams instanceof C3381c ? new C3381c((C3381c) layoutParams) : new C3381c(layoutParams);
        if (((LinearLayout.LayoutParams) c3381c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c3381c).gravity = 16;
        }
        return c3381c;
    }

    /* JADX INFO: renamed from: D */
    public C3381c m13302D() {
        C3381c c3381cGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c3381cGenerateDefaultLayoutParams.f12321a = true;
        return c3381cGenerateDefaultLayoutParams;
    }

    /* JADX INFO: renamed from: E */
    protected boolean m13303E(int i10) {
        boolean zMo13096a = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof InterfaceC3379a)) {
            zMo13096a = ((InterfaceC3379a) childAt).mo13096a();
        }
        return (i10 <= 0 || !(childAt2 instanceof InterfaceC3379a)) ? zMo13096a : ((InterfaceC3379a) childAt2).mo13097c() | zMo13096a;
    }

    /* JADX INFO: renamed from: F */
    public boolean m13304F() {
        C3424c c3424c = this.f12320z;
        return c3424c != null && c3424c.m13699B();
    }

    /* JADX INFO: renamed from: G */
    public boolean m13305G() {
        C3424c c3424c = this.f12320z;
        return c3424c != null && c3424c.m13701D();
    }

    /* JADX INFO: renamed from: H */
    public boolean m13306H() {
        C3424c c3424c = this.f12320z;
        return c3424c != null && c3424c.m13702E();
    }

    /* JADX INFO: renamed from: I */
    public boolean m13307I() {
        return this.f12319y;
    }

    /* JADX INFO: renamed from: L */
    public C3361e m13308L() {
        return this.f12316v;
    }

    /* JADX INFO: renamed from: M */
    public void m13309M(InterfaceC3366j.a aVar, C3361e.a aVar2) {
        this.f12309A = aVar;
        this.f12310B = aVar2;
    }

    /* JADX INFO: renamed from: N */
    public boolean m13310N() {
        C3424c c3424c = this.f12320z;
        return c3424c != null && c3424c.m13708K();
    }

    @Override // androidx.appcompat.view.menu.C3361e.b
    /* JADX INFO: renamed from: a */
    public boolean mo13104a(C3363g c3363g) {
        return this.f12316v.m13177M(c3363g, 0);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k
    /* JADX INFO: renamed from: b */
    public void mo13105b(C3361e c3361e) {
        this.f12316v = c3361e;
    }

    @Override // androidx.appcompat.widget.AbstractC3395L, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3381c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f12316v == null) {
            Context context = getContext();
            C3361e c3361e = new C3361e(context);
            this.f12316v = c3361e;
            c3361e.mo13182S(new C3382d());
            C3424c c3424c = new C3424c(context);
            this.f12320z = c3424c;
            c3424c.m13707J(true);
            C3424c c3424c2 = this.f12320z;
            InterfaceC3366j.a c3380b = this.f12309A;
            if (c3380b == null) {
                c3380b = new C3380b();
            }
            c3424c2.mo13117g(c3380b);
            this.f12316v.m13193c(this.f12320z, this.f12317w);
            this.f12320z.m13705H(this);
        }
        return this.f12316v;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f12320z.m13698A();
    }

    public int getPopupTheme() {
        return this.f12318x;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C3424c c3424c = this.f12320z;
        if (c3424c != null) {
            c3424c.mo13114c(false);
            if (this.f12320z.m13702E()) {
                this.f12320z.m13699B();
                this.f12320z.m13708K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m13314z();
    }

    @Override // androidx.appcompat.widget.AbstractC3395L, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int width;
        int paddingLeft;
        if (!this.f12311C) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i14 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i15 = i12 - i10;
        int paddingRight = (i15 - getPaddingRight()) - getPaddingLeft();
        boolean zM13740b = AbstractC3433g0.m13740b(this);
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                C3381c c3381c = (C3381c) childAt.getLayoutParams();
                if (c3381c.f12321a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m13303E(i18)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM13740b) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c3381c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c3381c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i19 = i14 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i19, width, measuredHeight + i19);
                    paddingRight -= measuredWidth;
                    i16 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c3381c).leftMargin) + ((LinearLayout.LayoutParams) c3381c).rightMargin;
                    m13303E(i18);
                    i17++;
                }
            }
        }
        if (childCount == 1 && i16 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i20 = (i15 / 2) - (measuredWidth2 / 2);
            int i21 = i14 - (measuredHeight2 / 2);
            childAt2.layout(i20, i21, measuredWidth2 + i20, measuredHeight2 + i21);
            return;
        }
        int i22 = i17 - (i16 ^ 1);
        int iMax = Math.max(0, i22 > 0 ? paddingRight / i22 : 0);
        if (zM13740b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i23 = 0; i23 < childCount; i23++) {
                View childAt3 = getChildAt(i23);
                C3381c c3381c2 = (C3381c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c3381c2.f12321a) {
                    int i24 = width2 - ((LinearLayout.LayoutParams) c3381c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i25 = i14 - (measuredHeight3 / 2);
                    childAt3.layout(i24 - measuredWidth3, i25, i24, measuredHeight3 + i25);
                    width2 = i24 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c3381c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt4 = getChildAt(i26);
            C3381c c3381c3 = (C3381c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c3381c3.f12321a) {
                int i27 = paddingLeft2 + ((LinearLayout.LayoutParams) c3381c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i28 = i14 - (measuredHeight4 / 2);
                childAt4.layout(i27, i28, i27 + measuredWidth4, measuredHeight4 + i28);
                paddingLeft2 = i27 + measuredWidth4 + ((LinearLayout.LayoutParams) c3381c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3395L, android.view.View
    protected void onMeasure(int i10, int i11) {
        C3361e c3361e;
        boolean z10 = this.f12311C;
        boolean z11 = View.MeasureSpec.getMode(i10) == 1073741824;
        this.f12311C = z11;
        if (z10 != z11) {
            this.f12312D = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f12311C && (c3361e = this.f12316v) != null && size != this.f12312D) {
            this.f12312D = size;
            c3361e.m13176L(true);
        }
        int childCount = getChildCount();
        if (this.f12311C && childCount > 0) {
            m13298K(i10, i11);
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            C3381c c3381c = (C3381c) getChildAt(i12).getLayoutParams();
            ((LinearLayout.LayoutParams) c3381c).rightMargin = 0;
            ((LinearLayout.LayoutParams) c3381c).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f12320z.m13704G(z10);
    }

    public void setOnMenuItemClickListener(InterfaceC3383e interfaceC3383e) {
        this.f12315G = interfaceC3383e;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f12320z.m13706I(drawable);
    }

    public void setOverflowReserved(boolean z10) {
        this.f12319y = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f12318x != i10) {
            this.f12318x = i10;
            if (i10 == 0) {
                this.f12317w = getContext();
            } else {
                this.f12317w = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(C3424c c3424c) {
        this.f12320z = c3424c;
        c3424c.m13705H(this);
    }

    /* JADX INFO: renamed from: z */
    public void m13314z() {
        C3424c c3424c = this.f12320z;
        if (c3424c != null) {
            c3424c.m13709y();
        }
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f12313E = (int) (56.0f * f10);
        this.f12314F = (int) (f10 * 4.0f);
        this.f12317w = context;
        this.f12318x = 0;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionMenuView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3380b implements InterfaceC3366j.a {
        C3380b() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: c */
        public boolean mo12936c(C3361e c3361e) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3366j.a
        /* JADX INFO: renamed from: b */
        public void mo12935b(C3361e c3361e, boolean z10) {
        }
    }
}
