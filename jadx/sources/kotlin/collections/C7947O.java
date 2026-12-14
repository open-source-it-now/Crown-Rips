package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7947O extends C7946N {
    /* JADX INFO: renamed from: i */
    public static Map m34333i() {
        C7937E c7937e = C7937E.f30646a;
        Intrinsics.m34620e(c7937e, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c7937e;
    }

    /* JADX INFO: renamed from: j */
    public static Object m34334j(Map map, Object obj) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return C7945M.m34325a(map, obj);
    }

    /* JADX INFO: renamed from: k */
    public static HashMap m34335k(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        HashMap map = new HashMap(C7946N.m34329e(pairs.length));
        m34341q(map, pairs);
        return map;
    }

    /* JADX INFO: renamed from: l */
    public static Map m34336l(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return pairs.length > 0 ? m34345u(pairs, new LinkedHashMap(C7946N.m34329e(pairs.length))) : m34333i();
    }

    /* JADX INFO: renamed from: m */
    public static Map m34337m(Pair... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7946N.m34329e(pairs.length));
        m34341q(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: n */
    public static final Map m34338n(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C7946N.m34331g(map);
        }
        return m34333i();
    }

    /* JADX INFO: renamed from: o */
    public static Map m34339o(Map map, Map map2) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: p */
    public static final void m34340p(Map map, Iterable pairs) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m34341q(Map map, Pair[] pairs) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        for (Pair pair : pairs) {
            map.put(pair.getFirst(), pair.getSecond());
        }
    }

    /* JADX INFO: renamed from: r */
    public static Map m34342r(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m34338n(m34343s(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return m34333i();
        }
        if (size != 1) {
            return m34343s(iterable, new LinkedHashMap(C7946N.m34329e(collection.size())));
        }
        return C7946N.m34330f((Pair) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    /* JADX INFO: renamed from: s */
    public static final Map m34343s(Iterable iterable, Map destination) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        m34340p(destination, iterable);
        return destination;
    }

    /* JADX INFO: renamed from: t */
    public static Map m34344t(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? m34346v(map) : C7946N.m34331g(map);
        }
        return m34333i();
    }

    /* JADX INFO: renamed from: u */
    public static final Map m34345u(Pair[] pairArr, Map destination) {
        Intrinsics.checkNotNullParameter(pairArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        m34341q(destination, pairArr);
        return destination;
    }

    /* JADX INFO: renamed from: v */
    public static Map m34346v(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return new LinkedHashMap(map);
    }
}
