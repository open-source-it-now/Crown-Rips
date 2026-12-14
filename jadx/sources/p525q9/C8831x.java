package p525q9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8831x extends AbstractC8814g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8831x(String value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 mo37692a(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC0382d0 abstractC0382d0M3774X = module.mo2265o().m3774X();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3774X, "getStringType(...)");
        return abstractC0382d0M3774X;
    }

    @Override // p525q9.AbstractC8814g
    public String toString() {
        return '\"' + ((String) mo37702b()) + '\"';
    }
}
