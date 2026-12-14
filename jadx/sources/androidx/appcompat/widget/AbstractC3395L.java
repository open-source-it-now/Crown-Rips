package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import p156N.AbstractC1618W;
import p156N.AbstractC1656r;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3395L extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private boolean f12426a;

    /* JADX INFO: renamed from: b */
    private int f12427b;

    /* JADX INFO: renamed from: c */
    private int f12428c;

    /* JADX INFO: renamed from: d */
    private int f12429d;

    /* JADX INFO: renamed from: e */
    private int f12430e;

    /* JADX INFO: renamed from: f */
    private int f12431f;

    /* JADX INFO: renamed from: i */
    private float f12432i;

    /* JADX INFO: renamed from: n */
    private boolean f12433n;

    /* JADX INFO: renamed from: o */
    private int[] f12434o;

    /* JADX INFO: renamed from: p */
    private int[] f12435p;

    /* JADX INFO: renamed from: q */
    private Drawable f12436q;

    /* JADX INFO: renamed from: r */
    private int f12437r;

    /* JADX INFO: renamed from: s */
    private int f12438s;

    /* JADX INFO: renamed from: t */
    private int f12439t;

    /* JADX INFO: renamed from: u */
    private int f12440u;

    /* JADX INFO: renamed from: androidx.appcompat.widget.L$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i10, int i11) {
            super(i10, i11);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public AbstractC3395L(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: i */
    private void m13473i(int i10, int i11) {
        AbstractC3395L abstractC3395L;
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i13 = 0;
        while (i13 < i10) {
            View viewM13483q = this.m13483q(i13);
            if (viewM13483q.getVisibility() != 8) {
                a aVar = (a) viewM13483q.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i14 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = viewM13483q.getMeasuredWidth();
                    abstractC3395L = this;
                    i12 = i11;
                    abstractC3395L.measureChildWithMargins(viewM13483q, i12, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i14;
                } else {
                    abstractC3395L = this;
                    i12 = i11;
                }
            } else {
                abstractC3395L = this;
                i12 = i11;
            }
            i13++;
            this = abstractC3395L;
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: j */
    private void m13474j(int i10, int i11) {
        AbstractC3395L abstractC3395L;
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i13 = 0;
        while (i13 < i10) {
            View viewM13483q = this.m13483q(i13);
            if (viewM13483q.getVisibility() != 8) {
                a aVar = (a) viewM13483q.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i14 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = viewM13483q.getMeasuredHeight();
                    abstractC3395L = this;
                    i12 = i11;
                    abstractC3395L.measureChildWithMargins(viewM13483q, iMakeMeasureSpec, 0, i12, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i14;
                } else {
                    abstractC3395L = this;
                    i12 = i11;
                }
            } else {
                abstractC3395L = this;
                i12 = i11;
            }
            i13++;
            this = abstractC3395L;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m13475y(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    /* JADX INFO: renamed from: c */
    void m13476c(Canvas canvas) {
        int right;
        int left;
        int i10;
        int virtualChildCount = getVirtualChildCount();
        boolean zM13740b = AbstractC3433g0.m13740b(this);
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View viewM13483q = m13483q(i11);
            if (viewM13483q != null && viewM13483q.getVisibility() != 8 && m13484r(i11)) {
                a aVar = (a) viewM13483q.getLayoutParams();
                m13479h(canvas, zM13740b ? viewM13483q.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (viewM13483q.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f12437r);
            }
        }
        if (m13484r(virtualChildCount)) {
            View viewM13483q2 = m13483q(virtualChildCount - 1);
            if (viewM13483q2 != null) {
                a aVar2 = (a) viewM13483q2.getLayoutParams();
                if (zM13740b) {
                    left = viewM13483q2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i10 = this.f12437r;
                    right = left - i10;
                } else {
                    right = viewM13483q2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zM13740b) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i10 = this.f12437r;
                right = left - i10;
            }
            m13479h(canvas, right);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    /* JADX INFO: renamed from: f */
    void m13477f(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            View viewM13483q = m13483q(i10);
            if (viewM13483q != null && viewM13483q.getVisibility() != 8 && m13484r(i10)) {
                m13478g(canvas, (viewM13483q.getTop() - ((LinearLayout.LayoutParams) ((a) viewM13483q.getLayoutParams())).topMargin) - this.f12438s);
            }
        }
        if (m13484r(virtualChildCount)) {
            View viewM13483q2 = m13483q(virtualChildCount - 1);
            m13478g(canvas, viewM13483q2 == null ? (getHeight() - getPaddingBottom()) - this.f12438s : viewM13483q2.getBottom() + ((LinearLayout.LayoutParams) ((a) viewM13483q2.getLayoutParams())).bottomMargin);
        }
    }

    /* JADX INFO: renamed from: g */
    void m13478g(Canvas canvas, int i10) {
        this.f12436q.setBounds(getPaddingLeft() + this.f12440u, i10, (getWidth() - getPaddingRight()) - this.f12440u, this.f12438s + i10);
        this.f12436q.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f12427b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f12427b;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f12427b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f12428c;
        if (this.f12429d == 1 && (i10 = this.f12430e & 112) != 48) {
            if (i10 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f12431f) / 2;
            } else if (i10 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f12431f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f12427b;
    }

    public Drawable getDividerDrawable() {
        return this.f12436q;
    }

    public int getDividerPadding() {
        return this.f12440u;
    }

    public int getDividerWidth() {
        return this.f12437r;
    }

    public int getGravity() {
        return this.f12430e;
    }

    public int getOrientation() {
        return this.f12429d;
    }

    public int getShowDividers() {
        return this.f12439t;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f12432i;
    }

    /* JADX INFO: renamed from: h */
    void m13479h(Canvas canvas, int i10) {
        this.f12436q.setBounds(i10, getPaddingTop() + this.f12440u, this.f12437r + i10, (getHeight() - getPaddingBottom()) - this.f12440u);
        this.f12436q.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i10 = this.f12429d;
        if (i10 == 0) {
            return new a(-2, -2);
        }
        if (i10 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    /* JADX INFO: renamed from: n */
    int m13480n(View view, int i10) {
        return 0;
    }

    /* JADX INFO: renamed from: o */
    int m13481o(View view) {
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f12436q == null) {
            return;
        }
        if (this.f12429d == 1) {
            m13477f(canvas);
        } else {
            m13476c(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f12429d == 1) {
            m13486t(i10, i11, i12, i13);
        } else {
            m13485s(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f12429d == 1) {
            m13490x(i10, i11);
        } else {
            m13488v(i10, i11);
        }
    }

    /* JADX INFO: renamed from: p */
    int m13482p(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: q */
    View m13483q(int i10) {
        return getChildAt(i10);
    }

    /* JADX INFO: renamed from: r */
    protected boolean m13484r(int i10) {
        if (i10 == 0) {
            return (this.f12439t & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.f12439t & 4) != 0;
        }
        if ((this.f12439t & 2) != 0) {
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX INFO: renamed from: s */
    void m13485s(int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int i14;
        int i15;
        char c10;
        char c11;
        int i16;
        int iM13480n;
        int i17;
        int baseline;
        int i18;
        int i19;
        int i20;
        int measuredHeight;
        int i21;
        boolean zM13740b = AbstractC3433g0.m13740b(this);
        int paddingTop = getPaddingTop();
        int i22 = i13 - i11;
        int paddingBottom = i22 - getPaddingBottom();
        int paddingBottom2 = (i22 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i23 = this.f12430e;
        int i24 = i23 & 112;
        boolean z10 = this.f12426a;
        int[] iArr = this.f12434o;
        int[] iArr2 = this.f12435p;
        int iM6370b = AbstractC1656r.m6370b(8388615 & i23, getLayoutDirection());
        char c12 = 2;
        char c13 = 1;
        if (iM6370b != 1) {
            paddingLeft = iM6370b != 5 ? getPaddingLeft() : ((getPaddingLeft() + i12) - i10) - this.f12431f;
        } else {
            paddingLeft = getPaddingLeft() + (((i12 - i10) - this.f12431f) / 2);
        }
        if (zM13740b) {
            i14 = virtualChildCount - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int i25 = 0;
        while (i25 < virtualChildCount) {
            int i26 = i14 + (i15 * i25);
            int i27 = i25;
            View viewM13483q = m13483q(i26);
            if (viewM13483q == null) {
                paddingLeft += m13489w(i26);
                iM13480n = i27;
                i16 = paddingTop;
                c10 = c12;
                c11 = c13;
            } else {
                c10 = c12;
                c11 = c13;
                if (viewM13483q.getVisibility() != 8) {
                    int measuredWidth = viewM13483q.getMeasuredWidth();
                    int measuredHeight2 = viewM13483q.getMeasuredHeight();
                    a aVar = (a) viewM13483q.getLayoutParams();
                    int i28 = paddingLeft;
                    if (z10) {
                        i17 = measuredHeight2;
                        baseline = ((LinearLayout.LayoutParams) aVar).height != -1 ? viewM13483q.getBaseline() : -1;
                        i18 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i18 < 0) {
                            i18 = i24;
                        }
                        i19 = i18 & 112;
                        i16 = paddingTop;
                        if (i19 != 16) {
                            if (i19 != 48) {
                                i20 = i16 + ((LinearLayout.LayoutParams) aVar).topMargin;
                                if (baseline != -1) {
                                    i20 += iArr[c11] - baseline;
                                }
                            } else if (i19 != 80) {
                                i20 = i16;
                            } else {
                                i20 = (paddingBottom - i17) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c10] - (viewM13483q.getMeasuredHeight() - baseline);
                                }
                            }
                            if (m13484r(i26)) {
                                i21 = i28 + this.f12437r;
                            } else {
                                i21 = i28;
                            }
                            int i29 = ((LinearLayout.LayoutParams) aVar).leftMargin + i21;
                            m13475y(viewM13483q, m13481o(viewM13483q) + i29, i20, measuredWidth, i17);
                            int iM13482p = i29 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m13482p(viewM13483q);
                            iM13480n = m13480n(viewM13483q, i26) + i27;
                            paddingLeft = iM13482p;
                        } else {
                            i20 = i16 + ((paddingBottom2 - i17) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        }
                        i20 -= measuredHeight;
                        if (m13484r(i26)) {
                            i21 = i28 + this.f12437r;
                        } else {
                            i21 = i28;
                        }
                        int i210 = ((LinearLayout.LayoutParams) aVar).leftMargin + i21;
                        m13475y(viewM13483q, m13481o(viewM13483q) + i210, i20, measuredWidth, i17);
                        int iM13482p2 = i210 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m13482p(viewM13483q);
                        iM13480n = m13480n(viewM13483q, i26) + i27;
                        paddingLeft = iM13482p2;
                    } else {
                        i17 = measuredHeight2;
                    }
                    i18 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i18 < 0) {
                        i18 = i24;
                    }
                    i19 = i18 & 112;
                    i16 = paddingTop;
                    if (i19 != 16) {
                        if (i19 != 48) {
                            i20 = i16 + ((LinearLayout.LayoutParams) aVar).topMargin;
                            if (baseline != -1) {
                                i20 += iArr[c11] - baseline;
                            }
                        } else if (i19 != 80) {
                            i20 = i16;
                        } else {
                            i20 = (paddingBottom - i17) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c10] - (viewM13483q.getMeasuredHeight() - baseline);
                            }
                        }
                        if (m13484r(i26)) {
                            i21 = i28 + this.f12437r;
                        } else {
                            i21 = i28;
                        }
                        int i211 = ((LinearLayout.LayoutParams) aVar).leftMargin + i21;
                        m13475y(viewM13483q, m13481o(viewM13483q) + i211, i20, measuredWidth, i17);
                        int iM13482p3 = i211 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m13482p(viewM13483q);
                        iM13480n = m13480n(viewM13483q, i26) + i27;
                        paddingLeft = iM13482p3;
                    } else {
                        i20 = i16 + ((paddingBottom2 - i17) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    }
                    i20 -= measuredHeight;
                    if (m13484r(i26)) {
                        i21 = i28 + this.f12437r;
                    } else {
                        i21 = i28;
                    }
                    int i212 = ((LinearLayout.LayoutParams) aVar).leftMargin + i21;
                    m13475y(viewM13483q, m13481o(viewM13483q) + i212, i20, measuredWidth, i17);
                    int iM13482p4 = i212 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + m13482p(viewM13483q);
                    iM13480n = m13480n(viewM13483q, i26) + i27;
                    paddingLeft = iM13482p4;
                } else {
                    i16 = paddingTop;
                    iM13480n = i27;
                }
            }
            i25 = iM13480n + 1;
            c12 = c10;
            c13 = c11;
            paddingTop = i16;
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.f12426a = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f12427b = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f12436q) {
            return;
        }
        this.f12436q = drawable;
        if (drawable != null) {
            this.f12437r = drawable.getIntrinsicWidth();
            this.f12438s = drawable.getIntrinsicHeight();
        } else {
            this.f12437r = 0;
            this.f12438s = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f12440u = i10;
    }

    public void setGravity(int i10) {
        if (this.f12430e != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f12430e = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f12430e;
        if ((8388615 & i12) != i11) {
            this.f12430e = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f12433n = z10;
    }

    public void setOrientation(int i10) {
        if (this.f12429d != i10) {
            this.f12429d = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f12439t) {
            requestLayout();
        }
        this.f12439t = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.f12430e;
        if ((i12 & 112) != i11) {
            this.f12430e = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f12432i = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX INFO: renamed from: t */
    void m13486t(int i10, int i11, int i12, int i13) {
        int paddingTop;
        int i14;
        int i15;
        int i16;
        AbstractC3395L abstractC3395L;
        int paddingLeft = getPaddingLeft();
        int i17 = i12 - i10;
        int paddingRight = i17 - getPaddingRight();
        int paddingRight2 = (i17 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i18 = this.f12430e;
        int i19 = i18 & 112;
        int i20 = i18 & 8388615;
        if (i19 != 16) {
            paddingTop = i19 != 80 ? getPaddingTop() : ((getPaddingTop() + i13) - i11) - this.f12431f;
        } else {
            paddingTop = getPaddingTop() + (((i13 - i11) - this.f12431f) / 2);
        }
        int iM13480n = 0;
        while (iM13480n < virtualChildCount) {
            View viewM13483q = this.m13483q(iM13480n);
            if (viewM13483q == null) {
                paddingTop += this.m13489w(iM13480n);
            } else {
                if (viewM13483q.getVisibility() != 8) {
                    int measuredWidth = viewM13483q.getMeasuredWidth();
                    int measuredHeight = viewM13483q.getMeasuredHeight();
                    a aVar = (a) viewM13483q.getLayoutParams();
                    int i21 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i21 < 0) {
                        i21 = i20;
                    }
                    int iM6370b = AbstractC1656r.m6370b(i21, this.getLayoutDirection()) & 7;
                    if (iM6370b != 1) {
                        if (iM6370b != 5) {
                            i16 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        } else {
                            i14 = paddingRight - measuredWidth;
                            i15 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                        int i22 = i16;
                        if (this.m13484r(iM13480n)) {
                            paddingTop += this.f12438s;
                        }
                        int i23 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        abstractC3395L = this;
                        abstractC3395L.m13475y(viewM13483q, i22, i23 + this.m13481o(viewM13483q), measuredWidth, measuredHeight);
                        paddingTop = i23 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + abstractC3395L.m13482p(viewM13483q);
                        iM13480n += abstractC3395L.m13480n(viewM13483q, iM13480n);
                    } else {
                        i14 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i15 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i16 = i14 - i15;
                    int i24 = i16;
                    if (this.m13484r(iM13480n)) {
                        paddingTop += this.f12438s;
                    }
                    int i25 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    abstractC3395L = this;
                    abstractC3395L.m13475y(viewM13483q, i24, i25 + this.m13481o(viewM13483q), measuredWidth, measuredHeight);
                    paddingTop = i25 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + abstractC3395L.m13482p(viewM13483q);
                    iM13480n += abstractC3395L.m13480n(viewM13483q, iM13480n);
                }
                iM13480n++;
                this = abstractC3395L;
            }
            abstractC3395L = this;
            iM13480n++;
            this = abstractC3395L;
        }
    }

    /* JADX INFO: renamed from: u */
    void m13487u(View view, int i10, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0461  */
    /* JADX INFO: renamed from: v */
    void m13488v(int i10, int i11) {
        int i12;
        int i13;
        float f10;
        int i14;
        int i15;
        int i16;
        int i17;
        int iMax;
        int i18;
        int baseline;
        int i19;
        int i20;
        byte b10;
        int i21;
        int i22;
        int i23;
        boolean z10;
        View view;
        boolean z11;
        int baseline2;
        this.f12431f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (this.f12434o == null || this.f12435p == null) {
            this.f12434o = new int[4];
            this.f12435p = new int[4];
        }
        int[] iArr = this.f12434o;
        int[] iArr2 = this.f12435p;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z12 = this.f12426a;
        boolean z13 = this.f12433n;
        int i24 = 1073741824;
        boolean z14 = mode == 1073741824;
        boolean z15 = z13;
        int iM13480n = 0;
        int i25 = 0;
        int iMax2 = 0;
        boolean z16 = false;
        int iCombineMeasuredStates = 0;
        boolean z17 = false;
        boolean z18 = true;
        float f11 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i12 = i25;
            if (iM13480n >= virtualChildCount) {
                break;
            }
            boolean z19 = z12;
            View viewM13483q = m13483q(iM13480n);
            if (viewM13483q == null) {
                this.f12431f += m13489w(iM13480n);
            } else {
                if (viewM13483q.getVisibility() == 8) {
                    iM13480n += m13480n(viewM13483q, iM13480n);
                } else {
                    if (m13484r(iM13480n)) {
                        this.f12431f += this.f12437r;
                    }
                    a aVar = (a) viewM13483q.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f13 = f11 + f12;
                    if (mode == i24 && ((LinearLayout.LayoutParams) aVar).width == 0 && f12 > 0.0f) {
                        if (z14) {
                            this.f12431f += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                        } else {
                            int i26 = this.f12431f;
                            this.f12431f = Math.max(i26, ((LinearLayout.LayoutParams) aVar).leftMargin + i26 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                        }
                        if (z19) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewM13483q.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        } else {
                            z16 = true;
                        }
                        i22 = i12;
                        i23 = 1073741824;
                        z10 = z15;
                        view = viewM13483q;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).width != 0 || f12 <= 0.0f) {
                            b10 = -2;
                            i21 = Integer.MIN_VALUE;
                        } else {
                            b10 = -2;
                            ((LinearLayout.LayoutParams) aVar).width = -2;
                            i21 = 0;
                        }
                        virtualChildCount = virtualChildCount;
                        mode = mode;
                        iArr = iArr;
                        i22 = i12;
                        i23 = 1073741824;
                        z10 = z15;
                        iArr2 = iArr2;
                        int i27 = i21;
                        m13487u(viewM13483q, iM13480n, i10, f13 == 0.0f ? this.f12431f : 0, i11, 0);
                        view = viewM13483q;
                        if (i27 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).width = i27;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        if (z14) {
                            this.f12431f += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + m13482p(view);
                        } else {
                            int i28 = this.f12431f;
                            this.f12431f = Math.max(i28, i28 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + m13482p(view));
                        }
                        if (z10) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    if (mode2 == i23 || ((LinearLayout.LayoutParams) aVar).height != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z17 = true;
                    }
                    int i29 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    int measuredHeight = view.getMeasuredHeight() + i29;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z19 && (baseline2 = view.getBaseline()) != -1) {
                        int i30 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i30 < 0) {
                            i30 = this.f12430e;
                        }
                        int i31 = (((i30 & 112) >> 4) & (-2)) >> 1;
                        iArr[i31] = Math.max(iArr[i31], baseline2);
                        iArr2[i31] = Math.max(iArr2[i31], measuredHeight - baseline2);
                    }
                    int iMax5 = Math.max(i22, measuredHeight);
                    z18 = z18 && ((LinearLayout.LayoutParams) aVar).height == -1;
                    if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        if (!z11) {
                            i29 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i29);
                    } else {
                        if (z11 == 0) {
                            i29 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i29);
                    }
                    iM13480n += m13480n(view, iM13480n);
                    i25 = iMax5;
                    f11 = f13;
                }
                iM13480n++;
                z15 = z10;
                iArr2 = iArr2;
                z12 = z19;
                mode = mode;
                iArr = iArr;
                virtualChildCount = virtualChildCount;
                i24 = 1073741824;
            }
            virtualChildCount = virtualChildCount;
            mode = mode;
            iArr = iArr;
            iArr2 = iArr2;
            i25 = i12;
            z10 = z15;
            iM13480n++;
            z15 = z10;
            iArr2 = iArr2;
            z12 = z19;
            mode = mode;
            iArr = iArr;
            virtualChildCount = virtualChildCount;
            i24 = 1073741824;
        }
        boolean z20 = z12;
        int i32 = virtualChildCount;
        int i33 = mode;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i34 = iCombineMeasuredStates;
        boolean z21 = z15;
        if (this.f12431f > 0) {
            i13 = i32;
            if (m13484r(i13)) {
                this.f12431f += this.f12437r;
            }
        } else {
            i13 = i32;
        }
        int i35 = iArr3[1];
        int iMax6 = (i35 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? i12 : Math.max(i12, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i35, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
        if (z21) {
            i14 = i33;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                this.f12431f = 0;
                int iM13480n2 = 0;
                while (iM13480n2 < i13) {
                    View viewM13483q2 = m13483q(iM13480n2);
                    if (viewM13483q2 == null) {
                        this.f12431f += m13489w(iM13480n2);
                    } else {
                        if (viewM13483q2.getVisibility() == 8) {
                            iM13480n2 += m13480n(viewM13483q2, iM13480n2);
                        } else {
                            a aVar2 = (a) viewM13483q2.getLayoutParams();
                            if (z14) {
                                this.f12431f += ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + m13482p(viewM13483q2);
                            } else {
                                f11 = f11;
                                int i36 = this.f12431f;
                                this.f12431f = Math.max(i36, i36 + iMax2 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + m13482p(viewM13483q2));
                            }
                        }
                        iM13480n2++;
                        f11 = f11;
                        iMax6 = iMax6;
                    }
                    iM13480n2++;
                    f11 = f11;
                    iMax6 = iMax6;
                }
            }
            f10 = f11;
        } else {
            f10 = f11;
            i14 = i33;
        }
        int iMax7 = iMax6;
        int paddingLeft = this.f12431f + getPaddingLeft() + getPaddingRight();
        this.f12431f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, 0);
        int i37 = (16777215 & iResolveSizeAndState) - this.f12431f;
        if (z16 || (i37 != 0 && f10 > 0.0f)) {
            float f14 = this.f12432i;
            if (f14 > 0.0f) {
                f10 = f14;
            }
            iArr3[3] = -1;
            iArr3[2] = -1;
            iArr3[1] = -1;
            iArr3[0] = -1;
            iArr4[3] = -1;
            iArr4[2] = -1;
            iArr4[1] = -1;
            iArr4[0] = -1;
            this.f12431f = 0;
            int iCombineMeasuredStates2 = i34;
            int iMax8 = -1;
            int i38 = 0;
            while (i38 < i13) {
                View viewM13483q3 = m13483q(i38);
                if (viewM13483q3 == null || viewM13483q3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    a aVar3 = (a) viewM13483q3.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f15 > 0.0f) {
                        int i39 = (int) ((i37 * f15) / f10);
                        f10 -= f15;
                        i37 -= i39;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i20 = 1073741824;
                            if (i14 == 1073741824) {
                                if (i39 <= 0) {
                                    i39 = 0;
                                }
                                viewM13483q3.measure(View.MeasureSpec.makeMeasureSpec(i39, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM13483q3.getMeasuredState() & (-16777216));
                        } else {
                            i20 = 1073741824;
                        }
                        int measuredWidth2 = viewM13483q3.getMeasuredWidth() + i39;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewM13483q3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i20), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM13483q3.getMeasuredState() & (-16777216));
                    }
                    if (z14) {
                        this.f12431f += viewM13483q3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + m13482p(viewM13483q3);
                    } else {
                        int i40 = this.f12431f;
                        this.f12431f = Math.max(i40, viewM13483q3.getMeasuredWidth() + i40 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + m13482p(viewM13483q3));
                    }
                    boolean z22 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i41 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewM13483q3.getMeasuredHeight() + i41;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z22) {
                        i41 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax3, i41);
                    if (z18) {
                        i18 = -1;
                        boolean z23 = ((LinearLayout.LayoutParams) aVar3).height == -1;
                        if (z20 && (baseline = viewM13483q3.getBaseline()) != i18) {
                            i19 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i19 < 0) {
                                i19 = this.f12430e;
                            }
                            int i42 = (((i19 & 112) >> 4) & (-2)) >> 1;
                            iArr3[i42] = Math.max(iArr3[i42], baseline);
                            iArr4[i42] = Math.max(iArr4[i42], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax9;
                        z18 = z23;
                    } else {
                        i18 = -1;
                    }
                    if (z20) {
                        i19 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i19 < 0) {
                            i19 = this.f12430e;
                        }
                        int i43 = (((i19 & 112) >> 4) & (-2)) >> 1;
                        iArr3[i43] = Math.max(iArr3[i43], baseline);
                        iArr4[i43] = Math.max(iArr4[i43], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax9;
                    z18 = z23;
                }
                i38++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i15 = iResolveSizeAndState;
            i16 = -16777216;
            this.f12431f += getPaddingLeft() + getPaddingRight();
            int i44 = iArr3[1];
            iMax7 = (i44 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i44, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
            i17 = iCombineMeasuredStates2;
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z21 && i14 != 1073741824) {
                for (int i45 = 0; i45 < i13; i45++) {
                    View viewM13483q4 = m13483q(i45);
                    if (viewM13483q4 != null && viewM13483q4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewM13483q4.getLayoutParams())).weight > 0.0f) {
                        viewM13483q4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(viewM13483q4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i15 = iResolveSizeAndState;
            i17 = i34;
            i16 = -16777216;
        }
        if (z18 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(i15 | (i17 & i16), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, i17 << 16));
        if (z17) {
            m13473i(i13, i10);
        }
    }

    /* JADX INFO: renamed from: w */
    int m13489w(int i10) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    /* JADX INFO: renamed from: x */
    void m13490x(int i10, int i11) {
        int i12;
        int iMax;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        boolean z10;
        int iMax2;
        boolean z11;
        int iMax3;
        int i22;
        this.f12431f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i23 = this.f12427b;
        boolean z12 = this.f12433n;
        int iM13480n = 0;
        int i24 = 0;
        int iMax4 = 0;
        int i25 = 0;
        int i26 = 0;
        int iMax5 = 0;
        boolean z13 = false;
        boolean z14 = false;
        float f10 = 0.0f;
        boolean z15 = true;
        while (true) {
            int i27 = 8;
            if (iM13480n >= virtualChildCount) {
                float f11 = f10;
                int i28 = i24;
                int i29 = virtualChildCount;
                int i30 = mode2;
                boolean z16 = z12;
                int i31 = iMax4;
                int iMax6 = i25;
                int iCombineMeasuredStates = i26;
                if (this.f12431f > 0) {
                    i12 = i29;
                    if (m13484r(i12)) {
                        this.f12431f += this.f12438s;
                    }
                } else {
                    i12 = i29;
                }
                int i32 = i30;
                if (z16 && (i32 == Integer.MIN_VALUE || i32 == 0)) {
                    this.f12431f = 0;
                    int iM13480n2 = 0;
                    while (iM13480n2 < i12) {
                        View viewM13483q = m13483q(iM13480n2);
                        if (viewM13483q == null) {
                            this.f12431f += m13489w(iM13480n2);
                        } else if (viewM13483q.getVisibility() == i27) {
                            iM13480n2 += m13480n(viewM13483q, iM13480n2);
                        } else {
                            a aVar = (a) viewM13483q.getLayoutParams();
                            int i33 = this.f12431f;
                            this.f12431f = Math.max(i33, i33 + i31 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + m13482p(viewM13483q));
                        }
                        iM13480n2++;
                        i27 = 8;
                    }
                }
                int paddingTop = this.f12431f + getPaddingTop() + getPaddingBottom();
                this.f12431f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, 0);
                int i34 = (16777215 & iResolveSizeAndState) - this.f12431f;
                if (z13 || (i34 != 0 && f11 > 0.0f)) {
                    float f12 = this.f12432i;
                    if (f12 <= 0.0f) {
                        f12 = f11;
                    }
                    this.f12431f = 0;
                    float f13 = f12;
                    int i35 = i34;
                    int i36 = 0;
                    while (i36 < i12) {
                        View viewM13483q2 = m13483q(i36);
                        if (viewM13483q2.getVisibility() == 8) {
                            i32 = i32;
                            i36 = i36;
                        } else {
                            a aVar2 = (a) viewM13483q2.getLayoutParams();
                            float f14 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f14 > 0.0f) {
                                int i37 = (int) ((i35 * f14) / f13);
                                f13 -= f14;
                                i35 -= i37;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i14 = 1073741824;
                                    if (i32 == 1073741824) {
                                        viewM13483q2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i37 > 0 ? i37 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM13483q2.getMeasuredState() & (-256));
                                } else {
                                    i14 = 1073741824;
                                }
                                int measuredHeight = viewM13483q2.getMeasuredHeight() + i37;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewM13483q2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i14));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM13483q2.getMeasuredState() & (-256));
                            } else {
                                i32 = i32;
                            }
                            int i38 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewM13483q2.getMeasuredWidth() + i38;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i13 = -1;
                                if (((LinearLayout.LayoutParams) aVar2).width == -1) {
                                    measuredWidth = i38;
                                }
                            } else {
                                i13 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z17 = z15 && ((LinearLayout.LayoutParams) aVar2).width == i13;
                            int i39 = this.f12431f;
                            this.f12431f = Math.max(i39, i39 + viewM13483q2.getMeasuredHeight() + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + m13482p(viewM13483q2));
                            iMax5 = iMax7;
                            z15 = z17;
                        }
                        i36++;
                        i32 = i32;
                    }
                    this.f12431f += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i28);
                    if (z16 && i32 != 1073741824) {
                        for (int i40 = 0; i40 < i12; i40++) {
                            View viewM13483q3 = m13483q(i40);
                            if (viewM13483q3 != null && viewM13483q3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewM13483q3.getLayoutParams())).weight > 0.0f) {
                                viewM13483q3.measure(View.MeasureSpec.makeMeasureSpec(viewM13483q3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i31, 1073741824));
                            }
                        }
                    }
                }
                if (!z15 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates), iResolveSizeAndState);
                if (z14) {
                    m13474j(i12, i11);
                    return;
                }
                return;
            }
            float f15 = f10;
            View viewM13483q4 = m13483q(iM13480n);
            if (viewM13483q4 == null) {
                this.f12431f += m13489w(iM13480n);
            } else {
                if (viewM13483q4.getVisibility() == 8) {
                    iM13480n += m13480n(viewM13483q4, iM13480n);
                } else {
                    if (m13484r(iM13480n)) {
                        this.f12431f += this.f12438s;
                    }
                    a aVar3 = (a) viewM13483q4.getLayoutParams();
                    float f16 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f17 = f15 + f16;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f16 > 0.0f) {
                        int i41 = this.f12431f;
                        this.f12431f = Math.max(i41, ((LinearLayout.LayoutParams) aVar3).topMargin + i41 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        iMax2 = i24;
                        i18 = virtualChildCount;
                        i19 = mode2;
                        z13 = true;
                        view = viewM13483q4;
                        i21 = i25;
                        i20 = i26;
                        z10 = z12;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f16 <= 0.0f) {
                            i15 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i15 = 0;
                        }
                        if (f17 == 0.0f) {
                            int i42 = i26;
                            i17 = this.f12431f;
                            i16 = i42;
                        } else {
                            i16 = i26;
                            i17 = 0;
                        }
                        int i43 = iMax4;
                        i18 = virtualChildCount;
                        i19 = mode2;
                        i20 = i16;
                        i21 = i25;
                        view = viewM13483q4;
                        z10 = z12;
                        iMax2 = i24;
                        m13487u(view, iM13480n, i10, 0, i11, i17);
                        if (i15 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i15;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i44 = this.f12431f;
                        this.f12431f = Math.max(i44, i44 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + m13482p(view));
                        iMax4 = z10 ? Math.max(measuredHeight2, i43) : i43;
                    }
                    if (i23 >= 0 && i23 == iM13480n + 1) {
                        this.f12428c = this.f12431f;
                    }
                    if (iM13480n < i23 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z14 = true;
                    }
                    int i45 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i45;
                    iMax3 = Math.max(i21, measuredWidth2);
                    int i46 = iMax4;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i20, view.getMeasuredState());
                    if (z15) {
                        i22 = iCombineMeasuredStates2;
                        z15 = ((LinearLayout.LayoutParams) aVar3).width == -1;
                        if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                            if (!z11) {
                                i45 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i45);
                        } else {
                            if (!z11) {
                                i45 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i45);
                        }
                        iM13480n += m13480n(view, iM13480n);
                        f10 = f17;
                        iMax4 = i46;
                        i26 = i22;
                    } else {
                        i22 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z11) {
                            i45 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i45);
                    } else {
                        if (!z11) {
                            i45 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i45);
                    }
                    iM13480n += m13480n(view, iM13480n);
                    f10 = f17;
                    iMax4 = i46;
                    i26 = i22;
                }
                iM13480n++;
                i25 = iMax3;
                i24 = iMax2;
                z12 = z10;
                mode2 = i19;
                virtualChildCount = i18;
            }
            iMax2 = i24;
            i18 = virtualChildCount;
            i19 = mode2;
            z10 = z12;
            f10 = f15;
            iMax3 = i25;
            iM13480n++;
            i25 = iMax3;
            i24 = iMax2;
            z12 = z10;
            mode2 = i19;
            virtualChildCount = i18;
        }
    }

    public AbstractC3395L(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12426a = true;
        this.f12427b = -1;
        this.f12428c = 0;
        this.f12430e = 8388659;
        C3419Z c3419zM13661v = C3419Z.m13661v(context, attributeSet, AbstractC6399j.f24532a1, i10, 0);
        AbstractC1618W.m6100g0(this, context, AbstractC6399j.f24532a1, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        int iM13672k = c3419zM13661v.m13672k(AbstractC6399j.f24542c1, -1);
        if (iM13672k >= 0) {
            setOrientation(iM13672k);
        }
        int iM13672k2 = c3419zM13661v.m13672k(AbstractC6399j.f24537b1, -1);
        if (iM13672k2 >= 0) {
            setGravity(iM13672k2);
        }
        boolean zM13662a = c3419zM13661v.m13662a(AbstractC6399j.f24547d1, true);
        if (!zM13662a) {
            setBaselineAligned(zM13662a);
        }
        this.f12432i = c3419zM13661v.m13670i(AbstractC6399j.f24557f1, -1.0f);
        this.f12427b = c3419zM13661v.m13672k(AbstractC6399j.f24552e1, -1);
        this.f12433n = c3419zM13661v.m13662a(AbstractC6399j.f24572i1, false);
        setDividerDrawable(c3419zM13661v.m13668g(AbstractC6399j.f24562g1));
        this.f12439t = c3419zM13661v.m13672k(AbstractC6399j.f24577j1, 0);
        this.f12440u = c3419zM13661v.m13667f(AbstractC6399j.f24567h1, 0);
        c3419zM13661v.m13682x();
    }
}
