package p347c9;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p359d9.C6052F;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: c9.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4125f0 {

    /* JADX INFO: renamed from: a */
    private static final C4128h f16845a = new C4128h(EnumC4134k.NULLABLE, null, false, false, 8, null);

    /* JADX INFO: renamed from: b */
    private static final C4128h f16846b;

    /* JADX INFO: renamed from: c */
    private static final C4128h f16847c;

    /* JADX INFO: renamed from: d */
    private static final Map f16848d;

    static {
        EnumC4134k enumC4134k = EnumC4134k.NOT_NULL;
        f16846b = new C4128h(enumC4134k, null, false, false, 8, null);
        f16847c = new C4128h(enumC4134k, null, true, false, 8, null);
        C6052F c6052f = C6052F.f22910a;
        String strM25641h = c6052f.m25641h("Object");
        String strM25640g = c6052f.m25640g("Predicate");
        String strM25640g2 = c6052f.m25640g("Function");
        String strM25640g3 = c6052f.m25640g("Consumer");
        String strM25640g4 = c6052f.m25640g("BiFunction");
        String strM25640g5 = c6052f.m25640g("BiConsumer");
        String strM25640g6 = c6052f.m25640g("UnaryOperator");
        String strM25642i = c6052f.m25642i("stream/Stream");
        String strM25642i2 = c6052f.m25642i("Optional");
        C4141n0 c4141n0 = new C4141n0();
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, c6052f.m25642i("Iterator")), "forEachRemaining", null, new C4138m(strM25640g3), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, c6052f.m25641h("Iterable")), "spliterator", null, new C4157x(c6052f), 2, null);
        C4141n0.a aVar = new C4141n0.a(c4141n0, c6052f.m25642i("Collection"));
        C4141n0.a.m18679b(aVar, "removeIf", null, new C4097I(strM25640g), 2, null);
        C4141n0.a.m18679b(aVar, "stream", null, new C4108U(strM25642i), 2, null);
        C4141n0.a.m18679b(aVar, "parallelStream", null, new C4113Z(strM25642i), 2, null);
        C4141n0.a aVar2 = new C4141n0.a(c4141n0, c6052f.m25642i("List"));
        C4141n0.a.m18679b(aVar2, "replaceAll", null, new C4115a0(strM25640g6), 2, null);
        aVar2.m18680a("addFirst", "2.1", new C4117b0(strM25641h));
        aVar2.m18680a("addLast", "2.1", new C4119c0(strM25641h));
        aVar2.m18680a("removeFirst", "2.1", new C4121d0(strM25641h));
        aVar2.m18680a("removeLast", "2.1", new C4123e0(strM25641h));
        C4141n0.a aVar3 = new C4141n0.a(c4141n0, c6052f.m25642i("LinkedList"));
        aVar3.m18680a("addFirst", "2.1", new C4140n(strM25641h));
        aVar3.m18680a("addLast", "2.1", new C4142o(strM25641h));
        aVar3.m18680a("removeFirst", "2.1", new C4144p(strM25641h));
        aVar3.m18680a("removeLast", "2.1", new C4146q(strM25641h));
        C4141n0.a aVar4 = new C4141n0.a(c4141n0, c6052f.m25642i("LinkedHashSet"));
        aVar4.m18680a("addFirst", "2.2", new C4148r(strM25641h));
        aVar4.m18680a("addLast", "2.2", new C4150s(strM25641h));
        aVar4.m18680a("removeFirst", "2.2", new C4152t(strM25641h));
        aVar4.m18680a("removeLast", "2.2", new C4154u(strM25641h));
        aVar4.m18680a("getFirst", "2.2", new C4155v(strM25641h));
        aVar4.m18680a("getLast", "2.2", new C4156w(strM25641h));
        C4141n0.a aVar5 = new C4141n0.a(c4141n0, c6052f.m25642i("Map"));
        C4141n0.a.m18679b(aVar5, "forEach", null, new C4158y(strM25640g5), 2, null);
        C4141n0.a.m18679b(aVar5, "putIfAbsent", null, new C4159z(strM25641h), 2, null);
        C4141n0.a.m18679b(aVar5, "replace", null, new C4089A(strM25641h), 2, null);
        C4141n0.a.m18679b(aVar5, "replace", null, new C4090B(strM25641h), 2, null);
        C4141n0.a.m18679b(aVar5, "replaceAll", null, new C4091C(strM25640g4), 2, null);
        C4141n0.a.m18679b(aVar5, "compute", null, new C4092D(strM25641h, strM25640g4), 2, null);
        C4141n0.a.m18679b(aVar5, "computeIfAbsent", null, new C4093E(strM25641h, strM25640g2), 2, null);
        C4141n0.a.m18679b(aVar5, "computeIfPresent", null, new C4094F(strM25641h, strM25640g4), 2, null);
        C4141n0.a.m18679b(aVar5, "merge", null, new C4095G(strM25641h, strM25640g4), 2, null);
        C4141n0.a aVar6 = new C4141n0.a(c4141n0, c6052f.m25642i("LinkedHashMap"));
        aVar6.m18680a("putFirst", "2.2", new C4096H(strM25641h));
        aVar6.m18680a("putLast", "2.2", new C4098J(strM25641h));
        C4141n0.a aVar7 = new C4141n0.a(c4141n0, strM25642i2);
        C4141n0.a.m18679b(aVar7, "empty", null, new C4099K(strM25642i2), 2, null);
        C4141n0.a.m18679b(aVar7, "of", null, new C4100L(strM25641h, strM25642i2), 2, null);
        C4141n0.a.m18679b(aVar7, "ofNullable", null, new C4101M(strM25641h, strM25642i2), 2, null);
        C4141n0.a.m18679b(aVar7, "get", null, new C4102N(strM25641h), 2, null);
        C4141n0.a.m18679b(aVar7, "ifPresent", null, new C4103O(strM25640g3), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, c6052f.m25641h("ref/Reference")), "get", null, new C4104P(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, strM25640g), "test", null, new C4105Q(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, c6052f.m25640g("BiPredicate")), "test", null, new C4106S(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, strM25640g3), "accept", null, new C4107T(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, strM25640g5), "accept", null, new C4109V(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, strM25640g2), "apply", null, new C4110W(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, strM25640g4), "apply", null, new C4111X(strM25641h), 2, null);
        C4141n0.a.m18679b(new C4141n0.a(c4141n0, c6052f.m25640g("Supplier")), "get", null, new C4112Y(strM25641h), 2, null);
        f16848d = c4141n0.m18678b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Unit m18536A(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18684c(str, f16845a);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final Unit m18538B(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18684c(str, f16845a);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m18540C(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b, f16847c);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Unit m18542D(String str, String str2, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16847c;
        function.m18683b(str, c4128h);
        function.m18684c(str2, f16846b, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m18544E(String str, String str2, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16845a);
        function.m18684c(str2, f16846b, f16847c);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Unit m18546F(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16847c);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m18548G(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b, f16847c);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Unit m18550H(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16845a);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m18552I(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        function.m18685d(EnumC9062e.BOOLEAN);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Unit m18554J(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18685d(EnumC9062e.BOOLEAN);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m18556K(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: K0 */
    public static final Map m18557K0() {
        return f16848d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Unit m18558L(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final Unit m18559M(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18684c(str, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Unit m18560N(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18684c(str, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m18561O(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m18562P(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h, c4128h);
        function.m18685d(EnumC9062e.BOOLEAN);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final Unit m18563Q(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18684c(str, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final Unit m18564R(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18684c(str, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Unit m18573a(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Unit m18575b(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m18577c(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m18579d(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m18581e(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m18583f(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m18585g(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m18587h(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m18589i(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m18591j(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m18593k(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m18595l(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18683b(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m18597m(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m18599n(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m18601o(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m18603p(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.m18684c(str, f16846b);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m18605q(C6052F c6052f, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        String strM25642i = c6052f.m25642i("Spliterator");
        C4128h c4128h = f16846b;
        function.m18684c(strM25642i, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m18607r(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m18609s(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18684c(str, f16845a);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m18611t(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18684c(str, f16845a);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m18613u(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18683b(str, c4128h);
        function.m18685d(EnumC9062e.BOOLEAN);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m18615v(String str, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h, c4128h, c4128h, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Unit m18617w(String str, String str2, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        C4128h c4128h2 = f16845a;
        function.m18683b(str2, c4128h, c4128h, c4128h2, c4128h2);
        function.m18684c(str, c4128h2);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m18619x(String str, String str2, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        function.m18683b(str2, c4128h, c4128h, c4128h);
        function.m18684c(str, c4128h);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final Unit m18621y(String str, String str2, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        C4128h c4128h2 = f16847c;
        C4128h c4128h3 = f16845a;
        function.m18683b(str2, c4128h, c4128h, c4128h2, c4128h3);
        function.m18684c(str, c4128h3);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Unit m18623z(String str, String str2, C4141n0.a.C9568a function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        C4128h c4128h = f16846b;
        function.m18683b(str, c4128h);
        C4128h c4128h2 = f16847c;
        function.m18683b(str, c4128h2);
        C4128h c4128h3 = f16845a;
        function.m18683b(str2, c4128h, c4128h2, c4128h2, c4128h3);
        function.m18684c(str, c4128h3);
        return Unit.f30640a;
    }
}
