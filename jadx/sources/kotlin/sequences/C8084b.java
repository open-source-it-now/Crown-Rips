package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8084b implements Sequence, InterfaceC8085c {

    /* JADX INFO: renamed from: a */
    private final Sequence f30813a;

    /* JADX INFO: renamed from: b */
    private final int f30814b;

    /* JADX INFO: renamed from: kotlin.sequences.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Iterator f30815a;

        /* JADX INFO: renamed from: b */
        private int f30816b;

        a(C8084b c8084b) {
            this.f30815a = c8084b.f30813a.iterator();
            this.f30816b = c8084b.f30814b;
        }

        /* JADX INFO: renamed from: d */
        private final void m34749d() {
            while (this.f30816b > 0 && this.f30815a.hasNext()) {
                this.f30815a.next();
                this.f30816b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m34749d();
            return this.f30815a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            m34749d();
            return this.f30815a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8084b(Sequence sequence, int i10) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f30813a = sequence;
        this.f30814b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // kotlin.sequences.InterfaceC8085c
    /* JADX INFO: renamed from: a */
    public Sequence mo34748a(int i10) {
        int i11 = this.f30814b + i10;
        return i11 < 0 ? new C8084b(this, i10) : new C8084b(this.f30813a, i11);
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a(this);
    }
}
