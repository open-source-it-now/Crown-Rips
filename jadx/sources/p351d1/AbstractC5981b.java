package p351d1;

import java.util.Collections;
import p217S0.C2277k;
import p301Z0.C3101a;
import p301Z0.C3102b;
import p301Z0.C3104d;
import p301Z0.C3111k;
import p301Z0.C3112l;
import p301Z0.C3113m;
import p314a1.EnumC3199u;
import p364e1.AbstractC6100c;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5981b {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22780a = AbstractC6100c.a.m25877a("s", "a");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22781b = AbstractC6100c.a.m25877a("s", "e", "o", "r");

    /* JADX INFO: renamed from: c */
    private static final AbstractC6100c.a f22782c = AbstractC6100c.a.m25877a("fc", "sc", "sw", "t", "o");

    /* JADX INFO: renamed from: a */
    public static C3111k m25448a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        C3113m c3113mM25450c = null;
        C3112l c3112lM25449b = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22780a);
            if (iMo25869o == 0) {
                c3112lM25449b = m25449b(abstractC6100c, c2277k);
            } else if (iMo25869o != 1) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                c3113mM25450c = m25450c(abstractC6100c, c2277k);
            }
        }
        abstractC6100c.mo25871q();
        return new C3111k(c3113mM25450c, c3112lM25449b);
    }

    /* JADX INFO: renamed from: b */
    private static C3112l m25449b(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        C3104d c3104d = null;
        C3104d c3104dM25466h = null;
        C3104d c3104dM25466h2 = null;
        EnumC3199u enumC3199u = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22781b);
            if (iMo25869o == 0) {
                c3104d = AbstractC5983d.m25466h(abstractC6100c, c2277k);
            } else if (iMo25869o == 1) {
                c3104dM25466h = AbstractC5983d.m25466h(abstractC6100c, c2277k);
            } else if (iMo25869o == 2) {
                c3104dM25466h2 = AbstractC5983d.m25466h(abstractC6100c, c2277k);
            } else if (iMo25869o != 3) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                int iNextInt = abstractC6100c.nextInt();
                if (iNextInt == 1 || iNextInt == 2) {
                    enumC3199u = iNextInt == 1 ? EnumC3199u.PERCENT : EnumC3199u.INDEX;
                } else {
                    c2277k.m8890a("Unsupported text range units: " + iNextInt);
                    enumC3199u = EnumC3199u.INDEX;
                }
            }
        }
        abstractC6100c.mo25871q();
        if (c3104d == null && c3104dM25466h != null) {
            c3104d = new C3104d(Collections.singletonList(new C6643a(0)));
        }
        return new C3112l(c3104d, c3104dM25466h, c3104dM25466h2, enumC3199u);
    }

    /* JADX INFO: renamed from: c */
    private static C3113m m25450c(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        C3101a c3101aM25461c = null;
        C3101a c3101aM25461c2 = null;
        C3102b c3102bM25463e = null;
        C3102b c3102bM25463e2 = null;
        C3104d c3104dM25466h = null;
        while (abstractC6100c.hasNext()) {
            int iMo25869o = abstractC6100c.mo25869o(f22782c);
            if (iMo25869o == 0) {
                c3101aM25461c = AbstractC5983d.m25461c(abstractC6100c, c2277k);
            } else if (iMo25869o == 1) {
                c3101aM25461c2 = AbstractC5983d.m25461c(abstractC6100c, c2277k);
            } else if (iMo25869o == 2) {
                c3102bM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
            } else if (iMo25869o == 3) {
                c3102bM25463e2 = AbstractC5983d.m25463e(abstractC6100c, c2277k);
            } else if (iMo25869o != 4) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                c3104dM25466h = AbstractC5983d.m25466h(abstractC6100c, c2277k);
            }
        }
        abstractC6100c.mo25871q();
        return new C3113m(c3101aM25461c, c3101aM25461c2, c3102bM25463e, c3102bM25463e2, c3104dM25466h);
    }
}
