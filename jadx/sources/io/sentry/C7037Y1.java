package io.sentry;

import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.Y1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7037Y1 implements InterfaceC7027W1 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7016U1 f27802a;

    public C7037Y1(InterfaceC7016U1 interfaceC7016U1) {
        this.f27802a = (InterfaceC7016U1) AbstractC7706w.m33458c(interfaceC7016U1, "SendFireAndForgetDirPath is required");
    }

    @Override // io.sentry.InterfaceC7027W1
    /* JADX INFO: renamed from: c */
    public InterfaceC7011T1 mo30788c(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        AbstractC7706w.m33458c(c7725w3, "SentryOptions is required");
        String strMo30735a = this.f27802a.mo30735a();
        if (strMo30735a != null && m30789d(strMo30735a, c7725w3.getLogger())) {
            return m30787a(new C7522o1(interfaceC7046a0, c7725w3.getEnvelopeReader(), c7725w3.getSerializer(), c7725w3.getLogger(), c7725w3.getFlushTimeoutMillis(), c7725w3.getMaxQueueSize()), strMo30735a, c7725w3.getLogger());
        }
        c7725w3.getLogger().mo30530c(EnumC7422f3.ERROR, "No outbox dir path is defined in options.", new Object[0]);
        return null;
    }
}
