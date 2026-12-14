package p105I8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0412s0;
import p034C9.C0370V;
import p034C9.InterfaceC0338B0;
import p094H9.AbstractC0889d;
import p117J8.AbstractC1103f;
import p117J8.C1104g;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p153M8.C1552l;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p154M9.AbstractC1559a;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p525q9.AbstractC8814g;
import p525q9.C8821n;
import p525q9.C8831x;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: I8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0988h {
    /* JADX INFO: renamed from: a */
    public static final int m3692a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1543c interfaceC1543cMo189c = abstractC0367S.getAnnotations().mo189c(C0995o.a.f3144D);
        if (interfaceC1543cMo189c == null) {
            return 0;
        }
        AbstractC8814g abstractC8814g = (AbstractC8814g) AbstractC7944L.m34334j(interfaceC1543cMo189c.mo5824a(), C0995o.f3128q);
        Intrinsics.m34620e(abstractC8814g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((C8821n) abstractC8814g).mo37702b()).intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0382d0 m3693b(AbstractC0989i builtIns, InterfaceC1548h annotations, AbstractC0367S abstractC0367S, List contextReceiverTypes, List parameterTypes, List list, AbstractC0367S returnType, boolean z10) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        List listM3698g = m3698g(abstractC0367S, contextReceiverTypes, parameterTypes, list, returnType, builtIns);
        InterfaceC1393e interfaceC1393eM3697f = m3697f(builtIns, parameterTypes.size() + contextReceiverTypes.size() + (abstractC0367S == null ? 0 : 1), z10);
        if (abstractC0367S != null) {
            annotations = m3712u(annotations, builtIns);
        }
        if (!contextReceiverTypes.isEmpty()) {
            annotations = m3711t(annotations, builtIns, contextReceiverTypes.size());
        }
        return C0370V.m1409h(AbstractC0412s0.m1565b(annotations), interfaceC1393eM3697f, listM3698g);
    }

    /* JADX INFO: renamed from: d */
    public static final C7922f m3695d(AbstractC0367S abstractC0367S) {
        String str;
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1543c interfaceC1543cMo189c = abstractC0367S.getAnnotations().mo189c(C0995o.a.f3146E);
        if (interfaceC1543cMo189c == null) {
            return null;
        }
        Object objG0 = CollectionsKt.m34249G0(interfaceC1543cMo189c.mo5824a().values());
        C8831x c8831x = objG0 instanceof C8831x ? (C8831x) objG0 : null;
        if (c8831x != null && (str = (String) c8831x.mo37702b()) != null) {
            if (!C7922f.m34181j(str)) {
                str = null;
            }
            if (str != null) {
                return C7922f.m34180f(str);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final List m3696e(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        m3707p(abstractC0367S);
        int iM3692a = m3692a(abstractC0367S);
        if (iM3692a == 0) {
            return CollectionsKt.m34527m();
        }
        List listSubList = abstractC0367S.mo1240J0().subList(0, iM3692a);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0338B0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1393e m3697f(AbstractC0989i builtIns, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        InterfaceC1393e interfaceC1393eM3775Y = z10 ? builtIns.m3775Y(i10) : builtIns.m3757D(i10);
        Intrinsics.m34619d(interfaceC1393eM3775Y);
        return interfaceC1393eM3775Y;
    }

    /* JADX INFO: renamed from: g */
    public static final List m3698g(AbstractC0367S abstractC0367S, List contextReceiverTypes, List parameterTypes, List list, AbstractC0367S returnType, AbstractC0989i builtIns) {
        C7922f c7922f;
        AbstractC0989i abstractC0989i;
        Intrinsics.checkNotNullParameter(contextReceiverTypes, "contextReceiverTypes");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        int i10 = 0;
        ArrayList arrayList = new ArrayList(parameterTypes.size() + contextReceiverTypes.size() + (abstractC0367S != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(contextReceiverTypes, 10));
        Iterator it = contextReceiverTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(AbstractC0889d.m3407d((AbstractC0367S) it.next()));
        }
        arrayList.addAll(arrayList2);
        AbstractC1559a.m5851a(arrayList, abstractC0367S != null ? AbstractC0889d.m3407d(abstractC0367S) : null);
        for (Object obj : parameterTypes) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            AbstractC0367S abstractC0367SM3400C = (AbstractC0367S) obj;
            if (list == null || (c7922f = (C7922f) list.get(i10)) == null || c7922f.m34186h()) {
                c7922f = null;
            }
            if (c7922f != null) {
                C7919c c7919c = C0995o.a.f3146E;
                C7922f c7922f2 = C0995o.f3124m;
                String strM34183b = c7922f.m34183b();
                Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
                Map mapF = AbstractC7944L.m34330f(AbstractC8213r.m35247a(c7922f2, new C8831x(strM34183b)));
                abstractC0989i = builtIns;
                abstractC0367SM3400C = AbstractC0889d.m3400C(abstractC0367SM3400C, InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34244B0(abstractC0367SM3400C.getAnnotations(), new C1552l(abstractC0989i, c7919c, mapF, false, 8, null))));
            } else {
                abstractC0989i = builtIns;
            }
            arrayList.add(AbstractC0889d.m3407d(abstractC0367SM3400C));
            i10 = i11;
            builtIns = abstractC0989i;
        }
        arrayList.add(AbstractC0889d.m3407d(returnType));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC1103f m3699h(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q != null) {
            return m3700i(interfaceC1399hMo267q);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC1103f m3700i(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        if ((interfaceC1409m instanceof InterfaceC1393e) && AbstractC0989i.m3716C0(interfaceC1409m)) {
            return m3701j(AbstractC9005e.m38598p(interfaceC1409m));
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static final AbstractC1103f m3701j(C7920d c7920d) {
        if (!c7920d.m34163f() || c7920d.m34162e()) {
            return null;
        }
        C1104g c1104gM4206a = C1104g.f3551c.m4206a();
        C7919c c7919cM34150d = c7920d.m34169m().m34150d();
        String strM34183b = c7920d.m34166j().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return c1104gM4206a.m4204b(c7919cM34150d, strM34183b);
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC0367S m3702k(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        m3707p(abstractC0367S);
        if (!m3710s(abstractC0367S)) {
            return null;
        }
        return ((InterfaceC0338B0) abstractC0367S.mo1240J0().get(m3692a(abstractC0367S))).getType();
    }

    /* JADX INFO: renamed from: l */
    public static final AbstractC0367S m3703l(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        m3707p(abstractC0367S);
        AbstractC0367S type = ((InterfaceC0338B0) CollectionsKt.m34299u0(abstractC0367S.mo1240J0())).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX INFO: renamed from: m */
    public static final List m3704m(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        m3707p(abstractC0367S);
        List listMo1240J0 = abstractC0367S.mo1240J0();
        return listMo1240J0.subList(m3692a(abstractC0367S) + (m3705n(abstractC0367S) ? 1 : 0), listMo1240J0.size() - 1);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m3705n(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return m3707p(abstractC0367S) && m3710s(abstractC0367S);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m3706o(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        AbstractC1103f abstractC1103fM3700i = m3700i(interfaceC1409m);
        return Intrinsics.m34617b(abstractC1103fM3700i, AbstractC1103f.a.f3547f) || Intrinsics.m34617b(abstractC1103fM3700i, AbstractC1103f.d.f3550f);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m3707p(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        return interfaceC1399hMo267q != null && m3706o(interfaceC1399hMo267q);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m3708q(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return Intrinsics.m34617b(m3699h(abstractC0367S), AbstractC1103f.a.f3547f);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m3709r(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return Intrinsics.m34617b(m3699h(abstractC0367S), AbstractC1103f.d.f3550f);
    }

    /* JADX INFO: renamed from: s */
    private static final boolean m3710s(AbstractC0367S abstractC0367S) {
        return abstractC0367S.getAnnotations().mo189c(C0995o.a.f3142C) != null;
    }

    /* JADX INFO: renamed from: t */
    public static final InterfaceC1548h m3711t(InterfaceC1548h interfaceC1548h, AbstractC0989i builtIns, int i10) {
        Intrinsics.checkNotNullParameter(interfaceC1548h, "<this>");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        C7919c c7919c = C0995o.a.f3144D;
        return interfaceC1548h.mo188C0(c7919c) ? interfaceC1548h : InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34244B0(interfaceC1548h, new C1552l(builtIns, c7919c, AbstractC7944L.m34330f(AbstractC8213r.m35247a(C0995o.f3128q, new C8821n(i10))), false, 8, null)));
    }

    /* JADX INFO: renamed from: u */
    public static final InterfaceC1548h m3712u(InterfaceC1548h interfaceC1548h, AbstractC0989i builtIns) {
        Intrinsics.checkNotNullParameter(interfaceC1548h, "<this>");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        C7919c c7919c = C0995o.a.f3142C;
        return interfaceC1548h.mo188C0(c7919c) ? interfaceC1548h : InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34244B0(interfaceC1548h, new C1552l(builtIns, c7919c, AbstractC7944L.m34333i(), false, 8, null)));
    }
}
