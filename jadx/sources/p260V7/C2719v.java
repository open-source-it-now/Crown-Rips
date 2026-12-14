package p260V7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2719v {

    /* JADX INFO: renamed from: a */
    private final String f9717a;

    /* JADX INFO: renamed from: b */
    private final String f9718b;

    public C2719v(String easProjectId, String scopeKey) {
        Intrinsics.checkNotNullParameter(easProjectId, "easProjectId");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        this.f9717a = easProjectId;
        this.f9718b = scopeKey;
    }

    /* JADX INFO: renamed from: a */
    public final String m10593a() {
        return this.f9717a;
    }

    /* JADX INFO: renamed from: b */
    public final String m10594b() {
        return this.f9718b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2719v)) {
            return false;
        }
        C2719v c2719v = (C2719v) obj;
        return Intrinsics.m34617b(this.f9717a, c2719v.f9717a) && Intrinsics.m34617b(this.f9718b, c2719v.f9718b);
    }

    public int hashCode() {
        return (this.f9717a.hashCode() * 31) + this.f9718b.hashCode();
    }

    public String toString() {
        return "SigningInfo(easProjectId=" + this.f9717a + ", scopeKey=" + this.f9718b + ")";
    }
}
