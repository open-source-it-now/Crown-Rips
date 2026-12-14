package p118J9;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: J9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1120o extends AbstractC1108c {

    /* JADX INFO: renamed from: a */
    private final Object f3590a;

    /* JADX INFO: renamed from: b */
    private final int f3591b;

    /* JADX INFO: renamed from: J9.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Iterator, InterfaceC9409a {

        /* JADX INFO: renamed from: a */
        private boolean f3592a = true;

        a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3592a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f3592a) {
                throw new NoSuchElementException();
            }
            this.f3592a = false;
            return C1120o.this.m4237f();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1120o(Object value, int i10) {
        super(null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f3590a = value;
        this.f3591b = i10;
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: a */
    public int mo4218a() {
        return 1;
    }

    @Override // p118J9.AbstractC1108c
    /* JADX INFO: renamed from: d */
    public void mo4219d(int i10, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: e */
    public final int m4236e() {
        return this.f3591b;
    }

    /* JADX INFO: renamed from: f */
    public final Object m4237f() {
        return this.f3590a;
    }

    @Override // p118J9.AbstractC1108c
    public Object get(int i10) {
        if (i10 == this.f3591b) {
            return this.f3590a;
        }
        return null;
    }

    @Override // p118J9.AbstractC1108c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }
}
