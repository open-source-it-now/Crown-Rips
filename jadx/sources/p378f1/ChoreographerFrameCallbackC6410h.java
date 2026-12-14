package p378f1;

import android.view.Choreographer;
import p217S0.AbstractC2271e;
import p217S0.C2277k;

/* JADX INFO: renamed from: f1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ChoreographerFrameCallbackC6410h extends AbstractC6403a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: r */
    private C2277k f24702r;

    /* JADX INFO: renamed from: d */
    private float f24694d = 1.0f;

    /* JADX INFO: renamed from: e */
    private boolean f24695e = false;

    /* JADX INFO: renamed from: f */
    private long f24696f = 0;

    /* JADX INFO: renamed from: i */
    private float f24697i = 0.0f;

    /* JADX INFO: renamed from: n */
    private float f24698n = 0.0f;

    /* JADX INFO: renamed from: o */
    private int f24699o = 0;

    /* JADX INFO: renamed from: p */
    private float f24700p = -2.1474836E9f;

    /* JADX INFO: renamed from: q */
    private float f24701q = 2.1474836E9f;

    /* JADX INFO: renamed from: s */
    protected boolean f24703s = false;

    /* JADX INFO: renamed from: t */
    private boolean f24704t = false;

    /* JADX INFO: renamed from: H */
    private void m27310H() {
        if (this.f24702r == null) {
            return;
        }
        float f10 = this.f24698n;
        if (f10 < this.f24700p || f10 > this.f24701q) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f24700p), Float.valueOf(this.f24701q), Float.valueOf(this.f24698n)));
        }
    }

    /* JADX INFO: renamed from: j */
    private void m27311j(float f10) {
        if (this.f24704t && this.f24697i == f10) {
            return;
        }
        m27288h();
    }

    /* JADX INFO: renamed from: o */
    private float m27312o() {
        C2277k c2277k = this.f24702r;
        if (c2277k == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c2277k.m8898i()) / Math.abs(this.f24694d);
    }

    /* JADX INFO: renamed from: s */
    private boolean m27313s() {
        return m27327r() < 0.0f;
    }

    /* JADX INFO: renamed from: A */
    public void m27314A(C2277k c2277k) {
        boolean z10 = this.f24702r == null;
        this.f24702r = c2277k;
        if (z10) {
            m27317D(Math.max(this.f24700p, c2277k.m8905p()), Math.min(this.f24701q, c2277k.m8895f()));
        } else {
            m27317D((int) c2277k.m8905p(), (int) c2277k.m8895f());
        }
        float f10 = this.f24698n;
        this.f24698n = 0.0f;
        this.f24697i = 0.0f;
        m27315B((int) f10);
        m27288h();
    }

    /* JADX INFO: renamed from: B */
    public void m27315B(float f10) {
        if (this.f24697i == f10) {
            return;
        }
        float fM27337b = AbstractC6412j.m27337b(f10, m27326q(), m27325p());
        this.f24697i = fM27337b;
        if (this.f24704t) {
            fM27337b = (float) Math.floor(fM27337b);
        }
        this.f24698n = fM27337b;
        this.f24696f = 0L;
        m27288h();
    }

    /* JADX INFO: renamed from: C */
    public void m27316C(float f10) {
        m27317D(this.f24700p, f10);
    }

    /* JADX INFO: renamed from: D */
    public void m27317D(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        C2277k c2277k = this.f24702r;
        float fM8905p = c2277k == null ? -3.4028235E38f : c2277k.m8905p();
        C2277k c2277k2 = this.f24702r;
        float fM8895f = c2277k2 == null ? Float.MAX_VALUE : c2277k2.m8895f();
        float fM27337b = AbstractC6412j.m27337b(f10, fM8905p, fM8895f);
        float fM27337b2 = AbstractC6412j.m27337b(f11, fM8905p, fM8895f);
        if (fM27337b == this.f24700p && fM27337b2 == this.f24701q) {
            return;
        }
        this.f24700p = fM27337b;
        this.f24701q = fM27337b2;
        m27315B((int) AbstractC6412j.m27337b(this.f24698n, fM27337b, fM27337b2));
    }

    /* JADX INFO: renamed from: E */
    public void m27318E(int i10) {
        m27317D(i10, (int) this.f24701q);
    }

    /* JADX INFO: renamed from: F */
    public void m27319F(float f10) {
        this.f24694d = f10;
    }

    /* JADX INFO: renamed from: G */
    public void m27320G(boolean z10) {
        this.f24704t = z10;
    }

    @Override // p378f1.AbstractC6403a
    /* JADX INFO: renamed from: a */
    void mo27282a() {
        super.mo27282a();
        m27283b(m27313s());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo27282a();
        m27331w();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        m27330v();
        if (this.f24702r == null || !isRunning()) {
            return;
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("LottieValueAnimator#doFrame");
        }
        long j11 = this.f24696f;
        float fM27312o = (j11 != 0 ? j10 - j11 : 0L) / m27312o();
        float f10 = this.f24697i;
        if (m27313s()) {
            fM27312o = -fM27312o;
        }
        float f11 = f10 + fM27312o;
        boolean zM27339d = AbstractC6412j.m27339d(f11, m27326q(), m27325p());
        float f12 = this.f24697i;
        float fM27337b = AbstractC6412j.m27337b(f11, m27326q(), m27325p());
        this.f24697i = fM27337b;
        if (this.f24704t) {
            fM27337b = (float) Math.floor(fM27337b);
        }
        this.f24698n = fM27337b;
        this.f24696f = j10;
        if (zM27339d) {
            m27311j(f12);
        } else if (getRepeatCount() == -1 || this.f24699o < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f24695e = !this.f24695e;
                m27334z();
            } else {
                float fM27325p = m27313s() ? m27325p() : m27326q();
                this.f24697i = fM27325p;
                this.f24698n = fM27325p;
            }
            this.f24696f = j10;
            m27311j(f12);
            m27285d();
            this.f24699o++;
        } else {
            float fM27326q = this.f24694d < 0.0f ? m27326q() : m27325p();
            this.f24697i = fM27326q;
            this.f24698n = fM27326q;
            m27331w();
            m27311j(f12);
            m27283b(m27313s());
        }
        m27310H();
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM27326q;
        float fM27325p;
        float fM27326q2;
        if (this.f24702r == null) {
            return 0.0f;
        }
        if (m27313s()) {
            fM27326q = m27325p() - this.f24698n;
            fM27325p = m27325p();
            fM27326q2 = m27326q();
        } else {
            fM27326q = this.f24698n - m27326q();
            fM27325p = m27325p();
            fM27326q2 = m27326q();
        }
        return fM27326q / (fM27325p - fM27326q2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m27323m());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C2277k c2277k = this.f24702r;
        if (c2277k == null) {
            return 0L;
        }
        return (long) c2277k.m8893d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f24703s;
    }

    /* JADX INFO: renamed from: k */
    public void m27321k() {
        this.f24702r = null;
        this.f24700p = -2.1474836E9f;
        this.f24701q = 2.1474836E9f;
    }

    /* JADX INFO: renamed from: l */
    public void m27322l() {
        m27331w();
        m27283b(m27313s());
    }

    /* JADX INFO: renamed from: m */
    public float m27323m() {
        C2277k c2277k = this.f24702r;
        if (c2277k == null) {
            return 0.0f;
        }
        return (this.f24698n - c2277k.m8905p()) / (this.f24702r.m8895f() - this.f24702r.m8905p());
    }

    /* JADX INFO: renamed from: n */
    public float m27324n() {
        return this.f24698n;
    }

    /* JADX INFO: renamed from: p */
    public float m27325p() {
        C2277k c2277k = this.f24702r;
        if (c2277k == null) {
            return 0.0f;
        }
        float f10 = this.f24701q;
        return f10 == 2.1474836E9f ? c2277k.m8895f() : f10;
    }

    /* JADX INFO: renamed from: q */
    public float m27326q() {
        C2277k c2277k = this.f24702r;
        if (c2277k == null) {
            return 0.0f;
        }
        float f10 = this.f24700p;
        return f10 == -2.1474836E9f ? c2277k.m8905p() : f10;
    }

    /* JADX INFO: renamed from: r */
    public float m27327r() {
        return this.f24694d;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f24695e) {
            return;
        }
        this.f24695e = false;
        m27334z();
    }

    /* JADX INFO: renamed from: t */
    public void m27328t() {
        m27331w();
        m27284c();
    }

    /* JADX INFO: renamed from: u */
    public void m27329u() {
        this.f24703s = true;
        m27287f(m27313s());
        m27315B((int) (m27313s() ? m27325p() : m27326q()));
        this.f24696f = 0L;
        this.f24699o = 0;
        m27330v();
    }

    /* JADX INFO: renamed from: v */
    protected void m27330v() {
        if (isRunning()) {
            m27332x(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m27331w() {
        m27332x(true);
    }

    /* JADX INFO: renamed from: x */
    protected void m27332x(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f24703s = false;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m27333y() {
        this.f24703s = true;
        m27330v();
        this.f24696f = 0L;
        if (m27313s() && m27324n() == m27326q()) {
            m27315B(m27325p());
        } else if (!m27313s() && m27324n() == m27325p()) {
            m27315B(m27326q());
        }
        m27286e();
    }

    /* JADX INFO: renamed from: z */
    public void m27334z() {
        m27319F(-m27327r());
    }
}
