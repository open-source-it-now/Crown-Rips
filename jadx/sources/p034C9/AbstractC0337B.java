package p034C9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C9.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0337B extends AbstractC0335A {

    /* JADX INFO: renamed from: b */
    private final AbstractC0382d0 f1298b;

    public AbstractC0337B(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f1298b = delegate;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1262P0(boolean z10) {
        return z10 == mo1243M0() ? this : mo1246U0().mo1262P0(z10).mo1263R0(mo1241K0());
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes != mo1241K0() ? new C0386f0(this, newAttributes) : this;
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: U0 */
    protected AbstractC0382d0 mo1246U0() {
        return this.f1298b;
    }
}
