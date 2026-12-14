package p379f2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;
import p291Y2.C2918b;

/* JADX INFO: renamed from: f2.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6434j extends AbstractC6437m {

    /* JADX INFO: renamed from: P */
    private static boolean f24800P = false;

    /* JADX INFO: renamed from: J */
    private final Paint f24801J;

    /* JADX INFO: renamed from: K */
    private final Paint f24802K;

    /* JADX INFO: renamed from: L */
    private final Bitmap f24803L;

    /* JADX INFO: renamed from: M */
    private WeakReference f24804M;

    /* JADX INFO: renamed from: N */
    private boolean f24805N;

    /* JADX INFO: renamed from: O */
    private RectF f24806O;

    public C6434j(Resources resources, Bitmap bitmap, Paint paint, boolean z10) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f24801J = paint2;
        Paint paint3 = new Paint(1);
        this.f24802K = paint3;
        this.f24806O = null;
        this.f24803L = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        this.f24805N = z10;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m27438m() {
        return f24800P;
    }

    /* JADX INFO: renamed from: n */
    private void m27439n() {
        Shader shader;
        WeakReference weakReference = this.f24804M;
        if (weakReference == null || weakReference.get() != this.f24803L) {
            this.f24804M = new WeakReference(this.f24803L);
            if (this.f24803L != null) {
                Paint paint = this.f24801J;
                Bitmap bitmap = this.f24803L;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f24857f = true;
            }
        }
        if (this.f24857f && (shader = this.f24801J.getShader()) != null) {
            shader.setLocalMatrix(this.f24846D);
            this.f24857f = false;
        }
        this.f24801J.setFilterBitmap(m27451f());
    }

    @Override // p379f2.AbstractC6437m, p379f2.InterfaceC6433i
    /* JADX INFO: renamed from: b */
    public void mo27431b(boolean z10) {
        this.f24805N = z10;
    }

    @Override // p379f2.AbstractC6437m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("RoundedBitmapDrawable#draw");
        }
        if (!mo27440i()) {
            super.draw(canvas);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
                return;
            }
            return;
        }
        mo27441l();
        m27452k();
        m27439n();
        int iSave = canvas.save();
        canvas.concat(this.f24843A);
        if (this.f24805N || this.f24806O == null) {
            canvas.drawPath(this.f24856e, this.f24801J);
        } else {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f24806O);
            canvas.drawPath(this.f24856e, this.f24801J);
            canvas.restoreToCount(iSave2);
        }
        float f10 = this.f24855d;
        if (f10 > 0.0f) {
            this.f24802K.setStrokeWidth(f10);
            this.f24802K.setColor(C6429e.m27410c(this.f24858i, this.f24801J.getAlpha()));
            canvas.drawPath(this.f24859n, this.f24802K);
        }
        canvas.restoreToCount(iSave);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    @Override // p379f2.AbstractC6437m
    /* JADX INFO: renamed from: i */
    boolean mo27440i() {
        return super.mo27440i() && this.f24803L != null;
    }

    @Override // p379f2.AbstractC6437m
    /* JADX INFO: renamed from: l */
    protected void mo27441l() {
        super.mo27441l();
        if (this.f24805N) {
            return;
        }
        if (this.f24806O == null) {
            this.f24806O = new RectF();
        }
        this.f24846D.mapRect(this.f24806O, this.f24865t);
    }

    @Override // p379f2.AbstractC6437m, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        super.setAlpha(i10);
        if (i10 != this.f24801J.getAlpha()) {
            this.f24801J.setAlpha(i10);
            super.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // p379f2.AbstractC6437m, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f24801J.setColorFilter(colorFilter);
    }
}
