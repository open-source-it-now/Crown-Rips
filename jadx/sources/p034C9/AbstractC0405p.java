package p034C9;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p046D9.AbstractC0473g;
import p046D9.AbstractC0474h;
import p058E9.C0564l;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1406k0;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: C9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0405p extends AbstractC0417v {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0200i f1420b;

    /* JADX INFO: renamed from: c */
    private final boolean f1421c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C9.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class a implements InterfaceC0418v0 {

        /* JADX INFO: renamed from: a */
        private final AbstractC0473g f1422a;

        /* JADX INFO: renamed from: b */
        private final Lazy f1423b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC0405p f1424c;

        public a(AbstractC0405p abstractC0405p, AbstractC0473g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f1424c = abstractC0405p;
            this.f1422a = kotlinTypeRefiner;
            this.f1423b = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0403o(this, abstractC0405p));
        }

        /* JADX INFO: renamed from: d */
        private final List m1537d() {
            return (List) this.f1423b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final List m1538f(a aVar, AbstractC0405p abstractC0405p) {
            return AbstractC0474h.m1877b(aVar.f1422a, abstractC0405p.mo1399p());
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: a */
        public InterfaceC0418v0 mo1392a(AbstractC0473g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f1424c.mo1392a(kotlinTypeRefiner);
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List mo1399p() {
            return m1537d();
        }

        public boolean equals(Object obj) {
            return this.f1424c.equals(obj);
        }

        @Override // p034C9.InterfaceC0418v0
        public List getParameters() {
            List parameters = this.f1424c.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            return parameters;
        }

        public int hashCode() {
            return this.f1424c.hashCode();
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: o */
        public AbstractC0989i mo1398o() {
            AbstractC0989i abstractC0989iMo1398o = this.f1424c.mo1398o();
            Intrinsics.checkNotNullExpressionValue(abstractC0989iMo1398o, "getBuiltIns(...)");
            return abstractC0989iMo1398o;
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: q */
        public InterfaceC1399h mo267q() {
            return this.f1424c.mo267q();
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: r */
        public boolean mo268r() {
            return this.f1424c.mo268r();
        }

        public String toString() {
            return this.f1424c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C9.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private final Collection f1425a;

        /* JADX INFO: renamed from: b */
        private List f1426b;

        public b(Collection allSupertypes) {
            Intrinsics.checkNotNullParameter(allSupertypes, "allSupertypes");
            this.f1425a = allSupertypes;
            this.f1426b = CollectionsKt.m34519e(C0564l.f1952a.m2314l());
        }

        /* JADX INFO: renamed from: a */
        public final Collection m1540a() {
            return this.f1425a;
        }

        /* JADX INFO: renamed from: b */
        public final List m1541b() {
            return this.f1426b;
        }

        /* JADX INFO: renamed from: c */
        public final void m1542c(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f1426b = list;
        }
    }

    public AbstractC0405p(InterfaceC0205n storageManager) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.f1420b = storageManager.mo770g(new C0389h(this), C0391i.f1397a, new C0393j(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final b m1516A(AbstractC0405p abstractC0405p) {
        return new b(abstractC0405p.mo266n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final b m1517B(boolean z10) {
        return new b(CollectionsKt.m34519e(C0564l.f1952a.m2314l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m1518C(AbstractC0405p abstractC0405p, b supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        Collection collectionMo5223a = abstractC0405p.mo269v().mo5223a(abstractC0405p, supertypes.m1540a(), new C0395k(abstractC0405p), new C0397l(abstractC0405p));
        if (collectionMo5223a.isEmpty()) {
            AbstractC0367S abstractC0367SMo1433s = abstractC0405p.mo1433s();
            collectionMo5223a = abstractC0367SMo1433s != null ? CollectionsKt.m34519e(abstractC0367SMo1433s) : null;
            if (collectionMo5223a == null) {
                collectionMo5223a = CollectionsKt.m34527m();
            }
        }
        if (abstractC0405p.m1531u()) {
            abstractC0405p.mo269v().mo5223a(abstractC0405p, collectionMo5223a, new C0399m(abstractC0405p), new C0401n(abstractC0405p));
        }
        List listT0 = collectionMo5223a instanceof List ? (List) collectionMo5223a : null;
        if (listT0 == null) {
            listT0 = CollectionsKt.m34262T0(collectionMo5223a);
        }
        supertypes.m1542c(abstractC0405p.mo1533x(listT0));
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Iterable m1519D(AbstractC0405p abstractC0405p, InterfaceC0418v0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractC0405p.m1530m(it, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m1520E(AbstractC0405p abstractC0405p, AbstractC0367S it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC0405p.mo1535z(it);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Iterable m1521F(AbstractC0405p abstractC0405p, InterfaceC0418v0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractC0405p.m1530m(it, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m1522G(AbstractC0405p abstractC0405p, AbstractC0367S it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC0405p.m1534y(it);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: m */
    private final Collection m1530m(InterfaceC0418v0 interfaceC0418v0, boolean z10) {
        List listC0;
        AbstractC0405p abstractC0405p = interfaceC0418v0 instanceof AbstractC0405p ? (AbstractC0405p) interfaceC0418v0 : null;
        if (abstractC0405p != null && (listC0 = CollectionsKt.m34245C0(((b) abstractC0405p.f1420b.invoke()).m1540a(), abstractC0405p.mo1434t(z10))) != null) {
            return listC0;
        }
        Collection collectionMo1399p = interfaceC0418v0.mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        return collectionMo1399p;
    }

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: a */
    public InterfaceC0418v0 mo1392a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: n */
    protected abstract Collection mo266n();

    /* JADX INFO: renamed from: s */
    protected abstract AbstractC0367S mo1433s();

    /* JADX INFO: renamed from: t */
    protected Collection mo1434t(boolean z10) {
        return CollectionsKt.m34527m();
    }

    /* JADX INFO: renamed from: u */
    protected boolean m1531u() {
        return this.f1421c;
    }

    /* JADX INFO: renamed from: v */
    protected abstract InterfaceC1406k0 mo269v();

    @Override // p034C9.InterfaceC0418v0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public List mo1399p() {
        return ((b) this.f1420b.invoke()).m1541b();
    }

    /* JADX INFO: renamed from: x */
    protected List mo1533x(List supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        return supertypes;
    }

    /* JADX INFO: renamed from: y */
    protected void m1534y(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX INFO: renamed from: z */
    protected void mo1535z(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
