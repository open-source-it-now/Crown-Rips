package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.google.firebase.messaging.ServiceStarter;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: androidx.core.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC3568a implements View.OnTouchListener {

    /* JADX INFO: renamed from: x */
    private static final int f14042x = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c */
    final View f14045c;

    /* JADX INFO: renamed from: d */
    private Runnable f14046d;

    /* JADX INFO: renamed from: i */
    private int f14049i;

    /* JADX INFO: renamed from: n */
    private int f14050n;

    /* JADX INFO: renamed from: r */
    private boolean f14054r;

    /* JADX INFO: renamed from: s */
    boolean f14055s;

    /* JADX INFO: renamed from: t */
    boolean f14056t;

    /* JADX INFO: renamed from: u */
    boolean f14057u;

    /* JADX INFO: renamed from: v */
    private boolean f14058v;

    /* JADX INFO: renamed from: w */
    private boolean f14059w;

    /* JADX INFO: renamed from: a */
    final a f14043a = new a();

    /* JADX INFO: renamed from: b */
    private final Interpolator f14044b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e */
    private float[] f14047e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f */
    private float[] f14048f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: o */
    private float[] f14051o = {0.0f, 0.0f};

    /* JADX INFO: renamed from: p */
    private float[] f14052p = {0.0f, 0.0f};

    /* JADX INFO: renamed from: q */
    private float[] f14053q = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        private int f14060a;

        /* JADX INFO: renamed from: b */
        private int f14061b;

        /* JADX INFO: renamed from: c */
        private float f14062c;

        /* JADX INFO: renamed from: d */
        private float f14063d;

        /* JADX INFO: renamed from: j */
        private float f14069j;

        /* JADX INFO: renamed from: k */
        private int f14070k;

        /* JADX INFO: renamed from: e */
        private long f14064e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i */
        private long f14068i = -1;

        /* JADX INFO: renamed from: f */
        private long f14065f = 0;

        /* JADX INFO: renamed from: g */
        private int f14066g = 0;

        /* JADX INFO: renamed from: h */
        private int f14067h = 0;

        a() {
        }

        /* JADX INFO: renamed from: e */
        private float m14722e(long j10) {
            long j11 = this.f14064e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f14068i;
            if (j12 < 0 || j10 < j12) {
                return AbstractViewOnTouchListenerC3568a.m14701e((j10 - j11) / this.f14060a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f14069j;
            return (1.0f - f10) + (f10 * AbstractViewOnTouchListenerC3568a.m14701e((j10 - j12) / this.f14070k, 0.0f, 1.0f));
        }

        /* JADX INFO: renamed from: g */
        private float m14723g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        /* JADX INFO: renamed from: a */
        public void m14724a() {
            if (this.f14065f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM14723g = m14723g(m14722e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f14065f;
            this.f14065f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fM14723g;
            this.f14066g = (int) (this.f14062c * f10);
            this.f14067h = (int) (f10 * this.f14063d);
        }

        /* JADX INFO: renamed from: b */
        public int m14725b() {
            return this.f14066g;
        }

        /* JADX INFO: renamed from: c */
        public int m14726c() {
            return this.f14067h;
        }

        /* JADX INFO: renamed from: d */
        public int m14727d() {
            float f10 = this.f14062c;
            return (int) (f10 / Math.abs(f10));
        }

        /* JADX INFO: renamed from: f */
        public int m14728f() {
            float f10 = this.f14063d;
            return (int) (f10 / Math.abs(f10));
        }

        /* JADX INFO: renamed from: h */
        public boolean m14729h() {
            return this.f14068i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f14068i + ((long) this.f14070k);
        }

        /* JADX INFO: renamed from: i */
        public void m14730i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f14070k = AbstractViewOnTouchListenerC3568a.m14702f((int) (jCurrentAnimationTimeMillis - this.f14064e), 0, this.f14061b);
            this.f14069j = m14722e(jCurrentAnimationTimeMillis);
            this.f14068i = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: j */
        public void m14731j(int i10) {
            this.f14061b = i10;
        }

        /* JADX INFO: renamed from: k */
        public void m14732k(int i10) {
            this.f14060a = i10;
        }

        /* JADX INFO: renamed from: l */
        public void m14733l(float f10, float f11) {
            this.f14062c = f10;
            this.f14063d = f11;
        }

        /* JADX INFO: renamed from: m */
        public void m14734m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f14064e = jCurrentAnimationTimeMillis;
            this.f14068i = -1L;
            this.f14065f = jCurrentAnimationTimeMillis;
            this.f14069j = 0.5f;
            this.f14066g = 0;
            this.f14067h = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC3568a abstractViewOnTouchListenerC3568a = AbstractViewOnTouchListenerC3568a.this;
            if (abstractViewOnTouchListenerC3568a.f14057u) {
                if (abstractViewOnTouchListenerC3568a.f14055s) {
                    abstractViewOnTouchListenerC3568a.f14055s = false;
                    abstractViewOnTouchListenerC3568a.f14043a.m14734m();
                }
                a aVar = AbstractViewOnTouchListenerC3568a.this.f14043a;
                if (aVar.m14729h() || !AbstractViewOnTouchListenerC3568a.this.m14721u()) {
                    AbstractViewOnTouchListenerC3568a.this.f14057u = false;
                    return;
                }
                AbstractViewOnTouchListenerC3568a abstractViewOnTouchListenerC3568a2 = AbstractViewOnTouchListenerC3568a.this;
                if (abstractViewOnTouchListenerC3568a2.f14056t) {
                    abstractViewOnTouchListenerC3568a2.f14056t = false;
                    abstractViewOnTouchListenerC3568a2.m14709c();
                }
                aVar.m14724a();
                AbstractViewOnTouchListenerC3568a.this.mo14710j(aVar.m14725b(), aVar.m14726c());
                AbstractC1618W.m6088a0(AbstractViewOnTouchListenerC3568a.this.f14045c, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC3568a(View view) {
        this.f14045c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        m14715o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        m14716p(f12, f12);
        m14712l(1);
        m14714n(Float.MAX_VALUE, Float.MAX_VALUE);
        m14719s(0.2f, 0.2f);
        m14720t(1.0f, 1.0f);
        m14711k(f14042x);
        m14718r(ServiceStarter.ERROR_UNKNOWN);
        m14717q(ServiceStarter.ERROR_UNKNOWN);
    }

    /* JADX INFO: renamed from: d */
    private float m14700d(int i10, float f10, float f11, float f12) {
        float fM14704h = m14704h(this.f14047e[i10], f11, this.f14048f[i10], f10);
        if (fM14704h == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f14051o[i10];
        float f14 = this.f14052p[i10];
        float f15 = this.f14053q[i10];
        float f16 = f13 * f12;
        return fM14704h > 0.0f ? m14701e(fM14704h * f16, f14, f15) : -m14701e((-fM14704h) * f16, f14, f15);
    }

    /* JADX INFO: renamed from: e */
    static float m14701e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: f */
    static int m14702f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: g */
    private float m14703g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f14049i;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f14057u && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h */
    private float m14704h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fM14701e = m14701e(f10 * f11, 0.0f, f12);
        float fM14703g = m14703g(f11 - f13, fM14701e) - m14703g(f13, fM14701e);
        if (fM14703g < 0.0f) {
            interpolation = -this.f14044b.getInterpolation(-fM14703g);
        } else {
            if (fM14703g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f14044b.getInterpolation(fM14703g);
        }
        return m14701e(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: i */
    private void m14705i() {
        if (this.f14055s) {
            this.f14057u = false;
        } else {
            this.f14043a.m14730i();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m14706v() {
        int i10;
        if (this.f14046d == null) {
            this.f14046d = new b();
        }
        this.f14057u = true;
        this.f14055s = true;
        if (this.f14054r || (i10 = this.f14050n) <= 0) {
            this.f14046d.run();
        } else {
            AbstractC1618W.m6090b0(this.f14045c, this.f14046d, i10);
        }
        this.f14054r = true;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo14707a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo14708b(int i10);

    /* JADX INFO: renamed from: c */
    void m14709c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f14045c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo14710j(int i10, int i11);

    /* JADX INFO: renamed from: k */
    public AbstractViewOnTouchListenerC3568a m14711k(int i10) {
        this.f14050n = i10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public AbstractViewOnTouchListenerC3568a m14712l(int i10) {
        this.f14049i = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public AbstractViewOnTouchListenerC3568a m14713m(boolean z10) {
        if (this.f14058v && !z10) {
            m14705i();
        }
        this.f14058v = z10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public AbstractViewOnTouchListenerC3568a m14714n(float f10, float f11) {
        float[] fArr = this.f14048f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AbstractViewOnTouchListenerC3568a m14715o(float f10, float f11) {
        float[] fArr = this.f14053q;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f14058v) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m14705i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m14705i();
                }
            }
            return !this.f14059w && this.f14057u;
        }
        this.f14056t = true;
        this.f14054r = false;
        this.f14043a.m14733l(m14700d(0, motionEvent.getX(), view.getWidth(), this.f14045c.getWidth()), m14700d(1, motionEvent.getY(), view.getHeight(), this.f14045c.getHeight()));
        if (!this.f14057u && m14721u()) {
            m14706v();
        }
        if (this.f14059w) {
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractViewOnTouchListenerC3568a m14716p(float f10, float f11) {
        float[] fArr = this.f14052p;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public AbstractViewOnTouchListenerC3568a m14717q(int i10) {
        this.f14043a.m14731j(i10);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public AbstractViewOnTouchListenerC3568a m14718r(int i10) {
        this.f14043a.m14732k(i10);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public AbstractViewOnTouchListenerC3568a m14719s(float f10, float f11) {
        float[] fArr = this.f14047e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC3568a m14720t(float f10, float f11) {
        float[] fArr = this.f14051o;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: u */
    boolean m14721u() {
        a aVar = this.f14043a;
        int iM14728f = aVar.m14728f();
        int iM14727d = aVar.m14727d();
        if (iM14728f == 0 || !mo14708b(iM14728f)) {
            return iM14727d != 0 && mo14707a(iM14727d);
        }
        return true;
    }
}
