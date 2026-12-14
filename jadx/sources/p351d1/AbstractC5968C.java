package p351d1;

import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.InterfaceC3115o;
import p314a1.C3189k;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5968C {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22766a = AbstractC6100c.a.m25877a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    /* JADX INFO: renamed from: a */
    static C3189k m25435a(AbstractC6100c abstractC6100c, C2277k c2277k, int i10) {
        boolean zMo25866g = false;
        boolean z10 = i10 == 3;
        String strMo25864I = null;
        C3189k.a aVarM12407b = null;
        C3102b c3102bM25464f = null;
        InterfaceC3115o interfaceC3115oM25447b = null;
        C3102b c3102bM25464f2 = null;
        C3102b c3102bM25463e = null;
        C3102b c3102bM25463e2 = null;
        C3102b c3102bM25464f3 = null;
        C3102b c3102bM25464f4 = null;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22766a)) {
                case 0:
                    strMo25864I = abstractC6100c.mo25864I();
                    break;
                case 1:
                    aVarM12407b = C3189k.a.m12407b(abstractC6100c.nextInt());
                    break;
                case 2:
                    c3102bM25464f = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 3:
                    interfaceC3115oM25447b = AbstractC5980a.m25447b(abstractC6100c, c2277k);
                    break;
                case 4:
                    c3102bM25464f2 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 5:
                    c3102bM25463e2 = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                    break;
                case 6:
                    c3102bM25464f4 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 7:
                    c3102bM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                    break;
                case 8:
                    c3102bM25464f3 = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                    break;
                case 9:
                    zMo25866g = abstractC6100c.mo25866g();
                    break;
                case 10:
                    z10 = abstractC6100c.nextInt() == 3;
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        return new C3189k(strMo25864I, aVarM12407b, c3102bM25464f, interfaceC3115oM25447b, c3102bM25464f2, c3102bM25463e, c3102bM25463e2, c3102bM25464f3, c3102bM25464f4, zMo25866g, z10);
    }
}
