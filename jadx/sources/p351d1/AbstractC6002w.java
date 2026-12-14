package p351d1;

import android.graphics.Rect;
import androidx.collection.C3495i;
import androidx.collection.C3504r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p217S0.C2253O;
import p217S0.C2277k;
import p289Y0.C2902c;
import p289Y0.C2903d;
import p289Y0.C2907h;
import p328b1.C3974e;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6418p;

/* JADX INFO: renamed from: d1.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6002w {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22826a = AbstractC6100c.a.m25877a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    static AbstractC6100c.a f22827b = AbstractC6100c.a.m25877a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c */
    private static final AbstractC6100c.a f22828c = AbstractC6100c.a.m25877a("list");

    /* JADX INFO: renamed from: d */
    private static final AbstractC6100c.a f22829d = AbstractC6100c.a.m25877a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C2277k m25513a(AbstractC6100c abstractC6100c) {
        abstractC6100c = abstractC6100c;
        float fM27375e = AbstractC6418p.m27375e();
        C3495i c3495i = new C3495i();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C3504r c3504r = new C3504r();
        C2277k c2277k = new C2277k();
        abstractC6100c.mo25873u();
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iNextDouble = 0;
        int iNextDouble2 = 0;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22826a)) {
                case 0:
                    iNextDouble2 = (int) abstractC6100c.nextDouble();
                    fM27375e = fM27375e;
                    break;
                case 1:
                    iNextDouble = (int) abstractC6100c.nextDouble();
                    fM27375e = fM27375e;
                    break;
                case 2:
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    fM27375e = fM27375e;
                    break;
                case 3:
                    fNextDouble2 = ((float) abstractC6100c.nextDouble()) - 0.01f;
                    fM27375e = fM27375e;
                    break;
                case 4:
                    fNextDouble3 = (float) abstractC6100c.nextDouble();
                    fM27375e = fM27375e;
                    break;
                case 5:
                    String[] strArrSplit = abstractC6100c.mo25864I().split("\\.");
                    if (!AbstractC6418p.m27380j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c2277k.m8890a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    m25517e(abstractC6100c, c2277k, arrayList, c3495i);
                    break;
                case 7:
                    m25514b(abstractC6100c, c2277k, map, map2);
                    break;
                case 8:
                    m25516d(abstractC6100c, map3);
                    break;
                case 9:
                    m25515c(abstractC6100c, c2277k, c3504r);
                    break;
                case 10:
                    m25518f(abstractC6100c, arrayList2);
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        float f10 = fM27375e;
        c2277k.m8908s(new Rect(0, 0, (int) (iNextDouble2 * f10), (int) (iNextDouble * f10)), fNextDouble, fNextDouble2, fNextDouble3, arrayList, c3495i, map, map2, AbstractC6418p.m27375e(), c3504r, map3, arrayList2, iNextDouble2, iNextDouble);
        return c2277k;
    }

    /* JADX INFO: renamed from: b */
    private static void m25514b(AbstractC6100c abstractC6100c, C2277k c2277k, Map map, Map map2) {
        abstractC6100c.mo25875z();
        while (abstractC6100c.hasNext()) {
            ArrayList arrayList = new ArrayList();
            C3495i c3495i = new C3495i();
            abstractC6100c.mo25873u();
            int iNextInt = 0;
            int iNextInt2 = 0;
            String strMo25864I = null;
            String strMo25864I2 = null;
            String strMo25864I3 = null;
            while (abstractC6100c.hasNext()) {
                int iMo25869o = abstractC6100c.mo25869o(f22827b);
                if (iMo25869o == 0) {
                    strMo25864I = abstractC6100c.mo25864I();
                } else if (iMo25869o == 1) {
                    abstractC6100c.mo25875z();
                    while (abstractC6100c.hasNext()) {
                        C3974e c3974eM25512b = AbstractC6001v.m25512b(abstractC6100c, c2277k);
                        c3495i.m14157h(c3974eM25512b.m18130e(), c3974eM25512b);
                        arrayList.add(c3974eM25512b);
                    }
                    abstractC6100c.mo25874w();
                } else if (iMo25869o == 2) {
                    iNextInt = abstractC6100c.nextInt();
                } else if (iMo25869o == 3) {
                    iNextInt2 = abstractC6100c.nextInt();
                } else if (iMo25869o == 4) {
                    strMo25864I2 = abstractC6100c.mo25864I();
                } else if (iMo25869o != 5) {
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                } else {
                    strMo25864I3 = abstractC6100c.mo25864I();
                }
            }
            abstractC6100c.mo25871q();
            if (strMo25864I2 != null) {
                C2253O c2253o = new C2253O(iNextInt, iNextInt2, strMo25864I, strMo25864I2, strMo25864I3);
                map2.put(c2253o.m8809e(), c2253o);
            } else {
                map.put(strMo25864I, arrayList);
            }
        }
        abstractC6100c.mo25874w();
    }

    /* JADX INFO: renamed from: c */
    private static void m25515c(AbstractC6100c abstractC6100c, C2277k c2277k, C3504r c3504r) {
        abstractC6100c.mo25875z();
        while (abstractC6100c.hasNext()) {
            C2903d c2903dM25484a = AbstractC5992m.m25484a(abstractC6100c, c2277k);
            c3504r.m14209k(c2903dM25484a.hashCode(), c2903dM25484a);
        }
        abstractC6100c.mo25874w();
    }

    /* JADX INFO: renamed from: d */
    private static void m25516d(AbstractC6100c abstractC6100c, Map map) {
        abstractC6100c.mo25873u();
        while (abstractC6100c.hasNext()) {
            if (abstractC6100c.mo25869o(f22828c) != 0) {
                abstractC6100c.mo25870p();
                abstractC6100c.mo25865O();
            } else {
                abstractC6100c.mo25875z();
                while (abstractC6100c.hasNext()) {
                    C2902c c2902cM25485a = AbstractC5993n.m25485a(abstractC6100c);
                    map.put(c2902cM25485a.m11354b(), c2902cM25485a);
                }
                abstractC6100c.mo25874w();
            }
        }
        abstractC6100c.mo25871q();
    }

    /* JADX INFO: renamed from: e */
    private static void m25517e(AbstractC6100c abstractC6100c, C2277k c2277k, List list, C3495i c3495i) {
        abstractC6100c.mo25875z();
        int i10 = 0;
        while (abstractC6100c.hasNext()) {
            C3974e c3974eM25512b = AbstractC6001v.m25512b(abstractC6100c, c2277k);
            if (c3974eM25512b.m18132g() == C3974e.a.IMAGE) {
                i10++;
            }
            list.add(c3974eM25512b);
            c3495i.m14157h(c3974eM25512b.m18130e(), c3974eM25512b);
            if (i10 > 4) {
                AbstractC6407e.m27306c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        abstractC6100c.mo25874w();
    }

    /* JADX INFO: renamed from: f */
    private static void m25518f(AbstractC6100c abstractC6100c, List list) {
        abstractC6100c.mo25875z();
        while (abstractC6100c.hasNext()) {
            abstractC6100c.mo25873u();
            float fNextDouble = 0.0f;
            String strMo25864I = null;
            float fNextDouble2 = 0.0f;
            while (abstractC6100c.hasNext()) {
                int iMo25869o = abstractC6100c.mo25869o(f22829d);
                if (iMo25869o == 0) {
                    strMo25864I = abstractC6100c.mo25864I();
                } else if (iMo25869o == 1) {
                    fNextDouble = (float) abstractC6100c.nextDouble();
                } else if (iMo25869o != 2) {
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                } else {
                    fNextDouble2 = (float) abstractC6100c.nextDouble();
                }
            }
            abstractC6100c.mo25871q();
            list.add(new C2907h(strMo25864I, fNextDouble, fNextDouble2));
        }
        abstractC6100c.mo25874w();
    }
}
