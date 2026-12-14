package p190P9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P9.f1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1996f1 implements CoroutineContext.Element, CoroutineContext.InterfaceC7986b {

    /* JADX INFO: renamed from: a */
    public static final C1996f1 f6986a = new C1996f1();

    private C1996f1() {
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return CoroutineContext.Element.C7984a.m34561a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34562b(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return CoroutineContext.Element.C7984a.m34563c(this, interfaceC7986b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.C7984a.m34564d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public CoroutineContext.InterfaceC7986b getKey() {
        return this;
    }
}
