package p058E9;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.InterfaceC0418v0;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1409m;
import p449k9.C7922f;

/* JADX INFO: renamed from: E9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0564l {

    /* JADX INFO: renamed from: a */
    public static final C0564l f1952a = new C0564l();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC1367H f1953b = C0557e.f1833a;

    /* JADX INFO: renamed from: c */
    private static final C0553a f1954c;

    /* JADX INFO: renamed from: d */
    private static final AbstractC0367S f1955d;

    /* JADX INFO: renamed from: e */
    private static final AbstractC0367S f1956e;

    /* JADX INFO: renamed from: f */
    private static final InterfaceC1384Z f1957f;

    /* JADX INFO: renamed from: g */
    private static final Set f1958g;

    static {
        String str = String.format(EnumC0554b.ERROR_CLASS.m2233b(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        C7922f c7922fM34182k = C7922f.m34182k(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34182k, "special(...)");
        f1954c = new C0553a(c7922fM34182k);
        f1955d = m2302d(EnumC0563k.f1867B, new String[0]);
        f1956e = m2302d(EnumC0563k.f1945x0, new String[0]);
        C0558f c0558f = new C0558f();
        f1957f = c0558f;
        f1958g = AbstractC7953V.m34363d(c0558f);
    }

    private C0564l() {
    }

    /* JADX INFO: renamed from: a */
    public static final C0559g m2300a(EnumC0560h kind, boolean z10, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return z10 ? new C0565m(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new C0559g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: b */
    public static final C0559g m2301b(EnumC0560h kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return m2300a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: d */
    public static final C0561i m2302d(EnumC0563k kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return f1952a.m2309g(kind, CollectionsKt.m34527m(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m2303m(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m == null) {
            return false;
        }
        C0564l c0564l = f1952a;
        return c0564l.m2304n(interfaceC1409m) || c0564l.m2304n(interfaceC1409m.mo230b()) || interfaceC1409m == f1953b;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m2304n(InterfaceC1409m interfaceC1409m) {
        return interfaceC1409m instanceof C0553a;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m2305o(AbstractC0367S abstractC0367S) {
        if (abstractC0367S == null) {
            return false;
        }
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0367S.mo1242L0();
        return (interfaceC0418v0Mo1242L0 instanceof C0562j) && ((C0562j) interfaceC0418v0Mo1242L0).m2295c() == EnumC0563k.f1873E;
    }

    /* JADX INFO: renamed from: c */
    public final C0561i m2306c(EnumC0563k kind, InterfaceC0418v0 typeConstructor, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return m2308f(kind, CollectionsKt.m34527m(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: e */
    public final C0562j m2307e(EnumC0563k kind, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new C0562j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: f */
    public final C0561i m2308f(EnumC0563k kind, List arguments, InterfaceC0418v0 typeConstructor, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new C0561i(typeConstructor, m2301b(EnumC0560h.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: g */
    public final C0561i m2309g(EnumC0563k kind, List arguments, String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return m2308f(kind, arguments, m2307e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: h */
    public final C0553a m2310h() {
        return f1954c;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC1367H m2311i() {
        return f1953b;
    }

    /* JADX INFO: renamed from: j */
    public final Set m2312j() {
        return f1958g;
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC0367S m2313k() {
        return f1956e;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC0367S m2314l() {
        return f1955d;
    }

    /* JADX INFO: renamed from: p */
    public final String m2315p(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
        AbstractC0889d.m3429z(type);
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = type.mo1242L0();
        Intrinsics.m34620e(interfaceC0418v0Mo1242L0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((C0562j) interfaceC0418v0Mo1242L0).m2296d(0);
    }
}
