package p249U8;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p359d9.C6052F;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p524q8.AbstractC8800a;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: U8.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2539U {

    /* JADX INFO: renamed from: a */
    public static final a f9057a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final List f9058b;

    /* JADX INFO: renamed from: c */
    private static final List f9059c;

    /* JADX INFO: renamed from: d */
    private static final List f9060d;

    /* JADX INFO: renamed from: e */
    private static final Map f9061e;

    /* JADX INFO: renamed from: f */
    private static final Map f9062f;

    /* JADX INFO: renamed from: g */
    private static final Set f9063g;

    /* JADX INFO: renamed from: h */
    private static final Set f9064h;

    /* JADX INFO: renamed from: i */
    private static final a.C9541a f9065i;

    /* JADX INFO: renamed from: j */
    private static final Map f9066j;

    /* JADX INFO: renamed from: k */
    private static final Map f9067k;

    /* JADX INFO: renamed from: l */
    private static final Set f9068l;

    /* JADX INFO: renamed from: m */
    private static final Set f9069m;

    /* JADX INFO: renamed from: n */
    private static final Map f9070n;

    /* JADX INFO: renamed from: U8.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: U8.U$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9541a {

            /* JADX INFO: renamed from: a */
            private final String f9071a;

            /* JADX INFO: renamed from: b */
            private final C7922f f9072b;

            /* JADX INFO: renamed from: c */
            private final String f9073c;

            /* JADX INFO: renamed from: d */
            private final String f9074d;

            /* JADX INFO: renamed from: e */
            private final String f9075e;

            public C9541a(String classInternalName, C7922f name, String parameters, String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                this.f9071a = classInternalName;
                this.f9072b = name;
                this.f9073c = parameters;
                this.f9074d = returnType;
                this.f9075e = C6052F.f22910a.m25645m(classInternalName, name + '(' + parameters + ')' + returnType);
            }

            /* JADX INFO: renamed from: b */
            public static /* synthetic */ C9541a m9890b(C9541a c9541a, String str, C7922f c7922f, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c9541a.f9071a;
                }
                if ((i10 & 2) != 0) {
                    c7922f = c9541a.f9072b;
                }
                if ((i10 & 4) != 0) {
                    str2 = c9541a.f9073c;
                }
                if ((i10 & 8) != 0) {
                    str3 = c9541a.f9074d;
                }
                return c9541a.m9891a(str, c7922f, str2, str3);
            }

            /* JADX INFO: renamed from: a */
            public final C9541a m9891a(String classInternalName, C7922f name, String parameters, String returnType) {
                Intrinsics.checkNotNullParameter(classInternalName, "classInternalName");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                return new C9541a(classInternalName, name, parameters, returnType);
            }

            /* JADX INFO: renamed from: c */
            public final C7922f m9892c() {
                return this.f9072b;
            }

            /* JADX INFO: renamed from: d */
            public final String m9893d() {
                return this.f9075e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C9541a)) {
                    return false;
                }
                C9541a c9541a = (C9541a) obj;
                return Intrinsics.m34617b(this.f9071a, c9541a.f9071a) && Intrinsics.m34617b(this.f9072b, c9541a.f9072b) && Intrinsics.m34617b(this.f9073c, c9541a.f9073c) && Intrinsics.m34617b(this.f9074d, c9541a.f9074d);
            }

            public int hashCode() {
                return (((((this.f9071a.hashCode() * 31) + this.f9072b.hashCode()) * 31) + this.f9073c.hashCode()) * 31) + this.f9074d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f9071a + ", name=" + this.f9072b + ", parameters=" + this.f9073c + ", returnType=" + this.f9074d + ')';
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public final C9541a m9878m(String str, String str2, String str3, String str4) {
            C7922f c7922fM34180f = C7922f.m34180f(str2);
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            return new C9541a(str, c7922fM34180f, str3, str4);
        }

        /* JADX INFO: renamed from: b */
        public final C7922f m9879b(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (C7922f) m9883f().get(name);
        }

        /* JADX INFO: renamed from: c */
        public final List m9880c() {
            return AbstractC2539U.f9059c;
        }

        /* JADX INFO: renamed from: d */
        public final Set m9881d() {
            return AbstractC2539U.f9063g;
        }

        /* JADX INFO: renamed from: e */
        public final Set m9882e() {
            return AbstractC2539U.f9064h;
        }

        /* JADX INFO: renamed from: f */
        public final Map m9883f() {
            return AbstractC2539U.f9070n;
        }

        /* JADX INFO: renamed from: g */
        public final Set m9884g() {
            return AbstractC2539U.f9069m;
        }

        /* JADX INFO: renamed from: h */
        public final C9541a m9885h() {
            return AbstractC2539U.f9065i;
        }

        /* JADX INFO: renamed from: i */
        public final Map m9886i() {
            return AbstractC2539U.f9062f;
        }

        /* JADX INFO: renamed from: j */
        public final Map m9887j() {
            return AbstractC2539U.f9067k;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m9888k(C7922f c7922f) {
            Intrinsics.checkNotNullParameter(c7922f, "<this>");
            return m9884g().contains(c7922f);
        }

        /* JADX INFO: renamed from: l */
        public final b m9889l(String builtinSignature) {
            Intrinsics.checkNotNullParameter(builtinSignature, "builtinSignature");
            if (m9880c().contains(builtinSignature)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            return ((c) AbstractC7944L.m34334j(m9886i(), builtinSignature)) == c.f9083b ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: U8.U$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);


        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f9080i = AbstractC8800a.m37687a(m9894a());

        /* JADX INFO: renamed from: a */
        private final String f9081a;

        /* JADX INFO: renamed from: b */
        private final boolean f9082b;

        b(String str, boolean z10) {
            this.f9081a = str;
            this.f9082b = z10;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: U8.U$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f9083b = new c("NULL", 0, null);

        /* JADX INFO: renamed from: c */
        public static final c f9084c = new c("INDEX", 1, -1);

        /* JADX INFO: renamed from: d */
        public static final c f9085d = new c("FALSE", 2, Boolean.FALSE);

        /* JADX INFO: renamed from: e */
        public static final c f9086e = new a("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ c[] f9087f;

        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f9088i;

        /* JADX INFO: renamed from: a */
        private final Object f9089a;

        /* JADX INFO: renamed from: U8.U$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends c {
            /* JADX WARN: Illegal instructions before constructor call */
            a(String str, int i10) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i10, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        static {
            c[] cVarArrM9895a = m9895a();
            f9087f = cVarArrM9895a;
            f9088i = AbstractC8800a.m37687a(cVarArrM9895a);
        }

        public /* synthetic */ c(String str, int i10, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, obj);
        }

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ c[] m9895a() {
            return new c[]{f9083b, f9084c, f9085d, f9086e};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f9087f.clone();
        }

        private c(String str, int i10, Object obj) {
            super(str, i10);
            this.f9089a = obj;
        }
    }

    static {
        Set<String> setJ = AbstractC7953V.m34369j("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(setJ, 10));
        for (String str : setJ) {
            a aVar = f9057a;
            String strM38825d = EnumC9062e.BOOLEAN.m38825d();
            Intrinsics.checkNotNullExpressionValue(strM38825d, "getDesc(...)");
            arrayList.add(aVar.m9878m("java/util/Collection", str, "Ljava/util/Collection;", strM38825d));
        }
        f9058b = arrayList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C9541a) it.next()).m9893d());
        }
        f9059c = arrayList2;
        List list = f9058b;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C9541a) it2.next()).m9892c().m34183b());
        }
        f9060d = arrayList3;
        C6052F c6052f = C6052F.f22910a;
        a aVar2 = f9057a;
        String strM25642i = c6052f.m25642i("Collection");
        EnumC9062e enumC9062e = EnumC9062e.BOOLEAN;
        String strM38825d2 = enumC9062e.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d2, "getDesc(...)");
        a.C9541a c9541aM9878m = aVar2.m9878m(strM25642i, "contains", "Ljava/lang/Object;", strM38825d2);
        c cVar = c.f9085d;
        Pair pairM35247a = AbstractC8213r.m35247a(c9541aM9878m, cVar);
        String strM25642i2 = c6052f.m25642i("Collection");
        String strM38825d3 = enumC9062e.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d3, "getDesc(...)");
        Pair pairM35247a2 = AbstractC8213r.m35247a(aVar2.m9878m(strM25642i2, "remove", "Ljava/lang/Object;", strM38825d3), cVar);
        String strM25642i3 = c6052f.m25642i("Map");
        String strM38825d4 = enumC9062e.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d4, "getDesc(...)");
        Pair pairM35247a3 = AbstractC8213r.m35247a(aVar2.m9878m(strM25642i3, "containsKey", "Ljava/lang/Object;", strM38825d4), cVar);
        String strM25642i4 = c6052f.m25642i("Map");
        String strM38825d5 = enumC9062e.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d5, "getDesc(...)");
        Pair pairM35247a4 = AbstractC8213r.m35247a(aVar2.m9878m(strM25642i4, "containsValue", "Ljava/lang/Object;", strM38825d5), cVar);
        String strM25642i5 = c6052f.m25642i("Map");
        String strM38825d6 = enumC9062e.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d6, "getDesc(...)");
        Pair pairM35247a5 = AbstractC8213r.m35247a(aVar2.m9878m(strM25642i5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strM38825d6), cVar);
        Pair pairM35247a6 = AbstractC8213r.m35247a(aVar2.m9878m(c6052f.m25642i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.f9086e);
        a.C9541a c9541aM9878m2 = aVar2.m9878m(c6052f.m25642i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.f9083b;
        Pair pairM35247a7 = AbstractC8213r.m35247a(c9541aM9878m2, cVar2);
        Pair pairM35247a8 = AbstractC8213r.m35247a(aVar2.m9878m(c6052f.m25642i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strM25642i6 = c6052f.m25642i("List");
        EnumC9062e enumC9062e2 = EnumC9062e.INT;
        String strM38825d7 = enumC9062e2.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d7, "getDesc(...)");
        a.C9541a c9541aM9878m3 = aVar2.m9878m(strM25642i6, "indexOf", "Ljava/lang/Object;", strM38825d7);
        c cVar3 = c.f9084c;
        Pair pairM35247a9 = AbstractC8213r.m35247a(c9541aM9878m3, cVar3);
        String strM25642i7 = c6052f.m25642i("List");
        String strM38825d8 = enumC9062e2.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d8, "getDesc(...)");
        Map mapL = AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, pairM35247a4, pairM35247a5, pairM35247a6, pairM35247a7, pairM35247a8, pairM35247a9, AbstractC8213r.m35247a(aVar2.m9878m(strM25642i7, "lastIndexOf", "Ljava/lang/Object;", strM38825d8), cVar3));
        f9061e = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(mapL.size()));
        for (Map.Entry entry : mapL.entrySet()) {
            linkedHashMap.put(((a.C9541a) entry.getKey()).m9893d(), entry.getValue());
        }
        f9062f = linkedHashMap;
        Set setM = AbstractC7953V.m34372m(f9061e.keySet(), f9058b);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m34538x(setM, 10));
        Iterator it3 = setM.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((a.C9541a) it3.next()).m9892c());
        }
        f9063g = CollectionsKt.m34272Y0(arrayList4);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.m34538x(setM, 10));
        Iterator it4 = setM.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((a.C9541a) it4.next()).m9893d());
        }
        f9064h = CollectionsKt.m34272Y0(arrayList5);
        a aVar3 = f9057a;
        EnumC9062e enumC9062e3 = EnumC9062e.INT;
        String strM38825d9 = enumC9062e3.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d9, "getDesc(...)");
        a.C9541a c9541aM9878m4 = aVar3.m9878m("java/util/List", "removeAt", strM38825d9, "Ljava/lang/Object;");
        f9065i = c9541aM9878m4;
        C6052F c6052f2 = C6052F.f22910a;
        String strM25641h = c6052f2.m25641h("Number");
        String strM38825d10 = EnumC9062e.BYTE.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d10, "getDesc(...)");
        Pair pairM35247a10 = AbstractC8213r.m35247a(aVar3.m9878m(strM25641h, "toByte", "", strM38825d10), C7922f.m34180f("byteValue"));
        String strM25641h2 = c6052f2.m25641h("Number");
        String strM38825d11 = EnumC9062e.SHORT.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d11, "getDesc(...)");
        Pair pairM35247a11 = AbstractC8213r.m35247a(aVar3.m9878m(strM25641h2, "toShort", "", strM38825d11), C7922f.m34180f("shortValue"));
        String strM25641h3 = c6052f2.m25641h("Number");
        String strM38825d12 = enumC9062e3.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d12, "getDesc(...)");
        Pair pairM35247a12 = AbstractC8213r.m35247a(aVar3.m9878m(strM25641h3, "toInt", "", strM38825d12), C7922f.m34180f("intValue"));
        String strM25641h4 = c6052f2.m25641h("Number");
        String strM38825d13 = EnumC9062e.LONG.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d13, "getDesc(...)");
        Pair pairM35247a13 = AbstractC8213r.m35247a(aVar3.m9878m(strM25641h4, "toLong", "", strM38825d13), C7922f.m34180f("longValue"));
        String strM25641h5 = c6052f2.m25641h("Number");
        String strM38825d14 = EnumC9062e.FLOAT.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d14, "getDesc(...)");
        Pair pairM35247a14 = AbstractC8213r.m35247a(aVar3.m9878m(strM25641h5, "toFloat", "", strM38825d14), C7922f.m34180f("floatValue"));
        String strM25641h6 = c6052f2.m25641h("Number");
        String strM38825d15 = EnumC9062e.DOUBLE.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d15, "getDesc(...)");
        Pair pairM35247a15 = AbstractC8213r.m35247a(aVar3.m9878m(strM25641h6, "toDouble", "", strM38825d15), C7922f.m34180f("doubleValue"));
        Pair pairM35247a16 = AbstractC8213r.m35247a(c9541aM9878m4, C7922f.m34180f("remove"));
        String strM25641h7 = c6052f2.m25641h("CharSequence");
        String strM38825d16 = enumC9062e3.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d16, "getDesc(...)");
        String strM38825d17 = EnumC9062e.CHAR.m38825d();
        Intrinsics.checkNotNullExpressionValue(strM38825d17, "getDesc(...)");
        Map mapL2 = AbstractC7944L.m34336l(pairM35247a10, pairM35247a11, pairM35247a12, pairM35247a13, pairM35247a14, pairM35247a15, pairM35247a16, AbstractC8213r.m35247a(aVar3.m9878m(strM25641h7, "get", strM38825d16, strM38825d17), C7922f.m34180f("charAt")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicInteger"), "load", "", "I"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicInteger"), "store", "I", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicInteger"), "exchange", "I", "I"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicInteger"), "fetchAndAdd", "I", "I"), C7922f.m34180f("getAndAdd")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicInteger"), "addAndFetch", "I", "I"), C7922f.m34180f("addAndGet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLong"), "load", "", "J"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLong"), "store", "J", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLong"), "exchange", "J", "J"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLong"), "fetchAndAdd", "J", "J"), C7922f.m34180f("getAndAdd")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLong"), "addAndFetch", "J", "J"), C7922f.m34180f("addAndGet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicBoolean"), "load", "", "Z"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicBoolean"), "store", "Z", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicBoolean"), "exchange", "Z", "Z"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReference"), "load", "", "Ljava/lang/Object;"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReference"), "store", "Ljava/lang/Object;", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicIntegerArray"), "loadAt", "I", "I"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicIntegerArray"), "storeAt", "II", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicIntegerArray"), "exchangeAt", "II", "I"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), C7922f.m34180f("compareAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), C7922f.m34180f("getAndAdd")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), C7922f.m34180f("addAndGet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLongArray"), "loadAt", "I", "J"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLongArray"), "storeAt", "IJ", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLongArray"), "exchangeAt", "IJ", "J"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), C7922f.m34180f("compareAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), C7922f.m34180f("getAndAdd")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), C7922f.m34180f("addAndGet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), C7922f.m34180f("get")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), C7922f.m34180f("set")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), C7922f.m34180f("getAndSet")), AbstractC8213r.m35247a(aVar3.m9878m(c6052f2.m25643j("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), C7922f.m34180f("compareAndSet")));
        f9066j = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7944L.m34329e(mapL2.size()));
        for (Map.Entry entry2 : mapL2.entrySet()) {
            linkedHashMap2.put(((a.C9541a) entry2.getKey()).m9893d(), entry2.getValue());
        }
        f9067k = linkedHashMap2;
        Map map = f9066j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            linkedHashSet.add(a.C9541a.m9890b((a.C9541a) entry3.getKey(), null, (C7922f) entry3.getValue(), null, null, 13, null).m9893d());
        }
        f9068l = linkedHashSet;
        Set setKeySet = f9066j.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C9541a) it5.next()).m9892c());
        }
        f9069m = hashSet;
        Set<Map.Entry> setEntrySet = f9066j.entrySet();
        ArrayList<Pair> arrayList6 = new ArrayList(CollectionsKt.m34538x(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList6.add(new Pair(((a.C9541a) entry4.getKey()).m9892c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(arrayList6, 10)), 16));
        for (Pair pair : arrayList6) {
            linkedHashMap3.put((C7922f) pair.m34240d(), (C7922f) pair.m34239c());
        }
        f9070n = linkedHashMap3;
    }
}
