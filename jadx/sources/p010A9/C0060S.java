package p010A9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1406k0;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1862b;
import p386f9.C6523r;
import p386f9.C6525t;
import p410h9.AbstractC6772g;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p624y9.AbstractC9426L;
import p624y9.C9429O;
import p624y9.C9437X;
import p624y9.C9455p;

/* JADX INFO: renamed from: A9.S */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0060S extends AbstractC1862b {

    /* JADX INFO: renamed from: q */
    private final C9455p f297q;

    /* JADX INFO: renamed from: r */
    private final C6525t f298r;

    /* JADX INFO: renamed from: s */
    private final C0062a f299s;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0060S(C9455p c10, C6525t proto, int i10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(proto, "proto");
        InterfaceC0205n interfaceC0205nM40222h = c10.m40222h();
        InterfaceC1409m interfaceC1409mM40219e = c10.m40219e();
        InterfaceC1548h interfaceC1548hM5836b = InterfaceC1548h.f5150g.m5836b();
        C7922f c7922fM40106b = AbstractC9426L.m40106b(c10.m40221g(), proto.m28628O());
        C9429O c9429o = C9429O.f35324a;
        C6525t.c cVarM28634U = proto.m28634U();
        Intrinsics.checkNotNullExpressionValue(cVarM28634U, "getVariance(...)");
        super(interfaceC0205nM40222h, interfaceC1409mM40219e, interfaceC1548hM5836b, c7922fM40106b, c9429o.m40120d(cVarM28634U), proto.m28629P(), i10, InterfaceC1400h0.f4611a, InterfaceC1406k0.a.f4614a);
        this.f297q = c10;
        this.f298r = proto;
        this.f299s = new C0062a(c10.m40222h(), new C0059Q(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static final List m182L0(C0060S c0060s) {
        return CollectionsKt.m34262T0(c0060s.f297q.m40217c().m40189d().mo25693i(c0060s.f298r, c0060s.f297q.m40221g()));
    }

    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: J0 */
    protected List mo184J0() {
        List listM29666s = AbstractC6772g.m29666s(this.f298r, this.f297q.m40224j());
        if (listM29666s.isEmpty()) {
            return CollectionsKt.m34519e(AbstractC9005e.m38595m(this).m3796z());
        }
        C9437X c9437xM40223i = this.f297q.m40223i();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM29666s, 10));
        Iterator it = listM29666s.iterator();
        while (it.hasNext()) {
            arrayList.add(c9437xM40223i.m40149u((C6523r) it.next()));
        }
        return arrayList;
    }

    @Override // p153M8.AbstractC1542b, p153M8.InterfaceC1541a
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public C0062a getAnnotations() {
        return this.f299s;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.AbstractC1868h
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public Void mo183I0(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
