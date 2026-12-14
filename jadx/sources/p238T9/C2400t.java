package p238T9;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: T9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2400t implements InterfaceC8486c, InterfaceC7996e {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8486c f8220a;

    /* JADX INFO: renamed from: b */
    private final CoroutineContext f8221b;

    public C2400t(InterfaceC8486c interfaceC8486c, CoroutineContext coroutineContext) {
        this.f8220a = interfaceC8486c;
        this.f8221b = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC7996e
    public InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.f8220a;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        return this.f8221b;
    }

    @Override // p497o8.InterfaceC8486c
    public void resumeWith(Object obj) {
        this.f8220a.resumeWith(obj);
    }
}
