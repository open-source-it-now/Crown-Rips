package p449k9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: k9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7917a {

    /* JADX INFO: renamed from: f */
    public static final a f30487f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final C7922f f30488g;

    /* JADX INFO: renamed from: h */
    private static final C7919c f30489h;

    /* JADX INFO: renamed from: a */
    private final C7919c f30490a;

    /* JADX INFO: renamed from: b */
    private final C7919c f30491b;

    /* JADX INFO: renamed from: c */
    private final C7922f f30492c;

    /* JADX INFO: renamed from: d */
    private final C7918b f30493d;

    /* JADX INFO: renamed from: e */
    private final C7919c f30494e;

    /* JADX INFO: renamed from: k9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        C7922f c7922f = C7924h.f30528m;
        f30488g = c7922f;
        f30489h = C7919c.f30499c.m34156a(c7922f);
    }

    private C7917a(C7919c c7919c, C7919c c7919c2, C7922f c7922f, C7918b c7918b, C7919c c7919c3) {
        this.f30490a = c7919c;
        this.f30491b = c7919c2;
        this.f30492c = c7922f;
        this.f30493d = c7918b;
        this.f30494e = c7919c3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7917a)) {
            return false;
        }
        C7917a c7917a = (C7917a) obj;
        return Intrinsics.m34617b(this.f30490a, c7917a.f30490a) && Intrinsics.m34617b(this.f30491b, c7917a.f30491b) && Intrinsics.m34617b(this.f30492c, c7917a.f30492c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f30490a.hashCode()) * 31;
        C7919c c7919c = this.f30491b;
        return ((iHashCode + (c7919c != null ? c7919c.hashCode() : 0)) * 31) + this.f30492c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringsKt.m35008D(this.f30490a.m34147a(), '.', '/', false, 4, null));
        sb2.append("/");
        C7919c c7919c = this.f30491b;
        if (c7919c != null) {
            sb2.append(c7919c);
            sb2.append(".");
        }
        sb2.append(this.f30492c);
        return sb2.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7917a(C7919c packageName, C7922f callableName) {
        this(packageName, null, callableName, null, null);
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
    }
}
