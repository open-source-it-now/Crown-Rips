package p347c9;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;

/* JADX INFO: renamed from: c9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C4124f implements InterfaceC1548h {

    /* JADX INFO: renamed from: a */
    private final C7919c f16844a;

    public C4124f(C7919c fqNameToMatch) {
        Intrinsics.checkNotNullParameter(fqNameToMatch, "fqNameToMatch");
        this.f16844a = fqNameToMatch;
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: C0 */
    public boolean mo188C0(C7919c c7919c) {
        return InterfaceC1548h.b.m5839b(this, c7919c);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C4122e mo189c(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (Intrinsics.m34617b(fqName, this.f16844a)) {
            return C4122e.f16842a;
        }
        return null;
    }

    @Override // p153M8.InterfaceC1548h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return CollectionsKt.m34527m().iterator();
    }
}
