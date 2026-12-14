package p142L9;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import p154M9.C1568j;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: L9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1435a {
    /* JADX INFO: renamed from: a */
    public static final Collection m5298a(Collection collection, Collection collection2) {
        Intrinsics.checkNotNullParameter(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final C1568j m5299b(Iterable scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        C1568j c1568j = new C1568j();
        for (Object obj : scopes) {
            InterfaceC9262k interfaceC9262k = (InterfaceC9262k) obj;
            if (interfaceC9262k != null && interfaceC9262k != InterfaceC9262k.b.f34826b) {
                c1568j.add(obj);
            }
        }
        return c1568j;
    }
}
