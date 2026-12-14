package p034C9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p046D9.C0475i;

/* JADX INFO: renamed from: C9.h0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0390h0 {
    /* JADX INFO: renamed from: a */
    public static final C0375a m1476a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof C0375a) {
            return (C0375a) abstractC0360M0Mo1379O0;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0382d0 m1477b(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        C0375a c0375aM1476a = m1476a(abstractC0367S);
        if (c0375aM1476a != null) {
            return c0375aM1476a.m1427X0();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m1478c(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return abstractC0367S.mo1379O0() instanceof C0423y;
    }

    /* JADX INFO: renamed from: d */
    private static final C0366Q m1479d(C0366Q c0366q) {
        AbstractC0367S abstractC0367S;
        Collection collectionMo1399p = c0366q.mo1399p();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo1399p, 10));
        Iterator it = collectionMo1399p.iterator();
        boolean z10 = false;
        while (true) {
            abstractC0367S = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC0367S abstractC0367SM1481f = (AbstractC0367S) it.next();
            if (AbstractC0354J0.m1351l(abstractC0367SM1481f)) {
                abstractC0367SM1481f = m1481f(abstractC0367SM1481f.mo1379O0(), false, 1, null);
                z10 = true;
            }
            arrayList.add(abstractC0367SM1481f);
        }
        if (!z10) {
            return null;
        }
        AbstractC0367S abstractC0367SM1395i = c0366q.m1395i();
        if (abstractC0367SM1395i != null) {
            if (AbstractC0354J0.m1351l(abstractC0367SM1395i)) {
                abstractC0367SM1395i = m1481f(abstractC0367SM1395i.mo1379O0(), false, 1, null);
            }
            abstractC0367S = abstractC0367SM1395i;
        }
        return new C0366Q(arrayList).m1400s(abstractC0367S);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC0360M0 m1480e(AbstractC0360M0 abstractC0360M0, boolean z10) {
        Intrinsics.checkNotNullParameter(abstractC0360M0, "<this>");
        C0423y c0423yM1608c = C0423y.a.m1608c(C0423y.f1462d, abstractC0360M0, z10, false, 4, null);
        if (c0423yM1608c != null) {
            return c0423yM1608c;
        }
        AbstractC0382d0 abstractC0382d0M1482g = m1482g(abstractC0360M0);
        return abstractC0382d0M1482g != null ? abstractC0382d0M1482g : abstractC0360M0.mo1262P0(false);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ AbstractC0360M0 m1481f(AbstractC0360M0 abstractC0360M0, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m1480e(abstractC0360M0, z10);
    }

    /* JADX INFO: renamed from: g */
    private static final AbstractC0382d0 m1482g(AbstractC0367S abstractC0367S) {
        C0366Q c0366qM1479d;
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0367S.mo1242L0();
        C0366Q c0366q = interfaceC0418v0Mo1242L0 instanceof C0366Q ? (C0366Q) interfaceC0418v0Mo1242L0 : null;
        if (c0366q == null || (c0366qM1479d = m1479d(c0366q)) == null) {
            return null;
        }
        return c0366qM1479d.m1394g();
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC0382d0 m1483h(AbstractC0382d0 abstractC0382d0, boolean z10) {
        Intrinsics.checkNotNullParameter(abstractC0382d0, "<this>");
        C0423y c0423yM1608c = C0423y.a.m1608c(C0423y.f1462d, abstractC0382d0, z10, false, 4, null);
        if (c0423yM1608c != null) {
            return c0423yM1608c;
        }
        AbstractC0382d0 abstractC0382d0M1482g = m1482g(abstractC0382d0);
        return abstractC0382d0M1482g == null ? abstractC0382d0.mo1262P0(false) : abstractC0382d0M1482g;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ AbstractC0382d0 m1484i(AbstractC0382d0 abstractC0382d0, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m1483h(abstractC0382d0, z10);
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC0382d0 m1485j(AbstractC0382d0 abstractC0382d0, AbstractC0382d0 abbreviatedType) {
        Intrinsics.checkNotNullParameter(abstractC0382d0, "<this>");
        Intrinsics.checkNotNullParameter(abbreviatedType, "abbreviatedType");
        return AbstractC0371W.m1420a(abstractC0382d0) ? abstractC0382d0 : new C0375a(abstractC0382d0, abbreviatedType);
    }

    /* JADX INFO: renamed from: k */
    public static final C0475i m1486k(C0475i c0475i) {
        Intrinsics.checkNotNullParameter(c0475i, "<this>");
        return new C0475i(c0475i.m1878U0(), c0475i.mo1242L0(), c0475i.m1880W0(), c0475i.mo1241K0(), c0475i.mo1243M0(), true);
    }
}
