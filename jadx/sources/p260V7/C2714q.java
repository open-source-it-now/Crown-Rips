package p260V7;

import kotlin.jvm.internal.Intrinsics;
import p200Q7.C2079d;

/* JADX INFO: renamed from: V7.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2714q {

    /* JADX INFO: renamed from: a */
    private final C2079d f9697a;

    /* JADX INFO: renamed from: b */
    private final boolean f9698b;

    public C2714q(C2079d c2079d, boolean z10) {
        this.f9697a = c2079d;
        this.f9698b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final C2079d m10581a() {
        return this.f9697a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10582b() {
        return this.f9698b;
    }

    /* JADX INFO: renamed from: c */
    public final C2079d m10583c() {
        return this.f9697a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2714q)) {
            return false;
        }
        C2714q c2714q = (C2714q) obj;
        return Intrinsics.m34617b(this.f9697a, c2714q.f9697a) && this.f9698b == c2714q.f9698b;
    }

    public int hashCode() {
        C2079d c2079d = this.f9697a;
        return ((c2079d == null ? 0 : c2079d.hashCode()) * 31) + Boolean.hashCode(this.f9698b);
    }

    public String toString() {
        return "ProcessSuccessLoaderResult(availableUpdate=" + this.f9697a + ", didRollBackToEmbedded=" + this.f9698b + ")";
    }
}
