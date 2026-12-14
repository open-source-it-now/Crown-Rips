package p351d1;

import p217S0.C2277k;
import p314a1.InterfaceC3181c;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: d1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5987h {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22789a = AbstractC6100c.a.m25877a("ty", "d");

    /* JADX INFO: renamed from: a */
    static InterfaceC3181c m25474a(AbstractC6100c abstractC6100c, C2277k c2277k) {
        InterfaceC3181c interfaceC3181cM25472a;
        String strMo25864I;
        abstractC6100c.mo25873u();
        byte b10 = 2;
        int iNextInt = 2;
        while (true) {
            interfaceC3181cM25472a = null;
            if (!abstractC6100c.hasNext()) {
                strMo25864I = null;
                break;
            }
            int iMo25869o = abstractC6100c.mo25869o(f22789a);
            if (iMo25869o == 0) {
                strMo25864I = abstractC6100c.mo25864I();
                break;
            }
            if (iMo25869o != 1) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                iNextInt = abstractC6100c.nextInt();
            }
        }
        if (strMo25864I == null) {
            return null;
        }
        switch (strMo25864I.hashCode()) {
            case 3239:
                b10 = !strMo25864I.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b10 = !strMo25864I.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strMo25864I.equals("gf")) {
                    b10 = -1;
                }
                break;
            case 3307:
                b10 = !strMo25864I.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strMo25864I.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strMo25864I.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strMo25864I.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b10 = !strMo25864I.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b10 = !strMo25864I.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b10 = !strMo25864I.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b10 = !strMo25864I.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b10 = !strMo25864I.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b10 = !strMo25864I.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b10 = !strMo25864I.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                interfaceC3181cM25472a = AbstractC5985f.m25472a(abstractC6100c, c2277k, iNextInt);
                break;
            case 1:
                interfaceC3181cM25472a = AbstractC5974I.m25441a(abstractC6100c, c2277k);
                break;
            case 2:
                interfaceC3181cM25472a = AbstractC5995p.m25491a(abstractC6100c, c2277k);
                break;
            case 3:
                interfaceC3181cM25472a = AbstractC5975J.m25442a(abstractC6100c, c2277k);
                break;
            case 4:
                interfaceC3181cM25472a = AbstractC5996q.m25492a(abstractC6100c, c2277k);
                break;
            case 5:
                interfaceC3181cM25472a = AbstractC6004y.m25520a(abstractC6100c);
                c2277k.m8890a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC3181cM25472a = AbstractC5969D.m25436a(abstractC6100c, c2277k);
                break;
            case 7:
                interfaceC3181cM25472a = AbstractC5971F.m25438a(abstractC6100c, c2277k);
                break;
            case 8:
                interfaceC3181cM25472a = AbstractC5970E.m25437a(abstractC6100c, c2277k);
                break;
            case 9:
                interfaceC3181cM25472a = AbstractC5976K.m25443a(abstractC6100c, c2277k);
                break;
            case 10:
                interfaceC3181cM25472a = AbstractC5968C.m25435a(abstractC6100c, c2277k, iNextInt);
                break;
            case 11:
                interfaceC3181cM25472a = AbstractC5977L.m25444a(abstractC6100c, c2277k);
                break;
            case 12:
                interfaceC3181cM25472a = AbstractC5978M.m25445a(abstractC6100c, c2277k);
                break;
            case 13:
                interfaceC3181cM25472a = AbstractC5982c.m25458h(abstractC6100c, c2277k);
                break;
            default:
                AbstractC6407e.m27306c("Unknown shape type " + strMo25864I);
                break;
        }
        while (abstractC6100c.hasNext()) {
            abstractC6100c.mo25865O();
        }
        abstractC6100c.mo25871q();
        return interfaceC3181cM25472a;
    }
}
