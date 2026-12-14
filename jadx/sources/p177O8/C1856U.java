package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.EnumC0362N0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1406k0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: O8.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1856U extends AbstractC1868h {

    /* JADX INFO: renamed from: q */
    private final Function1 f6616q;

    /* JADX INFO: renamed from: r */
    private final List f6617r;

    /* JADX INFO: renamed from: s */
    private boolean f6618s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C1856U(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, boolean z10, EnumC0362N0 enumC0362N0, C7922f c7922f, int i10, InterfaceC1400h0 interfaceC1400h0, Function1 function1, InterfaceC1406k0 interfaceC1406k0, InterfaceC0205n interfaceC0205n) {
        super(interfaceC0205n, interfaceC1409m, interfaceC1548h, c7922f, enumC0362N0, z10, i10, interfaceC1400h0, interfaceC1406k0);
        if (interfaceC1409m == null) {
            m7202x(19);
        }
        if (interfaceC1548h == null) {
            m7202x(20);
        }
        if (enumC0362N0 == null) {
            m7202x(21);
        }
        if (c7922f == null) {
            m7202x(22);
        }
        if (interfaceC1400h0 == null) {
            m7202x(23);
        }
        if (interfaceC1406k0 == null) {
            m7202x(24);
        }
        if (interfaceC0205n == null) {
            m7202x(25);
        }
        this.f6617r = new ArrayList(1);
        this.f6618s = false;
        this.f6616q = function1;
    }

    /* JADX INFO: renamed from: L0 */
    private void m7195L0() {
        if (this.f6618s) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + m7201S0());
    }

    /* JADX INFO: renamed from: M0 */
    private void m7196M0() {
        if (this.f6618s) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m7201S0());
        }
    }

    /* JADX INFO: renamed from: N0 */
    public static C1856U m7197N0(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, boolean z10, EnumC0362N0 enumC0362N0, C7922f c7922f, int i10, InterfaceC1400h0 interfaceC1400h0, InterfaceC0205n interfaceC0205n) {
        if (interfaceC1409m == null) {
            m7202x(6);
        }
        if (interfaceC1548h == null) {
            m7202x(7);
        }
        if (enumC0362N0 == null) {
            m7202x(8);
        }
        if (c7922f == null) {
            m7202x(9);
        }
        if (interfaceC1400h0 == null) {
            m7202x(10);
        }
        if (interfaceC0205n == null) {
            m7202x(11);
        }
        return m7198O0(interfaceC1409m, interfaceC1548h, z10, enumC0362N0, c7922f, i10, interfaceC1400h0, null, InterfaceC1406k0.a.f4614a, interfaceC0205n);
    }

    /* JADX INFO: renamed from: O0 */
    public static C1856U m7198O0(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, boolean z10, EnumC0362N0 enumC0362N0, C7922f c7922f, int i10, InterfaceC1400h0 interfaceC1400h0, Function1 function1, InterfaceC1406k0 interfaceC1406k0, InterfaceC0205n interfaceC0205n) {
        if (interfaceC1409m == null) {
            m7202x(12);
        }
        if (interfaceC1548h == null) {
            m7202x(13);
        }
        if (enumC0362N0 == null) {
            m7202x(14);
        }
        if (c7922f == null) {
            m7202x(15);
        }
        if (interfaceC1400h0 == null) {
            m7202x(16);
        }
        if (interfaceC1406k0 == null) {
            m7202x(17);
        }
        if (interfaceC0205n == null) {
            m7202x(18);
        }
        return new C1856U(interfaceC1409m, interfaceC1548h, z10, enumC0362N0, c7922f, i10, interfaceC1400h0, function1, interfaceC1406k0, interfaceC0205n);
    }

    /* JADX INFO: renamed from: P0 */
    public static InterfaceC1410m0 m7199P0(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, boolean z10, EnumC0362N0 enumC0362N0, C7922f c7922f, int i10, InterfaceC0205n interfaceC0205n) {
        if (interfaceC1409m == null) {
            m7202x(0);
        }
        if (interfaceC1548h == null) {
            m7202x(1);
        }
        if (enumC0362N0 == null) {
            m7202x(2);
        }
        if (c7922f == null) {
            m7202x(3);
        }
        if (interfaceC0205n == null) {
            m7202x(4);
        }
        C1856U c1856uM7197N0 = m7197N0(interfaceC1409m, interfaceC1548h, z10, enumC0362N0, c7922f, i10, InterfaceC1400h0.f4611a, interfaceC0205n);
        c1856uM7197N0.m7203K0(AbstractC9005e.m38595m(interfaceC1409m).m3796z());
        c1856uM7197N0.m7205T0();
        return c1856uM7197N0;
    }

    /* JADX INFO: renamed from: Q0 */
    private void m7200Q0(AbstractC0367S abstractC0367S) {
        if (AbstractC0371W.m1420a(abstractC0367S)) {
            return;
        }
        this.f6617r.add(abstractC0367S);
    }

    /* JADX INFO: renamed from: S0 */
    private String m7201S0() {
        return getName() + " declared in " + AbstractC8498i.m36739m(mo230b());
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7202x(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 4:
            case 11:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: I0 */
    protected void mo183I0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m7202x(27);
        }
        Function1 function1 = this.f6616q;
        if (function1 == null) {
            return;
        }
        function1.invoke(abstractC0367S);
    }

    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: J0 */
    protected List mo184J0() {
        m7195L0();
        List list = this.f6617r;
        if (list == null) {
            m7202x(28);
        }
        return list;
    }

    /* JADX INFO: renamed from: K0 */
    public void m7203K0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            m7202x(26);
        }
        m7196M0();
        m7200Q0(abstractC0367S);
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m7204R0() {
        return this.f6618s;
    }

    /* JADX INFO: renamed from: T0 */
    public void m7205T0() {
        m7196M0();
        this.f6618s = true;
    }
}
