package io.sentry.transport;

import io.sentry.util.AbstractC7706w;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* JADX INFO: renamed from: io.sentry.transport.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7657u extends Authenticator {

    /* JADX INFO: renamed from: a */
    private final String f29805a;

    /* JADX INFO: renamed from: b */
    private final String f29806b;

    C7657u(String str, String str2) {
        this.f29805a = (String) AbstractC7706w.m33458c(str, "user is required");
        this.f29806b = (String) AbstractC7706w.m33458c(str2, "password is required");
    }

    @Override // java.net.Authenticator
    protected PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() == Authenticator.RequestorType.PROXY) {
            return new PasswordAuthentication(this.f29805a, this.f29806b.toCharArray());
        }
        return null;
    }
}
