package p069F8;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC8032n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8071k;
import kotlin.reflect.KTypeProjection;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p057E8.AbstractC0550b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;
import p213R8.AbstractC2182f;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p462l8.C8207l;
import p462l8.EnumC8205j;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: F8.U0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0679U0 implements InterfaceC8032n {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ InterfaceC8071k[] f2239e = {C8010F.m34605h(new C8042x(C0679U0.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0)), C8010F.m34605h(new C8042x(C0679U0.class, "arguments", "getArguments()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a */
    private final AbstractC0367S f2240a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0692a1.a f2241b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0692a1.a f2242c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0692a1.a f2243d;

    /* JADX INFO: renamed from: F8.U0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2244a;

        static {
            int[] iArr = new int[EnumC0362N0.values().length];
            try {
                iArr[EnumC0362N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0362N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0362N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2244a = iArr;
        }
    }

    public C0679U0(AbstractC0367S type, Function0 function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f2240a = type;
        AbstractC0692a1.a aVarM2783c = null;
        AbstractC0692a1.a aVar = function0 instanceof AbstractC0692a1.a ? (AbstractC0692a1.a) function0 : null;
        if (aVar != null) {
            aVarM2783c = aVar;
        } else if (function0 != null) {
            aVarM2783c = AbstractC0692a1.m2783c(function0);
        }
        this.f2241b = aVarM2783c;
        this.f2242c = AbstractC0692a1.m2783c(new C0672Q0(this));
        this.f2243d = AbstractC0692a1.m2783c(new C0673R0(this, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final List m2686o(C0679U0 c0679u0, Function0 function0) {
        KTypeProjection kTypeProjectionM34730d;
        List listMo1240J0 = c0679u0.f2240a.mo1240J0();
        if (listMo1240J0.isEmpty()) {
            return CollectionsKt.m34527m();
        }
        Lazy lazyB = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0675S0(c0679u0));
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo1240J0, 10));
        int i10 = 0;
        for (Object obj : listMo1240J0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) obj;
            if (interfaceC0338B0.mo1268c()) {
                kTypeProjectionM34730d = KTypeProjection.INSTANCE.m34729c();
            } else {
                AbstractC0367S type = interfaceC0338B0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                C0679U0 c0679u1 = new C0679U0(type, function0 == null ? null : new C0677T0(c0679u0, i10, lazyB));
                int i12 = a.f2244a[interfaceC0338B0.mo1267b().ordinal()];
                if (i12 == 1) {
                    kTypeProjectionM34730d = KTypeProjection.INSTANCE.m34730d(c0679u1);
                } else if (i12 == 2) {
                    kTypeProjectionM34730d = KTypeProjection.INSTANCE.m34727a(c0679u1);
                } else {
                    if (i12 != 3) {
                        throw new C8206k();
                    }
                    kTypeProjectionM34730d = KTypeProjection.INSTANCE.m34728b(c0679u1);
                }
            }
            arrayList.add(kTypeProjectionM34730d);
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final List m2687q(C0679U0 c0679u0) {
        Type typeMo2695p = c0679u0.mo2695p();
        Intrinsics.m34619d(typeMo2695p);
        return AbstractC2182f.m8279h(typeMo2695p);
    }

    /* JADX INFO: renamed from: u */
    private static final List m2688u(Lazy lazy) {
        return (List) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Type m2689v(C0679U0 c0679u0, int i10, Lazy lazy) {
        Type typeMo2695p = c0679u0.mo2695p();
        if (typeMo2695p instanceof Class) {
            Class cls = (Class) typeMo2695p;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            Intrinsics.m34619d(componentType);
            return componentType;
        }
        if (typeMo2695p instanceof GenericArrayType) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeMo2695p).getGenericComponentType();
                Intrinsics.m34619d(genericComponentType);
                return genericComponentType;
            }
            throw new C0687Y0("Array type has been queried for a non-0th argument: " + c0679u0);
        }
        if (!(typeMo2695p instanceof ParameterizedType)) {
            throw new C0687Y0("Non-generic type has been queried for arguments: " + c0679u0);
        }
        Type type = (Type) m2688u(lazy).get(i10);
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.checkNotNullExpressionValue(lowerBounds, "getLowerBounds(...)");
        Type type2 = (Type) AbstractC7967j.m34446H(lowerBounds);
        if (type2 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            type2 = (Type) AbstractC7967j.m34444G(upperBounds);
        }
        Intrinsics.m34619d(type2);
        return type2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final InterfaceC8065e m2690w(C0679U0 c0679u0) {
        return c0679u0.m2691x(c0679u0.f2240a);
    }

    /* JADX INFO: renamed from: x */
    private final InterfaceC8065e m2691x(AbstractC0367S abstractC0367S) {
        AbstractC0367S type;
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (!(interfaceC1399hMo267q instanceof InterfaceC1393e)) {
            if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
                return new C0683W0(null, (InterfaceC1410m0) interfaceC1399hMo267q);
            }
            if (!(interfaceC1399hMo267q instanceof InterfaceC1408l0)) {
                return null;
            }
            throw new C8207l("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class clsM2906q = AbstractC0719j1.m2906q((InterfaceC1393e) interfaceC1399hMo267q);
        if (clsM2906q == null) {
            return null;
        }
        if (!clsM2906q.isArray()) {
            if (AbstractC0354J0.m1351l(abstractC0367S)) {
                return new C0684X(clsM2906q);
            }
            Class clsM8280i = AbstractC2182f.m8280i(clsM2906q);
            if (clsM8280i != null) {
                clsM2906q = clsM8280i;
            }
            return new C0684X(clsM2906q);
        }
        InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) CollectionsKt.m34250H0(abstractC0367S.mo1240J0());
        if (interfaceC0338B0 == null || (type = interfaceC0338B0.getType()) == null) {
            return new C0684X(clsM2906q);
        }
        InterfaceC8065e interfaceC8065eM2691x = m2691x(type);
        if (interfaceC8065eM2691x != null) {
            return new C0684X(AbstractC0719j1.m2895f(AbstractC9303a.m39842b(AbstractC0550b.m2220a(interfaceC8065eM2691x))));
        }
        throw new C0687Y0("Cannot determine classifier for array element type: " + this);
    }

    @Override // kotlin.reflect.InterfaceC8075o
    /* JADX INFO: renamed from: d */
    public boolean mo2692d() {
        return this.f2240a.mo1243M0();
    }

    @Override // kotlin.reflect.InterfaceC8075o
    /* JADX INFO: renamed from: e */
    public List mo2693e() {
        Object objM2786b = this.f2243d.m2786b(this, f2239e[1]);
        Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
        return (List) objM2786b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0679U0)) {
            return false;
        }
        C0679U0 c0679u0 = (C0679U0) obj;
        return Intrinsics.m34617b(this.f2240a, c0679u0.f2240a) && Intrinsics.m34617b(mo2694j(), c0679u0.mo2694j()) && Intrinsics.m34617b(mo2693e(), c0679u0.mo2693e());
    }

    @Override // kotlin.reflect.InterfaceC8062b
    public List getAnnotations() {
        return AbstractC0719j1.m2894e(this.f2240a);
    }

    public int hashCode() {
        int iHashCode = this.f2240a.hashCode() * 31;
        InterfaceC8065e interfaceC8065eMo2694j = mo2694j();
        return ((iHashCode + (interfaceC8065eMo2694j != null ? interfaceC8065eMo2694j.hashCode() : 0)) * 31) + mo2693e().hashCode();
    }

    @Override // kotlin.reflect.InterfaceC8075o
    /* JADX INFO: renamed from: j */
    public InterfaceC8065e mo2694j() {
        return (InterfaceC8065e) this.f2242c.m2786b(this, f2239e[0]);
    }

    @Override // kotlin.jvm.internal.InterfaceC8032n
    /* JADX INFO: renamed from: p */
    public Type mo2695p() {
        AbstractC0692a1.a aVar = this.f2241b;
        if (aVar != null) {
            return (Type) aVar.invoke();
        }
        return null;
    }

    public String toString() {
        return C0704e1.f2304a.m2844l(this.f2240a);
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC0367S m2696y() {
        return this.f2240a;
    }

    public /* synthetic */ C0679U0(AbstractC0367S abstractC0367S, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0367S, (i10 & 2) != 0 ? null : function0);
    }
}
