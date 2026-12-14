package p141L8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p034C9.AbstractC0367S;
import p034C9.InterfaceC0418v0;
import p058E9.C0564l;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: L8.q0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1418q0 {
    /* JADX INFO: renamed from: d */
    public static final C1382X m5239d(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        return m5240e(abstractC0367S, interfaceC1399hMo267q instanceof InterfaceC1401i ? (InterfaceC1401i) interfaceC1399hMo267q : null, 0);
    }

    /* JADX INFO: renamed from: e */
    private static final C1382X m5240e(AbstractC0367S abstractC0367S, InterfaceC1401i interfaceC1401i, int i10) {
        if (interfaceC1401i == null || C0564l.m2303m(interfaceC1401i)) {
            return null;
        }
        int size = interfaceC1401i.mo243u().size() + i10;
        if (interfaceC1401i.mo226L()) {
            List listSubList = abstractC0367S.mo1240J0().subList(i10, size);
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1401i.mo230b();
            return new C1382X(interfaceC1401i, listSubList, m5240e(abstractC0367S, interfaceC1409mMo230b instanceof InterfaceC1401i ? (InterfaceC1401i) interfaceC1409mMo230b : null, size));
        }
        if (size != abstractC0367S.mo1240J0().size()) {
            AbstractC8498i.m36718E(interfaceC1401i);
        }
        return new C1382X(interfaceC1401i, abstractC0367S.mo1240J0().subList(i10, abstractC0367S.mo1240J0().size()), null);
    }

    /* JADX INFO: renamed from: f */
    private static final C1389c m5241f(InterfaceC1410m0 interfaceC1410m0, InterfaceC1409m interfaceC1409m, int i10) {
        return new C1389c(interfaceC1410m0, interfaceC1409m, i10);
    }

    /* JADX INFO: renamed from: g */
    public static final List m5242g(InterfaceC1401i interfaceC1401i) {
        List listM;
        Object next;
        InterfaceC0418v0 interfaceC0418v0Mo240k;
        Intrinsics.checkNotNullParameter(interfaceC1401i, "<this>");
        List listMo243u = interfaceC1401i.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
        if (!interfaceC1401i.mo226L() && !(interfaceC1401i.mo230b() instanceof InterfaceC1385a)) {
            return listMo243u;
        }
        List listQ = AbstractC8092j.m34803Q(AbstractC8092j.m34789C(AbstractC8092j.m34809x(AbstractC8092j.m34801O(AbstractC9005e.m38603u(interfaceC1401i), C1412n0.f4615a), C1414o0.f4616a), C1416p0.f4617a));
        Iterator it = AbstractC9005e.m38603u(interfaceC1401i).iterator();
        do {
            listM = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC1393e));
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) next;
        if (interfaceC1393e != null && (interfaceC0418v0Mo240k = interfaceC1393e.mo240k()) != null) {
            listM = interfaceC0418v0Mo240k.getParameters();
        }
        if (listM == null) {
            listM = CollectionsKt.m34527m();
        }
        if (listQ.isEmpty() && listM.isEmpty()) {
            List listMo243u2 = interfaceC1401i.mo243u();
            Intrinsics.checkNotNullExpressionValue(listMo243u2, "getDeclaredTypeParameters(...)");
            return listMo243u2;
        }
        List<InterfaceC1410m0> listC0 = CollectionsKt.m34245C0(listQ, listM);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listC0, 10));
        for (InterfaceC1410m0 interfaceC1410m0 : listC0) {
            Intrinsics.m34619d(interfaceC1410m0);
            arrayList.add(m5241f(interfaceC1410m0, interfaceC1401i, listMo243u.size()));
        }
        return CollectionsKt.m34245C0(listMo243u, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m5243h(InterfaceC1409m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof InterfaceC1385a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m5244i(InterfaceC1409m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !(it instanceof InterfaceC1407l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Sequence m5245j(InterfaceC1409m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List typeParameters = ((InterfaceC1385a) it).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return CollectionsKt.m34269X(typeParameters);
    }
}
