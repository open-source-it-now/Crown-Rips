package p586v9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1409m;
import p142L9.AbstractC1435a;
import p154M9.C1568j;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p498o9.AbstractC8507r;

/* JADX INFO: renamed from: v9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9275x extends AbstractC9252a {

    /* JADX INFO: renamed from: d */
    public static final a f34844d = new a(null);

    /* JADX INFO: renamed from: b */
    private final String f34845b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC9262k f34846c;

    /* JADX INFO: renamed from: v9.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC9262k m39761a(String message, Collection types) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(types, "types");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(types, 10));
            Iterator it = types.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC0367S) it.next()).mo1249p());
            }
            C1568j c1568jM5299b = AbstractC1435a.m5299b(arrayList);
            InterfaceC9262k interfaceC9262kM39697b = C9253b.f34779d.m39697b(message, c1568jM5299b);
            return c1568jM5299b.size() <= 1 ? interfaceC9262kM39697b : new C9275x(message, interfaceC9262kM39697b, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C9275x(String str, InterfaceC9262k interfaceC9262k, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC9262k);
    }

    /* JADX INFO: renamed from: m */
    public static final InterfaceC9262k m39757m(String str, Collection collection) {
        return f34844d.m39761a(str, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final InterfaceC1385a m39758n(InterfaceC1385a selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final InterfaceC1385a m39759o(InterfaceC1398g0 selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final InterfaceC1385a m39760p(InterfaceC1384Z selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    @Override // p586v9.AbstractC9252a, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return AbstractC8507r.m36823b(super.mo256a(name, location), C9273v.f34842a);
    }

    @Override // p586v9.AbstractC9252a, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return AbstractC8507r.m36823b(super.mo257c(name, location), C9272u.f34841a);
    }

    @Override // p586v9.AbstractC9252a, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Collection collectionMo154f = super.mo154f(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionMo154f) {
            if (((InterfaceC1409m) obj) instanceof InterfaceC1385a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getFirst();
        List list2 = (List) pair.getSecond();
        Intrinsics.m34620e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return CollectionsKt.m34245C0(AbstractC8507r.m36823b(list, C9274w.f34843a), list2);
    }

    @Override // p586v9.AbstractC9252a
    /* JADX INFO: renamed from: i */
    protected InterfaceC9262k mo39694i() {
        return this.f34846c;
    }

    private C9275x(String str, InterfaceC9262k interfaceC9262k) {
        this.f34845b = str;
        this.f34846c = interfaceC9262k;
    }
}
