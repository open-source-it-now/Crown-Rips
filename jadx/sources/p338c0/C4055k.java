package p338c0;

import android.util.AndroidRuntimeException;

/* JADX INFO: renamed from: c0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4055k extends AbstractC4052h {

    /* JADX INFO: renamed from: B */
    private C4056l f16681B;

    /* JADX INFO: renamed from: C */
    private float f16682C;

    /* JADX INFO: renamed from: D */
    private boolean f16683D;

    public C4055k(Object obj, AbstractC4053i abstractC4053i) {
        super(obj, abstractC4053i);
        this.f16681B = null;
        this.f16682C = Float.MAX_VALUE;
        this.f16683D = false;
    }

    /* JADX INFO: renamed from: o */
    private void m18337o() {
        C4056l c4056l = this.f16681B;
        if (c4056l == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM18345b = c4056l.m18345b();
        if (dM18345b > this.f16671g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM18345b < this.f16672h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // p338c0.AbstractC4052h
    /* JADX INFO: renamed from: i */
    public void mo18305i() {
        m18337o();
        this.f16681B.m18351i(m18302e());
        super.mo18305i();
    }

    @Override // p338c0.AbstractC4052h
    /* JADX INFO: renamed from: k */
    boolean mo18306k(long j10) {
        if (this.f16683D) {
            float f10 = this.f16682C;
            if (f10 != Float.MAX_VALUE) {
                this.f16681B.m18349g(f10);
                this.f16682C = Float.MAX_VALUE;
            }
            this.f16666b = this.f16681B.m18345b();
            this.f16665a = 0.0f;
            this.f16683D = false;
            return true;
        }
        if (this.f16682C != Float.MAX_VALUE) {
            long j11 = j10 / 2;
            AbstractC4052h.o oVarM18352j = this.f16681B.m18352j(this.f16666b, this.f16665a, j11);
            this.f16681B.m18349g(this.f16682C);
            this.f16682C = Float.MAX_VALUE;
            AbstractC4052h.o oVarM18352j2 = this.f16681B.m18352j(oVarM18352j.f16678a, oVarM18352j.f16679b, j11);
            this.f16666b = oVarM18352j2.f16678a;
            this.f16665a = oVarM18352j2.f16679b;
        } else {
            AbstractC4052h.o oVarM18352j3 = this.f16681B.m18352j(this.f16666b, this.f16665a, j10);
            this.f16666b = oVarM18352j3.f16678a;
            this.f16665a = oVarM18352j3.f16679b;
        }
        float fMax = Math.max(this.f16666b, this.f16672h);
        this.f16666b = fMax;
        float fMin = Math.min(fMax, this.f16671g);
        this.f16666b = fMin;
        if (!m18340n(fMin, this.f16665a)) {
            return false;
        }
        this.f16666b = this.f16681B.m18345b();
        this.f16665a = 0.0f;
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void m18338l(float f10) {
        if (m18303f()) {
            this.f16682C = f10;
            return;
        }
        if (this.f16681B == null) {
            this.f16681B = new C4056l(f10);
        }
        this.f16681B.m18349g(f10);
        mo18305i();
    }

    /* JADX INFO: renamed from: m */
    public boolean m18339m() {
        return this.f16681B.f16685b > 0.0d;
    }

    /* JADX INFO: renamed from: n */
    boolean m18340n(float f10, float f11) {
        return this.f16681B.m18347e(f10, f11);
    }

    /* JADX INFO: renamed from: p */
    public C4055k m18341p(C4056l c4056l) {
        this.f16681B = c4056l;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public void m18342q() {
        if (!m18339m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!m18301c().m18286j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f16670f) {
            this.f16683D = true;
        }
    }
}
