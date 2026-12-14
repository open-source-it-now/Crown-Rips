package com.google.android.play.core.integrity;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ao */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5311ao extends IntegrityTokenRequest {

    /* JADX INFO: renamed from: a */
    private final String f21480a;

    /* JADX INFO: renamed from: b */
    private final Long f21481b;

    /* JADX INFO: renamed from: c */
    private final Object f21482c = null;

    /* synthetic */ C5311ao(String str, Long l10, Object obj, C5310an c5310an) {
        this.f21480a = str;
        this.f21481b = l10;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m23773a() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f21481b;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final boolean equals(Object obj) {
        boolean z10;
        Long l10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (!this.f21480a.equals(integrityTokenRequest.nonce()) || ((l10 = this.f21481b) != null ? !l10.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() != null)) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if ((obj instanceof C5311ao) && m23773a()) {
            return z10;
        }
        return z10;
    }

    public final int hashCode() {
        int iHashCode = this.f21480a.hashCode() ^ 1000003;
        Long l10 = this.f21481b;
        int iHashCode2 = (l10 == null ? 0 : l10.hashCode()) ^ (iHashCode * 1000003);
        return m23773a() ? iHashCode2 * 1000003 : iHashCode2;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f21480a;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f21480a + ", cloudProjectNumber=" + this.f21481b;
        if (m23773a()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
