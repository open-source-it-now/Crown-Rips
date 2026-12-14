package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p486n9.AbstractC8369n;
import p486n9.InterfaceC8378w;

/* JADX INFO: renamed from: C9.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0355K extends AbstractC0351I implements InterfaceC0356K0 {

    /* JADX INFO: renamed from: d */
    private final AbstractC0351I f1331d;

    /* JADX INFO: renamed from: e */
    private final AbstractC0367S f1332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0355K(AbstractC0351I origin, AbstractC0367S enhancement) {
        super(origin.m1332T0(), origin.m1333U0());
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.f1331d = origin;
        this.f1332e = enhancement;
    }

    @Override // p034C9.InterfaceC0356K0
    /* JADX INFO: renamed from: H */
    public AbstractC0367S mo1366H() {
        return this.f1332e;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: P0 */
    public AbstractC0360M0 mo1262P0(boolean z10) {
        return AbstractC0358L0.m1376d(mo1365E0().mo1262P0(z10), mo1366H().mo1379O0().mo1262P0(z10));
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: R0 */
    public AbstractC0360M0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return AbstractC0358L0.m1376d(mo1365E0().mo1263R0(newAttributes), mo1366H());
    }

    @Override // p034C9.AbstractC0351I
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1331S0() {
        return mo1365E0().mo1331S0();
    }

    @Override // p034C9.AbstractC0351I
    /* JADX INFO: renamed from: V0 */
    public String mo1334V0(AbstractC8369n renderer, InterfaceC8378w options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        return options.mo36114g() ? renderer.mo35974S(mo1366H()) : mo1365E0().mo1334V0(renderer, options);
    }

    @Override // p034C9.InterfaceC0356K0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public AbstractC0351I mo1365E0() {
        return this.f1331d;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C0355K mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0367S abstractC0367SMo1549a = kotlinTypeRefiner.mo1549a(mo1365E0());
        Intrinsics.m34620e(abstractC0367SMo1549a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new C0355K((AbstractC0351I) abstractC0367SMo1549a, kotlinTypeRefiner.mo1549a(mo1366H()));
    }

    @Override // p034C9.AbstractC0351I
    public String toString() {
        return "[@EnhancedForWarnings(" + mo1366H() + ")] " + mo1365E0();
    }
}
