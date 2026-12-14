package p347c9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0335A;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0358L0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.InterfaceC0376a0;
import p094H9.AbstractC0889d;
import p462l8.C8206k;

/* JADX INFO: renamed from: c9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4132j extends AbstractC0335A implements InterfaceC0376a0 {

    /* JADX INFO: renamed from: b */
    private final AbstractC0382d0 f16871b;

    public C4132j(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f16871b = delegate;
    }

    /* JADX INFO: renamed from: X0 */
    private final AbstractC0382d0 m18648X0(AbstractC0382d0 abstractC0382d0) {
        AbstractC0382d0 abstractC0382d0Mo1262P0 = abstractC0382d0.mo1262P0(false);
        return !AbstractC0889d.m3428y(abstractC0382d0) ? abstractC0382d0Mo1262P0 : new C4132j(abstractC0382d0Mo1262P0);
    }

    @Override // p034C9.AbstractC0335A, p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return false;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1262P0(boolean z10) {
        return z10 ? mo1246U0().mo1262P0(true) : this;
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: U0 */
    protected AbstractC0382d0 mo1246U0() {
        return this.f16871b;
    }

    @Override // p034C9.AbstractC0382d0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C4132j mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C4132j(mo1246U0().mo1263R0(newAttributes));
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C4132j mo1248W0(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C4132j(delegate);
    }

    @Override // p034C9.InterfaceC0419w
    /* JADX INFO: renamed from: x */
    public AbstractC0367S mo1338x(AbstractC0367S replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = replacement.mo1379O0();
        if (!AbstractC0889d.m3428y(abstractC0360M0Mo1379O0) && !AbstractC0354J0.m1351l(abstractC0360M0Mo1379O0)) {
            return abstractC0360M0Mo1379O0;
        }
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0382d0) {
            return m18648X0((AbstractC0382d0) abstractC0360M0Mo1379O0);
        }
        if (!(abstractC0360M0Mo1379O0 instanceof AbstractC0351I)) {
            throw new C8206k();
        }
        AbstractC0351I abstractC0351I = (AbstractC0351I) abstractC0360M0Mo1379O0;
        return AbstractC0358L0.m1376d(C0370V.m1406e(m18648X0(abstractC0351I.m1332T0()), m18648X0(abstractC0351I.m1333U0())), AbstractC0358L0.m1373a(abstractC0360M0Mo1379O0));
    }

    @Override // p034C9.InterfaceC0419w
    /* JADX INFO: renamed from: y0 */
    public boolean mo1339y0() {
        return true;
    }
}
