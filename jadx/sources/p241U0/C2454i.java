package p241U0;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.C3495i;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2636t;
import p314a1.C3182d;
import p314a1.C3184f;
import p314a1.EnumC3185g;
import p328b1.AbstractC3971b;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2454i extends AbstractC2446a {

    /* JADX INFO: renamed from: A */
    private C2636t f8608A;

    /* JADX INFO: renamed from: q */
    private final String f8609q;

    /* JADX INFO: renamed from: r */
    private final boolean f8610r;

    /* JADX INFO: renamed from: s */
    private final C3495i f8611s;

    /* JADX INFO: renamed from: t */
    private final C3495i f8612t;

    /* JADX INFO: renamed from: u */
    private final RectF f8613u;

    /* JADX INFO: renamed from: v */
    private final EnumC3185g f8614v;

    /* JADX INFO: renamed from: w */
    private final int f8615w;

    /* JADX INFO: renamed from: x */
    private final AbstractC2617a f8616x;

    /* JADX INFO: renamed from: y */
    private final AbstractC2617a f8617y;

    /* JADX INFO: renamed from: z */
    private final AbstractC2617a f8618z;

    public C2454i(C2250L c2250l, AbstractC3971b abstractC3971b, C3184f c3184f) {
        super(c2250l, abstractC3971b, c3184f.m12369b().m12448b(), c3184f.m12374g().m12450b(), c3184f.m12376i(), c3184f.m12378k(), c3184f.m12380m(), c3184f.m12375h(), c3184f.m12370c());
        this.f8611s = new C3495i();
        this.f8612t = new C3495i();
        this.f8613u = new RectF();
        this.f8609q = c3184f.m12377j();
        this.f8614v = c3184f.m12373f();
        this.f8610r = c3184f.m12381n();
        this.f8615w = (int) (c2250l.m8746J().m8893d() / 32.0f);
        AbstractC2617a abstractC2617aMo12123l = c3184f.m12372e().mo12123l();
        this.f8616x = abstractC2617aMo12123l;
        abstractC2617aMo12123l.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        AbstractC2617a abstractC2617aMo12123l2 = c3184f.m12379l().mo12123l();
        this.f8617y = abstractC2617aMo12123l2;
        abstractC2617aMo12123l2.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l2);
        AbstractC2617a abstractC2617aMo12123l3 = c3184f.m12371d().mo12123l();
        this.f8618z = abstractC2617aMo12123l3;
        abstractC2617aMo12123l3.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l3);
    }

    /* JADX INFO: renamed from: k */
    private int[] m9495k(int[] iArr) {
        C2636t c2636t = this.f8608A;
        if (c2636t != null) {
            Integer[] numArr = (Integer[]) c2636t.mo10153h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    private int m9496l() {
        int iRound = Math.round(this.f8617y.m10152f() * this.f8615w);
        int iRound2 = Math.round(this.f8618z.m10152f() * this.f8615w);
        int iRound3 = Math.round(this.f8616x.m10152f() * this.f8615w);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: m */
    private LinearGradient m9497m() {
        long jM9496l = m9496l();
        LinearGradient linearGradient = (LinearGradient) this.f8611s.m14154d(jM9496l);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f8617y.mo10153h();
        PointF pointF2 = (PointF) this.f8618z.mo10153h();
        C3182d c3182d = (C3182d) this.f8616x.mo10153h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m9495k(c3182d.m12357d()), c3182d.m12358e(), Shader.TileMode.CLAMP);
        this.f8611s.m14157h(jM9496l, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: n */
    private RadialGradient m9498n() {
        long jM9496l = m9496l();
        RadialGradient radialGradient = (RadialGradient) this.f8612t.m14154d(jM9496l);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f8617y.mo10153h();
        PointF pointF2 = (PointF) this.f8618z.mo10153h();
        C3182d c3182d = (C3182d) this.f8616x.mo10153h();
        int[] iArrM9495k = m9495k(c3182d.m12357d());
        float[] fArrM12358e = c3182d.m12358e();
        float f10 = pointF.x;
        float f11 = pointF.y;
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, (float) Math.hypot(pointF2.x - f10, pointF2.y - f11), iArrM9495k, fArrM12358e, Shader.TileMode.CLAMP);
        this.f8612t.m14157h(jM9496l, radialGradient2);
        return radialGradient2;
    }

    @Override // p241U0.AbstractC2446a, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        if (this.f8610r) {
            return;
        }
        mo9477f(this.f8613u, matrix, false);
        this.f8545i.setShader(this.f8614v == EnumC3185g.LINEAR ? m9497m() : m9498n());
        super.mo9475d(canvas, matrix, i10, c6404b);
    }

    @Override // p241U0.AbstractC2446a, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7669O) {
            C2636t c2636t = this.f8608A;
            if (c2636t != null) {
                this.f8542f.m18112I(c2636t);
            }
            if (c6645c == null) {
                this.f8608A = null;
                return;
            }
            C2636t c2636t2 = new C2636t(c6645c);
            this.f8608A = c2636t2;
            c2636t2.m10147a(this);
            this.f8542f.m18118j(this.f8608A);
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8609q;
    }
}
