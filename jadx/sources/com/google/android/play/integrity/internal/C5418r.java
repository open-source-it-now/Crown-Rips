package com.google.android.play.integrity.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5418r extends AbstractC5419s {

    /* JADX INFO: renamed from: d */
    final transient int f21617d;

    /* JADX INFO: renamed from: e */
    final transient int f21618e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ AbstractC5419s f21619f;

    C5418r(AbstractC5419s abstractC5419s, int i10, int i11) {
        this.f21619f = abstractC5419s;
        this.f21617d = i10;
        this.f21618e = i11;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: b */
    final int mo23879b() {
        return this.f21619f.mo23880d() + this.f21617d + this.f21618e;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: d */
    final int mo23880d() {
        return this.f21619f.mo23880d() + this.f21617d;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5416p
    /* JADX INFO: renamed from: e */
    final Object[] mo23881e() {
        return this.f21619f.mo23881e();
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5419s
    /* JADX INFO: renamed from: f */
    public final AbstractC5419s subList(int i10, int i11) {
        AbstractC5413m.m23874c(i10, i11, this.f21618e);
        int i12 = this.f21617d;
        return this.f21619f.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        AbstractC5413m.m23872a(i10, this.f21618e, FirebaseAnalytics.Param.INDEX);
        return this.f21619f.get(i10 + this.f21617d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21618e;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5419s, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
