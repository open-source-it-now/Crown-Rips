package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p010A9.AbstractC0084w;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1367H;
import p177O8.AbstractC1844H;
import p449k9.C7919c;
import p449k9.C7922f;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: y9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9457r extends AbstractC1844H {

    /* JADX INFO: renamed from: i */
    private final InterfaceC0205n f35416i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9457r(C7919c fqName, InterfaceC0205n storageManager, InterfaceC1367H module) {
        super(module, fqName);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f35416i = storageManager;
    }

    /* JADX INFO: renamed from: E0 */
    public abstract InterfaceC9449j mo40226E0();

    /* JADX INFO: renamed from: I0 */
    public boolean m40227I0(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC9262k interfaceC9262kMo4761p = mo4761p();
        return (interfaceC9262kMo4761p instanceof AbstractC0084w) && ((AbstractC0084w) interfaceC9262kMo4761p).m297t().contains(name);
    }

    /* JADX INFO: renamed from: J0 */
    public abstract void mo40228J0(C9453n c9453n);
}
