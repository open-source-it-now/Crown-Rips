package com.google.android.play.core.integrity;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5323b extends AbstractC5340bq {

    /* JADX INFO: renamed from: a */
    private String f21501a;

    /* JADX INFO: renamed from: b */
    private AbstractC5370y f21502b;

    C5323b() {
    }

    @Override // com.google.android.play.core.integrity.AbstractC5340bq
    /* JADX INFO: renamed from: a */
    final AbstractC5340bq mo23781a(AbstractC5370y abstractC5370y) {
        this.f21502b = abstractC5370y;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC5340bq
    /* JADX INFO: renamed from: b */
    final AbstractC5340bq mo23782b(String str) {
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f21501a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.AbstractC5340bq
    /* JADX INFO: renamed from: c */
    final C5341br mo23783c() {
        AbstractC5370y abstractC5370y;
        String str = this.f21501a;
        if (str != null && (abstractC5370y = this.f21502b) != null) {
            return new C5341br(str, abstractC5370y);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f21501a == null) {
            sb2.append(" token");
        }
        if (this.f21502b == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
