package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.sequences.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8103u implements Sequence {

    /* JADX INFO: renamed from: a */
    private final Sequence f30851a;

    /* JADX INFO: renamed from: b */
    private final Function1 f30852b;

    /* JADX INFO: renamed from: kotlin.sequences.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private final Iterator f30853a;

        /* JADX INFO: renamed from: b */
        private int f30854b = -1;

        /* JADX INFO: renamed from: c */
        private Object f30855c;

        a() {
            this.f30853a = C8103u.this.f30851a.iterator();
        }

        /* JADX INFO: renamed from: d */
        private final void m34816d() {
            if (this.f30853a.hasNext()) {
                Object next = this.f30853a.next();
                if (((Boolean) C8103u.this.f30852b.invoke(next)).booleanValue()) {
                    this.f30854b = 1;
                    this.f30855c = next;
                    return;
                }
            }
            this.f30854b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f30854b == -1) {
                m34816d();
            }
            return this.f30854b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f30854b == -1) {
                m34816d();
            }
            if (this.f30854b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f30855c;
            this.f30855c = null;
            this.f30854b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8103u(Sequence sequence, Function1 predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f30851a = sequence;
        this.f30852b = predicate;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
