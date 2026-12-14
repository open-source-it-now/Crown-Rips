package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0199h;
import p022B9.InterfaceC0201j;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p154M9.AbstractC1567i;
import p237T8.InterfaceC2378b;
import p249U8.InterfaceC2561u;
import p285X8.C2873k;
import p336b9.EnumC4012D;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4033u;
import p359d9.AbstractC6079w;
import p359d9.InterfaceC6078v;
import p359d9.InterfaceC6080x;
import p372e9.C6200a;
import p410h9.C6768c;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p449k9.C7924h;
import p462l8.C8206k;
import p586v9.C9255d;

/* JADX INFO: renamed from: Y8.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3009G extends AbstractC3031b0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC4033u f10805n;

    /* JADX INFO: renamed from: o */
    private final C3006D f10806o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC0201j f10807p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0199h f10808q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y8.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final C7922f f10809a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC4019g f10810b;

        public a(C7922f name, InterfaceC4019g interfaceC4019g) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f10809a = name;
            this.f10810b = interfaceC4019g;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC4019g m11642a() {
            return this.f10810b;
        }

        /* JADX INFO: renamed from: b */
        public final C7922f m11643b() {
            return this.f10809a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.m34617b(this.f10809a, ((a) obj).f10809a);
        }

        public int hashCode() {
            return this.f10809a.hashCode();
        }
    }

    /* JADX INFO: renamed from: Y8.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b {

        /* JADX INFO: renamed from: Y8.G$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            private final InterfaceC1393e f10811a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC1393e descriptor) {
                super(null);
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                this.f10811a = descriptor;
            }

            /* JADX INFO: renamed from: a */
            public final InterfaceC1393e m11644a() {
                return this.f10811a;
            }
        }

        /* JADX INFO: renamed from: Y8.G$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9548b extends b {

            /* JADX INFO: renamed from: a */
            public static final C9548b f10812a = new C9548b();

            private C9548b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: Y8.G$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f10813a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3009G(C2873k c10, InterfaceC4033u jPackage, C3006D ownerDescriptor) {
        super(c10);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f10805n = jPackage;
        this.f10806o = ownerDescriptor;
        this.f10807p = c10.m11230e().mo769f(new C3007E(c10, this));
        this.f10808q = c10.m11230e().mo772i(new C3008F(this, c10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final InterfaceC1393e m11628i0(C3009G c3009g, C2873k c2873k, a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C7918b c7918b = new C7918b(c3009g.mo11635R().mo5180d(), request.m11643b());
        InterfaceC6078v.a aVarMo8088b = request.m11642a() != null ? c2873k.m11226a().m11200j().mo8088b(request.m11642a(), c3009g.m11630m0()) : c2873k.m11226a().m11200j().mo8087a(c7918b, c3009g.m11630m0());
        InterfaceC6080x interfaceC6080xM25801a = aVarMo8088b != null ? aVarMo8088b.m25801a() : null;
        C7918b c7918bMo8084g = interfaceC6080xM25801a != null ? interfaceC6080xM25801a.mo8084g() : null;
        if (c7918bMo8084g != null && (c7918bMo8084g.m34143j() || c7918bMo8084g.m34142i())) {
            return null;
        }
        b bVarM11632p0 = c3009g.m11632p0(interfaceC6080xM25801a);
        if (bVarM11632p0 instanceof b.a) {
            return ((b.a) bVarM11632p0).m11644a();
        }
        if (bVarM11632p0 instanceof b.c) {
            return null;
        }
        if (!(bVarM11632p0 instanceof b.C9548b)) {
            throw new C8206k();
        }
        InterfaceC4019g interfaceC4019gM11642a = request.m11642a();
        if (interfaceC4019gM11642a == null) {
            interfaceC4019gM11642a = c2873k.m11226a().m11194d().mo8075a(new InterfaceC2561u.a(c7918b, null, null, 4, null));
        }
        InterfaceC4019g interfaceC4019g = interfaceC4019gM11642a;
        if ((interfaceC4019g != null ? interfaceC4019g.mo8309I() : null) != EnumC4012D.BINARY) {
            C7919c c7919cMo8319d = interfaceC4019g != null ? interfaceC4019g.mo8319d() : null;
            if (c7919cMo8319d == null || c7919cMo8319d.m34149c() || !Intrinsics.m34617b(c7919cMo8319d.m34150d(), c3009g.mo11635R().mo5180d())) {
                return null;
            }
            C3044n c3044n = new C3044n(c2873k, c3009g.mo11635R(), interfaceC4019g, null, 8, null);
            c2873k.m11226a().m11195e().mo9971a(c3044n);
            return c3044n;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + interfaceC4019g + "\nClassId: " + c7918b + "\nfindKotlinClass(JavaClass) = " + AbstractC6079w.m25803a(c2873k.m11226a().m11200j(), interfaceC4019g, c3009g.m11630m0()) + "\nfindKotlinClass(ClassId) = " + AbstractC6079w.m25804b(c2873k.m11226a().m11200j(), c7918b, c3009g.m11630m0()) + '\n');
    }

    /* JADX INFO: renamed from: j0 */
    private final InterfaceC1393e m11629j0(C7922f c7922f, InterfaceC4019g interfaceC4019g) {
        if (!C7924h.f30516a.m34190a(c7922f)) {
            return null;
        }
        Set set = (Set) this.f10807p.invoke();
        if (interfaceC4019g != null || set == null || set.contains(c7922f.m34183b())) {
            return (InterfaceC1393e) this.f10808q.invoke(new a(c7922f, interfaceC4019g));
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    private final C6768c m11630m0() {
        return m11680L().m11226a().m11192b().m25757f().m40192g().mo40214g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final Set m11631o0(C2873k c2873k, C3009G c3009g) {
        return c2873k.m11226a().m11194d().mo8076b(c3009g.mo11635R().mo5180d());
    }

    /* JADX INFO: renamed from: p0 */
    private final b m11632p0(InterfaceC6080x interfaceC6080x) {
        if (interfaceC6080x == null) {
            return b.C9548b.f10812a;
        }
        if (interfaceC6080x.mo8082d().m26557c() != C6200a.a.CLASS) {
            return b.c.f10813a;
        }
        InterfaceC1393e interfaceC1393eM25759n = m11680L().m11226a().m11192b().m25759n(interfaceC6080x);
        return interfaceC1393eM25759n != null ? new b.a(interfaceC1393eM25759n) : b.C9548b.f10812a;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: B */
    protected void mo11633B(Collection result, C7922f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: D */
    protected Set mo11634D(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return AbstractC7953V.m34364e();
    }

    @Override // p297Y8.AbstractC3022U, p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return CollectionsKt.m34527m();
    }

    @Override // p297Y8.AbstractC3022U, p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        C9255d.a aVar = C9255d.f34785c;
        if (!kindFilter.m39709a(aVar.m39718e() | aVar.m39716c())) {
            return CollectionsKt.m34527m();
        }
        Iterable iterable = (Iterable) m11679K().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC1409m interfaceC1409m = (InterfaceC1409m) obj;
            if (interfaceC1409m instanceof InterfaceC1393e) {
                C7922f name = ((InterfaceC1393e) interfaceC1409m).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC1393e m11636k0(InterfaceC4019g javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return m11629j0(javaClass.getName(), javaClass);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1393e mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return m11629j0(name, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C3006D mo11635R() {
        return this.f10806o;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: v */
    protected Set mo11639v(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (!kindFilter.m39709a(C9255d.f34785c.m39718e())) {
            return AbstractC7953V.m34364e();
        }
        Set set = (Set) this.f10807p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(C7922f.m34180f((String) it.next()));
            }
            return hashSet;
        }
        InterfaceC4033u interfaceC4033u = this.f10805n;
        if (function1 == null) {
            function1 = AbstractC1567i.m5879k();
        }
        Collection<InterfaceC4019g> collectionMo8238r = interfaceC4033u.mo8238r(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC4019g interfaceC4019g : collectionMo8238r) {
            C7922f name = interfaceC4019g.mo8309I() == EnumC4012D.SOURCE ? null : interfaceC4019g.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: x */
    protected Set mo11640x(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return AbstractC7953V.m34364e();
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: z */
    protected InterfaceC3032c mo11641z() {
        return InterfaceC3032c.a.f10867a;
    }
}
