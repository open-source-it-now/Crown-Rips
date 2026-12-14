package p141L8;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p094H9.AbstractC0889d;
import p118J9.C1125t;
import p237T8.InterfaceC2378b;
import p449k9.C7919c;
import p498o9.AbstractC8500k;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: L8.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1421s {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1399h m5250a(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1409m.mo230b();
        if (interfaceC1409mMo230b != null && !(interfaceC1409m instanceof InterfaceC1373N)) {
            if (!m5251b(interfaceC1409mMo230b)) {
                return m5250a(interfaceC1409mMo230b);
            }
            if (interfaceC1409mMo230b instanceof InterfaceC1399h) {
                return (InterfaceC1399h) interfaceC1409mMo230b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5251b(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return interfaceC1409m.mo230b() instanceof InterfaceC1373N;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m5252c(InterfaceC1434z interfaceC1434z) {
        AbstractC0382d0 abstractC0382d0Mo180s;
        AbstractC0367S abstractC0367SM3401D;
        AbstractC0367S returnType;
        Intrinsics.checkNotNullParameter(interfaceC1434z, "<this>");
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1434z.mo230b();
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e != null) {
            InterfaceC1393e interfaceC1393e2 = AbstractC8500k.m36759g(interfaceC1393e) ? interfaceC1393e : null;
            if (interfaceC1393e2 != null && (abstractC0382d0Mo180s = interfaceC1393e2.mo180s()) != null && (abstractC0367SM3401D = AbstractC0889d.m3401D(abstractC0382d0Mo180s)) != null && (returnType = interfaceC1434z.getReturnType()) != null && Intrinsics.m34617b(interfaceC1434z.getName(), C1125t.f3633e) && ((AbstractC0889d.m3422s(returnType) || AbstractC0889d.m3423t(returnType)) && interfaceC1434z.mo2278h().size() == 1)) {
                AbstractC0367S type = ((InterfaceC1424t0) interfaceC1434z.mo2278h().get(0)).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (Intrinsics.m34617b(AbstractC0889d.m3401D(type), abstractC0367SM3401D) && interfaceC1434z.mo2283n0().isEmpty() && interfaceC1434z.mo2279h0() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1393e m5253d(InterfaceC1367H interfaceC1367H, C7919c fqName, InterfaceC2378b lookupLocation) {
        InterfaceC9262k interfaceC9262kMo5209w0;
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(lookupLocation, "lookupLocation");
        if (fqName.m34149c()) {
            return null;
        }
        InterfaceC1399h interfaceC1399hMo153e = interfaceC1367H.mo2262Z(fqName.m34150d()).mo5194p().mo153e(fqName.m34152f(), lookupLocation);
        InterfaceC1393e interfaceC1393e = interfaceC1399hMo153e instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e : null;
        if (interfaceC1393e != null) {
            return interfaceC1393e;
        }
        InterfaceC1393e interfaceC1393eM5253d = m5253d(interfaceC1367H, fqName.m34150d(), lookupLocation);
        InterfaceC1399h interfaceC1399hMo153e2 = (interfaceC1393eM5253d == null || (interfaceC9262kMo5209w0 = interfaceC1393eM5253d.mo5209w0()) == null) ? null : interfaceC9262kMo5209w0.mo153e(fqName.m34152f(), lookupLocation);
        if (interfaceC1399hMo153e2 instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo153e2;
        }
        return null;
    }
}
