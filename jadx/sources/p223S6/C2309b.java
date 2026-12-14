package p223S6;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2309b {

    /* JADX INFO: renamed from: c */
    public static final a f7923c = new a(null);

    /* JADX INFO: renamed from: a */
    private final EnumC2311d f7924a;

    /* JADX INFO: renamed from: b */
    private final boolean f7925b;

    /* JADX INFO: renamed from: S6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2309b(EnumC2311d status, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f7924a = status;
        this.f7925b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m9052a() {
        return this.f7925b;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC2311d m9053b() {
        return this.f7924a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309b)) {
            return false;
        }
        C2309b c2309b = (C2309b) obj;
        return this.f7924a == c2309b.f7924a && this.f7925b == c2309b.f7925b;
    }

    public int hashCode() {
        return (this.f7924a.hashCode() * 31) + Boolean.hashCode(this.f7925b);
    }

    public String toString() {
        return "PermissionsResponse(status=" + this.f7924a + ", canAskAgain=" + this.f7925b + ")";
    }
}
