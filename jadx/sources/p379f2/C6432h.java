package p379f2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f2.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6432h extends C6431g {

    /* JADX INFO: renamed from: e */
    public final Matrix f24795e;

    /* JADX INFO: renamed from: f */
    private final int f24796f;

    /* JADX INFO: renamed from: i */
    private final int f24797i;

    /* JADX INFO: renamed from: n */
    private final Matrix f24798n;

    /* JADX INFO: renamed from: o */
    private final RectF f24799o;

    public C6432h(Drawable drawable, int i10, int i11) {
        super(drawable);
        this.f24795e = new Matrix();
        this.f24796f = i10 - (i10 % 90);
        this.f24797i = (i11 < 0 || i11 > 8) ? 0 : i11;
        this.f24798n = new Matrix();
        this.f24799o = new RectF();
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i10;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f24796f <= 0 && ((i10 = this.f24797i) == 0 || i10 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.f24795e);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p379f2.C6431g, p379f2.InterfaceC6422D
    /* JADX INFO: renamed from: g */
    public void mo27391g(Matrix transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        m27427u(transform);
        if (this.f24795e.isIdentity()) {
            return;
        }
        transform.preConcat(this.f24795e);
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = this.f24797i;
        return (i10 == 5 || i10 == 7 || this.f24796f % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = this.f24797i;
        return (i10 == 5 || i10 == 7 || this.f24796f % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        int i10;
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        int i11 = this.f24796f;
        if (i11 <= 0 && ((i10 = this.f24797i) == 0 || i10 == 1)) {
            current.setBounds(bounds);
            return;
        }
        int i12 = this.f24797i;
        if (i12 == 2) {
            this.f24795e.setScale(-1.0f, 1.0f);
        } else if (i12 == 7) {
            this.f24795e.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            this.f24795e.postScale(-1.0f, 1.0f);
        } else if (i12 == 4) {
            this.f24795e.setScale(1.0f, -1.0f);
        } else if (i12 != 5) {
            this.f24795e.setRotate(i11, bounds.centerX(), bounds.centerY());
        } else {
            this.f24795e.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            this.f24795e.postScale(1.0f, -1.0f);
        }
        this.f24798n.reset();
        this.f24795e.invert(this.f24798n);
        this.f24799o.set(bounds);
        this.f24798n.mapRect(this.f24799o);
        RectF rectF = this.f24799o;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
