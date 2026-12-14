package p260V7;

import kotlin.jvm.internal.Intrinsics;
import p284X7.C2858n;

/* JADX INFO: renamed from: V7.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2721x {

    /* JADX INFO: renamed from: a */
    private final C2858n f9722a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2722y.b f9723b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2722y.a f9724c;

    public C2721x(C2858n c2858n, AbstractC2722y.b bVar, AbstractC2722y.a aVar) {
        this.f9722a = c2858n;
        this.f9723b = bVar;
        this.f9724c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2722y.a m10598a() {
        return this.f9724c;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC2722y.b m10599b() {
        return this.f9723b;
    }

    /* JADX INFO: renamed from: c */
    public final C2858n m10600c() {
        return this.f9722a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2721x)) {
            return false;
        }
        C2721x c2721x = (C2721x) obj;
        return Intrinsics.m34617b(this.f9722a, c2721x.f9722a) && Intrinsics.m34617b(this.f9723b, c2721x.f9723b) && Intrinsics.m34617b(this.f9724c, c2721x.f9724c);
    }

    public int hashCode() {
        C2858n c2858n = this.f9722a;
        int iHashCode = (c2858n == null ? 0 : c2858n.hashCode()) * 31;
        AbstractC2722y.b bVar = this.f9723b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        AbstractC2722y.a aVar = this.f9724c;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "UpdateResponse(responseHeaderData=" + this.f9722a + ", manifestUpdateResponsePart=" + this.f9723b + ", directiveUpdateResponsePart=" + this.f9724c + ")";
    }
}
