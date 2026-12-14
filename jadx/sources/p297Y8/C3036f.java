package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p141L8.InterfaceC1363D;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p142L9.AbstractC1435a;
import p225S8.AbstractC2320a;
import p237T8.InterfaceC2378b;
import p285X8.C2873k;
import p336b9.InterfaceC4033u;
import p359d9.InterfaceC6080x;
import p449k9.C7922f;
import p586v9.AbstractC9264m;
import p586v9.C9255d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: Y8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3036f implements InterfaceC9262k {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC8071k[] f10871f = {C8010F.m34605h(new C8042x(C3036f.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b */
    private final C2873k f10872b;

    /* JADX INFO: renamed from: c */
    private final C3006D f10873c;

    /* JADX INFO: renamed from: d */
    private final C3009G f10874d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0200i f10875e;

    public C3036f(C2873k c10, InterfaceC4033u jPackage, C3006D packageFragment) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f10872b = c10;
        this.f10873c = packageFragment;
        this.f10874d = new C3009G(c10, jPackage, packageFragment);
        this.f10875e = c10.m11230e().mo767d(new C3035e(this));
    }

    /* JADX INFO: renamed from: j */
    private final InterfaceC9262k[] m11727j() {
        return (InterfaceC9262k[]) AbstractC0204m.m808a(this.f10875e, this, f10871f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final InterfaceC9262k[] m11728k(C3036f c3036f) {
        Collection collectionValues = c3036f.f10873c.m11623M0().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            InterfaceC9262k interfaceC9262kM25756c = c3036f.f10872b.m11226a().m11192b().m25756c(c3036f.f10873c, (InterfaceC6080x) it.next());
            if (interfaceC9262kM25756c != null) {
                arrayList.add(interfaceC9262kM25756c);
            }
        }
        return (InterfaceC9262k[]) AbstractC1435a.m5299b(arrayList).toArray(new InterfaceC9262k[0]);
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m11730l(name, location);
        C3009G c3009g = this.f10874d;
        InterfaceC9262k[] interfaceC9262kArrM11727j = m11727j();
        Collection collectionMo256a = c3009g.mo256a(name, location);
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArrM11727j) {
            collectionMo256a = AbstractC1435a.m5298a(collectionMo256a, interfaceC9262k.mo256a(name, location));
        }
        return collectionMo256a == null ? AbstractC7953V.m34364e() : collectionMo256a;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        InterfaceC9262k[] interfaceC9262kArrM11727j = m11727j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArrM11727j) {
            CollectionsKt.m34543C(linkedHashSet, interfaceC9262k.mo292b());
        }
        linkedHashSet.addAll(this.f10874d.mo292b());
        return linkedHashSet;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m11730l(name, location);
        C3009G c3009g = this.f10874d;
        InterfaceC9262k[] interfaceC9262kArrM11727j = m11727j();
        Collection collectionMo257c = c3009g.mo257c(name, location);
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArrM11727j) {
            collectionMo257c = AbstractC1435a.m5298a(collectionMo257c, interfaceC9262k.mo257c(name, location));
        }
        return collectionMo257c == null ? AbstractC7953V.m34364e() : collectionMo257c;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        InterfaceC9262k[] interfaceC9262kArrM11727j = m11727j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArrM11727j) {
            CollectionsKt.m34543C(linkedHashSet, interfaceC9262k.mo293d());
        }
        linkedHashSet.addAll(this.f10874d.mo293d());
        return linkedHashSet;
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m11730l(name, location);
        InterfaceC1393e interfaceC1393eMo153e = this.f10874d.mo153e(name, location);
        if (interfaceC1393eMo153e != null) {
            return interfaceC1393eMo153e;
        }
        InterfaceC1399h interfaceC1399h = null;
        for (InterfaceC9262k interfaceC9262k : m11727j()) {
            InterfaceC1399h interfaceC1399hMo153e = interfaceC9262k.mo153e(name, location);
            if (interfaceC1399hMo153e != null) {
                if (!(interfaceC1399hMo153e instanceof InterfaceC1401i) || !((InterfaceC1363D) interfaceC1399hMo153e).mo225K()) {
                    return interfaceC1399hMo153e;
                }
                if (interfaceC1399h == null) {
                    interfaceC1399h = interfaceC1399hMo153e;
                }
            }
        }
        return interfaceC1399h;
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        C3009G c3009g = this.f10874d;
        InterfaceC9262k[] interfaceC9262kArrM11727j = m11727j();
        Collection collectionMo154f = c3009g.mo154f(kindFilter, nameFilter);
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArrM11727j) {
            collectionMo154f = AbstractC1435a.m5298a(collectionMo154f, interfaceC9262k.mo154f(kindFilter, nameFilter));
        }
        return collectionMo154f == null ? AbstractC7953V.m34364e() : collectionMo154f;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        Set setM39736a = AbstractC9264m.m39736a(AbstractC7967j.m34510y(m11727j()));
        if (setM39736a == null) {
            return null;
        }
        setM39736a.addAll(this.f10874d.mo294g());
        return setM39736a;
    }

    /* JADX INFO: renamed from: i */
    public final C3009G m11729i() {
        return this.f10874d;
    }

    /* JADX INFO: renamed from: l */
    public void m11730l(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        AbstractC2320a.m9101b(this.f10872b.m11226a().m11202l(), location, this.f10873c, name);
    }

    public String toString() {
        return "scope for " + this.f10873c;
    }
}
