package p351d1;

import android.graphics.Color;
import android.graphics.Rect;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p217S0.C2277k;
import p301Z0.C3102b;
import p301Z0.C3110j;
import p301Z0.C3111k;
import p301Z0.C3114n;
import p314a1.C3179a;
import p314a1.EnumC3186h;
import p314a1.InterfaceC3181c;
import p328b1.C3974e;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6418p;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6001v {

    /* JADX INFO: renamed from: a */
    private static final AbstractC6100c.a f22822a = AbstractC6100c.a.m25877a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b */
    private static final AbstractC6100c.a f22823b = AbstractC6100c.a.m25877a("d", "a");

    /* JADX INFO: renamed from: c */
    private static final AbstractC6100c.a f22824c = AbstractC6100c.a.m25877a("ty", "nm");

    /* JADX INFO: renamed from: d1.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22825a;

        static {
            int[] iArr = new int[C3974e.b.values().length];
            f22825a = iArr;
            try {
                iArr[C3974e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22825a[C3974e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3974e m25511a(C2277k c2277k) {
        Rect rectM8891b = c2277k.m8891b();
        List list = Collections.EMPTY_LIST;
        return new C3974e(list, c2277k, "__container", -1L, C3974e.a.PRE_COMP, -1L, null, list, new C3114n(), 0, 0, 0, 0.0f, 0.0f, rectM8891b.width(), rectM8891b.height(), null, null, list, C3974e.b.NONE, null, false, null, null, EnumC3186h.NORMAL);
    }

    /* JADX INFO: renamed from: b */
    public static C3974e m25512b(AbstractC6100c abstractC6100c, C2277k c2277k) {
        float f10;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        C3974e.b bVar = C3974e.b.NONE;
        EnumC3186h enumC3186h = EnumC3186h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        abstractC6100c.mo25873u();
        boolean z10 = false;
        C3974e.b bVar2 = bVar;
        EnumC3186h enumC3186h2 = enumC3186h;
        float fNextDouble = 0.0f;
        float fM8895f = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        String strMo25864I = null;
        C3110j c3110jM25462d = null;
        C3111k c3111kM25448a = null;
        C3102b c3102bM25464f = null;
        C3179a c3179aM25471b = null;
        C5989j c5989jM25482b = null;
        long jNextInt = 0;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zMo25866g = false;
        long jNextInt2 = -1;
        float fNextDouble5 = 1.0f;
        String strMo25864I2 = "UNSET";
        String strMo25864I3 = null;
        C3114n c3114n = null;
        C3974e.a aVar = null;
        boolean z11 = false;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22822a)) {
                case 0:
                    strMo25864I2 = abstractC6100c.mo25864I();
                    z10 = false;
                    break;
                case 1:
                    jNextInt = abstractC6100c.nextInt();
                    z10 = false;
                    break;
                case 2:
                    strMo25864I = abstractC6100c.mo25864I();
                    z10 = false;
                    break;
                case 3:
                    f10 = fNextDouble5;
                    int iNextInt3 = abstractC6100c.nextInt();
                    aVar = C3974e.a.UNKNOWN;
                    if (iNextInt3 < aVar.ordinal()) {
                        aVar = C3974e.a.values()[iNextInt3];
                    }
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 4:
                    jNextInt2 = abstractC6100c.nextInt();
                    z10 = false;
                    break;
                case 5:
                    iNextInt = (int) (abstractC6100c.nextInt() * AbstractC6418p.m27375e());
                    z10 = false;
                    break;
                case 6:
                    iNextInt2 = (int) (abstractC6100c.nextInt() * AbstractC6418p.m27375e());
                    z10 = false;
                    break;
                case 7:
                    color = Color.parseColor(abstractC6100c.mo25864I());
                    z10 = false;
                    break;
                case 8:
                    c3114n = AbstractC5982c.m25458h(abstractC6100c, c2277k);
                    z10 = false;
                    break;
                case 9:
                    f10 = fNextDouble5;
                    int iNextInt4 = abstractC6100c.nextInt();
                    if (iNextInt4 >= C3974e.b.values().length) {
                        c2277k.m8890a("Unsupported matte type: " + iNextInt4);
                    } else {
                        bVar2 = C3974e.b.values()[iNextInt4];
                        int i10 = a.f22825a[bVar2.ordinal()];
                        if (i10 == 1) {
                            c2277k.m8890a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            c2277k.m8890a("Unsupported matte type: Luma Inverted");
                        }
                        c2277k.m8907r(1);
                    }
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 10:
                    f10 = fNextDouble5;
                    abstractC6100c.mo25875z();
                    while (abstractC6100c.hasNext()) {
                        arrayList.add(AbstractC6003x.m25519a(abstractC6100c, c2277k));
                    }
                    c2277k.m8907r(arrayList.size());
                    abstractC6100c.mo25874w();
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 11:
                    f10 = fNextDouble5;
                    abstractC6100c.mo25875z();
                    while (abstractC6100c.hasNext()) {
                        InterfaceC3181c interfaceC3181cM25474a = AbstractC5987h.m25474a(abstractC6100c, c2277k);
                        if (interfaceC3181cM25474a != null) {
                            arrayList2.add(interfaceC3181cM25474a);
                        }
                    }
                    abstractC6100c.mo25874w();
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 12:
                    f10 = fNextDouble5;
                    abstractC6100c.mo25873u();
                    while (abstractC6100c.hasNext()) {
                        int iMo25869o = abstractC6100c.mo25869o(f22823b);
                        if (iMo25869o == 0) {
                            c3110jM25462d = AbstractC5983d.m25462d(abstractC6100c, c2277k);
                        } else if (iMo25869o != 1) {
                            abstractC6100c.mo25870p();
                            abstractC6100c.mo25865O();
                        } else {
                            abstractC6100c.mo25875z();
                            if (abstractC6100c.hasNext()) {
                                c3111kM25448a = AbstractC5981b.m25448a(abstractC6100c, c2277k);
                            }
                            while (abstractC6100c.hasNext()) {
                                abstractC6100c.mo25865O();
                            }
                            abstractC6100c.mo25874w();
                        }
                    }
                    abstractC6100c.mo25871q();
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 13:
                    f10 = fNextDouble5;
                    abstractC6100c.mo25875z();
                    ArrayList arrayList3 = new ArrayList();
                    while (abstractC6100c.hasNext()) {
                        abstractC6100c.mo25873u();
                        while (abstractC6100c.hasNext()) {
                            int iMo25869o2 = abstractC6100c.mo25869o(f22824c);
                            if (iMo25869o2 == 0) {
                                int iNextInt5 = abstractC6100c.nextInt();
                                if (iNextInt5 == 29) {
                                    c3179aM25471b = AbstractC5984e.m25471b(abstractC6100c, c2277k);
                                } else if (iNextInt5 == 25) {
                                    c5989jM25482b = new C5990k().m25482b(abstractC6100c, c2277k);
                                }
                            } else if (iMo25869o2 != 1) {
                                abstractC6100c.mo25870p();
                                abstractC6100c.mo25865O();
                            } else {
                                arrayList3.add(abstractC6100c.mo25864I());
                            }
                        }
                        abstractC6100c.mo25871q();
                    }
                    abstractC6100c.mo25874w();
                    c2277k.m8890a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 14:
                    fNextDouble5 = (float) abstractC6100c.nextDouble();
                    z10 = false;
                    break;
                case 15:
                    fNextDouble4 = (float) abstractC6100c.nextDouble();
                    z10 = false;
                    break;
                case 16:
                    f10 = fNextDouble5;
                    fNextDouble2 = (float) (abstractC6100c.nextDouble() * ((double) AbstractC6418p.m27375e()));
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case 17:
                    f10 = fNextDouble5;
                    fNextDouble3 = (float) (abstractC6100c.nextDouble() * ((double) AbstractC6418p.m27375e()));
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    break;
                case 19:
                    fM8895f = (float) abstractC6100c.nextDouble();
                    break;
                case 20:
                    c3102bM25464f = AbstractC5983d.m25464f(abstractC6100c, c2277k, z10);
                    break;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    strMo25864I3 = abstractC6100c.mo25864I();
                    break;
                case 22:
                    zMo25866g = abstractC6100c.mo25866g();
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    z11 = abstractC6100c.nextInt() != 1 ? z10 : true;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    int iNextInt6 = abstractC6100c.nextInt();
                    if (iNextInt6 < EnumC3186h.values().length) {
                        enumC3186h2 = EnumC3186h.values()[iNextInt6];
                    } else {
                        c2277k.m8890a("Unsupported Blend Mode: " + iNextInt6);
                        enumC3186h2 = EnumC3186h.NORMAL;
                    }
                    break;
                default:
                    abstractC6100c.mo25870p();
                    abstractC6100c.mo25865O();
                    f10 = fNextDouble5;
                    fNextDouble5 = f10;
                    z10 = false;
                    break;
            }
        }
        float f11 = fNextDouble5;
        abstractC6100c.mo25871q();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            arrayList4.add(new C6643a(c2277k, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble)));
        }
        if (fM8895f <= 0.0f) {
            fM8895f = c2277k.m8895f();
        }
        arrayList4.add(new C6643a(c2277k, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fM8895f)));
        arrayList4.add(new C6643a(c2277k, fValueOf, fValueOf, null, fM8895f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo25864I2.endsWith(".ai") || "ai".equals(strMo25864I3)) {
            c2277k.m8890a("Convert your Illustrator layers to shape layers.");
        }
        if (z11 != 0) {
            if (c3114n == null) {
                c3114n = new C3114n();
            }
            c3114n.m12146p(z11);
        }
        return new C3974e(arrayList2, c2277k, strMo25864I2, jNextInt, aVar, jNextInt2, strMo25864I, arrayList, c3114n, iNextInt, iNextInt2, color, f11, fNextDouble4, fNextDouble2, fNextDouble3, c3110jM25462d, c3111kM25448a, arrayList4, bVar2, c3102bM25464f, zMo25866g, c3179aM25471b, c5989jM25482b, enumC3186h2);
    }
}
