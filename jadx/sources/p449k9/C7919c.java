package p449k9;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7919c {

    /* JADX INFO: renamed from: c */
    public static final a f30499c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final C7919c f30500d = new C7919c("");

    /* JADX INFO: renamed from: a */
    private final C7920d f30501a;

    /* JADX INFO: renamed from: b */
    private transient C7919c f30502b;

    /* JADX INFO: renamed from: k9.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7919c m34156a(C7922f shortName) {
            Intrinsics.checkNotNullParameter(shortName, "shortName");
            return new C7919c(C7920d.f30503e.m34170a(shortName));
        }

        private a() {
        }
    }

    public C7919c(String fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f30501a = new C7920d(fqName, this);
    }

    /* JADX INFO: renamed from: a */
    public final String m34147a() {
        return this.f30501a.m34160a();
    }

    /* JADX INFO: renamed from: b */
    public final C7919c m34148b(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C7919c(this.f30501a.m34161b(name), this);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m34149c() {
        return this.f30501a.m34162e();
    }

    /* JADX INFO: renamed from: d */
    public final C7919c m34150d() {
        C7919c c7919c = this.f30502b;
        if (c7919c != null) {
            return c7919c;
        }
        if (m34149c()) {
            throw new IllegalStateException("root");
        }
        C7919c c7919c2 = new C7919c(this.f30501a.m34164g());
        this.f30502b = c7919c2;
        return c7919c2;
    }

    /* JADX INFO: renamed from: e */
    public final List m34151e() {
        return this.f30501a.m34165h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7919c) && Intrinsics.m34617b(this.f30501a, ((C7919c) obj).f30501a);
    }

    /* JADX INFO: renamed from: f */
    public final C7922f m34152f() {
        return this.f30501a.m34166j();
    }

    /* JADX INFO: renamed from: g */
    public final C7922f m34153g() {
        return this.f30501a.m34167k();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m34154h(C7922f segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        return this.f30501a.m34168l(segment);
    }

    public int hashCode() {
        return this.f30501a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final C7920d m34155i() {
        return this.f30501a;
    }

    public String toString() {
        return this.f30501a.toString();
    }

    public C7919c(C7920d fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f30501a = fqName;
    }

    private C7919c(C7920d c7920d, C7919c c7919c) {
        this.f30501a = c7920d;
        this.f30502b = c7919c;
    }
}
