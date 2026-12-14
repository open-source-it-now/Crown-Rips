package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5462y extends AbstractC5448k {

    /* JADX INFO: renamed from: n */
    private static final Object[] f21699n;

    /* JADX INFO: renamed from: o */
    static final C5462y f21700o;

    /* JADX INFO: renamed from: c */
    final transient Object[] f21701c;

    /* JADX INFO: renamed from: d */
    private final transient int f21702d;

    /* JADX INFO: renamed from: e */
    final transient Object[] f21703e;

    /* JADX INFO: renamed from: f */
    private final transient int f21704f;

    /* JADX INFO: renamed from: i */
    private final transient int f21705i;

    static {
        Object[] objArr = new Object[0];
        f21699n = objArr;
        f21700o = new C5462y(objArr, 0, objArr, 0, 0);
    }

    C5462y(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f21701c = objArr;
        this.f21702d = i10;
        this.f21703e = objArr2;
        this.f21704f = i11;
        this.f21705i = i12;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: b */
    int mo23897b(Object[] objArr, int i10) {
        System.arraycopy(this.f21701c, 0, objArr, i10, this.f21705i);
        return i10 + this.f21705i;
    }

    @Override // com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object[] objArr = this.f21703e;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM23909b = AbstractC5444g.m23909b(obj);
        while (true) {
            int i10 = iM23909b & this.f21704f;
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM23909b = i10 + 1;
        }
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: d */
    Object[] mo23910d() {
        return this.f21701c;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: e */
    int mo23911e() {
        return this.f21705i;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: f */
    int mo23912f() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: g */
    boolean mo23898g() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC5448k, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f21702d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public AbstractC5436F iterator() {
        return mo23896a().iterator();
    }

    @Override // com.google.common.collect.AbstractC5448k
    /* JADX INFO: renamed from: r */
    AbstractC5446i mo23982r() {
        return AbstractC5446i.m23926l(this.f21701c, this.f21705i);
    }

    @Override // com.google.common.collect.AbstractC5448k
    /* JADX INFO: renamed from: s */
    boolean mo23983s() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f21705i;
    }
}
