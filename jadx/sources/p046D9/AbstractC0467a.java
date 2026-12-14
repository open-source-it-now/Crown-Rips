package p046D9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.C0416u0;

/* JADX INFO: renamed from: D9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0467a {
    /* JADX INFO: renamed from: a */
    public static final C0416u0 m1778a(boolean z10, boolean z11, InterfaceC0468b typeSystemContext, AbstractC0472f kotlinTypePreparator, AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C0416u0(z10, z11, false, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C0416u0 m1779b(boolean z10, boolean z11, InterfaceC0468b interfaceC0468b, AbstractC0472f abstractC0472f, AbstractC0473g abstractC0473g, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            interfaceC0468b = C0485s.f1585a;
        }
        if ((i10 & 8) != 0) {
            abstractC0472f = AbstractC0472f.a.f1559a;
        }
        if ((i10 & 16) != 0) {
            abstractC0473g = AbstractC0473g.a.f1560a;
        }
        return m1778a(z10, z11, interfaceC0468b, abstractC0472f, abstractC0473g);
    }
}
