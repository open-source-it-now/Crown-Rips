package p379f2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: f2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC6426b extends C6431g implements Runnable {

    /* JADX INFO: renamed from: e */
    private int f24764e;

    /* JADX INFO: renamed from: f */
    private boolean f24765f;

    /* JADX INFO: renamed from: i */
    float f24766i;

    /* JADX INFO: renamed from: n */
    private boolean f24767n;

    public RunnableC6426b(Drawable drawable, int i10) {
        this(drawable, i10, true);
    }

    /* JADX INFO: renamed from: x */
    private int m27401x() {
        return (int) ((20.0f / this.f24764e) * 360.0f);
    }

    /* JADX INFO: renamed from: y */
    private void m27402y() {
        if (this.f24767n) {
            return;
        }
        this.f24767n = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i10 = bounds.right;
        int i11 = bounds.left;
        int i12 = i10 - i11;
        int i13 = bounds.bottom;
        int i14 = bounds.top;
        int i15 = i13 - i14;
        float f10 = this.f24766i;
        if (!this.f24765f) {
            f10 = 360.0f - f10;
        }
        canvas.rotate(f10, i11 + (i12 / 2), i14 + (i15 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        m27402y();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f24767n = false;
        this.f24766i += m27401x();
        invalidateSelf();
    }

    public RunnableC6426b(Drawable drawable, int i10, boolean z10) {
        super((Drawable) AbstractC0924k.m3502g(drawable));
        this.f24766i = 0.0f;
        this.f24767n = false;
        this.f24764e = i10;
        this.f24765f = z10;
    }
}
