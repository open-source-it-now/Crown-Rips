package p046D9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p141L8.C1366G;

/* JADX INFO: renamed from: D9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0474h {

    /* JADX INFO: renamed from: a */
    private static final C1366G f1561a = new C1366G("KotlinTypeRefiner");

    /* JADX INFO: renamed from: a */
    public static final C1366G m1876a() {
        return f1561a;
    }

    /* JADX INFO: renamed from: b */
    public static final List m1877b(AbstractC0473g abstractC0473g, Iterable types) {
        Intrinsics.checkNotNullParameter(abstractC0473g, "<this>");
        Intrinsics.checkNotNullParameter(types, "types");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(types, 10));
        Iterator it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(abstractC0473g.mo1549a((AbstractC0367S) it.next()));
        }
        return arrayList;
    }
}
