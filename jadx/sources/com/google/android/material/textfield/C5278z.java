package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C3385C;
import androidx.appcompat.widget.C3419Z;
import androidx.core.widget.AbstractC3576i;
import com.google.android.material.internal.AbstractC5228n;
import com.google.android.material.internal.CheckableImageButton;
import p168O.C1759i;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6011c;

/* JADX INFO: renamed from: com.google.android.material.textfield.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5278z extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private final TextInputLayout f21360a;

    /* JADX INFO: renamed from: b */
    private final TextView f21361b;

    /* JADX INFO: renamed from: c */
    private CharSequence f21362c;

    /* JADX INFO: renamed from: d */
    private final CheckableImageButton f21363d;

    /* JADX INFO: renamed from: e */
    private ColorStateList f21364e;

    /* JADX INFO: renamed from: f */
    private PorterDuff.Mode f21365f;

    /* JADX INFO: renamed from: i */
    private int f21366i;

    /* JADX INFO: renamed from: n */
    private ImageView.ScaleType f21367n;

    /* JADX INFO: renamed from: o */
    private View.OnLongClickListener f21368o;

    /* JADX INFO: renamed from: p */
    private boolean f21369p;

    C5278z(TextInputLayout textInputLayout, C3419Z c3419z) {
        super(textInputLayout.getContext());
        this.f21360a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(AbstractC1791g.f6048c, (ViewGroup) this, false);
        this.f21363d = checkableImageButton;
        AbstractC5272t.m23603e(checkableImageButton);
        C3385C c3385c = new C3385C(getContext());
        this.f21361b = c3385c;
        m23675j(c3419z);
        m23674i(c3419z);
        addView(checkableImageButton);
        addView(c3385c);
    }

    /* JADX INFO: renamed from: C */
    private void m23673C() {
        int i10 = (this.f21362c == null || this.f21369p) ? 8 : 0;
        setVisibility((this.f21363d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f21361b.setVisibility(i10);
        this.f21360a.m23454p0();
    }

    /* JADX INFO: renamed from: i */
    private void m23674i(C3419Z c3419z) {
        this.f21361b.setVisibility(8);
        this.f21361b.setId(AbstractC1789e.f6016N);
        this.f21361b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f21361b.setAccessibilityLiveRegion(1);
        m23690o(c3419z.m13675n(AbstractC1794j.f6378p5, 0));
        if (c3419z.m13680s(AbstractC1794j.f6385q5)) {
            m23691p(c3419z.m13664c(AbstractC1794j.f6385q5));
        }
        m23689n(c3419z.m13677p(AbstractC1794j.f6371o5));
    }

    /* JADX INFO: renamed from: j */
    private void m23675j(C3419Z c3419z) {
        if (AbstractC6011c.m25557g(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.f21363d.getLayoutParams()).setMarginEnd(0);
        }
        m23696u(null);
        m23697v(null);
        if (c3419z.m13680s(AbstractC1794j.f6427w5)) {
            this.f21364e = AbstractC6011c.m25552b(getContext(), c3419z, AbstractC1794j.f6427w5);
        }
        if (c3419z.m13680s(AbstractC1794j.f6434x5)) {
            this.f21365f = AbstractC5228n.m23278h(c3419z.m13672k(AbstractC1794j.f6434x5, -1), null);
        }
        if (c3419z.m13680s(AbstractC1794j.f6406t5)) {
            m23694s(c3419z.m13668g(AbstractC1794j.f6406t5));
            if (c3419z.m13680s(AbstractC1794j.f6399s5)) {
                m23693r(c3419z.m13677p(AbstractC1794j.f6399s5));
            }
            m23692q(c3419z.m13662a(AbstractC1794j.f6392r5, true));
        }
        m23695t(c3419z.m13667f(AbstractC1794j.f6413u5, getResources().getDimensionPixelSize(AbstractC1787c.f5961U)));
        if (c3419z.m13680s(AbstractC1794j.f6420v5)) {
            m23698w(AbstractC5272t.m23600b(c3419z.m13672k(AbstractC1794j.f6420v5, -1)));
        }
    }

    /* JADX INFO: renamed from: A */
    void m23676A(C1759i c1759i) {
        if (this.f21361b.getVisibility() != 0) {
            c1759i.m6888S0(this.f21363d);
        } else {
            c1759i.m6853A0(this.f21361b);
            c1759i.m6888S0(this.f21361b);
        }
    }

    /* JADX INFO: renamed from: B */
    void m23677B() {
        EditText editText = this.f21360a.f21189e;
        if (editText == null) {
            return;
        }
        this.f21361b.setPaddingRelative(m23686k() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(AbstractC1787c.f5945E), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: a */
    CharSequence m23678a() {
        return this.f21362c;
    }

    /* JADX INFO: renamed from: b */
    ColorStateList m23679b() {
        return this.f21361b.getTextColors();
    }

    /* JADX INFO: renamed from: c */
    int m23680c() {
        return getPaddingStart() + this.f21361b.getPaddingStart() + (m23686k() ? this.f21363d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f21363d.getLayoutParams()).getMarginEnd() : 0);
    }

    /* JADX INFO: renamed from: d */
    TextView m23681d() {
        return this.f21361b;
    }

    /* JADX INFO: renamed from: e */
    CharSequence m23682e() {
        return this.f21363d.getContentDescription();
    }

    /* JADX INFO: renamed from: f */
    Drawable m23683f() {
        return this.f21363d.getDrawable();
    }

    /* JADX INFO: renamed from: g */
    int m23684g() {
        return this.f21366i;
    }

    /* JADX INFO: renamed from: h */
    ImageView.ScaleType m23685h() {
        return this.f21367n;
    }

    /* JADX INFO: renamed from: k */
    boolean m23686k() {
        return this.f21363d.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: l */
    void m23687l(boolean z10) {
        this.f21369p = z10;
        m23673C();
    }

    /* JADX INFO: renamed from: m */
    void m23688m() {
        AbstractC5272t.m23602d(this.f21360a, this.f21363d, this.f21364e);
    }

    /* JADX INFO: renamed from: n */
    void m23689n(CharSequence charSequence) {
        this.f21362c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f21361b.setText(charSequence);
        m23673C();
    }

    /* JADX INFO: renamed from: o */
    void m23690o(int i10) {
        AbstractC3576i.m14783l(this.f21361b, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m23677B();
    }

    /* JADX INFO: renamed from: p */
    void m23691p(ColorStateList colorStateList) {
        this.f21361b.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: q */
    void m23692q(boolean z10) {
        this.f21363d.setCheckable(z10);
    }

    /* JADX INFO: renamed from: r */
    void m23693r(CharSequence charSequence) {
        if (m23682e() != charSequence) {
            this.f21363d.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: s */
    void m23694s(Drawable drawable) {
        this.f21363d.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC5272t.m23599a(this.f21360a, this.f21363d, this.f21364e, this.f21365f);
            m23701z(true);
            m23688m();
        } else {
            m23701z(false);
            m23696u(null);
            m23697v(null);
            m23693r(null);
        }
    }

    /* JADX INFO: renamed from: t */
    void m23695t(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f21366i) {
            this.f21366i = i10;
            AbstractC5272t.m23605g(this.f21363d, i10);
        }
    }

    /* JADX INFO: renamed from: u */
    void m23696u(View.OnClickListener onClickListener) {
        AbstractC5272t.m23606h(this.f21363d, onClickListener, this.f21368o);
    }

    /* JADX INFO: renamed from: v */
    void m23697v(View.OnLongClickListener onLongClickListener) {
        this.f21368o = onLongClickListener;
        AbstractC5272t.m23607i(this.f21363d, onLongClickListener);
    }

    /* JADX INFO: renamed from: w */
    void m23698w(ImageView.ScaleType scaleType) {
        this.f21367n = scaleType;
        AbstractC5272t.m23608j(this.f21363d, scaleType);
    }

    /* JADX INFO: renamed from: x */
    void m23699x(ColorStateList colorStateList) {
        if (this.f21364e != colorStateList) {
            this.f21364e = colorStateList;
            AbstractC5272t.m23599a(this.f21360a, this.f21363d, colorStateList, this.f21365f);
        }
    }

    /* JADX INFO: renamed from: y */
    void m23700y(PorterDuff.Mode mode) {
        if (this.f21365f != mode) {
            this.f21365f = mode;
            AbstractC5272t.m23599a(this.f21360a, this.f21363d, this.f21364e, mode);
        }
    }

    /* JADX INFO: renamed from: z */
    void m23701z(boolean z10) {
        if (m23686k() != z10) {
            this.f21363d.setVisibility(z10 ? 0 : 8);
            m23677B();
            m23673C();
        }
    }
}
