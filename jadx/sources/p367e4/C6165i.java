package p367e4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.react.uimanager.C4878z;
import kotlin.jvm.internal.Intrinsics;
import p405h4.C6719j;
import p405h4.C6725p;
import p405h4.C6726q;
import p405h4.EnumC6730u;
import p462l8.C8206k;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: e4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6165i extends Drawable {

    /* JADX INFO: renamed from: a */
    private final Context f23495a;

    /* JADX INFO: renamed from: b */
    private C6719j f23496b;

    /* JADX INFO: renamed from: c */
    private final float f23497c;

    /* JADX INFO: renamed from: d */
    private float f23498d;

    /* JADX INFO: renamed from: e */
    private EnumC6730u f23499e;

    /* JADX INFO: renamed from: f */
    private int f23500f;

    /* JADX INFO: renamed from: g */
    private float f23501g;

    /* JADX INFO: renamed from: h */
    private final Paint f23502h;

    /* JADX INFO: renamed from: i */
    private C6725p f23503i;

    /* JADX INFO: renamed from: j */
    private RectF f23504j;

    /* JADX INFO: renamed from: k */
    private final Path f23505k;

    /* JADX INFO: renamed from: e4.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23506a;

        static {
            int[] iArr = new int[EnumC6730u.values().length];
            try {
                iArr[EnumC6730u.SOLID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6730u.DASHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6730u.DOTTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f23506a = iArr;
        }
    }

    public C6165i(Context context, C6719j c6719j, int i10, float f10, EnumC6730u outlineStyle, float f11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outlineStyle, "outlineStyle");
        this.f23495a = context;
        this.f23496b = c6719j;
        this.f23497c = 0.8f;
        this.f23498d = f10;
        this.f23499e = outlineStyle;
        this.f23500f = i10;
        this.f23501g = f11;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i10);
        paint.setStrokeWidth(f11);
        paint.setPathEffect(m26439d(outlineStyle, f11));
        this.f23502h = paint;
        this.f23504j = new RectF();
        this.f23505k = new Path();
    }

    /* JADX INFO: renamed from: a */
    private final float m26436a(float f10, float f11, float f12) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        return f10 + (f11 * 0.5f) + f12;
    }

    /* JADX INFO: renamed from: b */
    private final void m26437b(Canvas canvas) {
        this.f23505k.addRect(this.f23504j, Path.Direction.CW);
        canvas.drawPath(this.f23505k, this.f23502h);
    }

    /* JADX INFO: renamed from: c */
    private final void m26438c(Canvas canvas) {
        C6726q c6726q;
        C6726q c6726q2;
        C6726q c6726q3;
        C6726q c6726q4;
        C6726q c6726qM29514b;
        C6726q c6726qM29513a;
        C6726q c6726qM29516d;
        C6726q c6726qM29515c;
        C6725p c6725p = this.f23503i;
        if (c6725p == null || (c6726qM29515c = c6725p.m29515c()) == null || (c6726q = c6726qM29515c.m29521c()) == null) {
            c6726q = new C6726q(0.0f, 0.0f);
        }
        C6725p c6725p2 = this.f23503i;
        if (c6725p2 == null || (c6726qM29516d = c6725p2.m29516d()) == null || (c6726q2 = c6726qM29516d.m29521c()) == null) {
            c6726q2 = new C6726q(0.0f, 0.0f);
        }
        C6725p c6725p3 = this.f23503i;
        if (c6725p3 == null || (c6726qM29513a = c6725p3.m29513a()) == null || (c6726q3 = c6726qM29513a.m29521c()) == null) {
            c6726q3 = new C6726q(0.0f, 0.0f);
        }
        C6725p c6725p4 = this.f23503i;
        if (c6725p4 == null || (c6726qM29514b = c6725p4.m29514b()) == null || (c6726q4 = c6726qM29514b.m29521c()) == null) {
            c6726q4 = new C6726q(0.0f, 0.0f);
        }
        this.f23505k.addRoundRect(this.f23504j, new float[]{m26436a(c6726q.m29519a(), this.f23501g, this.f23498d), m26436a(c6726q.m29520b(), this.f23501g, this.f23498d), m26436a(c6726q2.m29519a(), this.f23501g, this.f23498d), m26436a(c6726q2.m29520b(), this.f23501g, this.f23498d), m26436a(c6726q4.m29519a(), this.f23501g, this.f23498d), m26436a(c6726q4.m29520b(), this.f23501g, this.f23498d), m26436a(c6726q3.m29519a(), this.f23501g, this.f23498d), m26436a(c6726q3.m29520b(), this.f23501g, this.f23498d)}, Path.Direction.CW);
        canvas.drawPath(this.f23505k, this.f23502h);
    }

    /* JADX INFO: renamed from: d */
    private final PathEffect m26439d(EnumC6730u enumC6730u, float f10) {
        int i10 = a.f23506a[enumC6730u.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            float f11 = f10 * 3;
            return new DashPathEffect(new float[]{f11, f11, f11, f11}, 0.0f);
        }
        if (i10 == 3) {
            return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: j */
    private final void m26440j() {
        this.f23504j.set(getBounds());
        RectF rectF = this.f23504j;
        float f10 = rectF.top;
        float f11 = this.f23501g;
        float f12 = this.f23498d;
        float f13 = this.f23497c;
        rectF.top = f10 - (((f11 * 0.5f) + f12) - f13);
        rectF.bottom += ((f11 * 0.5f) + f12) - f13;
        rectF.left -= ((f11 * 0.5f) + f12) - f13;
        rectF.right += ((f11 * 0.5f) + f12) - f13;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C6725p c6725pM29492c;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f23501g == 0.0f) {
            return;
        }
        this.f23505k.reset();
        C6719j c6719j = this.f23496b;
        if (c6719j != null) {
            int layoutDirection = getLayoutDirection();
            Context context = this.f23495a;
            C4878z c4878z = C4878z.f19384a;
            c6725pM29492c = c6719j.m29492c(layoutDirection, context, c4878z.m21290f(getBounds().width()), c4878z.m21290f(getBounds().height()));
        } else {
            c6725pM29492c = null;
        }
        this.f23503i = c6725pM29492c;
        m26440j();
        C6725p c6725p = this.f23503i;
        if (c6725p == null || c6725p == null || !c6725p.m29517e()) {
            m26437b(canvas);
        } else {
            m26438c(canvas);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26441e(C6719j c6719j) {
        this.f23496b = c6719j;
    }

    /* JADX INFO: renamed from: f */
    public final void m26442f(int i10) {
        if (i10 != this.f23500f) {
            this.f23500f = i10;
            this.f23502h.setColor(i10);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m26443g(float f10) {
        if (f10 == this.f23498d) {
            return;
        }
        this.f23498d = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int alpha = this.f23502h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    /* JADX INFO: renamed from: h */
    public final void m26444h(EnumC6730u value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value != this.f23499e) {
            this.f23499e = value;
            this.f23502h.setPathEffect(m26439d(value, this.f23501g));
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m26445i(float f10) {
        if (f10 == this.f23501g) {
            return;
        }
        this.f23501g = f10;
        this.f23502h.setStrokeWidth(f10);
        this.f23502h.setPathEffect(m26439d(this.f23499e, f10));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f23502h.setAlpha(AbstractC9503a.m40371c((i10 / 255.0f) * (Color.alpha(this.f23500f) / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f23502h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
