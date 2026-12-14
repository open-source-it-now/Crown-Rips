package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;

/* JADX INFO: renamed from: C9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0375a extends AbstractC0335A {

    /* JADX INFO: renamed from: b */
    private final AbstractC0382d0 f1372b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0382d0 f1373c;

    public C0375a(AbstractC0382d0 delegate, AbstractC0382d0 abbreviation) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(abbreviation, "abbreviation");
        this.f1372b = delegate;
        this.f1373c = abbreviation;
    }

    /* JADX INFO: renamed from: T */
    public final AbstractC0382d0 m1426T() {
        return mo1246U0();
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0375a(mo1246U0().mo1263R0(newAttributes), this.f1373c);
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: U0 */
    protected AbstractC0382d0 mo1246U0() {
        return this.f1372b;
    }

    /* JADX INFO: renamed from: X0 */
    public final AbstractC0382d0 m1427X0() {
        return this.f1373c;
    }

    @Override // p034C9.AbstractC0382d0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C0375a mo1262P0(boolean z10) {
        return new C0375a(mo1246U0().mo1262P0(z10), this.f1373c.mo1262P0(z10));
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C0375a mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0367S abstractC0367SMo1549a = kotlinTypeRefiner.mo1549a(mo1246U0());
        Intrinsics.m34620e(abstractC0367SMo1549a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC0367S abstractC0367SMo1549a2 = kotlinTypeRefiner.mo1549a(this.f1373c);
        Intrinsics.m34620e(abstractC0367SMo1549a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0375a((AbstractC0382d0) abstractC0367SMo1549a, (AbstractC0382d0) abstractC0367SMo1549a2);
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C0375a mo1248W0(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0375a(delegate, this.f1373c);
    }
}
