package p217S0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p229T0.C2355a;
import p265W0.EnumC2746a;
import p277X0.C2803a;
import p277X0.C2804b;
import p289Y0.C2902c;
import p289Y0.C2904e;
import p289Y0.C2907h;
import p328b1.C3972c;
import p351d1.AbstractC6001v;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6412j;
import p378f1.AbstractC6418p;
import p378f1.ChoreographerFrameCallbackC6410h;
import p378f1.ThreadFactoryC6408f;
import p391g1.C6645c;

/* JADX INFO: renamed from: S0.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2250L extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: b0 */
    private static final boolean f7591b0 = false;

    /* JADX INFO: renamed from: c0 */
    private static final List f7592c0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");

    /* JADX INFO: renamed from: d0 */
    private static final Executor f7593d0 = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC6408f());

    /* JADX INFO: renamed from: A */
    private boolean f7594A;

    /* JADX INFO: renamed from: B */
    private boolean f7595B;

    /* JADX INFO: renamed from: C */
    private boolean f7596C;

    /* JADX INFO: renamed from: D */
    private boolean f7597D;

    /* JADX INFO: renamed from: E */
    private EnumC2265a0 f7598E;

    /* JADX INFO: renamed from: F */
    private boolean f7599F;

    /* JADX INFO: renamed from: G */
    private final Matrix f7600G;

    /* JADX INFO: renamed from: H */
    private Bitmap f7601H;

    /* JADX INFO: renamed from: I */
    private Canvas f7602I;

    /* JADX INFO: renamed from: J */
    private Rect f7603J;

    /* JADX INFO: renamed from: K */
    private RectF f7604K;

    /* JADX INFO: renamed from: L */
    private Paint f7605L;

    /* JADX INFO: renamed from: M */
    private Rect f7606M;

    /* JADX INFO: renamed from: N */
    private Rect f7607N;

    /* JADX INFO: renamed from: O */
    private RectF f7608O;

    /* JADX INFO: renamed from: P */
    private RectF f7609P;

    /* JADX INFO: renamed from: Q */
    private Matrix f7610Q;

    /* JADX INFO: renamed from: R */
    private float[] f7611R;

    /* JADX INFO: renamed from: S */
    private Matrix f7612S;

    /* JADX INFO: renamed from: T */
    private boolean f7613T;

    /* JADX INFO: renamed from: U */
    private EnumC2264a f7614U;

    /* JADX INFO: renamed from: V */
    private final ValueAnimator.AnimatorUpdateListener f7615V;

    /* JADX INFO: renamed from: W */
    private final Semaphore f7616W;

    /* JADX INFO: renamed from: X */
    private Handler f7617X;

    /* JADX INFO: renamed from: Y */
    private Runnable f7618Y;

    /* JADX INFO: renamed from: Z */
    private final Runnable f7619Z;

    /* JADX INFO: renamed from: a */
    private C2277k f7620a;

    /* JADX INFO: renamed from: a0 */
    private float f7621a0;

    /* JADX INFO: renamed from: b */
    private final ChoreographerFrameCallbackC6410h f7622b;

    /* JADX INFO: renamed from: c */
    private boolean f7623c;

    /* JADX INFO: renamed from: d */
    private boolean f7624d;

    /* JADX INFO: renamed from: e */
    private boolean f7625e;

    /* JADX INFO: renamed from: f */
    private b f7626f;

    /* JADX INFO: renamed from: i */
    private final ArrayList f7627i;

    /* JADX INFO: renamed from: n */
    private C2804b f7628n;

    /* JADX INFO: renamed from: o */
    private String f7629o;

    /* JADX INFO: renamed from: p */
    private C2803a f7630p;

    /* JADX INFO: renamed from: q */
    private Map f7631q;

    /* JADX INFO: renamed from: r */
    String f7632r;

    /* JADX INFO: renamed from: s */
    AbstractC2266b f7633s;

    /* JADX INFO: renamed from: t */
    C2269c0 f7634t;

    /* JADX INFO: renamed from: u */
    private final C2252N f7635u;

    /* JADX INFO: renamed from: v */
    private boolean f7636v;

    /* JADX INFO: renamed from: w */
    private boolean f7637w;

    /* JADX INFO: renamed from: x */
    private C3972c f7638x;

    /* JADX INFO: renamed from: y */
    private int f7639y;

    /* JADX INFO: renamed from: z */
    private boolean f7640z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0.L$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo8697a(C2277k c2277k);
    }

    /* JADX INFO: renamed from: S0.L$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    public C2250L() {
        ChoreographerFrameCallbackC6410h choreographerFrameCallbackC6410h = new ChoreographerFrameCallbackC6410h();
        this.f7622b = choreographerFrameCallbackC6410h;
        this.f7623c = true;
        this.f7624d = false;
        this.f7625e = false;
        this.f7626f = b.NONE;
        this.f7627i = new ArrayList();
        this.f7635u = new C2252N();
        this.f7636v = false;
        this.f7637w = true;
        this.f7639y = JfifUtil.MARKER_FIRST_BYTE;
        this.f7597D = false;
        this.f7598E = EnumC2265a0.AUTOMATIC;
        this.f7599F = false;
        this.f7600G = new Matrix();
        this.f7611R = new float[9];
        this.f7613T = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: S0.F
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C2250L.m8711g(this.f7582a, valueAnimator);
            }
        };
        this.f7615V = animatorUpdateListener;
        this.f7616W = new Semaphore(1);
        this.f7619Z = new Runnable() { // from class: S0.G
            @Override // java.lang.Runnable
            public final void run() {
                C2250L.m8717k(this.f7583a);
            }
        };
        this.f7621a0 = -3.4028235E38f;
        choreographerFrameCallbackC6410h.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: C */
    private void m8698C(int i10, int i11) {
        Bitmap bitmap = this.f7601H;
        if (bitmap == null || bitmap.getWidth() < i10 || this.f7601H.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.f7601H = bitmapCreateBitmap;
            this.f7602I.setBitmap(bitmapCreateBitmap);
            this.f7613T = true;
            return;
        }
        if (this.f7601H.getWidth() > i10 || this.f7601H.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f7601H, 0, 0, i10, i11);
            this.f7601H = bitmapCreateBitmap2;
            this.f7602I.setBitmap(bitmapCreateBitmap2);
            this.f7613T = true;
        }
    }

    /* JADX INFO: renamed from: D */
    private void m8699D() {
        if (this.f7602I != null) {
            return;
        }
        this.f7602I = new Canvas();
        this.f7609P = new RectF();
        this.f7610Q = new Matrix();
        this.f7612S = new Matrix();
        this.f7603J = new Rect();
        this.f7604K = new RectF();
        this.f7605L = new C2355a();
        this.f7606M = new Rect();
        this.f7607N = new Rect();
        this.f7608O = new RectF();
    }

    /* JADX INFO: renamed from: K */
    private Context m8700K() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    private C2803a m8701L() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f7630p == null) {
            C2803a c2803a = new C2803a(getCallback(), this.f7633s);
            this.f7630p = c2803a;
            String str = this.f7632r;
            if (str != null) {
                c2803a.m10904c(str);
            }
        }
        return this.f7630p;
    }

    /* JADX INFO: renamed from: N */
    private C2804b m8702N() {
        C2804b c2804b = this.f7628n;
        if (c2804b != null && !c2804b.m10908b(m8700K())) {
            this.f7628n = null;
        }
        if (this.f7628n == null) {
            this.f7628n = new C2804b(getCallback(), this.f7629o, null, this.f7620a.m8899j());
        }
        return this.f7628n;
    }

    /* JADX INFO: renamed from: X0 */
    private boolean m8703X0() {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            return false;
        }
        float f10 = this.f7621a0;
        float fM27323m = this.f7622b.m27323m();
        this.f7621a0 = fM27323m;
        return Math.abs(fM27323m - f10) * c2277k.m8893d() >= 50.0f;
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m8707c0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m8711g(C2250L c2250l, ValueAnimator valueAnimator) {
        if (c2250l.m8738F()) {
            c2250l.invalidateSelf();
            return;
        }
        C3972c c3972c = c2250l.f7638x;
        if (c3972c != null) {
            c3972c.mo18117N(c2250l.f7622b.m27323m());
        }
    }

    /* JADX INFO: renamed from: i0 */
    private static boolean m8714i0(float f10) {
        return (Float.isNaN(f10) || Float.isInfinite(f10)) ? false : true;
    }

    /* JADX INFO: renamed from: j0 */
    private static boolean m8716j0(RectF rectF) {
        return m8714i0(rectF.left) && m8714i0(rectF.top) && m8714i0(rectF.right) && m8714i0(rectF.bottom);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m8717k(final C2250L c2250l) {
        C3972c c3972c = c2250l.f7638x;
        if (c3972c == null) {
            return;
        }
        try {
            c2250l.f7616W.acquire();
            c3972c.mo18117N(c2250l.f7622b.m27323m());
            if (f7591b0 && c2250l.f7613T) {
                if (c2250l.f7617X == null) {
                    c2250l.f7617X = new Handler(Looper.getMainLooper());
                    c2250l.f7618Y = new Runnable() { // from class: S0.B
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2250L.m8721n(this.f7576a);
                        }
                    };
                }
                c2250l.f7617X.post(c2250l.f7618Y);
            }
        } catch (InterruptedException unused) {
        } finally {
            c2250l.f7616W.release();
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m8720m0(Canvas canvas, C3972c c3972c) {
        if (this.f7620a == null || c3972c == null) {
            return;
        }
        m8699D();
        canvas.getMatrix(this.f7610Q);
        canvas.getClipBounds(this.f7603J);
        m8727x(this.f7603J, this.f7604K);
        this.f7610Q.mapRect(this.f7604K);
        m8728y(this.f7604K, this.f7603J);
        if (this.f7637w) {
            this.f7609P.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c3972c.mo9477f(this.f7609P, null, false);
        }
        this.f7610Q.mapRect(this.f7609P);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m8724q0(this.f7609P, fWidth, fHeight);
        if (!m8707c0()) {
            RectF rectF = this.f7609P;
            Rect rect = this.f7603J;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        if (!m8716j0(this.f7609P)) {
            AbstractC6407e.m27306c("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.f7609P.width());
        int iCeil2 = (int) Math.ceil(this.f7609P.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            AbstractC6407e.m27306c("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j10 = ((long) iCeil) * ((long) iCeil2);
        if (j10 > 50000000) {
            AbstractC6407e.m27306c("Skipping software rendering: bitmap request exceeds safe pixel count (" + j10 + ")");
            return;
        }
        m8698C(iCeil, iCeil2);
        if (this.f7613T) {
            this.f7610Q.getValues(this.f7611R);
            float[] fArr = this.f7611R;
            float f10 = fArr[0];
            float f11 = fArr[4];
            this.f7600G.set(this.f7610Q);
            this.f7600G.preScale(fWidth, fHeight);
            Matrix matrix = this.f7600G;
            RectF rectF2 = this.f7609P;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f7600G.postScale(1.0f / f10, 1.0f / f11);
            this.f7601H.eraseColor(0);
            this.f7602I.setMatrix(AbstractC6418p.f24746a);
            this.f7602I.scale(f10, f11);
            c3972c.mo9475d(this.f7602I, this.f7600G, this.f7639y, null);
            this.f7610Q.invert(this.f7612S);
            this.f7612S.mapRect(this.f7608O, this.f7609P);
            m8728y(this.f7608O, this.f7607N);
        }
        this.f7606M.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f7601H, this.f7606M, this.f7607N, this.f7605L);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m8721n(C2250L c2250l) {
        Drawable.Callback callback = c2250l.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(c2250l);
        }
    }

    /* JADX INFO: renamed from: q0 */
    private void m8724q0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    /* JADX INFO: renamed from: t */
    private void m8725t() {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            return;
        }
        C3972c c3972c = new C3972c(this, AbstractC6001v.m25511a(c2277k), c2277k.m8900k(), c2277k);
        this.f7638x = c3972c;
        if (this.f7594A) {
            c3972c.mo18115L(true);
        }
        this.f7638x.m18124R(this.f7637w);
    }

    /* JADX INFO: renamed from: w */
    private void m8726w() {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            return;
        }
        this.f7599F = this.f7598E.m8836b(Build.VERSION.SDK_INT, c2277k.m8906q(), c2277k.m8902m());
    }

    /* JADX INFO: renamed from: x */
    private void m8727x(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: y */
    private void m8728y(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: z */
    private void m8729z(Canvas canvas) {
        C3972c c3972c = this.f7638x;
        C2277k c2277k = this.f7620a;
        if (c3972c == null || c2277k == null) {
            return;
        }
        this.f7600G.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / c2277k.m8891b().width();
            float fHeight = bounds.height() / c2277k.m8891b().height();
            this.f7600G.preTranslate(bounds.left, bounds.top);
            this.f7600G.preScale(fWidth, fHeight);
        }
        c3972c.mo9475d(canvas, this.f7600G, this.f7639y, null);
    }

    /* JADX INFO: renamed from: A */
    public void m8730A(EnumC2251M enumC2251M, boolean z10) {
        boolean zM8803a = this.f7635u.m8803a(enumC2251M, z10);
        if (this.f7620a == null || !zM8803a) {
            return;
        }
        m8725t();
    }

    /* JADX INFO: renamed from: A0 */
    public void m8731A0(final int i10) {
        if (this.f7620a == null) {
            this.f7627i.add(new a() { // from class: S0.K
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7589a.m8731A0(i10);
                }
            });
        } else {
            this.f7622b.m27315B(i10);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m8732B() {
        this.f7627i.clear();
        this.f7622b.m27322l();
        if (isVisible()) {
            return;
        }
        this.f7626f = b.NONE;
    }

    /* JADX INFO: renamed from: B0 */
    public void m8733B0(boolean z10) {
        this.f7624d = z10;
    }

    /* JADX INFO: renamed from: C0 */
    public void m8734C0(InterfaceC2268c interfaceC2268c) {
        C2804b c2804b = this.f7628n;
        if (c2804b != null) {
            c2804b.m10909d(interfaceC2268c);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public void m8735D0(String str) {
        this.f7629o = str;
    }

    /* JADX INFO: renamed from: E */
    public EnumC2264a m8736E() {
        EnumC2264a enumC2264a = this.f7614U;
        return enumC2264a != null ? enumC2264a : AbstractC2271e.m8850d();
    }

    /* JADX INFO: renamed from: E0 */
    public void m8737E0(boolean z10) {
        this.f7636v = z10;
    }

    /* JADX INFO: renamed from: F */
    public boolean m8738F() {
        return m8736E() == EnumC2264a.ENABLED;
    }

    /* JADX INFO: renamed from: F0 */
    public void m8739F0(final int i10) {
        if (this.f7620a == null) {
            this.f7627i.add(new a() { // from class: S0.x
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7847a.m8739F0(i10);
                }
            });
        } else {
            this.f7622b.m27316C(i10 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: G */
    public Bitmap m8740G(String str) {
        C2804b c2804bM8702N = m8702N();
        if (c2804bM8702N != null) {
            return c2804bM8702N.m10907a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public void m8741G0(final String str) {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            this.f7627i.add(new a() { // from class: S0.D
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k2) {
                    this.f7578a.m8741G0(str);
                }
            });
            return;
        }
        C2907h c2907hM8901l = c2277k.m8901l(str);
        if (c2907hM8901l != null) {
            m8739F0((int) (c2907hM8901l.f10424b + c2907hM8901l.f10425c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: H */
    public boolean m8742H() {
        return this.f7597D;
    }

    /* JADX INFO: renamed from: H0 */
    public void m8743H0(final float f10) {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            this.f7627i.add(new a() { // from class: S0.A
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k2) {
                    this.f7574a.m8743H0(f10);
                }
            });
        } else {
            this.f7622b.m27316C(AbstractC6412j.m27344i(c2277k.m8905p(), this.f7620a.m8895f(), f10));
        }
    }

    /* JADX INFO: renamed from: I */
    public boolean m8744I() {
        return this.f7637w;
    }

    /* JADX INFO: renamed from: I0 */
    public void m8745I0(final int i10, final int i11) {
        if (this.f7620a == null) {
            this.f7627i.add(new a() { // from class: S0.w
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7844a.m8745I0(i10, i11);
                }
            });
        } else {
            this.f7622b.m27317D(i10, i11 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: J */
    public C2277k m8746J() {
        return this.f7620a;
    }

    /* JADX INFO: renamed from: J0 */
    public void m8747J0(final String str) {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            this.f7627i.add(new a() { // from class: S0.v
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k2) {
                    this.f7842a.m8747J0(str);
                }
            });
            return;
        }
        C2907h c2907hM8901l = c2277k.m8901l(str);
        if (c2907hM8901l != null) {
            int i10 = (int) c2907hM8901l.f10424b;
            m8745I0(i10, ((int) c2907hM8901l.f10425c) + i10);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    /* JADX INFO: renamed from: K0 */
    public void m8748K0(final int i10) {
        if (this.f7620a == null) {
            this.f7627i.add(new a() { // from class: S0.y
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7849a.m8748K0(i10);
                }
            });
        } else {
            this.f7622b.m27318E(i10);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m8749L0(final String str) {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            this.f7627i.add(new a() { // from class: S0.E
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k2) {
                    this.f7580a.m8749L0(str);
                }
            });
            return;
        }
        C2907h c2907hM8901l = c2277k.m8901l(str);
        if (c2907hM8901l != null) {
            m8748K0((int) c2907hM8901l.f10424b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: M */
    public int m8750M() {
        return (int) this.f7622b.m27324n();
    }

    /* JADX INFO: renamed from: M0 */
    public void m8751M0(final float f10) {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            this.f7627i.add(new a() { // from class: S0.I
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k2) {
                    this.f7585a.m8751M0(f10);
                }
            });
        } else {
            m8748K0((int) AbstractC6412j.m27344i(c2277k.m8905p(), this.f7620a.m8895f(), f10));
        }
    }

    /* JADX INFO: renamed from: N0 */
    public void m8752N0(boolean z10) {
        if (this.f7594A == z10) {
            return;
        }
        this.f7594A = z10;
        C3972c c3972c = this.f7638x;
        if (c3972c != null) {
            c3972c.mo18115L(z10);
        }
    }

    /* JADX INFO: renamed from: O */
    public String m8753O() {
        return this.f7629o;
    }

    /* JADX INFO: renamed from: O0 */
    public void m8754O0(boolean z10) {
        this.f7640z = z10;
        C2277k c2277k = this.f7620a;
        if (c2277k != null) {
            c2277k.m8911v(z10);
        }
    }

    /* JADX INFO: renamed from: P */
    public C2253O m8755P(String str) {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            return null;
        }
        return (C2253O) c2277k.m8899j().get(str);
    }

    /* JADX INFO: renamed from: P0 */
    public void m8756P0(final float f10) {
        if (this.f7620a == null) {
            this.f7627i.add(new a() { // from class: S0.J
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7587a.m8756P0(f10);
                }
            });
            return;
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Drawable#setProgress");
        }
        this.f7622b.m27315B(this.f7620a.m8897h(f10));
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Drawable#setProgress");
        }
    }

    /* JADX INFO: renamed from: Q */
    public boolean m8757Q() {
        return this.f7636v;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m8758Q0(EnumC2265a0 enumC2265a0) {
        this.f7598E = enumC2265a0;
        m8726w();
    }

    /* JADX INFO: renamed from: R */
    public C2907h m8759R() {
        Iterator it = f7592c0.iterator();
        C2907h c2907hM8901l = null;
        while (it.hasNext()) {
            c2907hM8901l = this.f7620a.m8901l((String) it.next());
            if (c2907hM8901l != null) {
                break;
            }
        }
        return c2907hM8901l;
    }

    /* JADX INFO: renamed from: R0 */
    public void m8760R0(int i10) {
        this.f7622b.setRepeatCount(i10);
    }

    /* JADX INFO: renamed from: S */
    public float m8761S() {
        return this.f7622b.m27325p();
    }

    /* JADX INFO: renamed from: S0 */
    public void m8762S0(int i10) {
        this.f7622b.setRepeatMode(i10);
    }

    /* JADX INFO: renamed from: T */
    public float m8763T() {
        return this.f7622b.m27326q();
    }

    /* JADX INFO: renamed from: T0 */
    public void m8764T0(boolean z10) {
        this.f7625e = z10;
    }

    /* JADX INFO: renamed from: U */
    public C2261X m8765U() {
        C2277k c2277k = this.f7620a;
        if (c2277k != null) {
            return c2277k.m8903n();
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public void m8766U0(float f10) {
        this.f7622b.m27319F(f10);
    }

    /* JADX INFO: renamed from: V */
    public float m8767V() {
        return this.f7622b.m27323m();
    }

    /* JADX INFO: renamed from: V0 */
    public void m8768V0(C2269c0 c2269c0) {
        this.f7634t = c2269c0;
    }

    /* JADX INFO: renamed from: W */
    public EnumC2265a0 m8769W() {
        return this.f7599F ? EnumC2265a0.SOFTWARE : EnumC2265a0.HARDWARE;
    }

    /* JADX INFO: renamed from: W0 */
    public void m8770W0(boolean z10) {
        this.f7622b.m27320G(z10);
    }

    /* JADX INFO: renamed from: X */
    public int m8771X() {
        return this.f7622b.getRepeatCount();
    }

    /* JADX INFO: renamed from: Y */
    public int m8772Y() {
        return this.f7622b.getRepeatMode();
    }

    /* JADX INFO: renamed from: Y0 */
    public boolean m8773Y0() {
        return this.f7631q == null && this.f7634t == null && this.f7620a.m8892c().m14211m() > 0;
    }

    /* JADX INFO: renamed from: Z */
    public float m8774Z() {
        return this.f7622b.m27327r();
    }

    /* JADX INFO: renamed from: a0 */
    public C2269c0 m8775a0() {
        return this.f7634t;
    }

    /* JADX INFO: renamed from: b0 */
    public Typeface m8776b0(C2902c c2902c) {
        Map map = this.f7631q;
        if (map != null) {
            String strM11353a = c2902c.m11353a();
            if (map.containsKey(strM11353a)) {
                return (Typeface) map.get(strM11353a);
            }
            String strM11354b = c2902c.m11354b();
            if (map.containsKey(strM11354b)) {
                return (Typeface) map.get(strM11354b);
            }
            String str = c2902c.m11353a() + "-" + c2902c.m11355c();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        C2803a c2803aM8701L = m8701L();
        if (c2803aM8701L != null) {
            return c2803aM8701L.m10903b(c2902c);
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m8777d0() {
        ChoreographerFrameCallbackC6410h choreographerFrameCallbackC6410h = this.f7622b;
        if (choreographerFrameCallbackC6410h == null) {
            return false;
        }
        return choreographerFrameCallbackC6410h.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fM18123Q;
        float fM27323m;
        C3972c c3972c = this.f7638x;
        if (c3972c == null) {
            return;
        }
        boolean zM8738F = m8738F();
        if (zM8738F) {
            try {
                this.f7616W.acquire();
            } catch (InterruptedException unused) {
                if (!zM8738F) {
                    return;
                } else {
                    if ((fM18123Q > fM27323m ? 1 : (fM18123Q == fM27323m ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8849c("Drawable#draw");
                }
                if (zM8738F) {
                    this.f7616W.release();
                    if (c3972c.m18123Q() != this.f7622b.m27323m()) {
                        f7593d0.execute(this.f7619Z);
                    }
                }
            }
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Drawable#draw");
        }
        if (zM8738F && m8703X0()) {
            m8756P0(this.f7622b.m27323m());
        }
        if (this.f7625e) {
            try {
                if (this.f7599F) {
                    m8720m0(canvas, c3972c);
                } else {
                    m8729z(canvas);
                }
            } catch (Throwable th) {
                AbstractC6407e.m27305b("Lottie crashed in draw!", th);
            }
        } else if (this.f7599F) {
            m8720m0(canvas, c3972c);
        } else {
            m8729z(canvas);
        }
        this.f7613T = false;
    }

    /* JADX INFO: renamed from: e0 */
    boolean m8778e0() {
        if (isVisible()) {
            return this.f7622b.isRunning();
        }
        b bVar = this.f7626f;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m8779f0() {
        return this.f7595B;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m8780g0() {
        return this.f7596C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f7639y;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            return -1;
        }
        return c2277k.m8891b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C2277k c2277k = this.f7620a;
        if (c2277k == null) {
            return -1;
        }
        return c2277k.m8891b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m8781h0(EnumC2251M enumC2251M) {
        return this.f7635u.m8804b(enumC2251M);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f7613T) {
            return;
        }
        this.f7613T = true;
        if ((!f7591b0 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m8777d0();
    }

    /* JADX INFO: renamed from: k0 */
    public void m8782k0() {
        this.f7627i.clear();
        this.f7622b.m27328t();
        if (isVisible()) {
            return;
        }
        this.f7626f = b.NONE;
    }

    /* JADX INFO: renamed from: l0 */
    public void m8783l0() {
        if (this.f7638x == null) {
            this.f7627i.add(new a() { // from class: S0.H
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7584a.m8783l0();
                }
            });
            return;
        }
        m8726w();
        if (m8790s(m8700K()) || m8771X() == 0) {
            if (isVisible()) {
                this.f7622b.m27329u();
                this.f7626f = b.NONE;
            } else {
                this.f7626f = b.PLAY;
            }
        }
        if (m8790s(m8700K())) {
            return;
        }
        C2907h c2907hM8759R = m8759R();
        if (c2907hM8759R != null) {
            m8731A0((int) c2907hM8759R.f10424b);
        } else {
            m8731A0((int) (m8774Z() < 0.0f ? m8763T() : m8761S()));
        }
        this.f7622b.m27322l();
        if (isVisible()) {
            return;
        }
        this.f7626f = b.NONE;
    }

    /* JADX INFO: renamed from: n0 */
    public List m8784n0(C2904e c2904e) {
        if (this.f7638x == null) {
            AbstractC6407e.m27306c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f7638x.mo9478i(c2904e, 0, arrayList, new C2904e(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: o0 */
    public void m8785o0() {
        if (this.f7638x == null) {
            this.f7627i.add(new a() { // from class: S0.C
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7577a.m8785o0();
                }
            });
            return;
        }
        m8726w();
        if (m8790s(m8700K()) || m8771X() == 0) {
            if (isVisible()) {
                this.f7622b.m27333y();
                this.f7626f = b.NONE;
            } else {
                this.f7626f = b.RESUME;
            }
        }
        if (m8790s(m8700K())) {
            return;
        }
        m8731A0((int) (m8774Z() < 0.0f ? m8763T() : m8761S()));
        this.f7622b.m27322l();
        if (isVisible()) {
            return;
        }
        this.f7626f = b.NONE;
    }

    /* JADX INFO: renamed from: p0 */
    public void m8786p0() {
        this.f7622b.m27334z();
    }

    /* JADX INFO: renamed from: q */
    public void m8787q(Animator.AnimatorListener animatorListener) {
        this.f7622b.addListener(animatorListener);
    }

    /* JADX INFO: renamed from: r */
    public void m8788r(final C2904e c2904e, final Object obj, final C6645c c6645c) {
        C3972c c3972c = this.f7638x;
        if (c3972c == null) {
            this.f7627i.add(new a() { // from class: S0.z
                @Override // p217S0.C2250L.a
                /* JADX INFO: renamed from: a */
                public final void mo8697a(C2277k c2277k) {
                    this.f7851a.m8788r(c2904e, obj, c6645c);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c2904e == C2904e.f10418c) {
            c3972c.mo9476e(obj, c6645c);
        } else if (c2904e.m11365d() != null) {
            c2904e.m11365d().mo9476e(obj, c6645c);
        } else {
            List listM8784n0 = m8784n0(c2904e);
            for (int i10 = 0; i10 < listM8784n0.size(); i10++) {
                ((C2904e) listM8784n0.get(i10)).m11365d().mo9476e(obj, c6645c);
            }
            zIsEmpty = true ^ listM8784n0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == InterfaceC2257T.f7662H) {
                m8756P0(m8767V());
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m8789r0(boolean z10) {
        this.f7595B = z10;
    }

    /* JADX INFO: renamed from: s */
    public boolean m8790s(Context context) {
        if (this.f7624d) {
            return true;
        }
        return this.f7623c && AbstractC2271e.m8852f().mo10671a(context) == EnumC2746a.STANDARD_MOTION;
    }

    /* JADX INFO: renamed from: s0 */
    public void m8791s0(boolean z10) {
        this.f7596C = z10;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f7639y = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC6407e.m27306c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            b bVar = this.f7626f;
            if (bVar == b.PLAY) {
                m8783l0();
                return visible;
            }
            if (bVar == b.RESUME) {
                m8785o0();
                return visible;
            }
        } else {
            if (this.f7622b.isRunning()) {
                m8782k0();
                this.f7626f = b.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f7626f = b.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m8783l0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m8732B();
    }

    /* JADX INFO: renamed from: t0 */
    public void m8792t0(EnumC2264a enumC2264a) {
        this.f7614U = enumC2264a;
    }

    /* JADX INFO: renamed from: u */
    public void m8793u() {
        this.f7627i.clear();
        this.f7622b.cancel();
        if (isVisible()) {
            return;
        }
        this.f7626f = b.NONE;
    }

    /* JADX INFO: renamed from: u0 */
    public void m8794u0(boolean z10) {
        if (z10 != this.f7597D) {
            this.f7597D = z10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: v */
    public void m8795v() {
        if (this.f7622b.isRunning()) {
            this.f7622b.cancel();
            if (!isVisible()) {
                this.f7626f = b.NONE;
            }
        }
        this.f7620a = null;
        this.f7638x = null;
        this.f7628n = null;
        this.f7621a0 = -3.4028235E38f;
        this.f7622b.m27321k();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: v0 */
    public void m8796v0(boolean z10) {
        if (z10 != this.f7637w) {
            this.f7637w = z10;
            C3972c c3972c = this.f7638x;
            if (c3972c != null) {
                c3972c.m18124R(z10);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m8797w0(C2277k c2277k) {
        if (this.f7620a == c2277k) {
            return false;
        }
        this.f7613T = true;
        m8795v();
        this.f7620a = c2277k;
        m8725t();
        this.f7622b.m27314A(c2277k);
        m8756P0(this.f7622b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f7627i).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.mo8697a(c2277k);
            }
            it.remove();
        }
        this.f7627i.clear();
        c2277k.m8911v(this.f7640z);
        m8726w();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    public void m8798x0(String str) {
        this.f7632r = str;
        C2803a c2803aM8701L = m8701L();
        if (c2803aM8701L != null) {
            c2803aM8701L.m10904c(str);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void m8799y0(AbstractC2266b abstractC2266b) {
        this.f7633s = abstractC2266b;
        C2803a c2803a = this.f7630p;
        if (c2803a != null) {
            c2803a.m10905d(abstractC2266b);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public void m8800z0(Map map) {
        if (map == this.f7631q) {
            return;
        }
        this.f7631q = map;
        invalidateSelf();
    }
}
