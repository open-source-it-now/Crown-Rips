package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.AbstractC3347b;
import androidx.appcompat.view.menu.C3361e;
import p156N.AbstractC1618W;
import p156N.C1633f0;
import p376f.AbstractC6390a;
import p376f.AbstractC6395f;
import p376f.AbstractC6396g;
import p376f.AbstractC6399j;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC3420a {

    /* JADX INFO: renamed from: o */
    private CharSequence f12257o;

    /* JADX INFO: renamed from: p */
    private CharSequence f12258p;

    /* JADX INFO: renamed from: q */
    private View f12259q;

    /* JADX INFO: renamed from: r */
    private View f12260r;

    /* JADX INFO: renamed from: s */
    private View f12261s;

    /* JADX INFO: renamed from: t */
    private LinearLayout f12262t;

    /* JADX INFO: renamed from: u */
    private TextView f12263u;

    /* JADX INFO: renamed from: v */
    private TextView f12264v;

    /* JADX INFO: renamed from: w */
    private int f12265w;

    /* JADX INFO: renamed from: x */
    private int f12266x;

    /* JADX INFO: renamed from: y */
    private boolean f12267y;

    /* JADX INFO: renamed from: z */
    private int f12268z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewOnClickListenerC3372a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3347b f12269a;

        ViewOnClickListenerC3372a(AbstractC3347b abstractC3347b) {
            this.f12269a = abstractC3347b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f12269a.mo13036c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: i */
    private void m13267i() {
        if (this.f12262t == null) {
            LayoutInflater.from(getContext()).inflate(AbstractC6396g.f24384a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f12262t = linearLayout;
            this.f12263u = (TextView) linearLayout.findViewById(AbstractC6395f.f24362e);
            this.f12264v = (TextView) this.f12262t.findViewById(AbstractC6395f.f24361d);
            if (this.f12265w != 0) {
                this.f12263u.setTextAppearance(getContext(), this.f12265w);
            }
            if (this.f12266x != 0) {
                this.f12264v.setTextAppearance(getContext(), this.f12266x);
            }
        }
        this.f12263u.setText(this.f12257o);
        this.f12264v.setText(this.f12258p);
        boolean zIsEmpty = TextUtils.isEmpty(this.f12257o);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f12258p);
        this.f12264v.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f12262t.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f12262t.getParent() == null) {
            addView(this.f12262t);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3420a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ C1633f0 mo13268f(int i10, long j10) {
        return super.mo13268f(i10, j10);
    }

    /* JADX INFO: renamed from: g */
    public void m13269g() {
        if (this.f12259q == null) {
            m13272k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbstractC3420a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbstractC3420a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f12258p;
    }

    public CharSequence getTitle() {
        return this.f12257o;
    }

    /* JADX INFO: renamed from: h */
    public void m13270h(AbstractC3347b abstractC3347b) {
        View view = this.f12259q;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f12268z, (ViewGroup) this, false);
            this.f12259q = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f12259q);
        }
        View viewFindViewById = this.f12259q.findViewById(AbstractC6395f.f24366i);
        this.f12260r = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC3372a(abstractC3347b));
        C3361e c3361e = (C3361e) abstractC3347b.mo13038e();
        C3424c c3424c = this.f12639d;
        if (c3424c != null) {
            c3424c.m13709y();
        }
        C3424c c3424c2 = new C3424c(getContext());
        this.f12639d = c3424c2;
        c3424c2.m13707J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c3361e.m13193c(this.f12639d, this.f12637b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f12639d.mo13125o(this);
        this.f12638c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f12638c, layoutParams);
    }

    /* JADX INFO: renamed from: j */
    public boolean m13271j() {
        return this.f12267y;
    }

    /* JADX INFO: renamed from: k */
    public void m13272k() {
        removeAllViews();
        this.f12261s = null;
        this.f12638c = null;
        this.f12639d = null;
        View view = this.f12260r;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m13273l() {
        C3424c c3424c = this.f12639d;
        if (c3424c != null) {
            return c3424c.m13708K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C3424c c3424c = this.f12639d;
        if (c3424c != null) {
            c3424c.m13699B();
            this.f12639d.m13700C();
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3420a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zM13740b = AbstractC3433g0.m13740b(this);
        int paddingRight = zM13740b ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f12259q;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f12259q.getLayoutParams();
            int i14 = zM13740b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zM13740b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM13685d = AbstractC3420a.m13685d(paddingRight, i14, zM13740b);
            paddingRight = AbstractC3420a.m13685d(iM13685d + m13687e(this.f12259q, iM13685d, paddingTop, paddingTop2, zM13740b), i15, zM13740b);
        }
        int iM13687e = paddingRight;
        LinearLayout linearLayout = this.f12262t;
        if (linearLayout != null && this.f12261s == null && linearLayout.getVisibility() != 8) {
            iM13687e += m13687e(this.f12262t, iM13687e, paddingTop, paddingTop2, zM13740b);
        }
        View view2 = this.f12261s;
        if (view2 != null) {
            m13687e(view2, iM13687e, paddingTop, paddingTop2, zM13740b);
        }
        int paddingLeft = zM13740b ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f12638c;
        if (actionMenuView != null) {
            m13687e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM13740b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f12640e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f12259q;
        if (view != null) {
            int iM13686c = m13686c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f12259q.getLayoutParams();
            paddingLeft = iM13686c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f12638c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m13686c(this.f12638c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f12262t;
        if (linearLayout != null && this.f12261s == null) {
            if (this.f12267y) {
                this.f12262t.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f12262t.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f12262t.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = m13686c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f12261s;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f12261s.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f12640e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.AbstractC3420a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbstractC3420a
    public void setContentHeight(int i10) {
        this.f12640e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f12261s;
        if (view2 != null) {
            removeView(view2);
        }
        this.f12261s = view;
        if (view != null && (linearLayout = this.f12262t) != null) {
            removeView(linearLayout);
            this.f12262t = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f12258p = charSequence;
        m13267i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f12257o = charSequence;
        m13267i();
        AbstractC1618W.m6110l0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f12267y) {
            requestLayout();
        }
        this.f12267y = z10;
    }

    @Override // androidx.appcompat.widget.AbstractC3420a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6390a.f24274g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24650y, i10, 0);
        setBackground(c3419zM13661v.m13668g(AbstractC6399j.f24655z));
        this.f12265w = c3419zM13661v.m13675n(AbstractC6399j.f24434D, 0);
        this.f12266x = c3419zM13661v.m13675n(AbstractC6399j.f24429C, 0);
        this.f12640e = c3419zM13661v.m13674m(AbstractC6399j.f24424B, 0);
        this.f12268z = c3419zM13661v.m13675n(AbstractC6399j.f24419A, AbstractC6396g.f24387d);
        c3419zM13661v.m13682x();
    }
}
