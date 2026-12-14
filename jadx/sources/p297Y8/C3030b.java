package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p336b9.AbstractC4028p;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4026n;
import p336b9.InterfaceC4030r;
import p336b9.InterfaceC4035w;
import p449k9.C7922f;

/* JADX INFO: renamed from: Y8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3030b implements InterfaceC3032c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4019g f10861a;

    /* JADX INFO: renamed from: b */
    private final Function1 f10862b;

    /* JADX INFO: renamed from: c */
    private final Function1 f10863c;

    /* JADX INFO: renamed from: d */
    private final Map f10864d;

    /* JADX INFO: renamed from: e */
    private final Map f10865e;

    /* JADX INFO: renamed from: f */
    private final Map f10866f;

    public C3030b(InterfaceC4019g jClass, Function1 memberFilter) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(memberFilter, "memberFilter");
        this.f10861a = jClass;
        this.f10862b = memberFilter;
        C3028a c3028a = new C3028a(this);
        this.f10863c = c3028a;
        Sequence sequenceX = AbstractC8092j.m34809x(CollectionsKt.m34269X(jClass.mo8311M()), c3028a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceX) {
            C7922f name = ((InterfaceC4030r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f10864d = linkedHashMap;
        Sequence sequenceX2 = AbstractC8092j.m34809x(CollectionsKt.m34269X(this.f10861a.mo8306D()), this.f10862b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : sequenceX2) {
            linkedHashMap2.put(((InterfaceC4026n) obj2).getName(), obj2);
        }
        this.f10865e = linkedHashMap2;
        Collection collectionMo8323m = this.f10861a.mo8323m();
        Function1 function1 = this.f10862b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionMo8323m) {
            if (((Boolean) function1.invoke(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((InterfaceC4035w) obj4).getName(), obj4);
        }
        this.f10866f = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m11716h(C3030b c3030b, InterfaceC4030r m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        return ((Boolean) c3030b.f10862b.invoke(m10)).booleanValue() && !AbstractC4028p.m18267c(m10);
    }

    @Override // p297Y8.InterfaceC3032c
    /* JADX INFO: renamed from: a */
    public Set mo11717a() {
        Sequence sequenceX = AbstractC8092j.m34809x(CollectionsKt.m34269X(this.f10861a.mo8311M()), this.f10863c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequenceX.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC4030r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p297Y8.InterfaceC3032c
    /* JADX INFO: renamed from: b */
    public Collection mo11718b(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) this.f10864d.get(name);
        return list != null ? list : CollectionsKt.m34527m();
    }

    @Override // p297Y8.InterfaceC3032c
    /* JADX INFO: renamed from: c */
    public InterfaceC4026n mo11719c(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (InterfaceC4026n) this.f10865e.get(name);
    }

    @Override // p297Y8.InterfaceC3032c
    /* JADX INFO: renamed from: d */
    public Set mo11720d() {
        return this.f10866f.keySet();
    }

    @Override // p297Y8.InterfaceC3032c
    /* JADX INFO: renamed from: e */
    public Set mo11721e() {
        Sequence sequenceX = AbstractC8092j.m34809x(CollectionsKt.m34269X(this.f10861a.mo8306D()), this.f10862b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequenceX.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((InterfaceC4026n) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p297Y8.InterfaceC3032c
    /* JADX INFO: renamed from: f */
    public InterfaceC4035w mo11722f(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (InterfaceC4035w) this.f10866f.get(name);
    }
}
