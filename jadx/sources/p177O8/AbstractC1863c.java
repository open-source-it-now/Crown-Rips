package p177O8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p034C9.AbstractC0367S;
import p034C9.C0348G0;
import p034C9.EnumC0362N0;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1381W;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p449k9.C7924h;
import p598w9.C9313i;

/* JADX INFO: renamed from: O8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1863c extends AbstractC1873m implements InterfaceC1390c0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1863c(InterfaceC1548h interfaceC1548h) {
        super(interfaceC1548h, C7924h.f30524i);
        if (interfaceC1548h == null) {
            m7224x(0);
        }
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7224x(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: F */
    public boolean mo2271F() {
        return false;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: b0 */
    public InterfaceC1390c0 mo2274b0() {
        return null;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    public Collection mo2275e() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m7224x(8);
        }
        return set;
    }

    @Override // p141L8.InterfaceC1385a
    public AbstractC0367S getReturnType() {
        return getType();
    }

    @Override // p141L8.InterfaceC1422s0
    public AbstractC0367S getType() {
        AbstractC0367S type = getValue().getType();
        if (type == null) {
            m7224x(6);
        }
        return type;
    }

    @Override // p141L8.InterfaceC1385a
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7224x(5);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        AbstractC1425u abstractC1425u = AbstractC1423t.f4624f;
        if (abstractC1425u == null) {
            m7224x(9);
        }
        return abstractC1425u;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h */
    public List mo2278h() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m7224x(7);
        }
        return list;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h0 */
    public InterfaceC1390c0 mo2279h0() {
        return null;
    }

    @Override // p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        InterfaceC1400h0 interfaceC1400h0 = InterfaceC1400h0.f4611a;
        if (interfaceC1400h0 == null) {
            m7224x(11);
        }
        return interfaceC1400h0;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo5229f(this, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1863c(InterfaceC1548h interfaceC1548h, C7922f c7922f) {
        super(interfaceC1548h, c7922f);
        if (interfaceC1548h == null) {
            m7224x(1);
        }
        if (c7922f == null) {
            m7224x(2);
        }
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: c */
    public InterfaceC1390c0 mo177c(C0348G0 c0348g0) {
        if (c0348g0 == null) {
            m7224x(3);
        }
        if (!c0348g0.m1312k()) {
            AbstractC0367S abstractC0367SM1315p = mo230b() instanceof InterfaceC1393e ? c0348g0.m1315p(getType(), EnumC0362N0.OUT_VARIANCE) : c0348g0.m1315p(getType(), EnumC0362N0.INVARIANT);
            if (abstractC0367SM1315p == null) {
                return null;
            }
            if (abstractC0367SM1315p != getType()) {
                return new C1850N(mo230b(), new C9313i(abstractC0367SM1315p), getAnnotations());
            }
        }
        return this;
    }

    @Override // p177O8.AbstractC1873m, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1381W mo2263a() {
        return this;
    }
}
