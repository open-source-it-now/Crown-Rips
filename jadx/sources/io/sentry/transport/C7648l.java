package io.sentry.transport;

import java.net.Authenticator;

/* JADX INFO: renamed from: io.sentry.transport.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7648l {

    /* JADX INFO: renamed from: a */
    private static final C7648l f29795a = new C7648l();

    private C7648l() {
    }

    /* JADX INFO: renamed from: a */
    public static C7648l m33292a() {
        return f29795a;
    }

    /* JADX INFO: renamed from: b */
    public void m33293b(Authenticator authenticator) {
        Authenticator.setDefault(authenticator);
    }
}
