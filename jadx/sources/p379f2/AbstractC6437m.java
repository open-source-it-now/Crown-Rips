package p379f2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import p098I1.AbstractC0924k;
import p291Y2.C2918b;

/* JADX INFO: renamed from: f2.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6437m extends Drawable implements InterfaceC6433i, InterfaceC6421C {

    /* JADX INFO: renamed from: B */
    Matrix f24844B;

    /* JADX INFO: renamed from: C */
    Matrix f24845C;

    /* JADX INFO: renamed from: I */
    private InterfaceC6422D f24851I;

    /* JADX INFO: renamed from: a */
    private final Drawable f24852a;

    /* JADX INFO: renamed from: q */
    float[] f24862q;

    /* JADX INFO: renamed from: v */
    RectF f24867v;

    /* JADX INFO: renamed from: b */
    protected boolean f24853b = false;

    /* JADX INFO: renamed from: c */
    protected boolean f24854c = false;

    /* JADX INFO: renamed from: d */
    protected float f24855d = 0.0f;

    /* JADX INFO: renamed from: e */
    protected final Path f24856e = new Path();

    /* JADX INFO: renamed from: f */
    protected boolean f24857f = true;

    /* JADX INFO: renamed from: i */
    protected int f24858i = 0;

    /* JADX INFO: renamed from: n */
    protected final Path f24859n = new Path();

    /* JADX INFO: renamed from: o */
    private final float[] f24860o = new float[8];

    /* JADX INFO: renamed from: p */
    final float[] f24861p = new float[8];

    /* JADX INFO: renamed from: r */
    final RectF f24863r = new RectF();

    /* JADX INFO: renamed from: s */
    final RectF f24864s = new RectF();

    /* JADX INFO: renamed from: t */
    final RectF f24865t = new RectF();

    /* JADX INFO: renamed from: u */
    final RectF f24866u = new RectF();

    /* JADX INFO: renamed from: w */
    final Matrix f24868w = new Matrix();

    /* JADX INFO: renamed from: x */
    final Matrix f24869x = new Matrix();

    /* JADX INFO: renamed from: y */
    final Matrix f24870y = new Matrix();

    /* JADX INFO: renamed from: z */
    final Matrix f24871z = new Matrix();

    /* JADX INFO: renamed from: A */
    final Matrix f24843A = new Matrix();

    /* JADX INFO: renamed from: D */
    final Matrix f24846D = new Matrix();

    /* JADX INFO: renamed from: E */
    private float f24847E = 0.0f;

    /* JADX INFO: renamed from: F */
    private boolean f24848F = false;

    /* JADX INFO: renamed from: G */
    private boolean f24849G = false;

    /* JADX INFO: renamed from: H */
    private boolean f24850H = true;

    AbstractC6437m(Drawable drawable) {
        this.f24852a = drawable;
    }

    /* JADX INFO: renamed from: c */
    private static Matrix m27449c(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        return new Matrix(matrix);
    }

    /* JADX INFO: renamed from: g */
    private static boolean m27450g(Matrix matrix, Matrix matrix2) {
        if (matrix == null && matrix2 == null) {
            return true;
        }
        if (matrix == null || matrix2 == null) {
            return false;
        }
        return matrix.equals(matrix2);
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: a */
    public void mo27430a(int i10, float f10) {
        if (this.f24858i == i10 && this.f24855d == f10) {
            return;
        }
        this.f24858i = i10;
        this.f24855d = f10;
        this.f24850H = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f24852a.clearColorFilter();
    }

    @Override // p379f2.InterfaceC6421C
    /* JADX INFO: renamed from: d */
    public void mo27390d(InterfaceC6422D interfaceC6422D) {
        this.f24851I = interfaceC6422D;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("RoundedDrawable#draw");
        }
        this.f24852a.draw(canvas);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: e */
    public void mo27432e(boolean z10) {
        this.f24853b = z10;
        this.f24850H = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: f */
    public boolean m27451f() {
        return this.f24849G;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f24852a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f24852a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f24852a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f24852a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f24852a.getOpacity();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: h */
    public void mo27433h(boolean z10) {
        if (this.f24849G != z10) {
            this.f24849G = z10;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: i */
    boolean mo27440i() {
        return this.f24853b || this.f24854c || this.f24855d > 0.0f;
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: j */
    public void mo27434j(boolean z10) {
        if (this.f24848F != z10) {
            this.f24848F = z10;
            this.f24850H = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: k */
    protected void m27452k() {
        float[] fArr;
        if (this.f24850H) {
            this.f24859n.reset();
            RectF rectF = this.f24863r;
            float f10 = this.f24855d;
            rectF.inset(f10 / 2.0f, f10 / 2.0f);
            if (this.f24853b) {
                this.f24859n.addCircle(this.f24863r.centerX(), this.f24863r.centerY(), Math.min(this.f24863r.width(), this.f24863r.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i10 = 0;
                while (true) {
                    fArr = this.f24861p;
                    if (i10 >= fArr.length) {
                        break;
                    }
                    fArr[i10] = (this.f24860o[i10] + this.f24847E) - (this.f24855d / 2.0f);
                    i10++;
                }
                this.f24859n.addRoundRect(this.f24863r, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.f24863r;
            float f11 = this.f24855d;
            rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
            this.f24856e.reset();
            float f12 = this.f24847E + (this.f24848F ? this.f24855d : 0.0f);
            this.f24863r.inset(f12, f12);
            if (this.f24853b) {
                this.f24856e.addCircle(this.f24863r.centerX(), this.f24863r.centerY(), Math.min(this.f24863r.width(), this.f24863r.height()) / 2.0f, Path.Direction.CW);
            } else if (this.f24848F) {
                if (this.f24862q == null) {
                    this.f24862q = new float[8];
                }
                for (int i11 = 0; i11 < this.f24861p.length; i11++) {
                    this.f24862q[i11] = this.f24860o[i11] - this.f24855d;
                }
                this.f24856e.addRoundRect(this.f24863r, this.f24862q, Path.Direction.CW);
            } else {
                this.f24856e.addRoundRect(this.f24863r, this.f24860o, Path.Direction.CW);
            }
            float f13 = -f12;
            this.f24863r.inset(f13, f13);
            this.f24856e.setFillType(Path.FillType.WINDING);
            this.f24850H = false;
        }
    }

    /* JADX INFO: renamed from: l */
    protected void mo27441l() {
        Matrix matrix;
        Matrix matrix2;
        InterfaceC6422D interfaceC6422D = this.f24851I;
        if (interfaceC6422D != null) {
            interfaceC6422D.mo27391g(this.f24870y);
            this.f24851I.mo27392n(this.f24863r);
        } else {
            this.f24870y.reset();
            this.f24863r.set(getBounds());
        }
        this.f24865t.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.f24866u.set(this.f24852a.getBounds());
        Matrix matrix3 = this.f24868w;
        RectF rectF = this.f24865t;
        RectF rectF2 = this.f24866u;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix3.setRectToRect(rectF, rectF2, scaleToFit);
        if (this.f24848F) {
            RectF rectF3 = this.f24867v;
            if (rectF3 == null) {
                this.f24867v = new RectF(this.f24863r);
            } else {
                rectF3.set(this.f24863r);
            }
            RectF rectF4 = this.f24867v;
            float f10 = this.f24855d;
            rectF4.inset(f10, f10);
            if (this.f24844B == null) {
                this.f24844B = new Matrix();
            }
            this.f24844B.setRectToRect(this.f24863r, this.f24867v, scaleToFit);
        } else {
            Matrix matrix4 = this.f24844B;
            if (matrix4 != null) {
                matrix4.reset();
            }
        }
        if (!this.f24870y.equals(this.f24871z) || !this.f24868w.equals(this.f24869x) || ((matrix2 = this.f24844B) != null && !m27450g(matrix2, this.f24845C))) {
            this.f24857f = true;
            this.f24870y.invert(this.f24843A);
            this.f24846D.set(this.f24870y);
            if (this.f24848F && (matrix = this.f24844B) != null) {
                this.f24846D.postConcat(matrix);
            }
            this.f24846D.preConcat(this.f24868w);
            this.f24871z.set(this.f24870y);
            this.f24869x.set(this.f24868w);
            if (this.f24848F) {
                Matrix matrix5 = this.f24845C;
                if (matrix5 == null) {
                    this.f24845C = m27449c(this.f24844B);
                } else {
                    matrix5.set(this.f24844B);
                }
            } else {
                Matrix matrix6 = this.f24845C;
                if (matrix6 != null) {
                    matrix6.reset();
                }
            }
        }
        if (this.f24863r.equals(this.f24864s)) {
            return;
        }
        this.f24850H = true;
        this.f24864s.set(this.f24863r);
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: o */
    public void mo27435o(float f10) {
        if (this.f24847E != f10) {
            this.f24847E = f10;
            this.f24850H = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f24852a.setBounds(rect);
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: r */
    public void mo27436r(float f10) {
        AbstractC0924k.m3504i(f10 >= 0.0f);
        Arrays.fill(this.f24860o, f10);
        this.f24854c = f10 != 0.0f;
        this.f24850H = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f24852a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i10, PorterDuff.Mode mode) {
        this.f24852a.setColorFilter(i10, mode);
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: t */
    public void mo27437t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f24860o, 0.0f);
            this.f24854c = false;
        } else {
            AbstractC0924k.m3498c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f24860o, 0, 8);
            this.f24854c = false;
            for (int i10 = 0; i10 < 8; i10++) {
                this.f24854c |= fArr[i10] > 0.0f;
            }
        }
        this.f24850H = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f24852a.setColorFilter(colorFilter);
    }

    /* JADX INFO: renamed from: b */
    public void mo27431b(boolean z10) {
    }
}
