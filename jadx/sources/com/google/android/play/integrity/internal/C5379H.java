package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5379H extends AbstractC5380I {

    /* JADX INFO: renamed from: a */
    private final int f21580a;

    /* JADX INFO: renamed from: b */
    private final long f21581b;

    C5379H(int i10, long j10) {
        this.f21580a = i10;
        this.f21581b = j10;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5380I
    /* JADX INFO: renamed from: a */
    public final int mo23823a() {
        return this.f21580a;
    }

    @Override // com.google.android.play.integrity.internal.AbstractC5380I
    /* JADX INFO: renamed from: b */
    public final long mo23824b() {
        return this.f21581b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5380I) {
            AbstractC5380I abstractC5380I = (AbstractC5380I) obj;
            if (this.f21580a == abstractC5380I.mo23823a() && this.f21581b == abstractC5380I.mo23824b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f21581b;
        return ((this.f21580a ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f21580a + ", eventTimestamp=" + this.f21581b + "}";
    }
}
