package p259V6;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: V6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2677e implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private final Iterator f9478a;

    /* JADX INFO: renamed from: b */
    private final Iterator f9479b;

    public C2677e(Iterator first, Iterator second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.f9478a = first;
        this.f9479b = second;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9478a.hasNext() || this.f9479b.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return this.f9478a.hasNext() ? this.f9478a.next() : this.f9479b.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
