package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: C9.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0345F {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0338B0 m1285b(AbstractC0345F abstractC0345F, InterfaceC1410m0 interfaceC1410m0, AbstractC0347G abstractC0347G, C0336A0 c0336a0, AbstractC0367S abstractC0367S, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i10 & 8) != 0) {
            abstractC0367S = c0336a0.m1258e(interfaceC1410m0, abstractC0347G);
        }
        return abstractC0345F.mo1286a(interfaceC1410m0, abstractC0347G, c0336a0, abstractC0367S);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC0338B0 mo1286a(InterfaceC1410m0 parameter, AbstractC0347G typeAttr, C0336A0 typeParameterUpperBoundEraser, AbstractC0367S erasedUpperBound) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Intrinsics.checkNotNullParameter(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.checkNotNullParameter(erasedUpperBound, "erasedUpperBound");
        return new C0342D0(EnumC0362N0.OUT_VARIANCE, erasedUpperBound);
    }
}
