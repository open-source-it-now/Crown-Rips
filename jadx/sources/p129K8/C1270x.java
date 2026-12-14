package p129K8;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p359d9.C6052F;
import p449k9.C7918b;
import p449k9.C7920d;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: K8.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1270x {

    /* JADX INFO: renamed from: a */
    public static final C1270x f4180a;

    /* JADX INFO: renamed from: b */
    private static final Set f4181b;

    /* JADX INFO: renamed from: c */
    private static final Set f4182c;

    /* JADX INFO: renamed from: d */
    private static final Set f4183d;

    /* JADX INFO: renamed from: e */
    private static final Set f4184e;

    /* JADX INFO: renamed from: f */
    private static final Set f4185f;

    /* JADX INFO: renamed from: g */
    private static final Set f4186g;

    /* JADX INFO: renamed from: h */
    private static final Set f4187h;

    static {
        C1270x c1270x = new C1270x();
        f4180a = c1270x;
        C6052F c6052f = C6052F.f22910a;
        f4181b = AbstractC7953V.m34373n(c6052f.m25639f("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        f4182c = AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(c1270x.m4770b(), c6052f.m25639f("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), c6052f.m25638e("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), c6052f.m25638e("Double", "isInfinite()Z", "isNaN()Z")), c6052f.m25638e("Float", "isInfinite()Z", "isNaN()Z")), c6052f.m25638e("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), c6052f.m25638e("CharSequence", "isEmpty()Z"));
        f4183d = c6052f.m25639f("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f4184e = AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(AbstractC7953V.m34372m(c6052f.m25638e("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), c6052f.m25639f("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), c6052f.m25638e("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), c6052f.m25638e("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), c6052f.m25639f("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), c6052f.m25639f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), c6052f.m25639f("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f4185f = AbstractC7953V.m34372m(AbstractC7953V.m34372m(c6052f.m25639f("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), c6052f.m25639f("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), c6052f.m25639f("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Set setM4769a = c1270x.m4769a();
        String[] strArrM25636b = c6052f.m25636b("D");
        Set setM = AbstractC7953V.m34372m(setM4769a, c6052f.m25638e("Float", (String[]) Arrays.copyOf(strArrM25636b, strArrM25636b.length)));
        String[] strArrM25636b2 = c6052f.m25636b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f4186g = AbstractC7953V.m34372m(setM, c6052f.m25638e("String", (String[]) Arrays.copyOf(strArrM25636b2, strArrM25636b2.length)));
        String[] strArrM25636b3 = c6052f.m25636b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f4187h = c6052f.m25638e("Throwable", (String[]) Arrays.copyOf(strArrM25636b3, strArrM25636b3.length));
    }

    private C1270x() {
    }

    /* JADX INFO: renamed from: a */
    private final Set m4769a() {
        C6052F c6052f = C6052F.f22910a;
        EnumC9062e enumC9062e = EnumC9062e.BOOLEAN;
        EnumC9062e enumC9062e2 = EnumC9062e.BYTE;
        List listP = CollectionsKt.m34530p(enumC9062e, enumC9062e2, EnumC9062e.DOUBLE, EnumC9062e.FLOAT, enumC9062e2, EnumC9062e.INT, EnumC9062e.LONG, EnumC9062e.SHORT);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            String strM34183b = ((EnumC9062e) it.next()).m38828h().m34152f().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            String[] strArrM25636b = c6052f.m25636b("Ljava/lang/String;");
            CollectionsKt.m34543C(linkedHashSet, c6052f.m25638e(strM34183b, (String[]) Arrays.copyOf(strArrM25636b, strArrM25636b.length)));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    private final Set m4770b() {
        C6052F c6052f = C6052F.f22910a;
        List<EnumC9062e> listP = CollectionsKt.m34530p(EnumC9062e.BOOLEAN, EnumC9062e.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC9062e enumC9062e : listP) {
            String strM34183b = enumC9062e.m38828h().m34152f().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            CollectionsKt.m34543C(linkedHashSet, c6052f.m25638e(strM34183b, enumC9062e.m38826e() + "Value()" + enumC9062e.m38825d()));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: c */
    public final Set m4771c() {
        return f4183d;
    }

    /* JADX INFO: renamed from: d */
    public final Set m4772d() {
        return f4181b;
    }

    /* JADX INFO: renamed from: e */
    public final Set m4773e() {
        return f4186g;
    }

    /* JADX INFO: renamed from: f */
    public final Set m4774f() {
        return f4182c;
    }

    /* JADX INFO: renamed from: g */
    public final Set m4775g() {
        return f4185f;
    }

    /* JADX INFO: renamed from: h */
    public final Set m4776h() {
        return f4187h;
    }

    /* JADX INFO: renamed from: i */
    public final Set m4777i() {
        return f4184e;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4778j(C7920d fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return Intrinsics.m34617b(fqName, C0995o.a.f3202i) || C0995o.m3823e(fqName);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4779k(C7920d fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (m4778j(fqName)) {
            return true;
        }
        C7918b c7918bM4689n = C1249c.f4098a.m4689n(fqName);
        if (c7918bM4689n == null) {
            return false;
        }
        try {
            return Serializable.class.isAssignableFrom(Class.forName(c7918bM4689n.m34135a().m34147a()));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
