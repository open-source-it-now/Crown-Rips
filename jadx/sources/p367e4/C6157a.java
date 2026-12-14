package p367e4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.Intrinsics;
import p405h4.C6717h;
import p405h4.C6719j;
import p405h4.C6725p;
import p405h4.C6726q;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: e4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6157a extends Drawable {

    /* JADX INFO: renamed from: a */
    private final Context f23422a;

    /* JADX INFO: renamed from: b */
    private C6719j f23423b;

    /* JADX INFO: renamed from: c */
    private C6717h f23424c;

    /* JADX INFO: renamed from: d */
    private final float f23425d;

    /* JADX INFO: renamed from: e */
    private RectF f23426e;

    /* JADX INFO: renamed from: f */
    private C6725p f23427f;

    /* JADX INFO: renamed from: g */
    private boolean f23428g;

    /* JADX INFO: renamed from: h */
    private int f23429h;

    /* JADX INFO: renamed from: i */
    private RectF f23430i;

    /* JADX INFO: renamed from: j */
    private Path f23431j;

    /* JADX INFO: renamed from: k */
    private final Paint f23432k;

    public C6157a(Context context, C6719j c6719j, C6717h c6717h) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23422a = context;
        this.f23423b = c6719j;
        this.f23424c = c6717h;
        this.f23425d = 0.8f;
        this.f23428g = true;
        this.f23430i = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f23429h);
        this.f23432k = paint;
    }

    /* JADX INFO: renamed from: a */
    private final RectF m26369a() {
        float fM21287b;
        float fM21287b2;
        float fM21287b3;
        C6717h c6717h = this.f23424c;
        RectF rectFM29486a = c6717h != null ? c6717h.m29486a(getLayoutDirection(), this.f23422a) : null;
        float fM21287b4 = 0.0f;
        if (rectFM29486a != null) {
            fM21287b = C4878z.f19384a.m21287b(rectFM29486a.left);
        } else {
            fM21287b = 0.0f;
        }
        if (rectFM29486a != null) {
            fM21287b2 = C4878z.f19384a.m21287b(rectFM29486a.top);
        } else {
            fM21287b2 = 0.0f;
        }
        if (rectFM29486a != null) {
            fM21287b3 = C4878z.f19384a.m21287b(rectFM29486a.right);
        } else {
            fM21287b3 = 0.0f;
        }
        if (rectFM29486a != null) {
            fM21287b4 = C4878z.f19384a.m21287b(rectFM29486a.bottom);
        }
        return new RectF(fM21287b, fM21287b2, fM21287b3, fM21287b4);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX INFO: renamed from: f */
    private final void m26370f() {
        C6725p c6725pM29492c;
        boolean z10;
        Path path;
        C6726q c6726qM29513a;
        C6726q c6726qM29513a2;
        C6726q c6726qM29514b;
        C6726q c6726qM29514b2;
        C6726q c6726qM29516d;
        C6726q c6726qM29516d2;
        C6726q c6726qM29515c;
        C6726q c6726qM29515c2;
        C6719j c6719j;
        C6725p c6725p;
        if (this.f23428g) {
            this.f23428g = false;
            this.f23430i.set(getBounds());
            this.f23426e = m26369a();
            C6719j c6719j2 = this.f23423b;
            if (c6719j2 != null) {
                int layoutDirection = getLayoutDirection();
                Context context = this.f23422a;
                C4878z c4878z = C4878z.f19384a;
                c6725pM29492c = c6719j2.m29492c(layoutDirection, context, c4878z.m21290f(getBounds().width()), c4878z.m21290f(getBounds().height()));
            } else {
                c6725pM29492c = null;
            }
            this.f23427f = c6725pM29492c;
            RectF rectF = this.f23426e;
            float fM21287b = 0.0f;
            if (Intrinsics.m34616a(rectF != null ? Float.valueOf(rectF.left) : null, 0.0f)) {
                RectF rectF2 = this.f23426e;
                if (Intrinsics.m34616a(rectF2 != null ? Float.valueOf(rectF2.top) : null, 0.0f)) {
                    RectF rectF3 = this.f23426e;
                    if (Intrinsics.m34616a(rectF3 != null ? Float.valueOf(rectF3.right) : null, 0.0f)) {
                        RectF rectF4 = this.f23426e;
                        if (Intrinsics.m34616a(rectF4 != null ? Float.valueOf(rectF4.bottom) : null, 0.0f)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            C6725p c6725p2 = this.f23427f;
            if (c6725p2 != null && c6725p2.m29517e() && (c6725p = this.f23427f) != null && !c6725p.m29518f()) {
                Path path2 = this.f23431j;
                if (path2 == null) {
                    path2 = new Path();
                }
                this.f23431j = path2;
                path2.reset();
            }
            if (z10 && (c6719j = this.f23423b) != null && c6719j.m29491b()) {
                RectF rectF5 = this.f23430i;
                float f10 = rectF5.left;
                float f11 = this.f23425d;
                rectF5.left = f10 + f11;
                rectF5.top += f11;
                rectF5.right -= f11;
                rectF5.bottom -= f11;
            }
            C6719j c6719j3 = this.f23423b;
            if (c6719j3 == null || !c6719j3.m29491b()) {
                return;
            }
            C6725p c6725p3 = this.f23427f;
            if ((c6725p3 == null || !c6725p3.m29518f()) && (path = this.f23431j) != null) {
                RectF rectF6 = this.f23430i;
                C6725p c6725p4 = this.f23427f;
                float fM21287b2 = (c6725p4 == null || (c6726qM29515c2 = c6725p4.m29515c()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29515c2.m29519a());
                C6725p c6725p5 = this.f23427f;
                float fM21287b3 = (c6725p5 == null || (c6726qM29515c = c6725p5.m29515c()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29515c.m29520b());
                C6725p c6725p6 = this.f23427f;
                float fM21287b4 = (c6725p6 == null || (c6726qM29516d2 = c6725p6.m29516d()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29516d2.m29519a());
                C6725p c6725p7 = this.f23427f;
                float fM21287b5 = (c6725p7 == null || (c6726qM29516d = c6725p7.m29516d()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29516d.m29520b());
                C6725p c6725p8 = this.f23427f;
                float fM21287b6 = (c6725p8 == null || (c6726qM29514b2 = c6725p8.m29514b()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29514b2.m29519a());
                C6725p c6725p9 = this.f23427f;
                float fM21287b7 = (c6725p9 == null || (c6726qM29514b = c6725p9.m29514b()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29514b.m29520b());
                C6725p c6725p10 = this.f23427f;
                float fM21287b8 = (c6725p10 == null || (c6726qM29513a2 = c6725p10.m29513a()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29513a2.m29519a());
                C6725p c6725p11 = this.f23427f;
                if (c6725p11 != null && (c6726qM29513a = c6725p11.m29513a()) != null) {
                    fM21287b = C4878z.f19384a.m21287b(c6726qM29513a.m29520b());
                }
                path.addRoundRect(rectF6, new float[]{fM21287b2, fM21287b3, fM21287b4, fM21287b5, fM21287b6, fM21287b7, fM21287b8, fM21287b}, Path.Direction.CW);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m26371b() {
        return this.f23429h;
    }

    /* JADX INFO: renamed from: c */
    public final void m26372c(int i10) {
        if (this.f23429h != i10) {
            this.f23429h = i10;
            this.f23432k.setColor(i10);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m26373d(C6717h c6717h) {
        this.f23424c = c6717h;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C6719j c6719j;
        C6726q c6726qM29515c;
        C6726q c6726qM29515c2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        m26370f();
        canvas.save();
        if (this.f23432k.getAlpha() != 0) {
            C6725p c6725p = this.f23427f;
            if (c6725p == null || !c6725p.m29518f() || (c6719j = this.f23423b) == null || !c6719j.m29491b()) {
                C6719j c6719j2 = this.f23423b;
                if (c6719j2 == null || !c6719j2.m29491b()) {
                    canvas.drawRect(this.f23430i, this.f23432k);
                } else {
                    Path path = this.f23431j;
                    if (path == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    canvas.drawPath(path, this.f23432k);
                }
            } else {
                RectF rectF = this.f23430i;
                C6725p c6725p2 = this.f23427f;
                float fM21287b = 0.0f;
                float fM21287b2 = (c6725p2 == null || (c6726qM29515c2 = c6725p2.m29515c()) == null) ? 0.0f : C4878z.f19384a.m21287b(c6726qM29515c2.m29519a());
                C6725p c6725p3 = this.f23427f;
                if (c6725p3 != null && (c6726qM29515c = c6725p3.m29515c()) != null) {
                    fM21287b = C4878z.f19384a.m21287b(c6726qM29515c.m29520b());
                }
                canvas.drawRoundRect(rectF, fM21287b2, fM21287b, this.f23432k);
            }
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public final void m26374e(C6719j c6719j) {
        this.f23423b = c6719j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f23432k.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f23428g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f23428g = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23432k.setAlpha(AbstractC9503a.m40371c((i10 / 255.0f) * (Color.alpha(this.f23429h) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
