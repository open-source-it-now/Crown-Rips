package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5417q extends AbstractC5415o {

    /* JADX INFO: renamed from: c */
    private final AbstractC5419s f21616c;

    C5417q(AbstractC5419s abstractC5419s, int i10) {
        super(abstractC5419s.size(), i10);
        this.f21616c = abstractC5419s;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5415o
    /* JADX INFO: renamed from: b */
    protected final Object mo23877b(int i10) {
        return this.f21616c.get(i10);
    }
}
