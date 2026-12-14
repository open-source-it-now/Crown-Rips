package p154M9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1559a {
    /* JADX INFO: renamed from: a */
    public static final void m5851a(Collection collection, Object obj) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        if (obj != null) {
            collection.add(obj);
        }
    }

    /* JADX INFO: renamed from: b */
    private static final int m5852b(int i10) {
        if (i10 < 3) {
            return 3;
        }
        return i10 + (i10 / 3) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final List m5853c(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return CollectionsKt.m34527m();
        }
        if (size == 1) {
            return CollectionsKt.m34519e(CollectionsKt.m34288j0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static final Map m5854d(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i10));
            i10++;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public static final HashMap m5855e(int i10) {
        return new HashMap(m5852b(i10));
    }

    /* JADX INFO: renamed from: f */
    public static final HashSet m5856f(int i10) {
        return new HashSet(m5852b(i10));
    }

    /* JADX INFO: renamed from: g */
    public static final LinkedHashSet m5857g(int i10) {
        return new LinkedHashSet(m5852b(i10));
    }
}
