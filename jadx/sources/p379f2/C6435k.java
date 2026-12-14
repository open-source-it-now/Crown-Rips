package p379f2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.imageutils.JfifUtil;
import java.util.Arrays;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: f2.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6435k extends Drawable implements InterfaceC6433i {

    /* JADX INFO: renamed from: c */
    float[] f24809c;

    /* JADX INFO: renamed from: a */
    private final float[] f24807a = new float[8];

    /* JADX INFO: renamed from: b */
    final float[] f24808b = new float[8];

    /* JADX INFO: renamed from: d */
    final Paint f24810d = new Paint(1);

    /* JADX INFO: renamed from: e */
    private boolean f24811e = false;

    /* JADX INFO: renamed from: f */
    private float f24812f = 0.0f;

    /* JADX INFO: renamed from: i */
    private float f24813i = 0.0f;

    /* JADX INFO: renamed from: n */
    private int f24814n = 0;

    /* JADX INFO: renamed from: o */
    private boolean f24815o = false;

    /* JADX INFO: renamed from: p */
    private boolean f24816p = false;

    /* JADX INFO: renamed from: q */
    final Path f24817q = new Path();

    /* JADX INFO: renamed from: r */
    final Path f24818r = new Path();

    /* JADX INFO: renamed from: s */
    private int f24819s = 0;

    /* JADX INFO: renamed from: t */
    private final RectF f24820t = new RectF();

    /* JADX INFO: renamed from: u */
    private int f24821u = JfifUtil.MARKER_FIRST_BYTE;

    public C6435k(int i10) {
        m27445f(i10);
    }

    /* JADX INFO: renamed from: c */
    public static C6435k m27442c(ColorDrawable colorDrawable) {
        return new C6435k(colorDrawable.getColor());
    }

    /* JADX INFO: renamed from: g */
    private void m27443g() {
        float[] fArr;
        float[] fArr2;
        this.f24817q.reset();
        this.f24818r.reset();
        this.f24820t.set(getBounds());
        RectF rectF = this.f24820t;
        float f10 = this.f24812f;
        rectF.inset(f10 / 2.0f, f10 / 2.0f);
        int i10 = 0;
        if (this.f24811e) {
            this.f24818r.addCircle(this.f24820t.centerX(), this.f24820t.centerY(), Math.min(this.f24820t.width(), this.f24820t.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i11 = 0;
            while (true) {
                fArr = this.f24808b;
                if (i11 >= fArr.length) {
                    break;
                }
                fArr[i11] = (this.f24807a[i11] + this.f24813i) - (this.f24812f / 2.0f);
                i11++;
            }
            this.f24818r.addRoundRect(this.f24820t, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f24820t;
        float f11 = this.f24812f;
        rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
        float f12 = this.f24813i + (this.f24815o ? this.f24812f : 0.0f);
        this.f24820t.inset(f12, f12);
        if (this.f24811e) {
            this.f24817q.addCircle(this.f24820t.centerX(), this.f24820t.centerY(), Math.min(this.f24820t.width(), this.f24820t.height()) / 2.0f, Path.Direction.CW);
        } else if (this.f24815o) {
            if (this.f24809c == null) {
                this.f24809c = new float[8];
            }
            while (true) {
                fArr2 = this.f24809c;
                if (i10 >= fArr2.length) {
                    break;
                }
                fArr2[i10] = this.f24807a[i10] - this.f24812f;
                i10++;
            }
            this.f24817q.addRoundRect(this.f24820t, fArr2, Path.Direction.CW);
        } else {
            this.f24817q.addRoundRect(this.f24820t, this.f24807a, Path.Direction.CW);
        }
        float f13 = -f12;
        this.f24820t.inset(f13, f13);
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: a */
    public void mo27430a(int i10, float f10) {
        if (this.f24814n != i10) {
            this.f24814n = i10;
            invalidateSelf();
        }
        if (this.f24812f != f10) {
            this.f24812f = f10;
            m27443g();
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m27444d() {
        return this.f24816p;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f24810d.setColor(C6429e.m27410c(this.f24819s, this.f24821u));
        this.f24810d.setStyle(Paint.Style.FILL);
        this.f24810d.setFilterBitmap(m27444d());
        canvas.drawPath(this.f24817q, this.f24810d);
        if (this.f24812f != 0.0f) {
            this.f24810d.setColor(C6429e.m27410c(this.f24814n, this.f24821u));
            this.f24810d.setStyle(Paint.Style.STROKE);
            this.f24810d.setStrokeWidth(this.f24812f);
            canvas.drawPath(this.f24818r, this.f24810d);
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: e */
    public void mo27432e(boolean z10) {
        this.f24811e = z10;
        m27443g();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: f */
    public void m27445f(int i10) {
        if (this.f24819s != i10) {
            this.f24819s = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f24821u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return C6429e.m27409b(C6429e.m27410c(this.f24819s, this.f24821u));
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: h */
    public void mo27433h(boolean z10) {
        if (this.f24816p != z10) {
            this.f24816p = z10;
            invalidateSelf();
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: j */
    public void mo27434j(boolean z10) {
        if (this.f24815o != z10) {
            this.f24815o = z10;
            m27443g();
            invalidateSelf();
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: o */
    public void mo27435o(float f10) {
        if (this.f24813i != f10) {
            this.f24813i = f10;
            m27443g();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m27443g();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: r */
    public void mo27436r(float f10) {
        AbstractC0924k.m3498c(f10 >= 0.0f, "radius should be non negative");
        Arrays.fill(this.f24807a, f10);
        m27443g();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f24821u) {
            this.f24821u = i10;
            invalidateSelf();
        }
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: t */
    public void mo27437t(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f24807a, 0.0f);
        } else {
            AbstractC0924k.m3498c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f24807a, 0, 8);
        }
        m27443g();
        invalidateSelf();
    }

    @Override // p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: b */
    public void mo27431b(boolean z10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
