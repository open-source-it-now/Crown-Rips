package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import p156N.AbstractC1618W;
import p615y0.AbstractC9376a;

/* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3876a extends ImageView {

    /* JADX INFO: renamed from: a */
    private Animation.AnimationListener f15648a;

    /* JADX INFO: renamed from: b */
    private int f15649b;

    /* JADX INFO: renamed from: c */
    private int f15650c;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends OvalShape {

        /* JADX INFO: renamed from: a */
        private Paint f15651a = new Paint();

        /* JADX INFO: renamed from: b */
        private int f15652b;

        /* JADX INFO: renamed from: c */
        private C3876a f15653c;

        a(C3876a c3876a, int i10) {
            this.f15653c = c3876a;
            this.f15652b = i10;
            m17465a((int) rect().width());
        }

        /* JADX INFO: renamed from: a */
        private void m17465a(int i10) {
            float f10 = i10 / 2;
            this.f15651a.setShader(new RadialGradient(f10, f10, this.f15652b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = this.f15653c.getWidth() / 2;
            float f10 = width;
            float height = this.f15653c.getHeight() / 2;
            canvas.drawCircle(f10, height, f10, this.f15651a);
            canvas.drawCircle(f10, height, width - this.f15652b, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f10, float f11) {
            super.onResize(f10, f11);
            m17465a((int) f10);
        }
    }

    C3876a(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i10 = (int) (1.75f * f10);
        int i11 = (int) (0.0f * f10);
        this.f15649b = (int) (3.5f * f10);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(AbstractC9376a.f35196f);
        this.f15650c = typedArrayObtainStyledAttributes.getColor(AbstractC9376a.f35197g, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (m17463a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            AbstractC1618W.m6118p0(this, f10 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new a(this, this.f15649b));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f15649b, i11, i10, 503316480);
            int i12 = this.f15649b;
            setPadding(i12, i12, i12, i12);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f15650c);
        AbstractC1618W.m6112m0(this, shapeDrawable);
    }

    /* JADX INFO: renamed from: a */
    private boolean m17463a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m17464b(Animation.AnimationListener animationListener) {
        this.f15648a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f15648a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f15648a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (m17463a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f15649b * 2), getMeasuredHeight() + (this.f15649b * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i10);
            this.f15650c = i10;
        }
    }
}
