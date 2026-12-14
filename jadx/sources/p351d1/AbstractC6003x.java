package p351d1;

import p217S0.C2277k;
import p301Z0.C3104d;
import p301Z0.C3108h;
import p314a1.C3187i;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: d1.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6003x {
    /* JADX INFO: renamed from: a */
    static C3187i m25519a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        abstractC6100c.mo25873u();
        C3187i.a aVar = null;
        C3108h c3108hM25469k = null;
        C3104d c3104dM25466h = null;
        boolean zMo25866g = false;
        while (abstractC6100c.hasNext()) {
            String strMo25876z0 = abstractC6100c.mo25876z0();
            strMo25876z0.getClass();
            switch (strMo25876z0) {
                case "o":
                    c3104dM25466h = AbstractC5983d.m25466h(abstractC6100c, c2277k);
                    break;
                case "pt":
                    c3108hM25469k = AbstractC5983d.m25469k(abstractC6100c, c2277k);
                    break;
                case "inv":
                    zMo25866g = abstractC6100c.mo25866g();
                    break;
                case "mode":
                    String strMo25864I = abstractC6100c.mo25864I();
                    strMo25864I.getClass();
                    switch (strMo25864I) {
                        case "a":
                            aVar = C3187i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            c2277k.m8890a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = C3187i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = C3187i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = C3187i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            AbstractC6407e.m27306c("Unknown mask mode " + strMo25876z0 + ". Defaulting to Add.");
                            aVar = C3187i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        abstractC6100c.mo25871q();
        return new C3187i(aVar, c3108hM25469k, c3104dM25466h, zMo25866g);
    }
}
