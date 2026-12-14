package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8087e implements Sequence {

    /* JADX INFO: renamed from: a */
    private final Sequence f30818a;

    /* JADX INFO: renamed from: b */
    private final boolean f30819b;

    /* JADX INFO: renamed from: c */
    private final Function1 f30820c;

    /* JADX INFO: renamed from: kotlin.sequences.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Iterator f30821a;

        /* JADX INFO: renamed from: b */
        private int f30822b = -1;

        /* JADX INFO: renamed from: c */
        private Object f30823c;

        a() {
            this.f30821a = C8087e.this.f30818a.iterator();
        }

        /* JADX INFO: renamed from: d */
        private final void m34754d() {
            while (this.f30821a.hasNext()) {
                Object next = this.f30821a.next();
                if (((Boolean) C8087e.this.f30820c.invoke(next)).booleanValue() == C8087e.this.f30819b) {
                    this.f30823c = next;
                    this.f30822b = 1;
                    return;
                }
            }
            this.f30822b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f30822b == -1) {
                m34754d();
            }
            return this.f30822b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f30822b == -1) {
                m34754d();
            }
            if (this.f30822b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f30823c;
            this.f30823c = null;
            this.f30822b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8087e(Sequence sequence, boolean z10, Function1 predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f30818a = sequence;
        this.f30819b = z10;
        this.f30820c = predicate;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
