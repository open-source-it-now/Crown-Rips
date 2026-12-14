package p177O8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p105I8.AbstractC0989i;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1413o;
import p141L8.InterfaceC1415p;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1867g extends AbstractC1874n implements InterfaceC1408l0 {

    /* JADX INFO: renamed from: p */
    static final /* synthetic */ InterfaceC8071k[] f6643p = {C8010F.m34605h(new C8042x(AbstractC1867g.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: e */
    private final InterfaceC0205n f6644e;

    /* JADX INFO: renamed from: f */
    private final AbstractC1425u f6645f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC0200i f6646i;

    /* JADX INFO: renamed from: n */
    private List f6647n;

    /* JADX INFO: renamed from: o */
    private final a f6648o;

    /* JADX INFO: renamed from: O8.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC0418v0 {
        a() {
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: a */
        public InterfaceC0418v0 mo1392a(AbstractC0473g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this;
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC1408l0 mo267q() {
            return AbstractC1867g.this;
        }

        @Override // p034C9.InterfaceC0418v0
        public List getParameters() {
            return AbstractC1867g.this.mo171P0();
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: o */
        public AbstractC0989i mo1398o() {
            return AbstractC9005e.m38595m(mo267q());
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: p */
        public Collection mo1399p() {
            Collection collectionMo1399p = mo267q().mo178d0().mo1242L0().mo1399p();
            Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
            return collectionMo1399p;
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: r */
        public boolean mo268r() {
            return true;
        }

        public String toString() {
            return "[typealias " + mo267q().getName().m34183b() + ']';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1867g(InterfaceC0205n storageManager, InterfaceC1409m containingDeclaration, InterfaceC1548h annotations, C7922f name, InterfaceC1400h0 sourceElement, AbstractC1425u visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        Intrinsics.checkNotNullParameter(visibilityImpl, "visibilityImpl");
        this.f6644e = storageManager;
        this.f6645f = visibilityImpl;
        this.f6646i = storageManager.mo767d(new C1864d(this));
        this.f6648o = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static final AbstractC0382d0 m7229L0(AbstractC1867g abstractC1867g, AbstractC0473g abstractC0473g) {
        InterfaceC1399h interfaceC1399hMo1872f = abstractC0473g.mo1872f(abstractC1867g);
        if (interfaceC1399hMo1872f != null) {
            return interfaceC1399hMo1872f.mo180s();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final Collection m7230M0(AbstractC1867g abstractC1867g) {
        return abstractC1867g.m7234O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX INFO: renamed from: R0 */
    public static final Boolean m7231R0(AbstractC1867g abstractC1867g, AbstractC0360M0 abstractC0360M0) {
        boolean z10;
        Intrinsics.m34619d(abstractC0360M0);
        if (AbstractC0371W.m1420a(abstractC0360M0)) {
            z10 = false;
        } else {
            InterfaceC1399h interfaceC1399hMo267q = abstractC0360M0.mo1242L0().mo267q();
            if (!(interfaceC1399hMo267q instanceof InterfaceC1410m0) || Intrinsics.m34617b(((InterfaceC1410m0) interfaceC1399hMo267q).mo230b(), abstractC1867g)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return false;
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        return false;
    }

    /* JADX INFO: renamed from: K0 */
    protected final AbstractC0382d0 m7232K0() {
        InterfaceC9262k interfaceC9262kMo5206B0;
        InterfaceC1393e interfaceC1393eMo179q = mo179q();
        if (interfaceC1393eMo179q == null || (interfaceC9262kMo5206B0 = interfaceC1393eMo179q.mo5206B0()) == null) {
            interfaceC9262kMo5206B0 = InterfaceC9262k.b.f34826b;
        }
        AbstractC0382d0 abstractC0382d0M1361v = AbstractC0354J0.m1361v(this, interfaceC9262kMo5206B0, new C1866f(this));
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M1361v, "makeUnsubstitutedType(...)");
        return abstractC0382d0M1361v;
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: L */
    public boolean mo226L() {
        return AbstractC0354J0.m1342c(mo178d0(), new C1865e(this));
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1408l0 mo2263a() {
        InterfaceC1415p interfaceC1415pMo2263a = super.mo2263a();
        Intrinsics.m34620e(interfaceC1415pMo2263a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (InterfaceC1408l0) interfaceC1415pMo2263a;
    }

    /* JADX INFO: renamed from: O0 */
    public final Collection m7234O0() {
        InterfaceC1393e interfaceC1393eMo179q = mo179q();
        if (interfaceC1393eMo179q == null) {
            return CollectionsKt.m34527m();
        }
        Collection<InterfaceC1391d> collectionMo234f = interfaceC1393eMo179q.mo234f();
        Intrinsics.checkNotNullExpressionValue(collectionMo234f, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1391d interfaceC1391d : collectionMo234f) {
            C1855T.a aVar = C1855T.f6610O;
            InterfaceC0205n interfaceC0205n = this.f6644e;
            Intrinsics.m34619d(interfaceC1391d);
            InterfaceC1853Q interfaceC1853QM7194b = aVar.m7194b(interfaceC0205n, this, interfaceC1391d);
            if (interfaceC1853QM7194b != null) {
                arrayList.add(interfaceC1853QM7194b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P0 */
    protected abstract List mo171P0();

    /* JADX INFO: renamed from: Q0 */
    public final void m7235Q0(List declaredTypeParameters) {
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        this.f6647n = declaredTypeParameters;
    }

    /* JADX INFO: renamed from: e0 */
    protected final InterfaceC0205n m7236e0() {
        return this.f6644e;
    }

    @Override // p141L8.InterfaceC1363D, p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        return this.f6645f;
    }

    @Override // p141L8.InterfaceC1363D
    public boolean isExternal() {
        return false;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        return this.f6648o;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo5226a(this, obj);
    }

    @Override // p177O8.AbstractC1873m
    public String toString() {
        return "typealias " + getName().m34183b();
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: u */
    public List mo243u() {
        List list = this.f6647n;
        if (list != null) {
            return list;
        }
        Intrinsics.m34635t("declaredTypeParametersImpl");
        return null;
    }
}
