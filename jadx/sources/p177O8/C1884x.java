package p177O8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p141L8.AbstractC1378T;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1380V;
import p141L8.InterfaceC1413o;
import p153M8.InterfaceC1548h;
import p449k9.C7919c;
import p586v9.C9253b;
import p586v9.C9260i;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: O8.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1884x extends AbstractC1873m implements InterfaceC1380V {

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ InterfaceC8071k[] f6754n = {C8010F.m34605h(new C8042x(C1884x.class, "fragments", "getFragments()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(C1884x.class, "empty", "getEmpty()Z", 0))};

    /* JADX INFO: renamed from: c */
    private final C1842F f6755c;

    /* JADX INFO: renamed from: d */
    private final C7919c f6756d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0200i f6757e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0200i f6758f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC9262k f6759i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1884x(C1842F module, C7919c fqName, InterfaceC0205n storageManager) {
        super(InterfaceC1548h.f5150g.m5836b(), fqName.m34153g());
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.f6755c = module;
        this.f6756d = fqName;
        this.f6757e = storageManager.mo767d(new C1881u(this));
        this.f6758f = storageManager.mo767d(new C1882v(this));
        this.f6759i = new C9260i(storageManager, new C1883w(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public static final boolean m7335J0(C1884x c1884x) {
        return AbstractC1378T.m5190b(c1884x.mo5195s0().m7104K0(), c1884x.mo5193d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final List m7336K0(C1884x c1884x) {
        return AbstractC1378T.m5191c(c1884x.mo5195s0().m7104K0(), c1884x.mo5193d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final InterfaceC9262k m7337O0(C1884x c1884x) {
        if (c1884x.isEmpty()) {
            return InterfaceC9262k.b.f34826b;
        }
        List listMo5192I = c1884x.mo5192I();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo5192I, 10));
        Iterator it = listMo5192I.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1373N) it.next()).mo4761p());
        }
        List listD0 = CollectionsKt.m34246D0(arrayList, new C1852P(c1884x.mo5195s0(), c1884x.mo5193d()));
        return C9253b.f34779d.m39696a("package view scope for " + c1884x.mo5193d() + " in " + c1884x.mo5195s0().getName(), listD0);
    }

    @Override // p141L8.InterfaceC1380V
    /* JADX INFO: renamed from: I */
    public List mo5192I() {
        return (List) AbstractC0204m.m808a(this.f6757e, this, f6754n[0]);
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1380V mo230b() {
        if (mo5193d().m34149c()) {
            return null;
        }
        return mo5195s0().mo2262Z(mo5193d().m34150d());
    }

    /* JADX INFO: renamed from: M0 */
    protected final boolean m7340M0() {
        return ((Boolean) AbstractC0204m.m808a(this.f6758f, this, f6754n[1])).booleanValue();
    }

    @Override // p141L8.InterfaceC1380V
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public C1842F mo5195s0() {
        return this.f6755c;
    }

    @Override // p141L8.InterfaceC1380V
    /* JADX INFO: renamed from: d */
    public C7919c mo5193d() {
        return this.f6756d;
    }

    public boolean equals(Object obj) {
        InterfaceC1380V interfaceC1380V = obj instanceof InterfaceC1380V ? (InterfaceC1380V) obj : null;
        return interfaceC1380V != null && Intrinsics.m34617b(mo5193d(), interfaceC1380V.mo5193d()) && Intrinsics.m34617b(mo5195s0(), interfaceC1380V.mo5195s0());
    }

    public int hashCode() {
        return (mo5195s0().hashCode() * 31) + mo5193d().hashCode();
    }

    @Override // p141L8.InterfaceC1380V
    public boolean isEmpty() {
        return m7340M0();
    }

    @Override // p141L8.InterfaceC1380V
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo5194p() {
        return this.f6759i;
    }

    @Override // p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: r0 */
    public Object mo2268r0(InterfaceC1413o visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo5233k(this, obj);
    }
}
