package p359d9;

import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p010A9.C0055M;
import p010A9.EnumC0079r;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1393e;
import p372e9.C6200a;
import p386f9.C6508c;
import p386f9.C6518m;
import p410h9.C6768c;
import p436j9.C7799e;
import p436j9.C7802h;
import p474m9.C8298k;
import p586v9.InterfaceC9262k;
import p624y9.C9448i;
import p624y9.C9453n;
import p624y9.C9464y;

/* JADX INFO: renamed from: d9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6070n {

    /* JADX INFO: renamed from: b */
    public static final a f22988b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final Set f22989c = AbstractC7953V.m34363d(C6200a.a.CLASS);

    /* JADX INFO: renamed from: d */
    private static final Set f22990d = AbstractC7953V.m34369j(C6200a.a.FILE_FACADE, C6200a.a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e */
    private static final C6768c f22991e = new C6768c(1, 1, 2);

    /* JADX INFO: renamed from: f */
    private static final C6768c f22992f = new C6768c(1, 1, 11);

    /* JADX INFO: renamed from: g */
    private static final C6768c f22993g = new C6768c(1, 1, 13);

    /* JADX INFO: renamed from: a */
    public C9453n f22994a;

    /* JADX INFO: renamed from: d9.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6768c m25762a() {
            return C6070n.f22993g;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Collection m25748d() {
        return CollectionsKt.m34527m();
    }

    /* JADX INFO: renamed from: e */
    private final EnumC0079r m25749e(InterfaceC6080x interfaceC6080x) {
        if (m25757f().m40192g().mo40209b()) {
            return EnumC0079r.STABLE;
        }
        return interfaceC6080x.mo8082d().m26563j() ? EnumC0079r.UNSTABLE : EnumC0079r.STABLE;
    }

    /* JADX INFO: renamed from: g */
    private final C9464y m25750g(InterfaceC6080x interfaceC6080x) {
        if (m25752i() || interfaceC6080x.mo8082d().m26558d().m29639h(m25751h())) {
            return null;
        }
        return new C9464y(interfaceC6080x.mo8082d().m26558d(), C6768c.f26844i, m25751h(), m25751h().m29641k(interfaceC6080x.mo8082d().m26558d().m29640j()), interfaceC6080x.mo8079a(), interfaceC6080x.mo8084g());
    }

    /* JADX INFO: renamed from: h */
    private final C6768c m25751h() {
        return m25757f().m40192g().mo40214g();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m25752i() {
        return m25757f().m40192g().mo40211d();
    }

    /* JADX INFO: renamed from: j */
    private final boolean m25753j(InterfaceC6080x interfaceC6080x) {
        return !m25757f().m40192g().mo40210c() && interfaceC6080x.mo8082d().m26562i() && Intrinsics.m34617b(interfaceC6080x.mo8082d().m26558d(), f22992f);
    }

    /* JADX INFO: renamed from: k */
    private final boolean m25754k(InterfaceC6080x interfaceC6080x) {
        return (m25757f().m40192g().mo40212e() && (interfaceC6080x.mo8082d().m26562i() || Intrinsics.m34617b(interfaceC6080x.mo8082d().m26558d(), f22991e))) || m25753j(interfaceC6080x);
    }

    /* JADX INFO: renamed from: m */
    private final String[] m25755m(InterfaceC6080x interfaceC6080x, Set set) {
        C6200a c6200aMo8082d = interfaceC6080x.mo8082d();
        String[] strArrM26555a = c6200aMo8082d.m26555a();
        if (strArrM26555a == null) {
            strArrM26555a = c6200aMo8082d.m26556b();
        }
        if (strArrM26555a == null || !set.contains(c6200aMo8082d.m26557c())) {
            return null;
        }
        return strArrM26555a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9262k m25756c(InterfaceC1373N descriptor, InterfaceC6080x kotlinClass) {
        Pair pairM33926m;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        String[] strArrM25755m = m25755m(kotlinClass, f22990d);
        if (strArrM25755m == null) {
            return null;
        }
        String[] strArrM26561g = kotlinClass.mo8082d().m26561g();
        try {
            if (strArrM26561g == null) {
                return null;
            }
            try {
                pairM33926m = C7802h.m33926m(strArrM25755m, strArrM26561g);
            } catch (C8298k e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.mo8079a(), e10);
            }
        } catch (Throwable th) {
            if (m25752i() || kotlinClass.mo8082d().m26558d().m29639h(m25751h())) {
                throw th;
            }
            pairM33926m = null;
        }
        if (pairM33926m == null) {
            return null;
        }
        C7799e c7799e = (C7799e) pairM33926m.getFirst();
        C6518m c6518m = (C6518m) pairM33926m.getSecond();
        C6074r c6074r = new C6074r(kotlinClass, c6518m, c7799e, m25750g(kotlinClass), m25754k(kotlinClass), m25749e(kotlinClass));
        return new C0055M(descriptor, c6518m, c7799e, kotlinClass.mo8082d().m26558d(), c6074r, m25757f(), "scope for " + c6074r + " in " + descriptor, C6069m.f22987a);
    }

    /* JADX INFO: renamed from: f */
    public final C9453n m25757f() {
        C9453n c9453n = this.f22994a;
        if (c9453n != null) {
            return c9453n;
        }
        Intrinsics.m34635t("components");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final C9448i m25758l(InterfaceC6080x kotlinClass) {
        String[] strArrM26561g;
        Pair pairM33922i;
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        String[] strArrM25755m = m25755m(kotlinClass, f22989c);
        if (strArrM25755m == null || (strArrM26561g = kotlinClass.mo8082d().m26561g()) == null) {
            return null;
        }
        try {
            try {
                pairM33922i = C7802h.m33922i(strArrM25755m, strArrM26561g);
            } catch (C8298k e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.mo8079a(), e10);
            }
        } catch (Throwable th) {
            if (m25752i() || kotlinClass.mo8082d().m26558d().m29639h(m25751h())) {
                throw th;
            }
            pairM33922i = null;
        }
        if (pairM33922i == null) {
            return null;
        }
        return new C9448i((C7799e) pairM33922i.getFirst(), (C6508c) pairM33922i.getSecond(), kotlinClass.mo8082d().m26558d(), new C6082z(kotlinClass, m25750g(kotlinClass), m25754k(kotlinClass), m25749e(kotlinClass)));
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC1393e m25759n(InterfaceC6080x kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        C9448i c9448iM25758l = m25758l(kotlinClass);
        if (c9448iM25758l == null) {
            return null;
        }
        return m25757f().m40191f().m40180e(kotlinClass.mo8084g(), c9448iM25758l);
    }

    /* JADX INFO: renamed from: o */
    public final void m25760o(C6067k components) {
        Intrinsics.checkNotNullParameter(components, "components");
        m25761p(components.m25739a());
    }

    /* JADX INFO: renamed from: p */
    public final void m25761p(C9453n c9453n) {
        Intrinsics.checkNotNullParameter(c9453n, "<set-?>");
        this.f22994a = c9453n;
    }
}
