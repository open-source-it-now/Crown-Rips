package p395g5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.drawable.AbstractC5211a;
import java.util.BitSet;
import p144M.AbstractC1451b;
import p173O4.AbstractC1785a;
import p269W4.AbstractC2753a;
import p293Y4.C2979a;
import p318a5.AbstractC3223a;
import p338c0.AbstractC4053i;
import p338c0.C4055k;
import p338c0.C4056l;
import p382f5.C6479a;

/* JADX INFO: renamed from: g5.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6671h extends Drawable implements InterfaceC6678o {

    /* JADX INFO: renamed from: L */
    private static final String f26005L = "h";

    /* JADX INFO: renamed from: M */
    static final C6675l f26006M = C6675l.m29278a().m29328q(0, 0.0f).m29325m();

    /* JADX INFO: renamed from: N */
    private static final Paint f26007N;

    /* JADX INFO: renamed from: O */
    private static final e[] f26008O;

    /* JADX INFO: renamed from: A */
    private PorterDuffColorFilter f26009A;

    /* JADX INFO: renamed from: B */
    private int f26010B;

    /* JADX INFO: renamed from: C */
    private final RectF f26011C;

    /* JADX INFO: renamed from: D */
    private boolean f26012D;

    /* JADX INFO: renamed from: E */
    private boolean f26013E;

    /* JADX INFO: renamed from: F */
    private C6675l f26014F;

    /* JADX INFO: renamed from: G */
    private C4056l f26015G;

    /* JADX INFO: renamed from: H */
    C4055k[] f26016H;

    /* JADX INFO: renamed from: I */
    private float[] f26017I;

    /* JADX INFO: renamed from: J */
    private float[] f26018J;

    /* JADX INFO: renamed from: K */
    private d f26019K;

    /* JADX INFO: renamed from: a */
    private final C6675l.c f26020a;

    /* JADX INFO: renamed from: b */
    private c f26021b;

    /* JADX INFO: renamed from: c */
    private final C6677n.g[] f26022c;

    /* JADX INFO: renamed from: d */
    private final C6677n.g[] f26023d;

    /* JADX INFO: renamed from: e */
    private final BitSet f26024e;

    /* JADX INFO: renamed from: f */
    private boolean f26025f;

    /* JADX INFO: renamed from: i */
    private boolean f26026i;

    /* JADX INFO: renamed from: n */
    private final Matrix f26027n;

    /* JADX INFO: renamed from: o */
    private final Path f26028o;

    /* JADX INFO: renamed from: p */
    private final Path f26029p;

    /* JADX INFO: renamed from: q */
    private final RectF f26030q;

    /* JADX INFO: renamed from: r */
    private final RectF f26031r;

    /* JADX INFO: renamed from: s */
    private final Region f26032s;

    /* JADX INFO: renamed from: t */
    private final Region f26033t;

    /* JADX INFO: renamed from: u */
    private final Paint f26034u;

    /* JADX INFO: renamed from: v */
    private final Paint f26035v;

    /* JADX INFO: renamed from: w */
    private final C6479a f26036w;

    /* JADX INFO: renamed from: x */
    private final C6676m.b f26037x;

    /* JADX INFO: renamed from: y */
    private final C6676m f26038y;

    /* JADX INFO: renamed from: z */
    private PorterDuffColorFilter f26039z;

    /* JADX INFO: renamed from: g5.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C6675l.c {
        a() {
        }

        @Override // p395g5.C6675l.c
        /* JADX INFO: renamed from: a */
        public InterfaceC6667d mo29265a(InterfaceC6667d interfaceC6667d) {
            return interfaceC6667d instanceof C6673j ? interfaceC6667d : new C6665b(-C6671h.this.m29199H(), interfaceC6667d);
        }
    }

    /* JADX INFO: renamed from: g5.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements C6676m.b {
        b() {
        }

        @Override // p395g5.C6676m.b
        /* JADX INFO: renamed from: a */
        public void mo29266a(C6677n c6677n, Matrix matrix, int i10) {
            C6671h.this.f26024e.set(i10 + 4, c6677n.m29363e());
            C6671h.this.f26023d[i10] = c6677n.m29364f(matrix);
        }

        @Override // p395g5.C6676m.b
        /* JADX INFO: renamed from: b */
        public void mo29267b(C6677n c6677n, Matrix matrix, int i10) {
            C6671h.this.f26024e.set(i10, c6677n.m29363e());
            C6671h.this.f26022c[i10] = c6677n.m29364f(matrix);
        }
    }

    /* JADX INFO: renamed from: g5.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo22598a(float f10);
    }

    /* JADX INFO: renamed from: g5.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e extends AbstractC4053i {

        /* JADX INFO: renamed from: b */
        private final int f26065b;

        e(int i10) {
            super("cornerSizeAtIndex" + i10);
            this.f26065b = i10;
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(C6671h c6671h) {
            if (c6671h.f26017I != null) {
                return c6671h.f26017I[this.f26065b];
            }
            return 0.0f;
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(C6671h c6671h, float f10) {
            if (c6671h.f26017I == null || c6671h.f26017I[this.f26065b] == f10) {
                return;
            }
            c6671h.f26017I[this.f26065b] = f10;
            if (c6671h.f26019K != null) {
                c6671h.f26019K.mo22598a(c6671h.m29264z());
            }
            c6671h.invalidateSelf();
        }
    }

    static {
        int i10 = 0;
        Paint paint = new Paint(1);
        f26007N = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f26008O = new e[4];
        while (true) {
            e[] eVarArr = f26008O;
            if (i10 >= eVarArr.length) {
                return;
            }
            eVarArr[i10] = new e(i10);
            i10++;
        }
    }

    public C6671h() {
        this(new C6675l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public float m29199H() {
        if (m29202O()) {
            return this.f26035v.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: M */
    private boolean m29200M() {
        c cVar = this.f26021b;
        int i10 = cVar.f26059r;
        if (i10 == 1 || cVar.f26060s <= 0) {
            return false;
        }
        return i10 == 2 || m29246W();
    }

    /* JADX INFO: renamed from: N */
    private boolean m29201N() {
        Paint.Style style = this.f26021b.f26064w;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: O */
    private boolean m29202O() {
        Paint.Style style = this.f26021b.f26064w;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f26035v.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: Q */
    private void m29203Q() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: T */
    private void m29204T(Canvas canvas) {
        if (m29200M()) {
            canvas.save();
            m29206V(canvas);
            if (!this.f26012D) {
                m29228s(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f26011C.width() - getBounds().width());
            int iHeight = (int) (this.f26011C.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f26011C.width()) + (this.f26021b.f26060s * 2) + iWidth, ((int) this.f26011C.height()) + (this.f26021b.f26060s * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f26021b.f26060s) - iWidth;
            float f11 = (getBounds().top - this.f26021b.f26060s) - iHeight;
            canvas2.translate(-f10, -f11);
            m29228s(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: U */
    private static int m29205U(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    /* JADX INFO: renamed from: V */
    private void m29206V(Canvas canvas) {
        canvas.translate(m29236E(), m29237F());
    }

    /* JADX INFO: renamed from: j */
    private PorterDuffColorFilter m29215j(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iM29261q = m29261q(color);
        this.f26010B = iM29261q;
        if (iM29261q != color) {
            return new PorterDuffColorFilter(iM29261q, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private void m29216k(RectF rectF, Path path) {
        m29260l(rectF, path);
        if (this.f26021b.f26052k != 1.0f) {
            this.f26027n.reset();
            Matrix matrix = this.f26027n;
            float f10 = this.f26021b.f26052k;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f26027n);
        }
        path.computeBounds(this.f26011C, true);
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m29217k0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f26021b.f26046e == null || color2 == (colorForState2 = this.f26021b.f26046e.getColorForState(iArr, (color2 = this.f26034u.getColor())))) {
            z10 = false;
        } else {
            this.f26034u.setColor(colorForState2);
            z10 = true;
        }
        if (this.f26021b.f26047f == null || color == (colorForState = this.f26021b.f26047f.getColorForState(iArr, (color = this.f26035v.getColor())))) {
            return z10;
        }
        this.f26035v.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: l0 */
    private void m29218l0(int[] iArr) {
        m29220m0(iArr, false);
    }

    /* JADX INFO: renamed from: m */
    private float m29219m(RectF rectF, C6675l c6675l, float[] fArr) {
        if (fArr == null) {
            if (c6675l.m29299v(rectF)) {
                return c6675l.m29295r().mo29192a(rectF);
            }
            return -1.0f;
        }
        if (AbstractC3223a.m12514a(fArr) && c6675l.m29298u()) {
            return fArr[0];
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: m0 */
    private void m29220m0(int[] iArr, boolean z10) {
        RectF rectFM29263x = m29263x();
        if (this.f26021b.f26043b == null || rectFM29263x.isEmpty()) {
            return;
        }
        boolean z11 = z10 | (this.f26015G == null);
        if (this.f26017I == null) {
            this.f26017I = new float[4];
        }
        C6675l c6675lM29415d = this.f26021b.f26043b.m29415d(iArr);
        for (int i10 = 0; i10 < 4; i10++) {
            float fMo29192a = this.f26038y.m29350f(i10, c6675lM29415d).mo29192a(rectFM29263x);
            if (z11) {
                this.f26017I[i10] = fMo29192a;
            }
            C4055k c4055k = this.f26016H[i10];
            if (c4055k != null) {
                c4055k.m18338l(fMo29192a);
                if (z11) {
                    this.f26016H[i10].m18342q();
                }
            }
        }
        if (z11) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m29221n() {
        m29222n0();
        this.f26038y.m29349d(this.f26014F, this.f26018J, this.f26021b.f26053l, m29231y(), null, this.f26029p);
    }

    /* JADX INFO: renamed from: n0 */
    private void m29222n0() {
        this.f26014F = m29238G().m29303z(this.f26020a);
        float[] fArr = this.f26017I;
        if (fArr == null) {
            this.f26018J = null;
            return;
        }
        if (this.f26018J == null) {
            this.f26018J = new float[fArr.length];
        }
        float fM29199H = m29199H();
        int i10 = 0;
        while (true) {
            float[] fArr2 = this.f26017I;
            if (i10 >= fArr2.length) {
                return;
            }
            this.f26018J[i10] = Math.max(0.0f, fArr2[i10] - fM29199H);
            i10++;
        }
    }

    /* JADX INFO: renamed from: o */
    private PorterDuffColorFilter m29223o(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = m29261q(colorForState);
        }
        this.f26010B = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m29224o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f26039z;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f26009A;
        c cVar = this.f26021b;
        this.f26039z = m29225p(cVar.f26049h, cVar.f26050i, this.f26034u, true);
        c cVar2 = this.f26021b;
        this.f26009A = m29225p(cVar2.f26048g, cVar2.f26050i, this.f26035v, false);
        c cVar3 = this.f26021b;
        if (cVar3.f26063v) {
            this.f26036w.m27577d(cVar3.f26049h.getColorForState(getState(), 0));
        }
        return (AbstractC1451b.m5365a(porterDuffColorFilter, this.f26039z) && AbstractC1451b.m5365a(porterDuffColorFilter2, this.f26009A)) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    private PorterDuffColorFilter m29225p(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? m29215j(paint, z10) : m29223o(colorStateList, mode, z10);
    }

    /* JADX INFO: renamed from: p0 */
    private void m29226p0() {
        float fM29242L = m29242L();
        this.f26021b.f26060s = (int) Math.ceil(0.75f * fM29242L);
        this.f26021b.f26061t = (int) Math.ceil(fM29242L * 0.25f);
        m29224o0();
        m29203Q();
    }

    /* JADX INFO: renamed from: r */
    public static C6671h m29227r(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(AbstractC2753a.m10685c(context, AbstractC1785a.f5913e, C6671h.class.getSimpleName()));
        }
        C6671h c6671h = new C6671h();
        c6671h.m29243P(context);
        c6671h.m29250a0(colorStateList);
        c6671h.m29249Z(f10);
        return c6671h;
    }

    /* JADX INFO: renamed from: s */
    private void m29228s(Canvas canvas) {
        if (this.f26024e.cardinality() > 0) {
            Log.w(f26005L, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f26021b.f26061t != 0) {
            canvas.drawPath(this.f26028o, this.f26036w.m27576c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f26022c[i10].m29399b(this.f26036w, this.f26021b.f26060s, canvas);
            this.f26023d[i10].m29399b(this.f26036w, this.f26021b.f26060s, canvas);
        }
        if (this.f26012D) {
            int iM29236E = m29236E();
            int iM29237F = m29237F();
            canvas.translate(-iM29236E, -iM29237F);
            canvas.drawPath(this.f26028o, f26007N);
            canvas.translate(iM29236E, iM29237F);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m29229t(Canvas canvas) {
        m29230v(canvas, this.f26034u, this.f26028o, this.f26021b.f26042a, this.f26017I, m29263x());
    }

    /* JADX INFO: renamed from: v */
    private void m29230v(Canvas canvas, Paint paint, Path path, C6675l c6675l, float[] fArr, RectF rectF) {
        float fM29219m = m29219m(rectF, c6675l, fArr);
        if (fM29219m < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f10 = fM29219m * this.f26021b.f26053l;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    /* JADX INFO: renamed from: y */
    private RectF m29231y() {
        this.f26031r.set(m29263x());
        float fM29199H = m29199H();
        this.f26031r.inset(fM29199H, fM29199H);
        return this.f26031r;
    }

    /* JADX INFO: renamed from: A */
    public float m29232A() {
        return this.f26021b.f26057p;
    }

    /* JADX INFO: renamed from: B */
    public ColorStateList m29233B() {
        return this.f26021b.f26046e;
    }

    /* JADX INFO: renamed from: C */
    public float m29234C() {
        return this.f26021b.f26053l;
    }

    /* JADX INFO: renamed from: D */
    public float m29235D() {
        return this.f26021b.f26056o;
    }

    /* JADX INFO: renamed from: E */
    public int m29236E() {
        c cVar = this.f26021b;
        return (int) (((double) cVar.f26061t) * Math.sin(Math.toRadians(cVar.f26062u)));
    }

    /* JADX INFO: renamed from: F */
    public int m29237F() {
        c cVar = this.f26021b;
        return (int) (((double) cVar.f26061t) * Math.cos(Math.toRadians(cVar.f26062u)));
    }

    /* JADX INFO: renamed from: G */
    public C6675l m29238G() {
        return this.f26021b.f26042a;
    }

    /* JADX INFO: renamed from: I */
    public float m29239I() {
        float[] fArr = this.f26017I;
        return fArr != null ? fArr[3] : this.f26021b.f26042a.m29295r().mo29192a(m29263x());
    }

    /* JADX INFO: renamed from: J */
    public float m29240J() {
        float[] fArr = this.f26017I;
        return fArr != null ? fArr[0] : this.f26021b.f26042a.m29297t().mo29192a(m29263x());
    }

    /* JADX INFO: renamed from: K */
    public float m29241K() {
        return this.f26021b.f26058q;
    }

    /* JADX INFO: renamed from: L */
    public float m29242L() {
        return m29232A() + m29241K();
    }

    /* JADX INFO: renamed from: P */
    public void m29243P(Context context) {
        this.f26021b.f26044c = new C2979a(context);
        m29226p0();
    }

    /* JADX INFO: renamed from: R */
    public boolean m29244R() {
        C2979a c2979a = this.f26021b.f26044c;
        return c2979a != null && c2979a.m11505d();
    }

    /* JADX INFO: renamed from: S */
    public boolean m29245S() {
        if (this.f26021b.f26042a.m29299v(m29263x())) {
            return true;
        }
        float[] fArr = this.f26017I;
        return fArr != null && AbstractC3223a.m12514a(fArr) && this.f26021b.f26042a.m29298u();
    }

    /* JADX INFO: renamed from: W */
    public boolean m29246W() {
        if (m29245S()) {
            return false;
        }
        this.f26028o.isConvex();
        return false;
    }

    /* JADX INFO: renamed from: X */
    public void m29247X(InterfaceC6667d interfaceC6667d) {
        setShapeAppearanceModel(this.f26021b.f26042a.m29302y(interfaceC6667d));
    }

    /* JADX INFO: renamed from: Y */
    public void m29248Y(C4056l c4056l) {
        if (this.f26015G == c4056l) {
            return;
        }
        this.f26015G = c4056l;
        int i10 = 0;
        while (true) {
            C4055k[] c4055kArr = this.f26016H;
            if (i10 >= c4055kArr.length) {
                m29220m0(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (c4055kArr[i10] == null) {
                    c4055kArr[i10] = new C4055k(this, f26008O[i10]);
                }
                this.f26016H[i10].m18341p(new C4056l().m18348f(c4056l.m18344a()).m18350h(c4056l.m18346c()));
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m29249Z(float f10) {
        c cVar = this.f26021b;
        if (cVar.f26057p != f10) {
            cVar.f26057p = f10;
            m29226p0();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m29250a0(ColorStateList colorStateList) {
        c cVar = this.f26021b;
        if (cVar.f26046e != colorStateList) {
            cVar.f26046e = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m29251b0(float f10) {
        c cVar = this.f26021b;
        if (cVar.f26053l != f10) {
            cVar.f26053l = f10;
            this.f26025f = true;
            this.f26026i = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m29252c0(d dVar) {
        this.f26019K = dVar;
    }

    /* JADX INFO: renamed from: d0 */
    public void m29253d0(int i10, int i11, int i12, int i13) {
        c cVar = this.f26021b;
        if (cVar.f26051j == null) {
            cVar.f26051j = new Rect();
        }
        this.f26021b.f26051j.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f26034u.setColorFilter(this.f26039z);
        int alpha = this.f26034u.getAlpha();
        this.f26034u.setAlpha(m29205U(alpha, this.f26021b.f26055n));
        this.f26035v.setColorFilter(this.f26009A);
        this.f26035v.setStrokeWidth(this.f26021b.f26054m);
        int alpha2 = this.f26035v.getAlpha();
        this.f26035v.setAlpha(m29205U(alpha2, this.f26021b.f26055n));
        if (m29201N()) {
            if (this.f26025f) {
                m29216k(m29263x(), this.f26028o);
                this.f26025f = false;
            }
            m29204T(canvas);
            m29229t(canvas);
        }
        if (m29202O()) {
            if (this.f26026i) {
                m29221n();
                this.f26026i = false;
            }
            mo23490w(canvas);
        }
        this.f26034u.setAlpha(alpha);
        this.f26035v.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m29254e0(float f10) {
        c cVar = this.f26021b;
        if (cVar.f26056o != f10) {
            cVar.f26056o = f10;
            m29226p0();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m29255f0(C6680q c6680q) {
        c cVar = this.f26021b;
        if (cVar.f26043b != c6680q) {
            cVar.f26043b = c6680q;
            m29220m0(getState(), true);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m29256g0(float f10, int i10) {
        m29259j0(f10);
        m29258i0(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f26021b.f26055n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f26021b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f26021b.f26059r == 2) {
            return;
        }
        RectF rectFM29263x = m29263x();
        if (rectFM29263x.isEmpty()) {
            return;
        }
        float fM29219m = m29219m(rectFM29263x, this.f26021b.f26042a, this.f26017I);
        if (fM29219m >= 0.0f) {
            outline.setRoundRect(getBounds(), fM29219m * this.f26021b.f26053l);
            return;
        }
        if (this.f26025f) {
            m29216k(rectFM29263x, this.f26028o);
            this.f26025f = false;
        }
        AbstractC5211a.m23124i(outline, this.f26028o);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f26021b.f26051j;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f26032s.set(getBounds());
        m29216k(m29263x(), this.f26028o);
        this.f26033t.setPath(this.f26028o, this.f26032s);
        this.f26032s.op(this.f26033t, Region.Op.DIFFERENCE);
        return this.f26032s;
    }

    /* JADX INFO: renamed from: h0 */
    public void m29257h0(float f10, ColorStateList colorStateList) {
        m29259j0(f10);
        m29258i0(colorStateList);
    }

    /* JADX INFO: renamed from: i0 */
    public void m29258i0(ColorStateList colorStateList) {
        c cVar = this.f26021b;
        if (cVar.f26047f != colorStateList) {
            cVar.f26047f = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f26025f = true;
        this.f26026i = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f26021b.f26049h;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f26021b.f26048g;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f26021b.f26047f;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f26021b.f26046e;
        if (colorStateList4 != null && colorStateList4.isStateful()) {
            return true;
        }
        C6680q c6680q = this.f26021b.f26043b;
        return c6680q != null && c6680q.m29416f();
    }

    /* JADX INFO: renamed from: j0 */
    public void m29259j0(float f10) {
        this.f26021b.f26054m = f10;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    protected final void m29260l(RectF rectF, Path path) {
        C6676m c6676m = this.f26038y;
        c cVar = this.f26021b;
        c6676m.m29349d(cVar.f26042a, this.f26017I, cVar.f26053l, rectF, this.f26037x, path);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f26021b = new c(this.f26021b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f26025f = true;
        this.f26026i = true;
        super.onBoundsChange(rect);
        if (this.f26021b.f26043b != null && !rect.isEmpty()) {
            m29220m0(getState(), this.f26013E);
        }
        this.f26013E = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C5223i.b
    protected boolean onStateChange(int[] iArr) {
        if (this.f26021b.f26043b != null) {
            m29218l0(iArr);
        }
        boolean z10 = m29217k0(iArr) || m29224o0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    /* JADX INFO: renamed from: q */
    protected int m29261q(int i10) {
        float fM29242L = m29242L() + m29235D();
        C2979a c2979a = this.f26021b.f26044c;
        return c2979a != null ? c2979a.m11504c(i10, fM29242L) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f26021b;
        if (cVar.f26055n != i10) {
            cVar.f26055n = i10;
            m29203Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f26021b.f26045d = colorFilter;
        m29203Q();
    }

    @Override // p395g5.InterfaceC6678o
    public void setShapeAppearanceModel(C6675l c6675l) {
        c cVar = this.f26021b;
        cVar.f26042a = c6675l;
        cVar.f26043b = null;
        this.f26017I = null;
        this.f26018J = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f26021b.f26049h = colorStateList;
        m29224o0();
        m29203Q();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f26021b;
        if (cVar.f26050i != mode) {
            cVar.f26050i = mode;
            m29224o0();
            m29203Q();
        }
    }

    /* JADX INFO: renamed from: u */
    protected void m29262u(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m29230v(canvas, paint, path, this.f26021b.f26042a, this.f26017I, rectF);
    }

    /* JADX INFO: renamed from: w */
    protected void mo23490w(Canvas canvas) {
        m29230v(canvas, this.f26035v, this.f26029p, this.f26014F, this.f26018J, m29231y());
    }

    /* JADX INFO: renamed from: x */
    protected RectF m29263x() {
        this.f26030q.set(getBounds());
        return this.f26030q;
    }

    /* JADX INFO: renamed from: z */
    public float m29264z() {
        float[] fArr = this.f26017I;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFM29263x = m29263x();
        return (((this.f26038y.m29350f(3, m29238G()).mo29192a(rectFM29263x) + this.f26038y.m29350f(2, m29238G()).mo29192a(rectFM29263x)) - this.f26038y.m29350f(1, m29238G()).mo29192a(rectFM29263x)) - this.f26038y.m29350f(0, m29238G()).mo29192a(rectFM29263x)) / 2.0f;
    }

    public C6671h(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(C6675l.m29282e(context, attributeSet, i10, i11).m29325m());
    }

    public C6671h(C6675l c6675l) {
        this(new c(c6675l, null));
    }

    protected C6671h(c cVar) {
        C6676m c6676m;
        this.f26020a = new a();
        this.f26022c = new C6677n.g[4];
        this.f26023d = new C6677n.g[4];
        this.f26024e = new BitSet(8);
        this.f26027n = new Matrix();
        this.f26028o = new Path();
        this.f26029p = new Path();
        this.f26030q = new RectF();
        this.f26031r = new RectF();
        this.f26032s = new Region();
        this.f26033t = new Region();
        Paint paint = new Paint(1);
        this.f26034u = paint;
        Paint paint2 = new Paint(1);
        this.f26035v = paint2;
        this.f26036w = new C6479a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c6676m = C6676m.m29345j();
        } else {
            c6676m = new C6676m();
        }
        this.f26038y = c6676m;
        this.f26011C = new RectF();
        this.f26012D = true;
        this.f26013E = true;
        this.f26016H = new C4055k[4];
        this.f26021b = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m29224o0();
        m29217k0(getState());
        this.f26037x = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: g5.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        C6675l f26042a;

        /* JADX INFO: renamed from: b */
        C6680q f26043b;

        /* JADX INFO: renamed from: c */
        C2979a f26044c;

        /* JADX INFO: renamed from: d */
        ColorFilter f26045d;

        /* JADX INFO: renamed from: e */
        ColorStateList f26046e;

        /* JADX INFO: renamed from: f */
        ColorStateList f26047f;

        /* JADX INFO: renamed from: g */
        ColorStateList f26048g;

        /* JADX INFO: renamed from: h */
        ColorStateList f26049h;

        /* JADX INFO: renamed from: i */
        PorterDuff.Mode f26050i;

        /* JADX INFO: renamed from: j */
        Rect f26051j;

        /* JADX INFO: renamed from: k */
        float f26052k;

        /* JADX INFO: renamed from: l */
        float f26053l;

        /* JADX INFO: renamed from: m */
        float f26054m;

        /* JADX INFO: renamed from: n */
        int f26055n;

        /* JADX INFO: renamed from: o */
        float f26056o;

        /* JADX INFO: renamed from: p */
        float f26057p;

        /* JADX INFO: renamed from: q */
        float f26058q;

        /* JADX INFO: renamed from: r */
        int f26059r;

        /* JADX INFO: renamed from: s */
        int f26060s;

        /* JADX INFO: renamed from: t */
        int f26061t;

        /* JADX INFO: renamed from: u */
        int f26062u;

        /* JADX INFO: renamed from: v */
        boolean f26063v;

        /* JADX INFO: renamed from: w */
        Paint.Style f26064w;

        public c(C6675l c6675l, C2979a c2979a) {
            this.f26046e = null;
            this.f26047f = null;
            this.f26048g = null;
            this.f26049h = null;
            this.f26050i = PorterDuff.Mode.SRC_IN;
            this.f26051j = null;
            this.f26052k = 1.0f;
            this.f26053l = 1.0f;
            this.f26055n = JfifUtil.MARKER_FIRST_BYTE;
            this.f26056o = 0.0f;
            this.f26057p = 0.0f;
            this.f26058q = 0.0f;
            this.f26059r = 0;
            this.f26060s = 0;
            this.f26061t = 0;
            this.f26062u = 0;
            this.f26063v = false;
            this.f26064w = Paint.Style.FILL_AND_STROKE;
            this.f26042a = c6675l;
            this.f26044c = c2979a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C6671h c6671h = new C6671h(this);
            c6671h.f26025f = true;
            c6671h.f26026i = true;
            return c6671h;
        }

        public c(c cVar) {
            this.f26046e = null;
            this.f26047f = null;
            this.f26048g = null;
            this.f26049h = null;
            this.f26050i = PorterDuff.Mode.SRC_IN;
            this.f26051j = null;
            this.f26052k = 1.0f;
            this.f26053l = 1.0f;
            this.f26055n = JfifUtil.MARKER_FIRST_BYTE;
            this.f26056o = 0.0f;
            this.f26057p = 0.0f;
            this.f26058q = 0.0f;
            this.f26059r = 0;
            this.f26060s = 0;
            this.f26061t = 0;
            this.f26062u = 0;
            this.f26063v = false;
            this.f26064w = Paint.Style.FILL_AND_STROKE;
            this.f26042a = cVar.f26042a;
            this.f26043b = cVar.f26043b;
            this.f26044c = cVar.f26044c;
            this.f26054m = cVar.f26054m;
            this.f26045d = cVar.f26045d;
            this.f26046e = cVar.f26046e;
            this.f26047f = cVar.f26047f;
            this.f26050i = cVar.f26050i;
            this.f26049h = cVar.f26049h;
            this.f26055n = cVar.f26055n;
            this.f26052k = cVar.f26052k;
            this.f26061t = cVar.f26061t;
            this.f26059r = cVar.f26059r;
            this.f26063v = cVar.f26063v;
            this.f26053l = cVar.f26053l;
            this.f26056o = cVar.f26056o;
            this.f26057p = cVar.f26057p;
            this.f26058q = cVar.f26058q;
            this.f26060s = cVar.f26060s;
            this.f26062u = cVar.f26062u;
            this.f26048g = cVar.f26048g;
            this.f26064w = cVar.f26064w;
            if (cVar.f26051j != null) {
                this.f26051j = new Rect(cVar.f26051j);
            }
        }
    }
}
