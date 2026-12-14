package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.ConnectionResult;
import com.google.firebase.messaging.ServiceStarter;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3853d extends RecyclerView.AbstractC3832o implements RecyclerView.InterfaceC3836s {

    /* JADX INFO: renamed from: D */
    private static final int[] f15481D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E */
    private static final int[] f15482E = new int[0];

    /* JADX INFO: renamed from: A */
    int f15483A;

    /* JADX INFO: renamed from: B */
    private final Runnable f15484B;

    /* JADX INFO: renamed from: C */
    private final RecyclerView.AbstractC3837t f15485C;

    /* JADX INFO: renamed from: a */
    private final int f15486a;

    /* JADX INFO: renamed from: b */
    private final int f15487b;

    /* JADX INFO: renamed from: c */
    final StateListDrawable f15488c;

    /* JADX INFO: renamed from: d */
    final Drawable f15489d;

    /* JADX INFO: renamed from: e */
    private final int f15490e;

    /* JADX INFO: renamed from: f */
    private final int f15491f;

    /* JADX INFO: renamed from: g */
    private final StateListDrawable f15492g;

    /* JADX INFO: renamed from: h */
    private final Drawable f15493h;

    /* JADX INFO: renamed from: i */
    private final int f15494i;

    /* JADX INFO: renamed from: j */
    private final int f15495j;

    /* JADX INFO: renamed from: k */
    int f15496k;

    /* JADX INFO: renamed from: l */
    int f15497l;

    /* JADX INFO: renamed from: m */
    float f15498m;

    /* JADX INFO: renamed from: n */
    int f15499n;

    /* JADX INFO: renamed from: o */
    int f15500o;

    /* JADX INFO: renamed from: p */
    float f15501p;

    /* JADX INFO: renamed from: s */
    private RecyclerView f15504s;

    /* JADX INFO: renamed from: z */
    final ValueAnimator f15511z;

    /* JADX INFO: renamed from: q */
    private int f15502q = 0;

    /* JADX INFO: renamed from: r */
    private int f15503r = 0;

    /* JADX INFO: renamed from: t */
    private boolean f15505t = false;

    /* JADX INFO: renamed from: u */
    private boolean f15506u = false;

    /* JADX INFO: renamed from: v */
    private int f15507v = 0;

    /* JADX INFO: renamed from: w */
    private int f15508w = 0;

    /* JADX INFO: renamed from: x */
    private final int[] f15509x = new int[2];

    /* JADX INFO: renamed from: y */
    private final int[] f15510y = new int[2];

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3853d.this.m17259q(ServiceStarter.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends RecyclerView.AbstractC3837t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3837t
        /* JADX INFO: renamed from: b */
        public void mo16993b(RecyclerView recyclerView, int i10, int i11) {
            C3853d.this.m17257B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private boolean f15514a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15514a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f15514a) {
                this.f15514a = false;
                return;
            }
            if (((Float) C3853d.this.f15511z.getAnimatedValue()).floatValue() == 0.0f) {
                C3853d c3853d = C3853d.this;
                c3853d.f15483A = 0;
                c3853d.m17263y(0);
            } else {
                C3853d c3853d2 = C3853d.this;
                c3853d2.f15483A = 2;
                c3853d2.m17262v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C3853d.this.f15488c.setAlpha(iFloatValue);
            C3853d.this.f15489d.setAlpha(iFloatValue);
            C3853d.this.m17262v();
        }
    }

    C3853d(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f15511z = valueAnimatorOfFloat;
        this.f15483A = 0;
        this.f15484B = new a();
        this.f15485C = new b();
        this.f15488c = stateListDrawable;
        this.f15489d = drawable;
        this.f15492g = stateListDrawable2;
        this.f15493h = drawable2;
        this.f15490e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f15491f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f15494i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f15495j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f15486a = i11;
        this.f15487b = i12;
        stateListDrawable.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
        drawable.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        m17258j(recyclerView);
    }

    /* JADX INFO: renamed from: C */
    private void m17244C(float f10) {
        int[] iArrM17250p = m17250p();
        float fMax = Math.max(iArrM17250p[0], Math.min(iArrM17250p[1], f10));
        if (Math.abs(this.f15497l - fMax) < 2.0f) {
            return;
        }
        int iM17254x = m17254x(this.f15498m, fMax, iArrM17250p, this.f15504s.computeVerticalScrollRange(), this.f15504s.computeVerticalScrollOffset(), this.f15503r);
        if (iM17254x != 0) {
            this.f15504s.scrollBy(0, iM17254x);
        }
        this.f15498m = fMax;
    }

    /* JADX INFO: renamed from: k */
    private void m17245k() {
        this.f15504s.removeCallbacks(this.f15484B);
    }

    /* JADX INFO: renamed from: l */
    private void m17246l() {
        this.f15504s.m16693W0(this);
        this.f15504s.m16695X0(this);
        this.f15504s.m16697Y0(this.f15485C);
        m17245k();
    }

    /* JADX INFO: renamed from: m */
    private void m17247m(Canvas canvas) {
        int i10 = this.f15503r;
        int i11 = this.f15494i;
        int i12 = i10 - i11;
        int i13 = this.f15500o;
        int i14 = this.f15499n;
        int i15 = i13 - (i14 / 2);
        this.f15492g.setBounds(0, 0, i14, i11);
        this.f15493h.setBounds(0, 0, this.f15502q, this.f15495j);
        canvas.translate(0.0f, i12);
        this.f15493h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f15492g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    /* JADX INFO: renamed from: n */
    private void m17248n(Canvas canvas) {
        int i10 = this.f15502q;
        int i11 = this.f15490e;
        int i12 = i10 - i11;
        int i13 = this.f15497l;
        int i14 = this.f15496k;
        int i15 = i13 - (i14 / 2);
        this.f15488c.setBounds(0, 0, i11, i14);
        this.f15489d.setBounds(0, 0, this.f15491f, this.f15503r);
        if (!m17252s()) {
            canvas.translate(i12, 0.0f);
            this.f15489d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f15488c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f15489d.draw(canvas);
        canvas.translate(this.f15490e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f15488c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f15490e, -i15);
    }

    /* JADX INFO: renamed from: o */
    private int[] m17249o() {
        int[] iArr = this.f15510y;
        int i10 = this.f15487b;
        iArr[0] = i10;
        iArr[1] = this.f15502q - i10;
        return iArr;
    }

    /* JADX INFO: renamed from: p */
    private int[] m17250p() {
        int[] iArr = this.f15509x;
        int i10 = this.f15487b;
        iArr[0] = i10;
        iArr[1] = this.f15503r - i10;
        return iArr;
    }

    /* JADX INFO: renamed from: r */
    private void m17251r(float f10) {
        int[] iArrM17249o = m17249o();
        float fMax = Math.max(iArrM17249o[0], Math.min(iArrM17249o[1], f10));
        if (Math.abs(this.f15500o - fMax) < 2.0f) {
            return;
        }
        int iM17254x = m17254x(this.f15501p, fMax, iArrM17249o, this.f15504s.computeHorizontalScrollRange(), this.f15504s.computeHorizontalScrollOffset(), this.f15502q);
        if (iM17254x != 0) {
            this.f15504s.scrollBy(iM17254x, 0);
        }
        this.f15501p = fMax;
    }

    /* JADX INFO: renamed from: s */
    private boolean m17252s() {
        return AbstractC1618W.m6131w(this.f15504s) == 1;
    }

    /* JADX INFO: renamed from: w */
    private void m17253w(int i10) {
        m17245k();
        this.f15504s.postDelayed(this.f15484B, i10);
    }

    /* JADX INFO: renamed from: x */
    private int m17254x(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    /* JADX INFO: renamed from: z */
    private void m17255z() {
        this.f15504s.m16709h(this);
        this.f15504s.m16712j(this);
        this.f15504s.m16715k(this.f15485C);
    }

    /* JADX INFO: renamed from: A */
    public void m17256A() {
        int i10 = this.f15483A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f15511z.cancel();
            }
        }
        this.f15483A = 1;
        ValueAnimator valueAnimator = this.f15511z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f15511z.setDuration(500L);
        this.f15511z.setStartDelay(0L);
        this.f15511z.start();
    }

    /* JADX INFO: renamed from: B */
    void m17257B(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f15504s.computeVerticalScrollRange();
        int i12 = this.f15503r;
        this.f15505t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f15486a;
        int iComputeHorizontalScrollRange = this.f15504s.computeHorizontalScrollRange();
        int i13 = this.f15502q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f15486a;
        this.f15506u = z10;
        boolean z11 = this.f15505t;
        if (!z11 && !z10) {
            if (this.f15507v != 0) {
                m17263y(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f15497l = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f15496k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f15506u) {
            float f11 = i13;
            this.f15500o = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f15499n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f15507v;
        if (i14 == 0 || i14 == 1) {
            m17263y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC3836s
    /* JADX INFO: renamed from: a */
    public void mo16989a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f15507v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM17261u = m17261u(motionEvent.getX(), motionEvent.getY());
            boolean zM17260t = m17260t(motionEvent.getX(), motionEvent.getY());
            if (zM17261u || zM17260t) {
                if (zM17260t) {
                    this.f15508w = 1;
                    this.f15501p = (int) motionEvent.getX();
                } else if (zM17261u) {
                    this.f15508w = 2;
                    this.f15498m = (int) motionEvent.getY();
                }
                m17263y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f15507v == 2) {
            this.f15498m = 0.0f;
            this.f15501p = 0.0f;
            m17263y(1);
            this.f15508w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f15507v == 2) {
            m17256A();
            if (this.f15508w == 1) {
                m17251r(motionEvent.getX());
            }
            if (this.f15508w == 2) {
                m17244C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC3836s
    /* JADX INFO: renamed from: b */
    public boolean mo16990b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f15507v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zM17261u = m17261u(motionEvent.getX(), motionEvent.getY());
        boolean zM17260t = m17260t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM17261u && !zM17260t)) {
            return false;
        }
        if (zM17260t) {
            this.f15508w = 1;
            this.f15501p = (int) motionEvent.getX();
        } else if (zM17261u) {
            this.f15508w = 2;
            this.f15498m = (int) motionEvent.getY();
        }
        m17263y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3832o
    /* JADX INFO: renamed from: i */
    public void mo16875i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C3814A c3814a) {
        if (this.f15502q != this.f15504s.getWidth() || this.f15503r != this.f15504s.getHeight()) {
            this.f15502q = this.f15504s.getWidth();
            this.f15503r = this.f15504s.getHeight();
            m17263y(0);
        } else if (this.f15483A != 0) {
            if (this.f15505t) {
                m17248n(canvas);
            }
            if (this.f15506u) {
                m17247m(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m17258j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f15504s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m17246l();
        }
        this.f15504s = recyclerView;
        if (recyclerView != null) {
            m17255z();
        }
    }

    /* JADX INFO: renamed from: q */
    void m17259q(int i10) {
        int i11 = this.f15483A;
        if (i11 == 1) {
            this.f15511z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f15483A = 3;
        ValueAnimator valueAnimator = this.f15511z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f15511z.setDuration(i10);
        this.f15511z.start();
    }

    /* JADX INFO: renamed from: t */
    boolean m17260t(float f10, float f11) {
        if (f11 < this.f15503r - this.f15494i) {
            return false;
        }
        int i10 = this.f15500o;
        int i11 = this.f15499n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    /* JADX INFO: renamed from: u */
    boolean m17261u(float f10, float f11) {
        if (m17252s()) {
            if (f10 > this.f15490e) {
                return false;
            }
        } else if (f10 < this.f15502q - this.f15490e) {
            return false;
        }
        int i10 = this.f15497l;
        int i11 = this.f15496k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    /* JADX INFO: renamed from: v */
    void m17262v() {
        this.f15504s.invalidate();
    }

    /* JADX INFO: renamed from: y */
    void m17263y(int i10) {
        if (i10 == 2 && this.f15507v != 2) {
            this.f15488c.setState(f15481D);
            m17245k();
        }
        if (i10 == 0) {
            m17262v();
        } else {
            m17256A();
        }
        if (this.f15507v == 2 && i10 != 2) {
            this.f15488c.setState(f15482E);
            m17253w(1200);
        } else if (i10 == 1) {
            m17253w(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        }
        this.f15507v = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC3836s
    /* JADX INFO: renamed from: c */
    public void mo16991c(boolean z10) {
    }
}
