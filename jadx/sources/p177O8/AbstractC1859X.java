package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collections;
import java.util.List;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1426u0;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1859X extends AbstractC1874n implements InterfaceC1426u0 {

    /* JADX INFO: renamed from: e */
    protected AbstractC0367S f6628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1859X(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, AbstractC0367S abstractC0367S, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1409m, interfaceC1548h, c7922f, interfaceC1400h0);
        if (interfaceC1409m == null) {
            m7213x(0);
        }
        if (interfaceC1548h == null) {
            m7213x(1);
        }
        if (c7922f == null) {
            m7213x(2);
        }
        if (interfaceC1400h0 == null) {
            m7213x(3);
        }
        this.f6628e = abstractC0367S;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7213x(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public void m7214E0(AbstractC0367S abstractC0367S) {
        this.f6628e = abstractC0367S;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: F */
    public boolean mo2271F() {
        return false;
    }

    /* JADX INFO: renamed from: b0 */
    public InterfaceC1390c0 mo2274b0() {
        return null;
    }

    public AbstractC0367S getReturnType() {
        AbstractC0367S type = getType();
        if (type == null) {
            m7213x(10);
        }
        return type;
    }

    @Override // p141L8.InterfaceC1422s0
    public AbstractC0367S getType() {
        AbstractC0367S abstractC0367S = this.f6628e;
        if (abstractC0367S == null) {
            m7213x(4);
        }
        return abstractC0367S;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7213x(8);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h */
    public List mo2278h() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7213x(6);
        }
        return list;
    }

    /* JADX INFO: renamed from: h0 */
    public InterfaceC1390c0 mo2279h0() {
        return null;
    }
}
