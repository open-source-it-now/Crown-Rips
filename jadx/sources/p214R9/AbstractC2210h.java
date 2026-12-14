package p214R9;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1979a;
import p190P9.C1933C0;
import p190P9.C1943H0;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: R9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2210h extends AbstractC1979a implements InterfaceC2209g {

    /* JADX INFO: renamed from: d */
    private final InterfaceC2209g f7446d;

    public AbstractC2210h(CoroutineContext coroutineContext, InterfaceC2209g interfaceC2209g, boolean z10, boolean z11) {
        super(coroutineContext, z10, z11);
        this.f7446d = interfaceC2209g;
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: E */
    public void mo7575E(Throwable th) {
        CancellationException cancellationExceptionM7533B0 = C1943H0.m7533B0(this, th, null, 1, null);
        this.f7446d.cancel(cancellationExceptionM7533B0);
        m7572C(cancellationExceptionM7533B0);
    }

    /* JADX INFO: renamed from: M0 */
    protected final InterfaceC2209g m8502M0() {
        return this.f7446d;
    }

    @Override // p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: a */
    public Object mo8449a(Object obj, InterfaceC8486c interfaceC8486c) {
        return this.f7446d.mo8449a(obj, interfaceC8486c);
    }

    @Override // p214R9.InterfaceC2223u
    /* JADX INFO: renamed from: b */
    public Object mo8451b() {
        return this.f7446d.mo8451b();
    }

    @Override // p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: c */
    public boolean mo8452c(Throwable th) {
        return this.f7446d.mo8452c(th);
    }

    @Override // p190P9.C1943H0, p190P9.InterfaceC1931B0
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C1933C0(mo7576H(), null, this);
        }
        mo7575E(cancellationException);
    }

    @Override // p214R9.InterfaceC2223u
    public InterfaceC2211i iterator() {
        return this.f7446d.iterator();
    }

    @Override // p214R9.InterfaceC2223u
    /* JADX INFO: renamed from: k */
    public Object mo8455k(InterfaceC8486c interfaceC8486c) {
        return this.f7446d.mo8455k(interfaceC8486c);
    }

    @Override // p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: m */
    public Object mo8457m(Object obj) {
        return this.f7446d.mo8457m(obj);
    }
}
