package p410h9;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6508c;
import p386f9.C6515j;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6524s;
import p386f9.C6525t;
import p386f9.C6527v;

/* JADX INFO: renamed from: h9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6772g {
    /* JADX INFO: renamed from: a */
    public static final C6523r m29648a(C6523r c6523r, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6523r, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6523r.m28481k0()) {
            return c6523r.m28464S();
        }
        if (c6523r.m28482l0()) {
            return typeTable.m29668a(c6523r.m28465T());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List m29649b(C6508c c6508c, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6508c, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List listM27830C0 = c6508c.m27830C0();
        if (listM27830C0.isEmpty()) {
            listM27830C0 = null;
        }
        if (listM27830C0 == null) {
            List<Integer> listM27829B0 = c6508c.m27829B0();
            Intrinsics.checkNotNullExpressionValue(listM27829B0, "getContextReceiverTypeIdList(...)");
            listM27830C0 = new ArrayList(CollectionsKt.m34538x(listM27829B0, 10));
            for (Integer num : listM27829B0) {
                Intrinsics.m34619d(num);
                listM27830C0.add(typeTable.m29668a(num.intValue()));
            }
        }
        return listM27830C0;
    }

    /* JADX INFO: renamed from: c */
    public static final List m29650c(C6515j c6515j, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6515j, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List listM28153d0 = c6515j.m28153d0();
        if (listM28153d0.isEmpty()) {
            listM28153d0 = null;
        }
        if (listM28153d0 == null) {
            List<Integer> listM28152c0 = c6515j.m28152c0();
            Intrinsics.checkNotNullExpressionValue(listM28152c0, "getContextReceiverTypeIdList(...)");
            listM28153d0 = new ArrayList(CollectionsKt.m34538x(listM28152c0, 10));
            for (Integer num : listM28152c0) {
                Intrinsics.m34619d(num);
                listM28153d0.add(typeTable.m29668a(num.intValue()));
            }
        }
        return listM28153d0;
    }

    /* JADX INFO: renamed from: d */
    public static final List m29651d(C6520o c6520o, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6520o, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List listM28321c0 = c6520o.m28321c0();
        if (listM28321c0.isEmpty()) {
            listM28321c0 = null;
        }
        if (listM28321c0 == null) {
            List<Integer> listM28320b0 = c6520o.m28320b0();
            Intrinsics.checkNotNullExpressionValue(listM28320b0, "getContextReceiverTypeIdList(...)");
            listM28321c0 = new ArrayList(CollectionsKt.m34538x(listM28320b0, 10));
            for (Integer num : listM28320b0) {
                Intrinsics.m34619d(num);
                listM28321c0.add(typeTable.m29668a(num.intValue()));
            }
        }
        return listM28321c0;
    }

    /* JADX INFO: renamed from: e */
    public static final C6523r m29652e(C6524s c6524s, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6524s, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6524s.m28585i0()) {
            C6523r c6523rM28575Y = c6524s.m28575Y();
            Intrinsics.checkNotNullExpressionValue(c6523rM28575Y, "getExpandedType(...)");
            return c6523rM28575Y;
        }
        if (c6524s.m28586j0()) {
            return typeTable.m29668a(c6524s.m28576Z());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    /* JADX INFO: renamed from: f */
    public static final C6523r m29653f(C6523r c6523r, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6523r, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6523r.m28486p0()) {
            return c6523r.m28473c0();
        }
        if (c6523r.m28487q0()) {
            return typeTable.m29668a(c6523r.m28474d0());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m29654g(C6515j c6515j) {
        Intrinsics.checkNotNullParameter(c6515j, "<this>");
        return c6515j.m28141A0() || c6515j.m28142B0();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m29655h(C6520o c6520o) {
        Intrinsics.checkNotNullParameter(c6520o, "<this>");
        return c6520o.m28341x0() || c6520o.m28342y0();
    }

    /* JADX INFO: renamed from: i */
    public static final C6523r m29656i(C6508c c6508c, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6508c, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6508c.m27875t1()) {
            return c6508c.m27842O0();
        }
        if (c6508c.m27877u1()) {
            return typeTable.m29668a(c6508c.m27843P0());
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final C6523r m29657j(C6523r c6523r, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6523r, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6523r.m28489s0()) {
            return c6523r.m28476f0();
        }
        if (c6523r.m28490t0()) {
            return typeTable.m29668a(c6523r.m28477g0());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final C6523r m29658k(C6515j c6515j, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6515j, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6515j.m28141A0()) {
            return c6515j.m28159k0();
        }
        if (c6515j.m28142B0()) {
            return typeTable.m29668a(c6515j.m28160l0());
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final C6523r m29659l(C6520o c6520o, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6520o, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6520o.m28341x0()) {
            return c6520o.m28327j0();
        }
        if (c6520o.m28342y0()) {
            return typeTable.m29668a(c6520o.m28328k0());
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final C6523r m29660m(C6515j c6515j, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6515j, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6515j.m28143C0()) {
            C6523r c6523rM28161m0 = c6515j.m28161m0();
            Intrinsics.checkNotNullExpressionValue(c6523rM28161m0, "getReturnType(...)");
            return c6523rM28161m0;
        }
        if (c6515j.m28144D0()) {
            return typeTable.m29668a(c6515j.m28162n0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    /* JADX INFO: renamed from: n */
    public static final C6523r m29661n(C6520o c6520o, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6520o, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6520o.m28343z0()) {
            C6523r c6523rM28329l0 = c6520o.m28329l0();
            Intrinsics.checkNotNullExpressionValue(c6523rM28329l0, "getReturnType(...)");
            return c6523rM28329l0;
        }
        if (c6520o.m28311A0()) {
            return typeTable.m29668a(c6520o.m28330m0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    /* JADX INFO: renamed from: o */
    public static final List m29662o(C6508c c6508c, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6508c, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List listM27860f1 = c6508c.m27860f1();
        if (listM27860f1.isEmpty()) {
            listM27860f1 = null;
        }
        if (listM27860f1 == null) {
            List<Integer> listM27859e1 = c6508c.m27859e1();
            Intrinsics.checkNotNullExpressionValue(listM27859e1, "getSupertypeIdList(...)");
            listM27860f1 = new ArrayList(CollectionsKt.m34538x(listM27859e1, 10));
            for (Integer num : listM27859e1) {
                Intrinsics.m34619d(num);
                listM27860f1.add(typeTable.m29668a(num.intValue()));
            }
        }
        return listM27860f1;
    }

    /* JADX INFO: renamed from: p */
    public static final C6523r m29663p(C6523r.b bVar, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (bVar.m28506C()) {
            return bVar.m28511z();
        }
        if (bVar.m28507D()) {
            return typeTable.m29668a(bVar.m28504A());
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final C6523r m29664q(C6527v c6527v, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6527v, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6527v.m28706T()) {
            C6523r c6523rM28700N = c6527v.m28700N();
            Intrinsics.checkNotNullExpressionValue(c6523rM28700N, "getType(...)");
            return c6523rM28700N;
        }
        if (c6527v.m28707U()) {
            return typeTable.m29668a(c6527v.m28701O());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    /* JADX INFO: renamed from: r */
    public static final C6523r m29665r(C6524s c6524s, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6524s, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6524s.m28589m0()) {
            C6523r c6523rM28582f0 = c6524s.m28582f0();
            Intrinsics.checkNotNullExpressionValue(c6523rM28582f0, "getUnderlyingType(...)");
            return c6523rM28582f0;
        }
        if (c6524s.m28590n0()) {
            return typeTable.m29668a(c6524s.m28583g0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    /* JADX INFO: renamed from: s */
    public static final List m29666s(C6525t c6525t, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6525t, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List listM28633T = c6525t.m28633T();
        if (listM28633T.isEmpty()) {
            listM28633T = null;
        }
        if (listM28633T == null) {
            List<Integer> listM28632S = c6525t.m28632S();
            Intrinsics.checkNotNullExpressionValue(listM28632S, "getUpperBoundIdList(...)");
            listM28633T = new ArrayList(CollectionsKt.m34538x(listM28632S, 10));
            for (Integer num : listM28632S) {
                Intrinsics.m34619d(num);
                listM28633T.add(typeTable.m29668a(num.intValue()));
            }
        }
        return listM28633T;
    }

    /* JADX INFO: renamed from: t */
    public static final C6523r m29667t(C6527v c6527v, C6773h typeTable) {
        Intrinsics.checkNotNullParameter(c6527v, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (c6527v.m28708V()) {
            return c6527v.m28702P();
        }
        if (c6527v.m28709W()) {
            return typeTable.m29668a(c6527v.m28703Q());
        }
        return null;
    }
}
