package p409h8;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6763u {

    /* JADX INFO: renamed from: a */
    public static final C6763u f26762a = new C6763u();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6758p.a f26763b;

    /* JADX INFO: renamed from: c */
    public static final InterfaceC6758p.a f26764c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC6758p.a f26765d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC6758p.a f26766e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC6758p.a f26767f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC6758p.a f26768g;

    /* JADX INFO: renamed from: h */
    public static final InterfaceC6758p.a f26769h;

    /* JADX INFO: renamed from: i */
    public static final InterfaceC6758p.a f26770i;

    /* JADX INFO: renamed from: j */
    public static final InterfaceC6758p.a f26771j;

    /* JADX INFO: renamed from: k */
    public static final InterfaceC6758p.a f26772k;

    /* JADX INFO: renamed from: l */
    public static final InterfaceC6758p.a f26773l;

    /* JADX INFO: renamed from: m */
    public static final InterfaceC6758p.a f26774m;

    /* JADX INFO: renamed from: n */
    public static final InterfaceC6758p.a f26775n;

    /* JADX INFO: renamed from: o */
    public static final InterfaceC6758p.a f26776o;

    /* JADX INFO: renamed from: p */
    private static final AbstractC6743a f26777p;

    /* JADX INFO: renamed from: q */
    private static final AbstractC6743a f26778q;

    /* JADX INFO: renamed from: r */
    private static final AbstractC6743a f26779r;

    /* JADX INFO: renamed from: s */
    private static final AbstractC6743a f26780s;

    /* JADX INFO: renamed from: h8.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final boolean f26781a;

        /* JADX INFO: renamed from: b */
        private final C6753k f26782b;

        public a(boolean z10, C6753k c6753k) {
            this.f26781a = z10;
            this.f26782b = c6753k;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26781a == aVar.f26781a && Intrinsics.m34617b(this.f26782b, aVar.f26782b);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.f26781a) * 31;
            C6753k c6753k = this.f26782b;
            return iHashCode + (c6753k == null ? 0 : c6753k.hashCode());
        }

        public String toString() {
            return "ConcreteKey(isNullable=" + this.f26781a + ", introspection=" + this.f26782b + ")";
        }
    }

    /* JADX INFO: renamed from: h8.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final boolean f26783a;

        /* JADX INFO: renamed from: b */
        private final List f26784b;

        /* JADX INFO: renamed from: c */
        private final C6753k f26785c;

        public b(boolean z10, List parameters, C6753k c6753k) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f26783a = z10;
            this.f26784b = parameters;
            this.f26785c = c6753k;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f26783a == bVar.f26783a && Intrinsics.m34617b(this.f26784b, bVar.f26784b) && Intrinsics.m34617b(this.f26785c, bVar.f26785c);
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.f26783a) * 31) + this.f26784b.hashCode()) * 31;
            C6753k c6753k = this.f26785c;
            return iHashCode + (c6753k == null ? 0 : c6753k.hashCode());
        }

        public String toString() {
            return "ParameterizedKey(isNullable=" + this.f26783a + ", parameters=" + this.f26784b + ", introspection=" + this.f26785c + ")";
        }
    }

    static {
        Class cls = Integer.TYPE;
        f26763b = new InterfaceC6758p.a(new C6757o(cls), false, null);
        f26764c = new InterfaceC6758p.a(new C6757o(cls), true, null);
        Class cls2 = Long.TYPE;
        f26765d = new InterfaceC6758p.a(new C6757o(cls2), false, null);
        f26766e = new InterfaceC6758p.a(new C6757o(cls2), true, null);
        Class cls3 = Float.TYPE;
        f26767f = new InterfaceC6758p.a(new C6757o(cls3), false, null);
        f26768g = new InterfaceC6758p.a(new C6757o(cls3), true, null);
        Class cls4 = Short.TYPE;
        f26769h = new InterfaceC6758p.a(new C6757o(cls4), false, null);
        f26770i = new InterfaceC6758p.a(new C6757o(cls4), true, null);
        Class cls5 = Double.TYPE;
        f26771j = new InterfaceC6758p.a(new C6757o(cls5), false, null);
        f26772k = new InterfaceC6758p.a(new C6757o(cls5), true, null);
        f26773l = new InterfaceC6758p.a(new C6757o(String.class), false, null);
        f26774m = new InterfaceC6758p.a(new C6757o(String.class), true, null);
        Class cls6 = Boolean.TYPE;
        f26775n = new InterfaceC6758p.a(new C6757o(cls6), false, null);
        f26776o = new InterfaceC6758p.a(new C6757o(cls6), true, null);
        f26777p = AbstractC6744b.m29588a(new Function1() { // from class: h8.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6763u.m29609e((Class) obj);
            }
        });
        f26778q = AbstractC6744b.m29588a(new Function1() { // from class: h8.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6763u.m29610f((Class) obj);
            }
        });
        f26779r = AbstractC6744b.m29588a(new Function1() { // from class: h8.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6763u.m29611g((Class) obj);
            }
        });
        f26780s = AbstractC6744b.m29588a(new Function1() { // from class: h8.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6763u.m29614j((Class) obj);
            }
        });
    }

    private C6763u() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC6758p.a m29609e(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InterfaceC6758p.a(new C6757o(type), false, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC6758p.a m29610f(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new InterfaceC6758p.a(new C6757o(type), true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final ConcurrentHashMap m29611g(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC6758p.a m29612h(Class jClass, boolean z10, C6753k c6753k) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        if (c6753k == null) {
            return z10 ? (InterfaceC6758p.a) f26778q.mo29587a(jClass) : (InterfaceC6758p.a) f26777p.mo29587a(jClass);
        }
        a aVar = new a(z10, c6753k);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f26779r.mo29587a(jClass);
        Object aVar2 = concurrentHashMap.get(aVar);
        if (aVar2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, (aVar2 = new InterfaceC6758p.a(new C6757o(jClass), z10, c6753k)))) != null) {
            aVar2 = objPutIfAbsent;
        }
        Intrinsics.m34619d(aVar2);
        return (InterfaceC6758p.a) aVar2;
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC6758p.a.C9611a m29613i(Class jClass, boolean z10, List parameters, C6753k c6753k) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        b bVar = new b(z10, parameters, c6753k);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f26780s.mo29587a(jClass);
        Object c9611a = concurrentHashMap.get(bVar);
        if (c9611a == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(bVar, (c9611a = new InterfaceC6758p.a.C9611a(new C6757o(jClass), z10, parameters, c6753k)))) != null) {
            c9611a = objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(c9611a, "getOrPut(...)");
        return (InterfaceC6758p.a.C9611a) c9611a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final ConcurrentHashMap m29614j(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }
}
