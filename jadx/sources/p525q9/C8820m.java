package p525q9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8820m extends AbstractC8814g {
    public C8820m(float f10) {
        super(Float.valueOf(f10));
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 mo37692a(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC0382d0 abstractC0382d0M3756C = module.mo2265o().m3756C();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3756C, "getFloatType(...)");
        return abstractC0382d0M3756C;
    }

    @Override // p525q9.AbstractC8814g
    public String toString() {
        return ((Number) mo37702b()).floatValue() + ".toFloat()";
    }
}
