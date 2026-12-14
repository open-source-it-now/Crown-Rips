package p177O8;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p022B9.InterfaceC0205n;
import p034C9.C0415u;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p141L8.AbstractC1420r0;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1843G extends AbstractC1870j {

    /* JADX INFO: renamed from: o */
    private final EnumC1395f f6545o;

    /* JADX INFO: renamed from: p */
    private final boolean f6546p;

    /* JADX INFO: renamed from: q */
    private EnumC1364E f6547q;

    /* JADX INFO: renamed from: r */
    private AbstractC1425u f6548r;

    /* JADX INFO: renamed from: s */
    private InterfaceC0418v0 f6549s;

    /* JADX INFO: renamed from: t */
    private List f6550t;

    /* JADX INFO: renamed from: u */
    private final Collection f6551u;

    /* JADX INFO: renamed from: v */
    private final InterfaceC0205n f6552v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1843G(InterfaceC1409m interfaceC1409m, EnumC1395f enumC1395f, boolean z10, boolean z11, C7922f c7922f, InterfaceC1400h0 interfaceC1400h0, InterfaceC0205n interfaceC0205n) {
        super(interfaceC0205n, interfaceC1409m, c7922f, interfaceC1400h0, z11);
        if (interfaceC1409m == null) {
            m7111y0(0);
        }
        if (enumC1395f == null) {
            m7111y0(1);
        }
        if (c7922f == null) {
            m7111y0(2);
        }
        if (interfaceC1400h0 == null) {
            m7111y0(3);
        }
        if (interfaceC0205n == null) {
            m7111y0(4);
        }
        this.f6551u = new ArrayList();
        this.f6552v = interfaceC0205n;
        this.f6545o = enumC1395f;
        this.f6546p = z10;
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m7111y0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: C */
    public boolean mo219C() {
        return false;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return false;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: G0 */
    public boolean mo222G0() {
        return false;
    }

    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: H */
    public InterfaceC9262k mo223H(AbstractC0473g abstractC0473g) {
        if (abstractC0473g == null) {
            m7111y0(16);
        }
        InterfaceC9262k.b bVar = InterfaceC9262k.b.f34826b;
        if (bVar == null) {
            m7111y0(17);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: I0 */
    public void m7112I0() {
        this.f6549s = new C0415u(this, this.f6550t, this.f6551u, this.f6552v);
        Iterator it = mo234f().iterator();
        while (it.hasNext()) {
            ((C1869i) ((InterfaceC1434z) it.next())).m7298e1(mo180s());
        }
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: J */
    public Collection mo224J() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7111y0(19);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public Set mo234f() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m7111y0(13);
        }
        return set;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return false;
    }

    /* JADX INFO: renamed from: K0 */
    public void m7114K0(EnumC1364E enumC1364E) {
        if (enumC1364E == null) {
            m7111y0(6);
        }
        this.f6547q = enumC1364E;
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: L */
    public boolean mo226L() {
        return this.f6546p;
    }

    /* JADX INFO: renamed from: L0 */
    public void m7115L0(List list) {
        if (list == null) {
            m7111y0(14);
        }
        if (this.f6550t == null) {
            this.f6550t = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    /* JADX INFO: renamed from: M0 */
    public void m7116M0(AbstractC1425u abstractC1425u) {
        if (abstractC1425u == null) {
            m7111y0(9);
        }
        this.f6548r = abstractC1425u;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: O */
    public InterfaceC1391d mo227O() {
        return null;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: P */
    public InterfaceC9262k mo228P() {
        InterfaceC9262k.b bVar = InterfaceC9262k.b.f34826b;
        if (bVar == null) {
            m7111y0(18);
        }
        return bVar;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: R */
    public InterfaceC1393e mo229R() {
        return null;
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        InterfaceC1548h interfaceC1548hM5836b = InterfaceC1548h.f5150g.m5836b();
        if (interfaceC1548hM5836b == null) {
            m7111y0(5);
        }
        return interfaceC1548hM5836b;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D, p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u abstractC1425u = this.f6548r;
        if (abstractC1425u == null) {
            m7111y0(10);
        }
        return abstractC1425u;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: i */
    public EnumC1395f mo237i() {
        EnumC1395f enumC1395f = this.f6545o;
        if (enumC1395f == null) {
            m7111y0(8);
        }
        return enumC1395f;
    }

    @Override // p141L8.InterfaceC1393e
    public boolean isInline() {
        return false;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        InterfaceC0418v0 interfaceC0418v0 = this.f6549s;
        if (interfaceC0418v0 == null) {
            m7111y0(11);
        }
        return interfaceC0418v0;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        EnumC1364E enumC1364E = this.f6547q;
        if (enumC1364E == null) {
            m7111y0(7);
        }
        return enumC1364E;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: m */
    public boolean mo242m() {
        return false;
    }

    public String toString() {
        return AbstractC1873m.m7255H(this);
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: u */
    public List mo243u() {
        List list = this.f6550t;
        if (list == null) {
            m7111y0(15);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: x0 */
    public AbstractC1420r0 mo244x0() {
        return null;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: z */
    public boolean mo245z() {
        return false;
    }
}
