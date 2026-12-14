package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p034C9.AbstractC0367S;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1851O extends AbstractC1879s implements InterfaceC1398g0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C1851O(InterfaceC1409m interfaceC1409m, InterfaceC1398g0 interfaceC1398g0, InterfaceC1548h interfaceC1548h, C7922f c7922f, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1409m, interfaceC1398g0, interfaceC1548h, c7922f, aVar, interfaceC1400h0);
        if (interfaceC1409m == null) {
            m7177x(0);
        }
        if (interfaceC1548h == null) {
            m7177x(1);
        }
        if (c7922f == null) {
            m7177x(2);
        }
        if (aVar == null) {
            m7177x(3);
        }
        if (interfaceC1400h0 == null) {
            m7177x(4);
        }
    }

    /* JADX INFO: renamed from: j1 */
    public static C1851O m7176j1(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m7177x(5);
        }
        if (interfaceC1548h == null) {
            m7177x(6);
        }
        if (c7922f == null) {
            m7177x(7);
        }
        if (aVar == null) {
            m7177x(8);
        }
        if (interfaceC1400h0 == null) {
            m7177x(9);
        }
        return new C1851O(interfaceC1409m, null, interfaceC1548h, c7922f, aVar, interfaceC1400h0);
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7177x(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: J0 */
    protected AbstractC1879s mo191m1(InterfaceC1409m interfaceC1409m, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a aVar, C7922f c7922f, InterfaceC1548h interfaceC1548h, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m7177x(25);
        }
        if (aVar == null) {
            m7177x(26);
        }
        if (interfaceC1548h == null) {
            m7177x(27);
        }
        if (interfaceC1400h0 == null) {
            m7177x(28);
        }
        InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) interfaceC1434z;
        if (c7922f == null) {
            c7922f = getName();
        }
        return new C1851O(interfaceC1409m, interfaceC1398g0, interfaceC1548h, c7922f, aVar, interfaceC1400h0);
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: i1 */
    public InterfaceC1398g0 mo2234C0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1387b.a aVar, boolean z10) {
        InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) super.m7286I0(interfaceC1409m, enumC1364E, abstractC1425u, aVar, z10);
        if (interfaceC1398g0 == null) {
            m7177x(29);
        }
        return interfaceC1398g0;
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1398g0 mo2263a() {
        InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) super.mo2263a();
        if (interfaceC1398g0 == null) {
            m7177x(24);
        }
        return interfaceC1398g0;
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public C1851O mo7178P0(InterfaceC1390c0 interfaceC1390c0, InterfaceC1390c0 interfaceC1390c1, List list, List list2, List list3, AbstractC0367S abstractC0367S, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u) {
        if (list == null) {
            m7177x(14);
        }
        if (list2 == null) {
            m7177x(15);
        }
        if (list3 == null) {
            m7177x(16);
        }
        if (abstractC1425u == null) {
            m7177x(17);
        }
        C1851O c1851oMo7181m1 = mo7181m1(interfaceC1390c0, interfaceC1390c1, list, list2, list3, abstractC0367S, enumC1364E, abstractC1425u, null);
        if (c1851oMo7181m1 == null) {
            m7177x(18);
        }
        return c1851oMo7181m1;
    }

    /* JADX INFO: renamed from: m1 */
    public C1851O mo7181m1(InterfaceC1390c0 interfaceC1390c0, InterfaceC1390c0 interfaceC1390c1, List list, List list2, List list3, AbstractC0367S abstractC0367S, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, Map map) {
        if (list == null) {
            m7177x(19);
        }
        if (list2 == null) {
            m7177x(20);
        }
        if (list3 == null) {
            m7177x(21);
        }
        if (abstractC1425u == null) {
            m7177x(22);
        }
        super.mo7178P0(interfaceC1390c0, interfaceC1390c1, list, list2, list3, abstractC0367S, enumC1364E, abstractC1425u);
        if (map != null && !map.isEmpty()) {
            this.f6705J = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z, p141L8.InterfaceC1398g0
    /* JADX INFO: renamed from: t */
    public InterfaceC1434z.a mo2237t() {
        InterfaceC1434z.a aVarMo2237t = super.mo2237t();
        if (aVarMo2237t == null) {
            m7177x(30);
        }
        return aVarMo2237t;
    }
}
