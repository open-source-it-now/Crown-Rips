package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.jvm.internal.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8020b implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private final Object[] f30746a;

    /* JADX INFO: renamed from: b */
    private int f30747b;

    public C8020b(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f30746a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30747b < this.f30746a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f30746a;
            int i10 = this.f30747b;
            this.f30747b = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f30747b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
