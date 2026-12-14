package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.Arrays;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.C1759i;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1786b;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6011c;
import p389g.AbstractC6628a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class ClockFaceView extends AbstractC5293d implements ClockHandView.InterfaceC5284b {

    /* JADX INFO: renamed from: H */
    private final ClockHandView f21376H;

    /* JADX INFO: renamed from: I */
    private final Rect f21377I;

    /* JADX INFO: renamed from: J */
    private final RectF f21378J;

    /* JADX INFO: renamed from: K */
    private final Rect f21379K;

    /* JADX INFO: renamed from: L */
    private final SparseArray f21380L;

    /* JADX INFO: renamed from: M */
    private final C1622a f21381M;

    /* JADX INFO: renamed from: N */
    private final int[] f21382N;

    /* JADX INFO: renamed from: O */
    private final float[] f21383O;

    /* JADX INFO: renamed from: P */
    private final int f21384P;

    /* JADX INFO: renamed from: Q */
    private final int f21385Q;

    /* JADX INFO: renamed from: R */
    private final int f21386R;

    /* JADX INFO: renamed from: S */
    private final int f21387S;

    /* JADX INFO: renamed from: T */
    private String[] f21388T;

    /* JADX INFO: renamed from: U */
    private float f21389U;

    /* JADX INFO: renamed from: V */
    private final ColorStateList f21390V;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewTreeObserverOnPreDrawListenerC5281a implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC5281a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo23715F(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f21376H.m23731i()) - ClockFaceView.this.f21384P);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5282b extends C1622a {
        C5282b() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            int iIntValue = ((Integer) view.getTag(AbstractC1789e.f6034p)).intValue();
            if (iIntValue > 0) {
                c1759i.m6888S0((View) ClockFaceView.this.f21380L.get(iIntValue - 1));
            }
            c1759i.m6928s0(C1759i.g.m6962b(0, 1, iIntValue, 1, false, view.isSelected()));
            c1759i.m6925q0(true);
            c1759i.m6901b(C1759i.a.f5800i);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: j */
        public boolean mo6226j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.mo6226j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f21377I);
            float fCenterX = ClockFaceView.this.f21377I.centerX();
            float fCenterY = ClockFaceView.this.f21377I.centerY();
            ClockFaceView.this.f21376H.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f21376H.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5923o);
    }

    /* JADX INFO: renamed from: N */
    private void m23710N() {
        RectF rectFM23729e = this.f21376H.m23729e();
        TextView textViewM23712P = m23712P(rectFM23729e);
        for (int i10 = 0; i10 < this.f21380L.size(); i10++) {
            TextView textView = (TextView) this.f21380L.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewM23712P);
                textView.getPaint().setShader(m23711O(rectFM23729e, textView));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private RadialGradient m23711O(RectF rectF, TextView textView) {
        textView.getHitRect(this.f21377I);
        this.f21378J.set(this.f21377I);
        textView.getLineBounds(0, this.f21379K);
        RectF rectF2 = this.f21378J;
        Rect rect = this.f21379K;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f21378J)) {
            return new RadialGradient(rectF.centerX() - this.f21378J.left, rectF.centerY() - this.f21378J.top, rectF.width() * 0.5f, this.f21382N, this.f21383O, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    private TextView m23712P(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f21380L.size(); i10++) {
            TextView textView2 = (TextView) this.f21380L.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f21377I);
                this.f21378J.set(this.f21377I);
                this.f21378J.union(rectF);
                float fWidth = this.f21378J.width() * this.f21378J.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    /* JADX INFO: renamed from: Q */
    private static float m23713Q(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    /* JADX INFO: renamed from: S */
    private void m23714S(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f21380L.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f21388T.length, size); i11++) {
            TextView textView = (TextView) this.f21380L.get(i11);
            if (i11 >= this.f21388T.length) {
                removeView(textView);
                this.f21380L.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(AbstractC1791g.f6049d, (ViewGroup) this, false);
                    this.f21380L.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f21388T[i11]);
                textView.setTag(AbstractC1789e.f6034p, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(AbstractC1789e.f6029k, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                AbstractC1618W.m6104i0(textView, this.f21381M);
                textView.setTextColor(this.f21390V);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f21388T[i11]));
                }
            }
        }
        this.f21376H.m23735q(z10);
    }

    @Override // com.google.android.material.timepicker.AbstractC5293d
    /* JADX INFO: renamed from: F */
    public void mo23715F(int i10) {
        if (i10 != m23746E()) {
            super.mo23715F(i10);
            this.f21376H.m23732m(m23746E());
        }
    }

    @Override // com.google.android.material.timepicker.AbstractC5293d
    /* JADX INFO: renamed from: H */
    protected void mo23716H() {
        super.mo23716H();
        for (int i10 = 0; i10 < this.f21380L.size(); i10++) {
            ((TextView) this.f21380L.get(i10)).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m23717R(String[] strArr, int i10) {
        this.f21388T = strArr;
        m23714S(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC5284b
    /* JADX INFO: renamed from: a */
    public void mo23718a(float f10, boolean z10) {
        if (Math.abs(this.f21389U - f10) > 0.001f) {
            this.f21389U = f10;
            m23710N();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C1759i.m6842W0(accessibilityNodeInfo).m6926r0(C1759i.f.m6960b(1, this.f21388T.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m23710N();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM23713Q = (int) (this.f21387S / m23713Q(this.f21385Q / displayMetrics.heightPixels, this.f21386R / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM23713Q, 1073741824);
        setMeasuredDimension(iM23713Q, iM23713Q);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21377I = new Rect();
        this.f21378J = new RectF();
        this.f21379K = new Rect();
        this.f21380L = new SparseArray();
        this.f21383O = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6443z0, i10, AbstractC1793i.f6103o);
        Resources resources = getResources();
        ColorStateList colorStateListM25551a = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6113B0);
        this.f21390V = colorStateListM25551a;
        LayoutInflater.from(context).inflate(AbstractC1791g.f6050e, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(AbstractC1789e.f6028j);
        this.f21376H = clockHandView;
        this.f21384P = resources.getDimensionPixelSize(AbstractC1787c.f5985r);
        int colorForState = colorStateListM25551a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM25551a.getDefaultColor());
        this.f21382N = new int[]{colorForState, colorForState, colorStateListM25551a.getDefaultColor()};
        clockHandView.m23728b(this);
        int defaultColor = AbstractC6628a.m29022a(context, AbstractC1786b.f5936b).getDefaultColor();
        ColorStateList colorStateListM25551a2 = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6106A0);
        setBackgroundColor(colorStateListM25551a2 != null ? colorStateListM25551a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC5281a());
        setFocusable(false);
        typedArrayObtainStyledAttributes.recycle();
        this.f21381M = new C5282b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m23717R(strArr, 0);
        this.f21385Q = resources.getDimensionPixelSize(AbstractC1787c.f5946F);
        this.f21386R = resources.getDimensionPixelSize(AbstractC1787c.f5947G);
        this.f21387S = resources.getDimensionPixelSize(AbstractC1787c.f5987t);
    }
}
