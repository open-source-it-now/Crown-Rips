package p351d1;

import p289Y0.C2902c;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5993n {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22807a = AbstractC6100c.a.m25877a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    static C2902c m25485a(AbstractC6100c abstractC6100c) {
        abstractC6100c.mo25873u();
        String strMo25864I = null;
        String strMo25864I2 = null;
        float fNextDouble = 0.0f;
        String strMo25864I3 = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22807a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 1) {
                strMo25864I3 = abstractC6100c.mo25864I();
            } else if (iMo25869o == 2) {
                strMo25864I2 = abstractC6100c.mo25864I();
            } else if (iMo25869o != 3) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                fNextDouble = (float) abstractC6100c.nextDouble();
            }
        }
        abstractC6100c.mo25871q();
        return new C2902c(strMo25864I, strMo25864I3, strMo25864I2, fNextDouble);
    }
}
