package com.google.common.collect;

import java.util.NoSuchElementException;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5438a extends AbstractC5437G {

    /* JADX INFO: renamed from: a */
    private final int f21633a;

    /* JADX INFO: renamed from: b */
    private int f21634b;

    protected AbstractC5438a(int i10, int i11) {
        AbstractC8985n.m38507m(i11, i10);
        this.f21633a = i10;
        this.f21634b = i11;
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo23902b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21634b < this.f21633a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21634b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f21634b;
        this.f21634b = i10 + 1;
        return mo23902b(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21634b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f21634b - 1;
        this.f21634b = i10;
        return mo23902b(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21634b - 1;
    }
}
