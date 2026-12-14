package p586v9;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9264m {
    /* JADX INFO: renamed from: a */
    public static final Set m39736a(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setMo294g = ((InterfaceC9262k) it.next()).mo294g();
            if (setMo294g == null) {
                return null;
            }
            CollectionsKt.m34543C(hashSet, setMo294g);
        }
        return hashSet;
    }
}
