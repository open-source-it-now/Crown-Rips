package p351d1;

import p217S0.C2277k;
import p301Z0.C3102b;
import p314a1.C3192n;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5971F {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22769a = AbstractC6100c.a.m25877a("nm", "r", "hd");

    /* JADX INFO: renamed from: a */
    static C3192n m25438a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        boolean zMo25866g = false;
        String strMo25864I = null;
        C3102b c3102bM25464f = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22769a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                c3102bM25464f = AbstractC5983d.m25464f(abstractC6100c, c2277k, true);
            } else if (iMo25869o != 2) {
                abstractC6100c.mo25865O();
            } else {
                zMo25866g = abstractC6100c.mo25866g();
            }
        }
        if (zMo25866g) {
            return null;
        }
        return new C3192n(strMo25864I, c3102bM25464f);
    }
}
