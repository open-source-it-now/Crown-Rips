package p259V6;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: V6.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2684l implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private final Iterator f9485a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2683k f9486b;

    /* JADX INFO: renamed from: c */
    private Object f9487c;

    public C2684l(Iterator iterator, InterfaceC2683k filter) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.f9485a = iterator;
        this.f9486b = filter;
        m10385d();
    }

    /* JADX INFO: renamed from: d */
    private final void m10385d() {
        while (this.f9485a.hasNext()) {
            Object next = this.f9485a.next();
            this.f9487c = next;
            if (this.f9486b.apply(next)) {
                return;
            }
        }
        this.f9487c = null;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9487c != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        Object obj = this.f9487c;
        Intrinsics.m34619d(obj);
        m10385d();
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
