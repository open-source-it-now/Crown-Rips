package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import p022B9.InterfaceC0205n;
import p034C9.EnumC0362N0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1406k0;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1862b extends AbstractC1868h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1862b(InterfaceC0205n interfaceC0205n, InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, EnumC0362N0 enumC0362N0, boolean z10, int i10, InterfaceC1400h0 interfaceC1400h0, InterfaceC1406k0 interfaceC1406k0) {
        super(interfaceC0205n, interfaceC1409m, interfaceC1548h, c7922f, enumC0362N0, z10, i10, interfaceC1400h0, interfaceC1406k0);
        if (interfaceC0205n == null) {
            m7223x(0);
        }
        if (interfaceC1409m == null) {
            m7223x(1);
        }
        if (interfaceC1548h == null) {
            m7223x(2);
        }
        if (c7922f == null) {
            m7223x(3);
        }
        if (enumC0362N0 == null) {
            m7223x(4);
        }
        if (interfaceC1400h0 == null) {
            m7223x(5);
        }
        if (interfaceC1406k0 == null) {
            m7223x(6);
        }
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7223x(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p177O8.AbstractC1873m
    public String toString() {
        String str = "";
        String str2 = mo5202E() ? "reified " : "";
        if (mo5205n() != EnumC0362N0.INVARIANT) {
            str = mo5205n() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
