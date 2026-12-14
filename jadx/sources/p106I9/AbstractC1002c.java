package p106I9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0358L0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0420w0;
import p034C9.C0342D0;
import p034C9.C0348G0;
import p034C9.C0370V;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1410m0;
import p462l8.C8206k;
import p513p9.AbstractC8645e;
import p513p9.InterfaceC8642b;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: I9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1002c {

    /* JADX INFO: renamed from: I9.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3266a;

        static {
            int[] iArr = new int[EnumC0362N0.values().length];
            try {
                iArr[EnumC0362N0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0362N0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0362N0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3266a = iArr;
        }
    }

    /* JADX INFO: renamed from: I9.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC0420w0 {
        b() {
        }

        @Override // p034C9.AbstractC0420w0
        /* JADX INFO: renamed from: k */
        public InterfaceC0338B0 mo1492k(InterfaceC0418v0 key) {
            Intrinsics.checkNotNullParameter(key, "key");
            InterfaceC8642b interfaceC8642b = key instanceof InterfaceC8642b ? (InterfaceC8642b) key : null;
            if (interfaceC8642b == null) {
                return null;
            }
            return interfaceC8642b.mo1893b().mo1268c() ? new C0342D0(EnumC0362N0.OUT_VARIANCE, interfaceC8642b.mo1893b().getType()) : interfaceC8642b.mo1893b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C1000a m3848b(AbstractC0367S type) {
        Object objM3853g;
        Intrinsics.checkNotNullParameter(type, "type");
        if (AbstractC0357L.m1370b(type)) {
            C1000a c1000aM3848b = m3848b(AbstractC0357L.m1371c(type));
            C1000a c1000aM3848b2 = m3848b(AbstractC0357L.m1372d(type));
            return new C1000a(AbstractC0358L0.m1374b(C0370V.m1406e(AbstractC0357L.m1371c((AbstractC0367S) c1000aM3848b.m3845c()), AbstractC0357L.m1372d((AbstractC0367S) c1000aM3848b2.m3845c())), type), AbstractC0358L0.m1374b(C0370V.m1406e(AbstractC0357L.m1371c((AbstractC0367S) c1000aM3848b.m3846d()), AbstractC0357L.m1372d((AbstractC0367S) c1000aM3848b2.m3846d())), type));
        }
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = type.mo1242L0();
        if (AbstractC8645e.m37209f(type)) {
            Intrinsics.m34620e(interfaceC0418v0Mo1242L0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            InterfaceC0338B0 interfaceC0338B0Mo1893b = ((InterfaceC8642b) interfaceC0418v0Mo1242L0).mo1893b();
            AbstractC0367S type2 = interfaceC0338B0Mo1893b.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            AbstractC0367S abstractC0367SM3849c = m3849c(type2, type);
            int i10 = a.f3266a[interfaceC0338B0Mo1893b.mo1267b().ordinal()];
            if (i10 == 2) {
                return new C1000a(abstractC0367SM3849c, AbstractC0889d.m3417n(type).m3764J());
            }
            if (i10 == 3) {
                AbstractC0382d0 abstractC0382d0M3763I = AbstractC0889d.m3417n(type).m3763I();
                Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3763I, "getNothingType(...)");
                return new C1000a(m3849c(abstractC0382d0M3763I, type), abstractC0367SM3849c);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + interfaceC0338B0Mo1893b);
        }
        if (type.mo1240J0().isEmpty() || type.mo1240J0().size() != interfaceC0418v0Mo1242L0.getParameters().size()) {
            return new C1000a(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listMo1240J0 = type.mo1240J0();
        List parameters = interfaceC0418v0Mo1242L0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        for (Pair pair : CollectionsKt.m34282d1(listMo1240J0, parameters)) {
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) pair.getFirst();
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) pair.getSecond();
            Intrinsics.m34619d(interfaceC1410m0);
            C1003d c1003dM3855i = m3855i(interfaceC0338B0, interfaceC1410m0);
            if (interfaceC0338B0.mo1268c()) {
                arrayList.add(c1003dM3855i);
                arrayList2.add(c1003dM3855i);
            } else {
                C1000a c1000aM3852f = m3852f(c1003dM3855i);
                C1003d c1003d = (C1003d) c1000aM3852f.m3843a();
                C1003d c1003d2 = (C1003d) c1000aM3852f.m3844b();
                arrayList.add(c1003d);
                arrayList2.add(c1003d2);
            }
        }
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((C1003d) it.next()).m3861d()) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            objM3853g = AbstractC0889d.m3417n(type).m3763I();
            Intrinsics.checkNotNullExpressionValue(objM3853g, "getNothingType(...)");
        } else {
            objM3853g = m3853g(type, arrayList);
        }
        return new C1000a(objM3853g, m3853g(type, arrayList2));
    }

    /* JADX INFO: renamed from: c */
    private static final AbstractC0367S m3849c(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2) {
        AbstractC0367S abstractC0367SM1356q = AbstractC0354J0.m1356q(abstractC0367S, abstractC0367S2.mo1243M0());
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1356q, "makeNullableIfNeeded(...)");
        return abstractC0367SM1356q;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC0338B0 m3850d(InterfaceC0338B0 interfaceC0338B0, boolean z10) {
        if (interfaceC0338B0 == null) {
            return null;
        }
        if (!interfaceC0338B0.mo1268c()) {
            AbstractC0367S type = interfaceC0338B0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (AbstractC0354J0.m1342c(type, C1001b.f3265a)) {
                EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0.mo1267b();
                Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b, "getProjectionKind(...)");
                if (enumC0362N0Mo1267b == EnumC0362N0.OUT_VARIANCE) {
                    return new C0342D0(enumC0362N0Mo1267b, (AbstractC0367S) m3848b(type).m3846d());
                }
                return z10 ? new C0342D0(enumC0362N0Mo1267b, (AbstractC0367S) m3848b(type).m3845c()) : m3854h(interfaceC0338B0);
            }
        }
        return interfaceC0338B0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Boolean m3851e(AbstractC0360M0 abstractC0360M0) {
        Intrinsics.m34619d(abstractC0360M0);
        return Boolean.valueOf(AbstractC8645e.m37209f(abstractC0360M0));
    }

    /* JADX INFO: renamed from: f */
    private static final C1000a m3852f(C1003d c1003d) {
        C1000a c1000aM3848b = m3848b(c1003d.m3858a());
        AbstractC0367S abstractC0367S = (AbstractC0367S) c1000aM3848b.m3843a();
        AbstractC0367S abstractC0367S2 = (AbstractC0367S) c1000aM3848b.m3844b();
        C1000a c1000aM3848b2 = m3848b(c1003d.m3859b());
        return new C1000a(new C1003d(c1003d.m3860c(), abstractC0367S2, (AbstractC0367S) c1000aM3848b2.m3843a()), new C1003d(c1003d.m3860c(), abstractC0367S, (AbstractC0367S) c1000aM3848b2.m3844b()));
    }

    /* JADX INFO: renamed from: g */
    private static final AbstractC0367S m3853g(AbstractC0367S abstractC0367S, List list) {
        abstractC0367S.mo1240J0().size();
        list.size();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m3856j((C1003d) it.next()));
        }
        return AbstractC0346F0.m1291e(abstractC0367S, arrayList, null, null, 6, null);
    }

    /* JADX INFO: renamed from: h */
    private static final InterfaceC0338B0 m3854h(InterfaceC0338B0 interfaceC0338B0) {
        C0348G0 c0348g0M1303g = C0348G0.m1303g(new b());
        Intrinsics.checkNotNullExpressionValue(c0348g0M1303g, "create(...)");
        return c0348g0M1303g.m1317t(interfaceC0338B0);
    }

    /* JADX INFO: renamed from: i */
    private static final C1003d m3855i(InterfaceC0338B0 interfaceC0338B0, InterfaceC1410m0 interfaceC1410m0) {
        int i10 = a.f3266a[C0348G0.m1299c(interfaceC1410m0.mo5205n(), interfaceC0338B0).ordinal()];
        if (i10 == 1) {
            AbstractC0367S type = interfaceC0338B0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            AbstractC0367S type2 = interfaceC0338B0.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            return new C1003d(interfaceC1410m0, type, type2);
        }
        if (i10 == 2) {
            AbstractC0367S type3 = interfaceC0338B0.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
            AbstractC0382d0 abstractC0382d0M3764J = AbstractC9005e.m38595m(interfaceC1410m0).m3764J();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3764J, "getNullableAnyType(...)");
            return new C1003d(interfaceC1410m0, type3, abstractC0382d0M3764J);
        }
        if (i10 != 3) {
            throw new C8206k();
        }
        AbstractC0382d0 abstractC0382d0M3763I = AbstractC9005e.m38595m(interfaceC1410m0).m3763I();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3763I, "getNothingType(...)");
        AbstractC0367S type4 = interfaceC0338B0.getType();
        Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
        return new C1003d(interfaceC1410m0, abstractC0382d0M3763I, type4);
    }

    /* JADX INFO: renamed from: j */
    private static final InterfaceC0338B0 m3856j(C1003d c1003d) {
        c1003d.m3861d();
        if (!Intrinsics.m34617b(c1003d.m3858a(), c1003d.m3859b())) {
            EnumC0362N0 enumC0362N0Mo5205n = c1003d.m3860c().mo5205n();
            EnumC0362N0 enumC0362N0 = EnumC0362N0.IN_VARIANCE;
            if (enumC0362N0Mo5205n != enumC0362N0) {
                if (!AbstractC0989i.m3741o0(c1003d.m3858a()) || c1003d.m3860c().mo5205n() == enumC0362N0) {
                    return AbstractC0989i.m3744q0(c1003d.m3859b()) ? new C0342D0(m3857k(c1003d, enumC0362N0), c1003d.m3858a()) : new C0342D0(m3857k(c1003d, EnumC0362N0.OUT_VARIANCE), c1003d.m3859b());
                }
                return new C0342D0(m3857k(c1003d, EnumC0362N0.OUT_VARIANCE), c1003d.m3859b());
            }
        }
        return new C0342D0(c1003d.m3858a());
    }

    /* JADX INFO: renamed from: k */
    private static final EnumC0362N0 m3857k(C1003d c1003d, EnumC0362N0 enumC0362N0) {
        return enumC0362N0 == c1003d.m3860c().mo5205n() ? EnumC0362N0.INVARIANT : enumC0362N0;
    }
}
