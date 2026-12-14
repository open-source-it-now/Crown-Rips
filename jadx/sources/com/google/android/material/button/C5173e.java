package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.internal.AbstractC5228n;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;
import p269W4.AbstractC2753a;
import p338c0.C4056l;
import p355d5.AbstractC6011c;
import p368e5.AbstractC6167a;
import p395g5.C6671h;
import p395g5.C6675l;
import p395g5.C6680q;
import p395g5.InterfaceC6678o;

/* JADX INFO: renamed from: com.google.android.material.button.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5173e {

    /* JADX INFO: renamed from: a */
    private final MaterialButton f20599a;

    /* JADX INFO: renamed from: b */
    private C6675l f20600b;

    /* JADX INFO: renamed from: c */
    private C6680q f20601c;

    /* JADX INFO: renamed from: d */
    private C4056l f20602d;

    /* JADX INFO: renamed from: e */
    private C6671h.d f20603e;

    /* JADX INFO: renamed from: f */
    private int f20604f;

    /* JADX INFO: renamed from: g */
    private int f20605g;

    /* JADX INFO: renamed from: h */
    private int f20606h;

    /* JADX INFO: renamed from: i */
    private int f20607i;

    /* JADX INFO: renamed from: j */
    private int f20608j;

    /* JADX INFO: renamed from: k */
    private int f20609k;

    /* JADX INFO: renamed from: l */
    private PorterDuff.Mode f20610l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f20611m;

    /* JADX INFO: renamed from: n */
    private ColorStateList f20612n;

    /* JADX INFO: renamed from: o */
    private ColorStateList f20613o;

    /* JADX INFO: renamed from: p */
    private Drawable f20614p;

    /* JADX INFO: renamed from: t */
    private boolean f20618t;

    /* JADX INFO: renamed from: v */
    private LayerDrawable f20620v;

    /* JADX INFO: renamed from: w */
    private int f20621w;

    /* JADX INFO: renamed from: q */
    private boolean f20615q = false;

    /* JADX INFO: renamed from: r */
    private boolean f20616r = false;

    /* JADX INFO: renamed from: s */
    private boolean f20617s = false;

    /* JADX INFO: renamed from: u */
    private boolean f20619u = true;

    C5173e(MaterialButton materialButton, C6675l c6675l) {
        this.f20599a = materialButton;
        this.f20600b = c6675l;
    }

    /* JADX INFO: renamed from: L */
    private void m22614L(int i10, int i11) {
        int paddingStart = this.f20599a.getPaddingStart();
        int paddingTop = this.f20599a.getPaddingTop();
        int paddingEnd = this.f20599a.getPaddingEnd();
        int paddingBottom = this.f20599a.getPaddingBottom();
        int i12 = this.f20606h;
        int i13 = this.f20607i;
        this.f20607i = i11;
        this.f20606h = i10;
        if (!this.f20616r) {
            m22615M();
        }
        this.f20599a.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    /* JADX INFO: renamed from: M */
    private void m22615M() {
        this.f20599a.setInternalBackground(m22619a());
        C6671h c6671hM22638g = m22638g();
        if (c6671hM22638g != null) {
            c6671hM22638g.m29249Z(this.f20621w);
            c6671hM22638g.setState(this.f20599a.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: N */
    private void m22616N() {
        C6671h c6671hM22638g = m22638g();
        if (c6671hM22638g != null) {
            C6680q c6680q = this.f20601c;
            if (c6680q != null) {
                c6671hM22638g.m29255f0(c6680q);
            } else {
                c6671hM22638g.setShapeAppearanceModel(this.f20600b);
            }
            C4056l c4056l = this.f20602d;
            if (c4056l != null) {
                c6671hM22638g.m29248Y(c4056l);
            }
        }
        C6671h c6671hM22621p = m22621p();
        if (c6671hM22621p != null) {
            C6680q c6680q2 = this.f20601c;
            if (c6680q2 != null) {
                c6671hM22621p.m29255f0(c6680q2);
            } else {
                c6671hM22621p.setShapeAppearanceModel(this.f20600b);
            }
            C4056l c4056l2 = this.f20602d;
            if (c4056l2 != null) {
                c6671hM22621p.m29248Y(c4056l2);
            }
        }
        InterfaceC6678o interfaceC6678oM22637f = m22637f();
        if (interfaceC6678oM22637f != null) {
            interfaceC6678oM22637f.setShapeAppearanceModel(this.f20600b);
            if (interfaceC6678oM22637f instanceof C6671h) {
                C6671h c6671h = (C6671h) interfaceC6678oM22637f;
                C6680q c6680q3 = this.f20601c;
                if (c6680q3 != null) {
                    c6671h.m29255f0(c6680q3);
                }
                C4056l c4056l3 = this.f20602d;
                if (c4056l3 != null) {
                    c6671h.m29248Y(c4056l3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private void m22617O() {
        C6671h c6671hM22638g = m22638g();
        C6671h c6671hM22621p = m22621p();
        if (c6671hM22638g != null) {
            c6671hM22638g.m29257h0(this.f20609k, this.f20612n);
            if (c6671hM22621p != null) {
                c6671hM22621p.m29256g0(this.f20609k, this.f20615q ? AbstractC2753a.m10686d(this.f20599a, AbstractC1785a.f5913e) : 0);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    private InsetDrawable m22618P(Drawable drawable) {
        return new InsetDrawable(drawable, this.f20604f, this.f20606h, this.f20605g, this.f20607i);
    }

    /* JADX INFO: renamed from: a */
    private Drawable m22619a() {
        C6671h c6671h = new C6671h(this.f20600b);
        C6680q c6680q = this.f20601c;
        if (c6680q != null) {
            c6671h.m29255f0(c6680q);
        }
        C4056l c4056l = this.f20602d;
        if (c4056l != null) {
            c6671h.m29248Y(c4056l);
        }
        C6671h.d dVar = this.f20603e;
        if (dVar != null) {
            c6671h.m29252c0(dVar);
        }
        c6671h.m29243P(this.f20599a.getContext());
        c6671h.setTintList(this.f20611m);
        PorterDuff.Mode mode = this.f20610l;
        if (mode != null) {
            c6671h.setTintMode(mode);
        }
        c6671h.m29257h0(this.f20609k, this.f20612n);
        C6671h c6671h2 = new C6671h(this.f20600b);
        C6680q c6680q2 = this.f20601c;
        if (c6680q2 != null) {
            c6671h2.m29255f0(c6680q2);
        }
        C4056l c4056l2 = this.f20602d;
        if (c4056l2 != null) {
            c6671h2.m29248Y(c4056l2);
        }
        c6671h2.setTint(0);
        c6671h2.m29256g0(this.f20609k, this.f20615q ? AbstractC2753a.m10686d(this.f20599a, AbstractC1785a.f5913e) : 0);
        C6671h c6671h3 = new C6671h(this.f20600b);
        this.f20614p = c6671h3;
        C6680q c6680q3 = this.f20601c;
        if (c6680q3 != null) {
            c6671h3.m29255f0(c6680q3);
        }
        C4056l c4056l3 = this.f20602d;
        if (c4056l3 != null) {
            ((C6671h) this.f20614p).m29248Y(c4056l3);
        }
        this.f20614p.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC6167a.m26449a(this.f20613o), m22618P(new LayerDrawable(new Drawable[]{c6671h2, c6671h})), this.f20614p);
        this.f20620v = rippleDrawable;
        return rippleDrawable;
    }

    /* JADX INFO: renamed from: h */
    private C6671h m22620h(boolean z10) {
        LayerDrawable layerDrawable = this.f20620v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C6671h) ((LayerDrawable) ((InsetDrawable) this.f20620v.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: p */
    private C6671h m22621p() {
        return m22620h(true);
    }

    /* JADX INFO: renamed from: A */
    public void m22622A(int i10) {
        m22614L(this.f20606h, i10);
    }

    /* JADX INFO: renamed from: B */
    public void m22623B(int i10) {
        m22614L(i10, this.f20607i);
    }

    /* JADX INFO: renamed from: C */
    void m22624C(ColorStateList colorStateList) {
        if (this.f20613o != colorStateList) {
            this.f20613o = colorStateList;
            if (this.f20599a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.f20599a.getBackground()).setColor(AbstractC6167a.m26449a(colorStateList));
            }
        }
    }

    /* JADX INFO: renamed from: D */
    void m22625D(C6675l c6675l) {
        this.f20600b = c6675l;
        this.f20601c = null;
        m22616N();
    }

    /* JADX INFO: renamed from: E */
    void m22626E(boolean z10) {
        this.f20615q = z10;
        m22617O();
    }

    /* JADX INFO: renamed from: F */
    void m22627F(C6680q c6680q) {
        this.f20601c = c6680q;
        m22616N();
    }

    /* JADX INFO: renamed from: G */
    void m22628G(ColorStateList colorStateList) {
        if (this.f20612n != colorStateList) {
            this.f20612n = colorStateList;
            m22617O();
        }
    }

    /* JADX INFO: renamed from: H */
    void m22629H(int i10) {
        if (this.f20609k != i10) {
            this.f20609k = i10;
            m22617O();
        }
    }

    /* JADX INFO: renamed from: I */
    void m22630I(ColorStateList colorStateList) {
        if (this.f20611m != colorStateList) {
            this.f20611m = colorStateList;
            if (m22638g() != null) {
                m22638g().setTintList(this.f20611m);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    void m22631J(PorterDuff.Mode mode) {
        if (this.f20610l != mode) {
            this.f20610l = mode;
            if (m22638g() == null || this.f20610l == null) {
                return;
            }
            m22638g().setTintMode(this.f20610l);
        }
    }

    /* JADX INFO: renamed from: K */
    void m22632K(boolean z10) {
        this.f20619u = z10;
    }

    /* JADX INFO: renamed from: b */
    int m22633b() {
        return this.f20608j;
    }

    /* JADX INFO: renamed from: c */
    C4056l m22634c() {
        return this.f20602d;
    }

    /* JADX INFO: renamed from: d */
    public int m22635d() {
        return this.f20607i;
    }

    /* JADX INFO: renamed from: e */
    public int m22636e() {
        return this.f20606h;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC6678o m22637f() {
        LayerDrawable layerDrawable = this.f20620v;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f20620v.getNumberOfLayers() > 2 ? (InterfaceC6678o) this.f20620v.getDrawable(2) : (InterfaceC6678o) this.f20620v.getDrawable(1);
    }

    /* JADX INFO: renamed from: g */
    C6671h m22638g() {
        return m22620h(false);
    }

    /* JADX INFO: renamed from: i */
    ColorStateList m22639i() {
        return this.f20613o;
    }

    /* JADX INFO: renamed from: j */
    C6675l m22640j() {
        return this.f20600b;
    }

    /* JADX INFO: renamed from: k */
    C6680q m22641k() {
        return this.f20601c;
    }

    /* JADX INFO: renamed from: l */
    ColorStateList m22642l() {
        return this.f20612n;
    }

    /* JADX INFO: renamed from: m */
    int m22643m() {
        return this.f20609k;
    }

    /* JADX INFO: renamed from: n */
    ColorStateList m22644n() {
        return this.f20611m;
    }

    /* JADX INFO: renamed from: o */
    PorterDuff.Mode m22645o() {
        return this.f20610l;
    }

    /* JADX INFO: renamed from: q */
    boolean m22646q() {
        return this.f20616r;
    }

    /* JADX INFO: renamed from: r */
    boolean m22647r() {
        return this.f20618t;
    }

    /* JADX INFO: renamed from: s */
    boolean m22648s() {
        return this.f20619u;
    }

    /* JADX INFO: renamed from: t */
    void m22649t(TypedArray typedArray) {
        this.f20604f = typedArray.getDimensionPixelOffset(AbstractC1794j.f6353m1, 0);
        this.f20605g = typedArray.getDimensionPixelOffset(AbstractC1794j.f6360n1, 0);
        this.f20606h = typedArray.getDimensionPixelOffset(AbstractC1794j.f6367o1, 0);
        this.f20607i = typedArray.getDimensionPixelOffset(AbstractC1794j.f6374p1, 0);
        if (typedArray.hasValue(AbstractC1794j.f6402t1)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(AbstractC1794j.f6402t1, -1);
            this.f20608j = dimensionPixelSize;
            m22625D(this.f20600b.m29301x(dimensionPixelSize));
            this.f20617s = true;
        }
        this.f20609k = typedArray.getDimensionPixelSize(AbstractC1794j.f6142F1, 0);
        this.f20610l = AbstractC5228n.m23278h(typedArray.getInt(AbstractC1794j.f6395s1, -1), PorterDuff.Mode.SRC_IN);
        this.f20611m = AbstractC6011c.m25551a(this.f20599a.getContext(), typedArray, AbstractC1794j.f6388r1);
        this.f20612n = AbstractC6011c.m25551a(this.f20599a.getContext(), typedArray, AbstractC1794j.f6135E1);
        this.f20613o = AbstractC6011c.m25551a(this.f20599a.getContext(), typedArray, AbstractC1794j.f6121C1);
        this.f20618t = typedArray.getBoolean(AbstractC1794j.f6381q1, false);
        this.f20621w = typedArray.getDimensionPixelSize(AbstractC1794j.f6409u1, 0);
        this.f20619u = typedArray.getBoolean(AbstractC1794j.f6149G1, true);
        int paddingStart = this.f20599a.getPaddingStart();
        int paddingTop = this.f20599a.getPaddingTop();
        int paddingEnd = this.f20599a.getPaddingEnd();
        int paddingBottom = this.f20599a.getPaddingBottom();
        if (typedArray.hasValue(AbstractC1794j.f6339k1)) {
            m22651v();
        } else {
            m22615M();
        }
        this.f20599a.setPaddingRelative(paddingStart + this.f20604f, paddingTop + this.f20606h, paddingEnd + this.f20605g, paddingBottom + this.f20607i);
    }

    /* JADX INFO: renamed from: u */
    void m22650u(int i10) {
        if (m22638g() != null) {
            m22638g().setTint(i10);
        }
    }

    /* JADX INFO: renamed from: v */
    void m22651v() {
        this.f20616r = true;
        this.f20599a.setSupportBackgroundTintList(this.f20611m);
        this.f20599a.setSupportBackgroundTintMode(this.f20610l);
    }

    /* JADX INFO: renamed from: w */
    void m22652w(boolean z10) {
        this.f20618t = z10;
    }

    /* JADX INFO: renamed from: x */
    void m22653x(int i10) {
        if (this.f20617s && this.f20608j == i10) {
            return;
        }
        this.f20608j = i10;
        this.f20617s = true;
        m22625D(this.f20600b.m29301x(i10));
    }

    /* JADX INFO: renamed from: y */
    void m22654y(C6671h.d dVar) {
        this.f20603e = dVar;
        C6671h c6671hM22638g = m22638g();
        if (c6671hM22638g != null) {
            c6671hM22638g.m29252c0(dVar);
        }
    }

    /* JADX INFO: renamed from: z */
    void m22655z(C4056l c4056l) {
        this.f20602d = c4056l;
        if (this.f20601c != null) {
            m22616N();
        }
    }
}
