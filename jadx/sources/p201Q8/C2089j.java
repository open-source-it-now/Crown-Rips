package p201Q8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p624y9.InterfaceC9462w;

/* JADX INFO: renamed from: Q8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2089j implements InterfaceC9462w {

    /* JADX INFO: renamed from: b */
    public static final C2089j f7219b = new C2089j();

    private C2089j() {
    }

    @Override // p624y9.InterfaceC9462w
    /* JADX INFO: renamed from: a */
    public void mo8093a(InterfaceC1387b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    @Override // p624y9.InterfaceC9462w
    /* JADX INFO: renamed from: b */
    public void mo8094b(InterfaceC1393e descriptor, List unresolvedSuperClasses) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }
}
