package io.sentry.cache.tape;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: io.sentry.cache.tape.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7382b extends AbstractC7383c {

    /* JADX INFO: renamed from: a */
    private final C7384d f29007a;

    /* JADX INFO: renamed from: b */
    private final a f29008b = new a();

    /* JADX INFO: renamed from: c */
    final AbstractC7383c.a f29009c;

    /* JADX INFO: renamed from: io.sentry.cache.tape.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends ByteArrayOutputStream {
        a() {
        }

        /* JADX INFO: renamed from: c */
        byte[] m31975c() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    /* JADX INFO: renamed from: io.sentry.cache.tape.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements Iterator {

        /* JADX INFO: renamed from: a */
        final Iterator f29010a;

        b(Iterator it) {
            this.f29010a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29010a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            try {
                return C7382b.this.f29009c.mo31970b((byte[]) this.f29010a.next());
            } catch (IOException e10) {
                throw ((Error) C7384d.m31996k1(e10));
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f29010a.remove();
        }
    }

    C7382b(C7384d c7384d, AbstractC7383c.a aVar) {
        this.f29007a = c7384d;
        this.f29009c = aVar;
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    public void clear() throws IOException {
        this.f29007a.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f29007a.close();
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    /* JADX INFO: renamed from: g */
    public void mo31973g(Object obj) throws IOException {
        this.f29008b.reset();
        this.f29009c.mo31969a(obj, this.f29008b);
        this.f29007a.m31998A(this.f29008b.m31975c(), 0, this.f29008b.size());
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b(this.f29007a.iterator());
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    /* JADX INFO: renamed from: m1 */
    public void mo31974m1(int i10) throws IOException {
        this.f29007a.m32001O1(i10);
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    public int size() {
        return this.f29007a.size();
    }

    public String toString() {
        return "FileObjectQueue{queueFile=" + this.f29007a + '}';
    }
}
