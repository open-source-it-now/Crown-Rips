package p034C9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.O0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0364O0 extends AbstractC0367S {
    public AbstractC0364O0() {
        super(null);
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return mo1383P0().mo1240J0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return mo1383P0().mo1241K0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: L0 */
    public InterfaceC0418v0 mo1242L0() {
        return mo1383P0().mo1242L0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return mo1383P0().mo1243M0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: O0 */
    public final AbstractC0360M0 mo1379O0() {
        AbstractC0367S abstractC0367SMo1383P0 = mo1383P0();
        while (abstractC0367SMo1383P0 instanceof AbstractC0364O0) {
            abstractC0367SMo1383P0 = ((AbstractC0364O0) abstractC0367SMo1383P0).mo1383P0();
        }
        Intrinsics.m34620e(abstractC0367SMo1383P0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (AbstractC0360M0) abstractC0367SMo1383P0;
    }

    /* JADX INFO: renamed from: P0 */
    protected abstract AbstractC0367S mo1383P0();

    /* JADX INFO: renamed from: Q0 */
    public abstract boolean mo1384Q0();

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return mo1383P0().mo1249p();
    }

    public String toString() {
        return mo1384Q0() ? mo1383P0().toString() : "<Not computed yet>";
    }
}
