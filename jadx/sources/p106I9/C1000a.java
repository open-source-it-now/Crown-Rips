package p106I9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1000a {

    /* JADX INFO: renamed from: a */
    private final Object f3263a;

    /* JADX INFO: renamed from: b */
    private final Object f3264b;

    public C1000a(Object obj, Object obj2) {
        this.f3263a = obj;
        this.f3264b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public final Object m3843a() {
        return this.f3263a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m3844b() {
        return this.f3264b;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3845c() {
        return this.f3263a;
    }

    /* JADX INFO: renamed from: d */
    public final Object m3846d() {
        return this.f3264b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1000a)) {
            return false;
        }
        C1000a c1000a = (C1000a) obj;
        return Intrinsics.m34617b(this.f3263a, c1000a.f3263a) && Intrinsics.m34617b(this.f3264b, c1000a.f3264b);
    }

    public int hashCode() {
        Object obj = this.f3263a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f3264b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f3263a + ", upper=" + this.f3264b + ')';
    }
}
