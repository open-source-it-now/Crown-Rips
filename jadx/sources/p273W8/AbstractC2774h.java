package p273W8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1548h;
import p177O8.C1857V;
import p297Y8.C3029a0;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: W8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2774h {
    /* JADX INFO: renamed from: a */
    public static final List m10754a(Collection newValueParameterTypes, Collection oldValueParameters, InterfaceC1385a newOwner) {
        Intrinsics.checkNotNullParameter(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.checkNotNullParameter(oldValueParameters, "oldValueParameters");
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<Pair> listD1 = CollectionsKt.m34282d1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listD1, 10));
        for (Pair pair : listD1) {
            AbstractC0367S abstractC0367S = (AbstractC0367S) pair.getFirst();
            InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) pair.getSecond();
            int index = interfaceC1424t0.getIndex();
            InterfaceC1548h annotations = interfaceC1424t0.getAnnotations();
            C7922f name = interfaceC1424t0.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean zMo5280q0 = interfaceC1424t0.mo5280q0();
            boolean zMo5277X = interfaceC1424t0.mo5277X();
            boolean zMo5276V = interfaceC1424t0.mo5276V();
            AbstractC0367S abstractC0367SM3783k = interfaceC1424t0.mo5278g0() != null ? AbstractC9005e.m38601s(newOwner).mo2265o().m3783k(abstractC0367S) : null;
            InterfaceC1400h0 interfaceC1400h0Mo239j = interfaceC1424t0.mo239j();
            Intrinsics.checkNotNullExpressionValue(interfaceC1400h0Mo239j, "getSource(...)");
            arrayList.add(new C1857V(newOwner, null, index, annotations, name, abstractC0367S, zMo5280q0, zMo5277X, zMo5276V, abstractC0367SM3783k, interfaceC1400h0Mo239j));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final C3029a0 m10755b(InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
        InterfaceC1393e interfaceC1393eM38606x = AbstractC9005e.m38606x(interfaceC1393e);
        if (interfaceC1393eM38606x == null) {
            return null;
        }
        InterfaceC9262k interfaceC9262kMo228P = interfaceC1393eM38606x.mo228P();
        C3029a0 c3029a0 = interfaceC9262kMo228P instanceof C3029a0 ? (C3029a0) interfaceC9262kMo228P : null;
        return c3029a0 == null ? m10755b(interfaceC1393eM38606x) : c3029a0;
    }
}
