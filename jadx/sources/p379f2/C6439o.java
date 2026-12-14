package p379f2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0922i;

/* JADX INFO: renamed from: f2.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6439o extends C6431g {

    /* JADX INFO: renamed from: e */
    private InterfaceC6441q f24872e;

    /* JADX INFO: renamed from: f */
    public Object f24873f;

    /* JADX INFO: renamed from: i */
    public PointF f24874i;

    /* JADX INFO: renamed from: n */
    public int f24875n;

    /* JADX INFO: renamed from: o */
    public int f24876o;

    /* JADX INFO: renamed from: p */
    public Matrix f24877p;

    /* JADX INFO: renamed from: q */
    private final Matrix f24878q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6439o(Drawable drawable, InterfaceC6441q scaleType) {
        super(drawable);
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.f24878q = new Matrix();
        this.f24872e = scaleType;
    }

    /* JADX INFO: renamed from: y */
    private final void m27453y() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.f24875n == current.getIntrinsicWidth() && this.f24876o == current.getIntrinsicHeight()) {
            return;
        }
        m27457x();
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC6441q m27454A() {
        return this.f24872e;
    }

    /* JADX INFO: renamed from: B */
    public final void m27455B(PointF pointF) {
        if (AbstractC0922i.m3489a(this.f24874i, pointF)) {
            return;
        }
        if (pointF == null) {
            this.f24874i = null;
        } else {
            if (this.f24874i == null) {
                this.f24874i = new PointF();
            }
            PointF pointF2 = this.f24874i;
            Intrinsics.m34619d(pointF2);
            pointF2.set(pointF);
        }
        m27457x();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: C */
    public final void m27456C(InterfaceC6441q scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (AbstractC0922i.m3489a(this.f24872e, scaleType)) {
            return;
        }
        this.f24872e = scaleType;
        this.f24873f = null;
        m27457x();
        invalidateSelf();
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        m27453y();
        if (this.f24877p == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f24877p);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p379f2.C6431g, p379f2.InterfaceC6422D
    /* JADX INFO: renamed from: g */
    public void mo27391g(Matrix transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        m27427u(transform);
        m27453y();
        Matrix matrix = this.f24877p;
        if (matrix != null) {
            transform.preConcat(matrix);
        }
    }

    @Override // p379f2.C6431g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        m27457x();
    }

    @Override // p379f2.C6431g
    /* JADX INFO: renamed from: v */
    public Drawable mo27428v(Drawable drawable) {
        Drawable drawableMo27428v = super.mo27428v(drawable);
        m27457x();
        return drawableMo27428v;
    }

    /* JADX INFO: renamed from: x */
    public final void m27457x() {
        float f10;
        Drawable current = getCurrent();
        if (current == null) {
            this.f24876o = 0;
            this.f24875n = 0;
            this.f24877p = null;
            return;
        }
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.f24875n = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.f24876o = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f24877p = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.f24877p = null;
            return;
        }
        if (this.f24872e == InterfaceC6441q.f24879a) {
            current.setBounds(bounds);
            this.f24877p = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        this.f24878q.reset();
        InterfaceC6441q interfaceC6441q = this.f24872e;
        Matrix matrix = this.f24878q;
        PointF pointF = this.f24874i;
        float f11 = 0.5f;
        if (pointF != null) {
            Intrinsics.m34619d(pointF);
            f10 = pointF.x;
        } else {
            f10 = 0.5f;
        }
        PointF pointF2 = this.f24874i;
        if (pointF2 != null) {
            Intrinsics.m34619d(pointF2);
            f11 = pointF2.y;
        }
        interfaceC6441q.mo27459a(matrix, bounds, intrinsicWidth, intrinsicHeight, f10, f11);
        this.f24877p = this.f24878q;
    }

    /* JADX INFO: renamed from: z */
    public final PointF m27458z() {
        return this.f24874i;
    }
}
