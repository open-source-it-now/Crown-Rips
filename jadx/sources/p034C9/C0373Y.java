package p034C9;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p046D9.AbstractC0473g;
import p082G9.InterfaceC0830i;

/* JADX INFO: renamed from: C9.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0373Y extends AbstractC0364O0 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0205n f1369b;

    /* JADX INFO: renamed from: c */
    private final Function0 f1370c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f1371d;

    public C0373Y(InterfaceC0205n storageManager, Function0 computation) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.f1369b = storageManager;
        this.f1370c = computation;
        this.f1371d = storageManager.mo767d(computation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static final AbstractC0367S m1423T0(AbstractC0473g abstractC0473g, C0373Y c0373y) {
        return abstractC0473g.mo1549a((InterfaceC0830i) c0373y.f1370c.invoke());
    }

    @Override // p034C9.AbstractC0364O0
    /* JADX INFO: renamed from: P0 */
    protected AbstractC0367S mo1383P0() {
        return (AbstractC0367S) this.f1371d.invoke();
    }

    @Override // p034C9.AbstractC0364O0
    /* JADX INFO: renamed from: Q0 */
    public boolean mo1384Q0() {
        return this.f1371d.m804h();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public C0373Y mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C0373Y(this.f1369b, new C0372X(kotlinTypeRefiner, this));
    }
}
