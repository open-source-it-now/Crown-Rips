package p249U8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p129K8.C1249c;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: U8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2550j {

    /* JADX INFO: renamed from: a */
    public static final C2550j f9109a = new C2550j();

    /* JADX INFO: renamed from: b */
    private static final Map f9110b;

    /* JADX INFO: renamed from: c */
    private static final Map f9111c;

    /* JADX INFO: renamed from: d */
    private static final Set f9112d;

    /* JADX INFO: renamed from: e */
    private static final Set f9113e;

    /* JADX INFO: renamed from: f */
    private static final Set f9114f;

    static {
        C7920d c7920d = C0995o.a.f3222s;
        Pair pairM35247a = AbstractC8213r.m35247a(AbstractC2551k.m9950d(c7920d, AppMeasurementSdk.ConditionalUserProperty.NAME), C0995o.f3124m);
        Pair pairM35247a2 = AbstractC8213r.m35247a(AbstractC2551k.m9950d(c7920d, "ordinal"), C7922f.m34180f("ordinal"));
        Pair pairM35247a3 = AbstractC8213r.m35247a(AbstractC2551k.m9949c(C0995o.a.f3183X, "size"), C7922f.m34180f("size"));
        C7919c c7919c = C0995o.a.f3189b0;
        Map mapL = AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, AbstractC8213r.m35247a(AbstractC2551k.m9949c(c7919c, "size"), C7922f.m34180f("size")), AbstractC8213r.m35247a(AbstractC2551k.m9950d(C0995o.a.f3198g, "length"), C7922f.m34180f("length")), AbstractC8213r.m35247a(AbstractC2551k.m9949c(c7919c, "keys"), C7922f.m34180f("keySet")), AbstractC8213r.m35247a(AbstractC2551k.m9949c(c7919c, "values"), C7922f.m34180f("values")), AbstractC8213r.m35247a(AbstractC2551k.m9949c(c7919c, "entries"), C7922f.m34180f("entrySet")), AbstractC8213r.m35247a(AbstractC2551k.m9949c(C0995o.a.f3169P0, "size"), C7922f.m34180f("length")), AbstractC8213r.m35247a(AbstractC2551k.m9949c(C0995o.a.f3171Q0, "size"), C7922f.m34180f("length")), AbstractC8213r.m35247a(AbstractC2551k.m9949c(C0995o.a.f3173R0, "size"), C7922f.m34180f("length")));
        f9110b = mapL;
        Set<Map.Entry> setEntrySet = mapL.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.m34538x(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((C7919c) entry.getKey()).m34152f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            C7922f c7922f = (C7922f) pair.m34240d();
            Object arrayList2 = linkedHashMap.get(c7922f);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(c7922f, arrayList2);
            }
            ((List) arrayList2).add((C7922f) pair.m34239c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7944L.m34329e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt.m34273Z((Iterable) entry2.getValue()));
        }
        f9111c = linkedHashMap2;
        Map map = f9110b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            C7918b c7918bM4689n = C1249c.f4098a.m4689n(((C7919c) entry3.getKey()).m34150d().m34155i());
            Intrinsics.m34619d(c7918bM4689n);
            linkedHashSet.add(c7918bM4689n.m34135a().m34148b((C7922f) entry3.getValue()));
        }
        f9112d = linkedHashSet;
        Set setKeySet = f9110b.keySet();
        f9113e = setKeySet;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(setKeySet, 10));
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C7919c) it.next()).m34152f());
        }
        f9114f = CollectionsKt.m34272Y0(arrayList3);
    }

    private C2550j() {
    }

    /* JADX INFO: renamed from: a */
    public final Map m9943a() {
        return f9110b;
    }

    /* JADX INFO: renamed from: b */
    public final List m9944b(C7922f name1) {
        Intrinsics.checkNotNullParameter(name1, "name1");
        List list = (List) f9111c.get(name1);
        return list == null ? CollectionsKt.m34527m() : list;
    }

    /* JADX INFO: renamed from: c */
    public final Set m9945c() {
        return f9113e;
    }

    /* JADX INFO: renamed from: d */
    public final Set m9946d() {
        return f9114f;
    }
}
