package p241U0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p253V0.C2635s;
import p289Y0.C2904e;
import p314a1.C3191m;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2461p implements InterfaceC2450e, InterfaceC2458m, InterfaceC2455j, AbstractC2617a.b, InterfaceC2456k {

    /* JADX INFO: renamed from: a */
    private final Matrix f8656a = new Matrix();

    /* JADX INFO: renamed from: b */
    private final Path f8657b = new Path();

    /* JADX INFO: renamed from: c */
    private final C2250L f8658c;

    /* JADX INFO: renamed from: d */
    private final AbstractC3971b f8659d;

    /* JADX INFO: renamed from: e */
    private final String f8660e;

    /* JADX INFO: renamed from: f */
    private final boolean f8661f;

    /* JADX INFO: renamed from: g */
    private final AbstractC2617a f8662g;

    /* JADX INFO: renamed from: h */
    private final AbstractC2617a f8663h;

    /* JADX INFO: renamed from: i */
    private final C2635s f8664i;

    /* JADX INFO: renamed from: j */
    private C2449d f8665j;

    public C2461p(C2250L c2250l, AbstractC3971b abstractC3971b, C3191m c3191m) {
        this.f8658c = c2250l;
        this.f8659d = abstractC3971b;
        this.f8660e = c3191m.m12414c();
        this.f8661f = c3191m.m12417f();
        C2620d c2620dMo12123l = c3191m.m12413b().mo12123l();
        this.f8662g = c2620dMo12123l;
        abstractC3971b.m18118j(c2620dMo12123l);
        c2620dMo12123l.m10147a(this);
        C2620d c2620dMo12123l2 = c3191m.m12415d().mo12123l();
        this.f8663h = c2620dMo12123l2;
        abstractC3971b.m18118j(c2620dMo12123l2);
        c2620dMo12123l2.m10147a(this);
        C2635s c2635sM12132b = c3191m.m12416e().m12132b();
        this.f8664i = c2635sM12132b;
        c2635sM12132b.m10207d(abstractC3971b);
        c2635sM12132b.m10208e(this);
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f8658c.invalidateSelf();
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        this.f8665j.mo9474c(list, list2);
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        float fFloatValue = ((Float) this.f8662g.mo10153h()).floatValue();
        float fFloatValue2 = ((Float) this.f8663h.mo10153h()).floatValue();
        float fFloatValue3 = ((Float) this.f8664i.m10214l().mo10153h()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.f8664i.m10210h().mo10153h()).floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f8656a.set(matrix);
            float f10 = i11;
            this.f8656a.preConcat(this.f8664i.m10212j(f10 + fFloatValue2));
            this.f8665j.mo9475d(canvas, this.f8656a, (int) (i10 * AbstractC6412j.m27344i(fFloatValue3, fFloatValue4, f10 / fFloatValue)), c6404b);
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (this.f8664i.m10209f(obj, c6645c)) {
            return;
        }
        if (obj == InterfaceC2257T.f7697x) {
            this.f8662g.m10160o(c6645c);
        } else if (obj == InterfaceC2257T.f7698y) {
            this.f8663h.m10160o(c6645c);
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        this.f8665j.mo9477f(rectF, matrix, z10);
    }

    @Override // p241U0.InterfaceC2455j
    /* JADX INFO: renamed from: g */
    public void mo9499g(ListIterator listIterator) {
        if (this.f8665j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((InterfaceC2448c) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f8665j = new C2449d(this.f8658c, this.f8659d, "Repeater", this.f8661f, arrayList, null);
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8660e;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
        for (int i11 = 0; i11 < this.f8665j.m9486k().size(); i11++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) this.f8665j.m9486k().get(i11);
            if (interfaceC2448c instanceof InterfaceC2456k) {
                AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, (InterfaceC2456k) interfaceC2448c);
            }
        }
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        Path pathMo9489t = this.f8665j.mo9489t();
        this.f8657b.reset();
        float fFloatValue = ((Float) this.f8662g.mo10153h()).floatValue();
        float fFloatValue2 = ((Float) this.f8663h.mo10153h()).floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f8656a.set(this.f8664i.m10212j(i10 + fFloatValue2));
            this.f8657b.addPath(pathMo9489t, this.f8656a);
        }
        return this.f8657b;
    }
}
