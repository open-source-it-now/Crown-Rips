package p351d1;

import android.graphics.Path;
import java.util.Collections;
import p217S0.C2277k;
import p301Z0.C3103c;
import p301Z0.C3104d;
import p301Z0.C3106f;
import p314a1.C3183e;
import p314a1.EnumC3185g;
import p364e1.AbstractC6100c;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5995p {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22809a = AbstractC6100c.a.m25877a("nm", "g", "o", "t", "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22810b = AbstractC6100c.a.m25877a("p", "k");

    /* JADX INFO: renamed from: a */
    static C3183e m25491a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        C3104d c3104d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo25864I = null;
        EnumC3185g enumC3185g = null;
        C3103c c3103cM25465g = null;
        C3106f c3106fM25467i = null;
        C3106f c3106fM25467i2 = null;
        boolean zMo25866g = false;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22809a)) {
                case 0:
                    strMo25864I = abstractC6100c.mo25864I();
                    break;
                case 1:
                    abstractC6100c.mo25873u();
                    int iNextInt = -1;
                    while (abstractC6100c.hasNext()) {
                        int iMo25869o = abstractC6100c.mo25869o(f22810b);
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
                    break;
                case 2:
                    c3104d = AbstractC5983d.m25466h(abstractC6100c, c2277k);
                    break;
                case 3:
                    enumC3185g = abstractC6100c.nextInt() == 1 ? EnumC3185g.LINEAR : EnumC3185g.RADIAL;
                    break;
                case 4:
                    c3106fM25467i = AbstractC5983d.m25467i(abstractC6100c, c2277k);
                    break;
                case 5:
                    c3106fM25467i2 = AbstractC5983d.m25467i(abstractC6100c, c2277k);
                    break;
                case 6:
                    fillType = abstractC6100c.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo25866g = abstractC6100c.mo25866g();
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        if (c3104d == null) {
            c3104d = new C3104d(Collections.singletonList(new C6643a(100)));
        }
        return new C3183e(strMo25864I, enumC3185g, fillType, c3103cM25465g, c3104d, c3106fM25467i, c3106fM25467i2, null, null, zMo25866g);
    }
}
