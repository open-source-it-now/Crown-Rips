package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: kotlin.collections.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7960c implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private int f30680a;

    /* JADX INFO: renamed from: b */
    private Object f30681b;

    /* JADX INFO: renamed from: g */
    private final boolean m34379g() {
        this.f30680a = 3;
        mo4222d();
        return this.f30680a == 1;
    }

    /* JADX INFO: renamed from: d */
    protected abstract void mo4222d();

    /* JADX INFO: renamed from: e */
    protected final void m34380e() {
        this.f30680a = 2;
    }

    /* JADX INFO: renamed from: f */
    protected final void m34381f(Object obj) {
        this.f30681b = obj;
        this.f30680a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f30680a;
        if (i10 == 0) {
            return m34379g();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f30680a;
        if (i10 == 1) {
            this.f30680a = 0;
            return this.f30681b;
        }
        if (i10 == 2 || !m34379g()) {
            throw new NoSuchElementException();
        }
        this.f30680a = 0;
        return this.f30681b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
