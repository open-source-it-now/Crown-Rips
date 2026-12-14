package com.google.common.collect;

import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5432B extends AbstractC5448k {

    /* JADX INFO: renamed from: c */
    final transient Object f21632c;

    C5432B(Object obj) {
        this.f21632c = AbstractC8985n.m38504j(obj);
    }

    @Override // com.google.common.collect.AbstractC5448k, com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: a */
    public AbstractC5446i mo23896a() {
        return AbstractC5446i.m23920A(this.f21632c);
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: b */
    int mo23897b(Object[] objArr, int i10) {
        objArr[i10] = this.f21632c;
        return i10 + 1;
    }

    @Override // com.google.common.collect.AbstractC5445h, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f21632c.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: g */
    boolean mo23898g() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC5448k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f21632c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: i */
    public AbstractC5436F iterator() {
        return AbstractC5452o.m24011c(this.f21632c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String string = this.f21632c.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2);
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
