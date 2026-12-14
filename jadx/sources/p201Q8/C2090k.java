package p201Q8;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1367H;
import p359d9.C6067k;
import p624y9.C9453n;

/* JADX INFO: renamed from: Q8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2090k {

    /* JADX INFO: renamed from: c */
    public static final a f7220c = new a(null);

    /* JADX INFO: renamed from: a */
    private final C9453n f7221a;

    /* JADX INFO: renamed from: b */
    private final C2080a f7222b;

    /* JADX INFO: renamed from: Q8.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2090k m8098a(ClassLoader classLoader) {
            Intrinsics.checkNotNullParameter(classLoader, "classLoader");
            C2086g c2086g = new C2086g(classLoader);
            C6067k.a aVar = C6067k.f22983b;
            ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
            C6067k.a.C9592a c9592aM25740a = aVar.m25740a(c2086g, new C2086g(classLoader2), new C2083d(classLoader), "runtime module for " + classLoader, C2089j.f7219b, C2091l.f7223a);
            return new C2090k(c9592aM25740a.m25741a().m25739a(), new C2080a(c9592aM25740a.m25742b(), c2086g), null);
        }

        private a() {
        }
    }

    public /* synthetic */ C2090k(C9453n c9453n, C2080a c2080a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c9453n, c2080a);
    }

    /* JADX INFO: renamed from: a */
    public final C9453n m8095a() {
        return this.f7221a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1367H m8096b() {
        return this.f7221a.m40202q();
    }

    /* JADX INFO: renamed from: c */
    public final C2080a m8097c() {
        return this.f7222b;
    }

    private C2090k(C9453n c9453n, C2080a c2080a) {
        this.f7221a = c9453n;
        this.f7222b = c2080a;
    }
}
