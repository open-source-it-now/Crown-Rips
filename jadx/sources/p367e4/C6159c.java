package p367e4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.uimanager.C4828V;
import com.facebook.react.uimanager.C4858m;
import com.facebook.react.uimanager.C4878z;
import kotlin.Unit;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8036r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.reflect.InterfaceC8071k;
import p009A8.AbstractC0040b;
import p009A8.InterfaceC0042d;
import p405h4.AbstractC6716g;
import p405h4.C6717h;
import p405h4.C6719j;
import p405h4.C6722m;
import p405h4.C6725p;
import p405h4.C6726q;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;
import p462l8.C8206k;
import p485n8.AbstractC8343a;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: e4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6159c extends Drawable {

    /* JADX INFO: renamed from: z */
    static final /* synthetic */ InterfaceC8071k[] f23445z = {C8010F.m34601d(new C8036r(C6159c.class, "borderStyle", "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;", 0))};

    /* JADX INFO: renamed from: a */
    private final Context f23446a;

    /* JADX INFO: renamed from: b */
    private final C4828V f23447b;

    /* JADX INFO: renamed from: c */
    private C6719j f23448c;

    /* JADX INFO: renamed from: d */
    private C6717h f23449d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0042d f23450e;

    /* JADX INFO: renamed from: f */
    private Integer[] f23451f;

    /* JADX INFO: renamed from: g */
    private C6722m f23452g;

    /* JADX INFO: renamed from: h */
    private C6725p f23453h;

    /* JADX INFO: renamed from: i */
    private int f23454i;

    /* JADX INFO: renamed from: j */
    private final float f23455j;

    /* JADX INFO: renamed from: k */
    private Path f23456k;

    /* JADX INFO: renamed from: l */
    private final Paint f23457l;

    /* JADX INFO: renamed from: m */
    private boolean f23458m;

    /* JADX INFO: renamed from: n */
    private Path f23459n;

    /* JADX INFO: renamed from: o */
    private Path f23460o;

    /* JADX INFO: renamed from: p */
    private Path f23461p;

    /* JADX INFO: renamed from: q */
    private Path f23462q;

    /* JADX INFO: renamed from: r */
    private Path f23463r;

    /* JADX INFO: renamed from: s */
    private PointF f23464s;

    /* JADX INFO: renamed from: t */
    private PointF f23465t;

    /* JADX INFO: renamed from: u */
    private PointF f23466u;

    /* JADX INFO: renamed from: v */
    private PointF f23467v;

    /* JADX INFO: renamed from: w */
    private RectF f23468w;

    /* JADX INFO: renamed from: x */
    private RectF f23469x;

    /* JADX INFO: renamed from: y */
    private RectF f23470y;

    /* JADX INFO: renamed from: e4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23471a;

        static {
            int[] iArr = new int[EnumC6720k.values().length];
            try {
                iArr[EnumC6720k.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6720k.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6720k.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23471a = iArr;
        }
    }

    /* JADX INFO: renamed from: e4.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC0040b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6159c f23472b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, C6159c c6159c) {
            super(obj);
            this.f23472b = c6159c;
        }

        @Override // p009A8.AbstractC0040b
        /* JADX INFO: renamed from: c */
        protected void mo149c(InterfaceC8071k property, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(property, "property");
            if (Intrinsics.m34617b(obj, obj2)) {
                return;
            }
            this.f23472b.f23458m = true;
            this.f23472b.invalidateSelf();
        }
    }

    public C6159c(Context context, C4828V c4828v, C6719j c6719j, C6717h c6717h, EnumC6720k enumC6720k) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23446a = context;
        this.f23447b = c4828v;
        this.f23448c = c6719j;
        this.f23449d = c6717h;
        this.f23450e = m26397m(enumC6720k);
        this.f23452g = new C6722m(0, 0, 0, 0, 15, null);
        this.f23454i = JfifUtil.MARKER_FIRST_BYTE;
        this.f23455j = 0.8f;
        this.f23457l = new Paint(1);
        this.f23458m = true;
    }

    /* JADX INFO: renamed from: b */
    private final RectF m26388b() {
        RectF rectFM29486a;
        C6717h c6717h = this.f23449d;
        if (c6717h == null || (rectFM29486a = c6717h.m29486a(getLayoutDirection(), this.f23446a)) == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return new RectF(Float.isNaN(rectFM29486a.left) ? 0.0f : C4878z.f19384a.m21287b(rectFM29486a.left), Float.isNaN(rectFM29486a.top) ? 0.0f : C4878z.f19384a.m21287b(rectFM29486a.top), Float.isNaN(rectFM29486a.right) ? 0.0f : C4878z.f19384a.m21287b(rectFM29486a.right), Float.isNaN(rectFM29486a.bottom) ? 0.0f : C4878z.f19384a.m21287b(rectFM29486a.bottom));
    }

    /* JADX INFO: renamed from: c */
    private final void m26389c(Canvas canvas, int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (i10 == 0) {
            return;
        }
        if (this.f23456k == null) {
            this.f23456k = new Path();
        }
        this.f23457l.setColor(m26398n(i10, this.f23454i));
        Path path = this.f23456k;
        if (path != null) {
            path.reset();
        }
        Path path2 = this.f23456k;
        if (path2 != null) {
            path2.moveTo(f10, f11);
        }
        Path path3 = this.f23456k;
        if (path3 != null) {
            path3.lineTo(f12, f13);
        }
        Path path4 = this.f23456k;
        if (path4 != null) {
            path4.lineTo(f14, f15);
        }
        Path path5 = this.f23456k;
        if (path5 != null) {
            path5.lineTo(f16, f17);
        }
        Path path6 = this.f23456k;
        if (path6 != null) {
            path6.lineTo(f10, f11);
        }
        Path path7 = this.f23456k;
        if (path7 != null) {
            canvas.drawPath(path7, this.f23457l);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m26390d(Canvas canvas) {
        RectF rectFM26388b = m26388b();
        int iC = AbstractC9503a.m40371c(rectFM26388b.left);
        int iC2 = AbstractC9503a.m40371c(rectFM26388b.top);
        int iC3 = AbstractC9503a.m40371c(rectFM26388b.right);
        int iC4 = AbstractC9503a.m40371c(rectFM26388b.bottom);
        if (iC > 0 || iC3 > 0 || iC2 > 0 || iC4 > 0) {
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            int i10 = bounds.left;
            int i11 = bounds.top;
            int iM26392f = m26392f(iC, iC2, iC3, iC4, this.f23452g.m29505b(), this.f23452g.m29507d(), this.f23452g.m29506c(), this.f23452g.m29504a());
            if (iM26392f == 0) {
                this.f23457l.setAntiAlias(false);
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                if (iC > 0) {
                    float f10 = i10;
                    float f11 = i10 + iC;
                    int i12 = i11 + iHeight;
                    m26389c(canvas, this.f23452g.m29505b(), f10, i11, f11, i11 + iC2, f11, i12 - iC4, f10, i12);
                }
                if (iC2 > 0) {
                    float f12 = i11;
                    float f13 = i10 + iC;
                    float f14 = i11 + iC2;
                    int i13 = i10 + iWidth;
                    m26389c(canvas, this.f23452g.m29507d(), i10, f12, f13, f14, i13 - iC3, f14, i13, f12);
                }
                if (iC3 > 0) {
                    int i14 = i10 + iWidth;
                    float f15 = i14;
                    int i15 = i11 + iHeight;
                    float f16 = i14 - iC3;
                    m26389c(canvas, this.f23452g.m29506c(), f15, i11, f15, i15, f16, i15 - iC4, f16, i11 + iC2);
                }
                if (iC4 > 0) {
                    int i16 = i11 + iHeight;
                    float f17 = i16;
                    int i17 = i10 + iWidth;
                    float f18 = i16 - iC4;
                    m26389c(canvas, this.f23452g.m29504a(), i10, f17, i17, f17, i17 - iC3, f18, i10 + iC, f18);
                }
                this.f23457l.setAntiAlias(true);
                return;
            }
            if (Color.alpha(iM26392f) != 0) {
                int i18 = bounds.right;
                int i19 = bounds.bottom;
                this.f23457l.setColor(m26398n(iM26392f, this.f23454i));
                this.f23457l.setStyle(Paint.Style.STROKE);
                Path path = new Path();
                this.f23459n = path;
                if (iC > 0) {
                    path.reset();
                    int iC5 = AbstractC9503a.m40371c(rectFM26388b.left);
                    m26401v(iC5);
                    this.f23457l.setStrokeWidth(iC5);
                    Path path2 = this.f23459n;
                    if (path2 != null) {
                        path2.moveTo((iC5 / 2) + i10, i11);
                    }
                    Path path3 = this.f23459n;
                    if (path3 != null) {
                        path3.lineTo((iC5 / 2) + i10, i19);
                    }
                    Path path4 = this.f23459n;
                    if (path4 != null) {
                        canvas.drawPath(path4, this.f23457l);
                    }
                }
                if (iC2 > 0) {
                    Path path5 = this.f23459n;
                    if (path5 != null) {
                        path5.reset();
                    }
                    int iC6 = AbstractC9503a.m40371c(rectFM26388b.top);
                    m26401v(iC6);
                    this.f23457l.setStrokeWidth(iC6);
                    Path path6 = this.f23459n;
                    if (path6 != null) {
                        path6.moveTo(i10, (iC6 / 2) + i11);
                    }
                    Path path7 = this.f23459n;
                    if (path7 != null) {
                        path7.lineTo(i18, (iC6 / 2) + i11);
                    }
                    Path path8 = this.f23459n;
                    if (path8 != null) {
                        canvas.drawPath(path8, this.f23457l);
                    }
                }
                if (iC3 > 0) {
                    Path path9 = this.f23459n;
                    if (path9 != null) {
                        path9.reset();
                    }
                    int iC7 = AbstractC9503a.m40371c(rectFM26388b.right);
                    m26401v(iC7);
                    this.f23457l.setStrokeWidth(iC7);
                    Path path10 = this.f23459n;
                    if (path10 != null) {
                        path10.moveTo(i18 - (iC7 / 2), i11);
                    }
                    Path path11 = this.f23459n;
                    if (path11 != null) {
                        path11.lineTo(i18 - (iC7 / 2), i19);
                    }
                    Path path12 = this.f23459n;
                    if (path12 != null) {
                        canvas.drawPath(path12, this.f23457l);
                    }
                }
                if (iC4 > 0) {
                    Path path13 = this.f23459n;
                    if (path13 != null) {
                        path13.reset();
                    }
                    int iC8 = AbstractC9503a.m40371c(rectFM26388b.bottom);
                    m26401v(iC8);
                    this.f23457l.setStrokeWidth(iC8);
                    Path path14 = this.f23459n;
                    if (path14 != null) {
                        path14.moveTo(i10, i19 - (iC8 / 2));
                    }
                    Path path15 = this.f23459n;
                    if (path15 != null) {
                        path15.lineTo(i18, i19 - (iC8 / 2));
                    }
                    Path path16 = this.f23459n;
                    if (path16 != null) {
                        canvas.drawPath(path16, this.f23457l);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m26391e(Canvas canvas) {
        PointF pointF;
        PointF pointF2;
        C6726q c6726qM29515c;
        C6726q c6726qM29521c;
        C6726q c6726qM29515c2;
        C6726q c6726qM29521c2;
        m26399t();
        canvas.save();
        Path path = this.f23462q;
        if (path == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.clipPath(path);
        RectF rectFM26388b = m26388b();
        float fM29520b = 0.0f;
        if (rectFM26388b.top > 0.0f || rectFM26388b.bottom > 0.0f || rectFM26388b.left > 0.0f || rectFM26388b.right > 0.0f) {
            float fM26394j = m26394j();
            int iM26402g = m26402g(EnumC6729t.ALL);
            if (rectFM26388b.top != fM26394j || rectFM26388b.bottom != fM26394j || rectFM26388b.left != fM26394j || rectFM26388b.right != fM26394j || this.f23452g.m29505b() != iM26402g || this.f23452g.m29507d() != iM26402g || this.f23452g.m29506c() != iM26402g || this.f23452g.m29504a() != iM26402g) {
                this.f23457l.setStyle(Paint.Style.FILL);
                Path path2 = this.f23463r;
                if (path2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                canvas.clipOutPath(path2);
                RectF rectF = this.f23469x;
                if (rectF == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                float f10 = rectF.left;
                float f11 = rectF.right;
                float f12 = rectF.top;
                float f13 = rectF.bottom;
                PointF pointF3 = this.f23466u;
                if (pointF3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF4 = this.f23467v;
                if (pointF4 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF5 = this.f23464s;
                if (pointF5 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                PointF pointF6 = this.f23465t;
                if (pointF6 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (rectFM26388b.left > 0.0f) {
                    float f14 = this.f23455j;
                    float f15 = f14 + f13;
                    pointF2 = pointF6;
                    pointF = pointF4;
                    m26389c(canvas, this.f23452g.m29505b(), f10, f12 - f14, pointF3.x, pointF3.y - f14, pointF5.x, pointF5.y + f14, f10, f15);
                } else {
                    pointF = pointF4;
                    pointF2 = pointF6;
                }
                if (rectFM26388b.top > fM29520b) {
                    float f16 = this.f23455j;
                    m26389c(canvas, this.f23452g.m29507d(), f10 - f16, f12, pointF3.x - f16, pointF3.y, pointF.x + f16, pointF.y, f11 + f16, f12);
                }
                if (rectFM26388b.right > fM29520b) {
                    float f17 = this.f23455j;
                    m26389c(canvas, this.f23452g.m29506c(), f11, f12 - f17, pointF.x, pointF.y - f17, pointF2.x, pointF2.y + f17, f11, f13 + f17);
                }
                if (rectFM26388b.bottom > 0) {
                    float f18 = this.f23455j;
                    m26389c(canvas, this.f23452g.m29504a(), f10 - f18, f13, pointF5.x - f18, pointF5.y, pointF2.x + f18, pointF2.y, f11 + f18, f13);
                }
            } else if (fM26394j > 0.0f) {
                this.f23457l.setColor(m26398n(iM26402g, this.f23454i));
                this.f23457l.setStyle(Paint.Style.STROKE);
                this.f23457l.setStrokeWidth(fM26394j);
                C6725p c6725p = this.f23453h;
                if (c6725p == null || !c6725p.m29518f()) {
                    Path path3 = this.f23461p;
                    if (path3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path3, this.f23457l);
                } else {
                    RectF rectF2 = this.f23470y;
                    if (rectF2 != null) {
                        C6725p c6725p2 = this.f23453h;
                        float fM29519a = ((c6725p2 == null || (c6726qM29515c2 = c6725p2.m29515c()) == null || (c6726qM29521c2 = c6726qM29515c2.m29521c()) == null) ? 0.0f : c6726qM29521c2.m29519a()) - (rectFM26388b.left * 0.5f);
                        C6725p c6725p3 = this.f23453h;
                        if (c6725p3 != null && (c6726qM29515c = c6725p3.m29515c()) != null && (c6726qM29521c = c6726qM29515c.m29521c()) != null) {
                            fM29520b = c6726qM29521c.m29520b();
                        }
                        canvas.drawRoundRect(rectF2, fM29519a, fM29520b - (rectFM26388b.top * 0.5f), this.f23457l);
                    }
                }
            }
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: f */
    private final int m26392f(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (Color.alpha(i14) >= 255 && Color.alpha(i15) >= 255 && Color.alpha(i16) >= 255 && Color.alpha(i17) >= 255) {
            int i18 = (i13 > 0 ? i17 : -1) & (i10 > 0 ? i14 : -1) & (i11 > 0 ? i15 : -1) & (i12 > 0 ? i16 : -1);
            if (i10 <= 0) {
                i14 = 0;
            }
            if (i11 <= 0) {
                i15 = 0;
            }
            int i19 = i14 | i15;
            if (i12 <= 0) {
                i16 = 0;
            }
            int i20 = i19 | i16;
            if (i13 <= 0) {
                i17 = 0;
            }
            if (i18 == (i20 | i17)) {
                return i18;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private final void m26393i(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, PointF pointF) {
        double d18 = 2;
        double d19 = (d10 + d12) / d18;
        double d20 = (d11 + d13) / d18;
        double d21 = d14 - d19;
        double d22 = d15 - d20;
        double dAbs = Math.abs(d12 - d10) / d18;
        double dAbs2 = Math.abs(d13 - d11) / d18;
        double d23 = ((d17 - d20) - d22) / ((d16 - d19) - d21);
        double d24 = d22 - (d21 * d23);
        double d25 = dAbs2 * dAbs2;
        double d26 = dAbs * dAbs;
        double d27 = d25 + (d26 * d23 * d23);
        double d28 = d18 * dAbs * dAbs * d24 * d23;
        double d29 = d18 * d27;
        double dSqrt = ((-d28) / d29) - Math.sqrt(((-(d26 * ((d24 * d24) - d25))) / d27) + Math.pow(d28 / d29, 2.0d));
        double d30 = (d23 * dSqrt) + d24;
        double d31 = dSqrt + d19;
        double d32 = d30 + d20;
        if (Double.isNaN(d31) || Double.isNaN(d32)) {
            return;
        }
        pointF.x = (float) d31;
        pointF.y = (float) d32;
    }

    /* JADX INFO: renamed from: j */
    private final float m26394j() {
        C4828V c4828v = this.f23447b;
        float fM21055b = c4828v != null ? c4828v.m21055b(8) : Float.NaN;
        if (Float.isNaN(fM21055b)) {
            return 0.0f;
        }
        return fM21055b;
    }

    /* JADX INFO: renamed from: k */
    private final float m26395k(float f10, float f11) {
        return AbstractC8056f.m34707b(f10 - f11, 0.0f);
    }

    /* JADX INFO: renamed from: l */
    private final PathEffect m26396l(EnumC6720k enumC6720k, float f10) {
        int i10 = a.f23471a[enumC6720k.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            float f11 = f10 * 3;
            return new DashPathEffect(new float[]{f11, f11, f11, f11}, 0.0f);
        }
        if (i10 == 3) {
            return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: m */
    private final InterfaceC0042d m26397m(Object obj) {
        return new b(obj, this);
    }

    /* JADX INFO: renamed from: n */
    private final int m26398n(int i10, int i11) {
        if (i11 == 255) {
            return i10;
        }
        if (i11 == 0) {
            return 16777215 & i10;
        }
        return (16777215 & i10) | ((((i10 >>> 24) * ((i11 + (i11 >> 7)) >> 7)) >> 8) << 24);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02f8  */
    /* JADX INFO: renamed from: t */
    private final void m26399t() {
        C6725p c6725pM29492c;
        C6726q c6726q;
        C6726q c6726q2;
        C6726q c6726q3;
        C6726q c6726q4;
        char c10;
        char c11;
        Path path;
        int i10;
        Path path2;
        Path path3;
        C6726q c6726qM29514b;
        C6726q c6726qM29513a;
        C6726q c6726qM29516d;
        C6726q c6726qM29515c;
        if (this.f23458m) {
            this.f23458m = false;
            Path path4 = this.f23463r;
            if (path4 == null) {
                path4 = new Path();
            }
            this.f23463r = path4;
            Path path5 = this.f23462q;
            if (path5 == null) {
                path5 = new Path();
            }
            this.f23462q = path5;
            this.f23460o = new Path();
            RectF rectF = this.f23468w;
            if (rectF == null) {
                rectF = new RectF();
            }
            this.f23468w = rectF;
            RectF rectF2 = this.f23469x;
            if (rectF2 == null) {
                rectF2 = new RectF();
            }
            this.f23469x = rectF2;
            RectF rectF3 = this.f23470y;
            if (rectF3 == null) {
                rectF3 = new RectF();
            }
            this.f23470y = rectF3;
            Path path6 = this.f23463r;
            if (path6 != null) {
                path6.reset();
                Unit unit = Unit.f30640a;
            }
            Path path7 = this.f23462q;
            if (path7 != null) {
                path7.reset();
                Unit unit2 = Unit.f30640a;
            }
            RectF rectF4 = this.f23468w;
            if (rectF4 != null) {
                rectF4.set(getBounds());
                Unit unit3 = Unit.f30640a;
            }
            RectF rectF5 = this.f23469x;
            if (rectF5 != null) {
                rectF5.set(getBounds());
                Unit unit4 = Unit.f30640a;
            }
            RectF rectF6 = this.f23470y;
            if (rectF6 != null) {
                rectF6.set(getBounds());
                Unit unit5 = Unit.f30640a;
            }
            RectF rectFM26388b = m26388b();
            if (Color.alpha(this.f23452g.m29505b()) != 0 || Color.alpha(this.f23452g.m29507d()) != 0 || Color.alpha(this.f23452g.m29506c()) != 0 || Color.alpha(this.f23452g.m29504a()) != 0) {
                RectF rectF7 = this.f23468w;
                if (rectF7 != null) {
                    rectF7.top = rectF7 != null ? rectF7.top + rectFM26388b.top : 0.0f;
                    Unit unit6 = Unit.f30640a;
                }
                if (rectF7 != null) {
                    rectF7.bottom = rectF7 != null ? rectF7.bottom - rectFM26388b.bottom : 0.0f;
                    Unit unit7 = Unit.f30640a;
                }
                if (rectF7 != null) {
                    rectF7.left = rectF7 != null ? rectF7.left + rectFM26388b.left : 0.0f;
                    Unit unit8 = Unit.f30640a;
                }
                if (rectF7 != null) {
                    rectF7.right = rectF7 != null ? rectF7.right - rectFM26388b.right : 0.0f;
                    Unit unit9 = Unit.f30640a;
                }
            }
            RectF rectF8 = this.f23470y;
            if (rectF8 != null) {
                rectF8.top = rectF8 != null ? rectF8.top + (rectFM26388b.top * 0.5f) : 0.0f;
                Unit unit10 = Unit.f30640a;
            }
            if (rectF8 != null) {
                rectF8.bottom = rectF8 != null ? rectF8.bottom - (rectFM26388b.bottom * 0.5f) : 0.0f;
                Unit unit11 = Unit.f30640a;
            }
            if (rectF8 != null) {
                rectF8.left = rectF8 != null ? rectF8.left + (rectFM26388b.left * 0.5f) : 0.0f;
                Unit unit12 = Unit.f30640a;
            }
            if (rectF8 != null) {
                rectF8.right = rectF8 != null ? rectF8.right - (rectFM26388b.right * 0.5f) : 0.0f;
                Unit unit13 = Unit.f30640a;
            }
            C6719j c6719j = this.f23448c;
            if (c6719j != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.f23446a;
                RectF rectF9 = this.f23469x;
                float fM21289e = rectF9 != null ? C4878z.f19384a.m21289e(rectF9.width()) : 0.0f;
                RectF rectF10 = this.f23469x;
                c6725pM29492c = c6719j.m29492c(layoutDirection, context, fM21289e, rectF10 != null ? C4878z.f19384a.m21289e(rectF10.height()) : 0.0f);
            } else {
                c6725pM29492c = null;
            }
            this.f23453h = c6725pM29492c;
            if (c6725pM29492c == null || (c6726qM29515c = c6725pM29492c.m29515c()) == null || (c6726q = c6726qM29515c.m29521c()) == null) {
                c6726q = new C6726q(0.0f, 0.0f);
            }
            C6725p c6725p = this.f23453h;
            if (c6725p == null || (c6726qM29516d = c6725p.m29516d()) == null || (c6726q2 = c6726qM29516d.m29521c()) == null) {
                c6726q2 = new C6726q(0.0f, 0.0f);
            }
            C6725p c6725p2 = this.f23453h;
            if (c6725p2 == null || (c6726qM29513a = c6725p2.m29513a()) == null || (c6726q3 = c6726qM29513a.m29521c()) == null) {
                c6726q3 = new C6726q(0.0f, 0.0f);
            }
            C6725p c6725p3 = this.f23453h;
            if (c6725p3 == null || (c6726qM29514b = c6725p3.m29514b()) == null || (c6726q4 = c6726qM29514b.m29521c()) == null) {
                c6726q4 = new C6726q(0.0f, 0.0f);
            }
            float fM26395k = m26395k(c6726q.m29519a(), rectFM26388b.left);
            float fM26395k2 = m26395k(c6726q.m29520b(), rectFM26388b.top);
            float fM26395k3 = m26395k(c6726q2.m29519a(), rectFM26388b.right);
            float fM26395k4 = m26395k(c6726q2.m29520b(), rectFM26388b.top);
            float fM26395k5 = m26395k(c6726q4.m29519a(), rectFM26388b.right);
            float fM26395k6 = m26395k(c6726q4.m29520b(), rectFM26388b.bottom);
            float fM26395k7 = m26395k(c6726q3.m29519a(), rectFM26388b.left);
            float fM26395k8 = m26395k(c6726q3.m29520b(), rectFM26388b.bottom);
            RectF rectF11 = this.f23468w;
            if (rectF11 == null || (path3 = this.f23463r) == null) {
                c10 = 7;
            } else {
                c10 = 7;
                path3.addRoundRect(rectF11, new float[]{fM26395k, fM26395k2, fM26395k3, fM26395k4, fM26395k5, fM26395k6, fM26395k7, fM26395k8}, Path.Direction.CW);
                Unit unit14 = Unit.f30640a;
            }
            RectF rectF12 = this.f23469x;
            if (rectF12 == null || (path2 = this.f23462q) == null) {
                c11 = 5;
            } else {
                float fM29519a = c6726q.m29519a();
                float fM29520b = c6726q.m29520b();
                float fM29519a2 = c6726q2.m29519a();
                float fM29520b2 = c6726q2.m29520b();
                float fM29519a3 = c6726q4.m29519a();
                float fM29520b3 = c6726q4.m29520b();
                float fM29519a4 = c6726q3.m29519a();
                float fM29520b4 = c6726q3.m29520b();
                c11 = 5;
                float[] fArr = new float[8];
                fArr[0] = fM29519a;
                fArr[1] = fM29520b;
                fArr[2] = fM29519a2;
                fArr[3] = fM29520b2;
                fArr[4] = fM29519a3;
                fArr[5] = fM29520b3;
                fArr[6] = fM29519a4;
                fArr[c10] = fM29520b4;
                path2.addRoundRect(rectF12, fArr, Path.Direction.CW);
                Unit unit15 = Unit.f30640a;
            }
            C4828V c4828v = this.f23447b;
            float fM21054a = c4828v != null ? c4828v.m21054a(8) / 2.0f : 0.0f;
            Path path8 = this.f23460o;
            if (path8 != null) {
                RectF rectF13 = new RectF(getBounds());
                float fM29519a5 = c6726q.m29519a() + fM21054a;
                float fM29520b5 = c6726q.m29520b() + fM21054a;
                float fM29519a6 = c6726q2.m29519a() + fM21054a;
                float fM29520b6 = c6726q2.m29520b() + fM21054a;
                float fM29519a7 = c6726q4.m29519a() + fM21054a;
                float fM29520b7 = c6726q4.m29520b() + fM21054a;
                float fM29519a8 = c6726q3.m29519a() + fM21054a;
                float fM29520b8 = c6726q3.m29520b() + fM21054a;
                float[] fArr2 = new float[8];
                fArr2[0] = fM29519a5;
                fArr2[1] = fM29520b5;
                fArr2[2] = fM29519a6;
                fArr2[3] = fM29520b6;
                fArr2[4] = fM29519a7;
                fArr2[c11] = fM29520b7;
                fArr2[r13] = fM29519a8;
                fArr2[c10] = fM29520b8;
                path8.addRoundRect(rectF13, fArr2, Path.Direction.CW);
                Unit unit16 = Unit.f30640a;
            }
            C6725p c6725p4 = this.f23453h;
            if (c6725p4 == null || !c6725p4.m29518f()) {
                Path path9 = this.f23461p;
                if (path9 == null) {
                    path9 = new Path();
                }
                this.f23461p = path9;
                path9.reset();
                Unit unit17 = Unit.f30640a;
                RectF rectF14 = this.f23470y;
                if (rectF14 == null || (path = this.f23461p) == null) {
                    i10 = 2;
                } else {
                    float fM29519a9 = c6726q.m29519a() - (rectFM26388b.left * 0.5f);
                    float fM29520b9 = c6726q.m29520b() - (rectFM26388b.top * 0.5f);
                    float fM29519a10 = c6726q2.m29519a() - (rectFM26388b.right * 0.5f);
                    float fM29520b10 = c6726q2.m29520b() - (rectFM26388b.top * 0.5f);
                    float fM29519a11 = c6726q4.m29519a() - (rectFM26388b.right * 0.5f);
                    float fM29520b11 = c6726q4.m29520b() - (rectFM26388b.bottom * 0.5f);
                    i10 = 2;
                    float fM29519a12 = c6726q3.m29519a() - (rectFM26388b.left * 0.5f);
                    float fM29520b12 = c6726q3.m29520b() - (rectFM26388b.bottom * 0.5f);
                    float[] fArr3 = new float[8];
                    fArr3[0] = fM29519a9;
                    fArr3[1] = fM29520b9;
                    fArr3[2] = fM29519a10;
                    fArr3[3] = fM29520b10;
                    fArr3[4] = fM29519a11;
                    fArr3[c11] = fM29520b11;
                    fArr3[r13] = fM29519a12;
                    fArr3[c10] = fM29520b12;
                    path.addRoundRect(rectF14, fArr3, Path.Direction.CW);
                    Unit unit18 = Unit.f30640a;
                }
            } else {
                i10 = 2;
            }
            RectF rectF15 = this.f23468w;
            RectF rectF16 = this.f23469x;
            if (rectF15 == null || rectF16 == null) {
                return;
            }
            PointF pointF = this.f23466u;
            if (pointF == null) {
                pointF = new PointF();
            }
            this.f23466u = pointF;
            pointF.x = rectF15.left;
            Unit unit19 = Unit.f30640a;
            pointF.y = rectF15.top;
            Unit unit20 = Unit.f30640a;
            float f10 = rectF15.left;
            float f11 = rectF15.top;
            float f12 = i10;
            m26393i(f10, f11, (fM26395k * f12) + f10, (f12 * fM26395k2) + f11, rectF16.left, rectF16.top, f10, f11, pointF);
            Unit unit21 = Unit.f30640a;
            PointF pointF2 = this.f23464s;
            if (pointF2 == null) {
                pointF2 = new PointF();
            }
            this.f23464s = pointF2;
            pointF2.x = rectF15.left;
            Unit unit22 = Unit.f30640a;
            pointF2.y = rectF15.bottom;
            Unit unit23 = Unit.f30640a;
            float f13 = rectF15.left;
            float f14 = rectF15.bottom;
            float f15 = 2;
            m26393i(f13, f14 - (fM26395k8 * f15), (f15 * fM26395k7) + f13, f14, rectF16.left, rectF16.bottom, f13, f14, pointF2);
            Unit unit24 = Unit.f30640a;
            PointF pointF3 = this.f23467v;
            if (pointF3 == null) {
                pointF3 = new PointF();
            }
            this.f23467v = pointF3;
            pointF3.x = rectF15.right;
            Unit unit25 = Unit.f30640a;
            pointF3.y = rectF15.top;
            Unit unit26 = Unit.f30640a;
            float f16 = rectF15.right;
            float f17 = 2;
            float f18 = rectF15.top;
            m26393i(f16 - (fM26395k3 * f17), f18, f16, (f17 * fM26395k4) + f18, rectF16.right, rectF16.top, f16, f18, pointF3);
            Unit unit27 = Unit.f30640a;
            PointF pointF4 = this.f23465t;
            if (pointF4 == null) {
                pointF4 = new PointF();
            }
            this.f23465t = pointF4;
            pointF4.x = rectF15.right;
            Unit unit28 = Unit.f30640a;
            pointF4.y = rectF15.bottom;
            Unit unit29 = Unit.f30640a;
            float f19 = rectF15.right;
            float f20 = 2;
            float f21 = rectF15.bottom;
            m26393i(f19 - (fM26395k5 * f20), f21 - (f20 * fM26395k6), f19, f21, rectF16.right, rectF16.bottom, f19, f21, pointF4);
            Unit unit30 = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: u */
    private final void m26400u() {
        EnumC6720k enumC6720kM26403h = m26403h();
        if (enumC6720kM26403h != null) {
            this.f23457l.setPathEffect(m26403h() != null ? m26396l(enumC6720kM26403h, m26394j()) : null);
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m26401v(int i10) {
        EnumC6720k enumC6720kM26403h = m26403h();
        if (enumC6720kM26403h != null) {
            this.f23457l.setPathEffect(m26403h() != null ? m26396l(enumC6720kM26403h, i10) : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C6722m c6722mM29485c;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        m26400u();
        Integer[] numArr = this.f23451f;
        if (numArr == null || (c6722mM29485c = AbstractC6716g.m29485c(numArr, getLayoutDirection(), this.f23446a)) == null) {
            c6722mM29485c = this.f23452g;
        }
        this.f23452g = c6722mM29485c;
        C6719j c6719j = this.f23448c;
        if (c6719j == null || !c6719j.m29491b()) {
            m26390d(canvas);
        } else {
            m26391e(canvas);
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m26402g(EnumC6729t position) {
        Integer num;
        Intrinsics.checkNotNullParameter(position, "position");
        Integer[] numArr = this.f23451f;
        if (numArr == null || (num = numArr[position.ordinal()]) == null) {
            return -16777216;
        }
        return num.intValue();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (AbstractC8343a.m35924f(Color.alpha(m26398n(this.f23452g.m29505b(), this.f23454i)), Color.alpha(m26398n(this.f23452g.m29507d(), this.f23454i)), Color.alpha(m26398n(this.f23452g.m29506c(), this.f23454i)), Color.alpha(m26398n(this.f23452g.m29504a(), this.f23454i))) == 0) {
            return -2;
        }
        return AbstractC8343a.m35925g(Color.alpha(m26398n(this.f23452g.m29505b(), this.f23454i)), Color.alpha(m26398n(this.f23452g.m29507d(), this.f23454i)), Color.alpha(m26398n(this.f23452g.m29506c(), this.f23454i)), Color.alpha(m26398n(this.f23452g.m29504a(), this.f23454i))) == 255 ? -1 : -3;
    }

    /* JADX INFO: renamed from: h */
    public final EnumC6720k m26403h() {
        return (EnumC6720k) this.f23450e.mo147a(this, f23445z[0]);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f23458m = true;
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: o */
    public final void m26404o(EnumC6729t position, Integer num) {
        Intrinsics.checkNotNullParameter(position, "position");
        Integer[] numArrM29484b = this.f23451f;
        if (numArrM29484b == null) {
            numArrM29484b = AbstractC6716g.m29484b(null, 1, null);
        }
        this.f23451f = numArrM29484b;
        if (numArrM29484b != null) {
            numArrM29484b[position.ordinal()] = num;
        }
        this.f23458m = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f23458m = true;
    }

    /* JADX INFO: renamed from: p */
    public final void m26405p(C6717h c6717h) {
        this.f23449d = c6717h;
    }

    /* JADX INFO: renamed from: q */
    public final void m26406q(C6719j c6719j) {
        this.f23448c = c6719j;
    }

    /* JADX INFO: renamed from: r */
    public final void m26407r(EnumC6720k enumC6720k) {
        this.f23450e.mo148b(this, f23445z[0], enumC6720k);
    }

    /* JADX INFO: renamed from: s */
    public final void m26408s(int i10, float f10) {
        C4828V c4828v = this.f23447b;
        if (C4858m.m21178b(c4828v != null ? Float.valueOf(c4828v.m21055b(i10)) : null, Float.valueOf(f10))) {
            return;
        }
        C4828V c4828v2 = this.f23447b;
        if (c4828v2 != null) {
            c4828v2.m21056c(i10, f10);
        }
        if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) {
            this.f23458m = true;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23454i = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
