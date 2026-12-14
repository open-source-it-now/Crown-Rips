package p359d9;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p105I8.C0995o;
import p129K8.C1249c;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p249U8.AbstractC2538T;
import p249U8.C2549i;
import p449k9.C7918b;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;
import p561t9.C9061d;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: d9.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6049C {
    /* JADX INFO: renamed from: a */
    private static final void m25625a(StringBuilder sb2, AbstractC0367S abstractC0367S) {
        sb2.append(m25631g(abstractC0367S));
    }

    /* JADX INFO: renamed from: b */
    public static final String m25626b(InterfaceC1434z interfaceC1434z, boolean z10, boolean z11) {
        String strM34183b;
        Intrinsics.checkNotNullParameter(interfaceC1434z, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC1434z instanceof InterfaceC1407l) {
                strM34183b = "<init>";
            } else {
                strM34183b = interfaceC1434z.getName().m34183b();
                Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            }
            sb2.append(strM34183b);
        }
        sb2.append("(");
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1434z.mo2279h0();
        if (interfaceC1390c0Mo2279h0 != null) {
            AbstractC0367S type = interfaceC1390c0Mo2279h0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            m25625a(sb2, type);
        }
        Iterator it = interfaceC1434z.mo2278h().iterator();
        while (it.hasNext()) {
            AbstractC0367S type2 = ((InterfaceC1424t0) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            m25625a(sb2, type2);
        }
        sb2.append(")");
        if (z10) {
            if (AbstractC6066j.m25736c(interfaceC1434z)) {
                sb2.append("V");
            } else {
                AbstractC0367S returnType = interfaceC1434z.getReturnType();
                Intrinsics.m34619d(returnType);
                m25625a(sb2, returnType);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m25627c(InterfaceC1434z interfaceC1434z, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return m25626b(interfaceC1434z, z10, z11);
    }

    /* JADX INFO: renamed from: d */
    public static final String m25628d(InterfaceC1385a interfaceC1385a) {
        Intrinsics.checkNotNullParameter(interfaceC1385a, "<this>");
        C6052F c6052f = C6052F.f22910a;
        if (AbstractC8498i.m36718E(interfaceC1385a)) {
            return null;
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1385a.mo230b();
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e == null || interfaceC1393e.getName().m34186h()) {
            return null;
        }
        InterfaceC1385a interfaceC1385aMo2263a = interfaceC1385a.mo2263a();
        InterfaceC1398g0 interfaceC1398g0 = interfaceC1385aMo2263a instanceof InterfaceC1398g0 ? (InterfaceC1398g0) interfaceC1385aMo2263a : null;
        if (interfaceC1398g0 == null) {
            return null;
        }
        return AbstractC6048B.m25624a(c6052f, interfaceC1393e, m25627c(interfaceC1398g0, false, false, 3, null));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m25629e(InterfaceC1385a f10) {
        InterfaceC1434z interfaceC1434zM9938l;
        Intrinsics.checkNotNullParameter(f10, "f");
        if (!(f10 instanceof InterfaceC1434z)) {
            return false;
        }
        InterfaceC1434z interfaceC1434z = (InterfaceC1434z) f10;
        if (Intrinsics.m34617b(interfaceC1434z.getName().m34183b(), "remove") && interfaceC1434z.mo2278h().size() == 1 && !AbstractC2538T.m9868n((InterfaceC1387b) f10)) {
            List listMo2278h = interfaceC1434z.mo2263a().mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            AbstractC0367S type = ((InterfaceC1424t0) CollectionsKt.m34248F0(listMo2278h)).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            AbstractC6075s abstractC6075sM25631g = m25631g(type);
            AbstractC6075s.d dVar = abstractC6075sM25631g instanceof AbstractC6075s.d ? (AbstractC6075s.d) abstractC6075sM25631g : null;
            if ((dVar != null ? dVar.m25788i() : null) != EnumC9062e.INT || (interfaceC1434zM9938l = C2549i.m9938l(interfaceC1434z)) == null) {
                return false;
            }
            List listMo2278h2 = interfaceC1434zM9938l.mo2263a().mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
            AbstractC0367S type2 = ((InterfaceC1424t0) CollectionsKt.m34248F0(listMo2278h2)).getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            AbstractC6075s abstractC6075sM25631g2 = m25631g(type2);
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1434zM9938l.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (Intrinsics.m34617b(AbstractC9005e.m38598p(interfaceC1409mMo230b), C0995o.a.f3197f0.m34155i()) && (abstractC6075sM25631g2 instanceof AbstractC6075s.c) && Intrinsics.m34617b(((AbstractC6075s.c) abstractC6075sM25631g2).m25787i(), "java/lang/Object")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final String m25630f(InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
        C7918b c7918bM4689n = C1249c.f4098a.m4689n(AbstractC9005e.m38597o(interfaceC1393e).m34155i());
        if (c7918bM4689n == null) {
            return AbstractC6066j.m25735b(interfaceC1393e, null, 2, null);
        }
        String strM38818h = C9061d.m38818h(c7918bM4689n);
        Intrinsics.checkNotNullExpressionValue(strM38818h, "internalNameByClassId(...)");
        return strM38818h;
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC6075s m25631g(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return (AbstractC6075s) AbstractC6066j.m25738e(abstractC0367S, C6077u.f23017a, C6055I.f22916o, C6054H.f22911a, null, null, 32, null);
    }
}
