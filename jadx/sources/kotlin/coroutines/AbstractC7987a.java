package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7987a implements CoroutineContext.Element {

    /* JADX INFO: renamed from: a */
    private final CoroutineContext.InterfaceC7986b f30700a;

    public AbstractC7987a(CoroutineContext.InterfaceC7986b key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f30700a = key;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.C7984a.m34561a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34562b(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.InterfaceC7986b getKey() {
        return this.f30700a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34563c(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public /* bridge */ CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.C7984a.m34564d(this, coroutineContext);
    }
}
