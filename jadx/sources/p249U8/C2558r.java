package p249U8;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7925i;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: U8.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2558r {

    /* JADX INFO: renamed from: a */
    public static final C2558r f9120a;

    /* JADX INFO: renamed from: b */
    private static final Map f9121b;

    /* JADX INFO: renamed from: c */
    private static final Map f9122c;

    static {
        C2558r c2558r = new C2558r();
        f9120a = c2558r;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f9121b = linkedHashMap;
        C7925i c7925i = C7925i.f30578a;
        c2558r.m9967c(c7925i.m34202l(), c2558r.m9966a("java.util.ArrayList", "java.util.LinkedList"));
        c2558r.m9967c(c7925i.m34204n(), c2558r.m9966a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        c2558r.m9967c(c7925i.m34203m(), c2558r.m9966a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        C7918b.a aVar = C7918b.f30495d;
        c2558r.m9967c(aVar.m34146c(new C7919c("java.util.function.Function")), c2558r.m9966a("java.util.function.UnaryOperator"));
        c2558r.m9967c(aVar.m34146c(new C7919c("java.util.function.BiFunction")), c2558r.m9966a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(AbstractC8213r.m35247a(((C7918b) entry.getKey()).m34135a(), ((C7918b) entry.getValue()).m34135a()));
        }
        f9122c = AbstractC7944L.m34342r(arrayList);
    }

    private C2558r() {
    }

    /* JADX INFO: renamed from: a */
    private final List m9966a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C7918b.f30495d.m34146c(new C7919c(str)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private final void m9967c(C7918b c7918b, List list) {
        Map map = f9121b;
        for (Object obj : list) {
            map.put(obj, c7918b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C7919c m9968b(C7919c classFqName) {
        Intrinsics.checkNotNullParameter(classFqName, "classFqName");
        return (C7919c) f9122c.get(classFqName);
    }
}
