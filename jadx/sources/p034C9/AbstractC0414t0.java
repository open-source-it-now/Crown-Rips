package p034C9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C9.t0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0414t0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0419w m1568a(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Object objMo1379O0 = abstractC0367S.mo1379O0();
        InterfaceC0419w interfaceC0419w = objMo1379O0 instanceof InterfaceC0419w ? (InterfaceC0419w) objMo1379O0 : null;
        if (interfaceC0419w == null || !interfaceC0419w.mo1339y0()) {
            return null;
        }
        return interfaceC0419w;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m1569b(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Object objMo1379O0 = abstractC0367S.mo1379O0();
        InterfaceC0419w interfaceC0419w = objMo1379O0 instanceof InterfaceC0419w ? (InterfaceC0419w) objMo1379O0 : null;
        if (interfaceC0419w != null) {
            return interfaceC0419w.mo1339y0();
        }
        return false;
    }
}
