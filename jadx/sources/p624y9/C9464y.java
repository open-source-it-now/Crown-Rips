package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p449k9.C7918b;

/* JADX INFO: renamed from: y9.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9464y {

    /* JADX INFO: renamed from: a */
    private final Object f35428a;

    /* JADX INFO: renamed from: b */
    private final Object f35429b;

    /* JADX INFO: renamed from: c */
    private final Object f35430c;

    /* JADX INFO: renamed from: d */
    private final Object f35431d;

    /* JADX INFO: renamed from: e */
    private final String f35432e;

    /* JADX INFO: renamed from: f */
    private final C7918b f35433f;

    public C9464y(Object obj, Object obj2, Object obj3, Object obj4, String filePath, C7918b classId) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f35428a = obj;
        this.f35429b = obj2;
        this.f35430c = obj3;
        this.f35431d = obj4;
        this.f35432e = filePath;
        this.f35433f = classId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9464y)) {
            return false;
        }
        C9464y c9464y = (C9464y) obj;
        return Intrinsics.m34617b(this.f35428a, c9464y.f35428a) && Intrinsics.m34617b(this.f35429b, c9464y.f35429b) && Intrinsics.m34617b(this.f35430c, c9464y.f35430c) && Intrinsics.m34617b(this.f35431d, c9464y.f35431d) && Intrinsics.m34617b(this.f35432e, c9464y.f35432e) && Intrinsics.m34617b(this.f35433f, c9464y.f35433f);
    }

    public int hashCode() {
        Object obj = this.f35428a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f35429b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f35430c;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.f35431d;
        return ((((iHashCode3 + (obj4 != null ? obj4.hashCode() : 0)) * 31) + this.f35432e.hashCode()) * 31) + this.f35433f.hashCode();
    }

    public String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f35428a + ", compilerVersion=" + this.f35429b + ", languageVersion=" + this.f35430c + ", expectedVersion=" + this.f35431d + ", filePath=" + this.f35432e + ", classId=" + this.f35433f + ')';
    }
}
