package p046D9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0343E;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.C0370V;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p462l8.C8206k;

/* JADX INFO: renamed from: D9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0470d {
    /* JADX INFO: renamed from: a */
    public static final AbstractC0360M0 m1861a(Collection types) {
        AbstractC0382d0 abstractC0382d0M1332T0;
        Intrinsics.checkNotNullParameter(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (AbstractC0360M0) CollectionsKt.m34247E0(types);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(types, 10));
        Iterator it = types.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC0360M0 abstractC0360M0 = (AbstractC0360M0) it.next();
            z10 = z10 || AbstractC0371W.m1420a(abstractC0360M0);
            if (abstractC0360M0 instanceof AbstractC0382d0) {
                abstractC0382d0M1332T0 = (AbstractC0382d0) abstractC0360M0;
            } else {
                if (!(abstractC0360M0 instanceof AbstractC0351I)) {
                    throw new C8206k();
                }
                if (AbstractC0343E.m1281a(abstractC0360M0)) {
                    return abstractC0360M0;
                }
                abstractC0382d0M1332T0 = ((AbstractC0351I) abstractC0360M0).m1332T0();
                z11 = true;
            }
            arrayList.add(abstractC0382d0M1332T0);
        }
        if (z10) {
            return C0564l.m2302d(EnumC0563k.f1866A0, types.toString());
        }
        if (!z11) {
            return C0492z.f1590a.m1993d(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(types, 10));
        Iterator it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC0357L.m1372d((AbstractC0360M0) it2.next()));
        }
        C0492z c0492z = C0492z.f1590a;
        return C0370V.m1406e(c0492z.m1993d(arrayList), c0492z.m1993d(arrayList2));
    }
}
