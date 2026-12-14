package p094H9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0358L0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0412s0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0396k0;
import p034C9.C0423y;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p046D9.InterfaceC0471e;
import p058E9.C0561i;
import p105I8.AbstractC0989i;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1548h;
import p462l8.C8206k;

/* JADX INFO: renamed from: H9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0889d {
    /* JADX INFO: renamed from: A */
    public static final AbstractC0367S m3398A(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0367S abstractC0367SM1353n = AbstractC0354J0.m1353n(abstractC0367S);
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1353n, "makeNotNullable(...)");
        return abstractC0367SM1353n;
    }

    /* JADX INFO: renamed from: B */
    public static final AbstractC0367S m3399B(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0367S abstractC0367SM1354o = AbstractC0354J0.m1354o(abstractC0367S);
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1354o, "makeNullable(...)");
        return abstractC0367SM1354o;
    }

    /* JADX INFO: renamed from: C */
    public static final AbstractC0367S m3400C(AbstractC0367S abstractC0367S, InterfaceC1548h newAnnotations) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return (abstractC0367S.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? abstractC0367S : abstractC0367S.mo1379O0().mo1263R0(AbstractC0412s0.m1564a(abstractC0367S.mo1241K0(), newAnnotations));
    }

    /* JADX INFO: renamed from: D */
    public static final AbstractC0367S m3401D(AbstractC0367S abstractC0367S) {
        AbstractC0360M0 abstractC0360M0M1292f;
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
            AbstractC0351I abstractC0351I = (AbstractC0351I) abstractC0360M0Mo1379O0;
            AbstractC0382d0 abstractC0382d0M1332T0 = abstractC0351I.m1332T0();
            if (!abstractC0382d0M1332T0.mo1242L0().getParameters().isEmpty() && abstractC0382d0M1332T0.mo1242L0().mo267q() != null) {
                List parameters = abstractC0382d0M1332T0.mo1242L0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C0396k0((InterfaceC1410m0) it.next()));
                }
                abstractC0382d0M1332T0 = AbstractC0346F0.m1292f(abstractC0382d0M1332T0, arrayList, null, 2, null);
            }
            AbstractC0382d0 abstractC0382d0M1333U0 = abstractC0351I.m1333U0();
            if (!abstractC0382d0M1333U0.mo1242L0().getParameters().isEmpty() && abstractC0382d0M1333U0.mo1242L0().mo267q() != null) {
                List parameters2 = abstractC0382d0M1333U0.mo1242L0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(parameters2, 10));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C0396k0((InterfaceC1410m0) it2.next()));
                }
                abstractC0382d0M1333U0 = AbstractC0346F0.m1292f(abstractC0382d0M1333U0, arrayList2, null, 2, null);
            }
            abstractC0360M0M1292f = C0370V.m1406e(abstractC0382d0M1332T0, abstractC0382d0M1333U0);
        } else {
            if (!(abstractC0360M0Mo1379O0 instanceof AbstractC0382d0)) {
                throw new C8206k();
            }
            AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) abstractC0360M0Mo1379O0;
            boolean zIsEmpty = abstractC0382d0.mo1242L0().getParameters().isEmpty();
            abstractC0360M0M1292f = abstractC0382d0;
            if (!zIsEmpty) {
                InterfaceC1399h interfaceC1399hMo267q = abstractC0382d0.mo1242L0().mo267q();
                abstractC0360M0M1292f = abstractC0382d0;
                if (interfaceC1399hMo267q != null) {
                    List parameters3 = abstractC0382d0.mo1242L0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(parameters3, 10));
                    Iterator it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new C0396k0((InterfaceC1410m0) it3.next()));
                    }
                    abstractC0360M0M1292f = AbstractC0346F0.m1292f(abstractC0382d0, arrayList3, null, 2, null);
                }
            }
        }
        return AbstractC0358L0.m1374b(abstractC0360M0M1292f, abstractC0360M0Mo1379O0);
    }

    /* JADX INFO: renamed from: E */
    public static final boolean m3402E(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return m3408e(abstractC0367S, C0888c.f2849a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m3403F(AbstractC0360M0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1399h interfaceC1399hMo267q = it.mo1242L0().mo267q();
        if (interfaceC1399hMo267q != null) {
            return (interfaceC1399hMo267q instanceof InterfaceC1408l0) || (interfaceC1399hMo267q instanceof InterfaceC1410m0);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC0338B0 m3407d(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return new C0342D0(abstractC0367S);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m3408e(AbstractC0367S abstractC0367S, Function1 predicate) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return AbstractC0354J0.m1342c(abstractC0367S, predicate);
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m3409f(AbstractC0367S abstractC0367S, InterfaceC0418v0 interfaceC0418v0, Set set) {
        boolean zM3409f;
        if (Intrinsics.m34617b(abstractC0367S.mo1242L0(), interfaceC0418v0)) {
            return true;
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        InterfaceC1401i interfaceC1401i = interfaceC1399hMo267q instanceof InterfaceC1401i ? (InterfaceC1401i) interfaceC1399hMo267q : null;
        List listMo243u = interfaceC1401i != null ? interfaceC1401i.mo243u() : null;
        Iterable<IndexedValue> iterableB1 = CollectionsKt.m34278b1(abstractC0367S.mo1240J0());
        if ((iterableB1 instanceof Collection) && ((Collection) iterableB1).isEmpty()) {
            return false;
        }
        for (IndexedValue indexedValue : iterableB1) {
            int index = indexedValue.getIndex();
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) indexedValue.getValue();
            InterfaceC1410m0 interfaceC1410m0 = listMo243u != null ? (InterfaceC1410m0) CollectionsKt.m34290l0(listMo243u, index) : null;
            if ((interfaceC1410m0 == null || set == null || !set.contains(interfaceC1410m0)) && !interfaceC0338B0.mo1268c()) {
                AbstractC0367S type = interfaceC0338B0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                zM3409f = m3409f(type, interfaceC0418v0, set);
            } else {
                zM3409f = false;
            }
            if (zM3409f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m3410g(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return m3408e(abstractC0367S, C0887b.f2848a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m3411h(AbstractC0360M0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1399h interfaceC1399hMo267q = it.mo1242L0().mo267q();
        if (interfaceC1399hMo267q != null) {
            return m3427x(interfaceC1399hMo267q);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m3412i(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return AbstractC0354J0.m1342c(abstractC0367S, C0886a.f2847a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Boolean m3413j(AbstractC0360M0 abstractC0360M0) {
        return Boolean.valueOf(AbstractC0354J0.m1352m(abstractC0360M0));
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC0338B0 m3414k(AbstractC0367S type, EnumC0362N0 projectionKind, InterfaceC1410m0 interfaceC1410m0) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectionKind, "projectionKind");
        if ((interfaceC1410m0 != null ? interfaceC1410m0.mo5205n() : null) == projectionKind) {
            projectionKind = EnumC0362N0.INVARIANT;
        }
        return new C0342D0(projectionKind, type);
    }

    /* JADX INFO: renamed from: l */
    public static final Set m3415l(AbstractC0367S abstractC0367S, Set set) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m3416m(abstractC0367S, abstractC0367S, linkedHashSet, set);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: m */
    private static final void m3416m(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, Set set, Set set2) {
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
            if (!Intrinsics.m34617b(abstractC0367S.mo1242L0(), abstractC0367S2.mo1242L0())) {
                set.add(interfaceC1399hMo267q);
                return;
            }
            for (AbstractC0367S abstractC0367S3 : ((InterfaceC1410m0) interfaceC1399hMo267q).getUpperBounds()) {
                Intrinsics.m34619d(abstractC0367S3);
                m3416m(abstractC0367S3, abstractC0367S2, set, set2);
            }
            return;
        }
        InterfaceC1399h interfaceC1399hMo267q2 = abstractC0367S.mo1242L0().mo267q();
        InterfaceC1401i interfaceC1401i = interfaceC1399hMo267q2 instanceof InterfaceC1401i ? (InterfaceC1401i) interfaceC1399hMo267q2 : null;
        List listMo243u = interfaceC1401i != null ? interfaceC1401i.mo243u() : null;
        int i10 = 0;
        for (InterfaceC0338B0 interfaceC0338B0 : abstractC0367S.mo1240J0()) {
            int i11 = i10 + 1;
            InterfaceC1410m0 interfaceC1410m0 = listMo243u != null ? (InterfaceC1410m0) CollectionsKt.m34290l0(listMo243u, i10) : null;
            if ((interfaceC1410m0 == null || set2 == null || !set2.contains(interfaceC1410m0)) && !interfaceC0338B0.mo1268c() && !CollectionsKt.m34271Y(set, interfaceC0338B0.getType().mo1242L0().mo267q()) && !Intrinsics.m34617b(interfaceC0338B0.getType().mo1242L0(), abstractC0367S2.mo1242L0())) {
                AbstractC0367S type = interfaceC0338B0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                m3416m(type, abstractC0367S2, set, set2);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final AbstractC0989i m3417n(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        AbstractC0989i abstractC0989iMo1398o = abstractC0367S.mo1242L0().mo1398o();
        Intrinsics.checkNotNullExpressionValue(abstractC0989iMo1398o, "getBuiltIns(...)");
        return abstractC0989iMo1398o;
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC0367S m3418o(InterfaceC1410m0 interfaceC1410m0) {
        Object obj;
        Intrinsics.checkNotNullParameter(interfaceC1410m0, "<this>");
        List upperBounds = interfaceC1410m0.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = interfaceC1410m0.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1399h interfaceC1399hMo267q = ((AbstractC0367S) next).mo1242L0().mo267q();
            InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
            if (interfaceC1393e != null && interfaceC1393e.mo237i() != EnumC1395f.INTERFACE && interfaceC1393e.mo237i() != EnumC1395f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC0367S abstractC0367S = (AbstractC0367S) obj;
        if (abstractC0367S != null) {
            return abstractC0367S;
        }
        List upperBounds3 = interfaceC1410m0.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds3, "getUpperBounds(...)");
        Object objJ0 = CollectionsKt.m34288j0(upperBounds3);
        Intrinsics.checkNotNullExpressionValue(objJ0, "first(...)");
        return (AbstractC0367S) objJ0;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m3419p(InterfaceC1410m0 typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return m3421r(typeParameter, null, null, 6, null);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m3420q(InterfaceC1410m0 typeParameter, InterfaceC0418v0 interfaceC0418v0, Set set) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        List<AbstractC0367S> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        if (upperBounds != null && upperBounds.isEmpty()) {
            return false;
        }
        for (AbstractC0367S abstractC0367S : upperBounds) {
            Intrinsics.m34619d(abstractC0367S);
            if (m3409f(abstractC0367S, typeParameter.mo180s().mo1242L0(), set) && (interfaceC0418v0 == null || Intrinsics.m34617b(abstractC0367S.mo1242L0(), interfaceC0418v0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ boolean m3421r(InterfaceC1410m0 interfaceC1410m0, InterfaceC0418v0 interfaceC0418v0, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC0418v0 = null;
        }
        if ((i10 & 4) != 0) {
            set = null;
        }
        return m3420q(interfaceC1410m0, interfaceC0418v0, set);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m3422s(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return AbstractC0989i.m3733g0(abstractC0367S);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m3423t(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return AbstractC0989i.m3741o0(abstractC0367S);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m3424u(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        if (!(abstractC0367S instanceof C0423y)) {
            return false;
        }
        ((C0423y) abstractC0367S).m1605X0();
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m3425v(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        if (!(abstractC0367S instanceof C0423y)) {
            return false;
        }
        ((C0423y) abstractC0367S).m1605X0();
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m3426w(AbstractC0367S abstractC0367S, AbstractC0367S superType) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return InterfaceC0471e.f1558a.mo1862b(abstractC0367S, superType);
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m3427x(InterfaceC1399h interfaceC1399h) {
        Intrinsics.checkNotNullParameter(interfaceC1399h, "<this>");
        return (interfaceC1399h instanceof InterfaceC1410m0) && (((InterfaceC1410m0) interfaceC1399h).mo230b() instanceof InterfaceC1408l0);
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m3428y(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return AbstractC0354J0.m1352m(abstractC0367S);
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m3429z(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (type instanceof C0561i) && ((C0561i) type).m2292V0().m2299c();
    }
}
