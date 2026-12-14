package p249U8;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1434z;
import p359d9.AbstractC6049C;
import p449k9.C7922f;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: U8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2549i extends AbstractC2539U {

    /* JADX INFO: renamed from: o */
    public static final C2549i f9108o = new C2549i();

    private C2549i() {
    }

    /* JADX INFO: renamed from: k */
    private final boolean m9937k(InterfaceC1387b interfaceC1387b) {
        return CollectionsKt.m34271Y(AbstractC2539U.f9057a.m9882e(), AbstractC6049C.m25628d(interfaceC1387b));
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC1434z m9938l(InterfaceC1434z functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        C2549i c2549i = f9108o;
        C7922f name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (c2549i.m9942n(name)) {
            return (InterfaceC1434z) AbstractC9005e.m38591i(functionDescriptor, false, C2547g.f9106a, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m9939m(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f9108o.m9937k(it);
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC2539U.b m9940o(InterfaceC1387b interfaceC1387b) {
        InterfaceC1387b interfaceC1387bM38591i;
        String strM25628d;
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        AbstractC2539U.a aVar = AbstractC2539U.f9057a;
        if (!aVar.m9881d().contains(interfaceC1387b.getName()) || (interfaceC1387bM38591i = AbstractC9005e.m38591i(interfaceC1387b, false, C2548h.f9107a, 1, null)) == null || (strM25628d = AbstractC6049C.m25628d(interfaceC1387bM38591i)) == null) {
            return null;
        }
        return aVar.m9889l(strM25628d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m9941p(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it instanceof InterfaceC1434z) && f9108o.m9937k(it);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m9942n(C7922f c7922f) {
        Intrinsics.checkNotNullParameter(c7922f, "<this>");
        return AbstractC2539U.f9057a.m9881d().contains(c7922f);
    }
}
