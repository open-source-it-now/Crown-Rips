package p525q9;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1367H;

/* JADX INFO: renamed from: q9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8809b extends AbstractC8814g {

    /* JADX INFO: renamed from: b */
    private final Function1 f32982b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8809b(List value, Function1 computeType) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(computeType, "computeType");
        this.f32982b = computeType;
    }

    @Override // p525q9.AbstractC8814g
    /* JADX INFO: renamed from: a */
    public AbstractC0367S mo37692a(InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC0367S abstractC0367S = (AbstractC0367S) this.f32982b.invoke(module);
        if (!AbstractC0989i.m3729d0(abstractC0367S) && !AbstractC0989i.m3746r0(abstractC0367S)) {
            AbstractC0989i.m3718E0(abstractC0367S);
        }
        return abstractC0367S;
    }
}
