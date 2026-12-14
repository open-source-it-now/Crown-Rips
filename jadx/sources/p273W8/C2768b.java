package p273W8;

import com.google.android.gms.common.ConnectionResult;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p177O8.C1869i;
import p449k9.C7922f;
import p498o9.AbstractC8497h;

/* JADX INFO: renamed from: W8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2768b extends C1869i implements InterfaceC2767a {

    /* JADX INFO: renamed from: L */
    private Boolean f9835L;

    /* JADX INFO: renamed from: M */
    private Boolean f9836M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C2768b(InterfaceC1393e interfaceC1393e, C2768b c2768b, InterfaceC1548h interfaceC1548h, boolean z10, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1393e, c2768b, interfaceC1548h, z10, aVar, interfaceC1400h0);
        if (interfaceC1393e == null) {
            m10741x(0);
        }
        if (interfaceC1548h == null) {
            m10741x(1);
        }
        if (aVar == null) {
            m10741x(2);
        }
        if (interfaceC1400h0 == null) {
            m10741x(3);
        }
        this.f9835L = null;
        this.f9836M = null;
    }

    /* JADX INFO: renamed from: r1 */
    public static C2768b m10740r1(InterfaceC1393e interfaceC1393e, InterfaceC1548h interfaceC1548h, boolean z10, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1393e == null) {
            m10741x(4);
        }
        if (interfaceC1548h == null) {
            m10741x(5);
        }
        if (interfaceC1400h0 == null) {
            m10741x(6);
        }
        return new C2768b(interfaceC1393e, null, interfaceC1548h, z10, InterfaceC1387b.a.DECLARATION, interfaceC1400h0);
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m10741x(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: F */
    public boolean mo2271F() {
        return this.f9836M.booleanValue();
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: O0 */
    public boolean mo7287O0() {
        return this.f9835L.booleanValue();
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: W0 */
    public void mo7293W0(boolean z10) {
        this.f9835L = Boolean.valueOf(z10);
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: X0 */
    public void mo7294X0(boolean z10) {
        this.f9836M = Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: q1 */
    protected C2768b m10742q1(InterfaceC1393e interfaceC1393e, C2768b c2768b, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0, InterfaceC1548h interfaceC1548h) {
        if (interfaceC1393e == null) {
            m10741x(12);
        }
        if (aVar == null) {
            m10741x(13);
        }
        if (interfaceC1400h0 == null) {
            m10741x(14);
        }
        if (interfaceC1548h == null) {
            m10741x(15);
        }
        return new C2768b(interfaceC1393e, c2768b, interfaceC1548h, this.f6664K, aVar, interfaceC1400h0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.C1869i
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public C2768b mo191m1(InterfaceC1409m interfaceC1409m, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a aVar, C7922f c7922f, InterfaceC1548h interfaceC1548h, InterfaceC1400h0 interfaceC1400h0) {
        if (interfaceC1409m == null) {
            m10741x(7);
        }
        if (aVar == null) {
            m10741x(8);
        }
        if (interfaceC1548h == null) {
            m10741x(9);
        }
        if (interfaceC1400h0 == null) {
            m10741x(10);
        }
        if (aVar == InterfaceC1387b.a.DECLARATION || aVar == InterfaceC1387b.a.SYNTHESIZED) {
            C2768b c2768bM10742q1 = m10742q1((InterfaceC1393e) interfaceC1409m, (C2768b) interfaceC1434z, aVar, interfaceC1400h0, interfaceC1548h);
            c2768bM10742q1.mo7293W0(mo7287O0());
            c2768bM10742q1.mo7294X0(mo2271F());
            return c2768bM10742q1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1409m + "\nkind: " + aVar);
    }

    @Override // p273W8.InterfaceC2767a
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C2768b mo10739y(AbstractC0367S abstractC0367S, List list, AbstractC0367S abstractC0367S2, Pair pair) {
        if (list == null) {
            m10741x(16);
        }
        if (abstractC0367S2 == null) {
            m10741x(17);
        }
        C2768b c2768bMo191m1 = mo191m1(mo230b(), null, mo2280i(), null, getAnnotations(), mo239j());
        c2768bMo191m1.mo7178P0(abstractC0367S == null ? null : AbstractC8497h.m36704i(c2768bMo191m1, abstractC0367S, InterfaceC1548h.f5150g.m5836b()), mo2274b0(), CollectionsKt.m34527m(), getTypeParameters(), AbstractC2774h.m10754a(list, mo2278h(), c2768bMo191m1), abstractC0367S2, mo241l(), getVisibility());
        if (pair != null) {
            c2768bMo191m1.m7289S0((InterfaceC1385a.a) pair.m34239c(), pair.m34240d());
        }
        return c2768bMo191m1;
    }
}
