package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;

/* JADX INFO: renamed from: C9.g0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0388g0 extends AbstractC0335A implements InterfaceC0356K0 {

    /* JADX INFO: renamed from: b */
    private final AbstractC0382d0 f1394b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0367S f1395c;

    public C0388g0(AbstractC0382d0 delegate, AbstractC0367S enhancement) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.f1394b = delegate;
        this.f1395c = enhancement;
    }

    @Override // p034C9.InterfaceC0356K0
    /* JADX INFO: renamed from: H */
    public AbstractC0367S mo1366H() {
        return this.f1395c;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1262P0(boolean z10) {
        AbstractC0360M0 abstractC0360M0M1376d = AbstractC0358L0.m1376d(mo1365E0().mo1262P0(z10), mo1366H().mo1379O0().mo1262P0(z10));
        Intrinsics.m34620e(abstractC0360M0M1376d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC0382d0) abstractC0360M0M1376d;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        AbstractC0360M0 abstractC0360M0M1376d = AbstractC0358L0.m1376d(mo1365E0().mo1263R0(newAttributes), mo1366H());
        Intrinsics.m34620e(abstractC0360M0M1376d, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC0382d0) abstractC0360M0M1376d;
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: U0 */
    protected AbstractC0382d0 mo1246U0() {
        return this.f1394b;
    }

    @Override // p034C9.InterfaceC0356K0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 mo1365E0() {
        return mo1246U0();
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C0388g0 mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0367S abstractC0367SMo1549a = kotlinTypeRefiner.mo1549a(mo1246U0());
        Intrinsics.m34620e(abstractC0367SMo1549a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0388g0((AbstractC0382d0) abstractC0367SMo1549a, kotlinTypeRefiner.mo1549a(mo1366H()));
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C0388g0 mo1248W0(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0388g0(delegate, mo1366H());
    }

    @Override // p034C9.AbstractC0382d0
    public String toString() {
        return "[@EnhancedForWarnings(" + mo1366H() + ")] " + mo1365E0();
    }
}
