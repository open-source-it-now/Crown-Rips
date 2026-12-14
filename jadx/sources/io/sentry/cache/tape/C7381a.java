package io.sentry.cache.tape;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.sentry.cache.tape.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7381a extends AbstractC7383c {

    /* JADX INFO: renamed from: io.sentry.cache.tape.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements Iterator {
        private b() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException("No elements in EmptyIterator!");
        }
    }

    C7381a() {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b();
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    public int size() {
        return 0;
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    /* JADX INFO: renamed from: g */
    public void mo31973g(Object obj) {
    }

    @Override // io.sentry.cache.tape.AbstractC7383c
    /* JADX INFO: renamed from: m1 */
    public void mo31974m1(int i10) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
