package p498o9;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.Collections;
import java.util.List;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p105I8.C0995o;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p177O8.C1847K;
import p177O8.C1848L;
import p177O8.C1849M;
import p177O8.C1850N;
import p177O8.C1851O;
import p177O8.C1857V;
import p177O8.C1869i;
import p449k9.C7922f;
import p449k9.C7923g;
import p550s9.AbstractC9005e;
import p598w9.C9306b;
import p598w9.C9307c;
import p598w9.C9308d;

/* JADX INFO: renamed from: o9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8497h {

    /* JADX INFO: renamed from: o9.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends C1869i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1393e interfaceC1393e, InterfaceC1400h0 interfaceC1400h0, boolean z10) {
            super(interfaceC1393e, null, InterfaceC1548h.f5150g.m5836b(), true, InterfaceC1387b.a.DECLARATION, interfaceC1400h0);
            if (interfaceC1393e == null) {
                m36713x(0);
            }
            if (interfaceC1400h0 == null) {
                m36713x(1);
            }
            m7250o1(Collections.EMPTY_LIST, AbstractC8498i.m36737k(interfaceC1393e, z10));
        }

        /* JADX INFO: renamed from: x */
        private static /* synthetic */ void m36713x(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m36696a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[0] = "source";
                break;
            case 22:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1390c0 m36697b(InterfaceC1385a interfaceC1385a, AbstractC0367S abstractC0367S, C7922f c7922f, InterfaceC1548h interfaceC1548h, int i10) {
        if (interfaceC1385a == null) {
            m36696a(32);
        }
        if (interfaceC1548h == null) {
            m36696a(33);
        }
        if (abstractC0367S == null) {
            return null;
        }
        return new C1850N(interfaceC1385a, new C9307c(interfaceC1385a, abstractC0367S, c7922f, null), interfaceC1548h, C7923g.m34187a(i10));
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1390c0 m36698c(InterfaceC1393e interfaceC1393e, AbstractC0367S abstractC0367S, C7922f c7922f, InterfaceC1548h interfaceC1548h, int i10) {
        if (interfaceC1393e == null) {
            m36696a(34);
        }
        if (interfaceC1548h == null) {
            m36696a(35);
        }
        if (abstractC0367S == null) {
            return null;
        }
        return new C1850N(interfaceC1393e, new C9306b(interfaceC1393e, abstractC0367S, c7922f, null), interfaceC1548h, C7923g.m34187a(i10));
    }

    /* JADX INFO: renamed from: d */
    public static C1848L m36699d(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h) {
        if (interfaceC1384Z == null) {
            m36696a(13);
        }
        if (interfaceC1548h == null) {
            m36696a(14);
        }
        return m36705j(interfaceC1384Z, interfaceC1548h, true, false, false);
    }

    /* JADX INFO: renamed from: e */
    public static C1849M m36700e(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, InterfaceC1548h interfaceC1548h2) {
        if (interfaceC1384Z == null) {
            m36696a(0);
        }
        if (interfaceC1548h == null) {
            m36696a(1);
        }
        if (interfaceC1548h2 == null) {
            m36696a(2);
        }
        return m36709n(interfaceC1384Z, interfaceC1548h, interfaceC1548h2, true, false, false, interfaceC1384Z.mo239j());
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1384Z m36701f(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m36696a(26);
        }
        InterfaceC1367H interfaceC1367HM36733g = AbstractC8498i.m36733g(interfaceC1393e);
        InterfaceC1393e interfaceC1393eMo36677a = AbstractC8511v.m36826a(interfaceC1367HM36733g).mo36677a(interfaceC1367HM36733g);
        if (interfaceC1393eMo36677a == null) {
            return null;
        }
        InterfaceC1548h.a aVar = InterfaceC1548h.f5150g;
        InterfaceC1548h interfaceC1548hM5836b = aVar.m5836b();
        EnumC1364E enumC1364E = EnumC1364E.FINAL;
        AbstractC1425u abstractC1425u = AbstractC1423t.f4623e;
        C7922f c7922f = C0995o.f3116e;
        InterfaceC1387b.a aVar2 = InterfaceC1387b.a.SYNTHESIZED;
        C1847K c1847kM7126M0 = C1847K.m7126M0(interfaceC1393e, interfaceC1548hM5836b, enumC1364E, abstractC1425u, false, c7922f, aVar2, interfaceC1393e.mo239j(), false, false, false, false, false, false);
        C1848L c1848l = new C1848L(c1847kM7126M0, aVar.m5836b(), enumC1364E, abstractC1425u, false, false, false, aVar2, null, interfaceC1393e.mo239j());
        c1847kM7126M0.m7136S0(c1848l, null);
        AbstractC0382d0 abstractC0382d0M1410i = C0370V.m1410i(C0410r0.f1427b.m1560k(), interfaceC1393eMo36677a.mo240k(), Collections.singletonList(new C0342D0(interfaceC1393e.mo180s())), false);
        List list = Collections.EMPTY_LIST;
        c1847kM7126M0.m7142Z0(abstractC0382d0M1410i, list, null, null, list);
        c1848l.m7170N0(c1847kM7126M0.getReturnType());
        return c1847kM7126M0;
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC1398g0 m36702g(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m36696a(24);
        }
        InterfaceC1548h.a aVar = InterfaceC1548h.f5150g;
        C1851O c1851oM7176j1 = C1851O.m7176j1(interfaceC1393e, aVar.m5836b(), C0995o.f3117f, InterfaceC1387b.a.SYNTHESIZED, interfaceC1393e.mo239j());
        C1857V c1857v = new C1857V(c1851oM7176j1, null, 0, aVar.m5836b(), C7922f.m34180f("value"), AbstractC9005e.m38595m(interfaceC1393e).m3774X(), false, false, false, null, interfaceC1393e.mo239j());
        List list = Collections.EMPTY_LIST;
        C1851O c1851oM7180l1 = c1851oM7176j1.mo7178P0(null, null, list, list, Collections.singletonList(c1857v), interfaceC1393e.mo180s(), EnumC1364E.FINAL, AbstractC1423t.f4623e);
        if (c1851oM7180l1 == null) {
            m36696a(25);
        }
        return c1851oM7180l1;
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC1398g0 m36703h(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m36696a(22);
        }
        C1851O c1851oM7176j1 = C1851O.m7176j1(interfaceC1393e, InterfaceC1548h.f5150g.m5836b(), C0995o.f3115d, InterfaceC1387b.a.SYNTHESIZED, interfaceC1393e.mo239j());
        List list = Collections.EMPTY_LIST;
        C1851O c1851oM7180l1 = c1851oM7176j1.mo7178P0(null, null, list, list, list, AbstractC9005e.m38595m(interfaceC1393e).m3785m(EnumC0362N0.INVARIANT, interfaceC1393e.mo180s()), EnumC1364E.FINAL, AbstractC1423t.f4623e);
        if (c1851oM7180l1 == null) {
            m36696a(23);
        }
        return c1851oM7180l1;
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC1390c0 m36704i(InterfaceC1385a interfaceC1385a, AbstractC0367S abstractC0367S, InterfaceC1548h interfaceC1548h) {
        if (interfaceC1385a == null) {
            m36696a(30);
        }
        if (interfaceC1548h == null) {
            m36696a(31);
        }
        if (abstractC0367S == null) {
            return null;
        }
        return new C1850N(interfaceC1385a, new C9308d(interfaceC1385a, abstractC0367S, null), interfaceC1548h);
    }

    /* JADX INFO: renamed from: j */
    public static C1848L m36705j(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, boolean z10, boolean z11, boolean z12) {
        if (interfaceC1384Z == null) {
            m36696a(15);
        }
        if (interfaceC1548h == null) {
            m36696a(16);
        }
        return m36706k(interfaceC1384Z, interfaceC1548h, z10, z11, z12, interfaceC1384Z.mo239j());
    }

    /* JADX INFO: renamed from: k */
    public static C1848L m36706k(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, boolean z10, boolean z11, boolean z12, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1384Z == null) {
            m36696a(17);
        }
        if (interfaceC1548h == null) {
            m36696a(18);
        }
        if (interfaceC1400h0 == null) {
            m36696a(19);
        }
        return new C1848L(interfaceC1384Z, interfaceC1548h, interfaceC1384Z.mo241l(), interfaceC1384Z.getVisibility(), z10, z11, z12, InterfaceC1387b.a.DECLARATION, null, interfaceC1400h0);
    }

    /* JADX INFO: renamed from: l */
    public static C1869i m36707l(InterfaceC1393e interfaceC1393e, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1393e == null) {
            m36696a(20);
        }
        if (interfaceC1400h0 == null) {
            m36696a(21);
        }
        return new a(interfaceC1393e, interfaceC1400h0, false);
    }

    /* JADX INFO: renamed from: m */
    public static C1849M m36708m(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, InterfaceC1548h interfaceC1548h2, boolean z10, boolean z11, boolean z12, AbstractC1425u abstractC1425u, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1384Z == null) {
            m36696a(7);
        }
        if (interfaceC1548h == null) {
            m36696a(8);
        }
        if (interfaceC1548h2 == null) {
            m36696a(9);
        }
        if (abstractC1425u == null) {
            m36696a(10);
        }
        if (interfaceC1400h0 == null) {
            m36696a(11);
        }
        C1849M c1849m = new C1849M(interfaceC1384Z, interfaceC1548h, interfaceC1384Z.mo241l(), abstractC1425u, z10, z11, z12, InterfaceC1387b.a.DECLARATION, null, interfaceC1400h0);
        c1849m.m7174O0(C1849M.m7171M0(c1849m, interfaceC1384Z.getType(), interfaceC1548h2));
        return c1849m;
    }

    /* JADX INFO: renamed from: n */
    public static C1849M m36709n(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, InterfaceC1548h interfaceC1548h2, boolean z10, boolean z11, boolean z12, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1384Z == null) {
            m36696a(3);
        }
        if (interfaceC1548h == null) {
            m36696a(4);
        }
        if (interfaceC1548h2 == null) {
            m36696a(5);
        }
        if (interfaceC1400h0 == null) {
            m36696a(6);
        }
        return m36708m(interfaceC1384Z, interfaceC1548h, interfaceC1548h2, z10, z11, z12, interfaceC1384Z.getVisibility(), interfaceC1400h0);
    }

    /* JADX INFO: renamed from: o */
    private static boolean m36710o(InterfaceC1434z interfaceC1434z) {
        if (interfaceC1434z == null) {
            m36696a(29);
        }
        return interfaceC1434z.mo2280i() == InterfaceC1387b.a.SYNTHESIZED && AbstractC8498i.m36714A(interfaceC1434z.mo230b());
    }

    /* JADX INFO: renamed from: p */
    public static boolean m36711p(InterfaceC1434z interfaceC1434z) {
        if (interfaceC1434z == null) {
            m36696a(28);
        }
        return interfaceC1434z.getName().equals(C0995o.f3117f) && m36710o(interfaceC1434z);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m36712q(InterfaceC1434z interfaceC1434z) {
        if (interfaceC1434z == null) {
            m36696a(27);
        }
        return interfaceC1434z.getName().equals(C0995o.f3115d) && m36710o(interfaceC1434z);
    }
}
