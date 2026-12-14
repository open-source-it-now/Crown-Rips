package io.sentry;

import io.sentry.transport.C7641e;
import io.sentry.transport.C7662z;
import io.sentry.transport.InterfaceC7652p;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7045a implements InterfaceC7488l0 {
    @Override // io.sentry.InterfaceC7488l0
    /* JADX INFO: renamed from: a */
    public InterfaceC7652p mo30828a(C7725w3 c7725w3, C6922B1 c6922b1) {
        AbstractC7706w.m33458c(c7725w3, "options is required");
        AbstractC7706w.m33458c(c6922b1, "requestDetails is required");
        return new C7641e(c7725w3, new C7662z(c7725w3), c7725w3.getTransportGate(), c6922b1);
    }
}
