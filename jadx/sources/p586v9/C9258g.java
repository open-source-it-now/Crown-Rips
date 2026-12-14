package p586v9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1408l0;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;

/* JADX INFO: renamed from: v9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9258g extends AbstractC9263l {

    /* JADX INFO: renamed from: b */
    private final InterfaceC9262k f34819b;

    public C9258g(InterfaceC9262k workerScope) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        this.f34819b = workerScope;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        return this.f34819b.mo292b();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        return this.f34819b.mo293d();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC1399h interfaceC1399hMo153e = this.f34819b.mo153e(name, location);
        if (interfaceC1399hMo153e != null) {
            InterfaceC1393e interfaceC1393e = interfaceC1399hMo153e instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e : null;
            if (interfaceC1393e != null) {
                return interfaceC1393e;
            }
            if (interfaceC1399hMo153e instanceof InterfaceC1408l0) {
                return (InterfaceC1408l0) interfaceC1399hMo153e;
            }
        }
        return null;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return this.f34819b.mo294g();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        C9255d c9255dM39712n = kindFilter.m39712n(C9255d.f34785c.m39716c());
        if (c9255dM39712n == null) {
            return CollectionsKt.m34527m();
        }
        Collection collectionMo154f = this.f34819b.mo154f(c9255dM39712n, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo154f) {
            if (obj instanceof InterfaceC1401i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f34819b;
    }
}
