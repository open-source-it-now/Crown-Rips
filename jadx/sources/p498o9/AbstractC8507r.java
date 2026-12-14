package p498o9;

import java.util.Collection;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1385a;
import p154M9.C1569k;

/* JADX INFO: renamed from: o9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8507r {
    /* JADX INFO: renamed from: b */
    public static final Collection m36823b(Collection collection, Function1 descriptorByHandle) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        C1569k c1569kM5894a = C1569k.f5256c.m5894a();
        while (!linkedList.isEmpty()) {
            Object objJ0 = CollectionsKt.m34288j0(linkedList);
            C1569k c1569kM5894a2 = C1569k.f5256c.m5894a();
            Collection collectionM36794q = C8504o.m36794q(objJ0, linkedList, descriptorByHandle, new C8506q(c1569kM5894a2));
            Intrinsics.checkNotNullExpressionValue(collectionM36794q, "extractMembersOverridableInBothWays(...)");
            if (collectionM36794q.size() == 1 && c1569kM5894a2.isEmpty()) {
                Object objE0 = CollectionsKt.m34247E0(collectionM36794q);
                Intrinsics.checkNotNullExpressionValue(objE0, "single(...)");
                c1569kM5894a.add(objE0);
            } else {
                Object objM36777L = C8504o.m36777L(collectionM36794q, descriptorByHandle);
                InterfaceC1385a interfaceC1385a = (InterfaceC1385a) descriptorByHandle.invoke(objM36777L);
                for (Object obj : collectionM36794q) {
                    Intrinsics.m34619d(obj);
                    if (!C8504o.m36770B(interfaceC1385a, (InterfaceC1385a) descriptorByHandle.invoke(obj))) {
                        c1569kM5894a2.add(obj);
                    }
                }
                if (!c1569kM5894a2.isEmpty()) {
                    c1569kM5894a.addAll(c1569kM5894a2);
                }
                c1569kM5894a.add(objM36777L);
            }
        }
        return c1569kM5894a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m36824c(C1569k c1569k, Object obj) {
        Intrinsics.m34619d(obj);
        c1569k.add(obj);
        return Unit.f30640a;
    }
}
