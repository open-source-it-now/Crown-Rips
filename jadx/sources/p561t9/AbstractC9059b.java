package p561t9;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p094H9.AbstractC0889d;
import p105I8.C0995o;
import p141L8.AbstractC1423t;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1424t0;
import p498o9.AbstractC8498i;
import p498o9.AbstractC8500k;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: t9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9059b {
    /* JADX INFO: renamed from: a */
    private static final boolean m38806a(InterfaceC1393e interfaceC1393e) {
        return Intrinsics.m34617b(AbstractC9005e.m38597o(interfaceC1393e), C0995o.f3134w);
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m38807b(AbstractC0367S abstractC0367S, boolean z10) {
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        InterfaceC1410m0 interfaceC1410m0 = interfaceC1399hMo267q instanceof InterfaceC1410m0 ? (InterfaceC1410m0) interfaceC1399hMo267q : null;
        if (interfaceC1410m0 == null) {
            return false;
        }
        return (z10 || !AbstractC8500k.m36756d(interfaceC1410m0)) && m38810e(AbstractC0889d.m3418o(interfaceC1410m0));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m38808c(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        return interfaceC1399hMo267q != null && ((AbstractC8500k.m36754b(interfaceC1399hMo267q) && m38809d(interfaceC1399hMo267q)) || AbstractC8500k.m36761i(abstractC0367S));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m38809d(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return AbstractC8500k.m36759g(interfaceC1409m) && !m38806a((InterfaceC1393e) interfaceC1409m);
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m38810e(AbstractC0367S abstractC0367S) {
        return m38808c(abstractC0367S) || m38807b(abstractC0367S, true);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m38811f(InterfaceC1387b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        InterfaceC1391d interfaceC1391d = descriptor instanceof InterfaceC1391d ? (InterfaceC1391d) descriptor : null;
        if (interfaceC1391d == null || AbstractC1423t.m5260g(interfaceC1391d.getVisibility())) {
            return false;
        }
        InterfaceC1393e interfaceC1393eMo5225B = interfaceC1391d.mo5225B();
        Intrinsics.checkNotNullExpressionValue(interfaceC1393eMo5225B, "getConstructedClass(...)");
        if (AbstractC8500k.m36759g(interfaceC1393eMo5225B) || AbstractC8498i.m36720G(interfaceC1391d.mo5225B())) {
            return false;
        }
        List listMo2278h = interfaceC1391d.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        if (listMo2278h != null && listMo2278h.isEmpty()) {
            return false;
        }
        Iterator it = listMo2278h.iterator();
        while (it.hasNext()) {
            AbstractC0367S type = ((InterfaceC1424t0) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (m38810e(type)) {
                return true;
            }
        }
        return false;
    }
}
