package p250U9;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1974X0;

/* JADX INFO: renamed from: U9.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2579M implements InterfaceC1974X0 {

    /* JADX INFO: renamed from: a */
    private final Object f9152a;

    /* JADX INFO: renamed from: b */
    private final ThreadLocal f9153b;

    /* JADX INFO: renamed from: c */
    private final CoroutineContext.InterfaceC7986b f9154c;

    public C2579M(Object obj, ThreadLocal threadLocal) {
        this.f9152a = obj;
        this.f9153b = threadLocal;
        this.f9154c = new C2580N(threadLocal);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return InterfaceC1974X0.a.m7684a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        if (!Intrinsics.m34617b(getKey(), interfaceC7986b)) {
            return null;
        }
        Intrinsics.m34620e(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.InterfaceC7986b getKey() {
        return this.f9154c;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return Intrinsics.m34617b(getKey(), interfaceC7986b) ? C7991e.f30709a : this;
    }

    @Override // p190P9.InterfaceC1974X0
    /* JADX INFO: renamed from: o */
    public void mo7682o(CoroutineContext coroutineContext, Object obj) {
        this.f9153b.set(obj);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return InterfaceC1974X0.a.m7685b(this, coroutineContext);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f9152a + ", threadLocal = " + this.f9153b + ')';
    }

    @Override // p190P9.InterfaceC1974X0
    /* JADX INFO: renamed from: x0 */
    public Object mo7683x0(CoroutineContext coroutineContext) {
        Object obj = this.f9153b.get();
        this.f9153b.set(this.f9152a);
        return obj;
    }
}
