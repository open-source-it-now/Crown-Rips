package com.google.android.play.core.integrity;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.am */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5309am extends IntegrityTokenRequest.Builder {

    /* JADX INFO: renamed from: a */
    private String f21478a;

    /* JADX INFO: renamed from: b */
    private Long f21479b;

    C5309am() {
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest build() {
        String str = this.f21478a;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: nonce");
        }
        C5310an c5310an = null;
        return new C5311ao(str, this.f21479b, c5310an, c5310an);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setCloudProjectNumber(long j10) {
        this.f21479b = Long.valueOf(j10);
        return this;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest.Builder
    public final IntegrityTokenRequest.Builder setNonce(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f21478a = str;
        return this;
    }
}
