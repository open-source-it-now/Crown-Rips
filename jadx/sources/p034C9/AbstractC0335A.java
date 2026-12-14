package p034C9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0335A extends AbstractC0382d0 {
    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return mo1246U0().mo1240J0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return mo1246U0().mo1241K0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: L0 */
    public InterfaceC0418v0 mo1242L0() {
        return mo1246U0().mo1242L0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return mo1246U0().mo1243M0();
    }

    /* JADX INFO: renamed from: U0 */
    protected abstract AbstractC0382d0 mo1246U0();

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0382d0 mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0367S abstractC0367SMo1549a = kotlinTypeRefiner.mo1549a(mo1246U0());
        Intrinsics.m34620e(abstractC0367SMo1549a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return mo1248W0((AbstractC0382d0) abstractC0367SMo1549a);
    }

    /* JADX INFO: renamed from: W0 */
    public abstract AbstractC0335A mo1248W0(AbstractC0382d0 abstractC0382d0);

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return mo1246U0().mo1249p();
    }
}
