package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8088f implements Sequence {

    /* JADX INFO: renamed from: a */
    private final Sequence f30825a;

    /* JADX INFO: renamed from: b */
    private final Function1 f30826b;

    /* JADX INFO: renamed from: c */
    private final Function1 f30827c;

    /* JADX INFO: renamed from: kotlin.sequences.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Iterator f30828a;

        /* JADX INFO: renamed from: b */
        private Iterator f30829b;

        /* JADX INFO: renamed from: c */
        private int f30830c;

        a() {
            this.f30828a = C8088f.this.f30825a.iterator();
        }

        /* JADX INFO: renamed from: d */
        private final boolean m34758d() {
            Iterator it = this.f30829b;
            if (it != null && it.hasNext()) {
                this.f30830c = 1;
                return true;
            }
            while (this.f30828a.hasNext()) {
                Iterator it2 = (Iterator) C8088f.this.f30827c.invoke(C8088f.this.f30826b.invoke(this.f30828a.next()));
                if (it2.hasNext()) {
                    this.f30829b = it2;
                    this.f30830c = 1;
                    return true;
                }
            }
            this.f30830c = 2;
            this.f30829b = null;
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f30830c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return m34758d();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f30830c;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !m34758d()) {
                throw new NoSuchElementException();
            }
            this.f30830c = 0;
            Iterator it = this.f30829b;
            Intrinsics.m34619d(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8088f(Sequence sequence, Function1 transformer, Function1 iterator) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f30825a = sequence;
        this.f30826b = transformer;
        this.f30827c = iterator;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
