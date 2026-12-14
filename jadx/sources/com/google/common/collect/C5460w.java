package com.google.common.collect;

import java.util.Objects;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5460w extends AbstractC5446i {

    /* JADX INFO: renamed from: e */
    static final AbstractC5446i f21682e = new C5460w(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    final transient Object[] f21683c;

    /* JADX INFO: renamed from: d */
    private final transient int f21684d;

    C5460w(Object[] objArr, int i10) {
        this.f21683c = objArr;
        this.f21684d = i10;
    }

    @Override // com.google.common.collect.AbstractC5446i, com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: b */
    int mo23897b(Object[] objArr, int i10) {
        System.arraycopy(this.f21683c, 0, objArr, i10, this.f21684d);
        return i10 + this.f21684d;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: d */
    Object[] mo23910d() {
        return this.f21683c;
    }

    @Override // com.google.common.collect.AbstractC5445h
    /* JADX INFO: renamed from: e */
    int mo23911e() {
        return this.f21684d;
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

    @Override // java.util.List
    public Object get(int i10) {
        AbstractC8985n.m38502h(i10, this.f21684d);
        Object obj = this.f21683c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21684d;
    }
}
