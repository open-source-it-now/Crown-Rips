package p351d1;

import p217S0.C2277k;
import p301Z0.C3108h;
import p314a1.C3196r;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5976K {

    /* JADX INFO: renamed from: a */
    static AbstractC6100c.a f22775a = AbstractC6100c.a.m25877a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    static C3196r m25443a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        String strMo25864I = null;
        int iNextInt = 0;
        boolean zMo25866g = false;
        C3108h c3108hM25469k = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22775a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                iNextInt = abstractC6100c.nextInt();
            } else if (iMo25869o == 2) {
                c3108hM25469k = AbstractC5983d.m25469k(abstractC6100c, c2277k);
            } else if (iMo25869o != 3) {
                abstractC6100c.mo25865O();
            } else {
                zMo25866g = abstractC6100c.mo25866g();
            }
        }
        return new C3196r(strMo25864I, iNextInt, c3108hM25469k, zMo25866g);
    }
}
