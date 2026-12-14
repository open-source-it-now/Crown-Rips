package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C3385C;
import androidx.core.widget.AbstractC3576i;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p185P4.AbstractC1910a;
import p185P4.AbstractC1911b;
import p332b5.AbstractC3992d;
import p355d5.AbstractC6011c;

/* JADX INFO: renamed from: com.google.android.material.textfield.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5273u {

    /* JADX INFO: renamed from: A */
    private ColorStateList f21310A;

    /* JADX INFO: renamed from: B */
    private Typeface f21311B;

    /* JADX INFO: renamed from: a */
    private final int f21312a;

    /* JADX INFO: renamed from: b */
    private final int f21313b;

    /* JADX INFO: renamed from: c */
    private final int f21314c;

    /* JADX INFO: renamed from: d */
    private final TimeInterpolator f21315d;

    /* JADX INFO: renamed from: e */
    private final TimeInterpolator f21316e;

    /* JADX INFO: renamed from: f */
    private final TimeInterpolator f21317f;

    /* JADX INFO: renamed from: g */
    private final Context f21318g;

    /* JADX INFO: renamed from: h */
    private final TextInputLayout f21319h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f21320i;

    /* JADX INFO: renamed from: j */
    private int f21321j;

    /* JADX INFO: renamed from: k */
    private FrameLayout f21322k;

    /* JADX INFO: renamed from: l */
    private Animator f21323l;

    /* JADX INFO: renamed from: m */
    private final float f21324m;

    /* JADX INFO: renamed from: n */
    private int f21325n;

    /* JADX INFO: renamed from: o */
    private int f21326o;

    /* JADX INFO: renamed from: p */
    private CharSequence f21327p;

    /* JADX INFO: renamed from: q */
    private boolean f21328q;

    /* JADX INFO: renamed from: r */
    private TextView f21329r;

    /* JADX INFO: renamed from: s */
    private CharSequence f21330s;

    /* JADX INFO: renamed from: t */
    private int f21331t;

    /* JADX INFO: renamed from: u */
    private int f21332u;

    /* JADX INFO: renamed from: v */
    private ColorStateList f21333v;

    /* JADX INFO: renamed from: w */
    private CharSequence f21334w;

    /* JADX INFO: renamed from: x */
    private boolean f21335x;

    /* JADX INFO: renamed from: y */
    private TextView f21336y;

    /* JADX INFO: renamed from: z */
    private int f21337z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21338a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f21339b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f21340c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TextView f21341d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f21338a = i10;
            this.f21339b = textView;
            this.f21340c = i11;
            this.f21341d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5273u.this.f21325n = this.f21338a;
            C5273u.this.f21323l = null;
            TextView textView = this.f21339b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f21340c == 1 && C5273u.this.f21329r != null) {
                    C5273u.this.f21329r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f21341d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f21341d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f21341d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f21341d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C5273u.this.f21319h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C5273u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f21318g = context;
        this.f21319h = textInputLayout;
        this.f21324m = context.getResources().getDimensionPixelSize(AbstractC1787c.f5972e);
        this.f21312a = AbstractC3992d.m18204f(context, AbstractC1785a.f5933y, JfifUtil.MARKER_EOI);
        this.f21313b = AbstractC3992d.m18204f(context, AbstractC1785a.f5930v, 167);
        this.f21314c = AbstractC3992d.m18204f(context, AbstractC1785a.f5933y, 167);
        this.f21315d = AbstractC3992d.m18205g(context, AbstractC1785a.f5934z, AbstractC1910a.f6820d);
        int i10 = AbstractC1785a.f5934z;
        TimeInterpolator timeInterpolator = AbstractC1910a.f6817a;
        this.f21316e = AbstractC3992d.m18205g(context, i10, timeInterpolator);
        this.f21317f = AbstractC3992d.m18205g(context, AbstractC1785a.f5898B, timeInterpolator);
    }

    /* JADX INFO: renamed from: D */
    private void m23609D(int i10, int i11) {
        TextView textViewM23622m;
        TextView textViewM23622m2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM23622m2 = m23622m(i11)) != null) {
            textViewM23622m2.setVisibility(0);
            textViewM23622m2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM23622m = m23622m(i10)) != null) {
            textViewM23622m.setVisibility(4);
            if (i10 == 1) {
                textViewM23622m.setText((CharSequence) null);
            }
        }
        this.f21325n = i11;
    }

    /* JADX INFO: renamed from: M */
    private void m23610M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m23611O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: P */
    private boolean m23612P(TextView textView, CharSequence charSequence) {
        if (this.f21319h.isLaidOut() && this.f21319h.isEnabled()) {
            return (this.f21326o == this.f21325n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    private void m23613S(int i10, int i11, boolean z10) {
        C5273u c5273u;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f21323l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c5273u = this;
            c5273u.m23619i(arrayList, this.f21335x, this.f21336y, 2, i10, i11);
            c5273u.m23619i(arrayList, c5273u.f21328q, c5273u.f21329r, 1, i10, i11);
            AbstractC1911b.m7387a(animatorSet, arrayList);
            animatorSet.addListener(c5273u.new a(i11, c5273u.m23622m(i10), i10, c5273u.m23622m(i11)));
            animatorSet.start();
        } else {
            c5273u = this;
            c5273u.m23609D(i10, i11);
        }
        c5273u.f21319h.m23455q0();
        c5273u.f21319h.m23457w0(z10);
        c5273u.f21319h.m23442C0();
    }

    /* JADX INFO: renamed from: g */
    private boolean m23618g() {
        return (this.f21320i == null || this.f21319h.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private void m23619i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorM23620j = m23620j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorM23620j.setStartDelay(this.f21314c);
            }
            list.add(objectAnimatorM23620j);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM23621k = m23621k(textView);
            objectAnimatorM23621k.setStartDelay(this.f21314c);
            list.add(objectAnimatorM23621k);
        }
    }

    /* JADX INFO: renamed from: j */
    private ObjectAnimator m23620j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f21313b : this.f21314c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f21316e : this.f21317f);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: k */
    private ObjectAnimator m23621k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f21324m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f21312a);
        objectAnimatorOfFloat.setInterpolator(this.f21315d);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: m */
    private TextView m23622m(int i10) {
        if (i10 == 1) {
            return this.f21329r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f21336y;
    }

    /* JADX INFO: renamed from: v */
    private int m23623v(boolean z10, int i10, int i11) {
        return z10 ? this.f21318g.getResources().getDimensionPixelSize(i10) : i11;
    }

    /* JADX INFO: renamed from: y */
    private boolean m23624y(int i10) {
        return (i10 != 1 || this.f21329r == null || TextUtils.isEmpty(this.f21327p)) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    boolean m23625A() {
        return this.f21328q;
    }

    /* JADX INFO: renamed from: B */
    boolean m23626B() {
        return this.f21335x;
    }

    /* JADX INFO: renamed from: C */
    void m23627C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f21320i == null) {
            return;
        }
        if (!m23653z(i10) || (frameLayout = this.f21322k) == null) {
            this.f21320i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f21321j - 1;
        this.f21321j = i11;
        m23611O(this.f21320i, i11);
    }

    /* JADX INFO: renamed from: E */
    void m23628E(int i10) {
        this.f21331t = i10;
        TextView textView = this.f21329r;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i10);
        }
    }

    /* JADX INFO: renamed from: F */
    void m23629F(CharSequence charSequence) {
        this.f21330s = charSequence;
        TextView textView = this.f21329r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: G */
    void m23630G(boolean z10) {
        if (this.f21328q == z10) {
            return;
        }
        m23641h();
        if (z10) {
            C3385C c3385c = new C3385C(this.f21318g);
            this.f21329r = c3385c;
            c3385c.setId(AbstractC1789e.f6013K);
            this.f21329r.setTextAlignment(5);
            Typeface typeface = this.f21311B;
            if (typeface != null) {
                this.f21329r.setTypeface(typeface);
            }
            m23631H(this.f21332u);
            m23632I(this.f21333v);
            m23629F(this.f21330s);
            m23628E(this.f21331t);
            this.f21329r.setVisibility(4);
            m23639e(this.f21329r, 0);
        } else {
            m23651w();
            m23627C(this.f21329r, 0);
            this.f21329r = null;
            this.f21319h.m23455q0();
            this.f21319h.m23442C0();
        }
        this.f21328q = z10;
    }

    /* JADX INFO: renamed from: H */
    void m23631H(int i10) {
        this.f21332u = i10;
        TextView textView = this.f21329r;
        if (textView != null) {
            this.f21319h.m23449c0(textView, i10);
        }
    }

    /* JADX INFO: renamed from: I */
    void m23632I(ColorStateList colorStateList) {
        this.f21333v = colorStateList;
        TextView textView = this.f21329r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: J */
    void m23633J(int i10) {
        this.f21337z = i10;
        TextView textView = this.f21336y;
        if (textView != null) {
            AbstractC3576i.m14783l(textView, i10);
        }
    }

    /* JADX INFO: renamed from: K */
    void m23634K(boolean z10) {
        if (this.f21335x == z10) {
            return;
        }
        m23641h();
        if (z10) {
            C3385C c3385c = new C3385C(this.f21318g);
            this.f21336y = c3385c;
            c3385c.setId(AbstractC1789e.f6014L);
            this.f21336y.setTextAlignment(5);
            Typeface typeface = this.f21311B;
            if (typeface != null) {
                this.f21336y.setTypeface(typeface);
            }
            this.f21336y.setVisibility(4);
            this.f21336y.setAccessibilityLiveRegion(1);
            m23633J(this.f21337z);
            m23635L(this.f21310A);
            m23639e(this.f21336y, 1);
            this.f21336y.setAccessibilityDelegate(new b());
        } else {
            m23652x();
            m23627C(this.f21336y, 1);
            this.f21336y = null;
            this.f21319h.m23455q0();
            this.f21319h.m23442C0();
        }
        this.f21335x = z10;
    }

    /* JADX INFO: renamed from: L */
    void m23635L(ColorStateList colorStateList) {
        this.f21310A = colorStateList;
        TextView textView = this.f21336y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: N */
    void m23636N(Typeface typeface) {
        if (typeface != this.f21311B) {
            this.f21311B = typeface;
            m23610M(this.f21329r, typeface);
            m23610M(this.f21336y, typeface);
        }
    }

    /* JADX INFO: renamed from: Q */
    void m23637Q(CharSequence charSequence) {
        m23641h();
        this.f21327p = charSequence;
        this.f21329r.setText(charSequence);
        int i10 = this.f21325n;
        if (i10 != 1) {
            this.f21326o = 1;
        }
        m23613S(i10, this.f21326o, m23612P(this.f21329r, charSequence));
    }

    /* JADX INFO: renamed from: R */
    void m23638R(CharSequence charSequence) {
        m23641h();
        this.f21334w = charSequence;
        this.f21336y.setText(charSequence);
        int i10 = this.f21325n;
        if (i10 != 2) {
            this.f21326o = 2;
        }
        m23613S(i10, this.f21326o, m23612P(this.f21336y, charSequence));
    }

    /* JADX INFO: renamed from: e */
    void m23639e(TextView textView, int i10) {
        if (this.f21320i == null && this.f21322k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f21318g);
            this.f21320i = linearLayout;
            linearLayout.setOrientation(0);
            this.f21319h.addView(this.f21320i, -1, -2);
            this.f21322k = new FrameLayout(this.f21318g);
            this.f21320i.addView(this.f21322k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f21319h.getEditText() != null) {
                m23640f();
            }
        }
        if (m23653z(i10)) {
            this.f21322k.setVisibility(0);
            this.f21322k.addView(textView);
        } else {
            this.f21320i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f21320i.setVisibility(0);
        this.f21321j++;
    }

    /* JADX INFO: renamed from: f */
    void m23640f() {
        if (m23618g()) {
            EditText editText = this.f21319h.getEditText();
            boolean zM25557g = AbstractC6011c.m25557g(this.f21318g);
            this.f21320i.setPaddingRelative(m23623v(zM25557g, AbstractC1787c.f5943C, editText.getPaddingStart()), m23623v(zM25557g, AbstractC1787c.f5944D, this.f21318g.getResources().getDimensionPixelSize(AbstractC1787c.f5942B)), m23623v(zM25557g, AbstractC1787c.f5943C, editText.getPaddingEnd()), 0);
        }
    }

    /* JADX INFO: renamed from: h */
    void m23641h() {
        Animator animator = this.f21323l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: l */
    boolean m23642l() {
        return m23624y(this.f21326o);
    }

    /* JADX INFO: renamed from: n */
    int m23643n() {
        return this.f21331t;
    }

    /* JADX INFO: renamed from: o */
    CharSequence m23644o() {
        return this.f21330s;
    }

    /* JADX INFO: renamed from: p */
    CharSequence m23645p() {
        return this.f21327p;
    }

    /* JADX INFO: renamed from: q */
    int m23646q() {
        TextView textView = this.f21329r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    ColorStateList m23647r() {
        TextView textView = this.f21329r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    CharSequence m23648s() {
        return this.f21334w;
    }

    /* JADX INFO: renamed from: t */
    View m23649t() {
        return this.f21336y;
    }

    /* JADX INFO: renamed from: u */
    int m23650u() {
        TextView textView = this.f21336y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: w */
    void m23651w() {
        this.f21327p = null;
        m23641h();
        if (this.f21325n == 1) {
            if (!this.f21335x || TextUtils.isEmpty(this.f21334w)) {
                this.f21326o = 0;
            } else {
                this.f21326o = 2;
            }
        }
        m23613S(this.f21325n, this.f21326o, m23612P(this.f21329r, ""));
    }

    /* JADX INFO: renamed from: x */
    void m23652x() {
        m23641h();
        int i10 = this.f21325n;
        if (i10 == 2) {
            this.f21326o = 0;
        }
        m23613S(i10, this.f21326o, m23612P(this.f21336y, ""));
    }

    /* JADX INFO: renamed from: z */
    boolean m23653z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
