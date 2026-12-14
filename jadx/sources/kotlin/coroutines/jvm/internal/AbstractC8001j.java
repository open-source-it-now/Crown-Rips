package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8001j extends AbstractC7992a {
    public AbstractC8001j(InterfaceC8486c interfaceC8486c) {
        super(interfaceC8486c);
        if (interfaceC8486c != null && interfaceC8486c.getContext() != C7991e.f30709a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        return C7991e.f30709a;
    }
}
