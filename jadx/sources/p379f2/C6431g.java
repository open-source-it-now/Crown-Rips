package p379f2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: f2.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6431g extends Drawable implements Drawable.Callback, InterfaceC6422D, InterfaceC6421C, InterfaceC6427c {

    /* JADX INFO: renamed from: d */
    private static final Matrix f24791d = new Matrix();

    /* JADX INFO: renamed from: a */
    private Drawable f24792a;

    /* JADX INFO: renamed from: b */
    private final C6428d f24793b = new C6428d();

    /* JADX INFO: renamed from: c */
    protected InterfaceC6422D f24794c;

    public C6431g(Drawable drawable) {
        this.f24792a = drawable;
        C6429e.m27411d(drawable, this, this);
    }

    @Override // p379f2.InterfaceC6421C
    /* JADX INFO: renamed from: d */
    public void mo27390d(InterfaceC6422D interfaceC6422D) {
        this.f24794c = interfaceC6422D;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // p379f2.InterfaceC6422D
    /* JADX INFO: renamed from: g */
    public void mo27391g(Matrix matrix) {
        m27427u(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f24792a;
        return drawable == null ? super.getConstantState() : drawable.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f24792a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f24792a;
        return drawable == null ? super.getIntrinsicHeight() : drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f24792a;
        return drawable == null ? super.getIntrinsicWidth() : drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f24792a;
        if (drawable == null) {
            return 0;
        }
        return drawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable drawable = this.f24792a;
        return drawable == null ? super.getPadding(rect) : drawable.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f24792a;
        if (drawable == null) {
            return false;
        }
        return drawable.isStateful();
    }

    @Override // p379f2.InterfaceC6427c
    /* JADX INFO: renamed from: l */
    public Drawable mo27399l(Drawable drawable) {
        return mo27428v(drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // p379f2.InterfaceC6422D
    /* JADX INFO: renamed from: n */
    public void mo27392n(RectF rectF) {
        InterfaceC6422D interfaceC6422D = this.f24794c;
        if (interfaceC6422D != null) {
            interfaceC6422D.mo27392n(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f24792a;
        return drawable == null ? super.onLevelChange(i10) : drawable.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f24792a;
        return drawable == null ? super.onStateChange(iArr) : drawable.setState(iArr);
    }

    @Override // p379f2.InterfaceC6427c
    /* JADX INFO: renamed from: s */
    public Drawable mo27400s() {
        return getCurrent();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f24793b.m27404b(i10);
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f24793b.m27405c(colorFilter);
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f24793b.m27406d(z10);
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.setDither(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f24793b.m27407e(z10);
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.setFilterBitmap(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f24792a;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f24792a;
        return drawable == null ? visible : drawable.setVisible(z10, z11);
    }

    /* JADX INFO: renamed from: u */
    protected void m27427u(Matrix matrix) {
        InterfaceC6422D interfaceC6422D = this.f24794c;
        if (interfaceC6422D != null) {
            interfaceC6422D.mo27391g(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    /* JADX INFO: renamed from: v */
    public Drawable mo27428v(Drawable drawable) {
        Drawable drawableM27429w = m27429w(drawable);
        invalidateSelf();
        return drawableM27429w;
    }

    /* JADX INFO: renamed from: w */
    protected Drawable m27429w(Drawable drawable) {
        Drawable drawable2 = this.f24792a;
        C6429e.m27411d(drawable2, null, null);
        C6429e.m27411d(drawable, null, null);
        C6429e.m27412e(drawable, this.f24793b);
        C6429e.m27408a(drawable, this);
        C6429e.m27411d(drawable, this, this);
        this.f24792a = drawable;
        return drawable2;
    }
}
