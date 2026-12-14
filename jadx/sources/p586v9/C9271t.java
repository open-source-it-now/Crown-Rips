package p586v9;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0344E0;
import p034C9.C0348G0;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1404j0;
import p141L8.InterfaceC1409m;
import p154M9.AbstractC1559a;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p513p9.AbstractC8645e;

/* JADX INFO: renamed from: v9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9271t implements InterfaceC9262k {

    /* JADX INFO: renamed from: b */
    private final InterfaceC9262k f34836b;

    /* JADX INFO: renamed from: c */
    private final Lazy f34837c;

    /* JADX INFO: renamed from: d */
    private final C0348G0 f34838d;

    /* JADX INFO: renamed from: e */
    private Map f34839e;

    /* JADX INFO: renamed from: f */
    private final Lazy f34840f;

    public C9271t(InterfaceC9262k workerScope, C0348G0 givenSubstitutor) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        Intrinsics.checkNotNullParameter(givenSubstitutor, "givenSubstitutor");
        this.f34836b = workerScope;
        this.f34837c = AbstractC8202g.m35228a(new C9269r(givenSubstitutor));
        AbstractC0344E0 abstractC0344E0M1311j = givenSubstitutor.m1311j();
        Intrinsics.checkNotNullExpressionValue(abstractC0344E0M1311j, "getSubstitution(...)");
        this.f34838d = AbstractC8645e.m37211h(abstractC0344E0M1311j, false, 1, null).m1282c();
        this.f34840f = AbstractC8202g.m35228a(new C9270s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Collection m39747h(C9271t c9271t) {
        return c9271t.m39752m(InterfaceC9265n.a.m39737a(c9271t.f34836b, null, null, 3, null));
    }

    /* JADX INFO: renamed from: k */
    private final Collection m39750k() {
        return (Collection) this.f34840f.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final InterfaceC1409m m39751l(InterfaceC1409m interfaceC1409m) {
        if (this.f34838d.m1312k()) {
            return interfaceC1409m;
        }
        if (this.f34839e == null) {
            this.f34839e = new HashMap();
        }
        Map map = this.f34839e;
        Intrinsics.m34619d(map);
        Object objMo177c = map.get(interfaceC1409m);
        if (objMo177c == null) {
            if (!(interfaceC1409m instanceof InterfaceC1404j0)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC1409m).toString());
            }
            objMo177c = ((InterfaceC1404j0) interfaceC1409m).mo177c(this.f34838d);
            if (objMo177c == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC1409m + " substitution fails");
            }
            map.put(interfaceC1409m, objMo177c);
        }
        InterfaceC1409m interfaceC1409m2 = (InterfaceC1409m) objMo177c;
        Intrinsics.m34620e(interfaceC1409m2, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return interfaceC1409m2;
    }

    /* JADX INFO: renamed from: m */
    private final Collection m39752m(Collection collection) {
        if (this.f34838d.m1312k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetM5857g = AbstractC1559a.m5857g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetM5857g.add(m39751l((InterfaceC1409m) it.next()));
        }
        return linkedHashSetM5857g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final C0348G0 m39753n(C0348G0 c0348g0) {
        return c0348g0.m1311j().m1282c();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return m39752m(this.f34836b.mo256a(name, location));
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        return this.f34836b.mo292b();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return m39752m(this.f34836b.mo257c(name, location));
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        return this.f34836b.mo293d();
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC1399h interfaceC1399hMo153e = this.f34836b.mo153e(name, location);
        if (interfaceC1399hMo153e != null) {
            return (InterfaceC1399h) m39751l(interfaceC1399hMo153e);
        }
        return null;
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return m39750k();
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return this.f34836b.mo294g();
    }
}
