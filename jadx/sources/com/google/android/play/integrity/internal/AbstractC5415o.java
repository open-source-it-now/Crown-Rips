package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5415o extends AbstractC5424x {

    /* JADX INFO: renamed from: a */
    private final int f21613a;

    /* JADX INFO: renamed from: b */
    private int f21614b;

    protected AbstractC5415o(int i10, int i11) {
        AbstractC5413m.m23873b(i11, i10, FirebaseAnalytics.Param.INDEX);
        this.f21613a = i10;
        this.f21614b = i11;
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo23877b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f21614b < this.f21613a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f21614b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f21614b;
        this.f21614b = i10 + 1;
        return mo23877b(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f21614b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f21614b - 1;
        this.f21614b = i10;
        return mo23877b(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f21614b - 1;
    }
}
