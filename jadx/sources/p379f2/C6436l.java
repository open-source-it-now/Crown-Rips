package p379f2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: f2.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6436l extends C6431g implements InterfaceC6433i {

    /* JADX INFO: renamed from: A */
    private final RectF f24822A;

    /* JADX INFO: renamed from: e */
    b f24823e;

    /* JADX INFO: renamed from: f */
    private final RectF f24824f;

    /* JADX INFO: renamed from: i */
    private RectF f24825i;

    /* JADX INFO: renamed from: n */
    private Matrix f24826n;

    /* JADX INFO: renamed from: o */
    private final float[] f24827o;

    /* JADX INFO: renamed from: p */
    final float[] f24828p;

    /* JADX INFO: renamed from: q */
    final Paint f24829q;

    /* JADX INFO: renamed from: r */
    private boolean f24830r;

    /* JADX INFO: renamed from: s */
    private float f24831s;

    /* JADX INFO: renamed from: t */
    private int f24832t;

    /* JADX INFO: renamed from: u */
    private int f24833u;

    /* JADX INFO: renamed from: v */
    private float f24834v;

    /* JADX INFO: renamed from: w */
    private boolean f24835w;

    /* JADX INFO: renamed from: x */
    private boolean f24836x;

    /* JADX INFO: renamed from: y */
    private final Path f24837y;

    /* JADX INFO: renamed from: z */
    private final Path f24838z;

    /* JADX INFO: renamed from: f2.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24839a;

        static {
            int[] iArr = new int[b.values().length];
            f24839a = iArr;
            try {
                iArr[b.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24839a[b.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: f2.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        OVERLAY_COLOR,
        CLIPPING
    }

    public C6436l(Drawable drawable) {
        super((Drawable) AbstractC0924k.m3502g(drawable));
        this.f24823e = b.OVERLAY_COLOR;
        this.f24824f = new RectF();
        this.f24827o = new float[8];
        this.f24828p = new float[8];
        this.f24829q = new Paint(1);
        this.f24830r = false;
        this.f24831s = 0.0f;
        this.f24832t = 0;
        this.f24833u = 0;
        this.f24834v = 0.0f;
        this.f24835w = false;
        this.f24836x = false;
        this.f24837y = new Path();
        this.f24838z = new Path();
        this.f24822A = new RectF();
    }

    /* JADX INFO: renamed from: z */
    private void m27446z() {
        float[] fArr;
        this.f24837y.reset();
        this.f24838z.reset();
        this.f24822A.set(getBounds());
        RectF rectF = this.f24822A;
        float f10 = this.f24834v;
        rectF.inset(f10, f10);
        if (this.f24823e == b.OVERLAY_COLOR) {
            this.f24837y.addRect(this.f24822A, Path.Direction.CW);
        }
        if (this.f24830r) {
            this.f24837y.addCircle(this.f24822A.centerX(), this.f24822A.centerY(), Math.min(this.f24822A.width(), this.f24822A.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.f24837y.addRoundRect(this.f24822A, this.f24827o, Path.Direction.CW);
        }
        RectF rectF2 = this.f24822A;
        float f11 = this.f24834v;
        rectF2.inset(-f11, -f11);
        RectF rectF3 = this.f24822A;
        float f12 = this.f24831s;
        rectF3.inset(f12 / 2.0f, f12 / 2.0f);
        if (this.f24830r) {
            this.f24838z.addCircle(this.f24822A.centerX(), this.f24822A.centerY(), Math.min(this.f24822A.width(), this.f24822A.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i10 = 0;
            while (true) {
                fArr = this.f24828p;
                if (i10 >= fArr.length) {
                    break;
                }
                fArr[i10] = (this.f24827o[i10] + this.f24834v) - (this.f24831s / 2.0f);
                i10++;
            }
            this.f24838z.addRoundRect(this.f24822A, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.f24822A;
        float f13 = this.f24831s;
        rectF4.inset((-f13) / 2.0f, (-f13) / 2.0f);
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: a */
    public void mo27430a(int i10, float f10) {
        this.f24832t = i10;
        this.f24831s = f10;
        m27446z();
        invalidateSelf();
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f24824f.set(getBounds());
        int i10 = a.f24839a[this.f24823e.ordinal()];
        if (i10 == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.f24837y);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i10 == 2) {
            if (this.f24835w) {
                RectF rectF = this.f24825i;
                if (rectF == null) {
                    this.f24825i = new RectF(this.f24824f);
                    this.f24826n = new Matrix();
                } else {
                    rectF.set(this.f24824f);
                }
                RectF rectF2 = this.f24825i;
                float f10 = this.f24831s;
                rectF2.inset(f10, f10);
                Matrix matrix = this.f24826n;
                if (matrix != null) {
                    matrix.setRectToRect(this.f24824f, this.f24825i, Matrix.ScaleToFit.FILL);
                }
                int iSave2 = canvas.save();
                canvas.clipRect(this.f24824f);
                canvas.concat(this.f24826n);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.f24829q.setStyle(Paint.Style.FILL);
            this.f24829q.setColor(this.f24833u);
            this.f24829q.setStrokeWidth(0.0f);
            this.f24829q.setFilterBitmap(m27447x());
            this.f24837y.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f24837y, this.f24829q);
            if (this.f24830r) {
                float fWidth = ((this.f24824f.width() - this.f24824f.height()) + this.f24831s) / 2.0f;
                float fHeight = ((this.f24824f.height() - this.f24824f.width()) + this.f24831s) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f24824f;
                    float f11 = rectF3.left;
                    canvas.drawRect(f11, rectF3.top, f11 + fWidth, rectF3.bottom, this.f24829q);
                    RectF rectF4 = this.f24824f;
                    float f12 = rectF4.right;
                    canvas.drawRect(f12 - fWidth, rectF4.top, f12, rectF4.bottom, this.f24829q);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f24824f;
                    float f13 = rectF5.left;
                    float f14 = rectF5.top;
                    canvas.drawRect(f13, f14, rectF5.right, f14 + fHeight, this.f24829q);
                    RectF rectF6 = this.f24824f;
                    float f15 = rectF6.left;
                    float f16 = rectF6.bottom;
                    canvas.drawRect(f15, f16 - fHeight, rectF6.right, f16, this.f24829q);
                }
            }
        }
        if (this.f24832t != 0) {
            this.f24829q.setStyle(Paint.Style.STROKE);
            this.f24829q.setColor(this.f24832t);
            this.f24829q.setStrokeWidth(this.f24831s);
            this.f24837y.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f24838z, this.f24829q);
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: e */
    public void mo27432e(boolean z10) {
        this.f24830r = z10;
        m27446z();
        invalidateSelf();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: h */
    public void mo27433h(boolean z10) {
        if (this.f24836x != z10) {
            this.f24836x = z10;
            invalidateSelf();
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: j */
    public void mo27434j(boolean z10) {
        this.f24835w = z10;
        m27446z();
        invalidateSelf();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: o */
    public void mo27435o(float f10) {
        this.f24834v = f10;
        m27446z();
        invalidateSelf();
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m27446z();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: r */
    public void mo27436r(float f10) {
        Arrays.fill(this.f24827o, f10);
        m27446z();
        invalidateSelf();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: t */
    public void mo27437t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f24827o, 0.0f);
        } else {
            AbstractC0924k.m3498c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f24827o, 0, 8);
        }
        m27446z();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: x */
    public boolean m27447x() {
        return this.f24836x;
    }

    /* JADX INFO: renamed from: y */
    public void m27448y(int i10) {
        this.f24833u = i10;
        invalidateSelf();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: b */
    public void mo27431b(boolean z10) {
    }
}
