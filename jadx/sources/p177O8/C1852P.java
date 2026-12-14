package p177O8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1380V;
import p154M9.AbstractC1559a;
import p449k9.C7919c;
import p449k9.C7922f;
import p586v9.AbstractC9254c;
import p586v9.AbstractC9263l;
import p586v9.C9255d;

/* JADX INFO: renamed from: O8.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1852P extends AbstractC9263l {

    /* JADX INFO: renamed from: b */
    private final InterfaceC1367H f6606b;

    /* JADX INFO: renamed from: c */
    private final C7919c f6607c;

    public C1852P(InterfaceC1367H moduleDescriptor, C7919c fqName) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f6606b = moduleDescriptor;
        this.f6607c = fqName;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        if (!kindFilter.m39709a(C9255d.f34785c.m39719f())) {
            return CollectionsKt.m34527m();
        }
        if (this.f6607c.m34149c() && kindFilter.m39710l().contains(AbstractC9254c.b.f34784a)) {
            return CollectionsKt.m34527m();
        }
        Collection collectionMo2267r = this.f6606b.mo2267r(this.f6607c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionMo2267r.size());
        Iterator it = collectionMo2267r.iterator();
        while (it.hasNext()) {
            C7922f c7922fM34152f = ((C7919c) it.next()).m34152f();
            if (((Boolean) nameFilter.invoke(c7922fM34152f)).booleanValue()) {
                AbstractC1559a.m5851a(arrayList, m7182h(c7922fM34152f));
            }
        }
        return arrayList;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return AbstractC7953V.m34364e();
    }

    /* JADX INFO: renamed from: h */
    protected final InterfaceC1380V m7182h(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.m34186h()) {
            return null;
        }
        InterfaceC1380V interfaceC1380VMo2262Z = this.f6606b.mo2262Z(this.f6607c.m34148b(name));
        if (interfaceC1380VMo2262Z.isEmpty()) {
            return null;
        }
        return interfaceC1380VMo2262Z;
    }

    public String toString() {
        return "subpackages of " + this.f6607c + " from " + this.f6606b;
    }
}
