package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1788d;
import p173O4.AbstractC1792h;
import p185P4.AbstractC1910a;
import p332b5.AbstractC3992d;

/* JADX INFO: renamed from: com.google.android.material.textfield.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5258f extends AbstractC5271s {

    /* JADX INFO: renamed from: e */
    private final int f21241e;

    /* JADX INFO: renamed from: f */
    private final int f21242f;

    /* JADX INFO: renamed from: g */
    private final TimeInterpolator f21243g;

    /* JADX INFO: renamed from: h */
    private final TimeInterpolator f21244h;

    /* JADX INFO: renamed from: i */
    private EditText f21245i;

    /* JADX INFO: renamed from: j */
    private final View.OnClickListener f21246j;

    /* JADX INFO: renamed from: k */
    private final View.OnFocusChangeListener f21247k;

    /* JADX INFO: renamed from: l */
    private AnimatorSet f21248l;

    /* JADX INFO: renamed from: m */
    private ValueAnimator f21249m;

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C5258f.this.f21307b.m23560a0(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5258f.this.f21307b.m23560a0(false);
        }
    }

    C5258f(C5270r c5270r) {
        super(c5270r);
        this.f21246j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5258f.m23467v(this.f21236a, view);
            }
        };
        this.f21247k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C5258f c5258f = this.f21237a;
                c5258f.m23462A(c5258f.m23466E());
            }
        };
        this.f21241e = AbstractC3992d.m18204f(c5270r.getContext(), AbstractC1785a.f5932x, 100);
        this.f21242f = AbstractC3992d.m18204f(c5270r.getContext(), AbstractC1785a.f5932x, 150);
        this.f21243g = AbstractC3992d.m18205g(c5270r.getContext(), AbstractC1785a.f5898B, AbstractC1910a.f6817a);
        this.f21244h = AbstractC3992d.m18205g(c5270r.getContext(), AbstractC1785a.f5897A, AbstractC1910a.f6820d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m23462A(boolean z10) {
        boolean z11 = this.f21307b.m23540F() == z10;
        if (z10 && !this.f21248l.isRunning()) {
            this.f21249m.cancel();
            this.f21248l.start();
            if (z11) {
                this.f21248l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f21248l.cancel();
        this.f21249m.start();
        if (z11) {
            this.f21249m.end();
        }
    }

    /* JADX INFO: renamed from: B */
    private ValueAnimator m23463B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f21243g);
        valueAnimatorOfFloat.setDuration(this.f21241e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5258f.m23469x(this.f21238a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: C */
    private ValueAnimator m23464C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f21244h);
        valueAnimatorOfFloat.setDuration(this.f21242f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5258f.m23470y(this.f21240a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: D */
    private void m23465D() {
        ValueAnimator valueAnimatorM23464C = m23464C();
        ValueAnimator valueAnimatorM23463B = m23463B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f21248l = animatorSet;
        animatorSet.playTogether(valueAnimatorM23464C, valueAnimatorM23463B);
        this.f21248l.addListener(new a());
        ValueAnimator valueAnimatorM23463B2 = m23463B(1.0f, 0.0f);
        this.f21249m = valueAnimatorM23463B2;
        valueAnimatorM23463B2.addListener(new b());
    }

    /* JADX INFO: renamed from: E */
    private boolean m23466E() {
        EditText editText = this.f21245i;
        if (editText != null) {
            return (editText.hasFocus() || this.f21309d.hasFocus()) && this.f21245i.getText().length() > 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m23467v(C5258f c5258f, View view) {
        EditText editText = c5258f.f21245i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c5258f.m23598r();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m23469x(C5258f c5258f, ValueAnimator valueAnimator) {
        c5258f.getClass();
        c5258f.f21309d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m23470y(C5258f c5258f, ValueAnimator valueAnimator) {
        c5258f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c5258f.f21309d.setScaleX(fFloatValue);
        c5258f.f21309d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: a */
    void mo23472a(Editable editable) {
        if (this.f21307b.m23589w() != null) {
            return;
        }
        m23462A(m23466E());
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: c */
    int mo23473c() {
        return AbstractC1792h.f6068e;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: d */
    int mo23474d() {
        return AbstractC1788d.f6001h;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo23475e() {
        return this.f21247k;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo23476f() {
        return this.f21246j;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: g */
    View.OnFocusChangeListener mo23477g() {
        return this.f21247k;
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: n */
    public void mo23478n(EditText editText) {
        this.f21245i = editText;
        this.f21306a.setEndIconVisible(m23466E());
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: q */
    void mo23479q(boolean z10) {
        if (this.f21307b.m23589w() == null) {
            return;
        }
        m23462A(z10);
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: s */
    void mo23480s() {
        m23465D();
    }

    @Override // com.google.android.material.textfield.AbstractC5271s
    /* JADX INFO: renamed from: u */
    void mo23481u() {
        EditText editText = this.f21245i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21239a.m23462A(true);
                }
            });
        }
    }
}
