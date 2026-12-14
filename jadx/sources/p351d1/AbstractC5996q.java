package p351d1;

import java.util.ArrayList;
import java.util.Collections;
import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.C3103c;
import p301Z0.C3104d;
import p301Z0.C3106f;
import p314a1.C3184f;
import p314a1.C3197s;
import p314a1.EnumC3185g;
import p364e1.AbstractC6100c;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5996q {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22811a = AbstractC6100c.a.m25877a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22812b = AbstractC6100c.a.m25877a("p", "k");

    /* JADX INFO: renamed from: c */
    private static final AbstractC6100c.a f22813c = AbstractC6100c.a.m25877a("n", "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    static C3184f m25492a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        C3104d c3104d;
        ArrayList arrayList = new ArrayList();
        EnumC3185g enumC3185g = null;
        String strMo25864I = null;
        C3103c c3103cM25465g = null;
        C3106f c3106fM25467i = null;
        C3106f c3106fM25467i2 = null;
        C3102b c3102bM25463e = null;
        C3197s.b bVar = null;
        C3197s.c cVar = null;
        C3102b c3102b = null;
        float fNextDouble = 0.0f;
        boolean zMo25866g = false;
        C3104d c3104dM25466h = null;
        while (abstractC6100c.hasNext()) {
            EnumC3185g enumC3185g2 = enumC3185g;
            switch (abstractC6100c.mo25869o(f22811a)) {
                case 0:
                    strMo25864I = abstractC6100c.mo25864I();
                    enumC3185g = enumC3185g2;
                    break;
                case 1:
                    c3104d = c3104dM25466h;
                    abstractC6100c.mo25873u();
                    int iNextInt = -1;
                    while (abstractC6100c.hasNext()) {
                        int iMo25869o = abstractC6100c.mo25869o(f22812b);
                        if (iMo25869o == 0) {
                            iNextInt = abstractC6100c.nextInt();
                        } else if (iMo25869o != 1) {
                            abstractC6100c.mo25870p();
                            abstractC6100c.mo25865O();
                        } else {
                            c3103cM25465g = AbstractC5983d.m25465g(abstractC6100c, c2277k, iNextInt);
                        }
                    }
                    abstractC6100c.mo25871q();
                    enumC3185g = enumC3185g2;
                    c3104dM25466h = c3104d;
                    break;
                case 2:
                    c3104dM25466h = AbstractC5983d.m25466h(abstractC6100c, c2277k);
                    enumC3185g = enumC3185g2;
                    break;
                case 3:
                    c3104d = c3104dM25466h;
                    enumC3185g = abstractC6100c.nextInt() == 1 ? EnumC3185g.LINEAR : EnumC3185g.RADIAL;
                    c3104dM25466h = c3104d;
                    break;
                case 4:
                    c3106fM25467i = AbstractC5983d.m25467i(abstractC6100c, c2277k);
                    enumC3185g = enumC3185g2;
                    break;
                case 5:
                    c3106fM25467i2 = AbstractC5983d.m25467i(abstractC6100c, c2277k);
                    enumC3185g = enumC3185g2;
                    break;
                case 6:
                    c3102bM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                    enumC3185g = enumC3185g2;
                    break;
                case 7:
                    c3104d = c3104dM25466h;
                    bVar = C3197s.b.values()[abstractC6100c.nextInt() - 1];
                    enumC3185g = enumC3185g2;
                    c3104dM25466h = c3104d;
                    break;
                case 8:
                    c3104d = c3104dM25466h;
                    cVar = C3197s.c.values()[abstractC6100c.nextInt() - 1];
                    enumC3185g = enumC3185g2;
                    c3104dM25466h = c3104d;
                    break;
                case 9:
                    c3104d = c3104dM25466h;
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    enumC3185g = enumC3185g2;
                    c3104dM25466h = c3104d;
                    break;
                case 10:
                    zMo25866g = abstractC6100c.mo25866g();
                    enumC3185g = enumC3185g2;
                    break;
                case 11:
                    abstractC6100c.mo25875z();
                    while (abstractC6100c.hasNext()) {
                        abstractC6100c.mo25873u();
                        String strMo25864I2 = null;
                        C3102b c3102bM25463e2 = null;
                        while (abstractC6100c.hasNext()) {
                            int iMo25869o2 = abstractC6100c.mo25869o(f22813c);
                            if (iMo25869o2 != 0) {
                                C3104d c3104d2 = c3104dM25466h;
                                if (iMo25869o2 != 1) {
                                    abstractC6100c.mo25870p();
                                    abstractC6100c.mo25865O();
                                } else {
                                    c3102bM25463e2 = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                                }
                                c3104dM25466h = c3104d2;
                            } else {
                                strMo25864I2 = abstractC6100c.mo25864I();
                            }
                        }
                        C3104d c3104d3 = c3104dM25466h;
                        abstractC6100c.mo25871q();
                        if (strMo25864I2.equals("o")) {
                            c3102b = c3102bM25463e2;
                        } else {
                            if (strMo25864I2.equals("d") || strMo25864I2.equals("g")) {
                                c2277k.m8910u(true);
                                arrayList.add(c3102bM25463e2);
                            }
                            c3104dM25466h = c3104d3;
                        }
                        c3104dM25466h = c3104d3;
                    }
                    c3104d = c3104dM25466h;
                    abstractC6100c.mo25874w();
                    if (arrayList.size() == 1) {
                        arrayList.add((C3102b) arrayList.get(0));
                    }
                    enumC3185g = enumC3185g2;
                    c3104dM25466h = c3104d;
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    enumC3185g = enumC3185g2;
                    break;
            }
        }
        C3104d c3104d4 = c3104dM25466h;
        return new C3184f(strMo25864I, enumC3185g, c3103cM25465g, c3104d4 == null ? new C3104d(Collections.singletonList(new C6643a(100))) : c3104d4, c3106fM25467i, c3106fM25467i2, c3102bM25463e, bVar, cVar, fNextDouble, arrayList, c3102b, zMo25866g);
    }
}
