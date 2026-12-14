package p249U8;

import p105I8.AbstractC0985e;
import p105I8.C0984d;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1429w;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: U8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2555o {
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m9957a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "companionObject";
        } else if (i10 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i10 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i10 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i10 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9958b(InterfaceC1387b interfaceC1387b) {
        InterfaceC1429w interfaceC1429wMo2282m0;
        if (interfaceC1387b == null) {
            m9957a(3);
        }
        if ((interfaceC1387b instanceof InterfaceC1384Z) && (interfaceC1429wMo2282m0 = ((InterfaceC1384Z) interfaceC1387b).mo2282m0()) != null && interfaceC1429wMo2282m0.getAnnotations().mo188C0(C2527H.f8988b)) {
            return true;
        }
        return interfaceC1387b.getAnnotations().mo188C0(C2527H.f8988b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m9959c(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            m9957a(1);
        }
        return AbstractC8498i.m36750x(interfaceC1409m) && AbstractC8498i.m36749w(interfaceC1409m.mo230b()) && !m9960d((InterfaceC1393e) interfaceC1409m);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m9960d(InterfaceC1393e interfaceC1393e) {
        if (interfaceC1393e == null) {
            m9957a(2);
        }
        return AbstractC0985e.m3687a(C0984d.f3050a, interfaceC1393e);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m9961e(InterfaceC1384Z interfaceC1384Z) {
        if (interfaceC1384Z == null) {
            m9957a(0);
        }
        if (interfaceC1384Z.mo2280i() == InterfaceC1387b.a.FAKE_OVERRIDE) {
            return false;
        }
        if (m9959c(interfaceC1384Z.mo230b())) {
            return true;
        }
        return AbstractC8498i.m36750x(interfaceC1384Z.mo230b()) && m9958b(interfaceC1384Z);
    }
}
