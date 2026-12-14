package p249U8;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p347c9.C4136l;
import p347c9.EnumC4134k;

/* JADX INFO: renamed from: U8.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2563w {

    /* JADX INFO: renamed from: a */
    private final C4136l f9127a;

    /* JADX INFO: renamed from: b */
    private final Collection f9128b;

    /* JADX INFO: renamed from: c */
    private final boolean f9129c;

    public C2563w(C4136l nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z10) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f9127a = nullabilityQualifier;
        this.f9128b = qualifierApplicabilityTypes;
        this.f9129c = z10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2563w m9972b(C2563w c2563w, C4136l c4136l, Collection collection, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c4136l = c2563w.f9127a;
        }
        if ((i10 & 2) != 0) {
            collection = c2563w.f9128b;
        }
        if ((i10 & 4) != 0) {
            z10 = c2563w.f9129c;
        }
        return c2563w.m9973a(c4136l, collection, z10);
    }

    /* JADX INFO: renamed from: a */
    public final C2563w m9973a(C4136l nullabilityQualifier, Collection qualifierApplicabilityTypes, boolean z10) {
        Intrinsics.checkNotNullParameter(nullabilityQualifier, "nullabilityQualifier");
        Intrinsics.checkNotNullParameter(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new C2563w(nullabilityQualifier, qualifierApplicabilityTypes, z10);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9974c() {
        return this.f9129c;
    }

    /* JADX INFO: renamed from: d */
    public final C4136l m9975d() {
        return this.f9127a;
    }

    /* JADX INFO: renamed from: e */
    public final Collection m9976e() {
        return this.f9128b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2563w)) {
            return false;
        }
        C2563w c2563w = (C2563w) obj;
        return Intrinsics.m34617b(this.f9127a, c2563w.f9127a) && Intrinsics.m34617b(this.f9128b, c2563w.f9128b) && this.f9129c == c2563w.f9129c;
    }

    public int hashCode() {
        return (((this.f9127a.hashCode() * 31) + this.f9128b.hashCode()) * 31) + Boolean.hashCode(this.f9129c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f9127a + ", qualifierApplicabilityTypes=" + this.f9128b + ", definitelyNotNull=" + this.f9129c + ')';
    }

    public /* synthetic */ C2563w(C4136l c4136l, Collection collection, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4136l, collection, (i10 & 4) != 0 ? c4136l.m18654c() == EnumC4134k.NOT_NULL : z10);
    }
}
