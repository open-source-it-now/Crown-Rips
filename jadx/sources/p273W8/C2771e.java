package p273W8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p034C9.AbstractC0367S;
import p118J9.C1124s;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p177O8.C1851O;
import p449k9.C7922f;
import p498o9.AbstractC8497h;

/* JADX INFO: renamed from: W8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2771e extends C1851O implements InterfaceC2767a {

    /* JADX INFO: renamed from: M */
    public static final InterfaceC1385a.a f9840M = new a();

    /* JADX INFO: renamed from: N */
    public static final InterfaceC1385a.a f9841N = new b();

    /* JADX INFO: renamed from: K */
    private c f9842K;

    /* JADX INFO: renamed from: L */
    private final boolean f9843L;

    /* JADX INFO: renamed from: W8.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC1385a.a {
        a() {
        }
    }

    /* JADX INFO: renamed from: W8.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements InterfaceC1385a.a {
        b() {
        }
    }

    /* JADX INFO: renamed from: W8.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);


        /* JADX INFO: renamed from: a */
        public final boolean f9849a;

        /* JADX INFO: renamed from: b */
        public final boolean f9850b;

        c(boolean z10, boolean z11) {
            this.f9849a = z10;
            this.f9850b = z11;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m10750a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        /* JADX INFO: renamed from: b */
        public static c m10751b(boolean z10, boolean z11) {
            c cVar;
            if (z10) {
                cVar = z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                cVar = z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (cVar == null) {
                m10750a(0);
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C2771e(InterfaceC1409m interfaceC1409m, InterfaceC1398g0 interfaceC1398g0, InterfaceC1548h interfaceC1548h, C7922f c7922f, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0, boolean z10) {
        super(interfaceC1409m, interfaceC1398g0, interfaceC1548h, c7922f, aVar, interfaceC1400h0);
        if (interfaceC1409m == null) {
            m10746x(0);
        }
        if (interfaceC1548h == null) {
            m10746x(1);
        }
        if (c7922f == null) {
            m10746x(2);
        }
        if (aVar == null) {
            m10746x(3);
        }
        if (interfaceC1400h0 == null) {
            m10746x(4);
        }
        this.f9842K = null;
        this.f9843L = z10;
    }

    /* JADX INFO: renamed from: n1 */
    public static C2771e m10745n1(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0, boolean z10) {
        if (interfaceC1409m == null) {
            m10746x(5);
        }
        if (interfaceC1548h == null) {
            m10746x(6);
        }
        if (c7922f == null) {
            m10746x(7);
        }
        if (interfaceC1400h0 == null) {
            m10746x(8);
        }
        return new C2771e(interfaceC1409m, null, interfaceC1548h, c7922f, InterfaceC1387b.a.DECLARATION, interfaceC1400h0, z10);
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m10746x(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: F */
    public boolean mo2271F() {
        return this.f9842K.f9850b;
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: O0 */
    public boolean mo7287O0() {
        return this.f9842K.f9849a;
    }

    @Override // p177O8.C1851O
    /* JADX INFO: renamed from: m1 */
    public C1851O mo7181m1(InterfaceC1390c0 interfaceC1390c0, InterfaceC1390c0 interfaceC1390c1, List list, List list2, List list3, AbstractC0367S abstractC0367S, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, Map map) {
        if (list == null) {
            m10746x(9);
        }
        if (list2 == null) {
            m10746x(10);
        }
        if (list3 == null) {
            m10746x(11);
        }
        if (abstractC1425u == null) {
            m10746x(12);
        }
        C1851O c1851oMo7181m1 = super.mo7181m1(interfaceC1390c0, interfaceC1390c1, list, list2, list3, abstractC0367S, enumC1364E, abstractC1425u, map);
        m7297d1(C1124s.f3597a.m4216a(c1851oMo7181m1).m4225a());
        if (c1851oMo7181m1 == null) {
            m10746x(13);
        }
        return c1851oMo7181m1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.C1851O, p177O8.AbstractC1879s
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public C2771e mo191m1(InterfaceC1409m interfaceC1409m, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a aVar, C7922f c7922f, InterfaceC1548h interfaceC1548h, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m10746x(14);
        }
        if (aVar == null) {
            m10746x(15);
        }
        if (interfaceC1548h == null) {
            m10746x(16);
        }
        if (interfaceC1400h0 == null) {
            m10746x(17);
        }
        InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) interfaceC1434z;
        if (c7922f == null) {
            c7922f = getName();
        }
        C2771e c2771e = new C2771e(interfaceC1409m, interfaceC1398g0, interfaceC1548h, c7922f, aVar, interfaceC1400h0, this.f9843L);
        c2771e.m10749q1(mo7287O0(), mo2271F());
        return c2771e;
    }

    @Override // p273W8.InterfaceC2767a
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public C2771e mo10739y(AbstractC0367S abstractC0367S, List list, AbstractC0367S abstractC0367S2, Pair pair) {
        if (list == null) {
            m10746x(19);
        }
        if (abstractC0367S2 == null) {
            m10746x(20);
        }
        C2771e c2771e = (C2771e) mo2237t().mo2241c(AbstractC2774h.m10754a(list, mo2278h(), this)).mo2245g(abstractC0367S2).mo2252n(abstractC0367S == null ? null : AbstractC8497h.m36704i(this, abstractC0367S, InterfaceC1548h.f5150g.m5836b())).mo2239a().mo2244f().build();
        if (pair != null) {
            c2771e.m7289S0((InterfaceC1385a.a) pair.m34239c(), pair.m34240d());
        }
        if (c2771e == null) {
            m10746x(21);
        }
        return c2771e;
    }

    /* JADX INFO: renamed from: q1 */
    public void m10749q1(boolean z10, boolean z11) {
        this.f9842K = c.m10751b(z10, z11);
    }
}
