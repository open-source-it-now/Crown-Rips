package p135L2;

import java.util.Arrays;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p194Q1.AbstractC2060b;

/* JADX INFO: renamed from: L2.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1307g {

    /* JADX INFO: renamed from: c */
    public static final a f4330c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final C1307g f4331d = new C1307g(-1, false);

    /* JADX INFO: renamed from: e */
    private static final C1307g f4332e = new C1307g(-2, false);

    /* JADX INFO: renamed from: f */
    private static final C1307g f4333f = new C1307g(-1, true);

    /* JADX INFO: renamed from: a */
    private final int f4334a;

    /* JADX INFO: renamed from: b */
    private final boolean f4335b;

    /* JADX INFO: renamed from: L2.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1307g m4907a() {
            return C1307g.f4331d;
        }

        /* JADX INFO: renamed from: b */
        public final C1307g m4908b() {
            return C1307g.f4332e;
        }

        private a() {
        }
    }

    private C1307g(int i10, boolean z10) {
        this.f4334a = i10;
        this.f4335b = z10;
    }

    /* JADX INFO: renamed from: c */
    public static final C1307g m4901c() {
        return f4330c.m4907a();
    }

    /* JADX INFO: renamed from: e */
    public static final C1307g m4902e() {
        return f4330c.m4908b();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4903d() {
        return this.f4335b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1307g)) {
            return false;
        }
        C1307g c1307g = (C1307g) obj;
        return this.f4334a == c1307g.f4334a && this.f4335b == c1307g.f4335b;
    }

    /* JADX INFO: renamed from: f */
    public final int m4904f() {
        if (m4906h()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.f4334a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4905g() {
        return this.f4334a != -2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m4906h() {
        return this.f4334a == -1;
    }

    public int hashCode() {
        return AbstractC2060b.m7926b(Integer.valueOf(this.f4334a), Boolean.valueOf(this.f4335b));
    }

    public String toString() {
        C8014J c8014j = C8014J.f30729a;
        String str = String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.f4334a), Boolean.valueOf(this.f4335b)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
