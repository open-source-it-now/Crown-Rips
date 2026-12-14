package p351d1;

import p217S0.C2277k;
import p314a1.C3179a;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5984e {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22785a = AbstractC6100c.a.m25877a("ef");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22786b = AbstractC6100c.a.m25877a("ty", "v");

    /* JADX INFO: renamed from: a */
    private static C3179a m25470a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        C3179a c3179a = null;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (!abstractC6100c.hasNext()) {
                    abstractC6100c.mo25871q();
                    return c3179a;
                }
                int iMo25869o = abstractC6100c.mo25869o(f22786b);
                if (iMo25869o != 0) {
                    if (iMo25869o != 1) {
                        abstractC6100c.mo25870p();
                        abstractC6100c.mo25865O();
                    } else if (z10) {
                        c3179a = new C3179a(AbstractC5983d.m25463e(abstractC6100c, c2277k));
                    } else {
                        abstractC6100c.mo25865O();
                    }
                } else if (abstractC6100c.nextInt() == 0) {
                    z10 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static C3179a m25471b(AbstractC6100c abstractC6100c, C2277k c2277k) {
        C3179a c3179a = null;
        while (abstractC6100c.hasNext()) {
            if (abstractC6100c.mo25869o(f22785a) != 0) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                abstractC6100c.mo25875z();
                while (abstractC6100c.hasNext()) {
                    C3179a c3179aM25470a = m25470a(abstractC6100c, c2277k);
                    if (c3179aM25470a != null) {
                        c3179a = c3179aM25470a;
                    }
                }
                abstractC6100c.mo25874w();
            }
        }
        return c3179a;
    }
}
