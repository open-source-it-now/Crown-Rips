package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.facebook.imageutils.JfifUtil;
import p144M.AbstractC1455f;
import p401h0.C6699b;

/* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3877b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: i */
    private static final Interpolator f15654i = new LinearInterpolator();

    /* JADX INFO: renamed from: n */
    private static final Interpolator f15655n = new C6699b();

    /* JADX INFO: renamed from: o */
    private static final int[] f15656o = {-16777216};

    /* JADX INFO: renamed from: a */
    private final c f15657a;

    /* JADX INFO: renamed from: b */
    private float f15658b;

    /* JADX INFO: renamed from: c */
    private Resources f15659c;

    /* JADX INFO: renamed from: d */
    private Animator f15660d;

    /* JADX INFO: renamed from: e */
    float f15661e;

    /* JADX INFO: renamed from: f */
    boolean f15662f;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f15663a;

        a(c cVar) {
            this.f15663a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            C3877b.this.m17479n(fFloatValue, this.f15663a);
            C3877b.this.m17471b(fFloatValue, this.f15663a, false);
            C3877b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {

        /* JADX INFO: renamed from: a */
        final RectF f15667a = new RectF();

        /* JADX INFO: renamed from: b */
        final Paint f15668b;

        /* JADX INFO: renamed from: c */
        final Paint f15669c;

        /* JADX INFO: renamed from: d */
        final Paint f15670d;

        /* JADX INFO: renamed from: e */
        float f15671e;

        /* JADX INFO: renamed from: f */
        float f15672f;

        /* JADX INFO: renamed from: g */
        float f15673g;

        /* JADX INFO: renamed from: h */
        float f15674h;

        /* JADX INFO: renamed from: i */
        int[] f15675i;

        /* JADX INFO: renamed from: j */
        int f15676j;

        /* JADX INFO: renamed from: k */
        float f15677k;

        /* JADX INFO: renamed from: l */
        float f15678l;

        /* JADX INFO: renamed from: m */
        float f15679m;

        /* JADX INFO: renamed from: n */
        boolean f15680n;

        /* JADX INFO: renamed from: o */
        Path f15681o;

        /* JADX INFO: renamed from: p */
        float f15682p;

        /* JADX INFO: renamed from: q */
        float f15683q;

        /* JADX INFO: renamed from: r */
        int f15684r;

        /* JADX INFO: renamed from: s */
        int f15685s;

        /* JADX INFO: renamed from: t */
        int f15686t;

        /* JADX INFO: renamed from: u */
        int f15687u;

        c() {
            Paint paint = new Paint();
            this.f15668b = paint;
            Paint paint2 = new Paint();
            this.f15669c = paint2;
            Paint paint3 = new Paint();
            this.f15670d = paint3;
            this.f15671e = 0.0f;
            this.f15672f = 0.0f;
            this.f15673g = 0.0f;
            this.f15674h = 5.0f;
            this.f15682p = 1.0f;
            this.f15686t = JfifUtil.MARKER_FIRST_BYTE;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* JADX INFO: renamed from: A */
        void m17480A() {
            this.f15677k = this.f15671e;
            this.f15678l = this.f15672f;
            this.f15679m = this.f15673g;
        }

        /* JADX INFO: renamed from: a */
        void m17481a(Canvas canvas, Rect rect) {
            RectF rectF = this.f15667a;
            float f10 = this.f15683q;
            float fMin = (this.f15674h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f15684r * this.f15682p) / 2.0f, this.f15674h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.f15671e;
            float f12 = this.f15673g;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.f15672f + f12) * 360.0f) - f13;
            this.f15668b.setColor(this.f15687u);
            this.f15668b.setAlpha(this.f15686t);
            float f15 = this.f15674h / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f15670d);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.f15668b);
            m17482b(canvas, f13, f14, rectF);
        }

        /* JADX INFO: renamed from: b */
        void m17482b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f15680n) {
                Path path = this.f15681o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f15681o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f15684r * this.f15682p) / 2.0f;
                this.f15681o.moveTo(0.0f, 0.0f);
                this.f15681o.lineTo(this.f15684r * this.f15682p, 0.0f);
                Path path3 = this.f15681o;
                float f13 = this.f15684r;
                float f14 = this.f15682p;
                path3.lineTo((f13 * f14) / 2.0f, this.f15685s * f14);
                this.f15681o.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.f15674h / 2.0f));
                this.f15681o.close();
                this.f15669c.setColor(this.f15687u);
                this.f15669c.setAlpha(this.f15686t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f15681o, this.f15669c);
                canvas.restore();
            }
        }

        /* JADX INFO: renamed from: c */
        int m17483c() {
            return this.f15686t;
        }

        /* JADX INFO: renamed from: d */
        float m17484d() {
            return this.f15672f;
        }

        /* JADX INFO: renamed from: e */
        int m17485e() {
            return this.f15675i[m17486f()];
        }

        /* JADX INFO: renamed from: f */
        int m17486f() {
            return (this.f15676j + 1) % this.f15675i.length;
        }

        /* JADX INFO: renamed from: g */
        float m17487g() {
            return this.f15671e;
        }

        /* JADX INFO: renamed from: h */
        int m17488h() {
            return this.f15675i[this.f15676j];
        }

        /* JADX INFO: renamed from: i */
        float m17489i() {
            return this.f15678l;
        }

        /* JADX INFO: renamed from: j */
        float m17490j() {
            return this.f15679m;
        }

        /* JADX INFO: renamed from: k */
        float m17491k() {
            return this.f15677k;
        }

        /* JADX INFO: renamed from: l */
        void m17492l() {
            m17500t(m17486f());
        }

        /* JADX INFO: renamed from: m */
        void m17493m() {
            this.f15677k = 0.0f;
            this.f15678l = 0.0f;
            this.f15679m = 0.0f;
            m17505y(0.0f);
            m17502v(0.0f);
            m17503w(0.0f);
        }

        /* JADX INFO: renamed from: n */
        void m17494n(int i10) {
            this.f15686t = i10;
        }

        /* JADX INFO: renamed from: o */
        void m17495o(float f10, float f11) {
            this.f15684r = (int) f10;
            this.f15685s = (int) f11;
        }

        /* JADX INFO: renamed from: p */
        void m17496p(float f10) {
            if (f10 != this.f15682p) {
                this.f15682p = f10;
            }
        }

        /* JADX INFO: renamed from: q */
        void m17497q(float f10) {
            this.f15683q = f10;
        }

        /* JADX INFO: renamed from: r */
        void m17498r(int i10) {
            this.f15687u = i10;
        }

        /* JADX INFO: renamed from: s */
        void m17499s(ColorFilter colorFilter) {
            this.f15668b.setColorFilter(colorFilter);
        }

        /* JADX INFO: renamed from: t */
        void m17500t(int i10) {
            this.f15676j = i10;
            this.f15687u = this.f15675i[i10];
        }

        /* JADX INFO: renamed from: u */
        void m17501u(int[] iArr) {
            this.f15675i = iArr;
            m17500t(0);
        }

        /* JADX INFO: renamed from: v */
        void m17502v(float f10) {
            this.f15672f = f10;
        }

        /* JADX INFO: renamed from: w */
        void m17503w(float f10) {
            this.f15673g = f10;
        }

        /* JADX INFO: renamed from: x */
        void m17504x(boolean z10) {
            if (this.f15680n != z10) {
                this.f15680n = z10;
            }
        }

        /* JADX INFO: renamed from: y */
        void m17505y(float f10) {
            this.f15671e = f10;
        }

        /* JADX INFO: renamed from: z */
        void m17506z(float f10) {
            this.f15674h = f10;
            this.f15668b.setStrokeWidth(f10);
        }
    }

    public C3877b(Context context) {
        this.f15659c = ((Context) AbstractC1455f.m5377g(context)).getResources();
        c cVar = new c();
        this.f15657a = cVar;
        cVar.m17501u(f15656o);
        m17477k(2.5f);
        m17470m();
    }

    /* JADX INFO: renamed from: a */
    private void m17466a(float f10, c cVar) {
        m17479n(f10, cVar);
        float fFloor = (float) (Math.floor(cVar.m17490j() / 0.8f) + 1.0d);
        cVar.m17505y(cVar.m17491k() + (((cVar.m17489i() - 0.01f) - cVar.m17491k()) * f10));
        cVar.m17502v(cVar.m17489i());
        cVar.m17503w(cVar.m17490j() + ((fFloor - cVar.m17490j()) * f10));
    }

    /* JADX INFO: renamed from: c */
    private int m17467c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE;
        int i13 = (i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE;
        int i14 = (i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE;
        int i15 = i10 & JfifUtil.MARKER_FIRST_BYTE;
        return ((i12 + ((int) ((((i11 >> 24) & JfifUtil.MARKER_FIRST_BYTE) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & JfifUtil.MARKER_FIRST_BYTE) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & JfifUtil.MARKER_FIRST_BYTE) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & JfifUtil.MARKER_FIRST_BYTE) - i15))));
    }

    /* JADX INFO: renamed from: h */
    private void m17468h(float f10) {
        this.f15658b = f10;
    }

    /* JADX INFO: renamed from: i */
    private void m17469i(float f10, float f11, float f12, float f13) {
        c cVar = this.f15657a;
        float f14 = this.f15659c.getDisplayMetrics().density;
        cVar.m17506z(f11 * f14);
        cVar.m17497q(f10 * f14);
        cVar.m17500t(0);
        cVar.m17495o(f12 * f14, f13 * f14);
    }

    /* JADX INFO: renamed from: m */
    private void m17470m() {
        c cVar = this.f15657a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f15654i);
        valueAnimatorOfFloat.addListener(new b(cVar));
        this.f15660d = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b */
    void m17471b(float f10, c cVar, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.f15662f) {
            m17466a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fM17490j = cVar.m17490j();
            if (f10 < 0.5f) {
                interpolation = cVar.m17491k();
                interpolation2 = (f15655n.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fM17491k = cVar.m17491k() + 0.79f;
                interpolation = fM17491k - (((1.0f - f15655n.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fM17491k;
            }
            float f11 = fM17490j + (0.20999998f * f10);
            float f12 = (f10 + this.f15661e) * 216.0f;
            cVar.m17505y(interpolation);
            cVar.m17502v(interpolation2);
            cVar.m17503w(f11);
            m17468h(f12);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17472d(boolean z10) {
        this.f15657a.m17504x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f15658b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f15657a.m17481a(canvas, bounds);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m17473e(float f10) {
        this.f15657a.m17496p(f10);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: f */
    public void m17474f(int... iArr) {
        this.f15657a.m17501u(iArr);
        this.f15657a.m17500t(0);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    public void m17475g(float f10) {
        this.f15657a.m17503w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f15657a.m17483c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f15660d.isRunning();
    }

    /* JADX INFO: renamed from: j */
    public void m17476j(float f10, float f11) {
        this.f15657a.m17505y(f10);
        this.f15657a.m17502v(f11);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: k */
    public void m17477k(float f10) {
        this.f15657a.m17506z(f10);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    public void m17478l(int i10) {
        if (i10 == 0) {
            m17469i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m17469i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* JADX INFO: renamed from: n */
    void m17479n(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.m17498r(m17467c((f10 - 0.75f) / 0.25f, cVar.m17488h(), cVar.m17485e()));
        } else {
            cVar.m17498r(cVar.m17488h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f15657a.m17494n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15657a.m17499s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f15660d.cancel();
        this.f15657a.m17480A();
        if (this.f15657a.m17484d() != this.f15657a.m17487g()) {
            this.f15662f = true;
            this.f15660d.setDuration(666L);
            this.f15660d.start();
        } else {
            this.f15657a.m17500t(0);
            this.f15657a.m17493m();
            this.f15660d.setDuration(1332L);
            this.f15660d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f15660d.cancel();
        m17468h(0.0f);
        this.f15657a.m17504x(false);
        this.f15657a.m17500t(0);
        this.f15657a.m17493m();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f15665a;

        b(c cVar) {
            this.f15665a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            C3877b.this.m17471b(1.0f, this.f15665a, true);
            this.f15665a.m17480A();
            this.f15665a.m17492l();
            C3877b c3877b = C3877b.this;
            if (!c3877b.f15662f) {
                c3877b.f15661e += 1.0f;
                return;
            }
            c3877b.f15662f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f15665a.m17504x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3877b.this.f15661e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
