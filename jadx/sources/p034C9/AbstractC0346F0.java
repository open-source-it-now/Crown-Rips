package p034C9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p058E9.C0561i;
import p153M8.C1556p;
import p153M8.InterfaceC1548h;
import p462l8.C8206k;

/* JADX INFO: renamed from: C9.F0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0346F0 {
    /* JADX INFO: renamed from: a */
    public static final AbstractC0382d0 m1287a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        AbstractC0382d0 abstractC0382d0 = abstractC0360M0Mo1379O0 instanceof AbstractC0382d0 ? (AbstractC0382d0) abstractC0360M0Mo1379O0 : null;
        if (abstractC0382d0 != null) {
            return abstractC0382d0;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC0367S).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0367S m1288b(AbstractC0367S abstractC0367S, List newArguments, InterfaceC1548h newAnnotations) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return m1291e(abstractC0367S, newArguments, newAnnotations, null, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0367S m1289c(AbstractC0367S abstractC0367S, List newArguments, InterfaceC1548h newAnnotations, List newArgumentsForUpperBound) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == abstractC0367S.mo1240J0()) && newAnnotations == abstractC0367S.getAnnotations()) {
            return abstractC0367S;
        }
        C0410r0 c0410r0Mo1241K0 = abstractC0367S.mo1241K0();
        if ((newAnnotations instanceof C1556p) && ((C1556p) newAnnotations).isEmpty()) {
            newAnnotations = InterfaceC1548h.f5150g.m5836b();
        }
        C0410r0 c0410r0M1564a = AbstractC0412s0.m1564a(c0410r0Mo1241K0, newAnnotations);
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
            AbstractC0351I abstractC0351I = (AbstractC0351I) abstractC0360M0Mo1379O0;
            return C0370V.m1406e(m1290d(abstractC0351I.m1332T0(), newArguments, c0410r0M1564a), m1290d(abstractC0351I.m1333U0(), newArgumentsForUpperBound, c0410r0M1564a));
        }
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0382d0) {
            return m1290d((AbstractC0382d0) abstractC0360M0Mo1379O0, newArguments, c0410r0M1564a);
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC0382d0 m1290d(AbstractC0382d0 abstractC0382d0, List newArguments, C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(abstractC0382d0, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == abstractC0382d0.mo1241K0()) {
            return abstractC0382d0;
        }
        if (newArguments.isEmpty()) {
            return abstractC0382d0.mo1263R0(newAttributes);
        }
        return abstractC0382d0 instanceof C0561i ? ((C0561i) abstractC0382d0).m2294X0(newArguments) : C0370V.m1412k(newAttributes, abstractC0382d0.mo1242L0(), newArguments, abstractC0382d0.mo1243M0(), null, 16, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ AbstractC0367S m1291e(AbstractC0367S abstractC0367S, List list, InterfaceC1548h interfaceC1548h, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = abstractC0367S.mo1240J0();
        }
        if ((i10 & 2) != 0) {
            interfaceC1548h = abstractC0367S.getAnnotations();
        }
        if ((i10 & 4) != 0) {
            list2 = list;
        }
        return m1289c(abstractC0367S, list, interfaceC1548h, list2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ AbstractC0382d0 m1292f(AbstractC0382d0 abstractC0382d0, List list, C0410r0 c0410r0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = abstractC0382d0.mo1240J0();
        }
        if ((i10 & 2) != 0) {
            c0410r0 = abstractC0382d0.mo1241K0();
        }
        return m1290d(abstractC0382d0, list, c0410r0);
    }
}
