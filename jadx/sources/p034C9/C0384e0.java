package p034C9;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p058E9.C0559g;
import p058E9.C0565m;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C0384e0 extends AbstractC0382d0 {

    /* JADX INFO: renamed from: b */
    private final InterfaceC0418v0 f1380b;

    /* JADX INFO: renamed from: c */
    private final List f1381c;

    /* JADX INFO: renamed from: d */
    private final boolean f1382d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC9262k f1383e;

    /* JADX INFO: renamed from: f */
    private final Function1 f1384f;

    public C0384e0(InterfaceC0418v0 constructor, List arguments, boolean z10, InterfaceC9262k memberScope, Function1 refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        this.f1380b = constructor;
        this.f1381c = arguments;
        this.f1382d = z10;
        this.f1383e = memberScope;
        this.f1384f = refinedTypeFactory;
        if (!(mo1249p() instanceof C0559g) || (mo1249p() instanceof C0565m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + mo1249p() + '\n' + mo1242L0());
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: J0 */
    public List mo1240J0() {
        return this.f1381c;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: K0 */
    public C0410r0 mo1241K0() {
        return C0410r0.f1427b.m1560k();
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: L0 */
    public InterfaceC0418v0 mo1242L0() {
        return this.f1380b;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return this.f1382d;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1262P0(boolean z10) {
        if (z10 == mo1243M0()) {
            return this;
        }
        return z10 ? new C0378b0(this) : new C0374Z(this);
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C0386f0(this, newAttributes);
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) this.f1384f.invoke(kotlinTypeRefiner);
        return abstractC0382d0 == null ? this : abstractC0382d0;
    }

    @Override // p034C9.AbstractC0367S
    /* JADX INFO: renamed from: p */
    public InterfaceC9262k mo1249p() {
        return this.f1383e;
    }
}
