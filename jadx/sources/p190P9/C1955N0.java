package p190P9;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.AbstractC7987a;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.N0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1955N0 extends AbstractC7987a implements InterfaceC1931B0 {

    /* JADX INFO: renamed from: b */
    public static final C1955N0 f6933b = new C1955N0();

    private C1955N0() {
        super(InterfaceC1931B0.f6889j);
    }

    @Override // p190P9.InterfaceC1931B0
    public InterfaceC2027u attachChild(InterfaceC2031w interfaceC2031w) {
        return C1957O0.f6934a;
    }

    @Override // p190P9.InterfaceC1931B0
    public CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p190P9.InterfaceC1931B0
    public Sequence getChildren() {
        return AbstractC8092j.m34776i();
    }

    @Override // p190P9.InterfaceC1931B0
    public InterfaceC2001h0 invokeOnCompletion(Function1 function1) {
        return C1957O0.f6934a;
    }

    @Override // p190P9.InterfaceC1931B0
    public boolean isActive() {
        return true;
    }

    @Override // p190P9.InterfaceC1931B0
    public Object join(InterfaceC8486c interfaceC8486c) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p190P9.InterfaceC1931B0
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // p190P9.InterfaceC1931B0
    public InterfaceC2001h0 invokeOnCompletion(boolean z10, boolean z11, Function1 function1) {
        return C1957O0.f6934a;
    }

    @Override // p190P9.InterfaceC1931B0
    public void cancel(CancellationException cancellationException) {
    }
}
