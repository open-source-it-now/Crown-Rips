package p034C9;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p177O8.C1856U;

/* JADX INFO: renamed from: C9.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0339C {
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m1269a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C0348G0 m1270b(List list, AbstractC0344E0 abstractC0344E0, InterfaceC1409m interfaceC1409m, List list2) {
        if (list == null) {
            m1269a(0);
        }
        if (abstractC0344E0 == null) {
            m1269a(1);
        }
        if (interfaceC1409m == null) {
            m1269a(2);
        }
        if (list2 == null) {
            m1269a(3);
        }
        C0348G0 c0348g0M1271c = m1271c(list, abstractC0344E0, interfaceC1409m, list2, null);
        if (c0348g0M1271c != null) {
            return c0348g0M1271c;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX INFO: renamed from: c */
    public static C0348G0 m1271c(List list, AbstractC0344E0 abstractC0344E0, InterfaceC1409m interfaceC1409m, List list2, boolean[] zArr) {
        if (list == null) {
            m1269a(5);
        }
        if (abstractC0344E0 == null) {
            m1269a(6);
        }
        if (interfaceC1409m == null) {
            m1269a(7);
        }
        if (list2 == null) {
            m1269a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) it.next();
            C1856U c1856uM7197N0 = C1856U.m7197N0(interfaceC1409m, interfaceC1410m0.getAnnotations(), interfaceC1410m0.mo5202E(), interfaceC1410m0.mo5205n(), interfaceC1410m0.getName(), i10, InterfaceC1400h0.f4611a, interfaceC1410m0.mo5203e0());
            map.put(interfaceC1410m0.mo240k(), new C0342D0(c1856uM7197N0.mo180s()));
            map2.put(interfaceC1410m0, c1856uM7197N0);
            list2.add(c1856uM7197N0);
            i10++;
        }
        AbstractC0420w0 abstractC0420w0M1597j = AbstractC0420w0.m1597j(map);
        C0348G0 c0348g0M1304h = C0348G0.m1304h(abstractC0344E0, abstractC0420w0M1597j);
        C0348G0 c0348g0M1304h2 = C0348G0.m1304h(abstractC0344E0.m1283h(), abstractC0420w0M1597j);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            InterfaceC1410m0 interfaceC1410m1 = (InterfaceC1410m0) it2.next();
            C1856U c1856u = (C1856U) map2.get(interfaceC1410m1);
            for (AbstractC0367S abstractC0367S : interfaceC1410m1.getUpperBounds()) {
                InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
                AbstractC0367S abstractC0367SM1315p = (((interfaceC1399hMo267q instanceof InterfaceC1410m0) && AbstractC0889d.m3419p((InterfaceC1410m0) interfaceC1399hMo267q)) ? c0348g0M1304h : c0348g0M1304h2).m1315p(abstractC0367S, EnumC0362N0.OUT_VARIANCE);
                if (abstractC0367SM1315p == null) {
                    return null;
                }
                if (abstractC0367SM1315p != abstractC0367S && zArr != null) {
                    zArr[0] = true;
                }
                c1856u.m7203K0(abstractC0367SM1315p);
            }
            c1856u.m7205T0();
        }
        return c0348g0M1304h;
    }
}
