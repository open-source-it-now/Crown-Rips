package io.sentry;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7418f extends AbstractCollection implements Queue, Serializable {
    private static final long serialVersionUID = -8423413834657610406L;

    /* JADX INFO: renamed from: a */
    private transient Object[] f29098a;

    /* JADX INFO: renamed from: b */
    private transient int f29099b = 0;

    /* JADX INFO: renamed from: c */
    private transient int f29100c = 0;

    /* JADX INFO: renamed from: d */
    private transient boolean f29101d = false;

    /* JADX INFO: renamed from: e */
    private final int f29102e;

    /* JADX INFO: renamed from: io.sentry.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Iterator {

        /* JADX INFO: renamed from: a */
        private int f29103a;

        /* JADX INFO: renamed from: b */
        private int f29104b = -1;

        /* JADX INFO: renamed from: c */
        private boolean f29105c;

        a() {
            this.f29103a = C7418f.this.f29099b;
            this.f29105c = C7418f.this.f29101d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29105c || this.f29103a != C7418f.this.f29100c;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f29105c = false;
            int i10 = this.f29103a;
            this.f29104b = i10;
            this.f29103a = C7418f.this.m32142n(i10);
            return C7418f.this.f29098a[this.f29104b];
        }

        @Override // java.util.Iterator
        public void remove() {
            int i10 = this.f29104b;
            if (i10 == -1) {
                throw new IllegalStateException();
            }
            if (i10 == C7418f.this.f29099b) {
                C7418f.this.remove();
                this.f29104b = -1;
                return;
            }
            int iM32142n = this.f29104b + 1;
            if (C7418f.this.f29099b >= this.f29104b || iM32142n >= C7418f.this.f29100c) {
                while (iM32142n != C7418f.this.f29100c) {
                    if (iM32142n >= C7418f.this.f29102e) {
                        C7418f.this.f29098a[iM32142n - 1] = C7418f.this.f29098a[0];
                        iM32142n = 0;
                    } else {
                        C7418f.this.f29098a[C7418f.this.m32141m(iM32142n)] = C7418f.this.f29098a[iM32142n];
                        iM32142n = C7418f.this.m32142n(iM32142n);
                    }
                }
            } else {
                System.arraycopy(C7418f.this.f29098a, iM32142n, C7418f.this.f29098a, this.f29104b, C7418f.this.f29100c - iM32142n);
            }
            this.f29104b = -1;
            C7418f c7418f = C7418f.this;
            c7418f.f29100c = c7418f.m32141m(c7418f.f29100c);
            C7418f.this.f29098a[C7418f.this.f29100c] = null;
            C7418f.this.f29101d = false;
            this.f29103a = C7418f.this.m32141m(this.f29103a);
        }
    }

    C7418f(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The size must be greater than 0");
        }
        Object[] objArr = new Object[i10];
        this.f29098a = objArr;
        this.f29102e = objArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public int m32141m(int i10) {
        int i11 = i10 - 1;
        return i11 < 0 ? this.f29102e - 1 : i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public int m32142n(int i10) {
        int i11 = i10 + 1;
        if (i11 >= this.f29102e) {
            return 0;
        }
        return i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f29098a = new Object[this.f29102e];
        int i10 = objectInputStream.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            this.f29098a[i11] = objectInputStream.readObject();
        }
        this.f29099b = 0;
        boolean z10 = i10 == this.f29102e;
        this.f29101d = z10;
        if (z10) {
            this.f29100c = 0;
        } else {
            this.f29100c = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Attempted to add null object to queue");
        }
        if (m32143r()) {
            remove();
        }
        Object[] objArr = this.f29098a;
        int i10 = this.f29100c;
        int i11 = i10 + 1;
        this.f29100c = i11;
        objArr[i10] = obj;
        if (i11 >= this.f29102e) {
            this.f29100c = 0;
        }
        if (this.f29100c == this.f29099b) {
            this.f29101d = true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f29101d = false;
        this.f29099b = 0;
        this.f29100c = 0;
        Arrays.fill(this.f29098a, (Object) null);
    }

    @Override // java.util.Queue
    public Object element() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        return peek();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        return add(obj);
    }

    @Override // java.util.Queue
    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return this.f29098a[this.f29099b];
    }

    @Override // java.util.Queue
    public Object poll() {
        if (isEmpty()) {
            return null;
        }
        return remove();
    }

    /* JADX INFO: renamed from: r */
    public boolean m32143r() {
        return size() == this.f29102e;
    }

    @Override // java.util.Queue
    public Object remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("queue is empty");
        }
        Object[] objArr = this.f29098a;
        int i10 = this.f29099b;
        Object obj = objArr[i10];
        if (obj != null) {
            int i11 = i10 + 1;
            this.f29099b = i11;
            objArr[i10] = null;
            if (i11 >= this.f29102e) {
                this.f29099b = 0;
            }
            this.f29101d = false;
        }
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int i10 = this.f29100c;
        int i11 = this.f29099b;
        if (i10 < i11) {
            return (this.f29102e - i11) + i10;
        }
        if (i10 != i11) {
            return i10 - i11;
        }
        if (this.f29101d) {
            return this.f29102e;
        }
        return 0;
    }
}
