package p328b1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.C3495i;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p217S0.AbstractC2271e;
import p217S0.C2250L;
import p217S0.C2277k;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2619c;
import p253V0.C2620d;
import p253V0.C2636t;
import p289Y0.C2904e;
import p301Z0.C3102b;
import p378f1.C6404b;
import p378f1.C6416n;
import p391g1.C6645c;

/* JADX INFO: renamed from: b1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3972c extends AbstractC3971b {

    /* JADX INFO: renamed from: D */
    private AbstractC2617a f16362D;

    /* JADX INFO: renamed from: E */
    private final List f16363E;

    /* JADX INFO: renamed from: F */
    private final RectF f16364F;

    /* JADX INFO: renamed from: G */
    private final RectF f16365G;

    /* JADX INFO: renamed from: H */
    private final RectF f16366H;

    /* JADX INFO: renamed from: I */
    private final C6416n f16367I;

    /* JADX INFO: renamed from: J */
    private final C6416n.b f16368J;

    /* JADX INFO: renamed from: K */
    private float f16369K;

    /* JADX INFO: renamed from: L */
    private boolean f16370L;

    /* JADX INFO: renamed from: M */
    private C2619c f16371M;

    /* JADX INFO: renamed from: b1.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f16372a;

        static {
            int[] iArr = new int[C3974e.b.values().length];
            f16372a = iArr;
            try {
                iArr[C3974e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16372a[C3974e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C3972c(C2250L c2250l, C3974e c3974e, List list, C2277k c2277k) {
        int i10;
        AbstractC3971b abstractC3971b;
        super(c2250l, c3974e);
        this.f16363E = new ArrayList();
        this.f16364F = new RectF();
        this.f16365G = new RectF();
        this.f16366H = new RectF();
        this.f16367I = new C6416n();
        this.f16368J = new C6416n.b();
        this.f16370L = true;
        C3102b c3102bM18147v = c3974e.m18147v();
        if (c3102bM18147v != null) {
            C2620d c2620dMo12123l = c3102bM18147v.mo12123l();
            this.f16362D = c2620dMo12123l;
            m18118j(c2620dMo12123l);
            this.f16362D.m10147a(this);
        } else {
            this.f16362D = null;
        }
        C3495i c3495i = new C3495i(c2277k.m8900k().size());
        int size = list.size() - 1;
        AbstractC3971b abstractC3971b2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C3974e c3974e2 = (C3974e) list.get(size);
            AbstractC3971b abstractC3971bM18107w = AbstractC3971b.m18107w(this, c3974e2, c2250l, c2277k);
            if (abstractC3971bM18107w != null) {
                c3495i.m14157h(abstractC3971bM18107w.m18109B().m18130e(), abstractC3971bM18107w);
                if (abstractC3971b2 != null) {
                    abstractC3971b2.m18114K(abstractC3971bM18107w);
                    abstractC3971b2 = null;
                } else {
                    this.f16363E.add(0, abstractC3971bM18107w);
                    int i11 = a.f16372a[c3974e2.m18134i().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        abstractC3971b2 = abstractC3971bM18107w;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < c3495i.m14160l(); i10++) {
            AbstractC3971b abstractC3971b3 = (AbstractC3971b) c3495i.m14154d(c3495i.m14156f(i10));
            if (abstractC3971b3 != null && (abstractC3971b = (AbstractC3971b) c3495i.m14154d(abstractC3971b3.m18109B().m18136k())) != null) {
                abstractC3971b3.m18116M(abstractC3971b);
            }
        }
        if (m18108A() != null) {
            this.f16371M = new C2619c(this, this, m18108A());
        }
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: J */
    protected void mo18113J(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        for (int i11 = 0; i11 < this.f16363E.size(); i11++) {
            ((AbstractC3971b) this.f16363E.get(i11)).mo9478i(c2904e, i10, list, c2904e2);
        }
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: L */
    public void mo18115L(boolean z10) {
        super.mo18115L(z10);
        Iterator it = this.f16363E.iterator();
        while (it.hasNext()) {
            ((AbstractC3971b) it.next()).mo18115L(z10);
        }
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: N */
    public void mo18117N(float f10) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("CompositionLayer#setProgress");
        }
        this.f16369K = f10;
        super.mo18117N(f10);
        if (this.f16362D != null) {
            f10 = ((((Float) this.f16362D.mo10153h()).floatValue() * this.f16350q.m18128c().m8898i()) - this.f16350q.m18128c().m8905p()) / (this.f16349p.m8746J().m8894e() + 0.01f);
        }
        if (this.f16362D == null) {
            f10 -= this.f16350q.m18144s();
        }
        if (this.f16350q.m18148w() != 0.0f && !"__container".equals(this.f16350q.m18135j())) {
            f10 /= this.f16350q.m18148w();
        }
        for (int size = this.f16363E.size() - 1; size >= 0; size--) {
            ((AbstractC3971b) this.f16363E.get(size)).mo18117N(f10);
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("CompositionLayer#setProgress");
        }
    }

    /* JADX INFO: renamed from: Q */
    public float m18123Q() {
        return this.f16369K;
    }

    /* JADX INFO: renamed from: R */
    public void m18124R(boolean z10) {
        this.f16370L = z10;
    }

    @Override // p328b1.AbstractC3971b, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        C2619c c2619c;
        C2619c c2619c2;
        C2619c c2619c3;
        C2619c c2619c4;
        C2619c c2619c5;
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7662H) {
            if (c6645c == null) {
                AbstractC2617a abstractC2617a = this.f16362D;
                if (abstractC2617a != null) {
                    abstractC2617a.m10160o(null);
                    return;
                }
                return;
            }
            C2636t c2636t = new C2636t(c6645c);
            this.f16362D = c2636t;
            c2636t.m10147a(this);
            m18118j(this.f16362D);
            return;
        }
        if (obj == InterfaceC2257T.f7678e && (c2619c5 = this.f16371M) != null) {
            c2619c5.m10172c(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7664J && (c2619c4 = this.f16371M) != null) {
            c2619c4.m10175f(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7665K && (c2619c3 = this.f16371M) != null) {
            c2619c3.m10173d(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7666L && (c2619c2 = this.f16371M) != null) {
            c2619c2.m10174e(c6645c);
        } else {
            if (obj != InterfaceC2257T.f7667M || (c2619c = this.f16371M) == null) {
                return;
            }
            c2619c.m10176g(c6645c);
        }
    }

    @Override // p328b1.AbstractC3971b, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        super.mo9477f(rectF, matrix, z10);
        for (int size = this.f16363E.size() - 1; size >= 0; size--) {
            this.f16364F.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((AbstractC3971b) this.f16363E.get(size)).mo9477f(this.f16364F, this.f16348o, true);
            rectF.union(this.f16364F);
        }
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: v */
    void mo18119v(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        Canvas canvasM27359j;
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("CompositionLayer#draw");
        }
        boolean z10 = false;
        boolean z11 = (c6404b == null && this.f16371M == null) ? false : true;
        boolean zM8779f0 = this.f16349p.m8779f0();
        int i11 = JfifUtil.MARKER_FIRST_BYTE;
        if ((zM8779f0 && this.f16363E.size() > 1 && i10 != 255) || (z11 && this.f16349p.m8780g0())) {
            z10 = true;
        }
        if (!z10) {
            i11 = i10;
        }
        C2619c c2619c = this.f16371M;
        if (c2619c != null) {
            c6404b = c2619c.m10171b(matrix, i11);
        }
        if (this.f16370L || !"__container".equals(this.f16350q.m18135j())) {
            this.f16365G.set(0.0f, 0.0f, this.f16350q.m18138m(), this.f16350q.m18137l());
            matrix.mapRect(this.f16365G);
        } else {
            this.f16365G.setEmpty();
            Iterator it = this.f16363E.iterator();
            while (it.hasNext()) {
                ((AbstractC3971b) it.next()).mo9477f(this.f16366H, matrix, true);
                this.f16365G.union(this.f16366H);
            }
        }
        if (z10) {
            this.f16368J.m27365f();
            C6416n.b bVar = this.f16368J;
            bVar.f24737a = i10;
            if (c6404b != null) {
                c6404b.m27290b(bVar);
                c6404b = null;
            }
            canvasM27359j = this.f16367I.m27359j(canvas, this.f16365G, this.f16368J);
        } else {
            canvasM27359j = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.f16365G)) {
            for (int size = this.f16363E.size() - 1; size >= 0; size--) {
                ((AbstractC3971b) this.f16363E.get(size)).mo9475d(canvasM27359j, matrix, i11, c6404b);
            }
        }
        if (z10) {
            this.f16367I.m27357e();
        }
        canvas.restore();
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("CompositionLayer#draw");
        }
    }
}
