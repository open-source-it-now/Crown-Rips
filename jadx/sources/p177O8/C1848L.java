package p177O8;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p034C9.AbstractC0367S;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;

/* JADX INFO: renamed from: O8.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1848L extends AbstractC1846J implements InterfaceC1386a0 {

    /* JADX INFO: renamed from: s */
    private AbstractC0367S f6600s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC1386a0 f6601t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1848L(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, boolean z10, boolean z11, boolean z12, InterfaceC1387b.a aVar, InterfaceC1386a0 interfaceC1386a0, InterfaceC1400h0 interfaceC1400h0) {
        super(enumC1364E, abstractC1425u, interfaceC1384Z, interfaceC1548h, C7922f.m34182k("<get-" + interfaceC1384Z.getName() + ">"), z10, z11, z12, aVar, interfaceC1400h0);
        if (interfaceC1384Z == null) {
            m7168x(0);
        }
        if (interfaceC1548h == null) {
            m7168x(1);
        }
        if (enumC1364E == null) {
            m7168x(2);
        }
        if (abstractC1425u == null) {
            m7168x(3);
        }
        if (aVar == null) {
            m7168x(4);
        }
        if (interfaceC1400h0 == null) {
            m7168x(5);
        }
        this.f6601t = interfaceC1386a0 != null ? interfaceC1386a0 : this;
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7168x(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1386a0 mo2263a() {
        InterfaceC1386a0 interfaceC1386a0 = this.f6601t;
        if (interfaceC1386a0 == null) {
            m7168x(8);
        }
        return interfaceC1386a0;
    }

    /* JADX INFO: renamed from: N0 */
    public void m7170N0(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            abstractC0367S = mo5200z0().getType();
        }
        this.f6600s = abstractC0367S;
    }

    @Override // p141L8.InterfaceC1434z, p141L8.InterfaceC1387b, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    public Collection mo2275e() {
        Collection collectionM7121I0 = super.m7121I0(true);
        if (collectionM7121I0 == null) {
            m7168x(6);
        }
        return collectionM7121I0;
    }

    @Override // p141L8.InterfaceC1385a
    public AbstractC0367S getReturnType() {
        return this.f6600s;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h */
    public List mo2278h() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7168x(7);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo5235m(this, obj);
    }
}
