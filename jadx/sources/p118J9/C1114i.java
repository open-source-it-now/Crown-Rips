package p118J9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: J9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1114i extends AbstractC1108c {

    /* JADX INFO: renamed from: a */
    public static final C1114i f3581a = new C1114i();

    /* JADX INFO: renamed from: J9.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {
        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private C1114i() {
        super(null);
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: a */
    public int mo4218a() {
        return 0;
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Void get(int i10) {
        return null;
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo4219d(int i10, Void value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    @Override // p118J9.AbstractC1108c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }
}
