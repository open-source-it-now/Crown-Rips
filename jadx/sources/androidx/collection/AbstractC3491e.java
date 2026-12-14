package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: androidx.collection.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3491e implements Iterator, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private int f13009a;

    /* JADX INFO: renamed from: b */
    private int f13010b;

    /* JADX INFO: renamed from: c */
    private boolean f13011c;

    public AbstractC3491e(int i10) {
        this.f13009a = i10;
    }

    /* JADX INFO: renamed from: d */
    protected abstract Object mo14123d(int i10);

    /* JADX INFO: renamed from: e */
    protected abstract void mo14124e(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f13010b < this.f13009a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objMo14123d = mo14123d(this.f13010b);
        this.f13010b++;
        this.f13011c = true;
        return objMo14123d;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f13011c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f13010b - 1;
        this.f13010b = i10;
        mo14124e(i10);
        this.f13009a--;
        this.f13011c = false;
    }
}
