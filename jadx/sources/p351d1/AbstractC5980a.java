package p351d1;

import java.util.ArrayList;
import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.C3105e;
import p301Z0.C3109i;
import p301Z0.InterfaceC3115o;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6418p;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5980a {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22779a = AbstractC6100c.a.m25877a("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static C3105e m25446a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        ArrayList arrayList = new ArrayList();
        if (abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_ARRAY) {
            abstractC6100c.mo25875z();
            while (abstractC6100c.hasNext()) {
                arrayList.add(AbstractC6005z.m25521a(abstractC6100c, c2277k));
            }
            abstractC6100c.mo25874w();
            AbstractC6000u.m25510b(arrayList);
        } else {
            arrayList.add(new C6643a(AbstractC5998s.m25498e(abstractC6100c, AbstractC6418p.m27375e())));
        }
        return new C3105e(arrayList);
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3115o m25447b(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        C3105e c3105eM25446a = null;
        C3102b c3102bM25463e = null;
        boolean z10 = false;
        C3102b c3102bM25463e2 = null;
        while (abstractC6100c.mo25867i() != AbstractC6100c.b.END_OBJECT) {
            int iMo25869o = abstractC6100c.mo25869o(f22779a);
            if (iMo25869o == 0) {
                c3105eM25446a = m25446a(abstractC6100c, c2277k);
            } else if (iMo25869o != 1) {
                if (iMo25869o != 2) {
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                } else if (abstractC6100c.mo25867i() == AbstractC6100c.b.STRING) {
                    abstractC6100c.mo25865O();
                    z10 = true;
                } else {
                    c3102bM25463e = AbstractC5983d.m25463e(abstractC6100c, c2277k);
                }
            } else if (abstractC6100c.mo25867i() == AbstractC6100c.b.STRING) {
                abstractC6100c.mo25865O();
                z10 = true;
            } else {
                c3102bM25463e2 = AbstractC5983d.m25463e(abstractC6100c, c2277k);
            }
        }
        abstractC6100c.mo25871q();
        if (z10) {
            c2277k.m8890a("Lottie doesn't support expressions.");
        }
        return c3105eM25446a != null ? c3105eM25446a : new C3109i(c3102bM25463e2, c3102bM25463e);
    }
}
