package p034C9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0828g;
import p486n9.AbstractC8369n;
import p486n9.InterfaceC8378w;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0351I extends AbstractC0360M0 implements InterfaceC0828g {

    /* JADX INFO: renamed from: b */
    private final AbstractC0382d0 f1317b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0382d0 f1318c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0351I(AbstractC0382d0 lowerBound, AbstractC0382d0 upperBound) {
        super(null);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        this.f1317b = lowerBound;
        this.f1318c = upperBound;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return mo1331S0().mo1240J0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return mo1331S0().mo1241K0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: L0 */
    public InterfaceC0418v0 mo1242L0() {
        return mo1331S0().mo1242L0();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return mo1331S0().mo1243M0();
    }

    /* JADX INFO: renamed from: S0 */
    public abstract AbstractC0382d0 mo1331S0();

    /* JADX INFO: renamed from: T0 */
    public final AbstractC0382d0 m1332T0() {
        return this.f1317b;
    }

    /* JADX INFO: renamed from: U0 */
    public final AbstractC0382d0 m1333U0() {
        return this.f1318c;
    }

    /* JADX INFO: renamed from: V0 */
    public abstract String mo1334V0(AbstractC8369n abstractC8369n, InterfaceC8378w interfaceC8378w);

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return mo1331S0().mo1249p();
    }

    public String toString() {
        return AbstractC8369n.f31653k.mo35974S(this);
    }
}
