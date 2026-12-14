package p241U0;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p289Y0.C2904e;
import p314a1.C3180b;
import p314a1.C3198t;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2451f implements InterfaceC2458m, AbstractC2617a.b, InterfaceC2456k {

    /* JADX INFO: renamed from: b */
    private final String f8569b;

    /* JADX INFO: renamed from: c */
    private final C2250L f8570c;

    /* JADX INFO: renamed from: d */
    private final AbstractC2617a f8571d;

    /* JADX INFO: renamed from: e */
    private final AbstractC2617a f8572e;

    /* JADX INFO: renamed from: f */
    private final C3180b f8573f;

    /* JADX INFO: renamed from: h */
    private boolean f8575h;

    /* JADX INFO: renamed from: a */
    private final Path f8568a = new Path();

    /* JADX INFO: renamed from: g */
    private final C2447b f8574g = new C2447b();

    public C2451f(C2250L c2250l, AbstractC3971b abstractC3971b, C3180b c3180b) {
        this.f8569b = c3180b.m12349b();
        this.f8570c = c2250l;
        AbstractC2617a abstractC2617aMo12123l = c3180b.m12351d().mo12123l();
        this.f8571d = abstractC2617aMo12123l;
        AbstractC2617a abstractC2617aMo12123l2 = c3180b.m12350c().mo12123l();
        this.f8572e = abstractC2617aMo12123l2;
        this.f8573f = c3180b;
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        abstractC3971b.m18118j(abstractC2617aMo12123l2);
        abstractC2617aMo12123l.m10147a(this);
        abstractC2617aMo12123l2.m10147a(this);
    }

    /* JADX INFO: renamed from: g */
    private void m9490g() {
        this.f8575h = false;
        this.f8570c.invalidateSelf();
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        m9490g();
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list.get(i10);
            if (interfaceC2448c instanceof C2466u) {
                C2466u c2466u = (C2466u) interfaceC2448c;
                if (c2466u.m9517k() == C3198t.a.SIMULTANEOUSLY) {
                    this.f8574g.m9481a(c2466u);
                    c2466u.m9513e(this);
                }
            }
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (obj == InterfaceC2257T.f7684k) {
            this.f8571d.m10160o(c6645c);
        } else if (obj == InterfaceC2257T.f7687n) {
            this.f8572e.m10160o(c6645c);
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8569b;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        if (this.f8575h) {
            return this.f8568a;
        }
        this.f8568a.reset();
        if (this.f8573f.m12352e()) {
            this.f8575h = true;
            return this.f8568a;
        }
        PointF pointF = (PointF) this.f8571d.mo10153h();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f8568a.reset();
        if (this.f8573f.m12353f()) {
            float f14 = -f11;
            this.f8568a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f8568a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f8568a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f8568a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f8568a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f8568a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f8568a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f8568a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f8568a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f8568a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointF2 = (PointF) this.f8572e.mo10153h();
        this.f8568a.offset(pointF2.x, pointF2.y);
        this.f8568a.close();
        this.f8574g.m9482b(this.f8568a);
        this.f8575h = true;
        return this.f8568a;
    }
}
