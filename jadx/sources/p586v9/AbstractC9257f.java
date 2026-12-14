package p586v9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1434z;
import p154M9.AbstractC1559a;
import p154M9.C1568j;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p498o9.AbstractC8502m;
import p498o9.C8504o;

/* JADX INFO: renamed from: v9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9257f extends AbstractC9263l {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ InterfaceC8071k[] f34814d = {C8010F.m34605h(new C8042x(AbstractC9257f.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b */
    private final InterfaceC1393e f34815b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0200i f34816c;

    /* JADX INFO: renamed from: v9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8502m {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ArrayList f34817a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC9257f f34818b;

        a(ArrayList arrayList, AbstractC9257f abstractC9257f) {
            this.f34817a = arrayList;
            this.f34818b = abstractC9257f;
        }

        @Override // p498o9.AbstractC8503n
        /* JADX INFO: renamed from: a */
        public void mo260a(InterfaceC1387b fakeOverride) {
            Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
            C8504o.m36776K(fakeOverride, null);
            this.f34817a.add(fakeOverride);
        }

        @Override // p498o9.AbstractC8502m
        /* JADX INFO: renamed from: e */
        protected void mo261e(InterfaceC1387b fromSuper, InterfaceC1387b fromCurrent) {
            Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
            Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f34818b.m39729m() + ": " + fromSuper + " vs " + fromCurrent).toString());
        }
    }

    public AbstractC9257f(InterfaceC0205n storageManager, InterfaceC1393e containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f34815b = containingClass;
        this.f34816c = storageManager.mo767d(new C9256e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final List m39726i(AbstractC9257f abstractC9257f) {
        List listMo2777j = abstractC9257f.mo2777j();
        return CollectionsKt.m34245C0(listMo2777j, abstractC9257f.m39727k(listMo2777j));
    }

    /* JADX INFO: renamed from: k */
    private final List m39727k(List list) {
        Collection collectionM;
        ArrayList arrayList = new ArrayList(3);
        Collection collectionMo1399p = this.f34815b.mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionMo1399p.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(arrayList2, InterfaceC9265n.a.m39737a(((AbstractC0367S) it.next()).mo1249p(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof InterfaceC1387b) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            C7922f name = ((InterfaceC1387b) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            C7922f c7922f = (C7922f) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((InterfaceC1387b) obj3) instanceof InterfaceC1434z);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                C8504o c8504o = C8504o.f32204f;
                if (zBooleanValue) {
                    collectionM = new ArrayList();
                    for (Object obj4 : list) {
                        if (Intrinsics.m34617b(((InterfaceC1434z) obj4).getName(), c7922f)) {
                            collectionM.add(obj4);
                        }
                    }
                } else {
                    collectionM = CollectionsKt.m34527m();
                }
                c8504o.m36806v(c7922f, list3, collectionM, this.f34815b, new a(arrayList, this));
            }
        }
        return AbstractC1559a.m5853c(arrayList);
    }

    /* JADX INFO: renamed from: l */
    private final List m39728l() {
        return (List) AbstractC0204m.m808a(this.f34816c, this, f34814d[0]);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List listM39728l = m39728l();
        if (listM39728l.isEmpty()) {
            return CollectionsKt.m34527m();
        }
        C1568j c1568j = new C1568j();
        for (Object obj : listM39728l) {
            if ((obj instanceof InterfaceC1384Z) && Intrinsics.m34617b(((InterfaceC1384Z) obj).getName(), name)) {
                c1568j.add(obj);
            }
        }
        return c1568j;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List listM39728l = m39728l();
        if (listM39728l.isEmpty()) {
            return CollectionsKt.m34527m();
        }
        C1568j c1568j = new C1568j();
        for (Object obj : listM39728l) {
            if ((obj instanceof InterfaceC1398g0) && Intrinsics.m34617b(((InterfaceC1398g0) obj).getName(), name)) {
                c1568j.add(obj);
            }
        }
        return c1568j;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return !kindFilter.m39709a(C9255d.f34798p.m39711m()) ? CollectionsKt.m34527m() : m39728l();
    }

    /* JADX INFO: renamed from: j */
    protected abstract List mo2777j();

    /* JADX INFO: renamed from: m */
    protected final InterfaceC1393e m39729m() {
        return this.f34815b;
    }
}
