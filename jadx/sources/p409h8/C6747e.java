package p409h8;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C6747e extends AbstractC6743a {

    /* JADX INFO: renamed from: a */
    private final Function1 f26733a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap f26734b;

    public C6747e(Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.f26733a = compute;
        this.f26734b = new ConcurrentHashMap();
    }

    @Override // p409h8.AbstractC6743a
    /* JADX INFO: renamed from: a */
    public Object mo29587a(Class key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f26734b;
        Object obj = concurrentHashMap.get(key);
        if (obj == null) {
            Object objInvoke = this.f26733a.invoke(key);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(key, objInvoke);
            obj = objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return obj;
    }
}
