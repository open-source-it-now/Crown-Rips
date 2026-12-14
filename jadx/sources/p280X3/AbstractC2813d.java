package p280X3;

import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: X3.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2813d implements InterfaceC2818i {
    @Override // p280X3.InterfaceC2818i
    /* JADX INFO: renamed from: b */
    public final void mo10995b(Object obj, InterfaceC2820k responder) {
        Intrinsics.checkNotNullParameter(responder, "responder");
        responder.mo11008b("Request is not supported");
        AbstractC1026a.m3959j(C2812c.class.getSimpleName(), "Request is not supported");
    }
}
