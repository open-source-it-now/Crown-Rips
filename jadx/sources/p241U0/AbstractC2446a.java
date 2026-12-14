package p241U0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p217S0.AbstractC2271e;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p229T0.C2355a;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p253V0.C2636t;
import p289Y0.C2904e;
import p301Z0.C3102b;
import p301Z0.C3104d;
import p314a1.C3198t;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p378f1.AbstractC6418p;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2446a implements AbstractC2617a.b, InterfaceC2456k, InterfaceC2450e {

    /* JADX INFO: renamed from: e */
    private final C2250L f8541e;

    /* JADX INFO: renamed from: f */
    protected final AbstractC3971b f8542f;

    /* JADX INFO: renamed from: h */
    private final float[] f8544h;

    /* JADX INFO: renamed from: i */
    final Paint f8545i;

    /* JADX INFO: renamed from: j */
    private final AbstractC2617a f8546j;

    /* JADX INFO: renamed from: k */
    private final AbstractC2617a f8547k;

    /* JADX INFO: renamed from: l */
    private final List f8548l;

    /* JADX INFO: renamed from: m */
    private final AbstractC2617a f8549m;

    /* JADX INFO: renamed from: n */
    private AbstractC2617a f8550n;

    /* JADX INFO: renamed from: o */
    private AbstractC2617a f8551o;

    /* JADX INFO: renamed from: p */
    float f8552p;

    /* JADX INFO: renamed from: a */
    private final PathMeasure f8537a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    private final Path f8538b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f8539c = new Path();

    /* JADX INFO: renamed from: d */
    private final RectF f8540d = new RectF();

    /* JADX INFO: renamed from: g */
    private final List f8543g = new ArrayList();

    /* JADX INFO: renamed from: U0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final List f8553a;

        /* JADX INFO: renamed from: b */
        private final C2466u f8554b;

        private b(C2466u c2466u) {
            this.f8553a = new ArrayList();
            this.f8554b = c2466u;
        }
    }

    AbstractC2446a(C2250L c2250l, AbstractC3971b abstractC3971b, Paint.Cap cap, Paint.Join join, float f10, C3104d c3104d, C3102b c3102b, List list, C3102b c3102b2) {
        C2355a c2355a = new C2355a(1);
        this.f8545i = c2355a;
        this.f8552p = 0.0f;
        this.f8541e = c2250l;
        this.f8542f = abstractC3971b;
        c2355a.setStyle(Paint.Style.STROKE);
        c2355a.setStrokeCap(cap);
        c2355a.setStrokeJoin(join);
        c2355a.setStrokeMiter(f10);
        this.f8547k = c3104d.mo12123l();
        this.f8546j = c3102b.mo12123l();
        if (c3102b2 == null) {
            this.f8549m = null;
        } else {
            this.f8549m = c3102b2.mo12123l();
        }
        this.f8548l = new ArrayList(list.size());
        this.f8544h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f8548l.add(((C3102b) list.get(i10)).mo12123l());
        }
        abstractC3971b.m18118j(this.f8547k);
        abstractC3971b.m18118j(this.f8546j);
        for (int i11 = 0; i11 < this.f8548l.size(); i11++) {
            abstractC3971b.m18118j((AbstractC2617a) this.f8548l.get(i11));
        }
        AbstractC2617a abstractC2617a = this.f8549m;
        if (abstractC2617a != null) {
            abstractC3971b.m18118j(abstractC2617a);
        }
        this.f8547k.m10147a(this);
        this.f8546j.m10147a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((AbstractC2617a) this.f8548l.get(i12)).m10147a(this);
        }
        AbstractC2617a abstractC2617a2 = this.f8549m;
        if (abstractC2617a2 != null) {
            abstractC2617a2.m10147a(this);
        }
        if (abstractC3971b.mo18121y() != null) {
            C2620d c2620dMo12123l = abstractC3971b.mo18121y().m12348a().mo12123l();
            this.f8551o = c2620dMo12123l;
            c2620dMo12123l.m10147a(this);
            abstractC3971b.m18118j(this.f8551o);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m9471g() {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("StrokeContent#applyDashPattern");
        }
        if (this.f8548l.isEmpty()) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < this.f8548l.size(); i10++) {
            this.f8544h[i10] = ((Float) ((AbstractC2617a) this.f8548l.get(i10)).mo10153h()).floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f8544h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f8544h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
        }
        AbstractC2617a abstractC2617a = this.f8549m;
        this.f8545i.setPathEffect(new DashPathEffect(this.f8544h, abstractC2617a == null ? 0.0f : ((Float) abstractC2617a.mo10153h()).floatValue()));
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("StrokeContent#applyDashPattern");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX INFO: renamed from: j */
    private void m9472j(Canvas canvas, b bVar) {
        float f10;
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("StrokeContent#applyTrimPath");
        }
        if (bVar.f8554b == null) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f8538b.reset();
        for (int size = bVar.f8553a.size() - 1; size >= 0; size--) {
            this.f8538b.addPath(((InterfaceC2458m) bVar.f8553a.get(size)).mo9489t());
        }
        float fFloatValue = ((Float) bVar.f8554b.m9516j().mo10153h()).floatValue() / 100.0f;
        float fFloatValue2 = ((Float) bVar.f8554b.m9514g().mo10153h()).floatValue() / 100.0f;
        float fFloatValue3 = ((Float) bVar.f8554b.m9515i().mo10153h()).floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f8538b, this.f8545i);
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f8537a.setPath(this.f8538b, false);
        float length = this.f8537a.getLength();
        while (this.f8537a.nextContour()) {
            length += this.f8537a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = bVar.f8553a.size() - 1; size2 >= 0; size2--) {
            this.f8539c.set(((InterfaceC2458m) bVar.f8553a.get(size2)).mo9489t());
            this.f8537a.setPath(this.f8539c, false);
            float length2 = this.f8537a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    f10 = f13 + length2;
                    if (f10 < f12 && f13 <= fMin) {
                        if (f10 > fMin || f12 >= f13) {
                            AbstractC6418p.m27371a(this.f8539c, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f10 ? 1.0f : (fMin - f13) / length2, 0.0f);
                            canvas.drawPath(this.f8539c, this.f8545i);
                        } else {
                            canvas.drawPath(this.f8539c, this.f8545i);
                        }
                    }
                } else {
                    AbstractC6418p.m27371a(this.f8539c, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f8539c, this.f8545i);
                }
            } else {
                f10 = f13 + length2;
                if (f10 < f12) {
                }
            }
            f13 += length2;
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("StrokeContent#applyTrimPath");
        }
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f8541e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        C2466u c2466u = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list.get(size);
            if (interfaceC2448c instanceof C2466u) {
                C2466u c2466u2 = (C2466u) interfaceC2448c;
                if (c2466u2.m9517k() == C3198t.a.INDIVIDUALLY) {
                    c2466u = c2466u2;
                }
            }
        }
        if (c2466u != null) {
            c2466u.m9513e(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC2448c interfaceC2448c2 = (InterfaceC2448c) list2.get(size2);
            if (interfaceC2448c2 instanceof C2466u) {
                C2466u c2466u3 = (C2466u) interfaceC2448c2;
                if (c2466u3.m9517k() == C3198t.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f8543g.add(bVar);
                    }
                    bVar = new b(c2466u3);
                    c2466u3.m9513e(this);
                } else if (!(interfaceC2448c2 instanceof InterfaceC2458m)) {
                    if (bVar == null) {
                        bVar = new b(c2466u);
                    }
                    bVar.f8553a.add((InterfaceC2458m) interfaceC2448c2);
                }
            } else if (!(interfaceC2448c2 instanceof InterfaceC2458m)) {
                if (bVar == null) {
                    bVar = new b(c2466u);
                }
                bVar.f8553a.add((InterfaceC2458m) interfaceC2448c2);
            }
        }
        if (bVar != null) {
            this.f8543g.add(bVar);
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("StrokeContent#draw");
        }
        if (AbstractC6418p.m27378h(matrix)) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = ((Integer) this.f8547k.mo10153h()).intValue() / 100.0f;
        this.f8545i.setAlpha(AbstractC6412j.m27338c((int) (i10 * fIntValue), 0, JfifUtil.MARKER_FIRST_BYTE));
        this.f8545i.setStrokeWidth(((C2620d) this.f8546j).m10179r());
        if (this.f8545i.getStrokeWidth() <= 0.0f) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("StrokeContent#draw");
                return;
            }
            return;
        }
        m9471g();
        AbstractC2617a abstractC2617a = this.f8550n;
        if (abstractC2617a != null) {
            this.f8545i.setColorFilter((ColorFilter) abstractC2617a.mo10153h());
        }
        AbstractC2617a abstractC2617a2 = this.f8551o;
        if (abstractC2617a2 != null) {
            float fFloatValue = ((Float) abstractC2617a2.mo10153h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f8545i.setMaskFilter(null);
            } else if (fFloatValue != this.f8552p) {
                this.f8545i.setMaskFilter(this.f8542f.m18122z(fFloatValue));
            }
            this.f8552p = fFloatValue;
        }
        if (c6404b != null) {
            c6404b.m27291c((int) (fIntValue * 255.0f), this.f8545i);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i11 = 0; i11 < this.f8543g.size(); i11++) {
            b bVar = (b) this.f8543g.get(i11);
            if (bVar.f8554b != null) {
                m9472j(canvas, bVar);
            } else {
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8848b("StrokeContent#buildPath");
                }
                this.f8538b.reset();
                for (int size = bVar.f8553a.size() - 1; size >= 0; size--) {
                    this.f8538b.addPath(((InterfaceC2458m) bVar.f8553a.get(size)).mo9489t());
                }
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8849c("StrokeContent#buildPath");
                    AbstractC2271e.m8848b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f8538b, this.f8545i);
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8849c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("StrokeContent#draw");
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (obj == InterfaceC2257T.f7677d) {
            this.f8547k.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7695v) {
            this.f8546j.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7668N) {
            AbstractC2617a abstractC2617a = this.f8550n;
            if (abstractC2617a != null) {
                this.f8542f.m18112I(abstractC2617a);
            }
            if (c6645c == null) {
                this.f8550n = null;
                return;
            }
            C2636t c2636t = new C2636t(c6645c);
            this.f8550n = c2636t;
            c2636t.m10147a(this);
            this.f8542f.m18118j(this.f8550n);
            return;
        }
        if (obj == InterfaceC2257T.f7683j) {
            AbstractC2617a abstractC2617a2 = this.f8551o;
            if (abstractC2617a2 != null) {
                abstractC2617a2.m10160o(c6645c);
                return;
            }
            C2636t c2636t2 = new C2636t(c6645c);
            this.f8551o = c2636t2;
            c2636t2.m10147a(this);
            this.f8542f.m18118j(this.f8551o);
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("StrokeContent#getBounds");
        }
        this.f8538b.reset();
        for (int i10 = 0; i10 < this.f8543g.size(); i10++) {
            b bVar = (b) this.f8543g.get(i10);
            for (int i11 = 0; i11 < bVar.f8553a.size(); i11++) {
                this.f8538b.addPath(((InterfaceC2458m) bVar.f8553a.get(i11)).mo9489t(), matrix);
            }
        }
        this.f8538b.computeBounds(this.f8540d, false);
        float fM10179r = ((C2620d) this.f8546j).m10179r();
        RectF rectF2 = this.f8540d;
        float f10 = fM10179r / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f8540d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("StrokeContent#getBounds");
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }
}
