package p498o9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0348G0;
import p034C9.EnumC0362N0;
import p046D9.C0485s;
import p141L8.AbstractC1420r0;
import p141L8.C1360A;
import p141L8.C1368I;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1426u0;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: o9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8500k {

    /* JADX INFO: renamed from: a */
    private static final C7919c f32200a;

    /* JADX INFO: renamed from: b */
    private static final C7918b f32201b;

    static {
        C7919c c7919c = new C7919c("kotlin.jvm.JvmInline");
        f32200a = c7919c;
        f32201b = C7918b.f30495d.m34146c(c7919c);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m36753a(InterfaceC1385a interfaceC1385a) {
        Intrinsics.checkNotNullParameter(interfaceC1385a, "<this>");
        if (!(interfaceC1385a instanceof InterfaceC1386a0)) {
            return false;
        }
        InterfaceC1384Z interfaceC1384ZMo5200z0 = ((InterfaceC1386a0) interfaceC1385a).mo5200z0();
        Intrinsics.checkNotNullExpressionValue(interfaceC1384ZMo5200z0, "getCorrespondingProperty(...)");
        return m36758f(interfaceC1384ZMo5200z0);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m36754b(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return (interfaceC1409m instanceof InterfaceC1393e) && (((InterfaceC1393e) interfaceC1409m).mo244x0() instanceof C1360A);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m36755c(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q != null) {
            return m36754b(interfaceC1399hMo267q);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m36756d(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return (interfaceC1409m instanceof InterfaceC1393e) && (((InterfaceC1393e) interfaceC1409m).mo244x0() instanceof C1368I);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m36757e(InterfaceC1426u0 interfaceC1426u0) {
        C1360A c1360aM38599q;
        Intrinsics.checkNotNullParameter(interfaceC1426u0, "<this>");
        if (interfaceC1426u0.mo2279h0() != null) {
            return false;
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1426u0.mo230b();
        C7922f c7922fM5161c = null;
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e != null && (c1360aM38599q = AbstractC9005e.m38599q(interfaceC1393e)) != null) {
            c7922fM5161c = c1360aM38599q.m5161c();
        }
        return Intrinsics.m34617b(c7922fM5161c, interfaceC1426u0.getName());
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m36758f(InterfaceC1426u0 interfaceC1426u0) {
        AbstractC1420r0 abstractC1420r0Mo244x0;
        Intrinsics.checkNotNullParameter(interfaceC1426u0, "<this>");
        if (interfaceC1426u0.mo2279h0() != null) {
            return false;
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1426u0.mo230b();
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e == null || (abstractC1420r0Mo244x0 = interfaceC1393e.mo244x0()) == null) {
            return false;
        }
        C7922f name = interfaceC1426u0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return abstractC1420r0Mo244x0.mo5160a(name);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m36759g(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return m36754b(interfaceC1409m) || m36756d(interfaceC1409m);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m36760h(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q != null) {
            return m36759g(interfaceC1399hMo267q);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m36761i(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        return (interfaceC1399hMo267q == null || !m36756d(interfaceC1399hMo267q) || C0485s.f1585a.mo1970t0(abstractC0367S)) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC0367S m36762j(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0367S abstractC0367SM36763k = m36763k(abstractC0367S);
        if (abstractC0367SM36763k != null) {
            return C0348G0.m1302f(abstractC0367S).m1315p(abstractC0367SM36763k, EnumC0362N0.INVARIANT);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC0367S m36763k(AbstractC0367S abstractC0367S) {
        C1360A c1360aM38599q;
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
        if (interfaceC1393e == null || (c1360aM38599q = AbstractC9005e.m38599q(interfaceC1393e)) == null) {
            return null;
        }
        return (AbstractC0382d0) c1360aM38599q.m5162d();
    }
}
