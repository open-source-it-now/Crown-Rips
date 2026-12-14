package p284X7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2860p {

    /* JADX INFO: renamed from: a */
    private final C2858n f10254a;

    /* JADX INFO: renamed from: b */
    private final C2859o f10255b;

    /* JADX INFO: renamed from: c */
    private final String f10256c;

    public C2860p(C2858n responseHeaderData, C2859o responsePartHeaderData, String body) {
        Intrinsics.checkNotNullParameter(responseHeaderData, "responseHeaderData");
        Intrinsics.checkNotNullParameter(responsePartHeaderData, "responsePartHeaderData");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f10254a = responseHeaderData;
        this.f10255b = responsePartHeaderData;
        this.f10256c = body;
    }

    /* JADX INFO: renamed from: a */
    public final String m11173a() {
        return this.f10256c;
    }

    /* JADX INFO: renamed from: b */
    public final C2858n m11174b() {
        return this.f10254a;
    }

    /* JADX INFO: renamed from: c */
    public final C2859o m11175c() {
        return this.f10255b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2860p)) {
            return false;
        }
        C2860p c2860p = (C2860p) obj;
        return Intrinsics.m34617b(this.f10254a, c2860p.f10254a) && Intrinsics.m34617b(this.f10255b, c2860p.f10255b) && Intrinsics.m34617b(this.f10256c, c2860p.f10256c);
    }

    public int hashCode() {
        return (((this.f10254a.hashCode() * 31) + this.f10255b.hashCode()) * 31) + this.f10256c.hashCode();
    }

    public String toString() {
        return "ResponsePartInfo(responseHeaderData=" + this.f10254a + ", responsePartHeaderData=" + this.f10255b + ", body=" + this.f10256c + ")";
    }
}
