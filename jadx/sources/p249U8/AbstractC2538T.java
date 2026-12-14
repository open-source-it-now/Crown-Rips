package p249U8;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p046D9.AbstractC0489w;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1409m;
import p273W8.InterfaceC2769c;
import p449k9.C7922f;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: U8.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2538T {
    /* JADX INFO: renamed from: d */
    public static final boolean m9858d(InterfaceC1387b interfaceC1387b) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        return m9861g(interfaceC1387b) != null;
    }

    /* JADX INFO: renamed from: e */
    public static final String m9859e(InterfaceC1387b callableMemberDescriptor) {
        InterfaceC1387b interfaceC1387bM38605w;
        C7922f c7922fM9932j;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        InterfaceC1387b interfaceC1387bM9860f = m9860f(callableMemberDescriptor);
        if (interfaceC1387bM9860f != null && (interfaceC1387bM38605w = AbstractC9005e.m38605w(interfaceC1387bM9860f)) != null) {
            if (interfaceC1387bM38605w instanceof InterfaceC1384Z) {
                return C2553m.f9116a.m9954b(interfaceC1387bM38605w);
            }
            if ((interfaceC1387bM38605w instanceof InterfaceC1398g0) && (c7922fM9932j = C2546f.f9105o.m9932j((InterfaceC1398g0) interfaceC1387bM38605w)) != null) {
                return c7922fM9932j.m34183b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static final InterfaceC1387b m9860f(InterfaceC1387b interfaceC1387b) {
        if (AbstractC0989i.m3734h0(interfaceC1387b)) {
            return m9861g(interfaceC1387b);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC1387b m9861g(InterfaceC1387b interfaceC1387b) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        if (!AbstractC2539U.f9057a.m9884g().contains(interfaceC1387b.getName()) && !C2550j.f9109a.m9946d().contains(AbstractC9005e.m38605w(interfaceC1387b).getName())) {
            return null;
        }
        if ((interfaceC1387b instanceof InterfaceC1384Z) || (interfaceC1387b instanceof InterfaceC1383Y)) {
            return AbstractC9005e.m38591i(interfaceC1387b, false, C2535P.f9054a, 1, null);
        }
        if (interfaceC1387b instanceof InterfaceC1398g0) {
            return AbstractC9005e.m38591i(interfaceC1387b, false, C2536Q.f9055a, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m9862h(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C2553m.f9116a.m9955d(AbstractC9005e.m38605w(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m9863i(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C2546f.f9105o.m9933k((InterfaceC1398g0) it);
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1387b m9864j(InterfaceC1387b interfaceC1387b) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        InterfaceC1387b interfaceC1387bM9861g = m9861g(interfaceC1387b);
        if (interfaceC1387bM9861g != null) {
            return interfaceC1387bM9861g;
        }
        C2549i c2549i = C2549i.f9108o;
        C7922f name = interfaceC1387b.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (c2549i.m9942n(name)) {
            return AbstractC9005e.m38591i(interfaceC1387b, false, C2537S.f9056a, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m9865k(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AbstractC0989i.m3734h0(it) && C2549i.m9940o(it) != null;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m9866l(InterfaceC1393e interfaceC1393e, InterfaceC1385a specialCallableDescriptor) {
        Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
        Intrinsics.checkNotNullParameter(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC1409m interfaceC1409mMo230b = specialCallableDescriptor.mo230b();
        Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        AbstractC0382d0 abstractC0382d0Mo180s = ((InterfaceC1393e) interfaceC1409mMo230b).mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        for (InterfaceC1393e interfaceC1393eM36745s = AbstractC8498i.m36745s(interfaceC1393e); interfaceC1393eM36745s != null; interfaceC1393eM36745s = AbstractC8498i.m36745s(interfaceC1393eM36745s)) {
            if (!(interfaceC1393eM36745s instanceof InterfaceC2769c) && AbstractC0489w.m1985b(interfaceC1393eM36745s.mo180s(), abstractC0382d0Mo180s) != null) {
                return !AbstractC0989i.m3734h0(interfaceC1393eM36745s);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m9867m(InterfaceC1387b interfaceC1387b) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        return AbstractC9005e.m38605w(interfaceC1387b).mo230b() instanceof InterfaceC2769c;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m9868n(InterfaceC1387b interfaceC1387b) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        return m9867m(interfaceC1387b) || AbstractC0989i.m3734h0(interfaceC1387b);
    }
}
