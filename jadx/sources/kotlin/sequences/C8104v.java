package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8104v implements Sequence {

    /* JADX INFO: renamed from: a */
    private final Sequence f30857a;

    /* JADX INFO: renamed from: b */
    private final Function1 f30858b;

    /* JADX INFO: renamed from: kotlin.sequences.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Iterator f30859a;

        a() {
            this.f30859a = C8104v.this.f30857a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f30859a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return C8104v.this.f30858b.invoke(this.f30859a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8104v(Sequence sequence, Function1 transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f30857a = sequence;
        this.f30858b = transformer;
    }

    /* JADX INFO: renamed from: d */
    public final Sequence m34819d(Function1 iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return new C8088f(this.f30857a, this.f30858b, iterator);
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
