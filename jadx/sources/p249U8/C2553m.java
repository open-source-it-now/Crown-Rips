package p249U8;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1387b;
import p449k9.C7922f;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: U8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2553m {

    /* JADX INFO: renamed from: a */
    public static final C2553m f9116a = new C2553m();

    private C2553m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m9952c(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f9116a.m9955d(it);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m9953e(InterfaceC1387b interfaceC1387b) {
        if (CollectionsKt.m34271Y(C2550j.f9109a.m9945c(), AbstractC9005e.m38593k(interfaceC1387b)) && interfaceC1387b.mo2278h().isEmpty()) {
            return true;
        }
        if (!AbstractC0989i.m3734h0(interfaceC1387b)) {
            return false;
        }
        Collection<InterfaceC1387b> collectionMo2275e = interfaceC1387b.mo2275e();
        Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
        if (collectionMo2275e.isEmpty()) {
            return false;
        }
        for (InterfaceC1387b interfaceC1387b2 : collectionMo2275e) {
            C2553m c2553m = f9116a;
            Intrinsics.m34619d(interfaceC1387b2);
            if (c2553m.m9955d(interfaceC1387b2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final String m9954b(InterfaceC1387b interfaceC1387b) {
        C7922f c7922f;
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        AbstractC0989i.m3734h0(interfaceC1387b);
        InterfaceC1387b interfaceC1387bM38591i = AbstractC9005e.m38591i(AbstractC9005e.m38605w(interfaceC1387b), false, C2552l.f9115a, 1, null);
        if (interfaceC1387bM38591i == null || (c7922f = (C7922f) C2550j.f9109a.m9943a().get(AbstractC9005e.m38597o(interfaceC1387bM38591i))) == null) {
            return null;
        }
        return c7922f.m34183b();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9955d(InterfaceC1387b callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        if (C2550j.f9109a.m9946d().contains(callableMemberDescriptor.getName())) {
            return m9953e(callableMemberDescriptor);
        }
        return false;
    }
}
