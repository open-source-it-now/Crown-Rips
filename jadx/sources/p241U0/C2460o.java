package p241U0;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p289Y0.C2904e;
import p314a1.C3190l;
import p314a1.C3198t;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2460o implements AbstractC2617a.b, InterfaceC2456k, InterfaceC2458m {

    /* JADX INFO: renamed from: c */
    private final String f8647c;

    /* JADX INFO: renamed from: d */
    private final boolean f8648d;

    /* JADX INFO: renamed from: e */
    private final C2250L f8649e;

    /* JADX INFO: renamed from: f */
    private final AbstractC2617a f8650f;

    /* JADX INFO: renamed from: g */
    private final AbstractC2617a f8651g;

    /* JADX INFO: renamed from: h */
    private final AbstractC2617a f8652h;

    /* JADX INFO: renamed from: k */
    private boolean f8655k;

    /* JADX INFO: renamed from: a */
    private final Path f8645a = new Path();

    /* JADX INFO: renamed from: b */
    private final RectF f8646b = new RectF();

    /* JADX INFO: renamed from: i */
    private final C2447b f8653i = new C2447b();

    /* JADX INFO: renamed from: j */
    private AbstractC2617a f8654j = null;

    public C2460o(C2250L c2250l, AbstractC3971b abstractC3971b, C3190l c3190l) {
        this.f8647c = c3190l.m12409c();
        this.f8648d = c3190l.m12412f();
        this.f8649e = c2250l;
        AbstractC2617a abstractC2617aMo12123l = c3190l.m12410d().mo12123l();
        this.f8650f = abstractC2617aMo12123l;
        AbstractC2617a abstractC2617aMo12123l2 = c3190l.m12411e().mo12123l();
        this.f8651g = abstractC2617aMo12123l2;
        C2620d c2620dMo12123l = c3190l.m12408b().mo12123l();
        this.f8652h = c2620dMo12123l;
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        abstractC3971b.m18118j(abstractC2617aMo12123l2);
        abstractC3971b.m18118j(c2620dMo12123l);
        abstractC2617aMo12123l.m10147a(this);
        abstractC2617aMo12123l2.m10147a(this);
        c2620dMo12123l.m10147a(this);
    }

    /* JADX INFO: renamed from: g */
    private void m9505g() {
        this.f8655k = false;
        this.f8649e.invalidateSelf();
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        m9505g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list.get(i10);
            if (interfaceC2448c instanceof C2466u) {
                C2466u c2466u = (C2466u) interfaceC2448c;
                if (c2466u.m9517k() == C3198t.a.SIMULTANEOUSLY) {
                    this.f8653i.m9481a(c2466u);
                    c2466u.m9513e(this);
                } else if (interfaceC2448c instanceof C2462q) {
                    this.f8654j = ((C2462q) interfaceC2448c).m9511i();
                }
            } else if (interfaceC2448c instanceof C2462q) {
                this.f8654j = ((C2462q) interfaceC2448c).m9511i();
            }
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (obj == InterfaceC2257T.f7685l) {
            this.f8651g.m10160o(c6645c);
        } else if (obj == InterfaceC2257T.f7687n) {
            this.f8650f.m10160o(c6645c);
        } else if (obj == InterfaceC2257T.f7686m) {
            this.f8652h.m10160o(c6645c);
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8647c;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        AbstractC2617a abstractC2617a;
        if (this.f8655k) {
            return this.f8645a;
        }
        this.f8645a.reset();
        if (this.f8648d) {
            this.f8655k = true;
            return this.f8645a;
        }
        PointF pointF = (PointF) this.f8651g.mo10153h();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        AbstractC2617a abstractC2617a2 = this.f8652h;
        float fM10179r = abstractC2617a2 == null ? 0.0f : ((C2620d) abstractC2617a2).m10179r();
        if (fM10179r == 0.0f && (abstractC2617a = this.f8654j) != null) {
            fM10179r = Math.min(((Float) abstractC2617a.mo10153h()).floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fM10179r > fMin) {
            fM10179r = fMin;
        }
        PointF pointF2 = (PointF) this.f8650f.mo10153h();
        this.f8645a.moveTo(pointF2.x + f10, (pointF2.y - f11) + fM10179r);
        this.f8645a.lineTo(pointF2.x + f10, (pointF2.y + f11) - fM10179r);
        if (fM10179r > 0.0f) {
            RectF rectF = this.f8646b;
            float f12 = pointF2.x;
            float f13 = fM10179r * 2.0f;
            float f14 = pointF2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f8645a.arcTo(this.f8646b, 0.0f, 90.0f, false);
        }
        this.f8645a.lineTo((pointF2.x - f10) + fM10179r, pointF2.y + f11);
        if (fM10179r > 0.0f) {
            RectF rectF2 = this.f8646b;
            float f15 = pointF2.x;
            float f16 = pointF2.y;
            float f17 = fM10179r * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f8645a.arcTo(this.f8646b, 90.0f, 90.0f, false);
        }
        this.f8645a.lineTo(pointF2.x - f10, (pointF2.y - f11) + fM10179r);
        if (fM10179r > 0.0f) {
            RectF rectF3 = this.f8646b;
            float f18 = pointF2.x;
            float f19 = pointF2.y;
            float f20 = fM10179r * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f8645a.arcTo(this.f8646b, 180.0f, 90.0f, false);
        }
        this.f8645a.lineTo((pointF2.x + f10) - fM10179r, pointF2.y - f11);
        if (fM10179r > 0.0f) {
            RectF rectF4 = this.f8646b;
            float f21 = pointF2.x;
            float f22 = fM10179r * 2.0f;
            float f23 = pointF2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f8645a.arcTo(this.f8646b, 270.0f, 90.0f, false);
        }
        this.f8645a.close();
        this.f8653i.m9482b(this.f8645a);
        this.f8655k = true;
        return this.f8645a;
    }
}
