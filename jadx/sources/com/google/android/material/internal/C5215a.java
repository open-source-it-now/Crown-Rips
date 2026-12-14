package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import p072G.AbstractC0760a;
import p132L.AbstractC1280d;
import p144M.AbstractC1455f;
import p185P4.AbstractC1910a;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6016h;
import p355d5.C6009a;
import p355d5.C6012d;

/* JADX INFO: renamed from: com.google.android.material.internal.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5215a {

    /* JADX INFO: renamed from: A */
    private Typeface f20962A;

    /* JADX INFO: renamed from: B */
    private Typeface f20963B;

    /* JADX INFO: renamed from: C */
    private Typeface f20964C;

    /* JADX INFO: renamed from: D */
    private Typeface f20965D;

    /* JADX INFO: renamed from: E */
    private C6009a f20966E;

    /* JADX INFO: renamed from: F */
    private C6009a f20967F;

    /* JADX INFO: renamed from: H */
    private CharSequence f20969H;

    /* JADX INFO: renamed from: I */
    private CharSequence f20970I;

    /* JADX INFO: renamed from: J */
    private boolean f20971J;

    /* JADX INFO: renamed from: L */
    private float f20973L;

    /* JADX INFO: renamed from: M */
    private float f20974M;

    /* JADX INFO: renamed from: N */
    private float f20975N;

    /* JADX INFO: renamed from: O */
    private float f20976O;

    /* JADX INFO: renamed from: P */
    private float f20977P;

    /* JADX INFO: renamed from: Q */
    private int f20978Q;

    /* JADX INFO: renamed from: R */
    private int f20979R;

    /* JADX INFO: renamed from: S */
    private int[] f20980S;

    /* JADX INFO: renamed from: T */
    private boolean f20981T;

    /* JADX INFO: renamed from: U */
    private final TextPaint f20982U;

    /* JADX INFO: renamed from: V */
    private final TextPaint f20983V;

    /* JADX INFO: renamed from: W */
    private TimeInterpolator f20984W;

    /* JADX INFO: renamed from: X */
    private TimeInterpolator f20985X;

    /* JADX INFO: renamed from: Y */
    private float f20986Y;

    /* JADX INFO: renamed from: Z */
    private float f20987Z;

    /* JADX INFO: renamed from: a */
    private final View f20988a;

    /* JADX INFO: renamed from: a0 */
    private float f20989a0;

    /* JADX INFO: renamed from: b */
    private float f20990b;

    /* JADX INFO: renamed from: b0 */
    private ColorStateList f20991b0;

    /* JADX INFO: renamed from: c */
    private boolean f20992c;

    /* JADX INFO: renamed from: c0 */
    private float f20993c0;

    /* JADX INFO: renamed from: d */
    private float f20994d;

    /* JADX INFO: renamed from: d0 */
    private float f20995d0;

    /* JADX INFO: renamed from: e */
    private float f20996e;

    /* JADX INFO: renamed from: e0 */
    private float f20997e0;

    /* JADX INFO: renamed from: f */
    private int f20998f;

    /* JADX INFO: renamed from: f0 */
    private ColorStateList f20999f0;

    /* JADX INFO: renamed from: g */
    private final Rect f21000g;

    /* JADX INFO: renamed from: g0 */
    private float f21001g0;

    /* JADX INFO: renamed from: h */
    private final Rect f21002h;

    /* JADX INFO: renamed from: h0 */
    private float f21003h0;

    /* JADX INFO: renamed from: i */
    private Rect f21004i;

    /* JADX INFO: renamed from: i0 */
    private float f21005i0;

    /* JADX INFO: renamed from: j */
    private final RectF f21006j;

    /* JADX INFO: renamed from: j0 */
    private StaticLayout f21007j0;

    /* JADX INFO: renamed from: k0 */
    private float f21009k0;

    /* JADX INFO: renamed from: l0 */
    private float f21011l0;

    /* JADX INFO: renamed from: m0 */
    private float f21013m0;

    /* JADX INFO: renamed from: n0 */
    private CharSequence f21015n0;

    /* JADX INFO: renamed from: o */
    private ColorStateList f21016o;

    /* JADX INFO: renamed from: p */
    private ColorStateList f21018p;

    /* JADX INFO: renamed from: q */
    private int f21020q;

    /* JADX INFO: renamed from: r */
    private float f21022r;

    /* JADX INFO: renamed from: s */
    private float f21024s;

    /* JADX INFO: renamed from: t */
    private float f21026t;

    /* JADX INFO: renamed from: t0 */
    private InterfaceC5222h f21027t0;

    /* JADX INFO: renamed from: u */
    private float f21028u;

    /* JADX INFO: renamed from: v */
    private float f21030v;

    /* JADX INFO: renamed from: w */
    private float f21032w;

    /* JADX INFO: renamed from: w0 */
    private boolean f21033w0;

    /* JADX INFO: renamed from: x */
    private Typeface f21034x;

    /* JADX INFO: renamed from: y */
    private Typeface f21035y;

    /* JADX INFO: renamed from: z */
    private Typeface f21036z;

    /* JADX INFO: renamed from: k */
    private int f21008k = 16;

    /* JADX INFO: renamed from: l */
    private int f21010l = 16;

    /* JADX INFO: renamed from: m */
    private float f21012m = 15.0f;

    /* JADX INFO: renamed from: n */
    private float f21014n = 15.0f;

    /* JADX INFO: renamed from: G */
    private TextUtils.TruncateAt f20968G = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: K */
    private boolean f20972K = true;

    /* JADX INFO: renamed from: o0 */
    private int f21017o0 = 1;

    /* JADX INFO: renamed from: p0 */
    private int f21019p0 = 1;

    /* JADX INFO: renamed from: q0 */
    private float f21021q0 = 0.0f;

    /* JADX INFO: renamed from: r0 */
    private float f21023r0 = 1.0f;

    /* JADX INFO: renamed from: s0 */
    private int f21025s0 = C5221g.f21046o;

    /* JADX INFO: renamed from: u0 */
    private int f21029u0 = -1;

    /* JADX INFO: renamed from: v0 */
    private int f21031v0 = -1;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C6009a.a {
        a() {
        }

        @Override // p355d5.C6009a.a
        /* JADX INFO: renamed from: a */
        public void mo23220a(Typeface typeface) {
            C5215a.this.m23194Y(typeface);
        }
    }

    public C5215a(View view) {
        this.f20988a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f20982U = textPaint;
        this.f20983V = new TextPaint(textPaint);
        this.f21002h = new Rect();
        this.f21000g = new Rect();
        this.f21006j = new RectF();
        this.f20996e = m23165e();
        m23184L(view.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: C */
    private Layout.Alignment m23149C() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f21008k, this.f20971J ? 1 : 0) & 7;
        if (absoluteGravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (absoluteGravity != 5) {
            return this.f20971J ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f20971J ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: D */
    private void m23150D(TextPaint textPaint) {
        textPaint.setTextSize(this.f21014n);
        textPaint.setTypeface(this.f21034x);
        textPaint.setLetterSpacing(this.f21001g0);
    }

    /* JADX INFO: renamed from: E */
    private void m23151E(TextPaint textPaint) {
        textPaint.setTextSize(this.f21012m);
        textPaint.setTypeface(this.f20962A);
        textPaint.setLetterSpacing(this.f21003h0);
    }

    /* JADX INFO: renamed from: F */
    private void m23152F(float f10) {
        if (this.f20992c) {
            this.f21006j.set(f10 < this.f20996e ? this.f21000g : this.f21002h);
            return;
        }
        this.f21006j.left = m23156K(this.f21000g.left, this.f21002h.left, f10, this.f20984W);
        this.f21006j.top = m23156K(this.f21022r, this.f21024s, f10, this.f20984W);
        this.f21006j.right = m23156K(this.f21000g.right, this.f21002h.right, f10, this.f20984W);
        this.f21006j.bottom = m23156K(this.f21000g.bottom, this.f21002h.bottom, f10, this.f20984W);
    }

    /* JADX INFO: renamed from: G */
    private static boolean m23153G(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: H */
    private boolean m23154H() {
        return this.f20988a.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: J */
    private boolean m23155J(CharSequence charSequence, boolean z10) {
        return (z10 ? AbstractC1280d.f4241d : AbstractC1280d.f4240c).isRtl(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: K */
    private static float m23156K(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return AbstractC1910a.m7384a(f10, f11, f12);
    }

    /* JADX INFO: renamed from: M */
    private float m23157M(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: P */
    private static boolean m23158P(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    /* JADX INFO: renamed from: V */
    private void m23159V(float f10) {
        this.f21011l0 = f10;
        this.f20988a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: Z */
    private boolean m23160Z(Typeface typeface) {
        C6009a c6009a = this.f20967F;
        if (c6009a != null) {
            c6009a.m25542c();
        }
        if (this.f21036z == typeface) {
            return false;
        }
        this.f21036z = typeface;
        Typeface typefaceM25580b = AbstractC6016h.m25580b(this.f20988a.getContext().getResources().getConfiguration(), typeface);
        this.f21035y = typefaceM25580b;
        if (typefaceM25580b == null) {
            typefaceM25580b = this.f21036z;
        }
        this.f21034x = typefaceM25580b;
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static int m23161a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    /* JADX INFO: renamed from: b */
    private void m23162b(boolean z10) {
        float fM23157M;
        m23170i(1.0f, z10);
        if (this.f20970I != null && this.f21007j0 != null) {
            this.f21015n0 = m23177r0() ? TextUtils.ellipsize(this.f20970I, this.f20982U, this.f21007j0.getWidth(), this.f20968G) : this.f20970I;
        }
        CharSequence charSequence = this.f21015n0;
        if (charSequence != null) {
            this.f21009k0 = m23157M(this.f20982U, charSequence);
        } else {
            this.f21009k0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f21010l, this.f20971J ? 1 : 0);
        Rect rect = this.f21004i;
        if (rect == null) {
            rect = this.f21002h;
        }
        int i10 = absoluteGravity & 112;
        if (i10 == 48) {
            this.f21024s = rect.top;
        } else if (i10 != 80) {
            this.f21024s = rect.centerY() - ((this.f20982U.descent() - this.f20982U.ascent()) / 2.0f);
        } else {
            this.f21024s = rect.bottom + this.f20982U.ascent();
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f21028u = rect.centerX() - (this.f21009k0 / 2.0f);
        } else if (i11 != 5) {
            this.f21028u = rect.left;
        } else {
            this.f21028u = rect.right - this.f21009k0;
        }
        if (this.f21009k0 <= this.f21002h.width()) {
            float f10 = this.f21028u;
            float fMax = f10 + Math.max(0.0f, this.f21002h.left - f10);
            this.f21028u = fMax;
            this.f21028u = fMax + Math.min(0.0f, this.f21002h.right - (this.f21009k0 + fMax));
        }
        if (m23205m() <= this.f21002h.height()) {
            float f11 = this.f21024s;
            float fMax2 = f11 + Math.max(0.0f, this.f21002h.top - f11);
            this.f21024s = fMax2;
            this.f21024s = fMax2 + Math.min(0.0f, this.f21002h.bottom - (m23213q() + fMax2));
        }
        m23170i(0.0f, z10);
        StaticLayout staticLayout = this.f21007j0;
        float height = staticLayout != null ? staticLayout.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f21007j0;
        if (staticLayout2 == null || this.f21017o0 <= 1) {
            CharSequence charSequence2 = this.f20970I;
            fM23157M = charSequence2 != null ? m23157M(this.f20982U, charSequence2) : 0.0f;
        } else {
            fM23157M = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f21007j0;
        this.f21020q = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f21008k, this.f20971J ? 1 : 0);
        int i12 = absoluteGravity2 & 112;
        if (i12 == 48) {
            this.f21022r = this.f21000g.top;
        } else if (i12 != 80) {
            this.f21022r = this.f21000g.centerY() - (height / 2.0f);
        } else {
            this.f21022r = (this.f21000g.bottom - height) + (this.f21033w0 ? this.f20982U.descent() : 0.0f);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.f21026t = this.f21000g.centerX() - (fM23157M / 2.0f);
        } else if (i13 != 5) {
            this.f21026t = this.f21000g.left;
        } else {
            this.f21026t = this.f21000g.right - fM23157M;
        }
        m23173k0(this.f20990b);
    }

    /* JADX INFO: renamed from: c */
    private void m23163c() {
        m23168g(this.f20990b);
    }

    /* JADX INFO: renamed from: d */
    private float m23164d(float f10) {
        float f11 = this.f20996e;
        return f10 <= f11 ? AbstractC1910a.m7385b(1.0f, 0.0f, this.f20994d, f11, f10) : AbstractC1910a.m7385b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    /* JADX INFO: renamed from: e */
    private float m23165e() {
        float f10 = this.f20994d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    /* JADX INFO: renamed from: f */
    private boolean m23166f(CharSequence charSequence) {
        boolean zM23154H = m23154H();
        return this.f20972K ? m23155J(charSequence, zM23154H) : zM23154H;
    }

    /* JADX INFO: renamed from: f0 */
    private void m23167f0(float f10) {
        this.f21013m0 = f10;
        this.f20988a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: g */
    private void m23168g(float f10) {
        float f11;
        m23152F(f10);
        if (!this.f20992c) {
            this.f21030v = m23156K(this.f21026t, this.f21028u, f10, this.f20984W);
            this.f21032w = m23156K(this.f21022r, this.f21024s, f10, this.f20984W);
            m23173k0(f10);
            f11 = f10;
        } else if (f10 < this.f20996e) {
            this.f21030v = this.f21026t;
            this.f21032w = this.f21022r;
            m23173k0(0.0f);
            f11 = 0.0f;
        } else {
            this.f21030v = this.f21028u;
            this.f21032w = this.f21024s - Math.max(0, this.f20998f);
            m23173k0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AbstractC1910a.f6818b;
        m23159V(1.0f - m23156K(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        m23167f0(m23156K(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f21018p != this.f21016o) {
            this.f20982U.setColor(m23161a(m23180v(), m23215t(), f11));
        } else {
            this.f20982U.setColor(m23215t());
        }
        float f12 = this.f21001g0;
        float f13 = this.f21003h0;
        if (f12 != f13) {
            this.f20982U.setLetterSpacing(m23156K(f13, f12, f10, timeInterpolator));
        } else {
            this.f20982U.setLetterSpacing(f12);
        }
        this.f20975N = m23156K(this.f20993c0, this.f20986Y, f10, null);
        this.f20976O = m23156K(this.f20995d0, this.f20987Z, f10, null);
        this.f20977P = m23156K(this.f20997e0, this.f20989a0, f10, null);
        int iM23161a = m23161a(m23179u(this.f20999f0), m23179u(this.f20991b0), f10);
        this.f20978Q = iM23161a;
        this.f20982U.setShadowLayer(this.f20975N, this.f20976O, this.f20977P, iM23161a);
        if (this.f20992c) {
            this.f20982U.setAlpha((int) (m23164d(f10) * this.f20982U.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f20982U;
                textPaint.setShadowLayer(this.f20975N, this.f20976O, this.f20977P, AbstractC2753a.m10683a(this.f20978Q, textPaint.getAlpha()));
            }
        }
        this.f20988a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: h */
    private void m23169h(float f10) {
        m23170i(f10, false);
    }

    /* JADX INFO: renamed from: i */
    private void m23170i(float f10, boolean z10) {
        Typeface typeface;
        float f11;
        float f12;
        if (this.f20969H == null) {
            return;
        }
        float fWidth = this.f21002h.width();
        float fWidth2 = this.f21000g.width();
        if (m23153G(f10, 1.0f)) {
            f11 = m23177r0() ? this.f21014n : this.f21012m;
            f12 = m23177r0() ? this.f21001g0 : this.f21003h0;
            this.f20973L = m23177r0() ? 1.0f : m23156K(this.f21012m, this.f21014n, f10, this.f20985X) / this.f21012m;
            if (!m23177r0()) {
                fWidth = fWidth2;
            }
            typeface = this.f21034x;
            fWidth2 = fWidth;
        } else {
            float f13 = this.f21012m;
            float f14 = this.f21003h0;
            typeface = this.f20962A;
            if (m23153G(f10, 0.0f)) {
                this.f20973L = 1.0f;
            } else {
                this.f20973L = m23156K(this.f21012m, this.f21014n, f10, this.f20985X) / this.f21012m;
            }
            float f15 = this.f21014n / this.f21012m;
            float f16 = fWidth2 * f15;
            if (!z10 && !this.f20992c && f16 > fWidth && m23177r0()) {
                fWidth2 = Math.min(fWidth / f15, fWidth2);
            }
            f11 = f13;
            f12 = f14;
        }
        int i10 = f10 < 0.5f ? this.f21017o0 : this.f21019p0;
        boolean z11 = false;
        if (fWidth2 > 0.0f) {
            boolean z12 = this.f20974M != f11;
            boolean z13 = this.f21005i0 != f12;
            boolean z14 = this.f20965D != typeface;
            StaticLayout staticLayout = this.f21007j0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || (this.f20979R != i10) || this.f20981T;
            this.f20974M = f11;
            this.f21005i0 = f12;
            this.f20965D = typeface;
            this.f20981T = false;
            this.f20979R = i10;
            this.f20982U.setLinearText(this.f20973L != 1.0f);
            z11 = z15;
        }
        if (this.f20970I == null || z11) {
            this.f20982U.setTextSize(this.f20974M);
            this.f20982U.setTypeface(this.f20965D);
            this.f20982U.setLetterSpacing(this.f21005i0);
            this.f20971J = m23166f(this.f20969H);
            StaticLayout staticLayoutM23172j = m23172j(m23175q0() ? i10 : 1, this.f20982U, this.f20969H, fWidth2 * (m23177r0() ? 1.0f : this.f20973L), this.f20971J);
            this.f21007j0 = staticLayoutM23172j;
            this.f20970I = staticLayoutM23172j.getText();
        }
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m23171i0(Typeface typeface) {
        C6009a c6009a = this.f20966E;
        if (c6009a != null) {
            c6009a.m25542c();
        }
        if (this.f20964C == typeface) {
            return false;
        }
        this.f20964C = typeface;
        Typeface typefaceM25580b = AbstractC6016h.m25580b(this.f20988a.getContext().getResources().getConfiguration(), typeface);
        this.f20963B = typefaceM25580b;
        if (typefaceM25580b == null) {
            typefaceM25580b = this.f20964C;
        }
        this.f20962A = typefaceM25580b;
        return true;
    }

    /* JADX INFO: renamed from: j */
    private StaticLayout m23172j(int i10, TextPaint textPaint, CharSequence charSequence, float f10, boolean z10) {
        return (StaticLayout) AbstractC1455f.m5377g(C5221g.m23232b(charSequence, textPaint, (int) f10).m23235d(this.f20968G).m23238g(z10).m23234c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : m23149C()).m23237f(false).m23240i(i10).m23239h(this.f21021q0, this.f21023r0).m23236e(this.f21025s0).m23241j(this.f21027t0).m23233a());
    }

    /* JADX INFO: renamed from: k0 */
    private void m23173k0(float f10) {
        m23169h(f10);
        this.f20988a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: l */
    private void m23174l(Canvas canvas, float f10, float f11) {
        int alpha = this.f20982U.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f20992c) {
            this.f20982U.setAlpha((int) (this.f21013m0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f20982U;
                textPaint.setShadowLayer(this.f20975N, this.f20976O, this.f20977P, AbstractC2753a.m10683a(this.f20978Q, textPaint.getAlpha()));
            }
            this.f21007j0.draw(canvas);
        }
        if (!this.f20992c) {
            this.f20982U.setAlpha((int) (this.f21011l0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f20982U;
            textPaint2.setShadowLayer(this.f20975N, this.f20976O, this.f20977P, AbstractC2753a.m10683a(this.f20978Q, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f21007j0.getLineBaseline(0);
        CharSequence charSequence = this.f21015n0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.f20982U);
        if (i10 >= 31) {
            this.f20982U.setShadowLayer(this.f20975N, this.f20976O, this.f20977P, this.f20978Q);
        }
        if (this.f20992c) {
            return;
        }
        String strTrim = this.f21015n0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f20982U.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f21007j0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.f20982U);
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m23175q0() {
        if (this.f21017o0 > 1 || this.f21019p0 > 1) {
            return !this.f20971J || this.f20992c;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    private float m23176r(int i10, int i11) {
        float f10;
        float f11;
        int i12;
        if (i11 == 17 || (i11 & 7) == 1) {
            f10 = i10 / 2.0f;
            f11 = this.f21009k0 / 2.0f;
        } else if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            if (this.f20971J) {
                i12 = this.f21002h.left;
                return i12;
            }
            f10 = this.f21002h.right;
            f11 = this.f21009k0;
        } else {
            if (!this.f20971J) {
                i12 = this.f21002h.left;
                return i12;
            }
            f10 = this.f21002h.right;
            f11 = this.f21009k0;
        }
        return f10 - f11;
    }

    /* JADX INFO: renamed from: r0 */
    private boolean m23177r0() {
        return this.f21019p0 == 1;
    }

    /* JADX INFO: renamed from: s */
    private float m23178s(RectF rectF, int i10, int i11) {
        float f10;
        float f11;
        int i12;
        if (i11 == 17 || (i11 & 7) == 1) {
            f10 = i10 / 2.0f;
            f11 = this.f21009k0 / 2.0f;
        } else if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            if (!this.f20971J) {
                i12 = this.f21002h.right;
                return i12;
            }
            f10 = rectF.left;
            f11 = this.f21009k0;
        } else {
            if (this.f20971J) {
                i12 = this.f21002h.right;
                return i12;
            }
            f10 = rectF.left;
            f11 = this.f21009k0;
        }
        return f10 + f11;
    }

    /* JADX INFO: renamed from: u */
    private int m23179u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f20980S;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: v */
    private int m23180v() {
        return m23179u(this.f21016o);
    }

    /* JADX INFO: renamed from: A */
    public float m23181A() {
        m23151E(this.f20983V);
        return -this.f20983V.ascent();
    }

    /* JADX INFO: renamed from: B */
    public float m23182B() {
        return this.f20990b;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m23183I() {
        ColorStateList colorStateList = this.f21018p;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f21016o;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* JADX INFO: renamed from: L */
    public void m23184L(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f21036z;
            if (typeface != null) {
                this.f21035y = AbstractC6016h.m25580b(configuration, typeface);
            }
            Typeface typeface2 = this.f20964C;
            if (typeface2 != null) {
                this.f20963B = AbstractC6016h.m25580b(configuration, typeface2);
            }
            Typeface typeface3 = this.f21035y;
            if (typeface3 == null) {
                typeface3 = this.f21036z;
            }
            this.f21034x = typeface3;
            Typeface typeface4 = this.f20963B;
            if (typeface4 == null) {
                typeface4 = this.f20964C;
            }
            this.f20962A = typeface4;
            m23186O(true);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m23185N() {
        m23186O(false);
    }

    /* JADX INFO: renamed from: O */
    public void m23186O(boolean z10) {
        if ((this.f20988a.getHeight() <= 0 || this.f20988a.getWidth() <= 0) && !z10) {
            return;
        }
        m23162b(z10);
        m23163c();
    }

    /* JADX INFO: renamed from: Q */
    public void m23187Q(ColorStateList colorStateList) {
        if (this.f21018p == colorStateList && this.f21016o == colorStateList) {
            return;
        }
        this.f21018p = colorStateList;
        this.f21016o = colorStateList;
        m23185N();
    }

    /* JADX INFO: renamed from: R */
    public void m23188R(int i10, int i11, int i12, int i13) {
        if (m23158P(this.f21002h, i10, i11, i12, i13)) {
            return;
        }
        this.f21002h.set(i10, i11, i12, i13);
        this.f20981T = true;
    }

    /* JADX INFO: renamed from: S */
    public void m23189S(Rect rect) {
        m23188R(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: T */
    public void m23190T(int i10) {
        if (i10 != this.f21019p0) {
            this.f21019p0 = i10;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m23191U(int i10) {
        C6012d c6012d = new C6012d(this.f20988a.getContext(), i10);
        if (c6012d.m25570j() != null) {
            this.f21018p = c6012d.m25570j();
        }
        if (c6012d.m25571k() != 0.0f) {
            this.f21014n = c6012d.m25571k();
        }
        ColorStateList colorStateList = c6012d.f22861c;
        if (colorStateList != null) {
            this.f20991b0 = colorStateList;
        }
        this.f20987Z = c6012d.f22867i;
        this.f20989a0 = c6012d.f22868j;
        this.f20986Y = c6012d.f22869k;
        this.f21001g0 = c6012d.f22871m;
        C6009a c6009a = this.f20967F;
        if (c6009a != null) {
            c6009a.m25542c();
        }
        this.f20967F = new C6009a(new a(), c6012d.m25566e());
        c6012d.m25569h(this.f20988a.getContext(), this.f20967F);
        m23185N();
    }

    /* JADX INFO: renamed from: W */
    public void m23192W(ColorStateList colorStateList) {
        if (this.f21018p != colorStateList) {
            this.f21018p = colorStateList;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m23193X(int i10) {
        if (this.f21010l != i10) {
            this.f21010l = i10;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m23194Y(Typeface typeface) {
        if (m23160Z(typeface)) {
            m23185N();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m23195a0(int i10, int i11, int i12, int i13) {
        m23196b0(i10, i11, i12, i13, true);
    }

    /* JADX INFO: renamed from: b0 */
    public void m23196b0(int i10, int i11, int i12, int i13, boolean z10) {
        if (m23158P(this.f21000g, i10, i11, i12, i13) && z10 == this.f21033w0) {
            return;
        }
        this.f21000g.set(i10, i11, i12, i13);
        this.f20981T = true;
        this.f21033w0 = z10;
    }

    /* JADX INFO: renamed from: c0 */
    public void m23197c0(Rect rect) {
        m23195a0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: d0 */
    public void m23198d0(float f10) {
        if (this.f21003h0 != f10) {
            this.f21003h0 = f10;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m23199e0(int i10) {
        if (i10 != this.f21017o0) {
            this.f21017o0 = i10;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m23200g0(int i10) {
        if (this.f21008k != i10) {
            this.f21008k = i10;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m23201h0(float f10) {
        if (this.f21012m != f10) {
            this.f21012m = f10;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m23202j0(float f10) {
        float fM2997a = AbstractC0760a.m2997a(f10, 0.0f, 1.0f);
        if (fM2997a != this.f20990b) {
            this.f20990b = fM2997a;
            m23163c();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m23203k(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f20970I == null || this.f21006j.width() <= 0.0f || this.f21006j.height() <= 0.0f) {
            return;
        }
        this.f20982U.setTextSize(this.f20974M);
        float f10 = this.f21030v;
        float f11 = this.f21032w;
        float f12 = this.f20973L;
        if (f12 != 1.0f && !this.f20992c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (m23175q0() && m23177r0() && (!this.f20992c || this.f20990b > this.f20996e)) {
            m23174l(canvas, this.f21030v - this.f21007j0.getLineStart(0), f11);
        } else {
            canvas.translate(f10, f11);
            this.f21007j0.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: l0 */
    public void m23204l0(TimeInterpolator timeInterpolator) {
        this.f20984W = timeInterpolator;
        m23185N();
    }

    /* JADX INFO: renamed from: m */
    public float m23205m() {
        m23150D(this.f20983V);
        return (-this.f20983V.ascent()) + this.f20983V.descent();
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m23206m0(int[] iArr) {
        this.f20980S = iArr;
        if (!m23183I()) {
            return false;
        }
        m23185N();
        return true;
    }

    /* JADX INFO: renamed from: n */
    public float m23207n() {
        m23150D(this.f20983V);
        return -this.f20983V.ascent();
    }

    /* JADX INFO: renamed from: n0 */
    public void m23208n0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f20969H, charSequence)) {
            this.f20969H = charSequence;
            this.f20970I = null;
            m23185N();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m23209o(RectF rectF, int i10, int i11) {
        this.f20971J = m23166f(this.f20969H);
        rectF.left = Math.max(m23176r(i10, i11), this.f21002h.left);
        rectF.top = this.f21002h.top;
        rectF.right = Math.min(m23178s(rectF, i10, i11), this.f21002h.right);
        rectF.bottom = this.f21002h.top + m23213q();
        if (this.f21007j0 == null || m23177r0()) {
            return;
        }
        StaticLayout staticLayout = this.f21007j0;
        float lineWidth = staticLayout.getLineWidth(staticLayout.getLineCount() - 1) * (this.f21014n / this.f21012m);
        if (this.f20971J) {
            rectF.left = rectF.right - lineWidth;
        } else {
            rectF.right = rectF.left + lineWidth;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m23210o0(TimeInterpolator timeInterpolator) {
        this.f20985X = timeInterpolator;
        m23185N();
    }

    /* JADX INFO: renamed from: p */
    public ColorStateList m23211p() {
        return this.f21018p;
    }

    /* JADX INFO: renamed from: p0 */
    public void m23212p0(Typeface typeface) {
        boolean zM23160Z = m23160Z(typeface);
        boolean zM23171i0 = m23171i0(typeface);
        if (zM23160Z || zM23171i0) {
            m23185N();
        }
    }

    /* JADX INFO: renamed from: q */
    public float m23213q() {
        int i10 = this.f21029u0;
        return i10 != -1 ? i10 : m23207n();
    }

    /* JADX INFO: renamed from: s0 */
    public void m23214s0(int i10) {
        m23150D(this.f20983V);
        float f10 = i10;
        this.f21029u0 = m23172j(this.f21019p0, this.f20983V, this.f20969H, f10 * (this.f21014n / this.f21012m), this.f20971J).getHeight();
        m23151E(this.f20983V);
        this.f21031v0 = m23172j(this.f21017o0, this.f20983V, this.f20969H, f10, this.f20971J).getHeight();
    }

    /* JADX INFO: renamed from: t */
    public int m23215t() {
        return m23179u(this.f21018p);
    }

    /* JADX INFO: renamed from: w */
    public int m23216w() {
        return this.f21020q;
    }

    /* JADX INFO: renamed from: x */
    public int m23217x() {
        return this.f21017o0;
    }

    /* JADX INFO: renamed from: y */
    public float m23218y() {
        m23151E(this.f20983V);
        return (-this.f20983V.ascent()) + this.f20983V.descent();
    }

    /* JADX INFO: renamed from: z */
    public float m23219z() {
        int i10 = this.f21031v0;
        return i10 != -1 ? i10 : m23181A();
    }
}
