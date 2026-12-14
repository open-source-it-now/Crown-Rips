package p249U8;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p273W8.C2771e;
import p273W8.InterfaceC2769c;
import p359d9.AbstractC6049C;
import p359d9.AbstractC6075s;
import p449k9.C7922f;
import p498o9.InterfaceC8499j;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: U8.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2566z implements InterfaceC8499j {

    /* JADX INFO: renamed from: a */
    public static final a f9139a = new a(null);

    /* JADX INFO: renamed from: U8.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final boolean m9990b(InterfaceC1434z interfaceC1434z) {
            if (interfaceC1434z.mo2278h().size() != 1) {
                return false;
            }
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1434z.mo230b();
            InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
            if (interfaceC1393e == null) {
                return false;
            }
            List listMo2278h = interfaceC1434z.mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC1424t0) CollectionsKt.m34248F0(listMo2278h)).getType().mo1242L0().mo267q();
            InterfaceC1393e interfaceC1393e2 = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
            return interfaceC1393e2 != null && AbstractC0989i.m3747s0(interfaceC1393e) && Intrinsics.m34617b(AbstractC9005e.m38597o(interfaceC1393e), AbstractC9005e.m38597o(interfaceC1393e2));
        }

        /* JADX INFO: renamed from: c */
        private final AbstractC6075s m9991c(InterfaceC1434z interfaceC1434z, InterfaceC1424t0 interfaceC1424t0) {
            if (AbstractC6049C.m25629e(interfaceC1434z) || m9990b(interfaceC1434z)) {
                AbstractC0367S type = interfaceC1424t0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                return AbstractC6049C.m25631g(AbstractC0889d.m3399B(type));
            }
            AbstractC0367S type2 = interfaceC1424t0.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            return AbstractC6049C.m25631g(type2);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m9992a(InterfaceC1385a superDescriptor, InterfaceC1385a subDescriptor) {
            Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
            Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof C2771e) && (superDescriptor instanceof InterfaceC1434z)) {
                C2771e c2771e = (C2771e) subDescriptor;
                c2771e.mo2278h().size();
                InterfaceC1434z interfaceC1434z = (InterfaceC1434z) superDescriptor;
                interfaceC1434z.mo2278h().size();
                List listMo2278h = c2771e.mo2263a().mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                List listMo2278h2 = interfaceC1434z.mo2263a().mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
                for (Pair pair : CollectionsKt.m34282d1(listMo2278h, listMo2278h2)) {
                    InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) pair.getFirst();
                    InterfaceC1424t0 interfaceC1424t1 = (InterfaceC1424t0) pair.getSecond();
                    Intrinsics.m34619d(interfaceC1424t0);
                    boolean z10 = m9991c((InterfaceC1434z) subDescriptor, interfaceC1424t0) instanceof AbstractC6075s.d;
                    Intrinsics.m34619d(interfaceC1424t1);
                    if (z10 != (m9991c(interfaceC1434z, interfaceC1424t1) instanceof AbstractC6075s.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m9989c(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2, InterfaceC1393e interfaceC1393e) {
        if ((interfaceC1385a instanceof InterfaceC1387b) && (interfaceC1385a2 instanceof InterfaceC1434z) && !AbstractC0989i.m3734h0(interfaceC1385a2)) {
            C2549i c2549i = C2549i.f9108o;
            InterfaceC1434z interfaceC1434z = (InterfaceC1434z) interfaceC1385a2;
            C7922f name = interfaceC1434z.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!c2549i.m9942n(name)) {
                AbstractC2539U.a aVar = AbstractC2539U.f9057a;
                C7922f name2 = interfaceC1434z.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (!aVar.m9888k(name2)) {
                    return false;
                }
            }
            InterfaceC1387b interfaceC1387bM9864j = AbstractC2538T.m9864j((InterfaceC1387b) interfaceC1385a);
            boolean z10 = interfaceC1385a instanceof InterfaceC1434z;
            InterfaceC1434z interfaceC1434z2 = z10 ? (InterfaceC1434z) interfaceC1385a : null;
            if (!(interfaceC1434z2 != null && interfaceC1434z.mo5297t0() == interfaceC1434z2.mo5297t0()) && (interfaceC1387bM9864j == null || !interfaceC1434z.mo5297t0())) {
                return true;
            }
            if ((interfaceC1393e instanceof InterfaceC2769c) && interfaceC1434z.mo5296a0() == null && interfaceC1387bM9864j != null && !AbstractC2538T.m9866l(interfaceC1393e, interfaceC1387bM9864j)) {
                if ((interfaceC1387bM9864j instanceof InterfaceC1434z) && z10 && C2549i.m9938l((InterfaceC1434z) interfaceC1387bM9864j) != null) {
                    String strM25627c = AbstractC6049C.m25627c(interfaceC1434z, false, false, 2, null);
                    InterfaceC1434z interfaceC1434zMo2263a = ((InterfaceC1434z) interfaceC1385a).mo2263a();
                    Intrinsics.checkNotNullExpressionValue(interfaceC1434zMo2263a, "getOriginal(...)");
                    if (Intrinsics.m34617b(strM25627c, AbstractC6049C.m25627c(interfaceC1434zMo2263a, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p498o9.InterfaceC8499j
    /* JADX INFO: renamed from: a */
    public InterfaceC8499j.a mo9964a() {
        return InterfaceC8499j.a.CONFLICTS_ONLY;
    }

    @Override // p498o9.InterfaceC8499j
    /* JADX INFO: renamed from: b */
    public InterfaceC8499j.b mo9965b(InterfaceC1385a superDescriptor, InterfaceC1385a subDescriptor, InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (m9989c(superDescriptor, subDescriptor, interfaceC1393e)) {
            return InterfaceC8499j.b.INCOMPATIBLE;
        }
        return f9139a.m9992a(superDescriptor, subDescriptor) ? InterfaceC8499j.b.INCOMPATIBLE : InterfaceC8499j.b.UNKNOWN;
    }
}
