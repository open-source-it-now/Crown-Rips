package p177O8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0205n;
import p105I8.AbstractC0989i;
import p141L8.AbstractC1362C;
import p141L8.C1366G;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1374O;
import p141L8.InterfaceC1380V;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p463l9.AbstractC8222a;

/* JADX INFO: renamed from: O8.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1842F extends AbstractC1873m implements InterfaceC1367H {

    /* JADX INFO: renamed from: c */
    private final InterfaceC0205n f6535c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0989i f6536d;

    /* JADX INFO: renamed from: e */
    private final C7922f f6537e;

    /* JADX INFO: renamed from: f */
    private final Map f6538f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1845I f6539i;

    /* JADX INFO: renamed from: n */
    private InterfaceC1838B f6540n;

    /* JADX INFO: renamed from: o */
    private InterfaceC1374O f6541o;

    /* JADX INFO: renamed from: p */
    private boolean f6542p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0198g f6543q;

    /* JADX INFO: renamed from: r */
    private final Lazy f6544r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1842F(C7922f moduleName, InterfaceC0205n storageManager, AbstractC0989i builtIns, AbstractC8222a abstractC8222a) {
        this(moduleName, storageManager, builtIns, abstractC8222a, null, null, 48, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
    }

    /* JADX INFO: renamed from: J0 */
    private final String m7097J0() {
        String string = getName().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: L0 */
    private final C1872l m7098L0() {
        return (C1872l) this.f6544r.getValue();
    }

    /* JADX INFO: renamed from: N0 */
    private final boolean m7099N0() {
        return this.f6541o != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final C1872l m7100P0(C1842F c1842f) {
        InterfaceC1838B interfaceC1838B = c1842f.f6540n;
        if (interfaceC1838B == null) {
            throw new AssertionError("Dependencies of module " + c1842f.m7097J0() + " were not set before querying module content");
        }
        List listMo7093a = interfaceC1838B.mo7093a();
        c1842f.m7103I0();
        listMo7093a.contains(c1842f);
        Iterator it = listMo7093a.iterator();
        while (it.hasNext()) {
            ((C1842F) it.next()).m7099N0();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo7093a, 10));
        Iterator it2 = listMo7093a.iterator();
        while (it2.hasNext()) {
            InterfaceC1374O interfaceC1374O = ((C1842F) it2.next()).f6541o;
            Intrinsics.m34619d(interfaceC1374O);
            arrayList.add(interfaceC1374O);
        }
        return new C1872l(arrayList, "CompositeProvider@ModuleDescriptor for " + c1842f.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static final InterfaceC1380V m7101Q0(C1842F c1842f, C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return c1842f.f6539i.mo7117a(c1842f, fqName, c1842f.f6535c);
    }

    /* JADX INFO: renamed from: I0 */
    public void m7103I0() {
        if (m7106O0()) {
            return;
        }
        AbstractC1362C.m5163a(this);
    }

    /* JADX INFO: renamed from: K0 */
    public final InterfaceC1374O m7104K0() {
        m7103I0();
        return m7098L0();
    }

    /* JADX INFO: renamed from: M0 */
    public final void m7105M0(InterfaceC1374O providerForModuleContent) {
        Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
        m7099N0();
        this.f6541o = providerForModuleContent;
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m7106O0() {
        return this.f6542p;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m7107R0(InterfaceC1838B dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.f6540n = dependencies;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m7108S0(List descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        m7109T0(descriptors, AbstractC7953V.m34364e());
    }

    /* JADX INFO: renamed from: T0 */
    public final void m7109T0(List descriptors, Set friends) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        Intrinsics.checkNotNullParameter(friends, "friends");
        m7107R0(new C1839C(descriptors, friends, CollectionsKt.m34527m(), AbstractC7953V.m34364e()));
    }

    /* JADX INFO: renamed from: U0 */
    public final void m7110U0(C1842F... descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        m7108S0(AbstractC7967j.m34449I0(descriptors));
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: Z */
    public InterfaceC1380V mo2262Z(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        m7103I0();
        return (InterfaceC1380V) this.f6543q.invoke(fqName);
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        return InterfaceC1367H.a.m5168b(this);
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: c0 */
    public boolean mo2264c0(InterfaceC1367H targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        if (Intrinsics.m34617b(this, targetModule)) {
            return true;
        }
        InterfaceC1838B interfaceC1838B = this.f6540n;
        Intrinsics.m34619d(interfaceC1838B);
        return CollectionsKt.m34271Y(interfaceC1838B.mo7094b(), targetModule) || mo2266p0().contains(targetModule) || targetModule.mo2266p0().contains(this);
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: o */
    public AbstractC0989i mo2265o() {
        return this.f6536d;
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: p0 */
    public List mo2266p0() {
        InterfaceC1838B interfaceC1838B = this.f6540n;
        if (interfaceC1838B != null) {
            return interfaceC1838B.mo7095c();
        }
        throw new AssertionError("Dependencies of module " + m7097J0() + " were not set");
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: r */
    public Collection mo2267r(C7919c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        m7103I0();
        return m7104K0().mo5182r(fqName, nameFilter);
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o interfaceC1413o, Object obj) {
        return InterfaceC1367H.a.m5167a(this, interfaceC1413o, obj);
    }

    @Override // p177O8.AbstractC1873m
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (!m7106O0()) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        InterfaceC1374O interfaceC1374O = this.f6541o;
        sb2.append(interfaceC1374O != null ? interfaceC1374O.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    @Override // p141L8.InterfaceC1367H
    /* JADX INFO: renamed from: u0 */
    public Object mo2269u0(C1366G capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Object obj = this.f6538f.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public /* synthetic */ C1842F(C7922f c7922f, InterfaceC0205n interfaceC0205n, AbstractC0989i abstractC0989i, AbstractC8222a abstractC8222a, Map map, C7922f c7922f2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7922f, interfaceC0205n, abstractC0989i, (i10 & 8) != 0 ? null : abstractC8222a, (i10 & 16) != 0 ? AbstractC7944L.m34333i() : map, (i10 & 32) != 0 ? null : c7922f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842F(C7922f moduleName, InterfaceC0205n storageManager, AbstractC0989i builtIns, AbstractC8222a abstractC8222a, Map capabilities, C7922f c7922f) {
        super(InterfaceC1548h.f5150g.m5836b(), moduleName);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.f6535c = storageManager;
        this.f6536d = builtIns;
        this.f6537e = c7922f;
        if (moduleName.m34186h()) {
            this.f6538f = capabilities;
            InterfaceC1845I interfaceC1845I = (InterfaceC1845I) mo2269u0(InterfaceC1845I.f6555a.m7118a());
            this.f6539i = interfaceC1845I == null ? InterfaceC1845I.b.f6558b : interfaceC1845I;
            this.f6542p = true;
            this.f6543q = storageManager.mo771h(new C1840D(this));
            this.f6544r = AbstractC8202g.m35228a(new C1841E(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
