package p351d1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.C3504r;
import java.lang.ref.WeakReference;
import p180P.AbstractC1893a;
import p217S0.AbstractC2271e;
import p217S0.C2277k;
import p364e1.AbstractC6100c;
import p378f1.AbstractC6412j;
import p378f1.AbstractC6418p;
import p391g1.C6643a;

/* JADX INFO: renamed from: d1.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5999t {

    /* JADX INFO: renamed from: b */
    private static C3504r f22818b;

    /* JADX INFO: renamed from: a */
    private static final Interpolator f22817a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    static AbstractC6100c.a f22819c = AbstractC6100c.a.m25877a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d */
    static AbstractC6100c.a f22820d = AbstractC6100c.a.m25877a("x", "y");

    /* JADX INFO: renamed from: a */
    private static WeakReference m25501a(int i10) {
        WeakReference weakReference;
        synchronized (AbstractC5999t.class) {
            weakReference = (WeakReference) m25507g().m14205e(i10);
        }
        return weakReference;
    }

    /* JADX INFO: renamed from: b */
    private static Interpolator m25502b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM7357a;
        pointF.x = AbstractC6412j.m27337b(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC6412j.m27337b(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC6412j.m27337b(pointF2.x, -1.0f, 1.0f);
        float fM27337b = AbstractC6412j.m27337b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM27337b;
        int iM27379i = AbstractC6418p.m27379i(pointF.x, pointF.y, pointF2.x, fM27337b);
        WeakReference weakReferenceM25501a = AbstractC2271e.m8851e() ? null : m25501a(iM27379i);
        Interpolator interpolator = weakReferenceM25501a != null ? (Interpolator) weakReferenceM25501a.get() : null;
        if (weakReferenceM25501a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorM7357a = AbstractC1893a.m7357a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorM7357a = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? AbstractC1893a.m7357a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!AbstractC2271e.m8851e()) {
            try {
                m25508h(iM27379i, new WeakReference(interpolatorM7357a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorM7357a;
    }

    /* JADX INFO: renamed from: c */
    static C6643a m25503c(AbstractC6100c abstractC6100c, C2277k c2277k, float f10, InterfaceC5979N interfaceC5979N, boolean z10, boolean z11) {
        if (z10 && z11) {
            return m25505e(c2277k, abstractC6100c, f10, interfaceC5979N);
        }
        return z10 ? m25504d(c2277k, abstractC6100c, f10, interfaceC5979N) : m25506f(abstractC6100c, f10, interfaceC5979N);
    }

    /* JADX INFO: renamed from: d */
    private static C6643a m25504d(C2277k c2277k, AbstractC6100c abstractC6100c, float f10, InterfaceC5979N interfaceC5979N) {
        Interpolator interpolatorM25502b;
        Object obj;
        abstractC6100c.mo25873u();
        PointF pointFM25498e = null;
        Object objMo25432a = null;
        Object objMo25432a2 = null;
        PointF pointFM25498e2 = null;
        PointF pointFM25498e3 = null;
        float fNextDouble = 0.0f;
        boolean z10 = false;
        PointF pointFM25498e4 = null;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22819c)) {
                case 0:
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    break;
                case 1:
                    objMo25432a2 = interfaceC5979N.mo25432a(abstractC6100c, f10);
                    break;
                case 2:
                    objMo25432a = interfaceC5979N.mo25432a(abstractC6100c, f10);
                    break;
                case 3:
                    pointFM25498e = AbstractC5998s.m25498e(abstractC6100c, 1.0f);
                    break;
                case 4:
                    pointFM25498e4 = AbstractC5998s.m25498e(abstractC6100c, 1.0f);
                    break;
                case 5:
                    z10 = abstractC6100c.nextInt() == 1;
                    break;
                case 6:
                    pointFM25498e2 = AbstractC5998s.m25498e(abstractC6100c, f10);
                    break;
                case 7:
                    pointFM25498e3 = AbstractC5998s.m25498e(abstractC6100c, f10);
                    break;
                default:
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        abstractC6100c.mo25871q();
        if (z10) {
            interpolatorM25502b = f22817a;
            obj = objMo25432a2;
        } else {
            interpolatorM25502b = (pointFM25498e == null || pointFM25498e4 == null) ? f22817a : m25502b(pointFM25498e, pointFM25498e4);
            obj = objMo25432a;
        }
        C6643a c6643a = new C6643a(c2277k, objMo25432a2, obj, interpolatorM25502b, fNextDouble, null);
        c6643a.f25919o = pointFM25498e2;
        c6643a.f25920p = pointFM25498e3;
        return c6643a;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    /* JADX INFO: renamed from: e */
    private static C6643a m25505e(C2277k c2277k, AbstractC6100c abstractC6100c, float f10, InterfaceC5979N interfaceC5979N) {
        Interpolator interpolatorM25502b;
        Interpolator interpolatorM25502b2;
        Interpolator interpolatorM25502b3;
        Object obj;
        Interpolator interpolator;
        PointF pointF;
        C6643a c6643a;
        PointF pointF2;
        boolean z10;
        float f11;
        abstractC6100c.mo25873u();
        boolean z11 = false;
        PointF pointFM25498e = null;
        PointF pointFM25498e2 = null;
        PointF pointF3 = null;
        Object objMo25432a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFM25498e3 = null;
        PointF pointFM25498e4 = null;
        float fNextDouble = 0.0f;
        Object objMo25432a2 = null;
        while (abstractC6100c.hasNext()) {
            switch (abstractC6100c.mo25869o(f22819c)) {
                case 0:
                    fNextDouble = (float) abstractC6100c.nextDouble();
                    break;
                case 1:
                    objMo25432a = interfaceC5979N.mo25432a(abstractC6100c, f10);
                    break;
                case 2:
                    objMo25432a2 = interfaceC5979N.mo25432a(abstractC6100c, f10);
                    break;
                case 3:
                    boolean z12 = z11;
                    if (abstractC6100c.mo25867i() == AbstractC6100c.b.BEGIN_OBJECT) {
                        abstractC6100c.mo25873u();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (abstractC6100c.hasNext()) {
                            int iMo25869o = abstractC6100c.mo25869o(f22820d);
                            if (iMo25869o == 0) {
                                pointF2 = pointF5;
                                AbstractC6100c.b bVarMo25867i = abstractC6100c.mo25867i();
                                AbstractC6100c.b bVar = AbstractC6100c.b.NUMBER;
                                if (bVarMo25867i == bVar) {
                                    fNextDouble4 = (float) abstractC6100c.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    abstractC6100c.mo25875z();
                                    fNextDouble2 = (float) abstractC6100c.nextDouble();
                                    fNextDouble4 = abstractC6100c.mo25867i() == bVar ? (float) abstractC6100c.nextDouble() : fNextDouble2;
                                    abstractC6100c.mo25874w();
                                }
                            } else if (iMo25869o != 1) {
                                abstractC6100c.mo25865O();
                            } else {
                                AbstractC6100c.b bVarMo25867i2 = abstractC6100c.mo25867i();
                                AbstractC6100c.b bVar2 = AbstractC6100c.b.NUMBER;
                                if (bVarMo25867i2 == bVar2) {
                                    pointF2 = pointF5;
                                    fNextDouble5 = (float) abstractC6100c.nextDouble();
                                    fNextDouble3 = fNextDouble5;
                                } else {
                                    pointF2 = pointF5;
                                    abstractC6100c.mo25875z();
                                    fNextDouble3 = (float) abstractC6100c.nextDouble();
                                    fNextDouble5 = abstractC6100c.mo25867i() == bVar2 ? (float) abstractC6100c.nextDouble() : fNextDouble3;
                                    abstractC6100c.mo25874w();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fNextDouble2, fNextDouble3);
                        pointF4 = new PointF(fNextDouble4, fNextDouble5);
                        abstractC6100c.mo25871q();
                    } else {
                        pointFM25498e = AbstractC5998s.m25498e(abstractC6100c, f10);
                    }
                    z11 = z12;
                    break;
                case 4:
                    if (abstractC6100c.mo25867i() != AbstractC6100c.b.BEGIN_OBJECT) {
                        pointFM25498e2 = AbstractC5998s.m25498e(abstractC6100c, f10);
                    } else {
                        abstractC6100c.mo25873u();
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        float fNextDouble6 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        while (abstractC6100c.hasNext()) {
                            int iMo25869o2 = abstractC6100c.mo25869o(f22820d);
                            if (iMo25869o2 != 0) {
                                z10 = z11;
                                if (iMo25869o2 != 1) {
                                    abstractC6100c.mo25865O();
                                } else {
                                    AbstractC6100c.b bVarMo25867i3 = abstractC6100c.mo25867i();
                                    AbstractC6100c.b bVar3 = AbstractC6100c.b.NUMBER;
                                    if (bVarMo25867i3 == bVar3) {
                                        fNextDouble7 = (float) abstractC6100c.nextDouble();
                                        f13 = fNextDouble7;
                                    } else {
                                        abstractC6100c.mo25875z();
                                        PointF pointF7 = pointFM25498e3;
                                        float fNextDouble8 = (float) abstractC6100c.nextDouble();
                                        fNextDouble7 = abstractC6100c.mo25867i() == bVar3 ? (float) abstractC6100c.nextDouble() : fNextDouble8;
                                        abstractC6100c.mo25874w();
                                        pointFM25498e3 = pointF7;
                                        f13 = fNextDouble8;
                                    }
                                }
                            } else {
                                z10 = z11;
                                PointF pointF8 = pointFM25498e3;
                                AbstractC6100c.b bVarMo25867i4 = abstractC6100c.mo25867i();
                                AbstractC6100c.b bVar4 = AbstractC6100c.b.NUMBER;
                                if (bVarMo25867i4 == bVar4) {
                                    pointFM25498e3 = pointF8;
                                    fNextDouble6 = (float) abstractC6100c.nextDouble();
                                    f12 = fNextDouble6;
                                } else {
                                    pointFM25498e3 = pointF8;
                                    abstractC6100c.mo25875z();
                                    float fNextDouble9 = (float) abstractC6100c.nextDouble();
                                    if (abstractC6100c.mo25867i() == bVar4) {
                                        f11 = fNextDouble9;
                                        fNextDouble6 = (float) abstractC6100c.nextDouble();
                                    } else {
                                        f11 = fNextDouble9;
                                        fNextDouble6 = f11;
                                    }
                                    abstractC6100c.mo25874w();
                                    f12 = f11;
                                }
                            }
                            z11 = z10;
                        }
                        PointF pointF9 = new PointF(f12, f13);
                        PointF pointF10 = new PointF(fNextDouble6, fNextDouble7);
                        abstractC6100c.mo25871q();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z11 = abstractC6100c.nextInt() == 1;
                    break;
                case 6:
                    pointFM25498e3 = AbstractC5998s.m25498e(abstractC6100c, f10);
                    break;
                case 7:
                    pointFM25498e4 = AbstractC5998s.m25498e(abstractC6100c, f10);
                    break;
                default:
                    abstractC6100c.mo25865O();
                    break;
            }
        }
        boolean z13 = z11;
        PointF pointF11 = pointF5;
        abstractC6100c.mo25871q();
        if (z13) {
            interpolator = f22817a;
            obj = objMo25432a;
        } else {
            if (pointFM25498e == null || pointFM25498e2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorM25502b = f22817a;
                } else {
                    interpolatorM25502b2 = m25502b(pointF3, pointF11);
                    interpolatorM25502b3 = m25502b(pointF4, pointF6);
                    obj = objMo25432a2;
                    interpolator = null;
                }
                if (interpolatorM25502b2 != null || interpolatorM25502b3 == null) {
                    pointF = pointFM25498e4;
                    c6643a = new C6643a(c2277k, objMo25432a, obj, interpolator, fNextDouble, null);
                } else {
                    pointF = pointFM25498e4;
                    c6643a = new C6643a(c2277k, objMo25432a, obj, interpolatorM25502b2, interpolatorM25502b3, fNextDouble, null);
                }
                c6643a.f25919o = pointFM25498e3;
                c6643a.f25920p = pointF;
                return c6643a;
            }
            interpolatorM25502b = m25502b(pointFM25498e, pointFM25498e2);
            interpolator = interpolatorM25502b;
            obj = objMo25432a2;
        }
        interpolatorM25502b2 = null;
        interpolatorM25502b3 = null;
        if (interpolatorM25502b2 != null) {
            pointF = pointFM25498e4;
            c6643a = new C6643a(c2277k, objMo25432a, obj, interpolator, fNextDouble, null);
        } else {
            pointF = pointFM25498e4;
            c6643a = new C6643a(c2277k, objMo25432a, obj, interpolator, fNextDouble, null);
        }
        c6643a.f25919o = pointFM25498e3;
        c6643a.f25920p = pointF;
        return c6643a;
    }

    /* JADX INFO: renamed from: f */
    private static C6643a m25506f(AbstractC6100c abstractC6100c, float f10, InterfaceC5979N interfaceC5979N) {
        return new C6643a(interfaceC5979N.mo25432a(abstractC6100c, f10));
    }

    /* JADX INFO: renamed from: g */
    private static C3504r m25507g() {
        if (f22818b == null) {
            f22818b = new C3504r();
        }
        return f22818b;
    }

    /* JADX INFO: renamed from: h */
    private static void m25508h(int i10, WeakReference weakReference) {
        synchronized (AbstractC5999t.class) {
            f22818b.m14209k(i10, weakReference);
        }
    }
}
