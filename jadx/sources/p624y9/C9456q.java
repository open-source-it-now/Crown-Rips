package p624y9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1378T;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1374O;
import p449k9.C7918b;

/* JADX INFO: renamed from: y9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9456q implements InterfaceC9449j {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1374O f35415a;

    public C9456q(InterfaceC1374O packageFragmentProvider) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        this.f35415a = packageFragmentProvider;
    }

    @Override // p624y9.InterfaceC9449j
    /* JADX INFO: renamed from: a */
    public C9448i mo25763a(C7918b classId) {
        C9448i c9448iMo25763a;
        Intrinsics.checkNotNullParameter(classId, "classId");
        for (InterfaceC1373N interfaceC1373N : AbstractC1378T.m5191c(this.f35415a, classId.m34139f())) {
            if ((interfaceC1373N instanceof AbstractC9457r) && (c9448iMo25763a = ((AbstractC9457r) interfaceC1373N).mo40226E0().mo25763a(classId)) != null) {
                return c9448iMo25763a;
            }
        }
        return null;
    }
}
