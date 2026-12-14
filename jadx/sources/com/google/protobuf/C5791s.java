package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5791s extends AbstractC5772c implements InterfaceC5792t, RandomAccess {

    /* JADX INFO: renamed from: c */
    private static final C5791s f22396c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC5792t f22397d;

    /* JADX INFO: renamed from: b */
    private final List f22398b;

    static {
        C5791s c5791s = new C5791s(false);
        f22396c = c5791s;
        f22397d = c5791s;
    }

    private C5791s(boolean z10) {
        super(z10);
        this.f22398b = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: d */
    private static String m24977d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC5776e ? ((AbstractC5776e) obj).m24813z() : AbstractC5789q.m24962i((byte[]) obj);
    }

    @Override // com.google.protobuf.AbstractC5772c, com.google.protobuf.AbstractC5789q.b
    /* JADX INFO: renamed from: B */
    public /* bridge */ /* synthetic */ boolean mo24686B() {
        return super.mo24686B();
    }

    @Override // com.google.protobuf.InterfaceC5792t
    /* JADX INFO: renamed from: U */
    public void mo24677U(AbstractC5776e abstractC5776e) {
        m24687a();
        this.f22398b.add(abstractC5776e);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        m24687a();
        this.f22398b.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m24687a();
        this.f22398b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f22398b.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC5776e) {
            AbstractC5776e abstractC5776e = (AbstractC5776e) obj;
            String strM24813z = abstractC5776e.m24813z();
            if (abstractC5776e.mo24805m()) {
                this.f22398b.set(i10, strM24813z);
            }
            return strM24813z;
        }
        byte[] bArr = (byte[]) obj;
        String strM24962i = AbstractC5789q.m24962i(bArr);
        if (AbstractC5789q.m24960g(bArr)) {
            this.f22398b.set(i10, strM24962i);
        }
        return strM24962i;
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.AbstractC5789q.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C5791s mo24573j(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f22398b);
        return new C5791s(arrayList);
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        m24687a();
        Object objRemove = this.f22398b.remove(i10);
        ((AbstractList) this).modCount++;
        return m24977d(objRemove);
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        m24687a();
        return m24977d(this.f22398b.set(i10, str));
    }

    @Override // com.google.protobuf.InterfaceC5792t
    /* JADX INFO: renamed from: o */
    public List mo24679o() {
        return Collections.unmodifiableList(this.f22398b);
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f22398b.size();
    }

    @Override // com.google.protobuf.InterfaceC5792t
    /* JADX INFO: renamed from: v */
    public InterfaceC5792t mo24680v() {
        return mo24686B() ? new C5771b0(this) : this;
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        m24687a();
        if (collection instanceof InterfaceC5792t) {
            collection = ((InterfaceC5792t) collection).mo24679o();
        }
        boolean zAddAll = this.f22398b.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.protobuf.AbstractC5772c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C5791s(int i10) {
        this(new ArrayList(i10));
    }

    private C5791s(ArrayList arrayList) {
        this.f22398b = arrayList;
    }
}
