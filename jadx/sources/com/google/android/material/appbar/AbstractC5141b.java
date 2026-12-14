package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import p072G.AbstractC0760a;
import p156N.C1669x0;

/* JADX INFO: renamed from: com.google.android.material.appbar.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5141b extends AbstractC5142c {

    /* JADX INFO: renamed from: d */
    final Rect f20379d;

    /* JADX INFO: renamed from: e */
    final Rect f20380e;

    /* JADX INFO: renamed from: f */
    private int f20381f;

    /* JADX INFO: renamed from: g */
    private int f20382g;

    public AbstractC5141b() {
        this.f20379d = new Rect();
        this.f20380e = new Rect();
        this.f20381f = 0;
    }

    /* JADX INFO: renamed from: L */
    private static int m22407L(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // com.google.android.material.appbar.AbstractC5142c
    /* JADX INFO: renamed from: F */
    protected void mo22408F(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View viewMo22393G = mo22393G(coordinatorLayout.m14365q(view));
        if (viewMo22393G == null) {
            super.mo22408F(coordinatorLayout, view, i10);
            this.f20381f = 0;
            return;
        }
        CoordinatorLayout.C3529e c3529e = (CoordinatorLayout.C3529e) view.getLayoutParams();
        Rect rect = this.f20379d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3529e).leftMargin, viewMo22393G.getBottom() + ((ViewGroup.MarginLayoutParams) c3529e).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c3529e).rightMargin, ((coordinatorLayout.getHeight() + viewMo22393G.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c3529e).bottomMargin);
        C1669x0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left += lastWindowInsets.m6404j();
            rect.right -= lastWindowInsets.m6405k();
        }
        Rect rect2 = this.f20380e;
        Gravity.apply(m22407L(c3529e.f13847c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int iM22409H = m22409H(viewMo22393G);
        view.layout(rect2.left, rect2.top - iM22409H, rect2.right, rect2.bottom - iM22409H);
        this.f20381f = rect2.top - viewMo22393G.getBottom();
    }

    /* JADX INFO: renamed from: G */
    abstract View mo22393G(List list);

    /* JADX INFO: renamed from: H */
    final int m22409H(View view) {
        if (this.f20382g == 0) {
            return 0;
        }
        float fMo22394I = mo22394I(view);
        int i10 = this.f20382g;
        return AbstractC0760a.m2998b((int) (fMo22394I * i10), 0, i10);
    }

    /* JADX INFO: renamed from: I */
    abstract float mo22394I(View view);

    /* JADX INFO: renamed from: J */
    int mo22395J(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: K */
    final int m22410K() {
        return this.f20381f;
    }

    /* JADX INFO: renamed from: M */
    public final void m22411M(int i10) {
        this.f20382g = i10;
    }

    /* JADX INFO: renamed from: N */
    protected boolean mo22412N() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: m */
    public boolean mo14387m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        View viewMo22393G;
        C1669x0 lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewMo22393G = mo22393G(coordinatorLayout.m14365q(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (viewMo22393G.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m6406l() + lastWindowInsets.m6403i();
        }
        int iMo22395J = size + mo22395J(viewMo22393G);
        int measuredHeight = viewMo22393G.getMeasuredHeight();
        if (mo22412N()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo22395J -= measuredHeight;
        }
        coordinatorLayout.m14355H(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iMo22395J, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), i13);
        return true;
    }

    public AbstractC5141b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20379d = new Rect();
        this.f20380e = new Rect();
        this.f20381f = 0;
    }
}
