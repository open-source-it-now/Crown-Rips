package p573u8;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: u8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C9160o implements Sequence {

    /* JADX INFO: renamed from: a */
    private final BufferedReader f34397a;

    /* JADX INFO: renamed from: u8.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private String f34398a;

        /* JADX INFO: renamed from: b */
        private boolean f34399b;

        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f34398a;
            this.f34398a = null;
            Intrinsics.m34619d(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f34398a == null && !this.f34399b) {
                String line = C9160o.this.f34397a.readLine();
                this.f34398a = line;
                if (line == null) {
                    this.f34399b = true;
                }
            }
            return this.f34398a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C9160o(BufferedReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f34397a = reader;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator iterator() {
        return new a();
    }
}
