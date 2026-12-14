package p075G2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import p051E2.C0511b;
import p051E2.C0514e;
import p051E2.InterfaceC0510a;
import p051E2.InterfaceC0512c;
import p051E2.InterfaceC0513d;
import p087H2.C0854a;

/* JADX INFO: renamed from: G2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0780a implements InterfaceC0510a {

    /* JADX INFO: renamed from: a */
    private final C0854a f2544a;

    /* JADX INFO: renamed from: b */
    private final C0514e f2545b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0512c f2546c;

    /* JADX INFO: renamed from: d */
    private final Rect f2547d;

    /* JADX INFO: renamed from: e */
    private final int[] f2548e;

    /* JADX INFO: renamed from: f */
    private final int[] f2549f;

    /* JADX INFO: renamed from: g */
    private final int f2550g;

    /* JADX INFO: renamed from: h */
    private final C0511b[] f2551h;

    /* JADX INFO: renamed from: i */
    private final Rect f2552i = new Rect();

    /* JADX INFO: renamed from: j */
    private final Rect f2553j = new Rect();

    /* JADX INFO: renamed from: k */
    private final boolean f2554k;

    /* JADX INFO: renamed from: l */
    private final Paint f2555l;

    /* JADX INFO: renamed from: m */
    private Bitmap f2556m;

    public C0780a(C0854a c0854a, C0514e c0514e, Rect rect, boolean z10) {
        this.f2544a = c0854a;
        this.f2545b = c0514e;
        InterfaceC0512c interfaceC0512cM2061d = c0514e.m2061d();
        this.f2546c = interfaceC0512cM2061d;
        int[] iArrMo2047C = interfaceC0512cM2061d.mo2047C();
        this.f2548e = iArrMo2047C;
        c0854a.m3304a(iArrMo2047C);
        this.f2550g = c0854a.m3306c(iArrMo2047C);
        this.f2549f = c0854a.m3305b(iArrMo2047C);
        this.f2547d = m3105m(interfaceC0512cM2061d, rect);
        this.f2554k = z10;
        this.f2551h = new C0511b[interfaceC0512cM2061d.mo2048a()];
        for (int i10 = 0; i10 < this.f2546c.mo2048a(); i10++) {
            this.f2551h[i10] = this.f2546c.mo2050c(i10);
        }
        Paint paint = new Paint();
        this.f2555l = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* JADX INFO: renamed from: l */
    private synchronized void m3104l() {
        Bitmap bitmap = this.f2556m;
        if (bitmap != null) {
            bitmap.recycle();
            this.f2556m = null;
        }
    }

    /* JADX INFO: renamed from: m */
    private static Rect m3105m(InterfaceC0512c interfaceC0512c, Rect rect) {
        return rect == null ? new Rect(0, 0, interfaceC0512c.getWidth(), interfaceC0512c.getHeight()) : new Rect(0, 0, Math.min(rect.width(), interfaceC0512c.getWidth()), Math.min(rect.height(), interfaceC0512c.getHeight()));
    }

    /* JADX INFO: renamed from: n */
    private void m3106n(Canvas canvas, float f10, float f11, C0511b c0511b) {
        if (c0511b.f1671g == C0511b.b.DISPOSE_TO_BACKGROUND) {
            int iCeil = (int) Math.ceil(c0511b.f1668d * f10);
            int iCeil2 = (int) Math.ceil(c0511b.f1669e * f11);
            int iCeil3 = (int) Math.ceil(c0511b.f1666b * f10);
            int iCeil4 = (int) Math.ceil(c0511b.f1667c * f11);
            canvas.drawRect(new Rect(iCeil3, iCeil4, iCeil + iCeil3, iCeil2 + iCeil4), this.f2555l);
        }
    }

    /* JADX INFO: renamed from: o */
    private synchronized Bitmap m3107o(int i10, int i11) {
        try {
            Bitmap bitmap = this.f2556m;
            if (bitmap != null && (bitmap.getWidth() < i10 || this.f2556m.getHeight() < i11)) {
                m3104l();
            }
            if (this.f2556m == null) {
                this.f2556m = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            }
            this.f2556m.eraseColor(0);
        } catch (Throwable th) {
            throw th;
        }
        return this.f2556m;
    }

    /* JADX INFO: renamed from: p */
    private void m3108p(Canvas canvas, InterfaceC0513d interfaceC0513d) {
        int width;
        int height;
        int iMo2055c;
        int iMo2056d;
        if (this.f2554k) {
            float fMax = Math.max(interfaceC0513d.getWidth() / Math.min(interfaceC0513d.getWidth(), canvas.getWidth()), interfaceC0513d.getHeight() / Math.min(interfaceC0513d.getHeight(), canvas.getHeight()));
            width = (int) (interfaceC0513d.getWidth() / fMax);
            height = (int) (interfaceC0513d.getHeight() / fMax);
            iMo2055c = (int) (interfaceC0513d.mo2055c() / fMax);
            iMo2056d = (int) (interfaceC0513d.mo2056d() / fMax);
        } else {
            width = interfaceC0513d.getWidth();
            height = interfaceC0513d.getHeight();
            iMo2055c = interfaceC0513d.mo2055c();
            iMo2056d = interfaceC0513d.mo2056d();
        }
        synchronized (this) {
            Bitmap bitmapM3107o = m3107o(width, height);
            this.f2556m = bitmapM3107o;
            interfaceC0513d.mo2054b(width, height, bitmapM3107o);
            canvas.save();
            canvas.translate(iMo2055c, iMo2056d);
            canvas.drawBitmap(this.f2556m, 0.0f, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m3109q(Canvas canvas, InterfaceC0513d interfaceC0513d) {
        double dWidth = ((double) this.f2547d.width()) / ((double) this.f2546c.getWidth());
        double dHeight = ((double) this.f2547d.height()) / ((double) this.f2546c.getHeight());
        int iRound = (int) Math.round(((double) interfaceC0513d.getWidth()) * dWidth);
        int iRound2 = (int) Math.round(((double) interfaceC0513d.getHeight()) * dHeight);
        int iMo2055c = (int) (((double) interfaceC0513d.mo2055c()) * dWidth);
        int iMo2056d = (int) (((double) interfaceC0513d.mo2056d()) * dHeight);
        synchronized (this) {
            try {
                int iWidth = this.f2547d.width();
                int iHeight = this.f2547d.height();
                m3107o(iWidth, iHeight);
                Bitmap bitmap = this.f2556m;
                if (bitmap != null) {
                    interfaceC0513d.mo2054b(iRound, iRound2, bitmap);
                }
                this.f2552i.set(0, 0, iWidth, iHeight);
                this.f2553j.set(iMo2055c, iMo2056d, iWidth + iMo2055c, iHeight + iMo2056d);
                Bitmap bitmap2 = this.f2556m;
                if (bitmap2 != null) {
                    canvas.drawBitmap(bitmap2, this.f2552i, this.f2553j, (Paint) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private void m3110r(Canvas canvas, InterfaceC0513d interfaceC0513d, C0511b c0511b, C0511b c0511b2) {
        Rect rect = this.f2547d;
        if (rect == null || rect.width() <= 0 || this.f2547d.height() <= 0) {
            return;
        }
        float width = canvas.getWidth() / this.f2547d.width();
        if (c0511b2 != null) {
            m3106n(canvas, width, width, c0511b2);
        }
        int width2 = interfaceC0513d.getWidth();
        int height = interfaceC0513d.getHeight();
        Rect rect2 = new Rect(0, 0, width2, height);
        int i10 = (int) (width2 * width);
        int i11 = (int) (height * width);
        int iMo2055c = (int) (interfaceC0513d.mo2055c() * width);
        int iMo2056d = (int) (interfaceC0513d.mo2056d() * width);
        Rect rect3 = new Rect(iMo2055c, iMo2056d, i10 + iMo2055c, i11 + iMo2056d);
        if (c0511b.f1670f == C0511b.a.NO_BLEND) {
            canvas.drawRect(rect3, this.f2555l);
        }
        synchronized (this) {
            Bitmap bitmapM3107o = m3107o(width2, height);
            interfaceC0513d.mo2054b(width2, height, bitmapM3107o);
            canvas.drawBitmap(bitmapM3107o, rect2, rect3, (Paint) null);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m3111s(Canvas canvas, InterfaceC0513d interfaceC0513d, C0511b c0511b, C0511b c0511b2) {
        float f10;
        float f11;
        float f12;
        float f13;
        int width = this.f2546c.getWidth();
        int height = this.f2546c.getHeight();
        float f14 = width;
        float f15 = height;
        int width2 = interfaceC0513d.getWidth();
        int height2 = interfaceC0513d.getHeight();
        int iMo2055c = interfaceC0513d.mo2055c();
        int iMo2056d = interfaceC0513d.mo2056d();
        if (f14 > canvas.getWidth() || f15 > canvas.getHeight()) {
            int iMin = Math.min(canvas.getWidth(), width);
            int iMin2 = Math.min(canvas.getHeight(), height);
            float f16 = f14 / f15;
            if (iMin > iMin2) {
                f11 = iMin;
                f10 = f11 / f16;
            } else {
                f10 = iMin2;
                f11 = f10 * f16;
            }
            f12 = f11 / f14;
            f13 = f10 / f15;
            width2 = (int) Math.ceil(interfaceC0513d.getWidth() * f12);
            height2 = (int) Math.ceil(interfaceC0513d.getHeight() * f13);
            iMo2055c = (int) Math.ceil(interfaceC0513d.mo2055c() * f12);
            iMo2056d = (int) Math.ceil(interfaceC0513d.mo2056d() * f13);
        } else {
            f12 = 1.0f;
            f13 = 1.0f;
        }
        Rect rect = new Rect(0, 0, width2, height2);
        Rect rect2 = new Rect(iMo2055c, iMo2056d, iMo2055c + width2, iMo2056d + height2);
        if (c0511b2 != null) {
            m3106n(canvas, f12, f13, c0511b2);
        }
        if (c0511b.f1670f == C0511b.a.NO_BLEND) {
            canvas.drawRect(rect2, this.f2555l);
        }
        synchronized (this) {
            Bitmap bitmapM3107o = m3107o(width2, height2);
            interfaceC0513d.mo2054b(width2, height2, bitmapM3107o);
            canvas.drawBitmap(bitmapM3107o, rect, rect2, (Paint) null);
        }
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: a */
    public int mo2034a() {
        return this.f2546c.mo2048a();
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: b */
    public int mo2035b() {
        return this.f2546c.mo2049b();
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: c */
    public C0511b mo2036c(int i10) {
        return this.f2551h[i10];
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: d */
    public int mo2037d() {
        return this.f2550g;
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: e */
    public void mo2038e(int i10, Canvas canvas) {
        InterfaceC0513d interfaceC0513dMo2045A = this.f2546c.mo2045A(i10);
        try {
            if (interfaceC0513dMo2045A.getWidth() > 0 && interfaceC0513dMo2045A.getHeight() > 0) {
                if (this.f2546c.mo2046B()) {
                    m3109q(canvas, interfaceC0513dMo2045A);
                } else {
                    m3108p(canvas, interfaceC0513dMo2045A);
                }
            }
        } finally {
            interfaceC0513dMo2045A.mo2053a();
        }
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: f */
    public int mo2039f(int i10) {
        return this.f2548e[i10];
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: g */
    public InterfaceC0510a mo2040g(Rect rect) {
        return m3105m(this.f2546c, rect).equals(this.f2547d) ? this : new C0780a(this.f2544a, this.f2545b, rect, this.f2554k);
    }

    @Override // p051E2.InterfaceC0510a
    public int getHeight() {
        return this.f2546c.getHeight();
    }

    @Override // p051E2.InterfaceC0510a
    public int getWidth() {
        return this.f2546c.getWidth();
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: h */
    public int mo2041h() {
        return this.f2547d.height();
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: i */
    public void mo2042i(int i10, Canvas canvas) {
        InterfaceC0513d interfaceC0513dMo2045A = this.f2546c.mo2045A(i10);
        C0511b c0511bMo2050c = this.f2546c.mo2050c(i10);
        C0511b c0511bMo2050c2 = i10 == 0 ? null : this.f2546c.mo2050c(i10 - 1);
        try {
            if (interfaceC0513dMo2045A.getWidth() > 0 && interfaceC0513dMo2045A.getHeight() > 0) {
                if (this.f2546c.mo2046B()) {
                    m3111s(canvas, interfaceC0513dMo2045A, c0511bMo2050c, c0511bMo2050c2);
                } else {
                    m3110r(canvas, interfaceC0513dMo2045A, c0511bMo2050c, c0511bMo2050c2);
                }
            }
        } finally {
            interfaceC0513dMo2045A.mo2053a();
        }
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: j */
    public int mo2043j() {
        return this.f2547d.width();
    }

    @Override // p051E2.InterfaceC0510a
    /* JADX INFO: renamed from: k */
    public C0514e mo2044k() {
        return this.f2545b;
    }
}
