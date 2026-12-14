package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;

/* JADX INFO: renamed from: kotlin.collections.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7952U extends AbstractC7961d implements RandomAccess {

    /* JADX INFO: renamed from: b */
    private final Object[] f30659b;

    /* JADX INFO: renamed from: c */
    private final int f30660c;

    /* JADX INFO: renamed from: d */
    private int f30661d;

    /* JADX INFO: renamed from: e */
    private int f30662e;

    /* JADX INFO: renamed from: kotlin.collections.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7960c {

        /* JADX INFO: renamed from: c */
        private int f30663c;

        /* JADX INFO: renamed from: d */
        private int f30664d;

        a() {
            this.f30663c = C7952U.this.size();
            this.f30664d = C7952U.this.f30661d;
        }

        @Override // kotlin.collections.AbstractC7960c
        /* JADX INFO: renamed from: d */
        protected void mo4222d() {
            if (this.f30663c == 0) {
                m34380e();
                return;
            }
            m34381f(C7952U.this.f30659b[this.f30664d]);
            this.f30664d = (this.f30664d + 1) % C7952U.this.f30660c;
            this.f30663c--;
        }
    }

    public C7952U(Object[] buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f30659b = buffer;
        if (i10 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i10).toString());
        }
        if (i10 <= buffer.length) {
            this.f30660c = buffer.length;
            this.f30662e = i10;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i10 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    @Override // kotlin.collections.AbstractC7959b
    /* JADX INFO: renamed from: d */
    public int mo34352d() {
        return this.f30662e;
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.List
    public Object get(int i10) {
        AbstractC7961d.f30682a.m34383b(i10, size());
        return this.f30659b[(this.f30661d + i10) % this.f30660c];
    }

    @Override // kotlin.collections.AbstractC7961d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: k */
    public final void m34356k(Object obj) {
        if (m34358m()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.f30659b[(this.f30661d + size()) % this.f30660c] = obj;
        this.f30662e = size() + 1;
    }

    /* JADX INFO: renamed from: l */
    public final C7952U m34357l(int i10) {
        Object[] array;
        int i11 = this.f30660c;
        int iG = AbstractC8056f.m34712g(i11 + (i11 >> 1) + 1, i10);
        if (this.f30661d == 0) {
            array = Arrays.copyOf(this.f30659b, iG);
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iG]);
        }
        return new C7952U(array, size());
    }

    /* JADX INFO: renamed from: m */
    public final boolean m34358m() {
        return size() == this.f30660c;
    }

    /* JADX INFO: renamed from: n */
    public final void m34359n(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i10).toString());
        }
        if (i10 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i10 + ", size = " + size()).toString());
        }
        if (i10 > 0) {
            int i11 = this.f30661d;
            int i12 = (i11 + i10) % this.f30660c;
            if (i11 > i12) {
                C7970m.m34420p(this.f30659b, null, i11, this.f30660c);
                C7970m.m34420p(this.f30659b, null, 0, i12);
            } else {
                C7970m.m34420p(this.f30659b, null, i11, i12);
            }
            this.f30661d = i12;
            this.f30662e = size() - i10;
        }
    }

    @Override // kotlin.collections.AbstractC7959b, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = Arrays.copyOf(array, size());
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        }
        int size = size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = this.f30661d; i11 < size && i12 < this.f30660c; i12++) {
            array[i11] = this.f30659b[i12];
            i11++;
        }
        while (i11 < size) {
            array[i11] = this.f30659b[i10];
            i11++;
            i10++;
        }
        return C7975r.m34521g(size, array);
    }

    public C7952U(int i10) {
        this(new Object[i10], 0);
    }

    @Override // kotlin.collections.AbstractC7959b, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
