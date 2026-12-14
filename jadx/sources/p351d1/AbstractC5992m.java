package p351d1;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import p217S0.C2277k;
import p289Y0.C2903d;
import p314a1.C3195q;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5992m {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22805a = AbstractC6100c.a.m25877a("ch", "size", "w", "style", "fFamily", Constants.ScionAnalytics.MessageType.DATA_MESSAGE);

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22806b = AbstractC6100c.a.m25877a("shapes");

    /* JADX INFO: renamed from: a */
    static C2903d m25484a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        ArrayList arrayList = new ArrayList();
        abstractC6100c.mo25873u();
        double dNextDouble = 0.0d;
        String strMo25864I = null;
        String strMo25864I2 = null;
        char cCharAt = 0;
        double dNextDouble2 = 0.0d;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22805a);
            if (iMo25869o == 0) {
                cCharAt = abstractC6100c.mo25864I().charAt(0);
            } else if (iMo25869o == 1) {
                dNextDouble2 = abstractC6100c.nextDouble();
            } else if (iMo25869o == 2) {
                dNextDouble = abstractC6100c.nextDouble();
            } else if (iMo25869o == 3) {
                strMo25864I = abstractC6100c.mo25864I();
            } else if (iMo25869o == 4) {
                strMo25864I2 = abstractC6100c.mo25864I();
            } else if (iMo25869o != 5) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                abstractC6100c.mo25873u();
                while (abstractC6100c.hasNext()) {
                    if (abstractC6100c.mo25869o(f22806b) != 0) {
                        abstractC6100c.mo25870p();
                        abstractC6100c.mo25865O();
                    } else {
                        abstractC6100c.mo25875z();
                        while (abstractC6100c.hasNext()) {
                            arrayList.add((C3195q) AbstractC5987h.m25474a(abstractC6100c, c2277k));
                        }
                        abstractC6100c.mo25874w();
                    }
                }
                abstractC6100c.mo25871q();
            }
        }
        abstractC6100c.mo25871q();
        return new C2903d(arrayList, cCharAt, dNextDouble2, dNextDouble, strMo25864I, strMo25864I2);
    }
}
