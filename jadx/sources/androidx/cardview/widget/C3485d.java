package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.cardview.widget.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3485d extends Drawable {

    /* JADX INFO: renamed from: a */
    private float f12981a;

    /* JADX INFO: renamed from: c */
    private final RectF f12983c;

    /* JADX INFO: renamed from: d */
    private final Rect f12984d;

    /* JADX INFO: renamed from: e */
    private float f12985e;

    /* JADX INFO: renamed from: h */
    private ColorStateList f12988h;

    /* JADX INFO: renamed from: i */
    private PorterDuffColorFilter f12989i;

    /* JADX INFO: renamed from: j */
    private ColorStateList f12990j;

    /* JADX INFO: renamed from: f */
    private boolean f12986f = false;

    /* JADX INFO: renamed from: g */
    private boolean f12987g = true;

    /* JADX INFO: renamed from: k */
    private PorterDuff.Mode f12991k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    private final Paint f12982b = new Paint(5);

    C3485d(ColorStateList colorStateList, float f10) {
        this.f12981a = f10;
        m14109e(colorStateList);
        this.f12983c = new RectF();
        this.f12984d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    private PorterDuffColorFilter m14108a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: e */
    private void m14109e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f12988h = colorStateList;
        this.f12982b.setColor(colorStateList.getColorForState(getState(), this.f12988h.getDefaultColor()));
    }

    /* JADX INFO: renamed from: i */
    private void m14110i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f12983c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f12984d.set(rect);
        if (this.f12986f) {
            this.f12984d.inset((int) Math.ceil(AbstractC3486e.m14117a(this.f12985e, this.f12981a, this.f12987g)), (int) Math.ceil(AbstractC3486e.m14118b(this.f12985e, this.f12981a, this.f12987g)));
            this.f12983c.set(this.f12984d);
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m14111b() {
        return this.f12988h;
    }

    /* JADX INFO: renamed from: c */
    float m14112c() {
        return this.f12985e;
    }

    /* JADX INFO: renamed from: d */
    public float m14113d() {
        return this.f12981a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f12982b;
        if (this.f12989i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f12989i);
            z10 = true;
        }
        RectF rectF = this.f12983c;
        float f10 = this.f12981a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m14114f(ColorStateList colorStateList) {
        m14109e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    void m14115g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f12985e && this.f12986f == z10 && this.f12987g == z11) {
            return;
        }
        this.f12985e = f10;
        this.f12986f = z10;
        this.f12987g = z11;
        m14110i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f12984d, this.f12981a);
    }

    /* JADX INFO: renamed from: h */
    void m14116h(float f10) {
        if (f10 == this.f12981a) {
            return;
        }
        this.f12981a = f10;
        m14110i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f12990j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f12988h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m14110i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f12988h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f12982b.getColor();
        if (z10) {
            this.f12982b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f12990j;
        if (colorStateList2 == null || (mode = this.f12991k) == null) {
            return z10;
        }
        this.f12989i = m14108a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f12982b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12982b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f12990j = colorStateList;
        this.f12989i = m14108a(colorStateList, this.f12991k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f12991k = mode;
        this.f12989i = m14108a(this.f12990j, mode);
        invalidateSelf();
    }
}
