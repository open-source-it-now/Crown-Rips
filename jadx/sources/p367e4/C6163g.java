package p367e4;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C4856l;
import com.facebook.react.uimanager.C4878z;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p405h4.C6717h;
import p405h4.C6719j;
import p405h4.C6725p;
import p405h4.C6726q;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: e4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6163g extends Drawable {

    /* JADX INFO: renamed from: a */
    private final Context f23485a;

    /* JADX INFO: renamed from: b */
    private final int f23486b;

    /* JADX INFO: renamed from: c */
    private final float f23487c;

    /* JADX INFO: renamed from: d */
    private final float f23488d;

    /* JADX INFO: renamed from: e */
    private final float f23489e;

    /* JADX INFO: renamed from: f */
    private final float f23490f;

    /* JADX INFO: renamed from: g */
    private C6717h f23491g;

    /* JADX INFO: renamed from: h */
    private C6719j f23492h;

    /* JADX INFO: renamed from: i */
    private final Paint f23493i;

    public C6163g(Context context, int i10, float f10, float f11, float f12, float f13, C6717h c6717h, C6719j c6719j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23485a = context;
        this.f23486b = i10;
        this.f23487c = f10;
        this.f23488d = f11;
        this.f23489e = f12;
        this.f23490f = f13;
        this.f23491g = c6717h;
        this.f23492h = c6719j;
        Paint paint = new Paint();
        paint.setColor(i10);
        float fM21176x = C4856l.f19315a.m21176x(f12 * 0.5f);
        if (fM21176x > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(fM21176x, BlurMaskFilter.Blur.NORMAL));
        }
        this.f23493i = paint;
    }

    /* JADX INFO: renamed from: a */
    private final RectF m26430a() {
        RectF rectFM29486a;
        C6717h c6717h = this.f23491g;
        if (c6717h == null || (rectFM29486a = c6717h.m29486a(getLayoutDirection(), this.f23485a)) == null) {
            return null;
        }
        C4878z c4878z = C4878z.f19384a;
        return new RectF(c4878z.m21287b(rectFM29486a.left), c4878z.m21287b(rectFM29486a.top), c4878z.m21287b(rectFM29486a.right), c4878z.m21287b(rectFM29486a.bottom));
    }

    /* JADX INFO: renamed from: b */
    private final C6725p m26431b() {
        C6725p c6725pM29492c;
        C6719j c6719j = this.f23492h;
        if (c6719j != null) {
            int layoutDirection = getLayoutDirection();
            Context context = this.f23485a;
            C4878z c4878z = C4878z.f19384a;
            c6725pM29492c = c6719j.m29492c(layoutDirection, context, c4878z.m21289e(getBounds().width()), c4878z.m21289e(getBounds().height()));
        } else {
            c6725pM29492c = null;
        }
        if (c6725pM29492c == null || !c6725pM29492c.m29517e()) {
            return null;
        }
        C4878z c4878z2 = C4878z.f19384a;
        return new C6725p(new C6726q(c4878z2.m21287b(c6725pM29492c.m29515c().m29519a()), c4878z2.m21287b(c6725pM29492c.m29515c().m29520b())), new C6726q(c4878z2.m21287b(c6725pM29492c.m29516d().m29519a()), c4878z2.m21287b(c6725pM29492c.m29516d().m29520b())), new C6726q(c4878z2.m21287b(c6725pM29492c.m29513a().m29519a()), c4878z2.m21287b(c6725pM29492c.m29513a().m29520b())), new C6726q(c4878z2.m21287b(c6725pM29492c.m29514b().m29519a()), c4878z2.m21287b(c6725pM29492c.m29514b().m29520b())));
    }

    /* JADX INFO: renamed from: c */
    private final float m26432c(float f10, Float f11) {
        return AbstractC8056f.m34707b(f10 - (f11 != null ? f11.floatValue() : 0.0f), 0.0f);
    }

    /* JADX INFO: renamed from: d */
    public final void m26433d(C6717h c6717h) {
        this.f23491g = c6717h;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C6725p c6725pM26431b = m26431b();
        RectF rectFM26430a = m26430a();
        RectF rectF = new RectF(getBounds().left + (rectFM26430a != null ? rectFM26430a.left : 0.0f), getBounds().top + (rectFM26430a != null ? rectFM26430a.top : 0.0f), getBounds().right - (rectFM26430a != null ? rectFM26430a.right : 0.0f), getBounds().bottom - (rectFM26430a != null ? rectFM26430a.bottom : 0.0f));
        float[] fArr = c6725pM26431b != null ? new float[]{m26432c(c6725pM26431b.m29515c().m29519a(), rectFM26430a != null ? Float.valueOf(rectFM26430a.left) : null), m26432c(c6725pM26431b.m29515c().m29520b(), rectFM26430a != null ? Float.valueOf(rectFM26430a.top) : null), m26432c(c6725pM26431b.m29516d().m29519a(), rectFM26430a != null ? Float.valueOf(rectFM26430a.right) : null), m26432c(c6725pM26431b.m29516d().m29520b(), rectFM26430a != null ? Float.valueOf(rectFM26430a.top) : null), m26432c(c6725pM26431b.m29514b().m29519a(), rectFM26430a != null ? Float.valueOf(rectFM26430a.right) : null), m26432c(c6725pM26431b.m29514b().m29520b(), rectFM26430a != null ? Float.valueOf(rectFM26430a.bottom) : null), m26432c(c6725pM26431b.m29513a().m29519a(), rectFM26430a != null ? Float.valueOf(rectFM26430a.left) : null), m26432c(c6725pM26431b.m29513a().m29520b(), rectFM26430a != null ? Float.valueOf(rectFM26430a.bottom) : null)} : null;
        C4878z c4878z = C4878z.f19384a;
        float fM21287b = c4878z.m21287b(this.f23487c);
        float fM21287b2 = c4878z.m21287b(this.f23488d);
        float fM21287b3 = c4878z.m21287b(this.f23490f);
        RectF rectF2 = new RectF(rectF);
        if (2 * fM21287b3 > rectF.width()) {
            rectF2.setEmpty();
        } else {
            rectF2.inset(fM21287b3, fM21287b3);
        }
        rectF2.offset(fM21287b, fM21287b2);
        float fM21176x = C4856l.f19315a.m21176x(this.f23489e);
        RectF rectF3 = new RectF(rectF2);
        rectF3.set(rectF);
        float f10 = -fM21176x;
        rectF3.inset(f10, f10);
        rectF3.union(new RectF(rectF2));
        int iSave = canvas.save();
        if (fArr != null) {
            Path path = new Path();
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f11 : fArr) {
                arrayList.add(Float.valueOf(AbstractC6160d.m26409a(f11, -fM21287b3)));
            }
            canvas2 = canvas;
            canvas2.drawDoubleRoundRect(rectF3, AbstractC6164h.f23494a, rectF2, CollectionsKt.m34260R0(arrayList), this.f23493i);
        } else {
            canvas2 = canvas;
            canvas2.clipRect(rectF);
            canvas2.drawDoubleRoundRect(rectF3, AbstractC6164h.f23494a, rectF2, AbstractC6164h.f23494a, this.f23493i);
        }
        canvas2.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: e */
    public final void m26434e(C6719j c6719j) {
        this.f23492h = c6719j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f23493i.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23493i.setAlpha(AbstractC9503a.m40371c((i10 / 255.0f) * (Color.alpha(this.f23486b) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f23493i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
