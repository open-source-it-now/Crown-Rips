package p352d2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p365e2.InterfaceC6104b;
import p379f2.InterfaceC6441q;

/* JADX INFO: renamed from: d2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6006a extends Drawable implements InterfaceC6104b {

    /* JADX INFO: renamed from: A */
    private long f22831A;

    /* JADX INFO: renamed from: B */
    private String f22832B;

    /* JADX INFO: renamed from: a */
    private String f22835a;

    /* JADX INFO: renamed from: b */
    private String f22836b;

    /* JADX INFO: renamed from: c */
    private int f22837c;

    /* JADX INFO: renamed from: d */
    private int f22838d;

    /* JADX INFO: renamed from: e */
    private int f22839e;

    /* JADX INFO: renamed from: f */
    private String f22840f;

    /* JADX INFO: renamed from: i */
    private InterfaceC6441q f22841i;

    /* JADX INFO: renamed from: o */
    private int f22843o;

    /* JADX INFO: renamed from: p */
    private int f22844p;

    /* JADX INFO: renamed from: v */
    private int f22850v;

    /* JADX INFO: renamed from: w */
    private int f22851w;

    /* JADX INFO: renamed from: x */
    private int f22852x;

    /* JADX INFO: renamed from: y */
    private int f22853y;

    /* JADX INFO: renamed from: z */
    private int f22854z;

    /* JADX INFO: renamed from: n */
    private HashMap f22842n = new HashMap();

    /* JADX INFO: renamed from: q */
    private int f22845q = 80;

    /* JADX INFO: renamed from: r */
    private final Paint f22846r = new Paint(1);

    /* JADX INFO: renamed from: s */
    private final Matrix f22847s = new Matrix();

    /* JADX INFO: renamed from: t */
    private final Rect f22848t = new Rect();

    /* JADX INFO: renamed from: u */
    private final RectF f22849u = new RectF();

    /* JADX INFO: renamed from: C */
    private int f22833C = -1;

    /* JADX INFO: renamed from: D */
    private int f22834D = 0;

    public C6006a() {
        m25530i();
    }

    /* JADX INFO: renamed from: c */
    private void m25522c(Canvas canvas, String str, Object obj) {
        m25524e(canvas, str, String.valueOf(obj), -1);
    }

    /* JADX INFO: renamed from: d */
    private void m25523d(Canvas canvas, String str, String str2) {
        m25524e(canvas, str, str2, -1);
    }

    /* JADX INFO: renamed from: e */
    private void m25524e(Canvas canvas, String str, String str2, int i10) {
        String str3 = str + ": ";
        float fMeasureText = this.f22846r.measureText(str3);
        float fMeasureText2 = this.f22846r.measureText(str2);
        this.f22846r.setColor(1711276032);
        int i11 = this.f22853y;
        int i12 = this.f22854z;
        canvas.drawRect(i11 - 4, i12 + 8, i11 + fMeasureText + fMeasureText2 + 4.0f, i12 + this.f22852x + 8, this.f22846r);
        this.f22846r.setColor(-1);
        canvas.drawText(str3, this.f22853y, this.f22854z, this.f22846r);
        this.f22846r.setColor(i10);
        canvas.drawText(str2, this.f22853y + fMeasureText, this.f22854z, this.f22846r);
        this.f22854z += this.f22852x;
    }

    /* JADX INFO: renamed from: g */
    private static String m25525g(String str, Object... objArr) {
        return objArr == null ? str : String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: h */
    private void m25526h(Rect rect, int i10, int i11) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i11, rect.height() / i10)));
        this.f22846r.setTextSize(iMin);
        int i12 = iMin + 8;
        this.f22852x = i12;
        int i13 = this.f22845q;
        if (i13 == 80) {
            this.f22852x = i12 * (-1);
        }
        this.f22850v = rect.left + 10;
        this.f22851w = i13 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // p365e2.InterfaceC6104b
    /* JADX INFO: renamed from: a */
    public void mo25527a(long j10) {
        this.f22831A = j10;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: b */
    public void m25528b(String str, String str2) {
        this.f22842n.put(str, str2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f22846r.setStyle(Paint.Style.STROKE);
        this.f22846r.setStrokeWidth(2.0f);
        this.f22846r.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f22846r);
        Paint paint = this.f22846r;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f22846r.setColor(this.f22834D);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f22846r);
        this.f22846r.setStyle(style);
        this.f22846r.setStrokeWidth(0.0f);
        this.f22846r.setColor(-1);
        this.f22853y = this.f22850v;
        this.f22854z = this.f22851w;
        String str = this.f22836b;
        if (str != null) {
            m25523d(canvas, "IDs", m25525g("%s, %s", this.f22835a, str));
        } else {
            m25523d(canvas, "ID", this.f22835a);
        }
        m25523d(canvas, "D", m25525g("%dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height())));
        if (bounds.height() > 0) {
            m25522c(canvas, "DAR", Float.valueOf(bounds.width() / bounds.height()));
        }
        m25524e(canvas, "I", m25525g("%dx%d", Integer.valueOf(this.f22837c), Integer.valueOf(this.f22838d)), m25529f(this.f22837c, this.f22838d, this.f22841i));
        int i10 = this.f22838d;
        if (i10 > 0) {
            m25522c(canvas, "IAR", Float.valueOf(this.f22837c / i10));
        }
        m25523d(canvas, "I", m25525g("%d KiB", Integer.valueOf(this.f22839e / UserVerificationMethods.USER_VERIFY_ALL)));
        String str2 = this.f22840f;
        if (str2 != null) {
            m25523d(canvas, "i format", str2);
        }
        int i11 = this.f22843o;
        if (i11 > 0) {
            m25523d(canvas, "anim", m25525g("f %d, l %d", Integer.valueOf(i11), Integer.valueOf(this.f22844p)));
        }
        InterfaceC6441q interfaceC6441q = this.f22841i;
        if (interfaceC6441q != null) {
            m25522c(canvas, "scale", interfaceC6441q);
        }
        long j10 = this.f22831A;
        if (j10 >= 0) {
            m25523d(canvas, "t", m25525g("%d ms", Long.valueOf(j10)));
        }
        String str3 = this.f22832B;
        if (str3 != null) {
            m25524e(canvas, "origin", str3, this.f22833C);
        }
        for (Map.Entry entry : this.f22842n.entrySet()) {
            m25523d(canvas, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: f */
    int m25529f(int i10, int i11, InterfaceC6441q interfaceC6441q) {
        int i12;
        int i13;
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i10 > 0 && i11 > 0) {
            if (interfaceC6441q != null) {
                Rect rect = this.f22848t;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.f22847s.reset();
                i12 = i10;
                i13 = i11;
                interfaceC6441q.mo27459a(this.f22847s, this.f22848t, i12, i13, 0.0f, 0.0f);
                RectF rectF = this.f22849u;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i12;
                rectF.bottom = i13;
                this.f22847s.mapRect(rectF);
                int iWidth2 = (int) this.f22849u.width();
                int iHeight2 = (int) this.f22849u.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            } else {
                i12 = i10;
                i13 = i11;
            }
            float f10 = iWidth;
            float f11 = f10 * 0.1f;
            float f12 = f10 * 0.5f;
            float f13 = iHeight;
            float f14 = 0.1f * f13;
            float f15 = f13 * 0.5f;
            int iAbs = Math.abs(i12 - iWidth);
            int iAbs2 = Math.abs(i13 - iHeight);
            float f16 = iAbs;
            if (f16 < f11 && iAbs2 < f14) {
                return -16711936;
            }
            if (f16 < f12 && iAbs2 < f15) {
                return -256;
            }
        }
        return -65536;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: i */
    public void m25530i() {
        this.f22837c = -1;
        this.f22838d = -1;
        this.f22839e = -1;
        this.f22842n = new HashMap();
        this.f22843o = -1;
        this.f22844p = -1;
        this.f22840f = null;
        m25531j(null);
        this.f22831A = -1L;
        this.f22832B = null;
        this.f22833C = -1;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: j */
    public void m25531j(String str) {
        if (str == null) {
            str = DevicePublicKeyStringDef.NONE;
        }
        this.f22835a = str;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: k */
    public void m25532k(int i10, int i11) {
        this.f22837c = i10;
        this.f22838d = i11;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    public void m25533l(int i10) {
        this.f22839e = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m25534m(InterfaceC6441q interfaceC6441q) {
        this.f22841i = interfaceC6441q;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m25526h(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
