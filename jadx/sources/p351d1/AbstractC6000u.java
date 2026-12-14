package p351d1;

import java.util.ArrayList;
import java.util.List;
import p217S0.C2277k;
import p253V0.C2625i;
import p364e1.AbstractC6100c;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6000u {

    /* JADX INFO: renamed from: a */
    static AbstractC6100c.a f22821a = AbstractC6100c.a.m25877a("k");

    /* JADX INFO: renamed from: a */
    static List m25509a(AbstractC6100c abstractC6100c, C2277k c2277k, float f10, InterfaceC5979N interfaceC5979N, boolean z10) {
        AbstractC6100c abstractC6100c2;
        C2277k c2277k2;
        float f11;
        InterfaceC5979N interfaceC5979N2;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (abstractC6100c.mo25867i() == AbstractC6100c.b.STRING) {
            c2277k.m8890a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC6100c.mo25873u();
        while (abstractC6100c.hasNext()) {
            if (abstractC6100c.mo25869o(f22821a) != 0) {
                abstractC6100c.mo25865O();
            } else if (abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY) {
                abstractC6100c.mo25875z();
                if (abstractC6100c.mo25867i() == AbstractC6100c.b.NUMBER) {
                    AbstractC6100c abstractC6100c3 = abstractC6100c;
                    C2277k c2277k3 = c2277k;
                    float f12 = f10;
                    InterfaceC5979N interfaceC5979N3 = interfaceC5979N;
                    boolean z12 = z10;
                    C6643a c6643aM25503c = AbstractC5999t.m25503c(abstractC6100c3, c2277k3, f12, interfaceC5979N3, false, z12);
                    abstractC6100c2 = abstractC6100c3;
                    c2277k2 = c2277k3;
                    f11 = f12;
                    interfaceC5979N2 = interfaceC5979N3;
                    z11 = z12;
                    arrayList.add(c6643aM25503c);
                } else {
                    abstractC6100c2 = abstractC6100c;
                    c2277k2 = c2277k;
                    f11 = f10;
                    interfaceC5979N2 = interfaceC5979N;
                    z11 = z10;
                    while (abstractC6100c2.hasNext()) {
                        arrayList.add(AbstractC5999t.m25503c(abstractC6100c2, c2277k2, f11, interfaceC5979N2, true, z11));
                    }
                }
                abstractC6100c2.mo25874w();
                abstractC6100c = abstractC6100c2;
                c2277k = c2277k2;
                f10 = f11;
                interfaceC5979N = interfaceC5979N2;
                z10 = z11;
            } else {
                AbstractC6100c abstractC6100c4 = abstractC6100c;
                arrayList.add(AbstractC5999t.m25503c(abstractC6100c4, c2277k, f10, interfaceC5979N, false, z10));
                abstractC6100c = abstractC6100c4;
            }
        }
        abstractC6100c.mo25871q();
        m25510b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m25510b(List list) {
        int i10;
        Object obj;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            C6643a c6643a = (C6643a) list.get(i11);
            i11++;
            C6643a c6643a2 = (C6643a) list.get(i11);
            c6643a.f25912h = Float.valueOf(c6643a2.f25911g);
            if (c6643a.f25907c == null && (obj = c6643a2.f25906b) != null) {
                c6643a.f25907c = obj;
                if (c6643a instanceof C2625i) {
                    ((C2625i) c6643a).m10188j();
                }
            }
        }
        C6643a c6643a3 = (C6643a) list.get(i10);
        if ((c6643a3.f25906b == null || c6643a3.f25907c == null) && list.size() > 1) {
            list.remove(c6643a3);
        }
    }
}
