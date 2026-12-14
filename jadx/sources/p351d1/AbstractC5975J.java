package p351d1;

import java.util.ArrayList;
import p217S0.C2277k;
import p314a1.C3195q;
import p314a1.InterfaceC3181c;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5975J {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22774a = AbstractC6100c.a.m25877a("nm", "hd", "it");

    /* JADX INFO: renamed from: a */
    static C3195q m25442a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        ArrayList arrayList = new ArrayList();
        String strMo25864I = null;
        boolean zMo25866g = false;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22774a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                zMo25866g = abstractC6100c.mo25866g();
            } else if (iMo25869o != 2) {
                abstractC6100c.mo25865O();
            } else {
                abstractC6100c.mo25875z();
                while (abstractC6100c.hasNext()) {
                    InterfaceC3181c interfaceC3181cM25474a = AbstractC5987h.m25474a(abstractC6100c, c2277k);
                    if (interfaceC3181cM25474a != null) {
                        arrayList.add(interfaceC3181cM25474a);
                    }
                }
                abstractC6100c.mo25874w();
            }
        }
        return new C3195q(strMo25864I, arrayList, zMo25866g);
    }
}
