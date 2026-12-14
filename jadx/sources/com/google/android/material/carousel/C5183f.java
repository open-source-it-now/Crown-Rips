package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p072G.AbstractC0760a;
import p185P4.AbstractC1910a;
import p233T4.InterfaceC2364a;

/* JADX INFO: renamed from: com.google.android.material.carousel.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5183f {

    /* JADX INFO: renamed from: a */
    private final C5182e f20685a;

    /* JADX INFO: renamed from: b */
    private final List f20686b;

    /* JADX INFO: renamed from: c */
    private final List f20687c;

    /* JADX INFO: renamed from: d */
    private final float[] f20688d;

    /* JADX INFO: renamed from: e */
    private final float[] f20689e;

    /* JADX INFO: renamed from: f */
    private final float f20690f;

    /* JADX INFO: renamed from: g */
    private final float f20691g;

    /* JADX INFO: renamed from: com.google.android.material.carousel.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20692a;

        static {
            int[] iArr = new int[AbstractC5180c.a.values().length];
            f20692a = iArr;
            try {
                iArr[AbstractC5180c.a.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private C5183f(C5182e c5182e, List list, List list2) {
        this.f20685a = c5182e;
        this.f20686b = Collections.unmodifiableList(list);
        this.f20687c = Collections.unmodifiableList(list2);
        float f10 = ((C5182e) list.get(list.size() - 1)).m22760d().f20677a - c5182e.m22760d().f20677a;
        this.f20690f = f10;
        float f11 = c5182e.m22767k().f20677a - ((C5182e) list2.get(list2.size() - 1)).m22767k().f20677a;
        this.f20691g = f11;
        this.f20688d = m22788m(f10, list, true);
        this.f20689e = m22788m(f11, list2, false);
    }

    /* JADX INFO: renamed from: a */
    private C5182e m22782a(List list, float f10, float[] fArr) {
        float[] fArrM22790o = m22790o(list, f10, fArr);
        return fArrM22790o[0] >= 0.5f ? (C5182e) list.get((int) fArrM22790o[2]) : (C5182e) list.get((int) fArrM22790o[1]);
    }

    /* JADX INFO: renamed from: b */
    private static int m22783b(C5182e c5182e, float f10) {
        for (int iM22766j = c5182e.m22766j(); iM22766j < c5182e.m22764h().size(); iM22766j++) {
            if (f10 == ((C5182e.c) c5182e.m22764h().get(iM22766j)).f20679c) {
                return iM22766j;
            }
        }
        return c5182e.m22764h().size() - 1;
    }

    /* JADX INFO: renamed from: c */
    private static int m22784c(C5182e c5182e) {
        for (int i10 = 0; i10 < c5182e.m22764h().size(); i10++) {
            if (!((C5182e.c) c5182e.m22764h().get(i10)).f20681e) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private static int m22785d(C5182e c5182e, float f10) {
        for (int iM22759c = c5182e.m22759c() - 1; iM22759c >= 0; iM22759c--) {
            if (f10 == ((C5182e.c) c5182e.m22764h().get(iM22759c)).f20679c) {
                return iM22759c;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private static int m22786e(C5182e c5182e) {
        for (int size = c5182e.m22764h().size() - 1; size >= 0; size--) {
            if (!((C5182e.c) c5182e.m22764h().get(size)).f20681e) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    static C5183f m22787f(InterfaceC2364a interfaceC2364a, C5182e c5182e, float f10, float f11, float f12, AbstractC5180c.a aVar) {
        return new C5183f(c5182e, m22791p(interfaceC2364a, c5182e, f10, f11, aVar), m22789n(interfaceC2364a, c5182e, f10, f12, aVar));
    }

    /* JADX INFO: renamed from: m */
    private static float[] m22788m(float f10, List list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            C5182e c5182e = (C5182e) list.get(i11);
            C5182e c5182e2 = (C5182e) list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? c5182e2.m22760d().f20677a - c5182e.m22760d().f20677a : c5182e.m22767k().f20677a - c5182e2.m22767k().f20677a) / f10);
            i10++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: n */
    private static List m22789n(InterfaceC2364a interfaceC2364a, C5182e c5182e, float f10, float f11, AbstractC5180c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c5182e);
        int iM22786e = m22786e(c5182e);
        int iMo9235a = interfaceC2364a.mo9239f() ? interfaceC2364a.mo9235a() : interfaceC2364a.mo9236b();
        if (!m22793r(interfaceC2364a, c5182e) && iM22786e != -1) {
            int iM22766j = iM22786e - c5182e.m22766j();
            float f12 = c5182e.m22760d().f20678b - (c5182e.m22760d().f20680d / 2.0f);
            if (iM22766j <= 0 && c5182e.m22765i().f20682f > 0.0f) {
                arrayList.add(m22799x(c5182e, (f12 - c5182e.m22765i().f20682f) - f11, iMo9235a));
                return arrayList;
            }
            float f13 = 0.0f;
            int i10 = 0;
            while (i10 < iM22766j) {
                C5182e c5182e2 = (C5182e) arrayList.get(arrayList.size() - 1);
                int i11 = iM22786e - i10;
                float f14 = f13 + ((C5182e.c) c5182e.m22764h().get(i11)).f20682f;
                int i12 = i11 + 1;
                int i13 = iMo9235a;
                C5182e c5182eM22795t = m22795t(c5182e2, iM22786e, i12 < c5182e.m22764h().size() ? m22785d(c5182e2, ((C5182e.c) c5182e.m22764h().get(i12)).f20679c) + 1 : 0, f12 - f14, c5182e.m22759c() + i10 + 1, c5182e.m22766j() + i10 + 1, i13);
                if (i10 == iM22766j - 1 && f11 > 0.0f) {
                    c5182eM22795t = m22796u(c5182eM22795t, f11, i13, false, f10, aVar);
                    i13 = i13;
                }
                arrayList.add(c5182eM22795t);
                i10++;
                iMo9235a = i13;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(m22796u(c5182e, f11, iMo9235a, false, f10, aVar));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private static float[] m22790o(List list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{AbstractC1910a.m7385b(0.0f, 1.0f, f11, f12, f10), i10 - 1, i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    /* JADX INFO: renamed from: p */
    private static List m22791p(InterfaceC2364a interfaceC2364a, C5182e c5182e, float f10, float f11, AbstractC5180c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c5182e);
        int iM22784c = m22784c(c5182e);
        int iMo9235a = interfaceC2364a.mo9239f() ? interfaceC2364a.mo9235a() : interfaceC2364a.mo9236b();
        if (!m22792q(c5182e) && iM22784c != -1) {
            int iM22759c = c5182e.m22759c() - iM22784c;
            float f12 = c5182e.m22760d().f20678b - (c5182e.m22760d().f20680d / 2.0f);
            if (iM22759c <= 0 && c5182e.m22758b().f20682f > 0.0f) {
                arrayList.add(m22799x(c5182e, f12 + c5182e.m22758b().f20682f + f11, iMo9235a));
                return arrayList;
            }
            float f13 = 0.0f;
            for (int i10 = 0; i10 < iM22759c; i10++) {
                C5182e c5182e2 = (C5182e) arrayList.get(arrayList.size() - 1);
                int i11 = iM22784c + i10;
                int size = c5182e.m22764h().size() - 1;
                f13 += ((C5182e.c) c5182e.m22764h().get(i11)).f20682f;
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    size = m22783b(c5182e2, ((C5182e.c) c5182e.m22764h().get(i12)).f20679c) - 1;
                }
                int i13 = iMo9235a;
                C5182e c5182eM22795t = m22795t(c5182e2, iM22784c, size, f12 + f13, (c5182e.m22759c() - i10) - 1, (c5182e.m22766j() - i10) - 1, i13);
                iMo9235a = i13;
                if (i10 == iM22759c - 1 && f11 > 0.0f) {
                    c5182eM22795t = m22796u(c5182eM22795t, f11, iMo9235a, true, f10, aVar);
                }
                arrayList.add(c5182eM22795t);
            }
        } else if (f11 > 0.0f) {
            arrayList.add(m22796u(c5182e, f11, iMo9235a, true, f10, aVar));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m22792q(C5182e c5182e) {
        return c5182e.m22758b().f20678b - (c5182e.m22758b().f20680d / 2.0f) >= 0.0f && c5182e.m22758b() == c5182e.m22761e();
    }

    /* JADX INFO: renamed from: r */
    private static boolean m22793r(InterfaceC2364a interfaceC2364a, C5182e c5182e) {
        int iMo9236b = interfaceC2364a.mo9236b();
        if (interfaceC2364a.mo9239f()) {
            iMo9236b = interfaceC2364a.mo9235a();
        }
        return c5182e.m22765i().f20678b + (c5182e.m22765i().f20680d / 2.0f) <= ((float) iMo9236b) && c5182e.m22765i() == c5182e.m22768l();
    }

    /* JADX INFO: renamed from: s */
    private static C5182e m22794s(List list, float f10, float[] fArr) {
        float[] fArrM22790o = m22790o(list, f10, fArr);
        return C5182e.m22755o((C5182e) list.get((int) fArrM22790o[1]), (C5182e) list.get((int) fArrM22790o[2]), fArrM22790o[0]);
    }

    /* JADX INFO: renamed from: t */
    private static C5182e m22795t(C5182e c5182e, int i10, int i11, float f10, int i12, int i13, int i14) {
        ArrayList arrayList = new ArrayList(c5182e.m22764h());
        arrayList.add(i11, (C5182e.c) arrayList.remove(i10));
        C5182e.b bVar = new C5182e.b(c5182e.m22763g(), i14);
        int i15 = 0;
        while (i15 < arrayList.size()) {
            C5182e.c cVar = (C5182e.c) arrayList.get(i15);
            float f11 = cVar.f20680d;
            bVar.m22776e(f10 + (f11 / 2.0f), cVar.f20679c, f11, i15 >= i12 && i15 <= i13, cVar.f20681e, cVar.f20682f);
            f10 += cVar.f20680d;
            i15++;
        }
        return bVar.m22780i();
    }

    /* JADX INFO: renamed from: u */
    private static C5182e m22796u(C5182e c5182e, float f10, int i10, boolean z10, float f11, AbstractC5180c.a aVar) {
        return a.f20692a[aVar.ordinal()] != 1 ? m22798w(c5182e, f10, i10, z10) : m22797v(c5182e, f10, i10, z10, f11);
    }

    /* JADX INFO: renamed from: v */
    private static C5182e m22797v(C5182e c5182e, float f10, int i10, boolean z10, float f11) {
        ArrayList arrayList = new ArrayList(c5182e.m22764h());
        C5182e.b bVar = new C5182e.b(c5182e.m22763g(), i10);
        float fM22769m = f10 / c5182e.m22769m();
        float f12 = z10 ? f10 : 0.0f;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            C5182e.c cVar = (C5182e.c) arrayList.get(i11);
            if (cVar.f20681e) {
                bVar.m22776e(cVar.f20678b, cVar.f20679c, cVar.f20680d, false, true, cVar.f20682f);
            } else {
                boolean z11 = i11 >= c5182e.m22759c() && i11 <= c5182e.m22766j();
                float f13 = cVar.f20680d - fM22769m;
                float fM22737b = AbstractC5180c.m22737b(f13, c5182e.m22763g(), f11);
                float f14 = (f13 / 2.0f) + f12;
                float fAbs = Math.abs(f14 - cVar.f20678b);
                bVar.m22777f(f14, fM22737b, f13, z11, false, cVar.f20682f, z10 ? fAbs : 0.0f, z10 ? 0.0f : fAbs);
                f12 += f13;
            }
            i11++;
        }
        return bVar.m22780i();
    }

    /* JADX INFO: renamed from: w */
    private static C5182e m22798w(C5182e c5182e, float f10, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList(c5182e.m22764h());
        C5182e.b bVar = new C5182e.b(c5182e.m22763g(), i10);
        boolean z11 = true;
        int size = z10 ? 0 : arrayList.size() - 1;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            C5182e.c cVar = (C5182e.c) arrayList.get(i11);
            if (cVar.f20681e && i11 == size) {
                bVar.m22776e(cVar.f20678b, cVar.f20679c, cVar.f20680d, false, true, cVar.f20682f);
            } else {
                float f11 = cVar.f20678b;
                float f12 = z10 ? f11 + f10 : f11 - f10;
                float f13 = z10 ? f10 : 0.0f;
                float f14 = z10 ? 0.0f : f10;
                boolean z12 = (i11 < c5182e.m22759c() || i11 > c5182e.m22766j()) ? false : z11;
                float f15 = f12;
                float f16 = cVar.f20679c;
                float f17 = cVar.f20680d;
                bVar.m22777f(f15, f16, f17, z12, cVar.f20681e, Math.abs(z10 ? Math.max(0.0f, ((f17 / 2.0f) + f15) - i10) : Math.min(0.0f, f15 - (f17 / 2.0f))), f13, f14);
            }
            i11++;
            z11 = true;
        }
        return bVar.m22780i();
    }

    /* JADX INFO: renamed from: x */
    private static C5182e m22799x(C5182e c5182e, float f10, int i10) {
        return m22795t(c5182e, 0, 0, f10, c5182e.m22759c(), c5182e.m22766j(), i10);
    }

    /* JADX INFO: renamed from: g */
    C5182e m22800g() {
        return this.f20685a;
    }

    /* JADX INFO: renamed from: h */
    C5182e m22801h() {
        List list = this.f20687c;
        return (C5182e) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: i */
    Map m22802i(int i10, int i11, int i12, boolean z10) {
        float fM22763g = this.f20685a.m22763g();
        HashMap map = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z10 ? (i10 - i13) - 1 : i13;
            if (i15 * fM22763g * (z10 ? -1 : 1) > i12 - this.f20691g || i13 >= i10 - this.f20687c.size()) {
                Integer numValueOf = Integer.valueOf(i15);
                List list = this.f20687c;
                map.put(numValueOf, (C5182e) list.get(AbstractC0760a.m2998b(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z10 ? (i10 - i17) - 1 : i17;
            if (i18 * fM22763g * (z10 ? -1 : 1) < i11 + this.f20690f || i17 < this.f20686b.size()) {
                Integer numValueOf2 = Integer.valueOf(i18);
                List list2 = this.f20686b;
                map.put(numValueOf2, (C5182e) list2.get(AbstractC0760a.m2998b(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public C5182e m22803j(float f10, float f11, float f12) {
        return m22804k(f10, f11, f12, false);
    }

    /* JADX INFO: renamed from: k */
    C5182e m22804k(float f10, float f11, float f12, boolean z10) {
        float fM7385b;
        List list;
        float[] fArr;
        float f13 = this.f20690f + f11;
        float f14 = f12 - this.f20691g;
        float f15 = m22805l().m22758b().f20683g;
        float f16 = m22801h().m22758b().f20684h;
        if (this.f20690f == f15) {
            f13 += f15;
        }
        if (this.f20691g == f16) {
            f14 -= f16;
        }
        if (f10 < f13) {
            fM7385b = AbstractC1910a.m7385b(1.0f, 0.0f, f11, f13, f10);
            list = this.f20686b;
            fArr = this.f20688d;
        } else {
            if (f10 <= f14) {
                return this.f20685a;
            }
            fM7385b = AbstractC1910a.m7385b(0.0f, 1.0f, f14, f12, f10);
            list = this.f20687c;
            fArr = this.f20689e;
        }
        return z10 ? m22782a(list, fM7385b, fArr) : m22794s(list, fM7385b, fArr);
    }

    /* JADX INFO: renamed from: l */
    C5182e m22805l() {
        List list = this.f20686b;
        return (C5182e) list.get(list.size() - 1);
    }
}
