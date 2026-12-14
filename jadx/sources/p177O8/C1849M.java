package p177O8;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1413o;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p449k9.C7924h;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: O8.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1849M extends AbstractC1846J implements InterfaceC1388b0 {

    /* JADX INFO: renamed from: s */
    private InterfaceC1424t0 f6602s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC1388b0 f6603t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1849M(InterfaceC1384Z interfaceC1384Z, InterfaceC1548h interfaceC1548h, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, boolean z10, boolean z11, boolean z12, InterfaceC1387b.a aVar, InterfaceC1388b0 interfaceC1388b0, InterfaceC1400h0 interfaceC1400h0) {
        super(enumC1364E, abstractC1425u, interfaceC1384Z, interfaceC1548h, C7922f.m34182k("<set-" + interfaceC1384Z.getName() + ">"), z10, z11, z12, aVar, interfaceC1400h0);
        if (interfaceC1384Z == null) {
            m7172x(0);
        }
        if (interfaceC1548h == null) {
            m7172x(1);
        }
        if (enumC1364E == null) {
            m7172x(2);
        }
        if (abstractC1425u == null) {
            m7172x(3);
        }
        if (aVar == null) {
            m7172x(4);
        }
        if (interfaceC1400h0 == null) {
            m7172x(5);
        }
        this.f6603t = interfaceC1388b0 != null ? interfaceC1388b0 : this;
    }

    /* JADX INFO: renamed from: M0 */
    public static C1857V m7171M0(InterfaceC1388b0 interfaceC1388b0, AbstractC0367S abstractC0367S, InterfaceC1548h interfaceC1548h) {
        if (interfaceC1388b0 == null) {
            m7172x(7);
        }
        if (abstractC0367S == null) {
            m7172x(8);
        }
        if (interfaceC1548h == null) {
            m7172x(9);
        }
        return new C1857V(interfaceC1388b0, null, 0, interfaceC1548h, C7924h.f30530o, abstractC0367S, false, false, false, null, InterfaceC1400h0.f4611a);
    }

    /* JADX INFO: renamed from: x */
    private static /* synthetic */ void m7172x(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1388b0 mo2263a() {
        InterfaceC1388b0 interfaceC1388b0 = this.f6603t;
        if (interfaceC1388b0 == null) {
            m7172x(13);
        }
        return interfaceC1388b0;
    }

    /* JADX INFO: renamed from: O0 */
    public void m7174O0(InterfaceC1424t0 interfaceC1424t0) {
        if (interfaceC1424t0 == null) {
            m7172x(6);
        }
        this.f6602s = interfaceC1424t0;
    }

    @Override // p141L8.InterfaceC1434z, p141L8.InterfaceC1387b, p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: e */
    public Collection mo2275e() {
        Collection collectionM7121I0 = super.m7121I0(false);
        if (collectionM7121I0 == null) {
            m7172x(10);
        }
        return collectionM7121I0;
    }

    @Override // p141L8.InterfaceC1385a
    public AbstractC0367S getReturnType() {
        AbstractC0382d0 abstractC0382d0M3777a0 = AbstractC9005e.m38595m(this).m3777a0();
        if (abstractC0382d0M3777a0 == null) {
            m7172x(12);
        }
        return abstractC0382d0M3777a0;
    }

    @Override // p141L8.InterfaceC1385a
    /* JADX INFO: renamed from: h */
    public List mo2278h() {
        InterfaceC1424t0 interfaceC1424t0 = this.f6602s;
        if (interfaceC1424t0 == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(interfaceC1424t0);
        if (listSingletonList == null) {
            m7172x(11);
        }
        return listSingletonList;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return interfaceC1413o.mo5228c(this, obj);
    }
}
