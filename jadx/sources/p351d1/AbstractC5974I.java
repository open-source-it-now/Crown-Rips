package p351d1;

import android.graphics.Path;
import java.util.Collections;
import p217S0.C2277k;
import p301Z0.C3101a;
import p301Z0.C3104d;
import p314a1.C3194p;
import p364e1.AbstractC6100c;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5974I {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22773a = AbstractC6100c.a.m25877a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    static C3194p m25441a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        C3104d c3104d = null;
        String strMo25864I = null;
        C3101a c3101aM25461c = null;
        boolean zMo25866g = false;
        boolean zMo25866g2 = false;
        int iNextInt = 1;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22773a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                c3101aM25461c = AbstractC5983d.m25461c(abstractC6100c, c2277k);
            } else if (iMo25869o == 2) {
                c3104d = AbstractC5983d.m25466h(abstractC6100c, c2277k);
            } else if (iMo25869o == 3) {
                zMo25866g = abstractC6100c.mo25866g();
            } else if (iMo25869o == 4) {
                iNextInt = abstractC6100c.nextInt();
            } else if (iMo25869o != 5) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                zMo25866g2 = abstractC6100c.mo25866g();
            }
        }
        if (c3104d == null) {
            c3104d = new C3104d(Collections.singletonList(new C6643a(100)));
        }
        return new C3194p(strMo25864I, zMo25866g, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c3101aM25461c, c3104d, zMo25866g2);
    }
}
