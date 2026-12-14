package p250U9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U9.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2580N implements CoroutineContext.InterfaceC7986b {

    /* JADX INFO: renamed from: a */
    private final ThreadLocal f9155a;

    public C2580N(ThreadLocal threadLocal) {
        this.f9155a = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2580N) && Intrinsics.m34617b(this.f9155a, ((C2580N) obj).f9155a);
    }

    public int hashCode() {
        return this.f9155a.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f9155a + ')';
    }
}
