package p241U0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p217S0.C2250L;
import p217S0.C2277k;
import p253V0.AbstractC2617a;
import p253V0.C2635s;
import p289Y0.C2904e;
import p289Y0.InterfaceC2905f;
import p301Z0.C3114n;
import p314a1.C3195q;
import p314a1.InterfaceC3181c;
import p328b1.AbstractC3971b;
import p378f1.C6404b;
import p378f1.C6416n;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2449d implements InterfaceC2450e, InterfaceC2458m, AbstractC2617a.b, InterfaceC2905f {

    /* JADX INFO: renamed from: a */
    private final C6416n.b f8556a;

    /* JADX INFO: renamed from: b */
    private final RectF f8557b;

    /* JADX INFO: renamed from: c */
    private final C6416n f8558c;

    /* JADX INFO: renamed from: d */
    private final Matrix f8559d;

    /* JADX INFO: renamed from: e */
    private final Path f8560e;

    /* JADX INFO: renamed from: f */
    private final RectF f8561f;

    /* JADX INFO: renamed from: g */
    private final String f8562g;

    /* JADX INFO: renamed from: h */
    private final boolean f8563h;

    /* JADX INFO: renamed from: i */
    private final List f8564i;

    /* JADX INFO: renamed from: j */
    private final C2250L f8565j;

    /* JADX INFO: renamed from: k */
    private List f8566k;

    /* JADX INFO: renamed from: l */
    private C2635s f8567l;

    public C2449d(C2250L c2250l, AbstractC3971b abstractC3971b, C3195q c3195q, C2277k c2277k) {
        this(c2250l, abstractC3971b, c3195q.m12432c(), c3195q.m12433d(), m9483g(c2250l, c2277k, abstractC3971b, c3195q.m12431b()), m9484j(c3195q.m12431b()));
    }

    /* JADX INFO: renamed from: g */
    private static List m9483g(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC2448c interfaceC2448cMo12131a = ((InterfaceC3181c) list.get(i10)).mo12131a(c2250l, c2277k, abstractC3971b);
            if (interfaceC2448cMo12131a != null) {
                arrayList.add(interfaceC2448cMo12131a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    static C3114n m9484j(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC3181c interfaceC3181c = (InterfaceC3181c) list.get(i10);
            if (interfaceC3181c instanceof C3114n) {
                return (C3114n) interfaceC3181c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private boolean m9485n() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f8564i.size(); i11++) {
            if ((this.f8564i.get(i11) instanceof InterfaceC2450e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f8565j.invalidateSelf();
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f8564i.size());
        arrayList.addAll(list);
        for (int size = this.f8564i.size() - 1; size >= 0; size--) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) this.f8564i.get(size);
            interfaceC2448c.mo9474c(arrayList, this.f8564i.subList(0, size));
            arrayList.add(interfaceC2448c);
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        if (this.f8563h) {
            return;
        }
        this.f8559d.set(matrix);
        C2635s c2635s = this.f8567l;
        if (c2635s != null) {
            this.f8559d.preConcat(c2635s.m10211i());
            i10 = (int) (((((this.f8567l.m10213k() == null ? 100 : ((Integer) this.f8567l.m10213k().mo10153h()).intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean zM8779f0 = this.f8565j.m8779f0();
        int i11 = JfifUtil.MARKER_FIRST_BYTE;
        boolean z10 = (zM8779f0 && m9485n() && i10 != 255) || (c6404b != null && this.f8565j.m8780g0() && m9485n());
        if (!z10) {
            i11 = i10;
        }
        if (z10) {
            this.f8557b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo9477f(this.f8557b, matrix, true);
            C6416n.b bVar = this.f8556a;
            bVar.f24737a = i10;
            if (c6404b != null) {
                c6404b.m27290b(bVar);
                c6404b = null;
            } else {
                bVar.f24740d = null;
            }
            canvas = this.f8558c.m27359j(canvas, this.f8557b, this.f8556a);
        } else if (c6404b != null) {
            C6404b c6404b2 = new C6404b(c6404b);
            c6404b2.m27297i(i11);
            c6404b = c6404b2;
        }
        for (int size = this.f8564i.size() - 1; size >= 0; size--) {
            Object obj = this.f8564i.get(size);
            if (obj instanceof InterfaceC2450e) {
                ((InterfaceC2450e) obj).mo9475d(canvas, this.f8559d, i11, c6404b);
            }
        }
        if (z10) {
            this.f8558c.m27357e();
        }
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        C2635s c2635s = this.f8567l;
        if (c2635s != null) {
            c2635s.m10209f(obj, c6645c);
        }
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        this.f8559d.set(matrix);
        C2635s c2635s = this.f8567l;
        if (c2635s != null) {
            this.f8559d.preConcat(c2635s.m10211i());
        }
        this.f8561f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f8564i.size() - 1; size >= 0; size--) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) this.f8564i.get(size);
            if (interfaceC2448c instanceof InterfaceC2450e) {
                ((InterfaceC2450e) interfaceC2448c).mo9477f(this.f8561f, this.f8559d, z10);
                rectF.union(this.f8561f);
            }
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8562g;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        if (c2904e.m11367g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c2904e2 = c2904e2.m11363a(getName());
                if (c2904e.m11364c(getName(), i10)) {
                    list.add(c2904e2.m11369i(this));
                }
            }
            if (c2904e.m11368h(getName(), i10)) {
                int iM11366e = i10 + c2904e.m11366e(getName(), i10);
                for (int i11 = 0; i11 < this.f8564i.size(); i11++) {
                    InterfaceC2448c interfaceC2448c = (InterfaceC2448c) this.f8564i.get(i11);
                    if (interfaceC2448c instanceof InterfaceC2905f) {
                        ((InterfaceC2905f) interfaceC2448c).mo9478i(c2904e, iM11366e, list, c2904e2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public List m9486k() {
        return this.f8564i;
    }

    /* JADX INFO: renamed from: l */
    List m9487l() {
        if (this.f8566k == null) {
            this.f8566k = new ArrayList();
            for (int i10 = 0; i10 < this.f8564i.size(); i10++) {
                InterfaceC2448c interfaceC2448c = (InterfaceC2448c) this.f8564i.get(i10);
                if (interfaceC2448c instanceof InterfaceC2458m) {
                    this.f8566k.add((InterfaceC2458m) interfaceC2448c);
                }
            }
        }
        return this.f8566k;
    }

    /* JADX INFO: renamed from: m */
    Matrix m9488m() {
        C2635s c2635s = this.f8567l;
        if (c2635s != null) {
            return c2635s.m10211i();
        }
        this.f8559d.reset();
        return this.f8559d;
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        this.f8559d.reset();
        C2635s c2635s = this.f8567l;
        if (c2635s != null) {
            this.f8559d.set(c2635s.m10211i());
        }
        this.f8560e.reset();
        if (this.f8563h) {
            return this.f8560e;
        }
        for (int size = this.f8564i.size() - 1; size >= 0; size--) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) this.f8564i.get(size);
            if (interfaceC2448c instanceof InterfaceC2458m) {
                this.f8560e.addPath(((InterfaceC2458m) interfaceC2448c).mo9489t(), this.f8559d);
            }
        }
        return this.f8560e;
    }

    C2449d(C2250L c2250l, AbstractC3971b abstractC3971b, String str, boolean z10, List list, C3114n c3114n) {
        this.f8556a = new C6416n.b();
        this.f8557b = new RectF();
        this.f8558c = new C6416n();
        this.f8559d = new Matrix();
        this.f8560e = new Path();
        this.f8561f = new RectF();
        this.f8562g = str;
        this.f8565j = c2250l;
        this.f8563h = z10;
        this.f8564i = list;
        if (c3114n != null) {
            C2635s c2635sM12132b = c3114n.m12132b();
            this.f8567l = c2635sM12132b;
            c2635sM12132b.m10207d(abstractC3971b);
            this.f8567l.m10208e(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list.get(size);
            if (interfaceC2448c instanceof InterfaceC2455j) {
                arrayList.add((InterfaceC2455j) interfaceC2448c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC2455j) arrayList.get(size2)).mo9499g(list.listIterator(list.size()));
        }
    }
}
