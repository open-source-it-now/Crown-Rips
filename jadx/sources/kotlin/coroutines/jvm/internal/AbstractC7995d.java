package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.jvm.internal.Intrinsics;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7995d extends AbstractC7992a {
    private final CoroutineContext _context;
    private transient InterfaceC8486c intercepted;

    public AbstractC7995d(InterfaceC8486c interfaceC8486c, CoroutineContext coroutineContext) {
        super(interfaceC8486c);
        this._context = coroutineContext;
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        Intrinsics.m34619d(coroutineContext);
        return coroutineContext;
    }

    public final InterfaceC8486c intercepted() {
        InterfaceC8486c interfaceC8486cMo7644v = this.intercepted;
        if (interfaceC8486cMo7644v == null) {
            InterfaceC7990d interfaceC7990d = (InterfaceC7990d) getContext().get(InterfaceC7990d.f30707m);
            if (interfaceC7990d == null || (interfaceC8486cMo7644v = interfaceC7990d.mo7644v(this)) == null) {
                interfaceC8486cMo7644v = this;
            }
            this.intercepted = interfaceC8486cMo7644v;
        }
        return interfaceC8486cMo7644v;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    protected void releaseIntercepted() {
        InterfaceC8486c interfaceC8486c = this.intercepted;
        if (interfaceC8486c != null && interfaceC8486c != this) {
            CoroutineContext.Element element = getContext().get(InterfaceC7990d.f30707m);
            Intrinsics.m34619d(element);
            ((InterfaceC7990d) element).mo7643h(interfaceC8486c);
        }
        this.intercepted = C7994c.f30710a;
    }

    public AbstractC7995d(InterfaceC8486c interfaceC8486c) {
        this(interfaceC8486c, interfaceC8486c != null ? interfaceC8486c.getContext() : null);
    }
}
