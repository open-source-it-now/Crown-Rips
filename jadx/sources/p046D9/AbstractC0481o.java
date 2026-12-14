package p046D9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0420w0;
import p034C9.C0348G0;
import p034C9.C0370V;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p082G9.EnumC0823b;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: D9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0481o {
    /* JADX INFO: renamed from: a */
    private static final List m1897a(AbstractC0360M0 abstractC0360M0, EnumC0823b enumC0823b) {
        if (abstractC0360M0.mo1240J0().size() != abstractC0360M0.mo1242L0().getParameters().size()) {
            return null;
        }
        List listMo1240J0 = abstractC0360M0.mo1240J0();
        if (listMo1240J0 == null || !listMo1240J0.isEmpty()) {
            Iterator it = listMo1240J0.iterator();
            while (it.hasNext()) {
                if (((InterfaceC0338B0) it.next()).mo1267b() != EnumC0362N0.INVARIANT) {
                    List parameters = abstractC0360M0.mo1242L0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    List<Pair> listD1 = CollectionsKt.m34282d1(listMo1240J0, parameters);
                    ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listD1, 10));
                    for (Pair pair : listD1) {
                        InterfaceC0338B0 interfaceC0338B0M3407d = (InterfaceC0338B0) pair.getFirst();
                        InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) pair.getSecond();
                        if (interfaceC0338B0M3407d.mo1267b() != EnumC0362N0.INVARIANT) {
                            AbstractC0360M0 abstractC0360M0Mo1379O0 = (interfaceC0338B0M3407d.mo1268c() || interfaceC0338B0M3407d.mo1267b() != EnumC0362N0.IN_VARIANCE) ? null : interfaceC0338B0M3407d.getType().mo1379O0();
                            Intrinsics.m34619d(interfaceC1410m0);
                            interfaceC0338B0M3407d = AbstractC0889d.m3407d(new C0475i(enumC0823b, abstractC0360M0Mo1379O0, interfaceC0338B0M3407d, interfaceC1410m0));
                        }
                        arrayList.add(interfaceC0338B0M3407d);
                    }
                    C0348G0 c0348g0M1282c = AbstractC0420w0.f1456c.m1600b(abstractC0360M0.mo1242L0(), arrayList).m1282c();
                    int size = listMo1240J0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) listMo1240J0.get(i10);
                        InterfaceC0338B0 interfaceC0338B1 = (InterfaceC0338B0) arrayList.get(i10);
                        if (interfaceC0338B0.mo1267b() != EnumC0362N0.INVARIANT) {
                            List upperBounds = ((InterfaceC1410m0) abstractC0360M0.mo1242L0().getParameters().get(i10)).getUpperBounds();
                            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(AbstractC0472f.a.f1559a.mo1546a(c0348g0M1282c.m1314n((AbstractC0367S) it2.next(), EnumC0362N0.INVARIANT).mo1379O0()));
                            }
                            if (!interfaceC0338B0.mo1268c() && interfaceC0338B0.mo1267b() == EnumC0362N0.OUT_VARIANCE) {
                                arrayList2.add(AbstractC0472f.a.f1559a.mo1546a(interfaceC0338B0.getType().mo1379O0()));
                            }
                            AbstractC0367S type = interfaceC0338B1.getType();
                            Intrinsics.m34620e(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((C0475i) type).mo1242L0().m1895k(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0382d0 m1898b(AbstractC0382d0 type, EnumC0823b status) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        List listM1897a = m1897a(type, status);
        if (listM1897a != null) {
            return m1899c(type, listM1897a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static final AbstractC0382d0 m1899c(AbstractC0360M0 abstractC0360M0, List list) {
        return C0370V.m1412k(abstractC0360M0.mo1241K0(), abstractC0360M0.mo1242L0(), list, abstractC0360M0.mo1243M0(), null, 16, null);
    }
}
