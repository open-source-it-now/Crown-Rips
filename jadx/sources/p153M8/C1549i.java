package p153M8;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;

/* JADX INFO: renamed from: M8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1549i implements InterfaceC1548h {

    /* JADX INFO: renamed from: a */
    private final List f5153a;

    public C1549i(List annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.f5153a = annotations;
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: C0 */
    public boolean mo188C0(C7919c c7919c) {
        return InterfaceC1548h.b.m5839b(this, c7919c);
    }

    @Override // p153M8.InterfaceC1548h
    /* JADX INFO: renamed from: c */
    public InterfaceC1543c mo189c(C7919c c7919c) {
        return InterfaceC1548h.b.m5838a(this, c7919c);
    }

    @Override // p153M8.InterfaceC1548h
    public boolean isEmpty() {
        return this.f5153a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f5153a.iterator();
    }

    public String toString() {
        return this.f5153a.toString();
    }
}
