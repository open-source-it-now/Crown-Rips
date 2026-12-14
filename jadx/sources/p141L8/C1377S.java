package p141L8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p449k9.C7919c;

/* JADX INFO: renamed from: L8.S */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1377S implements InterfaceC1379U {

    /* JADX INFO: renamed from: a */
    private final Collection f4581a;

    public C1377S(Collection packageFragments) {
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        this.f4581a = packageFragments;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C7919c m5185f(InterfaceC1373N it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo5180d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m5186g(C7919c c7919c, C7919c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.m34149c() && Intrinsics.m34617b(it.m34150d(), c7919c);
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: a */
    public boolean mo5187a(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Collection collection = this.f4581a;
        if (collection != null && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m34617b(((InterfaceC1373N) it.next()).mo5180d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: b */
    public List mo5181b(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Collection collection = this.f4581a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (Intrinsics.m34617b(((InterfaceC1373N) obj).mo5180d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p141L8.InterfaceC1379U
    /* JADX INFO: renamed from: c */
    public void mo5188c(C7919c fqName, Collection packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        for (Object obj : this.f4581a) {
            if (Intrinsics.m34617b(((InterfaceC1373N) obj).mo5180d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // p141L8.InterfaceC1374O
    /* JADX INFO: renamed from: r */
    public Collection mo5182r(C7919c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return AbstractC8092j.m34803Q(AbstractC8092j.m34809x(AbstractC8092j.m34795I(CollectionsKt.m34269X(this.f4581a), C1375P.f4579a), new C1376Q(fqName)));
    }
}
