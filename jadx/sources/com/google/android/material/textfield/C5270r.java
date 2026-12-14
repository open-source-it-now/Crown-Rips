package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.AbstractC3267b;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C3385C;
import androidx.appcompat.widget.C3419Z;
import androidx.core.widget.AbstractC3576i;
import com.google.android.material.internal.AbstractC5224j;
import com.google.android.material.internal.AbstractC5228n;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p036D.AbstractC0428a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1789e;
import p173O4.AbstractC1791g;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1794j;
import p355d5.AbstractC6011c;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: com.google.android.material.textfield.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5270r extends LinearLayout {

    /* JADX INFO: renamed from: A */
    private AccessibilityManager.TouchExplorationStateChangeListener f21276A;

    /* JADX INFO: renamed from: B */
    private final TextWatcher f21277B;

    /* JADX INFO: renamed from: C */
    private final TextInputLayout.InterfaceC5251g f21278C;

    /* JADX INFO: renamed from: a */
    final TextInputLayout f21279a;

    /* JADX INFO: renamed from: b */
    private final FrameLayout f21280b;

    /* JADX INFO: renamed from: c */
    private final CheckableImageButton f21281c;

    /* JADX INFO: renamed from: d */
    private ColorStateList f21282d;

    /* JADX INFO: renamed from: e */
    private PorterDuff.Mode f21283e;

    /* JADX INFO: renamed from: f */
    private View.OnLongClickListener f21284f;

    /* JADX INFO: renamed from: i */
    private final CheckableImageButton f21285i;

    /* JADX INFO: renamed from: n */
    private final d f21286n;

    /* JADX INFO: renamed from: o */
    private int f21287o;

    /* JADX INFO: renamed from: p */
    private final LinkedHashSet f21288p;

    /* JADX INFO: renamed from: q */
    private ColorStateList f21289q;

    /* JADX INFO: renamed from: r */
    private PorterDuff.Mode f21290r;

    /* JADX INFO: renamed from: s */
    private int f21291s;

    /* JADX INFO: renamed from: t */
    private ImageView.ScaleType f21292t;

    /* JADX INFO: renamed from: u */
    private View.OnLongClickListener f21293u;

    /* JADX INFO: renamed from: v */
    private CharSequence f21294v;

    /* JADX INFO: renamed from: w */
    private final TextView f21295w;

    /* JADX INFO: renamed from: x */
    private boolean f21296x;

    /* JADX INFO: renamed from: y */
    private EditText f21297y;

    /* JADX INFO: renamed from: z */
    private final AccessibilityManager f21298z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5224j {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C5270r.this.m23574m().mo23472a(editable);
        }

        @Override // com.google.android.material.internal.AbstractC5224j, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            C5270r.this.m23574m().mo23597b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements TextInputLayout.InterfaceC5251g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC5251g
        /* JADX INFO: renamed from: a */
        public void mo23458a(TextInputLayout textInputLayout) {
            if (C5270r.this.f21297y == textInputLayout.getEditText()) {
                return;
            }
            if (C5270r.this.f21297y != null) {
                C5270r.this.f21297y.removeTextChangedListener(C5270r.this.f21277B);
                if (C5270r.this.f21297y.getOnFocusChangeListener() == C5270r.this.m23574m().mo23475e()) {
                    C5270r.this.f21297y.setOnFocusChangeListener(null);
                }
            }
            C5270r.this.f21297y = textInputLayout.getEditText();
            if (C5270r.this.f21297y != null) {
                C5270r.this.f21297y.addTextChangedListener(C5270r.this.f21277B);
            }
            C5270r.this.m23574m().mo23478n(C5270r.this.f21297y);
            C5270r c5270r = C5270r.this;
            c5270r.m23528h0(c5270r.m23574m());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C5270r.this.m23527g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C5270r.this.m23520M();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.r$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d {

        /* JADX INFO: renamed from: a */
        private final SparseArray f21302a = new SparseArray();

        /* JADX INFO: renamed from: b */
        private final C5270r f21303b;

        /* JADX INFO: renamed from: c */
        private final int f21304c;

        /* JADX INFO: renamed from: d */
        private final int f21305d;

        d(C5270r c5270r, C3419Z c3419z) {
            this.f21303b = c5270r;
            this.f21304c = c3419z.m13675n(AbstractC1794j.f6164I4, 0);
            this.f21305d = c3419z.m13675n(AbstractC1794j.f6322h5, 0);
        }

        /* JADX INFO: renamed from: b */
        private AbstractC5271s m23595b(int i10) {
            if (i10 == -1) {
                return new C5259g(this.f21303b);
            }
            if (i10 == 0) {
                return new C5275w(this.f21303b);
            }
            if (i10 == 1) {
                return new C5277y(this.f21303b, this.f21305d);
            }
            if (i10 == 2) {
                return new C5258f(this.f21303b);
            }
            if (i10 == 3) {
                return new C5268p(this.f21303b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        /* JADX INFO: renamed from: c */
        AbstractC5271s m23596c(int i10) {
            AbstractC5271s abstractC5271s = (AbstractC5271s) this.f21302a.get(i10);
            if (abstractC5271s != null) {
                return abstractC5271s;
            }
            AbstractC5271s abstractC5271sM23595b = m23595b(i10);
            this.f21302a.append(i10, abstractC5271sM23595b);
            return abstractC5271sM23595b;
        }
    }

    C5270r(TextInputLayout textInputLayout, C3419Z c3419z) {
        super(textInputLayout.getContext());
        this.f21287o = 0;
        this.f21288p = new LinkedHashSet();
        this.f21277B = new a();
        b bVar = new b();
        this.f21278C = bVar;
        this.f21298z = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f21279a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f21280b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM23529i = m23529i(this, layoutInflaterFrom, AbstractC1789e.f6011I);
        this.f21281c = checkableImageButtonM23529i;
        CheckableImageButton checkableImageButtonM23529i2 = m23529i(frameLayout, layoutInflaterFrom, AbstractC1789e.f6010H);
        this.f21285i = checkableImageButtonM23529i2;
        this.f21286n = new d(this, c3419z);
        C3385C c3385c = new C3385C(getContext());
        this.f21295w = c3385c;
        m23518C(c3419z);
        m23517B(c3419z);
        m23519D(c3419z);
        frameLayout.addView(checkableImageButtonM23529i2);
        addView(c3385c);
        addView(frameLayout);
        addView(checkableImageButtonM23529i);
        textInputLayout.m23451j(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* JADX INFO: renamed from: B */
    private void m23517B(C3419Z c3419z) {
        if (!c3419z.m13680s(AbstractC1794j.f6329i5)) {
            if (c3419z.m13680s(AbstractC1794j.f6188M4)) {
                this.f21289q = AbstractC6011c.m25552b(getContext(), c3419z, AbstractC1794j.f6188M4);
            }
            if (c3419z.m13680s(AbstractC1794j.f6194N4)) {
                this.f21290r = AbstractC5228n.m23278h(c3419z.m13672k(AbstractC1794j.f6194N4, -1), null);
            }
        }
        if (c3419z.m13680s(AbstractC1794j.f6176K4)) {
            m23554U(c3419z.m13672k(AbstractC1794j.f6176K4, 0));
            if (c3419z.m13680s(AbstractC1794j.f6158H4)) {
                m23550Q(c3419z.m13677p(AbstractC1794j.f6158H4));
            }
            m23548O(c3419z.m13662a(AbstractC1794j.f6152G4, true));
        } else if (c3419z.m13680s(AbstractC1794j.f6329i5)) {
            if (c3419z.m13680s(AbstractC1794j.f6336j5)) {
                this.f21289q = AbstractC6011c.m25552b(getContext(), c3419z, AbstractC1794j.f6336j5);
            }
            if (c3419z.m13680s(AbstractC1794j.f6343k5)) {
                this.f21290r = AbstractC5228n.m23278h(c3419z.m13672k(AbstractC1794j.f6343k5, -1), null);
            }
            m23554U(c3419z.m13662a(AbstractC1794j.f6329i5, false) ? 1 : 0);
            m23550Q(c3419z.m13677p(AbstractC1794j.f6315g5));
        }
        m23553T(c3419z.m13667f(AbstractC1794j.f6170J4, getResources().getDimensionPixelSize(AbstractC1787c.f5961U)));
        if (c3419z.m13680s(AbstractC1794j.f6182L4)) {
            m23557X(AbstractC5272t.m23600b(c3419z.m13672k(AbstractC1794j.f6182L4, -1)));
        }
    }

    /* JADX INFO: renamed from: C */
    private void m23518C(C3419Z c3419z) {
        if (c3419z.m13680s(AbstractC1794j.f6224S4)) {
            this.f21282d = AbstractC6011c.m25552b(getContext(), c3419z, AbstractC1794j.f6224S4);
        }
        if (c3419z.m13680s(AbstractC1794j.f6230T4)) {
            this.f21283e = AbstractC5228n.m23278h(c3419z.m13672k(AbstractC1794j.f6230T4, -1), null);
        }
        if (c3419z.m13680s(AbstractC1794j.f6218R4)) {
            m23562c0(c3419z.m13668g(AbstractC1794j.f6218R4));
        }
        this.f21281c.setContentDescription(getResources().getText(AbstractC1792h.f6069f));
        this.f21281c.setImportantForAccessibility(2);
        this.f21281c.setClickable(false);
        this.f21281c.setPressable(false);
        this.f21281c.setCheckable(false);
        this.f21281c.setFocusable(false);
    }

    /* JADX INFO: renamed from: D */
    private void m23519D(C3419Z c3419z) {
        this.f21295w.setVisibility(8);
        this.f21295w.setId(AbstractC1789e.f6017O);
        this.f21295w.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f21295w.setAccessibilityLiveRegion(1);
        m23583q0(c3419z.m13675n(AbstractC1794j.f6448z5, 0));
        if (c3419z.m13680s(AbstractC1794j.f6111A5)) {
            m23585r0(c3419z.m13664c(AbstractC1794j.f6111A5));
        }
        m23581p0(c3419z.m13677p(AbstractC1794j.f6441y5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m23520M() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f21276A;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f21298z) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m23527g() {
        if (this.f21276A == null || this.f21298z == null || !isAttachedToWindow()) {
            return;
        }
        this.f21298z.addTouchExplorationStateChangeListener(this.f21276A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public void m23528h0(AbstractC5271s abstractC5271s) {
        if (this.f21297y == null) {
            return;
        }
        if (abstractC5271s.mo23475e() != null) {
            this.f21297y.setOnFocusChangeListener(abstractC5271s.mo23475e());
        }
        if (abstractC5271s.mo23477g() != null) {
            this.f21285i.setOnFocusChangeListener(abstractC5271s.mo23477g());
        }
    }

    /* JADX INFO: renamed from: i */
    private CheckableImageButton m23529i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(AbstractC1791g.f6047b, viewGroup, false);
        checkableImageButton.setId(i10);
        AbstractC5272t.m23603e(checkableImageButton);
        if (AbstractC6011c.m25557g(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: j */
    private void m23530j(int i10) {
        Iterator it = this.f21288p.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m23531s0(AbstractC5271s abstractC5271s) {
        abstractC5271s.mo23480s();
        this.f21276A = abstractC5271s.mo23507h();
        m23527g();
    }

    /* JADX INFO: renamed from: t */
    private int m23532t(AbstractC5271s abstractC5271s) {
        int i10 = this.f21286n.f21304c;
        return i10 == 0 ? abstractC5271s.mo23474d() : i10;
    }

    /* JADX INFO: renamed from: t0 */
    private void m23533t0(AbstractC5271s abstractC5271s) {
        m23520M();
        this.f21276A = null;
        abstractC5271s.mo23481u();
    }

    /* JADX INFO: renamed from: u0 */
    private void m23534u0(boolean z10) {
        if (!z10 || m23576n() == null) {
            AbstractC5272t.m23599a(this.f21279a, this.f21285i, this.f21289q, this.f21290r);
            return;
        }
        Drawable drawableMutate = AbstractC0428a.m1628r(m23576n()).mutate();
        drawableMutate.setTint(this.f21279a.getErrorCurrentTextColors());
        this.f21285i.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: v0 */
    private void m23535v0() {
        this.f21280b.setVisibility((this.f21285i.getVisibility() != 0 || m23541G()) ? 8 : 0);
        setVisibility((m23540F() || m23541G() || ((this.f21294v == null || this.f21296x) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: w0 */
    private void m23536w0() {
        this.f21281c.setVisibility(m23586s() != null && this.f21279a.m23444O() && this.f21279a.m23450d0() ? 0 : 8);
        m23535v0();
        m23591x0();
        if (m23538A()) {
            return;
        }
        this.f21279a.m23454p0();
    }

    /* JADX INFO: renamed from: y0 */
    private void m23537y0() {
        int visibility = this.f21295w.getVisibility();
        int i10 = (this.f21294v == null || this.f21296x) ? 8 : 0;
        if (visibility != i10) {
            m23574m().mo23479q(i10 == 0);
        }
        m23535v0();
        this.f21295w.setVisibility(i10);
        this.f21279a.m23454p0();
    }

    /* JADX INFO: renamed from: A */
    boolean m23538A() {
        return this.f21287o != 0;
    }

    /* JADX INFO: renamed from: E */
    boolean m23539E() {
        return m23538A() && this.f21285i.isChecked();
    }

    /* JADX INFO: renamed from: F */
    boolean m23540F() {
        return this.f21280b.getVisibility() == 0 && this.f21285i.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: G */
    boolean m23541G() {
        return this.f21281c.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: H */
    void m23542H(boolean z10) {
        this.f21296x = z10;
        m23537y0();
    }

    /* JADX INFO: renamed from: I */
    void m23543I() {
        m23536w0();
        m23545K();
        m23544J();
        if (m23574m().mo23515t()) {
            m23534u0(this.f21279a.m23450d0());
        }
    }

    /* JADX INFO: renamed from: J */
    void m23544J() {
        AbstractC5272t.m23602d(this.f21279a, this.f21285i, this.f21289q);
    }

    /* JADX INFO: renamed from: K */
    void m23545K() {
        AbstractC5272t.m23602d(this.f21279a, this.f21281c, this.f21282d);
    }

    /* JADX INFO: renamed from: L */
    void m23546L(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC5271s abstractC5271sM23574m = m23574m();
        boolean z12 = true;
        if (!abstractC5271sM23574m.mo23511l() || (zIsChecked = this.f21285i.isChecked()) == abstractC5271sM23574m.mo23512m()) {
            z11 = false;
        } else {
            this.f21285i.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!abstractC5271sM23574m.mo23509j() || (zIsActivated = this.f21285i.isActivated()) == abstractC5271sM23574m.mo23510k()) {
            z12 = z11;
        } else {
            m23547N(!zIsActivated);
        }
        if (z10 || z12) {
            m23544J();
        }
    }

    /* JADX INFO: renamed from: N */
    void m23547N(boolean z10) {
        this.f21285i.setActivated(z10);
    }

    /* JADX INFO: renamed from: O */
    void m23548O(boolean z10) {
        this.f21285i.setCheckable(z10);
    }

    /* JADX INFO: renamed from: P */
    void m23549P(int i10) {
        m23550Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: Q */
    void m23550Q(CharSequence charSequence) {
        if (m23572l() != charSequence) {
            this.f21285i.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: R */
    void m23551R(int i10) {
        m23552S(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    /* JADX INFO: renamed from: S */
    void m23552S(Drawable drawable) {
        this.f21285i.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC5272t.m23599a(this.f21279a, this.f21285i, this.f21289q, this.f21290r);
            m23544J();
        }
    }

    /* JADX INFO: renamed from: T */
    void m23553T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f21291s) {
            this.f21291s = i10;
            AbstractC5272t.m23605g(this.f21285i, i10);
            AbstractC5272t.m23605g(this.f21281c, i10);
        }
    }

    /* JADX INFO: renamed from: U */
    void m23554U(int i10) {
        if (this.f21287o == i10) {
            return;
        }
        m23533t0(m23574m());
        int i11 = this.f21287o;
        this.f21287o = i10;
        m23530j(i11);
        m23560a0(i10 != 0);
        AbstractC5271s abstractC5271sM23574m = m23574m();
        m23551R(m23532t(abstractC5271sM23574m));
        m23549P(abstractC5271sM23574m.mo23473c());
        m23548O(abstractC5271sM23574m.mo23511l());
        if (!abstractC5271sM23574m.mo23508i(this.f21279a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f21279a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        m23531s0(abstractC5271sM23574m);
        m23555V(abstractC5271sM23574m.mo23476f());
        EditText editText = this.f21297y;
        if (editText != null) {
            abstractC5271sM23574m.mo23478n(editText);
            m23528h0(abstractC5271sM23574m);
        }
        AbstractC5272t.m23599a(this.f21279a, this.f21285i, this.f21289q, this.f21290r);
        m23546L(true);
    }

    /* JADX INFO: renamed from: V */
    void m23555V(View.OnClickListener onClickListener) {
        AbstractC5272t.m23606h(this.f21285i, onClickListener, this.f21293u);
    }

    /* JADX INFO: renamed from: W */
    void m23556W(View.OnLongClickListener onLongClickListener) {
        this.f21293u = onLongClickListener;
        AbstractC5272t.m23607i(this.f21285i, onLongClickListener);
    }

    /* JADX INFO: renamed from: X */
    void m23557X(ImageView.ScaleType scaleType) {
        this.f21292t = scaleType;
        AbstractC5272t.m23608j(this.f21285i, scaleType);
        AbstractC5272t.m23608j(this.f21281c, scaleType);
    }

    /* JADX INFO: renamed from: Y */
    void m23558Y(ColorStateList colorStateList) {
        if (this.f21289q != colorStateList) {
            this.f21289q = colorStateList;
            AbstractC5272t.m23599a(this.f21279a, this.f21285i, colorStateList, this.f21290r);
        }
    }

    /* JADX INFO: renamed from: Z */
    void m23559Z(PorterDuff.Mode mode) {
        if (this.f21290r != mode) {
            this.f21290r = mode;
            AbstractC5272t.m23599a(this.f21279a, this.f21285i, this.f21289q, mode);
        }
    }

    /* JADX INFO: renamed from: a0 */
    void m23560a0(boolean z10) {
        if (m23540F() != z10) {
            this.f21285i.setVisibility(z10 ? 0 : 8);
            m23535v0();
            m23591x0();
            this.f21279a.m23454p0();
        }
    }

    /* JADX INFO: renamed from: b0 */
    void m23561b0(int i10) {
        m23562c0(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
        m23545K();
    }

    /* JADX INFO: renamed from: c0 */
    void m23562c0(Drawable drawable) {
        this.f21281c.setImageDrawable(drawable);
        m23536w0();
        AbstractC5272t.m23599a(this.f21279a, this.f21281c, this.f21282d, this.f21283e);
    }

    /* JADX INFO: renamed from: d0 */
    void m23563d0(View.OnClickListener onClickListener) {
        AbstractC5272t.m23606h(this.f21281c, onClickListener, this.f21284f);
    }

    /* JADX INFO: renamed from: e0 */
    void m23564e0(View.OnLongClickListener onLongClickListener) {
        this.f21284f = onLongClickListener;
        AbstractC5272t.m23607i(this.f21281c, onLongClickListener);
    }

    /* JADX INFO: renamed from: f0 */
    void m23565f0(ColorStateList colorStateList) {
        if (this.f21282d != colorStateList) {
            this.f21282d = colorStateList;
            AbstractC5272t.m23599a(this.f21279a, this.f21281c, colorStateList, this.f21283e);
        }
    }

    /* JADX INFO: renamed from: g0 */
    void m23566g0(PorterDuff.Mode mode) {
        if (this.f21283e != mode) {
            this.f21283e = mode;
            AbstractC5272t.m23599a(this.f21279a, this.f21281c, this.f21282d, mode);
        }
    }

    /* JADX INFO: renamed from: h */
    void m23567h() {
        this.f21285i.performClick();
        this.f21285i.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: i0 */
    void m23568i0(int i10) {
        m23569j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: j0 */
    void m23569j0(CharSequence charSequence) {
        this.f21285i.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: k */
    CheckableImageButton m23570k() {
        if (m23541G()) {
            return this.f21281c;
        }
        if (m23538A() && m23540F()) {
            return this.f21285i;
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    void m23571k0(int i10) {
        m23573l0(i10 != 0 ? AbstractC6628a.m29023b(getContext(), i10) : null);
    }

    /* JADX INFO: renamed from: l */
    CharSequence m23572l() {
        return this.f21285i.getContentDescription();
    }

    /* JADX INFO: renamed from: l0 */
    void m23573l0(Drawable drawable) {
        this.f21285i.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: m */
    AbstractC5271s m23574m() {
        return this.f21286n.m23596c(this.f21287o);
    }

    /* JADX INFO: renamed from: m0 */
    void m23575m0(boolean z10) {
        if (z10 && this.f21287o != 1) {
            m23554U(1);
        } else {
            if (z10) {
                return;
            }
            m23554U(0);
        }
    }

    /* JADX INFO: renamed from: n */
    Drawable m23576n() {
        return this.f21285i.getDrawable();
    }

    /* JADX INFO: renamed from: n0 */
    void m23577n0(ColorStateList colorStateList) {
        this.f21289q = colorStateList;
        AbstractC5272t.m23599a(this.f21279a, this.f21285i, colorStateList, this.f21290r);
    }

    /* JADX INFO: renamed from: o */
    int m23578o() {
        return this.f21291s;
    }

    /* JADX INFO: renamed from: o0 */
    void m23579o0(PorterDuff.Mode mode) {
        this.f21290r = mode;
        AbstractC5272t.m23599a(this.f21279a, this.f21285i, this.f21289q, mode);
    }

    /* JADX INFO: renamed from: p */
    int m23580p() {
        return this.f21287o;
    }

    /* JADX INFO: renamed from: p0 */
    void m23581p0(CharSequence charSequence) {
        this.f21294v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f21295w.setText(charSequence);
        m23537y0();
    }

    /* JADX INFO: renamed from: q */
    ImageView.ScaleType m23582q() {
        return this.f21292t;
    }

    /* JADX INFO: renamed from: q0 */
    void m23583q0(int i10) {
        AbstractC3576i.m14783l(this.f21295w, i10);
    }

    /* JADX INFO: renamed from: r */
    CheckableImageButton m23584r() {
        return this.f21285i;
    }

    /* JADX INFO: renamed from: r0 */
    void m23585r0(ColorStateList colorStateList) {
        this.f21295w.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: s */
    Drawable m23586s() {
        return this.f21281c.getDrawable();
    }

    /* JADX INFO: renamed from: u */
    CharSequence m23587u() {
        return this.f21285i.getContentDescription();
    }

    /* JADX INFO: renamed from: v */
    Drawable m23588v() {
        return this.f21285i.getDrawable();
    }

    /* JADX INFO: renamed from: w */
    CharSequence m23589w() {
        return this.f21294v;
    }

    /* JADX INFO: renamed from: x */
    ColorStateList m23590x() {
        return this.f21295w.getTextColors();
    }

    /* JADX INFO: renamed from: x0 */
    void m23591x0() {
        if (this.f21279a.f21189e == null) {
            return;
        }
        this.f21295w.setPaddingRelative(getContext().getResources().getDimensionPixelSize(AbstractC1787c.f5945E), this.f21279a.f21189e.getPaddingTop(), (m23540F() || m23541G()) ? 0 : this.f21279a.f21189e.getPaddingEnd(), this.f21279a.f21189e.getPaddingBottom());
    }

    /* JADX INFO: renamed from: y */
    int m23592y() {
        return getPaddingEnd() + this.f21295w.getPaddingEnd() + ((m23540F() || m23541G()) ? this.f21285i.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f21285i.getLayoutParams()).getMarginStart() : 0);
    }

    /* JADX INFO: renamed from: z */
    TextView m23593z() {
        return this.f21295w;
    }
}
