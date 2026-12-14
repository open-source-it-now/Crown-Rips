package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.collections.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7940H implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private final Iterator f30649a;

    /* JADX INFO: renamed from: b */
    private int f30650b;

    public C7940H(Iterator iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f30649a = iterator;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final IndexedValue next() {
        int i10 = this.f30650b;
        this.f30650b = i10 + 1;
        if (i10 < 0) {
            C7976s.m34537w();
        }
        return new IndexedValue(i10, this.f30649a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30649a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
