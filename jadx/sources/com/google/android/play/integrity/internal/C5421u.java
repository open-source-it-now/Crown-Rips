package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5421u extends AbstractC5419s {

    /* JADX INFO: renamed from: e */
    static final AbstractC5419s f21623e = new C5421u(new Object[0], 0);

    /* JADX INFO: renamed from: d */
    final transient Object[] f21624d;

    C5421u(Object[] objArr, int i10) {
        this.f21624d = objArr;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5419s, com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: a */
    final int mo23878a(Object[] objArr, int i10) {
        System.arraycopy(this.f21624d, 0, objArr, 0, 0);
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: b */
    final int mo23879b() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: d */
    final int mo23880d() {
        return 0;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: e */
    final Object[] mo23881e() {
        return this.f21624d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        AbstractC5413m.m23872a(i10, 0, FirebaseAnalytics.Param.INDEX);
        Object obj = this.f21624d[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
