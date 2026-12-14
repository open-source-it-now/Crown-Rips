package p249U8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8200e;

/* JADX INFO: renamed from: U8.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2522C {

    /* JADX INFO: renamed from: d */
    public static final a f8969d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final C2522C f8970e = new C2522C(EnumC2534O.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a */
    private final EnumC2534O f8971a;

    /* JADX INFO: renamed from: b */
    private final C8200e f8972b;

    /* JADX INFO: renamed from: c */
    private final EnumC2534O f8973c;

    /* JADX INFO: renamed from: U8.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2522C m9804a() {
            return C2522C.f8970e;
        }

        private a() {
        }
    }

    public C2522C(EnumC2534O reportLevelBefore, C8200e c8200e, EnumC2534O reportLevelAfter) {
        Intrinsics.checkNotNullParameter(reportLevelBefore, "reportLevelBefore");
        Intrinsics.checkNotNullParameter(reportLevelAfter, "reportLevelAfter");
        this.f8971a = reportLevelBefore;
        this.f8972b = c8200e;
        this.f8973c = reportLevelAfter;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC2534O m9801b() {
        return this.f8973c;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC2534O m9802c() {
        return this.f8971a;
    }

    /* JADX INFO: renamed from: d */
    public final C8200e m9803d() {
        return this.f8972b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2522C)) {
            return false;
        }
        C2522C c2522c = (C2522C) obj;
        return this.f8971a == c2522c.f8971a && Intrinsics.m34617b(this.f8972b, c2522c.f8972b) && this.f8973c == c2522c.f8973c;
    }

    public int hashCode() {
        int iHashCode = this.f8971a.hashCode() * 31;
        C8200e c8200e = this.f8972b;
        return ((iHashCode + (c8200e == null ? 0 : c8200e.hashCode())) * 31) + this.f8973c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f8971a + ", sinceVersion=" + this.f8972b + ", reportLevelAfter=" + this.f8973c + ')';
    }

    public /* synthetic */ C2522C(EnumC2534O enumC2534O, C8200e c8200e, EnumC2534O enumC2534O2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2534O, (i10 & 2) != 0 ? new C8200e(1, 0) : c8200e, (i10 & 4) != 0 ? enumC2534O : enumC2534O2);
    }
}
