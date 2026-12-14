package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5757O extends AbstractC5772c implements RandomAccess {

    /* JADX INFO: renamed from: d */
    private static final C5757O f22234d = new C5757O(new Object[0], 0, false);

    /* JADX INFO: renamed from: b */
    private Object[] f22235b;

    /* JADX INFO: renamed from: c */
    private int f22236c;

    private C5757O(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f22235b = objArr;
        this.f22236c = i10;
    }

    /* JADX INFO: renamed from: b */
    private static Object[] m24568b(int i10) {
        return new Object[i10];
    }

    /* JADX INFO: renamed from: d */
    public static C5757O m24569d() {
        return f22234d;
    }

    /* JADX INFO: renamed from: e */
    private void m24570e(int i10) {
        if (i10 < 0 || i10 >= this.f22236c) {
            throw new IndexOutOfBoundsException(m24571f(i10));
        }
    }

    /* JADX INFO: renamed from: f */
    private String m24571f(int i10) {
        return "Index:" + i10 + ", Size:" + this.f22236c;
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m24687a();
        int i10 = this.f22236c;
        Object[] objArr = this.f22235b;
        if (i10 == objArr.length) {
            this.f22235b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f22235b;
        int i11 = this.f22236c;
        this.f22236c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.AbstractC5789q.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C5757O mo24573j(int i10) {
        if (i10 >= this.f22236c) {
            return new C5757O(Arrays.copyOf(this.f22235b, i10), this.f22236c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        m24570e(i10);
        return this.f22235b[i10];
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        m24687a();
        m24570e(i10);
        Object[] objArr = this.f22235b;
        Object obj = objArr[i10];
        int i11 = this.f22236c;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f22236c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        m24687a();
        m24570e(i10);
        Object[] objArr = this.f22235b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f22236c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int i11;
        m24687a();
        if (i10 >= 0 && i10 <= (i11 = this.f22236c)) {
            Object[] objArr = this.f22235b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArrM24568b = m24568b(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f22235b, 0, objArrM24568b, 0, i10);
                System.arraycopy(this.f22235b, i10, objArrM24568b, i10 + 1, this.f22236c - i10);
                this.f22235b = objArrM24568b;
            }
            this.f22235b[i10] = obj;
            this.f22236c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m24571f(i10));
    }
}
