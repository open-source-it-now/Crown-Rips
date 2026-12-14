package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3599V extends AbstractC3608c implements RandomAccess {

    /* JADX INFO: renamed from: d */
    private static final C3599V f14124d = new C3599V(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    private Object[] f14125b;

    /* JADX INFO: renamed from: c */
    private int f14126c;

    private C3599V(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f14125b = objArr;
        this.f14126c = i10;
    }

    /* JADX INFO: renamed from: b */
    private static Object[] m14932b(int i10) {
        return new Object[i10];
    }

    /* JADX INFO: renamed from: d */
    public static C3599V m14933d() {
        return f14124d;
    }

    /* JADX INFO: renamed from: e */
    private void m14934e(int i10) {
        if (i10 < 0 || i10 >= this.f14126c) {
            throw new IndexOutOfBoundsException(m14935f(i10));
        }
    }

    /* JADX INFO: renamed from: f */
    private String m14935f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f14126c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m15070a();
        int i10 = this.f14126c;
        Object[] objArr = this.f14125b;
        if (i10 == objArr.length) {
            this.f14125b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f14125b;
        int i11 = this.f14126c;
        this.f14126c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3636u.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C3599V mo14937j(int i10) {
        if (i10 >= this.f14126c) {
            return new C3599V(Arrays.copyOf(this.f14125b, i10), this.f14126c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        m14934e(i10);
        return this.f14125b[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3608c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        m15070a();
        m14934e(i10);
        Object[] objArr = this.f14125b;
        Object obj = objArr[i10];
        int i11 = this.f14126c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f14126c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        m15070a();
        m14934e(i10);
        Object[] objArr = this.f14125b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f14126c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        m15070a();
        if (i10 >= 0 && i10 <= (i11 = this.f14126c)) {
            Object[] objArr = this.f14125b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrM14932b = m14932b(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f14125b, 0, objArrM14932b, 0, i10);
                System.arraycopy(this.f14125b, i10, objArrM14932b, i10 + 1, this.f14126c - i10);
                this.f14125b = objArrM14932b;
            }
            this.f14125b[i10] = obj;
            this.f14126c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m14935f(i10));
    }
}
