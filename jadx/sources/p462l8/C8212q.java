package p462l8;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l8.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8212q implements Serializable {

    /* JADX INFO: renamed from: a */
    private final Object f31147a;

    /* JADX INFO: renamed from: b */
    private final Object f31148b;

    /* JADX INFO: renamed from: c */
    private final Object f31149c;

    public C8212q(Object obj, Object obj2, Object obj3) {
        this.f31147a = obj;
        this.f31148b = obj2;
        this.f31149c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final Object m35243a() {
        return this.f31147a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m35244b() {
        return this.f31148b;
    }

    /* JADX INFO: renamed from: c */
    public final Object m35245c() {
        return this.f31149c;
    }

    /* JADX INFO: renamed from: d */
    public final Object m35246d() {
        return this.f31149c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8212q)) {
            return false;
        }
        C8212q c8212q = (C8212q) obj;
        return Intrinsics.m34617b(this.f31147a, c8212q.f31147a) && Intrinsics.m34617b(this.f31148b, c8212q.f31148b) && Intrinsics.m34617b(this.f31149c, c8212q.f31149c);
    }

    public int hashCode() {
        Object obj = this.f31147a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f31148b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f31149c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f31147a + ", " + this.f31148b + ", " + this.f31149c + ')';
    }
}
