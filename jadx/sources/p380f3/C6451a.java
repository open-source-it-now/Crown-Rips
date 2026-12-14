package p380f3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6451a {

    /* JADX INFO: renamed from: a */
    private final String f24899a;

    /* JADX INFO: renamed from: b */
    private final boolean f24900b;

    public C6451a(String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f24899a = name;
        this.f24900b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m27460a() {
        return this.f24899a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27461b() {
        return this.f24900b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6451a)) {
            return false;
        }
        C6451a c6451a = (C6451a) obj;
        return Intrinsics.m34617b(this.f24899a, c6451a.f24899a) && this.f24900b == c6451a.f24900b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iHashCode = this.f24899a.hashCode() * 31;
        boolean z10 = this.f24900b;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "GateKeeper(name=" + this.f24899a + ", value=" + this.f24900b + ')';
    }
}
