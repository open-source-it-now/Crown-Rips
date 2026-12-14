package io.sentry;

import io.sentry.util.AbstractC7706w;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.B1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6922B1 {

    /* JADX INFO: renamed from: a */
    private final URL f27492a;

    /* JADX INFO: renamed from: b */
    private final Map f27493b;

    public C6922B1(String str, Map map) {
        AbstractC7706w.m33458c(str, "url is required");
        AbstractC7706w.m33458c(map, "headers is required");
        try {
            this.f27492a = URI.create(str).toURL();
            this.f27493b = map;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m30252a() {
        return this.f27493b;
    }

    /* JADX INFO: renamed from: b */
    public URL m30253b() {
        return this.f27492a;
    }
}
