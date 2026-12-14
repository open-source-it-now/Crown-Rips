package p498o9;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1423t;
import p141L8.InterfaceC1387b;

/* JADX INFO: renamed from: o9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8512w {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1387b m36827a(Collection descriptors) {
        Integer numM5257d;
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        descriptors.isEmpty();
        Iterator it = descriptors.iterator();
        InterfaceC1387b interfaceC1387b = null;
        while (it.hasNext()) {
            InterfaceC1387b interfaceC1387b2 = (InterfaceC1387b) it.next();
            if (interfaceC1387b == null || ((numM5257d = AbstractC1423t.m5257d(interfaceC1387b.getVisibility(), interfaceC1387b2.getVisibility())) != null && numM5257d.intValue() < 0)) {
                interfaceC1387b = interfaceC1387b2;
            }
        }
        Intrinsics.m34619d(interfaceC1387b);
        return interfaceC1387b;
    }
}
