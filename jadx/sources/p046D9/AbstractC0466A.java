package p046D9;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0420w0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p106I9.AbstractC1002c;
import p141L8.InterfaceC1409m;
import p486n9.AbstractC8369n;
import p513p9.AbstractC8645e;

/* JADX INFO: renamed from: D9.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0466A {
    /* JADX INFO: renamed from: a */
    private static final AbstractC0367S m1774a(AbstractC0367S abstractC0367S) {
        return (AbstractC0367S) AbstractC1002c.m3848b(abstractC0367S).m3846d();
    }

    /* JADX INFO: renamed from: b */
    private static final String m1775b(InterfaceC0418v0 interfaceC0418v0) {
        StringBuilder sb2 = new StringBuilder();
        m1776c("type: " + interfaceC0418v0, sb2);
        m1776c("hashCode: " + interfaceC0418v0.hashCode(), sb2);
        m1776c("javaClass: " + interfaceC0418v0.getClass().getCanonicalName(), sb2);
        for (InterfaceC1409m interfaceC1409mMo267q = interfaceC0418v0.mo267q(); interfaceC1409mMo267q != null; interfaceC1409mMo267q = interfaceC1409mMo267q.mo230b()) {
            m1776c("fqName: " + AbstractC8369n.f31650h.mo35969M(interfaceC1409mMo267q), sb2);
            m1776c("javaClass: " + interfaceC1409mMo267q.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    private static final StringBuilder m1776c(String str, StringBuilder sb2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
        return sb2;
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC0367S m1777d(AbstractC0367S subtype, AbstractC0367S supertype, InterfaceC0490x typeCheckingProcedureCallbacks) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        Intrinsics.checkNotNullParameter(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new C0487u(subtype, null));
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = supertype.mo1242L0();
        while (!arrayDeque.isEmpty()) {
            C0487u c0487u = (C0487u) arrayDeque.poll();
            AbstractC0367S abstractC0367SM1981b = c0487u.m1981b();
            InterfaceC0418v0 interfaceC0418v0Mo1242L1 = abstractC0367SM1981b.mo1242L0();
            if (typeCheckingProcedureCallbacks.mo1983a(interfaceC0418v0Mo1242L1, interfaceC0418v0Mo1242L0)) {
                boolean zMo1243M0 = abstractC0367SM1981b.mo1243M0();
                for (C0487u c0487uM1980a = c0487u.m1980a(); c0487uM1980a != null; c0487uM1980a = c0487uM1980a.m1980a()) {
                    AbstractC0367S abstractC0367SM1981b2 = c0487uM1980a.m1981b();
                    List listMo1240J0 = abstractC0367SM1981b2.mo1240J0();
                    if (listMo1240J0 != null && listMo1240J0.isEmpty()) {
                        abstractC0367SM1981b = AbstractC0420w0.f1456c.m1599a(abstractC0367SM1981b2).m1282c().m1314n(abstractC0367SM1981b, EnumC0362N0.INVARIANT);
                        Intrinsics.m34619d(abstractC0367SM1981b);
                        break;
                    }
                    Iterator it = listMo1240J0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            abstractC0367SM1981b = AbstractC0420w0.f1456c.m1599a(abstractC0367SM1981b2).m1282c().m1314n(abstractC0367SM1981b, EnumC0362N0.INVARIANT);
                            Intrinsics.m34619d(abstractC0367SM1981b);
                            break;
                        }
                        EnumC0362N0 enumC0362N0Mo1267b = ((InterfaceC0338B0) it.next()).mo1267b();
                        EnumC0362N0 enumC0362N0 = EnumC0362N0.INVARIANT;
                        if (enumC0362N0Mo1267b != enumC0362N0) {
                            AbstractC0367S abstractC0367SM1314n = AbstractC8645e.m37211h(AbstractC0420w0.f1456c.m1599a(abstractC0367SM1981b2), false, 1, null).m1282c().m1314n(abstractC0367SM1981b, enumC0362N0);
                            Intrinsics.checkNotNullExpressionValue(abstractC0367SM1314n, "safeSubstitute(...)");
                            abstractC0367SM1981b = m1774a(abstractC0367SM1314n);
                            break;
                        }
                    }
                    zMo1243M0 = zMo1243M0 || abstractC0367SM1981b2.mo1243M0();
                }
                InterfaceC0418v0 interfaceC0418v0Mo1242L2 = abstractC0367SM1981b.mo1242L0();
                if (typeCheckingProcedureCallbacks.mo1983a(interfaceC0418v0Mo1242L2, interfaceC0418v0Mo1242L0)) {
                    return AbstractC0354J0.m1355p(abstractC0367SM1981b, zMo1243M0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + m1775b(interfaceC0418v0Mo1242L2) + ", \n\nsupertype: " + m1775b(interfaceC0418v0Mo1242L0) + " \n" + typeCheckingProcedureCallbacks.mo1983a(interfaceC0418v0Mo1242L2, interfaceC0418v0Mo1242L0));
            }
            for (AbstractC0367S abstractC0367S : interfaceC0418v0Mo1242L1.mo1399p()) {
                Intrinsics.m34619d(abstractC0367S);
                arrayDeque.add(new C0487u(abstractC0367S, c0487u));
            }
        }
        return null;
    }
}
