package p241U0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p217S0.AbstractC2271e;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p229T0.C2355a;
import p253V0.AbstractC2617a;
import p253V0.C2618b;
import p253V0.C2620d;
import p253V0.C2636t;
import p289Y0.C2904e;
import p314a1.C3194p;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2452g implements InterfaceC2450e, AbstractC2617a.b, InterfaceC2456k {

    /* JADX INFO: renamed from: a */
    private final Path f8576a;

    /* JADX INFO: renamed from: b */
    private final Paint f8577b;

    /* JADX INFO: renamed from: c */
    private final AbstractC3971b f8578c;

    /* JADX INFO: renamed from: d */
    private final String f8579d;

    /* JADX INFO: renamed from: e */
    private final boolean f8580e;

    /* JADX INFO: renamed from: f */
    private final List f8581f;

    /* JADX INFO: renamed from: g */
    private final AbstractC2617a f8582g;

    /* JADX INFO: renamed from: h */
    private final AbstractC2617a f8583h;

    /* JADX INFO: renamed from: i */
    private AbstractC2617a f8584i;

    /* JADX INFO: renamed from: j */
    private final C2250L f8585j;

    /* JADX INFO: renamed from: k */
    private AbstractC2617a f8586k;

    /* JADX INFO: renamed from: l */
    float f8587l;

    public C2452g(C2250L c2250l, AbstractC3971b abstractC3971b, C3194p c3194p) {
        Path path = new Path();
        this.f8576a = path;
        this.f8577b = new C2355a(1);
        this.f8581f = new ArrayList();
        this.f8578c = abstractC3971b;
        this.f8579d = c3194p.m12428d();
        this.f8580e = c3194p.m12430f();
        this.f8585j = c2250l;
        if (abstractC3971b.mo18121y() != null) {
            C2620d c2620dMo12123l = abstractC3971b.mo18121y().m12348a().mo12123l();
            this.f8586k = c2620dMo12123l;
            c2620dMo12123l.m10147a(this);
            abstractC3971b.m18118j(this.f8586k);
        }
        if (c3194p.m12426b() == null || c3194p.m12429e() == null) {
            this.f8582g = null;
            this.f8583h = null;
            return;
        }
        path.setFillType(c3194p.m12427c());
        AbstractC2617a abstractC2617aMo12123l = c3194p.m12426b().mo12123l();
        this.f8582g = abstractC2617aMo12123l;
        abstractC2617aMo12123l.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        AbstractC2617a abstractC2617aMo12123l2 = c3194p.m12429e().mo12123l();
        this.f8583h = abstractC2617aMo12123l2;
        abstractC2617aMo12123l2.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l2);
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f8585j.invalidateSelf();
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list2.get(i10);
            if (interfaceC2448c instanceof InterfaceC2458m) {
                this.f8581f.add((InterfaceC2458m) interfaceC2448c);
            }
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        if (this.f8580e) {
            return;
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("FillContent#draw");
        }
        int iM10168r = ((C2618b) this.f8582g).m10168r();
        float fIntValue = ((Integer) this.f8583h.mo10153h()).intValue() / 100.0f;
        this.f8577b.setColor((AbstractC6412j.m27338c((int) (i10 * fIntValue), 0, JfifUtil.MARKER_FIRST_BYTE) << 24) | (iM10168r & 16777215));
        AbstractC2617a abstractC2617a = this.f8584i;
        if (abstractC2617a != null) {
            this.f8577b.setColorFilter((ColorFilter) abstractC2617a.mo10153h());
        }
        AbstractC2617a abstractC2617a2 = this.f8586k;
        if (abstractC2617a2 != null) {
            float fFloatValue = ((Float) abstractC2617a2.mo10153h()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f8577b.setMaskFilter(null);
            } else if (fFloatValue != this.f8587l) {
                this.f8577b.setMaskFilter(this.f8578c.m18122z(fFloatValue));
            }
            this.f8587l = fFloatValue;
        }
        if (c6404b != null) {
            c6404b.m27291c((int) (fIntValue * 255.0f), this.f8577b);
        } else {
            this.f8577b.clearShadowLayer();
        }
        this.f8576a.reset();
        for (int i11 = 0; i11 < this.f8581f.size(); i11++) {
            this.f8576a.addPath(((InterfaceC2458m) this.f8581f.get(i11)).mo9489t(), matrix);
        }
        canvas.drawPath(this.f8576a, this.f8577b);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("FillContent#draw");
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (obj == InterfaceC2257T.f7674a) {
            this.f8582g.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7677d) {
            this.f8583h.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7668N) {
            AbstractC2617a abstractC2617a = this.f8584i;
            if (abstractC2617a != null) {
                this.f8578c.m18112I(abstractC2617a);
            }
            if (c6645c == null) {
                this.f8584i = null;
                return;
            }
            C2636t c2636t = new C2636t(c6645c);
            this.f8584i = c2636t;
            c2636t.m10147a(this);
            this.f8578c.m18118j(this.f8584i);
            return;
        }
        if (obj == InterfaceC2257T.f7683j) {
            AbstractC2617a abstractC2617a2 = this.f8586k;
            if (abstractC2617a2 != null) {
                abstractC2617a2.m10160o(c6645c);
                return;
            }
            C2636t c2636t2 = new C2636t(c6645c);
            this.f8586k = c2636t2;
            c2636t2.m10147a(this);
            this.f8578c.m18118j(this.f8586k);
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        this.f8576a.reset();
        for (int i10 = 0; i10 < this.f8581f.size(); i10++) {
            this.f8576a.addPath(((InterfaceC2458m) this.f8581f.get(i10)).mo9489t(), matrix);
        }
        this.f8576a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8579d;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }
}
