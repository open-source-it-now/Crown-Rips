package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import p168O.C1759i;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1788d;
import p173O4.AbstractC1792h;
import p185P4.AbstractC1910a;
import p332b5.AbstractC3992d;

/* JADX INFO: renamed from: com.google.android.material.textfield.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5268p extends AbstractC5271s {

    /* JADX INFO: renamed from: e */
    private final int f21261e;

    /* JADX INFO: renamed from: f */
    private final int f21262f;

    /* JADX INFO: renamed from: g */
    private final TimeInterpolator f21263g;

    /* JADX INFO: renamed from: h */
    private AutoCompleteTextView f21264h;

    /* JADX INFO: renamed from: i */
    private final View.OnClickListener f21265i;

    /* JADX INFO: renamed from: j */
    private final View.OnFocusChangeListener f21266j;

    /* JADX INFO: renamed from: k */
    private final AccessibilityManager.TouchExplorationStateChangeListener f21267k;

    /* JADX INFO: renamed from: l */
    private boolean f21268l;

    /* JADX INFO: renamed from: m */
    private boolean f21269m;

    /* JADX INFO: renamed from: n */
    private boolean f21270n;

    /* JADX INFO: renamed from: o */
    private long f21271o;

    /* JADX INFO: renamed from: p */
    private AccessibilityManager f21272p;

    /* JADX INFO: renamed from: q */
    private ValueAnimator f21273q;

    /* JADX INFO: renamed from: r */
    private ValueAnimator f21274r;

    /* JADX INFO: renamed from: com.google.android.material.textfield.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5268p.this.m23598r();
            C5268p.this.f21274r.start();
        }
    }

    C5268p(C5270r c5270r) {
        super(c5270r);
        this.f21265i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f21257a.m23500J();
            }
        };
        this.f21266j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C5268p.m23505y(this.f21258a, view, z10);
            }
        };
        this.f21267k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.google.android.material.textfield.n
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                C5268p.m23503w(this.f21259a, z10);
            }
        };
        this.f21271o = Long.MAX_VALUE;
        this.f21262f = AbstractC3992d.m18204f(c5270r.getContext(), AbstractC1785a.f5932x, 67);
        this.f21261e = AbstractC3992d.m18204f(c5270r.getContext(), AbstractC1785a.f5932x, 50);
        this.f21263g = AbstractC3992d.m18205g(c5270r.getContext(), AbstractC1785a.f5898B, AbstractC1910a.f6817a);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m23491A(C5268p c5268p) {
        c5268p.m23501K();
        c5268p.m23498H(false);
    }

    /* JADX INFO: renamed from: D */
    private static AutoCompleteTextView m23494D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* JADX INFO: renamed from: E */
    private ValueAnimator m23495E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f21263g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5268p.m23504x(this.f21254a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: F */
    private void m23496F() {
        this.f21274r = m23495E(this.f21262f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM23495E = m23495E(this.f21261e, 1.0f, 0.0f);
        this.f21273q = valueAnimatorM23495E;
        valueAnimatorM23495E.addListener(new a());
    }

    /* JADX INFO: renamed from: G */
    private boolean m23497G() {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f21271o;
        return jUptimeMillis < 0 || jUptimeMillis > 300;
    }

    /* JADX INFO: renamed from: H */
    private void m23498H(boolean z10) {
        if (this.f21270n != z10) {
            this.f21270n = z10;
            this.f21274r.cancel();
            this.f21273q.start();
        }
    }

    /* JADX INFO: renamed from: I */
    private void m23499I() {
        this.f21264h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C5268p.m23506z(this.f21255a, view, motionEvent);
            }
        });
        this.f21264h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C5268p.m23491A(this.f21256a);
            }
        });
        this.f21264h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m23500J() {
        if (this.f21264h == null) {
            return;
        }
        if (m23497G()) {
            this.f21269m = false;
        }
        if (this.f21269m) {
            this.f21269m = false;
            return;
        }
        m23498H(!this.f21270n);
        if (!this.f21270n) {
            this.f21264h.dismissDropDown();
        } else {
            this.f21264h.requestFocus();
            this.f21264h.showDropDown();
        }
    }

    /* JADX INFO: renamed from: K */
    private void m23501K() {
        this.f21269m = true;
        this.f21271o = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m23502v(C5268p c5268p) {
        boolean zIsPopupShowing = c5268p.f21264h.isPopupShowing();
        c5268p.m23498H(zIsPopupShowing);
        c5268p.f21269m = zIsPopupShowing;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m23503w(C5268p c5268p, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = c5268p.f21264h;
        if (autoCompleteTextView == null || AbstractC5269q.m23516a(autoCompleteTextView)) {
            return;
        }
        c5268p.f21309d.setImportantForAccessibility(z10 ? 2 : 1);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m23504x(C5268p c5268p, ValueAnimator valueAnimator) {
        c5268p.getClass();
        c5268p.f21309d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m23505y(C5268p c5268p, View view, boolean z10) {
        c5268p.f21268l = z10;
        c5268p.m23598r();
        if (z10) {
            return;
        }
        c5268p.m23498H(false);
        c5268p.f21269m = false;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m23506z(C5268p c5268p, View view, MotionEvent motionEvent) {
        c5268p.getClass();
        if (motionEvent.getAction() == 1) {
            if (c5268p.m23497G()) {
                c5268p.f21269m = false;
            }
            c5268p.m23500J();
            c5268p.m23501K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: a */
    public void mo23472a(Editable editable) {
        if (this.f21272p.isTouchExplorationEnabled() && AbstractC5269q.m23516a(this.f21264h) && !this.f21309d.hasFocus()) {
            this.f21264h.dismissDropDown();
        }
        this.f21264h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                C5268p.m23502v(this.f21260a);
            }
        });
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: c */
    int mo23473c() {
        return AbstractC1792h.f6070g;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: d */
    int mo23474d() {
        return AbstractC1788d.f6000g;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo23475e() {
        return this.f21266j;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo23476f() {
        return this.f21265i;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: h */
    public AccessibilityManager.TouchExplorationStateChangeListener mo23507h() {
        return this.f21267k;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: i */
    boolean mo23508i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: j */
    boolean mo23509j() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: k */
    boolean mo23510k() {
        return this.f21268l;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: l */
    boolean mo23511l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: m */
    boolean mo23512m() {
        return this.f21270n;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: n */
    public void mo23478n(EditText editText) {
        this.f21264h = m23494D(editText);
        m23499I();
        this.f21306a.setErrorIconDrawable((Drawable) null);
        if (!AbstractC5269q.m23516a(editText) && this.f21272p.isTouchExplorationEnabled()) {
            this.f21309d.setImportantForAccessibility(2);
        }
        this.f21306a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: o */
    public void mo23513o(View view, C1759i c1759i) {
        if (!AbstractC5269q.m23516a(this.f21264h)) {
            c1759i.m6923p0(Spinner.class.getName());
        }
        if (c1759i.m6902b0()) {
            c1759i.m6941z0(null);
        }
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: p */
    public void mo23514p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f21272p.isEnabled() || AbstractC5269q.m23516a(this.f21264h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f21270n && !this.f21264h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            m23500J();
            m23501K();
        }
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: s */
    void mo23480s() {
        m23496F();
        this.f21272p = (AccessibilityManager) this.f21308c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: t */
    boolean mo23515t() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: u */
    void mo23481u() {
        AutoCompleteTextView autoCompleteTextView = this.f21264h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f21264h.setOnDismissListener(null);
        }
    }
}
