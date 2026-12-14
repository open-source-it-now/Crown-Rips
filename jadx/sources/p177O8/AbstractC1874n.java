package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1411n;
import p141L8.InterfaceC1415p;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1874n extends AbstractC1873m implements InterfaceC1411n {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1409m f6677c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1400h0 f6678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1874n(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1548h, c7922f);
        if (interfaceC1409m == null) {
            m7257x(0);
        }
        if (interfaceC1548h == null) {
            m7257x(1);
        }
        if (c7922f == null) {
            m7257x(2);
        }
        if (interfaceC1400h0 == null) {
            m7257x(3);
        }
        this.f6677c = interfaceC1409m;
        this.f6678d = interfaceC1400h0;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7257x(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        InterfaceC1409m interfaceC1409m = this.f6677c;
        if (interfaceC1409m == null) {
            m7257x(5);
        }
        return interfaceC1409m;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 interfaceC1400h0 = this.f6678d;
        if (interfaceC1400h0 == null) {
            m7257x(6);
        }
        return interfaceC1400h0;
    }

    @Override // p177O8.AbstractC1873m, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1415p mo2263a() {
        InterfaceC1415p interfaceC1415p = (InterfaceC1415p) super.mo2263a();
        if (interfaceC1415p == null) {
            m7257x(4);
        }
        return interfaceC1415p;
    }
}
