package p153M8;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p449k9.C7919c;

/* JADX INFO: renamed from: M8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1555o implements InterfaceC1548h {

    /* JADX INFO: renamed from: a */
    private final List f5162a;

    public C1555o(List delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.f5162a = delegates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC1543c m5845e(C7919c c7919c, InterfaceC1548h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo189c(c7919c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Sequence m5846f(InterfaceC1548h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m34269X(it);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: C0 */
    public boolean mo188C0(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator it = CollectionsKt.m34269X(this.f5162a).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1548h) it.next()).mo188C0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: c */
    public InterfaceC1543c mo189c(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return (InterfaceC1543c) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(this.f5162a), new C1553m(fqName)));
    }

    @Override // p153M8.InterfaceC1548h
    public boolean isEmpty() {
        List list = this.f5162a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC1548h) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return AbstractC8092j.m34789C(CollectionsKt.m34269X(this.f5162a), C1554n.f5161a).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1555o(InterfaceC1548h... delegates) {
        this(AbstractC7967j.m34449I0(delegates));
        Intrinsics.checkNotNullParameter(delegates, "delegates");
    }
}
