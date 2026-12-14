package p075G2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import p051E2.C0511b;
import p051E2.C0514e;
import p051E2.InterfaceC0510a;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: G2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0783d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0510a f2564a;

    /* JADX INFO: renamed from: b */
    private final b f2565b;

    /* JADX INFO: renamed from: c */
    private final Paint f2566c;

    /* JADX INFO: renamed from: d */
    private final boolean f2567d;

    /* JADX INFO: renamed from: G2.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f2568a;

        static {
            int[] iArr = new int[c.values().length];
            f2568a = iArr;
            try {
                iArr[c.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2568a[c.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2568a[c.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2568a[c.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: G2.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo2385a(int i10, Bitmap bitmap);

        /* JADX INFO: renamed from: b */
        AbstractC1460a mo2386b(int i10);
    }

    /* JADX INFO: renamed from: G2.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum c {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT
    }

    public C0783d(InterfaceC0510a interfaceC0510a, boolean z10, b bVar) {
        this.f2564a = interfaceC0510a;
        this.f2565b = bVar;
        this.f2567d = z10;
        Paint paint = new Paint();
        this.f2566c = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    /* JADX INFO: renamed from: a */
    private void m3122a(Canvas canvas, C0511b c0511b) {
        int i10 = c0511b.f1666b;
        int i11 = c0511b.f1667c;
        canvas.drawRect(i10, i11, i10 + c0511b.f1668d, i11 + c0511b.f1669e, this.f2566c);
    }

    /* JADX INFO: renamed from: b */
    private c m3123b(int i10) {
        C0511b c0511bMo2036c = this.f2564a.mo2036c(i10);
        C0511b.b bVar = c0511bMo2036c.f1671g;
        if (bVar == C0511b.b.DISPOSE_DO_NOT) {
            return c.REQUIRED;
        }
        if (bVar == C0511b.b.DISPOSE_TO_BACKGROUND) {
            return m3124c(c0511bMo2036c) ? c.NOT_REQUIRED : c.REQUIRED;
        }
        return bVar == C0511b.b.DISPOSE_TO_PREVIOUS ? c.SKIP : c.ABORT;
    }

    /* JADX INFO: renamed from: c */
    private boolean m3124c(C0511b c0511b) {
        return c0511b.f1666b == 0 && c0511b.f1667c == 0 && c0511b.f1668d == this.f2564a.mo2043j() && c0511b.f1669e == this.f2564a.mo2041h();
    }

    /* JADX INFO: renamed from: d */
    private boolean m3125d(int i10) {
        if (i10 == 0) {
            return true;
        }
        C0511b c0511bMo2036c = this.f2564a.mo2036c(i10);
        C0511b c0511bMo2036c2 = this.f2564a.mo2036c(i10 - 1);
        if (c0511bMo2036c.f1670f == C0511b.a.NO_BLEND && m3124c(c0511bMo2036c)) {
            return true;
        }
        return c0511bMo2036c2.f1671g == C0511b.b.DISPOSE_TO_BACKGROUND && m3124c(c0511bMo2036c2);
    }

    /* JADX INFO: renamed from: e */
    private void m3126e(Bitmap bitmap) {
        C0514e c0514eMo2044k = this.f2564a.mo2044k();
        if (c0514eMo2044k == null) {
            return;
        }
        c0514eMo2044k.m2060c();
    }

    /* JADX INFO: renamed from: f */
    private int m3127f(int i10, Canvas canvas) {
        while (i10 >= 0) {
            int i11 = a.f2568a[m3123b(i10).ordinal()];
            if (i11 == 1) {
                C0511b c0511bMo2036c = this.f2564a.mo2036c(i10);
                AbstractC1460a abstractC1460aMo2386b = this.f2565b.mo2386b(i10);
                if (abstractC1460aMo2386b != null) {
                    try {
                        canvas.drawBitmap((Bitmap) abstractC1460aMo2386b.m5392B(), 0.0f, 0.0f, (Paint) null);
                        if (c0511bMo2036c.f1671g == C0511b.b.DISPOSE_TO_BACKGROUND) {
                            m3122a(canvas, c0511bMo2036c);
                        }
                        return i10 + 1;
                    } finally {
                        if (!this.f2567d) {
                            abstractC1460aMo2386b.close();
                        }
                    }
                }
                if (m3125d(i10)) {
                    return i10;
                }
                i10--;
            } else {
                if (i11 == 2) {
                    return i10 + 1;
                }
                if (i11 == 3) {
                    return i10;
                }
                i10--;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m3128g(int i10, Bitmap bitmap) {
        this.f2564a.mo2042i(i10, new Canvas(bitmap));
    }

    /* JADX INFO: renamed from: h */
    public void m3129h(int i10, Bitmap bitmap) {
        if (this.f2567d) {
            m3128g(i10, bitmap);
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        for (int iM3127f = !m3125d(i10) ? m3127f(i10 - 1, canvas) : i10; iM3127f < i10; iM3127f++) {
            C0511b c0511bMo2036c = this.f2564a.mo2036c(iM3127f);
            C0511b.b bVar = c0511bMo2036c.f1671g;
            if (bVar != C0511b.b.DISPOSE_TO_PREVIOUS) {
                if (c0511bMo2036c.f1670f == C0511b.a.NO_BLEND) {
                    m3122a(canvas, c0511bMo2036c);
                }
                this.f2564a.mo2038e(iM3127f, canvas);
                this.f2565b.mo2385a(iM3127f, bitmap);
                if (bVar == C0511b.b.DISPOSE_TO_BACKGROUND) {
                    m3122a(canvas, c0511bMo2036c);
                }
            }
        }
        C0511b c0511bMo2036c2 = this.f2564a.mo2036c(i10);
        if (c0511bMo2036c2.f1670f == C0511b.a.NO_BLEND) {
            m3122a(canvas, c0511bMo2036c2);
        }
        this.f2564a.mo2038e(i10, canvas);
        m3126e(bitmap);
    }
}
