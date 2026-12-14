package p351d1;

import p217S0.C2277k;
import p301Z0.C3101a;
import p301Z0.C3102b;
import p364e1.AbstractC6100c;

/* JADX INFO: renamed from: d1.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5990k {

    /* JADX INFO: renamed from: f */
    private static final AbstractC6100c.a f22797f = AbstractC6100c.a.m25877a("ef");

    /* JADX INFO: renamed from: g */
    private static final AbstractC6100c.a f22798g = AbstractC6100c.a.m25877a("nm", "v");

    /* JADX INFO: renamed from: a */
    private C3101a f22799a;

    /* JADX INFO: renamed from: b */
    private C3102b f22800b;

    /* JADX INFO: renamed from: c */
    private C3102b f22801c;

    /* JADX INFO: renamed from: d */
    private C3102b f22802d;

    /* JADX INFO: renamed from: e */
    private C3102b f22803e;

    /* JADX INFO: renamed from: a */
    private void m25481a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        String strMo25864I = "";
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22798g);
            if (iMo25869o != 0) {
                if (iMo25869o == 1) {
                    strMo25864I.getClass();
                    switch (strMo25864I) {
                        case "Distance":
                            this.f22802d = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                            break;
                        case "Opacity":
                            this.f22800b = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                            break;
                        case "Direction":
                            this.f22801c = AbstractC5983d.m25464f(abstractC6100c, c2277k, false);
                            break;
                        case "Shadow Color":
                            this.f22799a = AbstractC5983d.m25461c(abstractC6100c, c2277k);
                            break;
                        case "Softness":
                            this.f22803e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                            break;
                        default:
                            abstractC6100c.mo25865O();
                            break;
                    }
                } else {
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                }
            } else {
                strMo25864I = abstractC6100c.mo25864I();
            }
        }
        abstractC6100c.mo25871q();
    }

    /* JADX INFO: renamed from: b */
    C5989j m25482b(AbstractC6100c abstractC6100c, C2277k c2277k) {
        C3102b c3102b;
        C3102b c3102b2;
        C3102b c3102b3;
        C3102b c3102b4;
        while (abstractC6100c.hasNext()) {
            if (abstractC6100c.mo25869o(f22797f) != 0) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                abstractC6100c.mo25875z();
                while (abstractC6100c.hasNext()) {
                    m25481a(abstractC6100c, c2277k);
                }
                abstractC6100c.mo25874w();
            }
        }
        C3101a c3101a = this.f22799a;
        if (c3101a == null || (c3102b = this.f22800b) == null || (c3102b2 = this.f22801c) == null || (c3102b3 = this.f22802d) == null || (c3102b4 = this.f22803e) == null) {
            return null;
        }
        return new C5989j(c3101a, c3102b, c3102b2, c3102b3, c3102b4);
    }
}
