package p177O8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1378T;
import p141L8.InterfaceC1374O;
import p141L8.InterfaceC1379U;
import p449k9.C7919c;

/* JADX INFO: renamed from: O8.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1872l implements InterfaceC1379U {

    /* JADX INFO: renamed from: a */
    private final List f6674a;

    /* JADX INFO: renamed from: b */
    private final String f6675b;

    public C1872l(List providers, String debugName) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        this.f6674a = providers;
        this.f6675b = debugName;
        providers.size();
        CollectionsKt.m34272Y0(providers).size();
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: a */
    public boolean mo5187a(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        List list = this.f6674a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC1378T.m5190b((InterfaceC1374O) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: b */
    public List mo5181b(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f6674a.iterator();
        while (it.hasNext()) {
            AbstractC1378T.m5189a((InterfaceC1374O) it.next(), fqName, arrayList);
        }
        return CollectionsKt.m34262T0(arrayList);
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: c */
    public void mo5188c(C7919c fqName, Collection packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        Iterator it = this.f6674a.iterator();
        while (it.hasNext()) {
            AbstractC1378T.m5189a((InterfaceC1374O) it.next(), fqName, packageFragments);
        }
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: r */
    public Collection mo5182r(C7919c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f6674a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((InterfaceC1374O) it.next()).mo5182r(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f6675b;
    }
}
