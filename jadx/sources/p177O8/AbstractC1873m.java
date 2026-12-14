package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import p141L8.InterfaceC1409m;
import p153M8.AbstractC1542b;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p486n9.AbstractC8369n;

/* JADX INFO: renamed from: O8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1873m extends AbstractC1542b implements InterfaceC1409m {

    /* JADX INFO: renamed from: b */
    private final C7922f f6676b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1873m(InterfaceC1548h interfaceC1548h, C7922f c7922f) {
        super(interfaceC1548h);
        if (interfaceC1548h == null) {
            m7256x(0);
        }
        if (c7922f == null) {
            m7256x(1);
        }
        this.f6676b = c7922f;
    }

    /* JADX INFO: renamed from: H */
    public static String m7255H(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m7256x(4);
        }
        try {
            String str = AbstractC8369n.f31653k.mo35969M(interfaceC1409m) + "[" + interfaceC1409m.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC1409m)) + "]";
            if (str == null) {
                m7256x(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = interfaceC1409m.getClass().getSimpleName() + " " + interfaceC1409m.getName();
            if (str2 == null) {
                m7256x(6);
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7256x(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p141L8.InterfaceC1369J
    public C7922f getName() {
        C7922f c7922f = this.f6676b;
        if (c7922f == null) {
            m7256x(2);
        }
        return c7922f;
    }

    public String toString() {
        return m7255H(this);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC1409m mo2263a() {
        return this;
    }
}
