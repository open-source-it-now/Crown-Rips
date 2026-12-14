package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p449k9.C7918b;
import p624y9.C9448i;
import p624y9.InterfaceC9449j;

/* JADX INFO: renamed from: d9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6071o implements InterfaceC9449j {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6078v f22995a;

    /* JADX INFO: renamed from: b */
    private final C6070n f22996b;

    public C6071o(InterfaceC6078v kotlinClassFinder, C6070n deserializedDescriptorResolver) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        this.f22995a = kotlinClassFinder;
        this.f22996b = deserializedDescriptorResolver;
    }

    @Override // p624y9.InterfaceC9449j
    /* JADX INFO: renamed from: a */
    public C9448i mo25763a(C7918b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC6080x interfaceC6080xM25804b = AbstractC6079w.m25804b(this.f22995a, classId, this.f22996b.m25757f().m40192g().mo40214g());
        if (interfaceC6080xM25804b == null) {
            return null;
        }
        Intrinsics.m34617b(interfaceC6080xM25804b.mo8084g(), classId);
        return this.f22996b.m25758l(interfaceC6080xM25804b);
    }
}
