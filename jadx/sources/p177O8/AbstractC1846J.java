package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p034C9.C0348G0;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1404j0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1846J extends AbstractC1874n implements InterfaceC1383Y {

    /* JADX INFO: renamed from: e */
    private boolean f6559e;

    /* JADX INFO: renamed from: f */
    private final boolean f6560f;

    /* JADX INFO: renamed from: i */
    private final EnumC1364E f6561i;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1384Z f6562n;

    /* JADX INFO: renamed from: o */
    private final boolean f6563o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC1387b.a f6564p;

    /* JADX INFO: renamed from: q */
    private AbstractC1425u f6565q;

    /* JADX INFO: renamed from: r */
    private InterfaceC1434z f6566r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1846J(EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, C7922f c7922f, boolean z10, boolean z11, boolean z12, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1384Z.mo230b(), interfaceC1548h, c7922f, interfaceC1400h0);
        if (enumC1364E == null) {
            m7119x(0);
        }
        if (abstractC1425u == null) {
            m7119x(1);
        }
        if (interfaceC1384Z == null) {
            m7119x(2);
        }
        if (interfaceC1548h == null) {
            m7119x(3);
        }
        if (c7922f == null) {
            m7119x(4);
        }
        if (interfaceC1400h0 == null) {
            m7119x(5);
        }
        this.f6566r = null;
        this.f6561i = enumC1364E;
        this.f6565q = abstractC1425u;
        this.f6562n = interfaceC1384Z;
        this.f6559e = z10;
        this.f6560f = z11;
        this.f6563o = z12;
        this.f6564p = aVar;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7119x(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p141L8.InterfaceC1434z
    /* JADX INFO: renamed from: A0 */
    public boolean mo5295A0() {
        return false;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return false;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1383Y mo2234C0(InterfaceC1409m interfaceC1409m, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, InterfaceC1387b.a aVar, boolean z10) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: F */
    public boolean mo2271F() {
        return false;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: G */
    public Object mo2235G(InterfaceC1385a.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    protected Collection m7121I0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        for (InterfaceC1384Z interfaceC1384Z : mo5200z0().mo2275e()) {
            InterfaceC1404j0 getter = z10 ? interfaceC1384Z.getGetter() : interfaceC1384Z.mo2277g();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J0 */
    public void m7122J0(boolean z10) {
        this.f6559e = z10;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return false;
    }

    /* JADX INFO: renamed from: K0 */
    public void m7123K0(InterfaceC1434z interfaceC1434z) {
        this.f6566r = interfaceC1434z;
    }

    /* JADX INFO: renamed from: L0 */
    public void m7124L0(AbstractC1425u abstractC1425u) {
        this.f6565q = abstractC1425u;
    }

    @Override // p141L8.InterfaceC1434z
    /* JADX INFO: renamed from: N */
    public boolean mo190N() {
        return false;
    }

    @Override // p141L8.InterfaceC1383Y
    /* JADX INFO: renamed from: S */
    public boolean mo5199S() {
        return this.f6559e;
    }

    @Override // p141L8.InterfaceC1434z
    /* JADX INFO: renamed from: a0 */
    public InterfaceC1434z mo5296a0() {
        return this.f6566r;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: b0 */
    public InterfaceC1390c0 mo2274b0() {
        return mo5200z0().mo2274b0();
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: c */
    public InterfaceC1434z mo177c(C0348G0 c0348g0) {
        if (c0348g0 == null) {
            m7119x(7);
        }
        return this;
    }

    @Override // p141L8.InterfaceC1385a
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7119x(9);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u abstractC1425u = this.f6565q;
        if (abstractC1425u == null) {
            m7119x(11);
        }
        return abstractC1425u;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h0 */
    public InterfaceC1390c0 mo2279h0() {
        return mo5200z0().mo2279h0();
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: i */
    public InterfaceC1387b.a mo2280i() {
        InterfaceC1387b.a aVar = this.f6564p;
        if (aVar == null) {
            m7119x(6);
        }
        return aVar;
    }

    @Override // p141L8.InterfaceC1363D
    public boolean isExternal() {
        return this.f6560f;
    }

    @Override // p141L8.InterfaceC1434z
    public boolean isInfix() {
        return false;
    }

    @Override // p141L8.InterfaceC1434z
    public boolean isInline() {
        return this.f6563o;
    }

    @Override // p141L8.InterfaceC1434z
    public boolean isOperator() {
        return false;
    }

    @Override // p141L8.InterfaceC1434z
    public boolean isSuspend() {
        return false;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        EnumC1364E enumC1364E = this.f6561i;
        if (enumC1364E == null) {
            m7119x(10);
        }
        return enumC1364E;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: n0 */
    public List mo2283n0() {
        List listMo2283n0 = mo5200z0().mo2283n0();
        if (listMo2283n0 == null) {
            m7119x(14);
        }
        return listMo2283n0;
    }

    @Override // p141L8.InterfaceC1434z
    /* JADX INFO: renamed from: t0 */
    public boolean mo5297t0() {
        return false;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: v0 */
    public void mo2238v0(Collection collection) {
        if (collection == null) {
            m7119x(16);
        }
    }

    @Override // p141L8.InterfaceC1383Y
    /* JADX INFO: renamed from: z0 */
    public InterfaceC1384Z mo5200z0() {
        InterfaceC1384Z interfaceC1384Z = this.f6562n;
        if (interfaceC1384Z == null) {
            m7119x(13);
        }
        return interfaceC1384Z;
    }
}
