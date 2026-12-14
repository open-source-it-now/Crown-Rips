package p241U0;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2629m;
import p289Y0.C2904e;
import p314a1.C3196r;
import p314a1.C3198t;
import p328b1.AbstractC3971b;
import p378f1.AbstractC6412j;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2463r implements InterfaceC2458m, AbstractC2617a.b, InterfaceC2456k {

    /* JADX INFO: renamed from: b */
    private final String f8671b;

    /* JADX INFO: renamed from: c */
    private final boolean f8672c;

    /* JADX INFO: renamed from: d */
    private final C2250L f8673d;

    /* JADX INFO: renamed from: e */
    private final C2629m f8674e;

    /* JADX INFO: renamed from: f */
    private boolean f8675f;

    /* JADX INFO: renamed from: a */
    private final Path f8670a = new Path();

    /* JADX INFO: renamed from: g */
    private final C2447b f8676g = new C2447b();

    public C2463r(C2250L c2250l, AbstractC3971b abstractC3971b, C3196r c3196r) {
        this.f8671b = c3196r.m12434b();
        this.f8672c = c3196r.m12436d();
        this.f8673d = c2250l;
        C2629m c2629mMo12123l = c3196r.m12435c().mo12123l();
        this.f8674e = c2629mMo12123l;
        abstractC3971b.m18118j(c2629mMo12123l);
        c2629mMo12123l.m10147a(this);
    }

    /* JADX INFO: renamed from: g */
    private void m9512g() {
        this.f8675f = false;
        this.f8673d.invalidateSelf();
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        m9512g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC2448c interfaceC2448c = (InterfaceC2448c) list.get(i10);
            if (interfaceC2448c instanceof C2466u) {
                C2466u c2466u = (C2466u) interfaceC2448c;
                if (c2466u.m9517k() == C3198t.a.SIMULTANEOUSLY) {
                    this.f8676g.m9481a(c2466u);
                    c2466u.m9513e(this);
                } else if (!(interfaceC2448c instanceof InterfaceC2464s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    InterfaceC2464s interfaceC2464s = (InterfaceC2464s) interfaceC2448c;
                    interfaceC2464s.mo9510h(this);
                    arrayList.add(interfaceC2464s);
                }
            } else if (!(interfaceC2448c instanceof InterfaceC2464s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                InterfaceC2464s interfaceC2464s2 = (InterfaceC2464s) interfaceC2448c;
                interfaceC2464s2.mo9510h(this);
                arrayList.add(interfaceC2464s2);
            }
        }
        this.f8674e.m10195s(arrayList);
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        if (obj == InterfaceC2257T.f7673S) {
            this.f8674e.m10160o(c6645c);
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8671b;
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC6412j.m27346k(c2904e, i10, list, c2904e2, this);
    }

    @Override // p241U0.InterfaceC2458m
    /* JADX INFO: renamed from: t */
    public Path mo9489t() {
        if (this.f8675f && !this.f8674e.m10156k()) {
            return this.f8670a;
        }
        this.f8670a.reset();
        if (this.f8672c) {
            this.f8675f = true;
            return this.f8670a;
        }
        Path path = (Path) this.f8674e.mo10153h();
        if (path == null) {
            return this.f8670a;
        }
        this.f8670a.set(path);
        this.f8670a.setFillType(Path.FillType.EVEN_ODD);
        this.f8676g.m9482b(this.f8670a);
        this.f8675f = true;
        return this.f8670a;
    }
}
