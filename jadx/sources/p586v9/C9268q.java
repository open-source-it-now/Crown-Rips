package p586v9;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1399h;
import p154M9.C1568j;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p498o9.AbstractC8497h;

/* JADX INFO: renamed from: v9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9268q extends AbstractC9263l {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC8071k[] f34829f = {C8010F.m34605h(new C8042x(C9268q.class, "functions", "getFunctions()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(C9268q.class, "properties", "getProperties()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b */
    private final InterfaceC1393e f34830b;

    /* JADX INFO: renamed from: c */
    private final boolean f34831c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f34832d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0200i f34833e;

    public C9268q(InterfaceC0205n storageManager, InterfaceC1393e containingClass, boolean z10) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f34830b = containingClass;
        this.f34831c = z10;
        containingClass.mo237i();
        EnumC1395f enumC1395f = EnumC1395f.CLASS;
        this.f34832d = storageManager.mo767d(new C9266o(this));
        this.f34833e = storageManager.mo767d(new C9267p(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final List m39740j(C9268q c9268q) {
        return CollectionsKt.m34530p(AbstractC8497h.m36702g(c9268q.f34830b), AbstractC8497h.m36703h(c9268q.f34830b));
    }

    /* JADX INFO: renamed from: n */
    private final List m39741n() {
        return (List) AbstractC0204m.m808a(this.f34832d, this, f34829f[0]);
    }

    /* JADX INFO: renamed from: o */
    private final List m39742o() {
        return (List) AbstractC0204m.m808a(this.f34833e, this, f34829f[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final List m39743p(C9268q c9268q) {
        return c9268q.f34831c ? CollectionsKt.m34531q(AbstractC8497h.m36701f(c9268q.f34830b)) : CollectionsKt.m34527m();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List listM39742o = m39742o();
        C1568j c1568j = new C1568j();
        for (Object obj : listM39742o) {
            if (Intrinsics.m34617b(((InterfaceC1384Z) obj).getName(), name)) {
                c1568j.add(obj);
            }
        }
        return c1568j;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC1399h mo153e(C7922f c7922f, InterfaceC2378b interfaceC2378b) {
        return (InterfaceC1399h) m39744k(c7922f, interfaceC2378b);
    }

    /* JADX INFO: renamed from: k */
    public Void m39744k(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return CollectionsKt.m34245C0(m39741n(), m39742o());
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C1568j mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List listM39741n = m39741n();
        C1568j c1568j = new C1568j();
        for (Object obj : listM39741n) {
            if (Intrinsics.m34617b(((InterfaceC1398g0) obj).getName(), name)) {
                c1568j.add(obj);
            }
        }
        return c1568j;
    }
}
