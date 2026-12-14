package p069F8;

import java.util.Collection;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import kotlin.text.StringsKt;
import p141L8.InterfaceC1384Z;
import p201Q8.C2085f;
import p213R8.AbstractC2182f;
import p237T8.EnumC2380d;
import p372e9.C6200a;
import p386f9.C6518m;
import p386f9.C6520o;
import p386f9.C6526u;
import p410h9.AbstractC6771f;
import p410h9.C6768c;
import p410h9.C6773h;
import p423i9.AbstractC6878a;
import p436j9.C7799e;
import p436j9.C7802h;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p462l8.C8212q;
import p462l8.EnumC8205j;
import p474m9.AbstractC8296i;
import p586v9.InterfaceC9262k;
import p624y9.C9425K;

/* JADX INFO: renamed from: F8.v0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0744v0 extends AbstractC0700d0 {

    /* JADX INFO: renamed from: d */
    private final Class f2381d;

    /* JADX INFO: renamed from: e */
    private final Lazy f2382e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F8.v0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class a extends AbstractC0700d0.b {

        /* JADX INFO: renamed from: j */
        static final /* synthetic */ InterfaceC8071k[] f2383j = {C8010F.m34605h(new C8042x(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0)), C8010F.m34605h(new C8042x(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0)), C8010F.m34605h(new C8042x(a.class, "members", "getMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d */
        private final AbstractC0692a1.a f2384d;

        /* JADX INFO: renamed from: e */
        private final AbstractC0692a1.a f2385e;

        /* JADX INFO: renamed from: f */
        private final Lazy f2386f;

        /* JADX INFO: renamed from: g */
        private final Lazy f2387g;

        /* JADX INFO: renamed from: h */
        private final AbstractC0692a1.a f2388h;

        public a() {
            super();
            this.f2384d = AbstractC0692a1.m2783c(new C0734q0(C0744v0.this));
            this.f2385e = AbstractC0692a1.m2783c(new C0736r0(this));
            EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
            this.f2386f = AbstractC8202g.m35229b(enumC8205j, new C0738s0(this, C0744v0.this));
            this.f2387g = AbstractC8202g.m35229b(enumC8205j, new C0740t0(this));
            this.f2388h = AbstractC0692a1.m2783c(new C0742u0(C0744v0.this, this));
        }

        /* JADX INFO: renamed from: i */
        private final C2085f m2967i() {
            return (C2085f) this.f2384d.m2786b(this, f2383j[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final C2085f m2968m(C0744v0 c0744v0) {
            return C2085f.f7213c.m8085a(c0744v0.mo2717b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final Collection m2969n(C0744v0 c0744v0, a aVar) {
            return c0744v0.m2818K(aVar.m2975l(), AbstractC0700d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final C8212q m2970o(a aVar) {
            C6200a c6200aMo8082d;
            C2085f c2085fM2967i = aVar.m2967i();
            if (c2085fM2967i != null && (c6200aMo8082d = c2085fM2967i.mo8082d()) != null) {
                String[] strArrM26555a = c6200aMo8082d.m26555a();
                String[] strArrM26561g = c6200aMo8082d.m26561g();
                if (strArrM26555a != null && strArrM26561g != null) {
                    Pair pairM33926m = C7802h.m33926m(strArrM26555a, strArrM26561g);
                    return new C8212q((C7799e) pairM33926m.getFirst(), (C6518m) pairM33926m.getSecond(), c6200aMo8082d.m26558d());
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final Class m2971p(a aVar, C0744v0 c0744v0) {
            C6200a c6200aMo8082d;
            C2085f c2085fM2967i = aVar.m2967i();
            String strM26559e = (c2085fM2967i == null || (c6200aMo8082d = c2085fM2967i.mo8082d()) == null) ? null : c6200aMo8082d.m26559e();
            if (strM26559e == null || strM26559e.length() <= 0) {
                return null;
            }
            return c0744v0.mo2717b().getClassLoader().loadClass(StringsKt.m35008D(strM26559e, '/', '.', false, 4, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final InterfaceC9262k m2972q(a aVar) {
            C2085f c2085fM2967i = aVar.m2967i();
            return c2085fM2967i != null ? aVar.m2826b().m8097c().m8064a(c2085fM2967i) : InterfaceC9262k.b.f34826b;
        }

        /* JADX INFO: renamed from: j */
        public final C8212q m2973j() {
            return (C8212q) this.f2387g.getValue();
        }

        /* JADX INFO: renamed from: k */
        public final Class m2974k() {
            return (Class) this.f2386f.getValue();
        }

        /* JADX INFO: renamed from: l */
        public final InterfaceC9262k m2975l() {
            Object objM2786b = this.f2385e.m2786b(this, f2383j[1]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (InterfaceC9262k) objM2786b;
        }
    }

    /* JADX INFO: renamed from: F8.v0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final b f2390a = new b();

        b() {
            super(2, C9425K.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1384Z invoke(C9425K p10, C6520o p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return p10.m40103u(p11);
        }
    }

    public C0744v0(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f2381d = jClass;
        this.f2382e = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0732p0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final a m2960T(C0744v0 c0744v0) {
        return c0744v0.new a();
    }

    /* JADX INFO: renamed from: U */
    private final InterfaceC9262k m2961U() {
        return ((a) this.f2382e.getValue()).m2975l();
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: H */
    public Collection mo2711H() {
        return CollectionsKt.m34527m();
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: I */
    public Collection mo2712I(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m2961U().mo257c(name, EnumC2380d.FROM_REFLECTION);
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: J */
    public InterfaceC1384Z mo2713J(int i10) {
        C8212q c8212qM2973j = ((a) this.f2382e.getValue()).m2973j();
        if (c8212qM2973j != null) {
            C7799e c7799e = (C7799e) c8212qM2973j.m35243a();
            C6518m c6518m = (C6518m) c8212qM2973j.m35244b();
            C6768c c6768c = (C6768c) c8212qM2973j.m35245c();
            AbstractC8296i.f packageLocalVariable = AbstractC6878a.f27203n;
            Intrinsics.checkNotNullExpressionValue(packageLocalVariable, "packageLocalVariable");
            C6520o c6520o = (C6520o) AbstractC6771f.m29647b(c6518m, packageLocalVariable, i10);
            if (c6520o != null) {
                Class clsMo2717b = mo2717b();
                C6526u c6526uM28228W = c6518m.m28228W();
                Intrinsics.checkNotNullExpressionValue(c6526uM28228W, "getTypeTable(...)");
                return (InterfaceC1384Z) AbstractC0719j1.m2897h(clsMo2717b, c6520o, c7799e, new C6773h(c6526uM28228W), c6768c, b.f2390a);
            }
        }
        return null;
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: L */
    protected Class mo2819L() {
        Class clsM2974k = ((a) this.f2382e.getValue()).m2974k();
        return clsM2974k == null ? mo2717b() : clsM2974k;
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: M */
    public Collection mo2714M(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m2961U().mo256a(name, EnumC2380d.FROM_REFLECTION);
    }

    @Override // kotlin.jvm.internal.InterfaceC8023e
    /* JADX INFO: renamed from: b */
    public Class mo2717b() {
        return this.f2381d;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0744v0) && Intrinsics.m34617b(mo2717b(), ((C0744v0) obj).mo2717b());
    }

    public int hashCode() {
        return mo2717b().hashCode();
    }

    public String toString() {
        return "file class " + AbstractC2182f.m8276e(mo2717b()).m34135a();
    }
}
