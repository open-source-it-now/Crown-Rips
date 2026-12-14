package p359d9;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1393e;

/* JADX INFO: renamed from: d9.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6054H implements InterfaceC6053G {

    /* JADX INFO: renamed from: a */
    public static final C6054H f22911a = new C6054H();

    private C6054H() {
    }

    @Override // p359d9.InterfaceC6053G
    /* JADX INFO: renamed from: a */
    public void mo25646a(AbstractC0367S kotlinType, InterfaceC1393e descriptor) {
        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // p359d9.InterfaceC6053G
    /* JADX INFO: renamed from: b */
    public AbstractC0367S mo25647b(Collection types) {
        Intrinsics.checkNotNullParameter(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + CollectionsKt.m34297s0(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // p359d9.InterfaceC6053G
    /* JADX INFO: renamed from: c */
    public AbstractC0367S mo25648c(AbstractC0367S kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
        return null;
    }

    @Override // p359d9.InterfaceC6053G
    /* JADX INFO: renamed from: d */
    public String mo25649d(InterfaceC1393e classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p359d9.InterfaceC6053G
    /* JADX INFO: renamed from: e */
    public String mo25650e(InterfaceC1393e classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // p359d9.InterfaceC6053G
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC6075s mo25651f(InterfaceC1393e classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        return null;
    }
}
