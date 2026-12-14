package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p034C9.C0348G0;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1413o;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p449k9.C7924h;

/* JADX INFO: renamed from: O8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1869i extends AbstractC1879s implements InterfaceC1391d {

    /* JADX INFO: renamed from: K */
    protected final boolean f6664K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C1869i(InterfaceC1393e interfaceC1393e, InterfaceC1407l interfaceC1407l, InterfaceC1548h interfaceC1548h, boolean z10, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1393e, interfaceC1407l, interfaceC1548h, C7924h.f30525j, aVar, interfaceC1400h0);
        if (interfaceC1393e == null) {
            m7246x(0);
        }
        if (interfaceC1548h == null) {
            m7246x(1);
        }
        if (aVar == null) {
            m7246x(2);
        }
        if (interfaceC1400h0 == null) {
            m7246x(3);
        }
        this.f6664K = z10;
    }

    /* JADX INFO: renamed from: i1 */
    private List m7244i1() {
        InterfaceC1393e interfaceC1393eMo230b = mo230b();
        if (interfaceC1393eMo230b.mo221F0().isEmpty()) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                m7246x(16);
            }
            return list;
        }
        List listMo221F0 = interfaceC1393eMo230b.mo221F0();
        if (listMo221F0 == null) {
            m7246x(15);
        }
        return listMo221F0;
    }

    /* JADX INFO: renamed from: l1 */
    public static C1869i m7245l1(InterfaceC1393e interfaceC1393e, InterfaceC1548h interfaceC1548h, boolean z10, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1393e == null) {
            m7246x(4);
        }
        if (interfaceC1548h == null) {
            m7246x(5);
        }
        if (interfaceC1400h0 == null) {
            m7246x(6);
        }
        return new C1869i(interfaceC1393e, null, interfaceC1548h, z10, InterfaceC1387b.a.DECLARATION, interfaceC1400h0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7246x(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1407l
    /* JADX INFO: renamed from: A */
    public boolean mo5224A() {
        return this.f6664K;
    }

    @Override // p141L8.InterfaceC1407l
    /* JADX INFO: renamed from: B */
    public InterfaceC1393e mo5225B() {
        InterfaceC1393e interfaceC1393eMo230b = mo230b();
        if (interfaceC1393eMo230b == null) {
            m7246x(18);
        }
        return interfaceC1393eMo230b;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z, p141L8.InterfaceC1387b, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    public Collection mo2275e() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m7246x(21);
        }
        return set;
    }

    /* JADX INFO: renamed from: j1 */
    public InterfaceC1390c0 m7247j1() {
        InterfaceC1393e interfaceC1393eMo230b = mo230b();
        if (!interfaceC1393eMo230b.mo226L()) {
            return null;
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1393eMo230b.mo230b();
        if (interfaceC1409mMo230b instanceof InterfaceC1393e) {
            return ((InterfaceC1393e) interfaceC1409mMo230b).mo5207H0();
        }
        return null;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1391d mo2234C0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1387b.a aVar, boolean z10) {
        InterfaceC1391d interfaceC1391d = (InterfaceC1391d) super.m7286I0(interfaceC1409m, enumC1364E, abstractC1425u, aVar, z10);
        if (interfaceC1391d == null) {
            m7246x(27);
        }
        return interfaceC1391d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: m1 */
    public C1869i mo191m1(InterfaceC1409m interfaceC1409m, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a aVar, C7922f c7922f, InterfaceC1548h interfaceC1548h, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m7246x(23);
        }
        if (aVar == null) {
            m7246x(24);
        }
        if (interfaceC1548h == null) {
            m7246x(25);
        }
        if (interfaceC1400h0 == null) {
            m7246x(26);
        }
        InterfaceC1387b.a aVar2 = InterfaceC1387b.a.DECLARATION;
        if (aVar == aVar2 || aVar == InterfaceC1387b.a.SYNTHESIZED) {
            return new C1869i((InterfaceC1393e) interfaceC1409m, this, interfaceC1548h, this.f6664K, aVar2, interfaceC1400h0);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1409m + "\nkind: " + aVar);
    }

    @Override // p177O8.AbstractC1874n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1393e mo230b() {
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) super.mo230b();
        if (interfaceC1393e == null) {
            m7246x(17);
        }
        return interfaceC1393e;
    }

    /* JADX INFO: renamed from: o1 */
    public C1869i m7250o1(List list, AbstractC1425u abstractC1425u) {
        if (list == null) {
            m7246x(13);
        }
        if (abstractC1425u == null) {
            m7246x(14);
        }
        m7251p1(list, abstractC1425u, mo230b().mo243u());
        return this;
    }

    /* JADX INFO: renamed from: p1 */
    public C1869i m7251p1(List list, AbstractC1425u abstractC1425u, List list2) {
        if (list == null) {
            m7246x(10);
        }
        if (abstractC1425u == null) {
            m7246x(11);
        }
        if (list2 == null) {
            m7246x(12);
        }
        super.mo7178P0(null, m7247j1(), m7244i1(), list2, list, null, EnumC1364E.FINAL, abstractC1425u);
        return this;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo2831d(this, obj);
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: v0 */
    public void mo2238v0(Collection collection) {
        if (collection == null) {
            m7246x(22);
        }
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z, p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: c */
    public InterfaceC1391d mo177c(C0348G0 c0348g0) {
        if (c0348g0 == null) {
            m7246x(20);
        }
        return (InterfaceC1391d) super.mo177c(c0348g0);
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: a */
    public InterfaceC1391d mo2263a() {
        InterfaceC1391d interfaceC1391d = (InterfaceC1391d) super.mo2263a();
        if (interfaceC1391d == null) {
            m7246x(19);
        }
        return interfaceC1391d;
    }
}
