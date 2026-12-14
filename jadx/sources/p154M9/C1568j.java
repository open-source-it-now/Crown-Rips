package p154M9;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: M9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1568j extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a */
    private int f5250a;

    /* JADX INFO: renamed from: b */
    private Object f5251b;

    /* JADX INFO: renamed from: M9.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements Iterator {

        /* JADX INFO: renamed from: a */
        private static final b f5252a = new b();

        private b() {
        }

        /* JADX INFO: renamed from: b */
        public static b m5887b() {
            return f5252a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: M9.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends d {

        /* JADX INFO: renamed from: b */
        private final int f5253b;

        public c() {
            super();
            this.f5253b = ((AbstractList) C1568j.this).modCount;
        }

        @Override // p154M9.C1568j.d
        /* JADX INFO: renamed from: b */
        protected void mo5888b() {
            if (((AbstractList) C1568j.this).modCount == this.f5253b) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) C1568j.this).modCount + "; expected: " + this.f5253b);
        }

        @Override // p154M9.C1568j.d
        /* JADX INFO: renamed from: c */
        protected Object mo5889c() {
            return C1568j.this.f5251b;
        }

        @Override // java.util.Iterator
        public void remove() {
            mo5888b();
            C1568j.this.clear();
        }
    }

    /* JADX INFO: renamed from: M9.j$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class d implements Iterator {

        /* JADX INFO: renamed from: a */
        private boolean f5255a;

        private d() {
        }

        /* JADX INFO: renamed from: b */
        protected abstract void mo5888b();

        /* JADX INFO: renamed from: c */
        protected abstract Object mo5889c();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f5255a;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f5255a) {
                throw new NoSuchElementException();
            }
            this.f5255a = true;
            mo5888b();
            return mo5889c();
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m5882a(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int i10 = this.f5250a;
        if (i10 == 0) {
            this.f5251b = obj;
        } else if (i10 == 1) {
            this.f5251b = new Object[]{this.f5251b, obj};
        } else {
            Object[] objArr = (Object[]) this.f5251b;
            int length = objArr.length;
            if (i10 >= length) {
                int i11 = ((length * 3) / 2) + 1;
                int i12 = i10 + 1;
                if (i11 < i12) {
                    i11 = i12;
                }
                Object[] objArr2 = new Object[i11];
                this.f5251b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f5250a] = obj;
        }
        this.f5250a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f5251b = null;
        this.f5250a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f5250a)) {
            return i11 == 1 ? this.f5251b : ((Object[]) this.f5251b)[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f5250a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        int i10 = this.f5250a;
        if (i10 == 0) {
            b bVarM5887b = b.m5887b();
            if (bVarM5887b == null) {
                m5882a(2);
            }
            return bVarM5887b;
        }
        if (i10 == 1) {
            return new c();
        }
        Iterator it = super.iterator();
        if (it == null) {
            m5882a(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        int i11;
        Object obj;
        if (i10 < 0 || i10 >= (i11 = this.f5250a)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f5250a);
        }
        if (i11 == 1) {
            obj = this.f5251b;
            this.f5251b = null;
        } else {
            Object[] objArr = (Object[]) this.f5251b;
            Object obj2 = objArr[i10];
            if (i11 == 2) {
                this.f5251b = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f5250a - 1] = null;
            }
            obj = obj2;
        }
        this.f5250a--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f5250a)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f5250a);
        }
        if (i11 == 1) {
            Object obj2 = this.f5251b;
            this.f5251b = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f5251b;
        Object obj3 = objArr[i10];
        objArr[i10] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f5250a;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        int i10 = this.f5250a;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f5251b, 0, i10, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            m5882a(4);
        }
        int length = objArr.length;
        int i10 = this.f5250a;
        if (i10 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f5251b;
                return objArr2;
            }
            objArr[0] = this.f5251b;
        } else {
            if (length < i10) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f5251b, i10, objArr.getClass());
                if (objArrCopyOf == null) {
                    m5882a(6);
                }
                return objArrCopyOf;
            }
            if (i10 != 0) {
                System.arraycopy(this.f5251b, 0, objArr, 0, i10);
            }
        }
        int i11 = this.f5250a;
        if (length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f5250a)) {
            if (i11 == 0) {
                this.f5251b = obj;
            } else if (i11 == 1 && i10 == 0) {
                this.f5251b = new Object[]{obj, this.f5251b};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.f5251b;
                } else {
                    Object[] objArr2 = (Object[]) this.f5251b;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f5250a - i10);
                }
                objArr[i10] = obj;
                this.f5251b = objArr;
            }
            this.f5250a++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f5250a);
    }
}
