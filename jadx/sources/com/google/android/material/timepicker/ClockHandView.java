package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.AbstractC5228n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p185P4.AbstractC1910a;
import p318a5.AbstractC3223a;
import p332b5.AbstractC3992d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a */
    private final int f21393a;

    /* JADX INFO: renamed from: b */
    private final TimeInterpolator f21394b;

    /* JADX INFO: renamed from: c */
    private final ValueAnimator f21395c;

    /* JADX INFO: renamed from: d */
    private boolean f21396d;

    /* JADX INFO: renamed from: e */
    private float f21397e;

    /* JADX INFO: renamed from: f */
    private float f21398f;

    /* JADX INFO: renamed from: i */
    private boolean f21399i;

    /* JADX INFO: renamed from: n */
    private final int f21400n;

    /* JADX INFO: renamed from: o */
    private boolean f21401o;

    /* JADX INFO: renamed from: p */
    private final List f21402p;

    /* JADX INFO: renamed from: q */
    private final int f21403q;

    /* JADX INFO: renamed from: r */
    private final float f21404r;

    /* JADX INFO: renamed from: s */
    private final Paint f21405s;

    /* JADX INFO: renamed from: t */
    private final RectF f21406t;

    /* JADX INFO: renamed from: u */
    private final int f21407u;

    /* JADX INFO: renamed from: v */
    private float f21408v;

    /* JADX INFO: renamed from: w */
    private boolean f21409w;

    /* JADX INFO: renamed from: x */
    private double f21410x;

    /* JADX INFO: renamed from: y */
    private int f21411y;

    /* JADX INFO: renamed from: z */
    private int f21412z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5283a extends AnimatorListenerAdapter {
        C5283a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC5284b {
        /* JADX INFO: renamed from: a */
        void mo23718a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1785a.f5923o);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23719a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m23727p(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* JADX INFO: renamed from: c */
    private void m23720c(float f10, float f11) {
        this.f21412z = AbstractC3223a.m12515b((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) m23723h(2)) + AbstractC5228n.m23273c(getContext(), 12) ? 1 : 2;
    }

    /* JADX INFO: renamed from: d */
    private void m23721d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM23723h = m23723h(this.f21412z);
        float f10 = width;
        float f11 = iM23723h;
        float fCos = (((float) Math.cos(this.f21410x)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f21410x))) + f12;
        this.f21405s.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f21403q, this.f21405s);
        double dSin = Math.sin(this.f21410x);
        double dCos = Math.cos(this.f21410x);
        double d10 = iM23723h - this.f21403q;
        this.f21405s.setStrokeWidth(this.f21407u);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f21405s);
        canvas.drawCircle(f10, f12, this.f21404r, this.f21405s);
    }

    /* JADX INFO: renamed from: f */
    private int m23722f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    /* JADX INFO: renamed from: h */
    private int m23723h(int i10) {
        int i11 = this.f21411y;
        return i10 == 2 ? Math.round(i11 * 0.66f) : i11;
    }

    /* JADX INFO: renamed from: j */
    private Pair m23724j(float f10) {
        float fM23730g = m23730g();
        if (Math.abs(fM23730g - f10) > 180.0f) {
            if (fM23730g > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fM23730g < 180.0f && f10 > 180.0f) {
                fM23730g += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fM23730g), Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: k */
    private boolean m23725k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fM23722f = m23722f(f10, f11);
        boolean z13 = false;
        boolean z14 = m23730g() != fM23722f;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f21396d) {
            z13 = true;
        }
        m23734o(fM23722f, z13);
        return true;
    }

    /* JADX INFO: renamed from: l */
    private void m23726l() {
        this.f21395c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.m23719a(this.f21424a, valueAnimator);
            }
        });
        this.f21395c.addListener(new C5283a());
    }

    /* JADX INFO: renamed from: p */
    private void m23727p(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f21408v = f11;
        this.f21410x = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM23723h = m23723h(this.f21412z);
        float fCos = width + (((float) Math.cos(this.f21410x)) * fM23723h);
        float fSin = height + (fM23723h * ((float) Math.sin(this.f21410x)));
        RectF rectF = this.f21406t;
        int i10 = this.f21403q;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it = this.f21402p.iterator();
        while (it.hasNext()) {
            ((InterfaceC5284b) it.next()).mo23718a(f11, z10);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public void m23728b(InterfaceC5284b interfaceC5284b) {
        this.f21402p.add(interfaceC5284b);
    }

    /* JADX INFO: renamed from: e */
    public RectF m23729e() {
        return this.f21406t;
    }

    /* JADX INFO: renamed from: g */
    public float m23730g() {
        return this.f21408v;
    }

    /* JADX INFO: renamed from: i */
    public int m23731i() {
        return this.f21403q;
    }

    /* JADX INFO: renamed from: m */
    public void m23732m(int i10) {
        this.f21411y = i10;
        invalidate();
    }

    /* JADX INFO: renamed from: n */
    public void m23733n(float f10) {
        m23734o(f10, false);
    }

    /* JADX INFO: renamed from: o */
    public void m23734o(float f10, boolean z10) {
        this.f21395c.cancel();
        if (!z10) {
            m23727p(f10, false);
            return;
        }
        Pair pairM23724j = m23724j(f10);
        this.f21395c.setFloatValues(((Float) pairM23724j.first).floatValue(), ((Float) pairM23724j.second).floatValue());
        this.f21395c.setDuration(this.f21393a);
        this.f21395c.setInterpolator(this.f21394b);
        this.f21395c.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m23721d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f21395c.isRunning()) {
            return;
        }
        m23733n(m23730g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f21397e = x10;
            this.f21398f = y10;
            this.f21399i = true;
            this.f21409w = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f21397e);
            int i11 = (int) (y10 - this.f21398f);
            this.f21399i = (i10 * i10) + (i11 * i11) > this.f21400n;
            z11 = this.f21409w;
            boolean z13 = actionMasked == 1;
            if (this.f21401o) {
                m23720c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f21409w = m23725k(x10, y10, z11, z10, z12) | this.f21409w;
        return true;
    }

    /* JADX INFO: renamed from: q */
    void m23735q(boolean z10) {
        if (this.f21401o && !z10) {
            this.f21412z = 1;
        }
        this.f21401o = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f21395c = new ValueAnimator();
        this.f21402p = new ArrayList();
        Paint paint = new Paint();
        this.f21405s = paint;
        this.f21406t = new RectF();
        this.f21412z = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6120C0, i10, AbstractC1793i.f6103o);
        this.f21393a = AbstractC3992d.m18204f(context, AbstractC1785a.f5928t, 200);
        this.f21394b = AbstractC3992d.m18205g(context, AbstractC1785a.f5897A, AbstractC1910a.f6818b);
        this.f21411y = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6134E0, 0);
        this.f21403q = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6141F0, 0);
        Resources resources = getResources();
        this.f21407u = resources.getDimensionPixelSize(AbstractC1787c.f5986s);
        this.f21404r = resources.getDimensionPixelSize(AbstractC1787c.f5984q);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC1794j.f6127D0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m23733n(0.0f);
        this.f21400n = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        m23726l();
    }
}
