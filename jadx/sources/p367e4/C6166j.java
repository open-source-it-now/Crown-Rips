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
import kotlin.jvm.internal.Intrinsics;
import p405h4.C6719j;
import p405h4.C6725p;
import p405h4.C6726q;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: e4.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6166j extends Drawable {

    /* JADX INFO: renamed from: a */
    private final Context f23507a;

    /* JADX INFO: renamed from: b */
    private final int f23508b;

    /* JADX INFO: renamed from: c */
    private final float f23509c;

    /* JADX INFO: renamed from: d */
    private final float f23510d;

    /* JADX INFO: renamed from: e */
    private final float f23511e;

    /* JADX INFO: renamed from: f */
    private final float f23512f;

    /* JADX INFO: renamed from: g */
    private C6719j f23513g;

    /* JADX INFO: renamed from: h */
    private final Paint f23514h;

    public C6166j(Context context, int i10, float f10, float f11, float f12, float f13, C6719j c6719j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23507a = context;
        this.f23508b = i10;
        this.f23509c = f10;
        this.f23510d = f11;
        this.f23511e = f12;
        this.f23512f = f13;
        this.f23513g = c6719j;
        Paint paint = new Paint();
        paint.setColor(i10);
        float fM21176x = C4856l.f19315a.m21176x(f12 * 0.5f);
        if (fM21176x > 0.0f) {
            paint.setMaskFilter(new BlurMaskFilter(fM21176x, BlurMaskFilter.Blur.NORMAL));
        }
        this.f23514h = paint;
    }

    /* JADX INFO: renamed from: a */
    private final void m26446a(Canvas canvas, RectF rectF) {
        canvas.clipOutRect(getBounds());
        canvas.drawRect(rectF, this.f23514h);
    }

    /* JADX INFO: renamed from: b */
    private final void m26447b(Canvas canvas, RectF rectF, float f10, C6725p c6725p) {
        RectF rectF2 = new RectF(getBounds());
        rectF2.inset(0.4f, 0.4f);
        Path path = new Path();
        float[] fArr = {c6725p.m29515c().m29519a(), c6725p.m29515c().m29520b(), c6725p.m29516d().m29519a(), c6725p.m29516d().m29520b(), c6725p.m29514b().m29519a(), c6725p.m29514b().m29520b(), c6725p.m29513a().m29519a(), c6725p.m29513a().m29520b()};
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, fArr, direction);
        canvas.clipOutPath(path);
        Path path2 = new Path();
        path2.addRoundRect(rectF, new float[]{AbstractC6160d.m26409a(c6725p.m29515c().m29519a(), f10), AbstractC6160d.m26409a(c6725p.m29515c().m29520b(), f10), AbstractC6160d.m26409a(c6725p.m29516d().m29519a(), f10), AbstractC6160d.m26409a(c6725p.m29516d().m29520b(), f10), AbstractC6160d.m26409a(c6725p.m29514b().m29519a(), f10), AbstractC6160d.m26409a(c6725p.m29514b().m29520b(), f10), AbstractC6160d.m26409a(c6725p.m29513a().m29519a(), f10), AbstractC6160d.m26409a(c6725p.m29513a().m29520b(), f10)}, direction);
        canvas.drawPath(path2, this.f23514h);
    }

    /* JADX INFO: renamed from: c */
    public final void m26448c(C6719j c6719j) {
        this.f23513g = c6719j;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C6725p c6725pM29492c;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C4878z c4878z = C4878z.f19384a;
        float fM21289e = c4878z.m21289e(getBounds().width());
        float fM21289e2 = c4878z.m21289e(getBounds().height());
        C6719j c6719j = this.f23513g;
        C6725p c6725p = (c6719j == null || (c6725pM29492c = c6719j.m29492c(getLayoutDirection(), this.f23507a, fM21289e, fM21289e2)) == null) ? null : new C6725p(new C6726q(c4878z.m21287b(c6725pM29492c.m29515c().m29519a()), c4878z.m21287b(c6725pM29492c.m29515c().m29520b())), new C6726q(c4878z.m21287b(c6725pM29492c.m29516d().m29519a()), c4878z.m21287b(c6725pM29492c.m29516d().m29520b())), new C6726q(c4878z.m21287b(c6725pM29492c.m29513a().m29519a()), c4878z.m21287b(c6725pM29492c.m29513a().m29520b())), new C6726q(c4878z.m21287b(c6725pM29492c.m29514b().m29519a()), c4878z.m21287b(c6725pM29492c.m29514b().m29520b())));
        float fM21287b = c4878z.m21287b(this.f23512f);
        RectF rectF = new RectF(getBounds());
        float f10 = -fM21287b;
        rectF.inset(f10, f10);
        rectF.offset(c4878z.m21287b(this.f23509c), c4878z.m21287b(this.f23510d));
        int iSave = canvas.save();
        if (c6725p == null || !c6725p.m29517e()) {
            m26446a(canvas, rectF);
        } else {
            m26447b(canvas, rectF, fM21287b, c6725p);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f23514h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23514h.setAlpha(AbstractC9503a.m40371c((i10 / 255.0f) * (Color.alpha(this.f23508b) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f23514h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
