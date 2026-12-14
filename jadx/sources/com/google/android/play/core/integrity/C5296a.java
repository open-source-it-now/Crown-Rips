package com.google.android.play.core.integrity;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5296a extends AbstractC5312ap {

    /* JADX INFO: renamed from: a */
    private String f21448a;

    /* JADX INFO: renamed from: b */
    private AbstractC5370y f21449b;

    C5296a() {
    }

    @Override // com.google.android.play.core.integrity.AbstractC5312ap
    /* JADX INFO: renamed from: a */
    final AbstractC5312ap mo23756a(AbstractC5370y abstractC5370y) {
        this.f21449b = abstractC5370y;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC5312ap
    /* JADX INFO: renamed from: b */
    final AbstractC5312ap mo23757b(String str) {
        this.f21448a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC5312ap
    /* JADX INFO: renamed from: c */
    final C5313aq mo23758c() {
        AbstractC5370y abstractC5370y;
        String str = this.f21448a;
        if (str != null && (abstractC5370y = this.f21449b) != null) {
            return new C5313aq(str, abstractC5370y);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f21448a == null) {
            sb2.append(" token");
        }
        if (this.f21449b == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
