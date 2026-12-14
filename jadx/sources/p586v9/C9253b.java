package p586v9;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1363D;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p142L9.AbstractC1435a;
import p154M9.C1568j;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;

/* JADX INFO: renamed from: v9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9253b implements InterfaceC9262k {

    /* JADX INFO: renamed from: d */
    public static final a f34779d = new a(null);

    /* JADX INFO: renamed from: b */
    private final String f34780b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC9262k[] f34781c;

    /* JADX INFO: renamed from: v9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC9262k m39696a(String debugName, Iterable scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            C1568j c1568j = new C1568j();
            Iterator it = scopes.iterator();
            while (it.hasNext()) {
                InterfaceC9262k interfaceC9262k = (InterfaceC9262k) it.next();
                if (interfaceC9262k != InterfaceC9262k.b.f34826b) {
                    if (interfaceC9262k instanceof C9253b) {
                        CollectionsKt.m34544D(c1568j, ((C9253b) interfaceC9262k).f34781c);
                    } else {
                        c1568j.add(interfaceC9262k);
                    }
                }
            }
            return m39697b(debugName, c1568j);
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC9262k m39697b(String debugName, List scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            int size = scopes.size();
            if (size != 0) {
                return size != 1 ? new C9253b(debugName, (InterfaceC9262k[]) scopes.toArray(new InterfaceC9262k[0]), null) : (InterfaceC9262k) scopes.get(0);
            }
            return InterfaceC9262k.b.f34826b;
        }

        private a() {
        }
    }

    public /* synthetic */ C9253b(String str, InterfaceC9262k[] interfaceC9262kArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC9262kArr);
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC9262k[] interfaceC9262kArr = this.f34781c;
        int length = interfaceC9262kArr.length;
        if (length == 0) {
            return CollectionsKt.m34527m();
        }
        if (length == 1) {
            return interfaceC9262kArr[0].mo256a(name, location);
        }
        Collection collectionM5298a = null;
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArr) {
            collectionM5298a = AbstractC1435a.m5298a(collectionM5298a, interfaceC9262k.mo256a(name, location));
        }
        return collectionM5298a == null ? AbstractC7953V.m34364e() : collectionM5298a;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        InterfaceC9262k[] interfaceC9262kArr = this.f34781c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArr) {
            CollectionsKt.m34543C(linkedHashSet, interfaceC9262k.mo292b());
        }
        return linkedHashSet;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC9262k[] interfaceC9262kArr = this.f34781c;
        int length = interfaceC9262kArr.length;
        if (length == 0) {
            return CollectionsKt.m34527m();
        }
        if (length == 1) {
            return interfaceC9262kArr[0].mo257c(name, location);
        }
        Collection collectionM5298a = null;
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArr) {
            collectionM5298a = AbstractC1435a.m5298a(collectionM5298a, interfaceC9262k.mo257c(name, location));
        }
        return collectionM5298a == null ? AbstractC7953V.m34364e() : collectionM5298a;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        InterfaceC9262k[] interfaceC9262kArr = this.f34781c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArr) {
            CollectionsKt.m34543C(linkedHashSet, interfaceC9262k.mo293d());
        }
        return linkedHashSet;
    }

    @Override // p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC1399h interfaceC1399h = null;
        for (InterfaceC9262k interfaceC9262k : this.f34781c) {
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
        InterfaceC9262k[] interfaceC9262kArr = this.f34781c;
        int length = interfaceC9262kArr.length;
        if (length == 0) {
            return CollectionsKt.m34527m();
        }
        if (length == 1) {
            return interfaceC9262kArr[0].mo154f(kindFilter, nameFilter);
        }
        Collection collectionM5298a = null;
        for (InterfaceC9262k interfaceC9262k : interfaceC9262kArr) {
            collectionM5298a = AbstractC1435a.m5298a(collectionM5298a, interfaceC9262k.mo154f(kindFilter, nameFilter));
        }
        return collectionM5298a == null ? AbstractC7953V.m34364e() : collectionM5298a;
    }

    @Override // p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return AbstractC9264m.m39736a(AbstractC7967j.m34510y(this.f34781c));
    }

    public String toString() {
        return this.f34780b;
    }

    private C9253b(String str, InterfaceC9262k[] interfaceC9262kArr) {
        this.f34780b = str;
        this.f34781c = interfaceC9262kArr;
    }
}
