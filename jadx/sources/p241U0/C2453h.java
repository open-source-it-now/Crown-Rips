package p241U0;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.C3495i;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p217S0.AbstractC2271e;
import p217S0.C2250L;
import p217S0.C2277k;
import p217S0.InterfaceC2257T;
import p229T0.C2355a;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p253V0.C2636t;
import p289Y0.C2904e;
import p314a1.C3182d;
import p314a1.C3183e;
import p314a1.EnumC3185g;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2453h implements InterfaceC2450e, AbstractC2617a.b, InterfaceC2456k {

    /* JADX INFO: renamed from: a */
    private final String f8588a;

    /* JADX INFO: renamed from: b */
    private final boolean f8589b;

    /* JADX INFO: renamed from: c */
    private final AbstractC3971b f8590c;

    /* JADX INFO: renamed from: d */
    private final C3495i f8591d = new C3495i();

    /* JADX INFO: renamed from: e */
    private final C3495i f8592e = new C3495i();

    /* JADX INFO: renamed from: f */
    private final Path f8593f;

    /* JADX INFO: renamed from: g */
    private final Paint f8594g;

    /* JADX INFO: renamed from: h */
    private final RectF f8595h;

    /* JADX INFO: renamed from: i */
    private final List f8596i;

    /* JADX INFO: renamed from: j */
    private final EnumC3185g f8597j;

    /* JADX INFO: renamed from: k */
    private final AbstractC2617a f8598k;

    /* JADX INFO: renamed from: l */
    private final AbstractC2617a f8599l;

    /* JADX INFO: renamed from: m */
    private final AbstractC2617a f8600m;

    /* JADX INFO: renamed from: n */
    private final AbstractC2617a f8601n;

    /* JADX INFO: renamed from: o */
    private AbstractC2617a f8602o;

    /* JADX INFO: renamed from: p */
    private C2636t f8603p;

    /* JADX INFO: renamed from: q */
    private final C2250L f8604q;

    /* JADX INFO: renamed from: r */
    private final int f8605r;

    /* JADX INFO: renamed from: s */
    private AbstractC2617a f8606s;

    /* JADX INFO: renamed from: t */
    float f8607t;

    public C2453h(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b, C3183e c3183e) {
        Path path = new Path();
        this.f8593f = path;
        this.f8594g = new C2355a(1);
        this.f8595h = new RectF();
        this.f8596i = new ArrayList();
        this.f8607t = 0.0f;
        this.f8590c = abstractC3971b;
        this.f8588a = c3183e.m12365f();
        this.f8589b = c3183e.m12368i();
        this.f8604q = c2250l;
        this.f8597j = c3183e.m12364e();
        path.setFillType(c3183e.m12362c());
        this.f8605r = (int) (c2277k.m8893d() / 32.0f);
        AbstractC2617a abstractC2617aMo12123l = c3183e.m12363d().mo12123l();
        this.f8598k = abstractC2617aMo12123l;
        abstractC2617aMo12123l.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        AbstractC2617a abstractC2617aMo12123l2 = c3183e.m12366g().mo12123l();
        this.f8599l = abstractC2617aMo12123l2;
        abstractC2617aMo12123l2.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l2);
        AbstractC2617a abstractC2617aMo12123l3 = c3183e.m12367h().mo12123l();
        this.f8600m = abstractC2617aMo12123l3;
        abstractC2617aMo12123l3.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l3);
        AbstractC2617a abstractC2617aMo12123l4 = c3183e.m12361b().mo12123l();
        this.f8601n = abstractC2617aMo12123l4;
        abstractC2617aMo12123l4.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l4);
        if (abstractC3971b.mo18121y() != null) {
            C2620d c2620dMo12123l = abstractC3971b.mo18121y().m12348a().mo12123l();
            this.f8606s = c2620dMo12123l;
            c2620dMo12123l.m10147a(this);
            abstractC3971b.m18118j(this.f8606s);
        }
    }

    /* JADX INFO: renamed from: g */
    private int[] m9491g(int[] iArr) {
        C2636t c2636t = this.f8603p;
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

    /* JADX INFO: renamed from: j */
    private int m9492j() {
        int iRound = Math.round(this.f8600m.m10152f() * this.f8605r);
        int iRound2 = Math.round(this.f8601n.m10152f() * this.f8605r);
        int iRound3 = Math.round(this.f8598k.m10152f() * this.f8605r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: k */
    private LinearGradient m9493k() {
        float[] fArr;
        int[] iArr;
        long jM9492j = m9492j();
        LinearGradient linearGradient = (LinearGradient) this.f8591d.m14154d(jM9492j);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f8600m.mo10153h();
        PointF pointF2 = (PointF) this.f8601n.mo10153h();
        C3182d c3182d = (C3182d) this.f8598k.mo10153h();
        int[] iArrM9491g = m9491g(c3182d.m12357d());
        float[] fArrM12358e = c3182d.m12358e();
        if (iArrM9491g.length < 2) {
            iArr = new int[]{iArrM9491g[0], iArrM9491g[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrM12358e;
            iArr = iArrM9491g;
        }
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr, fArr, Shader.TileMode.CLAMP);
        this.f8591d.m14157h(jM9492j, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: l */
    private RadialGradient m9494l() {
        float[] fArr;
        int[] iArr;
        long jM9492j = m9492j();
        RadialGradient radialGradient = (RadialGradient) this.f8592e.m14154d(jM9492j);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f8600m.mo10153h();
        PointF pointF2 = (PointF) this.f8601n.mo10153h();
        C3182d c3182d = (C3182d) this.f8598k.mo10153h();
        int[] iArrM9491g = m9491g(c3182d.m12357d());
        float[] fArrM12358e = c3182d.m12358e();
        if (iArrM9491g.length < 2) {
            iArr = new int[]{iArrM9491g[0], iArrM9491g[0]};
            fArr = new float[]{0.0f, 1.0f};
        } else {
            fArr = fArrM12358e;
            iArr = iArrM9491g;
        }
        float f10 = pointF.x;
        float f11 = pointF.y;
        float fHypot = (float) Math.hypot(pointF2.x - f10, pointF2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
        this.f8592e.m14157h(jM9492j, radialGradient2);
        return radialGradient2;
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f8604q.invalidateSelf();
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list2.get(i10);
            if (interfaceC2448c instanceof InterfaceC2458m) {
                this.f8596i.add((InterfaceC2458m) interfaceC2448c);
            }
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        if (this.f8589b) {
            return;
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("GradientFillContent#draw");
        }
        this.f8593f.reset();
        for (int i11 = 0; i11 < this.f8596i.size(); i11++) {
            this.f8593f.addPath(((InterfaceC2458m) this.f8596i.get(i11)).mo9489t(), matrix);
        }
        this.f8593f.computeBounds(this.f8595h, false);
        Shader shaderM9493k = this.f8597j == EnumC3185g.LINEAR ? m9493k() : m9494l();
        shaderM9493k.setLocalMatrix(matrix);
        this.f8594g.setShader(shaderM9493k);
        AbstractC2617a abstractC2617a = this.f8602o;
        if (abstractC2617a != null) {
            this.f8594g.setColorFilter((ColorFilter) abstractC2617a.mo10153h());
        }
        AbstractC2617a abstractC2617a2 = this.f8606s;
        if (abstractC2617a2 != null) {
            float fFloatValue = ((Float) abstractC2617a2.mo10153h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f8594g.setMaskFilter(null);
            } else if (fFloatValue != this.f8607t) {
                this.f8594g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f8607t = fFloatValue;
        }
        float fIntValue = ((Integer) this.f8599l.mo10153h()).intValue() / 100.0f;
        this.f8594g.setAlpha(AbstractC6412j.m27338c((int) (i10 * fIntValue), 0, JfifUtil.MARKER_FIRST_BYTE));
        if (c6404b != null) {
            c6404b.m27291c((int) (fIntValue * 255.0f), this.f8594g);
        }
        canvas.drawPath(this.f8593f, this.f8594g);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("GradientFillContent#draw");
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (obj == InterfaceC2257T.f7677d) {
            this.f8599l.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7668N) {
            AbstractC2617a abstractC2617a = this.f8602o;
            if (abstractC2617a != null) {
                this.f8590c.m18112I(abstractC2617a);
            }
            if (c6645c == null) {
                this.f8602o = null;
                return;
            }
            C2636t c2636t = new C2636t(c6645c);
            this.f8602o = c2636t;
            c2636t.m10147a(this);
            this.f8590c.m18118j(this.f8602o);
            return;
        }
        if (obj != InterfaceC2257T.f7669O) {
            if (obj == InterfaceC2257T.f7683j) {
                AbstractC2617a abstractC2617a2 = this.f8606s;
                if (abstractC2617a2 != null) {
                    abstractC2617a2.m10160o(c6645c);
                    return;
                }
                C2636t c2636t2 = new C2636t(c6645c);
                this.f8606s = c2636t2;
                c2636t2.m10147a(this);
                this.f8590c.m18118j(this.f8606s);
                return;
            }
            return;
        }
        C2636t c2636t3 = this.f8603p;
        if (c2636t3 != null) {
            this.f8590c.m18112I(c2636t3);
        }
        if (c6645c == null) {
            this.f8603p = null;
            return;
        }
        this.f8591d.m14151a();
        this.f8592e.m14151a();
        C2636t c2636t4 = new C2636t(c6645c);
        this.f8603p = c2636t4;
        c2636t4.m10147a(this);
        this.f8590c.m18118j(this.f8603p);
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        this.f8593f.reset();
        for (int i10 = 0; i10 < this.f8596i.size(); i10++) {
            this.f8593f.addPath(((InterfaceC2458m) this.f8596i.get(i10)).mo9489t(), matrix);
        }
        this.f8593f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8588a;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }
}
