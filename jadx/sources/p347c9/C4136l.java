package p347c9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4136l {

    /* JADX INFO: renamed from: a */
    private final EnumC4134k f16879a;

    /* JADX INFO: renamed from: b */
    private final boolean f16880b;

    public C4136l(EnumC4134k qualifier, boolean z10) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this.f16879a = qualifier;
        this.f16880b = z10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C4136l m18652b(C4136l c4136l, EnumC4134k enumC4134k, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC4134k = c4136l.f16879a;
        }
        if ((i10 & 2) != 0) {
            z10 = c4136l.f16880b;
        }
        return c4136l.m18653a(enumC4134k, z10);
    }

    /* JADX INFO: renamed from: a */
    public final C4136l m18653a(EnumC4134k qualifier, boolean z10) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return new C4136l(qualifier, z10);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC4134k m18654c() {
        return this.f16879a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18655d() {
        return this.f16880b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4136l)) {
            return false;
        }
        C4136l c4136l = (C4136l) obj;
        return this.f16879a == c4136l.f16879a && this.f16880b == c4136l.f16880b;
    }

    public int hashCode() {
        return (this.f16879a.hashCode() * 31) + Boolean.hashCode(this.f16880b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f16879a + ", isForWarningOnly=" + this.f16880b + ')';
    }

    public /* synthetic */ C4136l(EnumC4134k enumC4134k, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC4134k, (i10 & 2) != 0 ? false : z10);
    }
}
