package p238T9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: T9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2389i implements CoroutineContext {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ CoroutineContext f8204a;

    /* JADX INFO: renamed from: b */
    public final Throwable f8205b;

    public C2389i(Throwable th, CoroutineContext coroutineContext) {
        this.f8204a = coroutineContext;
        this.f8205b = th;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return this.f8204a.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return this.f8204a.get(interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return this.f8204a.minusKey(interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.f8204a.plus(coroutineContext);
    }
}
