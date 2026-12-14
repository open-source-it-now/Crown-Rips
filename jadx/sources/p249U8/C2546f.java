package p249U8;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1398g0;
import p359d9.AbstractC6049C;
import p449k9.C7922f;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: U8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2546f extends AbstractC2539U {

    /* JADX INFO: renamed from: o */
    public static final C2546f f9105o = new C2546f();

    private C2546f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m9931l(InterfaceC1398g0 interfaceC1398g0, InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AbstractC2539U.f9057a.m9887j().containsKey(AbstractC6049C.m25628d(interfaceC1398g0));
    }

    /* JADX INFO: renamed from: j */
    public final C7922f m9932j(InterfaceC1398g0 functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        Map mapM9887j = AbstractC2539U.f9057a.m9887j();
        String strM25628d = AbstractC6049C.m25628d(functionDescriptor);
        if (strM25628d == null) {
            return null;
        }
        return (C7922f) mapM9887j.get(strM25628d);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9933k(InterfaceC1398g0 functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return AbstractC0989i.m3734h0(functionDescriptor) && AbstractC9005e.m38591i(functionDescriptor, false, new C2545e(functionDescriptor), 1, null) != null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m9934m(InterfaceC1398g0 interfaceC1398g0) {
        Intrinsics.checkNotNullParameter(interfaceC1398g0, "<this>");
        return Intrinsics.m34617b(interfaceC1398g0.getName().m34183b(), "removeAt") && Intrinsics.m34617b(AbstractC6049C.m25628d(interfaceC1398g0), AbstractC2539U.f9057a.m9885h().m9893d());
    }
}
