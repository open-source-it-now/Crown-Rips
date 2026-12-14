package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.api.Api;
import com.google.android.material.drawable.AbstractC5211a;
import com.google.android.material.internal.AbstractC5225k;
import com.google.android.material.internal.AbstractC5228n;
import com.google.android.material.internal.C5223i;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p024C.AbstractC0225d;
import p036D.AbstractC0428a;
import p132L.C1277a;
import p173O4.AbstractC1794j;
import p185P4.C1912c;
import p221S4.AbstractC2304a;
import p269W4.AbstractC2753a;
import p355d5.AbstractC6011c;
import p355d5.C6012d;
import p368e5.AbstractC6167a;
import p389g.AbstractC6628a;
import p395g5.C6671h;

/* JADX INFO: renamed from: com.google.android.material.chip.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5188a extends C6671h implements Drawable.Callback, C5223i.b {

    /* JADX INFO: renamed from: Z0 */
    private static final int[] f20721Z0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: a1 */
    private static final ShapeDrawable f20722a1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0 */
    private final RectF f20723A0;

    /* JADX INFO: renamed from: B0 */
    private final PointF f20724B0;

    /* JADX INFO: renamed from: C0 */
    private final Path f20725C0;

    /* JADX INFO: renamed from: D0 */
    private final C5223i f20726D0;

    /* JADX INFO: renamed from: E0 */
    private int f20727E0;

    /* JADX INFO: renamed from: F0 */
    private int f20728F0;

    /* JADX INFO: renamed from: G0 */
    private int f20729G0;

    /* JADX INFO: renamed from: H0 */
    private int f20730H0;

    /* JADX INFO: renamed from: I0 */
    private int f20731I0;

    /* JADX INFO: renamed from: J0 */
    private int f20732J0;

    /* JADX INFO: renamed from: K0 */
    private boolean f20733K0;

    /* JADX INFO: renamed from: L0 */
    private int f20734L0;

    /* JADX INFO: renamed from: M0 */
    private int f20735M0;

    /* JADX INFO: renamed from: N0 */
    private ColorFilter f20736N0;

    /* JADX INFO: renamed from: O0 */
    private PorterDuffColorFilter f20737O0;

    /* JADX INFO: renamed from: P */
    private ColorStateList f20738P;

    /* JADX INFO: renamed from: P0 */
    private ColorStateList f20739P0;

    /* JADX INFO: renamed from: Q */
    private ColorStateList f20740Q;

    /* JADX INFO: renamed from: Q0 */
    private PorterDuff.Mode f20741Q0;

    /* JADX INFO: renamed from: R */
    private float f20742R;

    /* JADX INFO: renamed from: R0 */
    private int[] f20743R0;

    /* JADX INFO: renamed from: S */
    private float f20744S;

    /* JADX INFO: renamed from: S0 */
    private boolean f20745S0;

    /* JADX INFO: renamed from: T */
    private ColorStateList f20746T;

    /* JADX INFO: renamed from: T0 */
    private ColorStateList f20747T0;

    /* JADX INFO: renamed from: U */
    private float f20748U;

    /* JADX INFO: renamed from: U0 */
    private WeakReference f20749U0;

    /* JADX INFO: renamed from: V */
    private ColorStateList f20750V;

    /* JADX INFO: renamed from: V0 */
    private TextUtils.TruncateAt f20751V0;

    /* JADX INFO: renamed from: W */
    private CharSequence f20752W;

    /* JADX INFO: renamed from: W0 */
    private boolean f20753W0;

    /* JADX INFO: renamed from: X */
    private boolean f20754X;

    /* JADX INFO: renamed from: X0 */
    private int f20755X0;

    /* JADX INFO: renamed from: Y */
    private Drawable f20756Y;

    /* JADX INFO: renamed from: Y0 */
    private boolean f20757Y0;

    /* JADX INFO: renamed from: Z */
    private ColorStateList f20758Z;

    /* JADX INFO: renamed from: a0 */
    private float f20759a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f20760b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f20761c0;

    /* JADX INFO: renamed from: d0 */
    private Drawable f20762d0;

    /* JADX INFO: renamed from: e0 */
    private Drawable f20763e0;

    /* JADX INFO: renamed from: f0 */
    private ColorStateList f20764f0;

    /* JADX INFO: renamed from: g0 */
    private float f20765g0;

    /* JADX INFO: renamed from: h0 */
    private CharSequence f20766h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f20767i0;

    /* JADX INFO: renamed from: j0 */
    private boolean f20768j0;

    /* JADX INFO: renamed from: k0 */
    private Drawable f20769k0;

    /* JADX INFO: renamed from: l0 */
    private ColorStateList f20770l0;

    /* JADX INFO: renamed from: m0 */
    private C1912c f20771m0;

    /* JADX INFO: renamed from: n0 */
    private C1912c f20772n0;

    /* JADX INFO: renamed from: o0 */
    private float f20773o0;

    /* JADX INFO: renamed from: p0 */
    private float f20774p0;

    /* JADX INFO: renamed from: q0 */
    private float f20775q0;

    /* JADX INFO: renamed from: r0 */
    private float f20776r0;

    /* JADX INFO: renamed from: s0 */
    private float f20777s0;

    /* JADX INFO: renamed from: t0 */
    private float f20778t0;

    /* JADX INFO: renamed from: u0 */
    private float f20779u0;

    /* JADX INFO: renamed from: v0 */
    private float f20780v0;

    /* JADX INFO: renamed from: w0 */
    private final Context f20781w0;

    /* JADX INFO: renamed from: x0 */
    private final Paint f20782x0;

    /* JADX INFO: renamed from: y0 */
    private final Paint f20783y0;

    /* JADX INFO: renamed from: z0 */
    private final Paint.FontMetrics f20784z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo22830a();
    }

    private C5188a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f20744S = -1.0f;
        this.f20782x0 = new Paint(1);
        this.f20784z0 = new Paint.FontMetrics();
        this.f20723A0 = new RectF();
        this.f20724B0 = new PointF();
        this.f20725C0 = new Path();
        this.f20735M0 = JfifUtil.MARKER_FIRST_BYTE;
        this.f20741Q0 = PorterDuff.Mode.SRC_IN;
        this.f20749U0 = new WeakReference(null);
        m29243P(context);
        this.f20781w0 = context;
        C5223i c5223i = new C5223i(this);
        this.f20726D0 = c5223i;
        this.f20752W = "";
        c5223i.m23249f().density = context.getResources().getDisplayMetrics().density;
        this.f20783y0 = null;
        int[] iArr = f20721Z0;
        setState(iArr);
        m22966s2(iArr);
        this.f20753W0 = true;
        f20722a1.setTint(-1);
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m22838A0() {
        return this.f20768j0 && this.f20769k0 != null && this.f20767i0;
    }

    /* JADX INFO: renamed from: A1 */
    private void m22839A1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayM23263i = AbstractC5225k.m23263i(this.f20781w0, attributeSet, AbstractC1794j.f6159I, i10, i11, new int[0]);
        this.f20757Y0 = typedArrayM23263i.hasValue(AbstractC1794j.f6401t0);
        m22859i2(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6310g0));
        m22896M1(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6225T));
        m22933a2(typedArrayM23263i.getDimension(AbstractC1794j.f6275b0, 0.0f));
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6231U)) {
            m22902O1(typedArrayM23263i.getDimension(AbstractC1794j.f6231U, 0.0f));
        }
        m22941e2(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6296e0));
        m22943g2(typedArrayM23263i.getDimension(AbstractC1794j.f6303f0, 0.0f));
        m22881F2(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6394s0));
        m22891K2(typedArrayM23263i.getText(AbstractC1794j.f6189N));
        C6012d c6012dM25556f = AbstractC6011c.m25556f(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6165J);
        c6012dM25556f.m25573o(typedArrayM23263i.getDimension(AbstractC1794j.f6171K, c6012dM25556f.m25571k()));
        m22894L2(c6012dM25556f);
        int i12 = typedArrayM23263i.getInt(AbstractC1794j.f6177L, 0);
        if (i12 == 1) {
            m22975x2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            m22975x2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            m22975x2(TextUtils.TruncateAt.END);
        }
        m22930Z1(typedArrayM23263i.getBoolean(AbstractC1794j.f6268a0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m22930Z1(typedArrayM23263i.getBoolean(AbstractC1794j.f6249X, false));
        }
        m22914S1(AbstractC6011c.m25554d(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6243W));
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6261Z)) {
            m22924W1(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6261Z));
        }
        m22920U1(typedArrayM23263i.getDimension(AbstractC1794j.f6255Y, -1.0f));
        m22971v2(typedArrayM23263i.getBoolean(AbstractC1794j.f6359n0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m22971v2(typedArrayM23263i.getBoolean(AbstractC1794j.f6324i0, false));
        }
        m22948j2(AbstractC6011c.m25554d(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6317h0));
        m22967t2(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6352m0));
        m22958o2(typedArrayM23263i.getDimension(AbstractC1794j.f6338k0, 0.0f));
        m22878E1(typedArrayM23263i.getBoolean(AbstractC1794j.f6195O, false));
        m22893L1(typedArrayM23263i.getBoolean(AbstractC1794j.f6219S, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m22893L1(typedArrayM23263i.getBoolean(AbstractC1794j.f6207Q, false));
        }
        m22882G1(AbstractC6011c.m25554d(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6201P));
        if (typedArrayM23263i.hasValue(AbstractC1794j.f6213R)) {
            m22886I1(AbstractC6011c.m25551a(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6213R));
        }
        m22887I2(C1912c.m7389b(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6408u0));
        m22976y2(C1912c.m7389b(this.f20781w0, typedArrayM23263i, AbstractC1794j.f6373p0));
        m22937c2(typedArrayM23263i.getDimension(AbstractC1794j.f6289d0, 0.0f));
        m22875C2(typedArrayM23263i.getDimension(AbstractC1794j.f6387r0, 0.0f));
        m22872A2(typedArrayM23263i.getDimension(AbstractC1794j.f6380q0, 0.0f));
        m22909Q2(typedArrayM23263i.getDimension(AbstractC1794j.f6422w0, 0.0f));
        m22900N2(typedArrayM23263i.getDimension(AbstractC1794j.f6415v0, 0.0f));
        m22962q2(typedArrayM23263i.getDimension(AbstractC1794j.f6345l0, 0.0f));
        m22952l2(typedArrayM23263i.getDimension(AbstractC1794j.f6331j0, 0.0f));
        m22908Q1(typedArrayM23263i.getDimension(AbstractC1794j.f6237V, 0.0f));
        m22879E2(typedArrayM23263i.getDimensionPixelSize(AbstractC1794j.f6183M, Api.BaseClientBuilder.API_PRIORITY_OTHER));
        typedArrayM23263i.recycle();
    }

    /* JADX INFO: renamed from: B0 */
    public static C5188a m22840B0(Context context, AttributeSet attributeSet, int i10, int i11) {
        C5188a c5188a = new C5188a(context, attributeSet, i10, i11);
        c5188a.m22839A1(attributeSet, i10, i11);
        return c5188a;
    }

    /* JADX INFO: renamed from: C0 */
    private void m22841C0(Canvas canvas, Rect rect) {
        if (m22851U2()) {
            m22861r0(rect, this.f20723A0);
            RectF rectF = this.f20723A0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f20769k0.setBounds(0, 0, (int) this.f20723A0.width(), (int) this.f20723A0.height());
            this.f20769k0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: C1 */
    private boolean m22842C1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f20738P;
        int iM29261q = m29261q(colorStateList != null ? colorStateList.getColorForState(iArr, this.f20727E0) : 0);
        boolean state = true;
        if (this.f20727E0 != iM29261q) {
            this.f20727E0 = iM29261q;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f20740Q;
        int iM29261q2 = m29261q(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f20728F0) : 0);
        if (this.f20728F0 != iM29261q2) {
            this.f20728F0 = iM29261q2;
            zOnStateChange = true;
        }
        int iM10691i = AbstractC2753a.m10691i(iM29261q, iM29261q2);
        if ((this.f20729G0 != iM10691i) | (m29233B() == null)) {
            this.f20729G0 = iM10691i;
            m29250a0(ColorStateList.valueOf(iM10691i));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f20746T;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f20730H0) : 0;
        if (this.f20730H0 != colorForState) {
            this.f20730H0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f20747T0 == null || !AbstractC6167a.m26450b(iArr)) ? 0 : this.f20747T0.getColorForState(iArr, this.f20731I0);
        if (this.f20731I0 != colorForState2) {
            this.f20731I0 = colorForState2;
            if (this.f20745S0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f20726D0.m23248e() == null || this.f20726D0.m23248e().m25570j() == null) ? 0 : this.f20726D0.m23248e().m25570j().getColorForState(iArr, this.f20732J0);
        if (this.f20732J0 != colorForState3) {
            this.f20732J0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = m22864t1(getState(), R.attr.state_checked) && this.f20767i0;
        if (this.f20733K0 == z11 || this.f20769k0 == null) {
            z10 = false;
        } else {
            float fM22964s0 = m22964s0();
            this.f20733K0 = z11;
            if (fM22964s0 != m22964s0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f20739P0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f20734L0) : 0;
        if (this.f20734L0 != colorForState4) {
            this.f20734L0 = colorForState4;
            this.f20737O0 = AbstractC5211a.m23125j(this, this.f20739P0, this.f20741Q0);
        } else {
            state = zOnStateChange;
        }
        if (m22870y1(this.f20756Y)) {
            state |= this.f20756Y.setState(iArr);
        }
        if (m22870y1(this.f20769k0)) {
            state |= this.f20769k0.setState(iArr);
        }
        if (m22870y1(this.f20762d0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f20762d0.setState(iArr3);
        }
        if (m22870y1(this.f20763e0)) {
            state |= this.f20763e0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            m22873B1();
        }
        return state;
    }

    /* JADX INFO: renamed from: D0 */
    private void m22843D0(Canvas canvas, Rect rect) {
        if (this.f20757Y0) {
            return;
        }
        this.f20782x0.setColor(this.f20728F0);
        this.f20782x0.setStyle(Paint.Style.FILL);
        this.f20782x0.setColorFilter(m22862r1());
        this.f20723A0.set(rect);
        canvas.drawRoundRect(this.f20723A0, m22901O0(), m22901O0(), this.f20782x0);
    }

    /* JADX INFO: renamed from: E0 */
    private void m22844E0(Canvas canvas, Rect rect) {
        if (m22852V2()) {
            m22861r0(rect, this.f20723A0);
            RectF rectF = this.f20723A0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f20756Y.setBounds(0, 0, (int) this.f20723A0.width(), (int) this.f20723A0.height());
            this.f20756Y.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m22845F0(Canvas canvas, Rect rect) {
        if (this.f20748U <= 0.0f || this.f20757Y0) {
            return;
        }
        this.f20782x0.setColor(this.f20730H0);
        this.f20782x0.setStyle(Paint.Style.STROKE);
        if (!this.f20757Y0) {
            this.f20782x0.setColorFilter(m22862r1());
        }
        RectF rectF = this.f20723A0;
        float f10 = rect.left;
        float f11 = this.f20748U;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f20744S - (this.f20748U / 2.0f);
        canvas.drawRoundRect(this.f20723A0, f12, f12, this.f20782x0);
    }

    /* JADX INFO: renamed from: G0 */
    private void m22846G0(Canvas canvas, Rect rect) {
        if (this.f20757Y0) {
            return;
        }
        this.f20782x0.setColor(this.f20727E0);
        this.f20782x0.setStyle(Paint.Style.FILL);
        this.f20723A0.set(rect);
        canvas.drawRoundRect(this.f20723A0, m22901O0(), m22901O0(), this.f20782x0);
    }

    /* JADX INFO: renamed from: H0 */
    private void m22847H0(Canvas canvas, Rect rect) {
        if (m22853W2()) {
            m22865u0(rect, this.f20723A0);
            RectF rectF = this.f20723A0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f20762d0.setBounds(0, 0, (int) this.f20723A0.width(), (int) this.f20723A0.height());
            this.f20763e0.setBounds(this.f20762d0.getBounds());
            this.f20763e0.jumpToCurrentState();
            this.f20763e0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m22848I0(Canvas canvas, Rect rect) {
        this.f20782x0.setColor(this.f20731I0);
        this.f20782x0.setStyle(Paint.Style.FILL);
        this.f20723A0.set(rect);
        if (!this.f20757Y0) {
            canvas.drawRoundRect(this.f20723A0, m22901O0(), m22901O0(), this.f20782x0);
        } else {
            m29260l(new RectF(rect), this.f20725C0);
            super.m29262u(canvas, this.f20782x0, this.f20725C0, m29263x());
        }
    }

    /* JADX INFO: renamed from: J0 */
    private void m22849J0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f20783y0;
        if (paint != null) {
            paint.setColor(AbstractC0225d.m887k(-16777216, 127));
            canvas.drawRect(rect, this.f20783y0);
            if (m22852V2() || m22851U2()) {
                m22861r0(rect, this.f20723A0);
                canvas.drawRect(this.f20723A0, this.f20783y0);
            }
            if (this.f20752W != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f20783y0);
            } else {
                canvas2 = canvas;
            }
            if (m22853W2()) {
                m22865u0(rect, this.f20723A0);
                canvas2.drawRect(this.f20723A0, this.f20783y0);
            }
            this.f20783y0.setColor(AbstractC0225d.m887k(-65536, 127));
            m22863t0(rect, this.f20723A0);
            canvas2.drawRect(this.f20723A0, this.f20783y0);
            this.f20783y0.setColor(AbstractC0225d.m887k(-16711936, 127));
            m22866v0(rect, this.f20723A0);
            canvas2.drawRect(this.f20723A0, this.f20783y0);
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m22850K0(Canvas canvas, Rect rect) {
        if (this.f20752W != null) {
            Paint.Align alignM22977z0 = m22977z0(rect, this.f20724B0);
            m22867x0(rect, this.f20723A0);
            if (this.f20726D0.m23248e() != null) {
                this.f20726D0.m23249f().drawableState = getState();
                this.f20726D0.m23254l(this.f20781w0);
            }
            this.f20726D0.m23249f().setTextAlign(alignM22977z0);
            int iSave = 0;
            boolean z10 = Math.round(this.f20726D0.m23250g(m22955n1().toString())) > Math.round(this.f20723A0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f20723A0);
            }
            CharSequence charSequenceEllipsize = this.f20752W;
            if (z10 && this.f20751V0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f20726D0.m23249f(), this.f20723A0.width(), this.f20751V0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f20724B0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f20726D0.m23249f());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: U2 */
    private boolean m22851U2() {
        return this.f20768j0 && this.f20769k0 != null && this.f20733K0;
    }

    /* JADX INFO: renamed from: V2 */
    private boolean m22852V2() {
        return this.f20754X && this.f20756Y != null;
    }

    /* JADX INFO: renamed from: W2 */
    private boolean m22853W2() {
        return this.f20761c0 && this.f20762d0 != null;
    }

    /* JADX INFO: renamed from: X2 */
    private void m22854X2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: Y2 */
    private void m22855Y2() {
        this.f20747T0 = this.f20745S0 ? AbstractC6167a.m26449a(this.f20750V) : null;
    }

    /* JADX INFO: renamed from: Z2 */
    private void m22856Z2() {
        this.f20763e0 = new RippleDrawable(AbstractC6167a.m26449a(m22951l1()), this.f20762d0, f20722a1);
    }

    /* JADX INFO: renamed from: f1 */
    private float m22857f1() {
        Drawable drawable = this.f20733K0 ? this.f20769k0 : this.f20756Y;
        float f10 = this.f20759a0;
        if (f10 > 0.0f || drawable == null) {
            return f10;
        }
        float fCeil = (float) Math.ceil(AbstractC5228n.m23273c(this.f20781w0, 24));
        return ((float) drawable.getIntrinsicHeight()) <= fCeil ? drawable.getIntrinsicHeight() : fCeil;
    }

    /* JADX INFO: renamed from: g1 */
    private float m22858g1() {
        Drawable drawable = this.f20733K0 ? this.f20769k0 : this.f20756Y;
        float f10 = this.f20759a0;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: i2 */
    private void m22859i2(ColorStateList colorStateList) {
        if (this.f20738P != colorStateList) {
            this.f20738P = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: q0 */
    private void m22860q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        AbstractC0428a.m1623m(drawable, AbstractC0428a.m1616f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f20762d0) {
            if (drawable.isStateful()) {
                drawable.setState(m22936c1());
            }
            drawable.setTintList(this.f20764f0);
            return;
        }
        Drawable drawable2 = this.f20756Y;
        if (drawable == drawable2 && this.f20760b0) {
            drawable2.setTintList(this.f20758Z);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: r0 */
    private void m22861r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m22852V2() || m22851U2()) {
            float f10 = this.f20773o0 + this.f20774p0;
            float fM22858g1 = m22858g1();
            if (AbstractC0428a.m1616f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fM22858g1;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fM22858g1;
            }
            float fM22857f1 = m22857f1();
            float fExactCenterY = rect.exactCenterY() - (fM22857f1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM22857f1;
        }
    }

    /* JADX INFO: renamed from: r1 */
    private ColorFilter m22862r1() {
        ColorFilter colorFilter = this.f20736N0;
        return colorFilter != null ? colorFilter : this.f20737O0;
    }

    /* JADX INFO: renamed from: t0 */
    private void m22863t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m22853W2()) {
            float f10 = this.f20780v0 + this.f20779u0 + this.f20765g0 + this.f20778t0 + this.f20777s0;
            if (AbstractC0428a.m1616f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    /* JADX INFO: renamed from: t1 */
    private static boolean m22864t1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    private void m22865u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m22853W2()) {
            float f10 = this.f20780v0 + this.f20779u0;
            if (AbstractC0428a.m1616f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f20765g0;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f20765g0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f20765g0;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m22866v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m22853W2()) {
            float f10 = this.f20780v0 + this.f20779u0 + this.f20765g0 + this.f20778t0 + this.f20777s0;
            if (AbstractC0428a.m1616f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m22867x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f20752W != null) {
            float fM22964s0 = this.f20773o0 + m22964s0() + this.f20776r0;
            float fM22972w0 = this.f20780v0 + m22972w0() + this.f20777s0;
            if (AbstractC0428a.m1616f(this) == 0) {
                rectF.left = rect.left + fM22964s0;
                rectF.right = rect.right - fM22972w0;
            } else {
                rectF.left = rect.left + fM22972w0;
                rectF.right = rect.right - fM22964s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: x1 */
    private static boolean m22868x1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: y0 */
    private float m22869y0() {
        this.f20726D0.m23249f().getFontMetrics(this.f20784z0);
        Paint.FontMetrics fontMetrics = this.f20784z0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: y1 */
    private static boolean m22870y1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: z1 */
    private static boolean m22871z1(C6012d c6012d) {
        return (c6012d == null || c6012d.m25570j() == null || !c6012d.m25570j().isStateful()) ? false : true;
    }

    /* JADX INFO: renamed from: A2 */
    public void m22872A2(float f10) {
        if (this.f20775q0 != f10) {
            float fM22964s0 = m22964s0();
            this.f20775q0 = f10;
            float fM22964s1 = m22964s0();
            invalidateSelf();
            if (fM22964s0 != fM22964s1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    protected void m22873B1() {
        a aVar = (a) this.f20749U0.get();
        if (aVar != null) {
            aVar.mo22830a();
        }
    }

    /* JADX INFO: renamed from: B2 */
    public void m22874B2(int i10) {
        m22872A2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: C2 */
    public void m22875C2(float f10) {
        if (this.f20774p0 != f10) {
            float fM22964s0 = m22964s0();
            this.f20774p0 = f10;
            float fM22964s1 = m22964s0();
            invalidateSelf();
            if (fM22964s0 != fM22964s1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: D1 */
    boolean m22876D1(boolean z10) {
        if (this.f20762d0 != null) {
            return m22966s2(z10 ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : f20721Z0);
        }
        return false;
    }

    /* JADX INFO: renamed from: D2 */
    public void m22877D2(int i10) {
        m22875C2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: E1 */
    public void m22878E1(boolean z10) {
        if (this.f20767i0 != z10) {
            this.f20767i0 = z10;
            float fM22964s0 = m22964s0();
            if (!z10 && this.f20733K0) {
                this.f20733K0 = false;
            }
            float fM22964s1 = m22964s0();
            invalidateSelf();
            if (fM22964s0 != fM22964s1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: E2 */
    public void m22879E2(int i10) {
        this.f20755X0 = i10;
    }

    /* JADX INFO: renamed from: F1 */
    public void m22880F1(int i10) {
        m22878E1(this.f20781w0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: F2 */
    public void m22881F2(ColorStateList colorStateList) {
        if (this.f20750V != colorStateList) {
            this.f20750V = colorStateList;
            m22855Y2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: G1 */
    public void m22882G1(Drawable drawable) {
        if (this.f20769k0 != drawable) {
            float fM22964s0 = m22964s0();
            this.f20769k0 = drawable;
            float fM22964s1 = m22964s0();
            m22854X2(this.f20769k0);
            m22860q0(this.f20769k0);
            invalidateSelf();
            if (fM22964s0 != fM22964s1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: G2 */
    public void m22883G2(int i10) {
        m22881F2(AbstractC6628a.m29022a(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: H1 */
    public void m22884H1(int i10) {
        m22882G1(AbstractC6628a.m29023b(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: H2 */
    void m22885H2(boolean z10) {
        this.f20753W0 = z10;
    }

    /* JADX INFO: renamed from: I1 */
    public void m22886I1(ColorStateList colorStateList) {
        if (this.f20770l0 != colorStateList) {
            this.f20770l0 = colorStateList;
            if (m22838A0()) {
                this.f20769k0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: I2 */
    public void m22887I2(C1912c c1912c) {
        this.f20771m0 = c1912c;
    }

    /* JADX INFO: renamed from: J1 */
    public void m22888J1(int i10) {
        m22886I1(AbstractC6628a.m29022a(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: J2 */
    public void m22889J2(int i10) {
        m22887I2(C1912c.m7390c(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: K1 */
    public void m22890K1(int i10) {
        m22893L1(this.f20781w0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: K2 */
    public void m22891K2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f20752W, charSequence)) {
            return;
        }
        this.f20752W = charSequence;
        this.f20726D0.m23253k(true);
        invalidateSelf();
        m22873B1();
    }

    /* JADX INFO: renamed from: L0 */
    public Drawable m22892L0() {
        return this.f20769k0;
    }

    /* JADX INFO: renamed from: L1 */
    public void m22893L1(boolean z10) {
        if (this.f20768j0 != z10) {
            boolean zM22851U2 = m22851U2();
            this.f20768j0 = z10;
            boolean zM22851U3 = m22851U2();
            if (zM22851U2 != zM22851U3) {
                if (zM22851U3) {
                    m22860q0(this.f20769k0);
                } else {
                    m22854X2(this.f20769k0);
                }
                invalidateSelf();
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: L2 */
    public void m22894L2(C6012d c6012d) {
        this.f20726D0.m23252j(c6012d, this.f20781w0);
    }

    /* JADX INFO: renamed from: M0 */
    public ColorStateList m22895M0() {
        return this.f20770l0;
    }

    /* JADX INFO: renamed from: M1 */
    public void m22896M1(ColorStateList colorStateList) {
        if (this.f20740Q != colorStateList) {
            this.f20740Q = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: M2 */
    public void m22897M2(int i10) {
        m22894L2(new C6012d(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: N0 */
    public ColorStateList m22898N0() {
        return this.f20740Q;
    }

    /* JADX INFO: renamed from: N1 */
    public void m22899N1(int i10) {
        m22896M1(AbstractC6628a.m29022a(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: N2 */
    public void m22900N2(float f10) {
        if (this.f20777s0 != f10) {
            this.f20777s0 = f10;
            invalidateSelf();
            m22873B1();
        }
    }

    /* JADX INFO: renamed from: O0 */
    public float m22901O0() {
        return this.f20757Y0 ? m29239I() : this.f20744S;
    }

    /* JADX INFO: renamed from: O1 */
    public void m22902O1(float f10) {
        if (this.f20744S != f10) {
            this.f20744S = f10;
            setShapeAppearanceModel(m29238G().m29301x(f10));
        }
    }

    /* JADX INFO: renamed from: O2 */
    public void m22903O2(int i10) {
        m22900N2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: P0 */
    public float m22904P0() {
        return this.f20780v0;
    }

    /* JADX INFO: renamed from: P1 */
    public void m22905P1(int i10) {
        m22902O1(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: P2 */
    public void m22906P2(float f10) {
        C6012d c6012dM22957o1 = m22957o1();
        if (c6012dM22957o1 != null) {
            c6012dM22957o1.m25573o(f10);
            this.f20726D0.m23249f().setTextSize(f10);
            mo22931a();
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public Drawable m22907Q0() {
        Drawable drawable = this.f20756Y;
        if (drawable != null) {
            return AbstractC0428a.m1627q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m22908Q1(float f10) {
        if (this.f20780v0 != f10) {
            this.f20780v0 = f10;
            invalidateSelf();
            m22873B1();
        }
    }

    /* JADX INFO: renamed from: Q2 */
    public void m22909Q2(float f10) {
        if (this.f20776r0 != f10) {
            this.f20776r0 = f10;
            invalidateSelf();
            m22873B1();
        }
    }

    /* JADX INFO: renamed from: R0 */
    public float m22910R0() {
        return this.f20759a0;
    }

    /* JADX INFO: renamed from: R1 */
    public void m22911R1(int i10) {
        m22908Q1(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: R2 */
    public void m22912R2(int i10) {
        m22909Q2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: S0 */
    public ColorStateList m22913S0() {
        return this.f20758Z;
    }

    /* JADX INFO: renamed from: S1 */
    public void m22914S1(Drawable drawable) {
        Drawable drawableM22907Q0 = m22907Q0();
        if (drawableM22907Q0 != drawable) {
            float fM22964s0 = m22964s0();
            this.f20756Y = drawable != null ? AbstractC0428a.m1628r(drawable).mutate() : null;
            float fM22964s1 = m22964s0();
            m22854X2(drawableM22907Q0);
            if (m22852V2()) {
                m22860q0(this.f20756Y);
            }
            invalidateSelf();
            if (fM22964s0 != fM22964s1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: S2 */
    public void m22915S2(boolean z10) {
        if (this.f20745S0 != z10) {
            this.f20745S0 = z10;
            m22855Y2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: T0 */
    public float m22916T0() {
        return this.f20742R;
    }

    /* JADX INFO: renamed from: T1 */
    public void m22917T1(int i10) {
        m22914S1(AbstractC6628a.m29023b(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: T2 */
    boolean m22918T2() {
        return this.f20753W0;
    }

    /* JADX INFO: renamed from: U0 */
    public float m22919U0() {
        return this.f20773o0;
    }

    /* JADX INFO: renamed from: U1 */
    public void m22920U1(float f10) {
        if (this.f20759a0 != f10) {
            float fM22964s0 = m22964s0();
            this.f20759a0 = f10;
            float fM22964s1 = m22964s0();
            invalidateSelf();
            if (fM22964s0 != fM22964s1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public ColorStateList m22921V0() {
        return this.f20746T;
    }

    /* JADX INFO: renamed from: V1 */
    public void m22922V1(int i10) {
        m22920U1(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: W0 */
    public float m22923W0() {
        return this.f20748U;
    }

    /* JADX INFO: renamed from: W1 */
    public void m22924W1(ColorStateList colorStateList) {
        this.f20760b0 = true;
        if (this.f20758Z != colorStateList) {
            this.f20758Z = colorStateList;
            if (m22852V2()) {
                this.f20756Y.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: X0 */
    public Drawable m22925X0() {
        Drawable drawable = this.f20762d0;
        if (drawable != null) {
            return AbstractC0428a.m1627q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: X1 */
    public void m22926X1(int i10) {
        m22924W1(AbstractC6628a.m29022a(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: Y0 */
    public CharSequence m22927Y0() {
        return this.f20766h0;
    }

    /* JADX INFO: renamed from: Y1 */
    public void m22928Y1(int i10) {
        m22930Z1(this.f20781w0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: Z0 */
    public float m22929Z0() {
        return this.f20779u0;
    }

    /* JADX INFO: renamed from: Z1 */
    public void m22930Z1(boolean z10) {
        if (this.f20754X != z10) {
            boolean zM22852V2 = m22852V2();
            this.f20754X = z10;
            boolean zM22852V3 = m22852V2();
            if (zM22852V2 != zM22852V3) {
                if (zM22852V3) {
                    m22860q0(this.f20756Y);
                } else {
                    m22854X2(this.f20756Y);
                }
                invalidateSelf();
                m22873B1();
            }
        }
    }

    @Override // com.google.android.material.internal.C5223i.b
    /* JADX INFO: renamed from: a */
    public void mo22931a() {
        m22873B1();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: a1 */
    public float m22932a1() {
        return this.f20765g0;
    }

    /* JADX INFO: renamed from: a2 */
    public void m22933a2(float f10) {
        if (this.f20742R != f10) {
            this.f20742R = f10;
            invalidateSelf();
            m22873B1();
        }
    }

    /* JADX INFO: renamed from: b1 */
    public float m22934b1() {
        return this.f20778t0;
    }

    /* JADX INFO: renamed from: b2 */
    public void m22935b2(int i10) {
        m22933a2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: c1 */
    public int[] m22936c1() {
        return this.f20743R0;
    }

    /* JADX INFO: renamed from: c2 */
    public void m22937c2(float f10) {
        if (this.f20773o0 != f10) {
            this.f20773o0 = f10;
            invalidateSelf();
            m22873B1();
        }
    }

    /* JADX INFO: renamed from: d1 */
    public ColorStateList m22938d1() {
        return this.f20764f0;
    }

    /* JADX INFO: renamed from: d2 */
    public void m22939d2(int i10) {
        m22937c2(this.f20781w0.getResources().getDimension(i10));
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iM9030a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f20735M0;
        if (i10 < 255) {
            canvas2 = canvas;
            iM9030a = AbstractC2304a.m9030a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iM9030a = 0;
        }
        m22846G0(canvas2, bounds);
        m22843D0(canvas2, bounds);
        if (this.f20757Y0) {
            super.draw(canvas2);
        }
        m22845F0(canvas2, bounds);
        m22848I0(canvas2, bounds);
        m22844E0(canvas2, bounds);
        m22841C0(canvas2, bounds);
        if (this.f20753W0) {
            m22850K0(canvas2, bounds);
        }
        m22847H0(canvas2, bounds);
        m22849J0(canvas2, bounds);
        if (this.f20735M0 < 255) {
            canvas2.restoreToCount(iM9030a);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public void m22940e1(RectF rectF) {
        m22866v0(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: e2 */
    public void m22941e2(ColorStateList colorStateList) {
        if (this.f20746T != colorStateList) {
            this.f20746T = colorStateList;
            if (this.f20757Y0) {
                m29258i0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: f2 */
    public void m22942f2(int i10) {
        m22941e2(AbstractC6628a.m29022a(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: g2 */
    public void m22943g2(float f10) {
        if (this.f20748U != f10) {
            this.f20748U = f10;
            this.f20782x0.setStrokeWidth(f10);
            if (this.f20757Y0) {
                super.m29259j0(f10);
            }
            invalidateSelf();
        }
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f20735M0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f20736N0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f20742R;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f20773o0 + m22964s0() + this.f20776r0 + this.f20726D0.m23250g(m22955n1().toString()) + this.f20777s0 + m22972w0() + this.f20780v0), this.f20755X0);
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f20757Y0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f20744S);
        } else {
            outline.setRoundRect(bounds, this.f20744S);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    /* JADX INFO: renamed from: h1 */
    public TextUtils.TruncateAt m22944h1() {
        return this.f20751V0;
    }

    /* JADX INFO: renamed from: h2 */
    public void m22945h2(int i10) {
        m22943g2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: i1 */
    public C1912c m22946i1() {
        return this.f20772n0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m22868x1(this.f20738P) || m22868x1(this.f20740Q) || m22868x1(this.f20746T)) {
            return true;
        }
        return (this.f20745S0 && m22868x1(this.f20747T0)) || m22871z1(this.f20726D0.m23248e()) || m22838A0() || m22870y1(this.f20756Y) || m22870y1(this.f20769k0) || m22868x1(this.f20739P0);
    }

    /* JADX INFO: renamed from: j1 */
    public float m22947j1() {
        return this.f20775q0;
    }

    /* JADX INFO: renamed from: j2 */
    public void m22948j2(Drawable drawable) {
        Drawable drawableM22925X0 = m22925X0();
        if (drawableM22925X0 != drawable) {
            float fM22972w0 = m22972w0();
            this.f20762d0 = drawable != null ? AbstractC0428a.m1628r(drawable).mutate() : null;
            m22856Z2();
            float fM22972w1 = m22972w0();
            m22854X2(drawableM22925X0);
            if (m22853W2()) {
                m22860q0(this.f20762d0);
            }
            invalidateSelf();
            if (fM22972w0 != fM22972w1) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: k1 */
    public float m22949k1() {
        return this.f20774p0;
    }

    /* JADX INFO: renamed from: k2 */
    public void m22950k2(CharSequence charSequence) {
        if (this.f20766h0 != charSequence) {
            this.f20766h0 = C1277a.m4791c().m4796h(charSequence);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: l1 */
    public ColorStateList m22951l1() {
        return this.f20750V;
    }

    /* JADX INFO: renamed from: l2 */
    public void m22952l2(float f10) {
        if (this.f20779u0 != f10) {
            this.f20779u0 = f10;
            invalidateSelf();
            if (m22853W2()) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    public C1912c m22953m1() {
        return this.f20771m0;
    }

    /* JADX INFO: renamed from: m2 */
    public void m22954m2(int i10) {
        m22952l2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: n1 */
    public CharSequence m22955n1() {
        return this.f20752W;
    }

    /* JADX INFO: renamed from: n2 */
    public void m22956n2(int i10) {
        m22948j2(AbstractC6628a.m29023b(this.f20781w0, i10));
    }

    /* JADX INFO: renamed from: o1 */
    public C6012d m22957o1() {
        return this.f20726D0.m23248e();
    }

    /* JADX INFO: renamed from: o2 */
    public void m22958o2(float f10) {
        if (this.f20765g0 != f10) {
            this.f20765g0 = f10;
            invalidateSelf();
            if (m22853W2()) {
                m22873B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (m22852V2()) {
            zOnLayoutDirectionChanged |= AbstractC0428a.m1623m(this.f20756Y, i10);
        }
        if (m22851U2()) {
            zOnLayoutDirectionChanged |= AbstractC0428a.m1623m(this.f20769k0, i10);
        }
        if (m22853W2()) {
            zOnLayoutDirectionChanged |= AbstractC0428a.m1623m(this.f20762d0, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (m22852V2()) {
            zOnLevelChange |= this.f20756Y.setLevel(i10);
        }
        if (m22851U2()) {
            zOnLevelChange |= this.f20769k0.setLevel(i10);
        }
        if (m22853W2()) {
            zOnLevelChange |= this.f20762d0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable, com.google.android.material.internal.C5223i.b
    public boolean onStateChange(int[] iArr) {
        if (this.f20757Y0) {
            super.onStateChange(iArr);
        }
        return m22842C1(iArr, m22936c1());
    }

    /* JADX INFO: renamed from: p1 */
    public float m22959p1() {
        return this.f20777s0;
    }

    /* JADX INFO: renamed from: p2 */
    public void m22960p2(int i10) {
        m22958o2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: q1 */
    public float m22961q1() {
        return this.f20776r0;
    }

    /* JADX INFO: renamed from: q2 */
    public void m22962q2(float f10) {
        if (this.f20778t0 != f10) {
            this.f20778t0 = f10;
            invalidateSelf();
            if (m22853W2()) {
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: r2 */
    public void m22963r2(int i10) {
        m22962q2(this.f20781w0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: s0 */
    float m22964s0() {
        if (m22852V2() || m22851U2()) {
            return this.f20774p0 + m22858g1() + this.f20775q0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m22965s1() {
        return this.f20745S0;
    }

    /* JADX INFO: renamed from: s2 */
    public boolean m22966s2(int[] iArr) {
        if (Arrays.equals(this.f20743R0, iArr)) {
            return false;
        }
        this.f20743R0 = iArr;
        if (m22853W2()) {
            return m22842C1(getState(), iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f20735M0 != i10) {
            this.f20735M0 = i10;
            invalidateSelf();
        }
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f20736N0 != colorFilter) {
            this.f20736N0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f20739P0 != colorStateList) {
            this.f20739P0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f20741Q0 != mode) {
            this.f20741Q0 = mode;
            this.f20737O0 = AbstractC5211a.m23125j(this, this.f20739P0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (m22852V2()) {
            visible |= this.f20756Y.setVisible(z10, z11);
        }
        if (m22851U2()) {
            visible |= this.f20769k0.setVisible(z10, z11);
        }
        if (m22853W2()) {
            visible |= this.f20762d0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX INFO: renamed from: t2 */
    public void m22967t2(ColorStateList colorStateList) {
        if (this.f20764f0 != colorStateList) {
            this.f20764f0 = colorStateList;
            if (m22853W2()) {
                this.f20762d0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m22968u1() {
        return this.f20767i0;
    }

    /* JADX INFO: renamed from: u2 */
    public void m22969u2(int i10) {
        m22967t2(AbstractC6628a.m29022a(this.f20781w0, i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m22970v1() {
        return m22870y1(this.f20762d0);
    }

    /* JADX INFO: renamed from: v2 */
    public void m22971v2(boolean z10) {
        if (this.f20761c0 != z10) {
            boolean zM22853W2 = m22853W2();
            this.f20761c0 = z10;
            boolean zM22853W3 = m22853W2();
            if (zM22853W2 != zM22853W3) {
                if (zM22853W3) {
                    m22860q0(this.f20762d0);
                } else {
                    m22854X2(this.f20762d0);
                }
                invalidateSelf();
                m22873B1();
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    float m22972w0() {
        if (m22853W2()) {
            return this.f20778t0 + this.f20765g0 + this.f20779u0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: w1 */
    public boolean m22973w1() {
        return this.f20761c0;
    }

    /* JADX INFO: renamed from: w2 */
    public void m22974w2(a aVar) {
        this.f20749U0 = new WeakReference(aVar);
    }

    /* JADX INFO: renamed from: x2 */
    public void m22975x2(TextUtils.TruncateAt truncateAt) {
        this.f20751V0 = truncateAt;
    }

    /* JADX INFO: renamed from: y2 */
    public void m22976y2(C1912c c1912c) {
        this.f20772n0 = c1912c;
    }

    /* JADX INFO: renamed from: z0 */
    Paint.Align m22977z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f20752W != null) {
            float fM22964s0 = this.f20773o0 + m22964s0() + this.f20776r0;
            if (AbstractC0428a.m1616f(this) == 0) {
                pointF.x = rect.left + fM22964s0;
            } else {
                pointF.x = rect.right - fM22964s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m22869y0();
        }
        return align;
    }

    /* JADX INFO: renamed from: z2 */
    public void m22978z2(int i10) {
        m22976y2(C1912c.m7390c(this.f20781w0, i10));
    }
}
