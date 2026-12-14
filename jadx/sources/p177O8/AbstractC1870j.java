package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1870j extends AbstractC1861a {

    /* JADX INFO: renamed from: f */
    private final InterfaceC1409m f6665f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1400h0 f6666i;

    /* JADX INFO: renamed from: n */
    private final boolean f6667n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1870j(InterfaceC0205n interfaceC0205n, InterfaceC1409m interfaceC1409m, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0, boolean z10) {
        super(interfaceC0205n, c7922f);
        if (interfaceC0205n == null) {
            m7252y0(0);
        }
        if (interfaceC1409m == null) {
            m7252y0(1);
        }
        if (c7922f == null) {
            m7252y0(2);
        }
        if (interfaceC1400h0 == null) {
            m7252y0(3);
        }
        this.f6665f = interfaceC1409m;
        this.f6666i = interfaceC1400h0;
        this.f6667n = z10;
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m7252y0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1411n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        InterfaceC1409m interfaceC1409m = this.f6665f;
        if (interfaceC1409m == null) {
            m7252y0(4);
        }
        return interfaceC1409m;
    }

    public boolean isExternal() {
        return this.f6667n;
    }

    @Override // p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 interfaceC1400h0 = this.f6666i;
        if (interfaceC1400h0 == null) {
            m7252y0(5);
        }
        return interfaceC1400h0;
    }
}
