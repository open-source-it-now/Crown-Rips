package p241U0;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p217S0.C2250L;
import p253V0.AbstractC2617a;
import p289Y0.C2900a;
import p314a1.C3192n;
import p314a1.C3193o;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: U0.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2462q implements InterfaceC2464s, AbstractC2617a.b {

    /* JADX INFO: renamed from: a */
    private final C2250L f8666a;

    /* JADX INFO: renamed from: b */
    private final String f8667b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2617a f8668c;

    /* JADX INFO: renamed from: d */
    private C3193o f8669d;

    public C2462q(C2250L c2250l, AbstractC3971b abstractC3971b, C3192n c3192n) {
        this.f8666a = c2250l;
        this.f8667b = c3192n.m12419c();
        AbstractC2617a abstractC2617aMo12123l = c3192n.m12418b().mo12123l();
        this.f8668c = abstractC2617aMo12123l;
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        abstractC2617aMo12123l.m10147a(this);
    }

    /* JADX INFO: renamed from: e */
    private static int m9506e(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: g */
    private static int m9507g(int i10, int i11) {
        return i10 - (m9506e(i10, i11) * i11);
    }

    /* JADX INFO: renamed from: j */
    private C3193o m9508j(C3193o c3193o) {
        List listM12420a = c3193o.m12420a();
        boolean zM12423d = c3193o.m12423d();
        int size = listM12420a.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            C2900a c2900a = (C2900a) listM12420a.get(size);
            C2900a c2900a2 = (C2900a) listM12420a.get(m9507g(size - 1, listM12420a.size()));
            PointF pointFM11347c = (size != 0 || zM12423d) ? c2900a2.m11347c() : c3193o.m12421b();
            i10 = (((size != 0 || zM12423d) ? c2900a2.m11346b() : pointFM11347c).equals(pointFM11347c) && c2900a.m11345a().equals(pointFM11347c) && !(!c3193o.m12423d() && (size == 0 || size == listM12420a.size() - 1))) ? i10 + 2 : i10 + 1;
            size--;
        }
        C3193o c3193o2 = this.f8669d;
        if (c3193o2 == null || c3193o2.m12420a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new C2900a());
            }
            this.f8669d = new C3193o(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f8669d.m12424e(zM12423d);
        return this.f8669d;
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f8666a.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    @Override // p241U0.InterfaceC2464s
    /* JADX INFO: renamed from: b */
    public C3193o mo9509b(C3193o c3193o) {
        boolean z10;
        C3193o c3193o2;
        List listM12420a = c3193o.m12420a();
        if (listM12420a.size() > 2) {
            float fFloatValue = ((Float) this.f8668c.mo10153h()).floatValue();
            if (fFloatValue != 0.0f) {
                C3193o c3193oM9508j = m9508j(c3193o);
                c3193oM9508j.m12425f(c3193o.m12421b().x, c3193o.m12421b().y);
                List listM12420a2 = c3193oM9508j.m12420a();
                boolean zM12423d = c3193o.m12423d();
                int i10 = 0;
                int i11 = 0;
                while (i10 < listM12420a.size()) {
                    C2900a c2900a = (C2900a) listM12420a.get(i10);
                    C2900a c2900a2 = (C2900a) listM12420a.get(m9507g(i10 - 1, listM12420a.size()));
                    C2900a c2900a3 = (C2900a) listM12420a.get(m9507g(i10 - 2, listM12420a.size()));
                    PointF pointFM11347c = (i10 != 0 || zM12423d) ? c2900a2.m11347c() : c3193o.m12421b();
                    PointF pointFM11346b = (i10 != 0 || zM12423d) ? c2900a2.m11346b() : pointFM11347c;
                    PointF pointFM11345a = c2900a.m11345a();
                    PointF pointFM11347c2 = c2900a3.m11347c();
                    PointF pointFM11347c3 = c2900a.m11347c();
                    if (c3193o.m12423d()) {
                        z10 = false;
                    } else {
                        z10 = true;
                        if (i10 != 0 && i10 != listM12420a.size() - 1) {
                            z10 = false;
                        }
                    }
                    if (pointFM11346b.equals(pointFM11347c) && pointFM11345a.equals(pointFM11347c) && !z10) {
                        float f10 = pointFM11347c.x;
                        float f11 = f10 - pointFM11347c2.x;
                        float f12 = pointFM11347c.y;
                        float f13 = f12 - pointFM11347c2.y;
                        float f14 = pointFM11347c3.x - f10;
                        float f15 = pointFM11347c3.y - f12;
                        C3193o c3193o3 = c3193oM9508j;
                        float fHypot = (float) Math.hypot(f11, f13);
                        float fHypot2 = (float) Math.hypot(f14, f15);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f16 = pointFM11347c.x;
                        float f17 = ((pointFM11347c2.x - f16) * fMin) + f16;
                        float f18 = pointFM11347c.y;
                        float f19 = ((pointFM11347c2.y - f18) * fMin) + f18;
                        float f20 = ((pointFM11347c3.x - f16) * fMin2) + f16;
                        float f21 = ((pointFM11347c3.y - f18) * fMin2) + f18;
                        float f22 = f17 - ((f17 - f16) * 0.5519f);
                        float f23 = f19 - ((f19 - f18) * 0.5519f);
                        float f24 = f20 - ((f20 - f16) * 0.5519f);
                        float f25 = f21 - ((f21 - f18) * 0.5519f);
                        C2900a c2900a4 = (C2900a) listM12420a2.get(m9507g(i11 - 1, listM12420a2.size()));
                        C2900a c2900a5 = (C2900a) listM12420a2.get(i11);
                        c2900a4.m11349e(f17, f19);
                        c2900a4.m11350f(f17, f19);
                        c3193o2 = c3193o3;
                        if (i10 == 0) {
                            c3193o2.m12425f(f17, f19);
                        }
                        c2900a5.m11348d(f22, f23);
                        C2900a c2900a6 = (C2900a) listM12420a2.get(i11 + 1);
                        c2900a5.m11349e(f24, f25);
                        c2900a5.m11350f(f20, f21);
                        c2900a6.m11348d(f20, f21);
                        i11 += 2;
                    } else {
                        c3193o2 = c3193oM9508j;
                        C2900a c2900a7 = (C2900a) listM12420a2.get(m9507g(i11 - 1, listM12420a2.size()));
                        C2900a c2900a8 = (C2900a) listM12420a2.get(i11);
                        c2900a7.m11349e(c2900a2.m11346b().x, c2900a2.m11346b().y);
                        c2900a7.m11350f(c2900a2.m11347c().x, c2900a2.m11347c().y);
                        c2900a8.m11348d(c2900a.m11345a().x, c2900a.m11345a().y);
                        i11++;
                    }
                    i10++;
                    c3193oM9508j = c3193o2;
                    listM12420a = listM12420a;
                }
                return c3193oM9508j;
            }
        }
        return c3193o;
    }

    @Override // p241U0.InterfaceC2464s
    /* JADX INFO: renamed from: h */
    public void mo9510h(AbstractC2617a.b bVar) {
        this.f8668c.m10147a(bVar);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC2617a m9511i() {
        return this.f8668c;
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
    }
}
