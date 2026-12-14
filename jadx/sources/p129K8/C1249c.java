package p129K8;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p105I8.C0984d;
import p105I8.C0995o;
import p105I8.EnumC0992l;
import p117J8.AbstractC1103f;
import p449k9.AbstractC7921e;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p449k9.C7924h;
import p449k9.C7925i;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: K8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1249c {

    /* JADX INFO: renamed from: a */
    public static final C1249c f4098a;

    /* JADX INFO: renamed from: b */
    private static final String f4099b;

    /* JADX INFO: renamed from: c */
    private static final String f4100c;

    /* JADX INFO: renamed from: d */
    private static final String f4101d;

    /* JADX INFO: renamed from: e */
    private static final String f4102e;

    /* JADX INFO: renamed from: f */
    private static final C7918b f4103f;

    /* JADX INFO: renamed from: g */
    private static final C7919c f4104g;

    /* JADX INFO: renamed from: h */
    private static final C7918b f4105h;

    /* JADX INFO: renamed from: i */
    private static final C7918b f4106i;

    /* JADX INFO: renamed from: j */
    private static final C7918b f4107j;

    /* JADX INFO: renamed from: k */
    private static final HashMap f4108k;

    /* JADX INFO: renamed from: l */
    private static final HashMap f4109l;

    /* JADX INFO: renamed from: m */
    private static final HashMap f4110m;

    /* JADX INFO: renamed from: n */
    private static final HashMap f4111n;

    /* JADX INFO: renamed from: o */
    private static final HashMap f4112o;

    /* JADX INFO: renamed from: p */
    private static final HashMap f4113p;

    /* JADX INFO: renamed from: q */
    private static final List f4114q;

    /* JADX INFO: renamed from: K8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C7918b f4115a;

        /* JADX INFO: renamed from: b */
        private final C7918b f4116b;

        /* JADX INFO: renamed from: c */
        private final C7918b f4117c;

        public a(C7918b javaClass, C7918b kotlinReadOnly, C7918b kotlinMutable) {
            Intrinsics.checkNotNullParameter(javaClass, "javaClass");
            Intrinsics.checkNotNullParameter(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.checkNotNullParameter(kotlinMutable, "kotlinMutable");
            this.f4115a = javaClass;
            this.f4116b = kotlinReadOnly;
            this.f4117c = kotlinMutable;
        }

        /* JADX INFO: renamed from: a */
        public final C7918b m4692a() {
            return this.f4115a;
        }

        /* JADX INFO: renamed from: b */
        public final C7918b m4693b() {
            return this.f4116b;
        }

        /* JADX INFO: renamed from: c */
        public final C7918b m4694c() {
            return this.f4117c;
        }

        /* JADX INFO: renamed from: d */
        public final C7918b m4695d() {
            return this.f4115a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f4115a, aVar.f4115a) && Intrinsics.m34617b(this.f4116b, aVar.f4116b) && Intrinsics.m34617b(this.f4117c, aVar.f4117c);
        }

        public int hashCode() {
            return (((this.f4115a.hashCode() * 31) + this.f4116b.hashCode()) * 31) + this.f4117c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f4115a + ", kotlinReadOnly=" + this.f4116b + ", kotlinMutable=" + this.f4117c + ')';
        }
    }

    static {
        C1249c c1249c = new C1249c();
        f4098a = c1249c;
        StringBuilder sb2 = new StringBuilder();
        AbstractC1103f.a aVar = AbstractC1103f.a.f3547f;
        sb2.append(aVar.m4200b());
        sb2.append('.');
        sb2.append(aVar.m4199a());
        f4099b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        AbstractC1103f.b bVar = AbstractC1103f.b.f3548f;
        sb3.append(bVar.m4200b());
        sb3.append('.');
        sb3.append(bVar.m4199a());
        f4100c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        AbstractC1103f.d dVar = AbstractC1103f.d.f3550f;
        sb4.append(dVar.m4200b());
        sb4.append('.');
        sb4.append(dVar.m4199a());
        f4101d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        AbstractC1103f.c cVar = AbstractC1103f.c.f3549f;
        sb5.append(cVar.m4200b());
        sb5.append('.');
        sb5.append(cVar.m4199a());
        f4102e = sb5.toString();
        C7918b.a aVar2 = C7918b.f30495d;
        C7918b c7918bM34146c = aVar2.m34146c(new C7919c("kotlin.jvm.functions.FunctionN"));
        f4103f = c7918bM34146c;
        f4104g = c7918bM34146c.m34135a();
        C7925i c7925i = C7925i.f30578a;
        f4105h = c7925i.m34201k();
        f4106i = c7925i.m34200j();
        f4107j = c1249c.m4682g(Class.class);
        f4108k = new HashMap();
        f4109l = new HashMap();
        f4110m = new HashMap();
        f4111n = new HashMap();
        f4112o = new HashMap();
        f4113p = new HashMap();
        C7918b c7918bM34146c2 = aVar2.m34146c(C0995o.a.f3182W);
        a aVar3 = new a(c1249c.m4682g(Iterable.class), c7918bM34146c2, new C7918b(c7918bM34146c2.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3195e0, c7918bM34146c2.m34139f()), false));
        C7918b c7918bM34146c3 = aVar2.m34146c(C0995o.a.f3180V);
        a aVar4 = new a(c1249c.m4682g(Iterator.class), c7918bM34146c3, new C7918b(c7918bM34146c3.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3193d0, c7918bM34146c3.m34139f()), false));
        C7918b c7918bM34146c4 = aVar2.m34146c(C0995o.a.f3183X);
        a aVar5 = new a(c1249c.m4682g(Collection.class), c7918bM34146c4, new C7918b(c7918bM34146c4.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3197f0, c7918bM34146c4.m34139f()), false));
        C7918b c7918bM34146c5 = aVar2.m34146c(C0995o.a.f3184Y);
        a aVar6 = new a(c1249c.m4682g(List.class), c7918bM34146c5, new C7918b(c7918bM34146c5.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3199g0, c7918bM34146c5.m34139f()), false));
        C7918b c7918bM34146c6 = aVar2.m34146c(C0995o.a.f3187a0);
        a aVar7 = new a(c1249c.m4682g(Set.class), c7918bM34146c6, new C7918b(c7918bM34146c6.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3203i0, c7918bM34146c6.m34139f()), false));
        C7918b c7918bM34146c7 = aVar2.m34146c(C0995o.a.f3185Z);
        a aVar8 = new a(c1249c.m4682g(ListIterator.class), c7918bM34146c7, new C7918b(c7918bM34146c7.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3201h0, c7918bM34146c7.m34139f()), false));
        C7919c c7919c = C0995o.a.f3189b0;
        C7918b c7918bM34146c8 = aVar2.m34146c(c7919c);
        a aVar9 = new a(c1249c.m4682g(Map.class), c7918bM34146c8, new C7918b(c7918bM34146c8.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3205j0, c7918bM34146c8.m34139f()), false));
        C7918b c7918bM34137d = aVar2.m34146c(c7919c).m34137d(C0995o.a.f3191c0.m34152f());
        List listP = CollectionsKt.m34530p(aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(c1249c.m4682g(Map.Entry.class), c7918bM34137d, new C7918b(c7918bM34137d.m34139f(), AbstractC7921e.m34177g(C0995o.a.f3207k0, c7918bM34137d.m34139f()), false)));
        f4114q = listP;
        c1249c.m4681f(Object.class, C0995o.a.f3188b);
        c1249c.m4681f(String.class, C0995o.a.f3200h);
        c1249c.m4681f(CharSequence.class, C0995o.a.f3198g);
        c1249c.m4680e(Throwable.class, C0995o.a.f3226u);
        c1249c.m4681f(Cloneable.class, C0995o.a.f3192d);
        c1249c.m4681f(Number.class, C0995o.a.f3220r);
        c1249c.m4680e(Comparable.class, C0995o.a.f3228v);
        c1249c.m4681f(Enum.class, C0995o.a.f3222s);
        c1249c.m4680e(Annotation.class, C0995o.a.f3150G);
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            f4098a.m4679d((a) it.next());
        }
        for (EnumC9062e enumC9062e : EnumC9062e.values()) {
            C1249c c1249c2 = f4098a;
            C7918b.a aVar10 = C7918b.f30495d;
            C7919c c7919cM38828h = enumC9062e.m38828h();
            Intrinsics.checkNotNullExpressionValue(c7919cM38828h, "getWrapperFqName(...)");
            C7918b c7918bM34146c9 = aVar10.m34146c(c7919cM38828h);
            EnumC0992l enumC0992lM38827f = enumC9062e.m38827f();
            Intrinsics.checkNotNullExpressionValue(enumC0992lM38827f, "getPrimitiveType(...)");
            c1249c2.m4676a(c7918bM34146c9, aVar10.m34146c(C0995o.m3821c(enumC0992lM38827f)));
        }
        for (C7918b c7918b : C0984d.f3050a.m3685a()) {
            f4098a.m4676a(C7918b.f30495d.m34146c(new C7919c("kotlin.jvm.internal." + c7918b.m34141h().m34183b() + "CompanionObject")), c7918b.m34137d(C7924h.f30519d));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            C1249c c1249c3 = f4098a;
            c1249c3.m4676a(C7918b.f30495d.m34146c(new C7919c("kotlin.jvm.functions.Function" + i10)), C0995o.m3819a(i10));
            c1249c3.m4678c(new C7919c(f4100c + i10), f4105h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            AbstractC1103f.c cVar2 = AbstractC1103f.c.f3549f;
            f4098a.m4678c(new C7919c((cVar2.m4200b() + '.' + cVar2.m4199a()) + i11), f4105h);
        }
        C1249c c1249c4 = f4098a;
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicInt"), c1249c4.m4682g(AtomicInteger.class));
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicLong"), c1249c4.m4682g(AtomicLong.class));
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicBoolean"), c1249c4.m4682g(AtomicBoolean.class));
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicReference"), c1249c4.m4682g(AtomicReference.class));
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicIntArray"), c1249c4.m4682g(AtomicIntegerArray.class));
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicLongArray"), c1249c4.m4682g(AtomicLongArray.class));
        c1249c4.m4678c(new C7919c("kotlin.concurrent.atomics.AtomicArray"), c1249c4.m4682g(AtomicReferenceArray.class));
        c1249c4.m4678c(C0995o.a.f3190c.m34169m(), c1249c4.m4682g(Void.class));
    }

    private C1249c() {
    }

    /* JADX INFO: renamed from: a */
    private final void m4676a(C7918b c7918b, C7918b c7918b2) {
        m4677b(c7918b, c7918b2);
        m4678c(c7918b2.m34135a(), c7918b);
    }

    /* JADX INFO: renamed from: b */
    private final void m4677b(C7918b c7918b, C7918b c7918b2) {
        f4108k.put(c7918b.m34135a().m34155i(), c7918b2);
    }

    /* JADX INFO: renamed from: c */
    private final void m4678c(C7919c c7919c, C7918b c7918b) {
        f4109l.put(c7919c.m34155i(), c7918b);
    }

    /* JADX INFO: renamed from: d */
    private final void m4679d(a aVar) {
        C7918b c7918bM4692a = aVar.m4692a();
        C7918b c7918bM4693b = aVar.m4693b();
        C7918b c7918bM4694c = aVar.m4694c();
        m4676a(c7918bM4692a, c7918bM4693b);
        m4678c(c7918bM4694c.m34135a(), c7918bM4692a);
        f4112o.put(c7918bM4694c, c7918bM4693b);
        f4113p.put(c7918bM4693b, c7918bM4694c);
        C7919c c7919cM34135a = c7918bM4693b.m34135a();
        C7919c c7919cM34135a2 = c7918bM4694c.m34135a();
        f4110m.put(c7918bM4694c.m34135a().m34155i(), c7919cM34135a);
        f4111n.put(c7919cM34135a.m34155i(), c7919cM34135a2);
    }

    /* JADX INFO: renamed from: e */
    private final void m4680e(Class cls, C7919c c7919c) {
        m4676a(m4682g(cls), C7918b.f30495d.m34146c(c7919c));
    }

    /* JADX INFO: renamed from: f */
    private final void m4681f(Class cls, C7920d c7920d) {
        m4680e(cls, c7920d.m34169m());
    }

    /* JADX INFO: renamed from: g */
    private final C7918b m4682g(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            C7918b.a aVar = C7918b.f30495d;
            String canonicalName = cls.getCanonicalName();
            Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
            return aVar.m34146c(new C7919c(canonicalName));
        }
        C7918b c7918bM4682g = m4682g(declaringClass);
        C7922f c7922fM34180f = C7922f.m34180f(cls.getSimpleName());
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        return c7918bM4682g.m34137d(c7922fM34180f);
    }

    /* JADX INFO: renamed from: j */
    private final boolean m4683j(C7920d c7920d, String str) {
        Integer intOrNull;
        String strM34160a = c7920d.m34160a();
        if (!StringsKt.m35015K(strM34160a, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strM34160a.substring(str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return (StringsKt.m34855L0(strSubstring, '0', false, 2, null) || (intOrNull = StringsKt.toIntOrNull(strSubstring)) == null || intOrNull.intValue() < 23) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public final C7919c m4684h() {
        return f4104g;
    }

    /* JADX INFO: renamed from: i */
    public final List m4685i() {
        return f4114q;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4686k(C7920d c7920d) {
        return f4110m.containsKey(c7920d);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m4687l(C7920d c7920d) {
        return f4111n.containsKey(c7920d);
    }

    /* JADX INFO: renamed from: m */
    public final C7918b m4688m(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return (C7918b) f4108k.get(fqName.m34155i());
    }

    /* JADX INFO: renamed from: n */
    public final C7918b m4689n(C7920d kotlinFqName) {
        Intrinsics.checkNotNullParameter(kotlinFqName, "kotlinFqName");
        if (m4683j(kotlinFqName, f4099b)) {
            return f4103f;
        }
        if (m4683j(kotlinFqName, f4101d)) {
            return f4103f;
        }
        if (m4683j(kotlinFqName, f4100c)) {
            return f4105h;
        }
        return m4683j(kotlinFqName, f4102e) ? f4105h : (C7918b) f4109l.get(kotlinFqName);
    }

    /* JADX INFO: renamed from: o */
    public final C7919c m4690o(C7920d c7920d) {
        return (C7919c) f4110m.get(c7920d);
    }

    /* JADX INFO: renamed from: p */
    public final C7919c m4691p(C7920d c7920d) {
        return (C7919c) f4111n.get(c7920d);
    }
}
