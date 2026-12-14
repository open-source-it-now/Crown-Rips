package p034C9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C9.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C0386f0 extends AbstractC0337B {

    /* JADX INFO: renamed from: c */
    private final C0410r0 f1389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0386f0(AbstractC0382d0 delegate, C0410r0 attributes) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f1389c = attributes;
    }

    @Override // p034C9.AbstractC0335A, p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return this.f1389c;
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public C0386f0 mo1248W0(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0386f0(delegate, mo1241K0());
    }
}
