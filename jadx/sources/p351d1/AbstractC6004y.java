package p351d1;

import p314a1.C3188j;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6004y {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22830a = AbstractC6100c.a.m25877a("nm", "mm", "hd");

    /* JADX INFO: renamed from: a */
    static C3188j m25520a(AbstractC6100c abstractC6100c) {
        String strMo25864I = null;
        boolean zMo25866g = false;
        C3188j.a aVarM12394b = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22830a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                aVarM12394b = C3188j.a.m12394b(abstractC6100c.nextInt());
            } else if (iMo25869o != 2) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                zMo25866g = abstractC6100c.mo25866g();
            }
        }
        return new C3188j(strMo25864I, aVarM12394b, zMo25866g);
    }
}
