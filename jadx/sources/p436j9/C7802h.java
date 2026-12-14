package p436j9;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6508c;
import p386f9.C6510e;
import p386f9.C6515j;
import p386f9.C6518m;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6527v;
import p410h9.AbstractC6767b;
import p410h9.AbstractC6771f;
import p410h9.AbstractC6772g;
import p410h9.C6773h;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p474m9.AbstractC8296i;
import p474m9.C8294g;

/* JADX INFO: renamed from: j9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7802h {

    /* JADX INFO: renamed from: a */
    public static final C7802h f30168a = new C7802h();

    /* JADX INFO: renamed from: b */
    private static final C8294g f30169b;

    static {
        C8294g c8294gM35659d = C8294g.m35659d();
        AbstractC6878a.m29978a(c8294gM35659d);
        Intrinsics.checkNotNullExpressionValue(c8294gM35659d, "apply(...)");
        f30169b = c8294gM35659d;
    }

    private C7802h() {
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ AbstractC7798d.a m33918d(C7802h c7802h, C6520o c6520o, InterfaceC6769d interfaceC6769d, C6773h c6773h, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return c7802h.m33929c(c6520o, interfaceC6769d, c6773h, z10);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m33919f(C6520o proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        AbstractC6767b.b bVarM33907a = C7797c.f30151a.m33907a();
        Object objM35711v = proto.m35711v(AbstractC6878a.f27194e);
        Intrinsics.checkNotNullExpressionValue(objM35711v, "getExtension(...)");
        Boolean boolMo29626d = bVarM33907a.mo29626d(((Number) objM35711v).intValue());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    private final String m33920g(C6523r c6523r, InterfaceC6769d interfaceC6769d) {
        if (c6523r.m28483m0()) {
            return C7796b.m33906b(interfaceC6769d.mo29643a(c6523r.m28469X()));
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static final Pair m33921h(byte[] bytes, String[] strings) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair(f30168a.m33924k(byteArrayInputStream, strings), C6508c.m27779B1(byteArrayInputStream, f30169b));
    }

    /* JADX INFO: renamed from: i */
    public static final Pair m33922i(String[] data, String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bArrM33903e = AbstractC7795a.m33903e(data);
        Intrinsics.checkNotNullExpressionValue(bArrM33903e, "decodeBytes(...)");
        return m33921h(bArrM33903e, strings);
    }

    /* JADX INFO: renamed from: j */
    public static final Pair m33923j(String[] data, String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(AbstractC7795a.m33903e(data));
        return new Pair(f30168a.m33924k(byteArrayInputStream, strings), C6515j.m28125J0(byteArrayInputStream, f30169b));
    }

    /* JADX INFO: renamed from: k */
    private final C7799e m33924k(InputStream inputStream, String[] strArr) {
        AbstractC6878a.e eVarM30069E = AbstractC6878a.e.m30069E(inputStream, f30169b);
        Intrinsics.checkNotNullExpressionValue(eVarM30069E, "parseDelimitedFrom(...)");
        return new C7799e(eVarM30069E, strArr);
    }

    /* JADX INFO: renamed from: l */
    public static final Pair m33925l(byte[] bytes, String[] strings) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        return new Pair(f30168a.m33924k(byteArrayInputStream, strings), C6518m.m28217e0(byteArrayInputStream, f30169b));
    }

    /* JADX INFO: renamed from: m */
    public static final Pair m33926m(String[] data, String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        byte[] bArrM33903e = AbstractC7795a.m33903e(data);
        Intrinsics.checkNotNullExpressionValue(bArrM33903e, "decodeBytes(...)");
        return m33925l(bArrM33903e, strings);
    }

    /* JADX INFO: renamed from: a */
    public final C8294g m33927a() {
        return f30169b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC7798d.b m33928b(C6510e proto, InterfaceC6769d nameResolver, C6773h typeTable) {
        String strS0;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        AbstractC8296i.f constructorSignature = AbstractC6878a.f27190a;
        Intrinsics.checkNotNullExpressionValue(constructorSignature, "constructorSignature");
        AbstractC6878a.c cVar = (AbstractC6878a.c) AbstractC6771f.m29646a(proto, constructorSignature);
        String string = (cVar == null || !cVar.m30012A()) ? "<init>" : nameResolver.getString(cVar.m30016y());
        if (cVar == null || !cVar.m30017z()) {
            List<C6527v> listM27965R = proto.m27965R();
            Intrinsics.checkNotNullExpressionValue(listM27965R, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM27965R, 10));
            for (C6527v c6527v : listM27965R) {
                C7802h c7802h = f30168a;
                Intrinsics.m34619d(c6527v);
                String strM33920g = c7802h.m33920g(AbstractC6772g.m29664q(c6527v, typeTable), nameResolver);
                if (strM33920g == null) {
                    return null;
                }
                arrayList.add(strM33920g);
            }
            strS0 = CollectionsKt.m34297s0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strS0 = nameResolver.getString(cVar.m30015x());
        }
        return new AbstractC7798d.b(string, strS0);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC7798d.a m33929c(C6520o proto, InterfaceC6769d nameResolver, C6773h typeTable, boolean z10) {
        String strM33920g;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        AbstractC8296i.f propertySignature = AbstractC6878a.f27193d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        AbstractC6878a.d dVar = (AbstractC6878a.d) AbstractC6771f.m29646a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        AbstractC6878a.b bVarM30041B = dVar.m30046G() ? dVar.m30041B() : null;
        if (bVarM30041B == null && z10) {
            return null;
        }
        int iM28325h0 = (bVarM30041B == null || !bVarM30041B.m29987A()) ? proto.m28325h0() : bVarM30041B.m29991y();
        if (bVarM30041B == null || !bVarM30041B.m29992z()) {
            strM33920g = m33920g(AbstractC6772g.m29661n(proto, typeTable), nameResolver);
            if (strM33920g == null) {
                return null;
            }
        } else {
            strM33920g = nameResolver.getString(bVarM30041B.m29990x());
        }
        return new AbstractC7798d.a(nameResolver.getString(iM28325h0), strM33920g);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC7798d.b m33930e(C6515j proto, InterfaceC6769d nameResolver, C6773h typeTable) {
        String string;
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        AbstractC8296i.f methodSignature = AbstractC6878a.f27191b;
        Intrinsics.checkNotNullExpressionValue(methodSignature, "methodSignature");
        AbstractC6878a.c cVar = (AbstractC6878a.c) AbstractC6771f.m29646a(proto, methodSignature);
        int iM28157i0 = (cVar == null || !cVar.m30012A()) ? proto.m28157i0() : cVar.m30016y();
        if (cVar == null || !cVar.m30017z()) {
            List listQ = CollectionsKt.m34531q(AbstractC6772g.m29658k(proto, typeTable));
            List<C6527v> listM28169u0 = proto.m28169u0();
            Intrinsics.checkNotNullExpressionValue(listM28169u0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM28169u0, 10));
            for (C6527v c6527v : listM28169u0) {
                Intrinsics.m34619d(c6527v);
                arrayList.add(AbstractC6772g.m29664q(c6527v, typeTable));
            }
            List listC0 = CollectionsKt.m34245C0(listQ, arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listC0, 10));
            Iterator it = listC0.iterator();
            while (it.hasNext()) {
                String strM33920g = f30168a.m33920g((C6523r) it.next(), nameResolver);
                if (strM33920g == null) {
                    return null;
                }
                arrayList2.add(strM33920g);
            }
            String strM33920g2 = m33920g(AbstractC6772g.m29660m(proto, typeTable), nameResolver);
            if (strM33920g2 == null) {
                return null;
            }
            string = CollectionsKt.m34297s0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strM33920g2;
        } else {
            string = nameResolver.getString(cVar.m30015x());
        }
        return new AbstractC7798d.b(nameResolver.getString(iM28157i0), string);
    }
}
