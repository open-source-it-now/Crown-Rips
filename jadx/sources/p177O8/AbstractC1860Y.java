package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.functions.Function0;
import p022B9.InterfaceC0201j;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p525q9.AbstractC8814g;

/* JADX INFO: renamed from: O8.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1860Y extends AbstractC1859X {

    /* JADX INFO: renamed from: f */
    private final boolean f6629f;

    /* JADX INFO: renamed from: i */
    protected InterfaceC0201j f6630i;

    /* JADX INFO: renamed from: n */
    protected Function0 f6631n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1860Y(InterfaceC1409m interfaceC1409m, InterfaceC1548h interfaceC1548h, C7922f c7922f, AbstractC0367S abstractC0367S, boolean z10, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1409m, interfaceC1548h, c7922f, abstractC0367S, interfaceC1400h0);
        if (interfaceC1409m == null) {
            m7215x(0);
        }
        if (interfaceC1548h == null) {
            m7215x(1);
        }
        if (c7922f == null) {
            m7215x(2);
        }
        if (interfaceC1400h0 == null) {
            m7215x(3);
        }
        this.f6629f = z10;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7215x(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: I0 */
    public void m7216I0(InterfaceC0201j interfaceC0201j, Function0 function0) {
        if (function0 == null) {
            m7215x(5);
        }
        this.f6631n = function0;
        if (interfaceC0201j == null) {
            interfaceC0201j = (InterfaceC0201j) function0.invoke();
        }
        this.f6630i = interfaceC0201j;
    }

    /* JADX INFO: renamed from: J0 */
    public void m7217J0(Function0 function0) {
        if (function0 == null) {
            m7215x(4);
        }
        m7216I0(null, function0);
    }

    @Override // p141L8.InterfaceC1426u0
    /* JADX INFO: renamed from: U */
    public AbstractC8814g mo2273U() {
        InterfaceC0201j interfaceC0201j = this.f6630i;
        if (interfaceC0201j != null) {
            return (AbstractC8814g) interfaceC0201j.invoke();
        }
        return null;
    }

    @Override // p141L8.InterfaceC1426u0
    /* JADX INFO: renamed from: f0 */
    public boolean mo2276f0() {
        return this.f6629f;
    }
}
