package p129K8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0420w0;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: K8.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1271y {
    /* JADX INFO: renamed from: a */
    public static final AbstractC0420w0 m4780a(InterfaceC1393e from, InterfaceC1393e to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        from.mo243u().size();
        to.mo243u().size();
        AbstractC0420w0.a aVar = AbstractC0420w0.f1456c;
        List listMo243u = from.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo243u, 10));
        Iterator it = listMo243u.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1410m0) it.next()).mo240k());
        }
        List listMo243u2 = to.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listMo243u2, 10));
        Iterator it2 = listMo243u2.iterator();
        while (it2.hasNext()) {
            AbstractC0382d0 abstractC0382d0Mo180s = ((InterfaceC1410m0) it2.next()).mo180s();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
            arrayList2.add(AbstractC0889d.m3407d(abstractC0382d0Mo180s));
        }
        return AbstractC0420w0.a.m1598e(aVar, AbstractC7944L.m34342r(CollectionsKt.m34282d1(arrayList, arrayList2)), false, 2, null);
    }
}
