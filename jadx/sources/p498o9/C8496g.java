package p498o9;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p141L8.InterfaceC1363D;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: o9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8496g {

    /* JADX INFO: renamed from: a */
    public static final C8496g f32190a = new C8496g();

    private C8496g() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m36682f(C8496g c8496g, InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, boolean z10, boolean z11, boolean z12, AbstractC0473g abstractC0473g, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            z12 = false;
        }
        return c8496g.m36692e(interfaceC1385a, interfaceC1385a2, z10, z13, z12, abstractC0473g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m36683g(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m36684h(boolean z10, InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, InterfaceC0418v0 c10, InterfaceC0418v0 c11) {
        Intrinsics.checkNotNullParameter(c10, "c1");
        Intrinsics.checkNotNullParameter(c11, "c2");
        if (Intrinsics.m34617b(c10, c11)) {
            return true;
        }
        InterfaceC1399h interfaceC1399hMo267q = c10.mo267q();
        InterfaceC1399h interfaceC1399hMo267q2 = c11.mo267q();
        if ((interfaceC1399hMo267q instanceof InterfaceC1410m0) && (interfaceC1399hMo267q2 instanceof InterfaceC1410m0)) {
            return f32190a.m36695n((InterfaceC1410m0) interfaceC1399hMo267q, (InterfaceC1410m0) interfaceC1399hMo267q2, z10, new C8495f(interfaceC1385a, interfaceC1385a2));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m36685i(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        return Intrinsics.m34617b(interfaceC1409m, interfaceC1385a) && Intrinsics.m34617b(interfaceC1409m2, interfaceC1385a2);
    }

    /* JADX INFO: renamed from: j */
    private final boolean m36686j(InterfaceC1393e interfaceC1393e, InterfaceC1393e interfaceC1393e2) {
        return Intrinsics.m34617b(interfaceC1393e.mo240k(), interfaceC1393e2.mo240k());
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ boolean m36687l(C8496g c8496g, InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return c8496g.m36693k(interfaceC1409m, interfaceC1409m2, z10, z11);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ boolean m36688o(C8496g c8496g, InterfaceC1410m0 interfaceC1410m0, InterfaceC1410m0 interfaceC1410m1, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function2 = C8492c.f32183a;
        }
        return c8496g.m36695n(interfaceC1410m0, interfaceC1410m1, z10, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m36689p(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        return false;
    }

    /* JADX INFO: renamed from: q */
    private final boolean m36690q(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2, Function2 function2, boolean z10) {
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1409m.mo230b();
        InterfaceC1409m interfaceC1409mMo230b2 = interfaceC1409m2.mo230b();
        return ((interfaceC1409mMo230b instanceof InterfaceC1387b) || (interfaceC1409mMo230b2 instanceof InterfaceC1387b)) ? ((Boolean) function2.invoke(interfaceC1409mMo230b, interfaceC1409mMo230b2)).booleanValue() : m36687l(this, interfaceC1409mMo230b, interfaceC1409mMo230b2, z10, false, 8, null);
    }

    /* JADX INFO: renamed from: r */
    private final InterfaceC1400h0 m36691r(InterfaceC1385a interfaceC1385a) {
        while (interfaceC1385a instanceof InterfaceC1387b) {
            InterfaceC1387b interfaceC1387b = (InterfaceC1387b) interfaceC1385a;
            if (interfaceC1387b.mo2280i() != InterfaceC1387b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionMo2275e = interfaceC1387b.mo2275e();
            Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
            interfaceC1385a = (InterfaceC1387b) CollectionsKt.m34249G0(collectionMo2275e);
            if (interfaceC1385a == null) {
                return null;
            }
        }
        return interfaceC1385a.mo239j();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m36692e(InterfaceC1385a a10, InterfaceC1385a b10, boolean z10, boolean z11, boolean z12, AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (Intrinsics.m34617b(a10, b10)) {
            return true;
        }
        if (!Intrinsics.m34617b(a10.getName(), b10.getName())) {
            return false;
        }
        if (z11 && (a10 instanceof InterfaceC1363D) && (b10 instanceof InterfaceC1363D) && ((InterfaceC1363D) a10).mo225K() != ((InterfaceC1363D) b10).mo225K()) {
            return false;
        }
        if ((Intrinsics.m34617b(a10.mo230b(), b10.mo230b()) && (!z10 || !Intrinsics.m34617b(m36691r(a10), m36691r(b10)))) || AbstractC8498i.m36718E(a10) || AbstractC8498i.m36718E(b10) || !m36690q(a10, b10, C8493d.f32184a, z10)) {
            return false;
        }
        C8504o c8504oM36786i = C8504o.m36786i(kotlinTypeRefiner, new C8494e(z10, a10, b10));
        Intrinsics.checkNotNullExpressionValue(c8504oM36786i, "create(...)");
        C8504o.i.a aVarM36818c = c8504oM36786i.m36804E(a10, b10, null, !z12).m36818c();
        C8504o.i.a aVar = C8504o.i.a.OVERRIDABLE;
        return aVarM36818c == aVar && c8504oM36786i.m36804E(b10, a10, null, z12 ^ true).m36818c() == aVar;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m36693k(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2, boolean z10, boolean z11) {
        if ((interfaceC1409m instanceof InterfaceC1393e) && (interfaceC1409m2 instanceof InterfaceC1393e)) {
            return m36686j((InterfaceC1393e) interfaceC1409m, (InterfaceC1393e) interfaceC1409m2);
        }
        if ((interfaceC1409m instanceof InterfaceC1410m0) && (interfaceC1409m2 instanceof InterfaceC1410m0)) {
            return m36688o(this, (InterfaceC1410m0) interfaceC1409m, (InterfaceC1410m0) interfaceC1409m2, z10, null, 8, null);
        }
        if ((interfaceC1409m instanceof InterfaceC1385a) && (interfaceC1409m2 instanceof InterfaceC1385a)) {
            return m36682f(this, (InterfaceC1385a) interfaceC1409m, (InterfaceC1385a) interfaceC1409m2, z10, z11, false, AbstractC0473g.a.f1560a, 16, null);
        }
        return ((interfaceC1409m instanceof InterfaceC1373N) && (interfaceC1409m2 instanceof InterfaceC1373N)) ? Intrinsics.m34617b(((InterfaceC1373N) interfaceC1409m).mo5180d(), ((InterfaceC1373N) interfaceC1409m2).mo5180d()) : Intrinsics.m34617b(interfaceC1409m, interfaceC1409m2);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m36694m(InterfaceC1410m0 a10, InterfaceC1410m0 b10, boolean z10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return m36688o(this, a10, b10, z10, null, 8, null);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m36695n(InterfaceC1410m0 a10, InterfaceC1410m0 b10, boolean z10, Function2 equivalentCallables) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        Intrinsics.checkNotNullParameter(equivalentCallables, "equivalentCallables");
        if (Intrinsics.m34617b(a10, b10)) {
            return true;
        }
        return !Intrinsics.m34617b(a10.mo230b(), b10.mo230b()) && m36690q(a10, b10, equivalentCallables, z10) && a10.getIndex() == b10.getIndex();
    }
}
