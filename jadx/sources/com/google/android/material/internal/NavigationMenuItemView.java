package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C3363g;
import androidx.appcompat.view.menu.InterfaceC3367k;
import androidx.appcompat.widget.AbstractC3395L;
import androidx.appcompat.widget.AbstractC3429e0;
import androidx.core.widget.AbstractC3576i;
import p012B.AbstractC0100k;
import p036D.AbstractC0428a;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1788d;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;
import p376f.AbstractC6390a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class NavigationMenuItemView extends AbstractC5218d implements InterfaceC3367k.a {

    /* JADX INFO: renamed from: M */
    private static final int[] f20948M = {R.attr.state_checked};

    /* JADX INFO: renamed from: B */
    private int f20949B;

    /* JADX INFO: renamed from: C */
    private boolean f20950C;

    /* JADX INFO: renamed from: D */
    boolean f20951D;

    /* JADX INFO: renamed from: E */
    boolean f20952E;

    /* JADX INFO: renamed from: F */
    private final CheckedTextView f20953F;

    /* JADX INFO: renamed from: G */
    private FrameLayout f20954G;

    /* JADX INFO: renamed from: H */
    private C3363g f20955H;

    /* JADX INFO: renamed from: I */
    private ColorStateList f20956I;

    /* JADX INFO: renamed from: J */
    private boolean f20957J;

    /* JADX INFO: renamed from: K */
    private Drawable f20958K;

    /* JADX INFO: renamed from: L */
    private final C1622a f20959L;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5214a extends C1622a {
        C5214a() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            c1759i.m6920n0(NavigationMenuItemView.this.f20951D);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: A */
    private StateListDrawable m23146A() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(AbstractC6390a.f24287t, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f20948M, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: B */
    private boolean m23147B() {
        return this.f20955H.getTitle() == null && this.f20955H.getIcon() == null && this.f20955H.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f20954G == null) {
                this.f20954G = (FrameLayout) ((ViewStub) findViewById(AbstractC1789e.f6023e)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f20954G.removeAllViews();
            this.f20954G.addView(view);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m23148z() {
        if (m23147B()) {
            this.f20953F.setVisibility(8);
            FrameLayout frameLayout = this.f20954G;
            if (frameLayout != null) {
                AbstractC3395L.a aVar = (AbstractC3395L.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f20954G.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f20953F.setVisibility(0);
        FrameLayout frameLayout2 = this.f20954G;
        if (frameLayout2 != null) {
            AbstractC3395L.a aVar2 = (AbstractC3395L.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f20954G.setLayoutParams(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    /* JADX INFO: renamed from: d */
    public boolean mo13098d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    /* JADX INFO: renamed from: e */
    public void mo13099e(C3363g c3363g, int i10) {
        this.f20955H = c3363g;
        if (c3363g.getItemId() > 0) {
            setId(c3363g.getItemId());
        }
        setVisibility(c3363g.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            setBackground(m23146A());
        }
        setCheckable(c3363g.isCheckable());
        setChecked(c3363g.isChecked());
        setEnabled(c3363g.isEnabled());
        setTitle(c3363g.getTitle());
        setIcon(c3363g.getIcon());
        setActionView(c3363g.getActionView());
        setContentDescription(c3363g.getContentDescription());
        AbstractC3429e0.m13735a(this, c3363g.getTooltipText());
        m23148z();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3367k.a
    public C3363g getItemData() {
        return this.f20955H;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        C3363g c3363g = this.f20955H;
        if (c3363g != null && c3363g.isCheckable() && this.f20955H.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f20948M);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f20951D != z10) {
            this.f20951D = z10;
            this.f20959L.mo6227l(this.f20953F, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f20953F.setChecked(z10);
        CheckedTextView checkedTextView = this.f20953F;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.f20952E) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f20957J) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = AbstractC0428a.m1628r(drawable).mutate();
                drawable.setTintList(this.f20956I);
            }
            int i10 = this.f20949B;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f20950C) {
            if (this.f20958K == null) {
                Drawable drawableM436f = AbstractC0100k.m436f(getResources(), AbstractC1788d.f6002i, getContext().getTheme());
                this.f20958K = drawableM436f;
                if (drawableM436f != null) {
                    int i11 = this.f20949B;
                    drawableM436f.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f20958K;
        }
        this.f20953F.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f20953F.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f20949B = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f20956I = colorStateList;
        this.f20957J = colorStateList != null;
        C3363g c3363g = this.f20955H;
        if (c3363g != null) {
            setIcon(c3363g.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f20953F.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f20950C = z10;
    }

    public void setTextAppearance(int i10) {
        AbstractC3576i.m14783l(this.f20953F, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f20953F.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f20953F.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20952E = true;
        C5214a c5214a = new C5214a();
        this.f20959L = c5214a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(AbstractC1791g.f6046a, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(AbstractC1787c.f5969b));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(AbstractC1789e.f6024f);
        this.f20953F = checkedTextView;
        AbstractC1618W.m6104i0(checkedTextView, c5214a);
    }
}
