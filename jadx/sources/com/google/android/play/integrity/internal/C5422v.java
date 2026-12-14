package com.google.android.play.integrity.internal;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5422v extends AbstractC5420t {

    /* JADX INFO: renamed from: e */
    private static final Object[] f21625e;

    /* JADX INFO: renamed from: f */
    static final C5422v f21626f;

    /* JADX INFO: renamed from: c */
    final transient Object[] f21627c;

    /* JADX INFO: renamed from: d */
    final transient Object[] f21628d;

    static {
        Object[] objArr = new Object[0];
        f21625e = objArr;
        f21626f = new C5422v(objArr, 0, objArr, 0, 0);
    }

    C5422v(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f21627c = objArr;
        this.f21628d = objArr2;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: a */
    final int mo23878a(Object[] objArr, int i10) {
        System.arraycopy(this.f21627c, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: b */
    final int mo23879b() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f21628d.length;
        return false;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: d */
    final int mo23880d() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: e */
    final Object[] mo23881e() {
        return this.f21627c;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5420t
    /* JADX INFO: renamed from: g */
    final AbstractC5419s mo23886g() {
        int i10 = AbstractC5419s.f21621c;
        return C5421u.f21623e;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return m23885f().listIterator(0);
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5420t
    /* JADX INFO: renamed from: k */
    final boolean mo23887k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
