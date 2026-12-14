package kotlin.jvm.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.EnumC8077q;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p462l8.C8206k;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: kotlin.jvm.internal.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8018N implements InterfaceC8075o {

    /* JADX INFO: renamed from: e */
    public static final a f30733e = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC8065e f30734a;

    /* JADX INFO: renamed from: b */
    private final List f30735b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8075o f30736c;

    /* JADX INFO: renamed from: d */
    private final int f30737d;

    /* JADX INFO: renamed from: kotlin.jvm.internal.N$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: kotlin.jvm.internal.N$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30738a;

        static {
            int[] iArr = new int[EnumC8077q.values().length];
            try {
                iArr[EnumC8077q.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8077q.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8077q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30738a = iArr;
        }
    }

    public C8018N(InterfaceC8065e classifier, List arguments, InterfaceC8075o interfaceC8075o, int i10) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f30734a = classifier;
        this.f30735b = arguments;
        this.f30736c = interfaceC8075o;
        this.f30737d = i10;
    }

    /* JADX INFO: renamed from: h */
    private final String m34656h(KTypeProjection kTypeProjection) {
        String strValueOf;
        if (kTypeProjection.m34726d() == null) {
            return "*";
        }
        InterfaceC8075o interfaceC8075oM34725c = kTypeProjection.m34725c();
        C8018N c8018n = interfaceC8075oM34725c instanceof C8018N ? (C8018N) interfaceC8075oM34725c : null;
        if (c8018n == null || (strValueOf = c8018n.m34657k(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.m34725c());
        }
        int i10 = b.f30738a[kTypeProjection.m34726d().ordinal()];
        if (i10 == 1) {
            return strValueOf;
        }
        if (i10 == 2) {
            return "in " + strValueOf;
        }
        if (i10 != 3) {
            throw new C8206k();
        }
        return "out " + strValueOf;
    }

    /* JADX INFO: renamed from: k */
    private final String m34657k(boolean z10) {
        String name;
        InterfaceC8065e interfaceC8065eMo2694j = mo2694j();
        InterfaceC8064d interfaceC8064d = interfaceC8065eMo2694j instanceof InterfaceC8064d ? (InterfaceC8064d) interfaceC8065eMo2694j : null;
        Class clsM39842b = interfaceC8064d != null ? AbstractC9303a.m39842b(interfaceC8064d) : null;
        if (clsM39842b == null) {
            name = mo2694j().toString();
        } else if ((this.f30737d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsM39842b.isArray()) {
            name = m34659o(clsM39842b);
        } else if (z10 && clsM39842b.isPrimitive()) {
            InterfaceC8065e interfaceC8065eMo2694j2 = mo2694j();
            Intrinsics.m34620e(interfaceC8065eMo2694j2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = AbstractC9303a.m39843c((InterfaceC8064d) interfaceC8065eMo2694j2).getName();
        } else {
            name = clsM39842b.getName();
        }
        String str = name + (mo2693e().isEmpty() ? "" : CollectionsKt.m34297s0(mo2693e(), ", ", "<", ">", 0, null, new Function1() { // from class: kotlin.jvm.internal.M
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8018N.m34658n(this.f30732a, (KTypeProjection) obj);
            }
        }, 24, null)) + (mo2692d() ? "?" : "");
        InterfaceC8075o interfaceC8075o = this.f30736c;
        if (interfaceC8075o instanceof C8018N) {
            String strM34657k = ((C8018N) interfaceC8075o).m34657k(true);
            if (!Intrinsics.m34617b(strM34657k, str)) {
                if (Intrinsics.m34617b(strM34657k, str + '?')) {
                    return str + '!';
                }
                return '(' + str + ".." + strM34657k + ')';
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final CharSequence m34658n(C8018N c8018n, KTypeProjection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c8018n.m34656h(it);
    }

    /* JADX INFO: renamed from: o */
    private final String m34659o(Class cls) {
        if (Intrinsics.m34617b(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.m34617b(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.m34617b(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.m34617b(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.m34617b(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.m34617b(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.m34617b(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return Intrinsics.m34617b(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @Override // kotlin.reflect.InterfaceC8075o
    /* JADX INFO: renamed from: d */
    public boolean mo2692d() {
        return (this.f30737d & 1) != 0;
    }

    @Override // kotlin.reflect.InterfaceC8075o
    /* JADX INFO: renamed from: e */
    public List mo2693e() {
        return this.f30735b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8018N)) {
            return false;
        }
        C8018N c8018n = (C8018N) obj;
        return Intrinsics.m34617b(mo2694j(), c8018n.mo2694j()) && Intrinsics.m34617b(mo2693e(), c8018n.mo2693e()) && Intrinsics.m34617b(this.f30736c, c8018n.f30736c) && this.f30737d == c8018n.f30737d;
    }

    @Override // kotlin.reflect.InterfaceC8062b
    public List getAnnotations() {
        return CollectionsKt.m34527m();
    }

    public int hashCode() {
        return (((mo2694j().hashCode() * 31) + mo2693e().hashCode()) * 31) + Integer.hashCode(this.f30737d);
    }

    @Override // kotlin.reflect.InterfaceC8075o
    /* JADX INFO: renamed from: j */
    public InterfaceC8065e mo2694j() {
        return this.f30734a;
    }

    public String toString() {
        return m34657k(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8018N(InterfaceC8065e classifier, List arguments, boolean z10) {
        this(classifier, arguments, null, z10 ? 1 : 0);
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }
}
