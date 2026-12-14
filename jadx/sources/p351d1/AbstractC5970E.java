package p351d1;

import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.C3114n;
import p314a1.C3191m;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5970E {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22768a = AbstractC6100c.a.m25877a("nm", "c", "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    static C3191m m25437a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        String strMo25864I = null;
        C3102b c3102bM25464f = null;
        C3102b c3102bM25464f2 = null;
        C3114n c3114nM25458h = null;
        boolean zMo25866g = false;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22768a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                c3102bM25464f = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
            } else if (iMo25869o == 2) {
                c3102bM25464f2 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
            } else if (iMo25869o == 3) {
                c3114nM25458h = AbstractC5982c.m25458h(abstractC6100c, c2277k);
            } else if (iMo25869o != 4) {
                abstractC6100c.mo25865O();
            } else {
                zMo25866g = abstractC6100c.mo25866g();
            }
        }
        return new C3191m(strMo25864I, c3102bM25464f, c3102bM25464f2, c3114nM25458h, zMo25866g);
    }
}
