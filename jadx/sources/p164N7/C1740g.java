package p164N7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1740g {

    /* JADX INFO: renamed from: a */
    private final String f5748a;

    /* JADX INFO: renamed from: b */
    private final String f5749b;

    public C1740g(String projectId, String scopeKey) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        this.f5748a = projectId;
        this.f5749b = scopeKey;
    }

    /* JADX INFO: renamed from: a */
    public final String m6819a() {
        return this.f5748a;
    }

    /* JADX INFO: renamed from: b */
    public final String m6820b() {
        return this.f5749b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1740g)) {
            return false;
        }
        C1740g c1740g = (C1740g) obj;
        return Intrinsics.m34617b(this.f5748a, c1740g.f5748a) && Intrinsics.m34617b(this.f5749b, c1740g.f5749b);
    }

    public int hashCode() {
        return (this.f5748a.hashCode() * 31) + this.f5749b.hashCode();
    }

    public String toString() {
        return "ExpoProjectInformation(projectId=" + this.f5748a + ", scopeKey=" + this.f5749b + ")";
    }
}
