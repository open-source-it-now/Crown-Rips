package p351d1;

import java.util.ArrayList;
import java.util.Collections;
import p217S0.C2277k;
import p301Z0.C3101a;
import p301Z0.C3102b;
import p301Z0.C3104d;
import p314a1.C3197s;
import p364e1.AbstractC6100c;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5977L {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22776a = AbstractC6100c.a.m25877a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22777b = AbstractC6100c.a.m25877a("n", "v");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    static C3197s m25444a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        ArrayList arrayList = new ArrayList();
        String strMo25864I = null;
        C3197s.b bVar = null;
        C3197s.c cVar = null;
        Object obj = null;
        C3101a c3101aM25461c = null;
        C3102b c3102bM25463e = null;
        String str = null;
        float fNextDouble = 0.0f;
        boolean zMo25866g = false;
        C3104d c3104d = null;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22776a)) {
                case 0:
                    strMo25864I = abstractC6100c.mo25864I();
                    break;
                case 1:
                    c3101aM25461c = AbstractC5983d.m25461c(abstractC6100c, c2277k);
                    break;
                case 2:
                    c3102bM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                    break;
                case 3:
                    c3104d = AbstractC5983d.m25466h(abstractC6100c, c2277k);
                    break;
                case 4:
                    bVar = C3197s.b.values()[abstractC6100c.nextInt() - 1];
                    break;
                case 5:
                    cVar = C3197s.c.values()[abstractC6100c.nextInt() - 1];
                    break;
                case 6:
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    break;
                case 7:
                    zMo25866g = abstractC6100c.mo25866g();
                    break;
                case 8:
                    abstractC6100c.mo25875z();
                    while (abstractC6100c.hasNext()) {
                        abstractC6100c.mo25873u();
                        String strMo25864I2 = str;
                        Object objM25463e = strMo25864I2;
                        while (abstractC6100c.hasNext()) {
                            int iMo25869o = abstractC6100c.mo25869o(f22777b);
                            if (iMo25869o == 0) {
                                strMo25864I2 = abstractC6100c.mo25864I();
                            } else if (iMo25869o != 1) {
                                abstractC6100c.mo25870p();
                                abstractC6100c.mo25865O();
                            } else {
                                objM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                            }
                        }
                        abstractC6100c.mo25871q();
                        strMo25864I2.getClass();
                        switch (strMo25864I2) {
                            case "d":
                            case "g":
                                c2277k.m8910u(true);
                                arrayList.add(objM25463e);
                                break;
                            case "o":
                                obj = objM25463e;
                                break;
                        }
                        str = null;
                    }
                    abstractC6100c.mo25874w();
                    if (arrayList.size() == 1) {
                        arrayList.add((C3102b) arrayList.get(0));
                    }
                    break;
                default:
                    abstractC6100c.mo25865O();
                    continue;
            }
            str = null;
        }
        if (c3104d == null) {
            c3104d = new C3104d(Collections.singletonList(new C6643a(100)));
        }
        if (bVar == null) {
            bVar = C3197s.b.BUTT;
        }
        if (cVar == null) {
            cVar = C3197s.c.MITER;
        }
        return new C3197s(strMo25864I, obj, arrayList, c3101aM25461c, c3104d, c3102bM25463e, bVar, cVar, fNextDouble, zMo25866g);
    }
}
