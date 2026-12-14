package p069F8;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C0714i extends AbstractC0690a {

    /* JADX INFO: renamed from: a */
    private final Function1 f2321a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap f2322b;

    public C0714i(Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f2321a = compute;
        this.f2322b = new ConcurrentHashMap();
    }

    @Override // p069F8.AbstractC0690a
    /* JADX INFO: renamed from: a */
    public Object mo2780a(Class key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f2322b;
        Object obj = concurrentHashMap.get(key);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.f2321a.invoke(key);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(key, objInvoke);
        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
    }
}
