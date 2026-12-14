package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p449k9.C7924h;
import p598w9.InterfaceC9311g;

/* JADX INFO: renamed from: O8.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1850N extends AbstractC1863c {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1409m f6604c;

    /* JADX INFO: renamed from: d */
    private InterfaceC9311g f6605d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1850N(InterfaceC1409m interfaceC1409m, InterfaceC9311g interfaceC9311g, InterfaceC1548h interfaceC1548h) {
        this(interfaceC1409m, interfaceC9311g, interfaceC1548h, C7924h.f30524i);
        if (interfaceC1409m == null) {
            m7175x(0);
        }
        if (interfaceC9311g == null) {
            m7175x(1);
        }
        if (interfaceC1548h == null) {
            m7175x(2);
        }
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7175x(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        InterfaceC1409m interfaceC1409m = this.f6604c;
        if (interfaceC1409m == null) {
            m7175x(8);
        }
        return interfaceC1409m;
    }

    @Override // p141L8.InterfaceC1390c0
    public InterfaceC9311g getValue() {
        InterfaceC9311g interfaceC9311g = this.f6605d;
        if (interfaceC9311g == null) {
            m7175x(7);
        }
        return interfaceC9311g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850N(InterfaceC1409m interfaceC1409m, InterfaceC9311g interfaceC9311g, InterfaceC1548h interfaceC1548h, C7922f c7922f) {
        super(interfaceC1548h, c7922f);
        if (interfaceC1409m == null) {
            m7175x(3);
        }
        if (interfaceC9311g == null) {
            m7175x(4);
        }
        if (interfaceC1548h == null) {
            m7175x(5);
        }
        if (c7922f == null) {
            m7175x(6);
        }
        this.f6604c = interfaceC1409m;
        this.f6605d = interfaceC9311g;
    }
}
