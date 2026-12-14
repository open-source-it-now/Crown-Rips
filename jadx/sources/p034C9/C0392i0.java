package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p105I8.AbstractC0989i;

/* JADX INFO: renamed from: C9.i0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0392i0 extends AbstractC0340C0 {

    /* JADX INFO: renamed from: a */
    private final AbstractC0367S f1398a;

    public C0392i0(AbstractC0989i kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "kotlinBuiltIns");
        AbstractC0382d0 abstractC0382d0M3764J = kotlinBuiltIns.m3764J();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3764J, "getNullableAnyType(...)");
        this.f1398a = abstractC0382d0M3764J;
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: a */
    public InterfaceC0338B0 mo1266a(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: b */
    public EnumC0362N0 mo1267b() {
        return EnumC0362N0.OUT_VARIANCE;
    }

    @Override // p034C9.InterfaceC0338B0
    /* JADX INFO: renamed from: c */
    public boolean mo1268c() {
        return true;
    }

    @Override // p034C9.InterfaceC0338B0
    public AbstractC0367S getType() {
        return this.f1398a;
    }
}
