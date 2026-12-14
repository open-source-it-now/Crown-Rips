package p351d1;

import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.C3106f;
import p301Z0.InterfaceC3115o;
import p314a1.C3190l;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5969D {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22767a = AbstractC6100c.a.m25877a("nm", "p", "s", "r", "hd");

    /* JADX INFO: renamed from: a */
    static C3190l m25436a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        String strMo25864I = null;
        InterfaceC3115o interfaceC3115oM25447b = null;
        C3106f c3106fM25467i = null;
        C3102b c3102bM25463e = null;
        boolean zMo25866g = false;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22767a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                interfaceC3115oM25447b = AbstractC5980a.m25447b(abstractC6100c, c2277k);
            } else if (iMo25869o == 2) {
                c3106fM25467i = AbstractC5983d.m25467i(abstractC6100c, c2277k);
            } else if (iMo25869o == 3) {
                c3102bM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
            } else if (iMo25869o != 4) {
                abstractC6100c.mo25865O();
            } else {
                zMo25866g = abstractC6100c.mo25866g();
            }
        }
        return new C3190l(strMo25864I, interfaceC3115oM25447b, c3106fM25467i, c3102bM25463e, zMo25866g);
    }
}
