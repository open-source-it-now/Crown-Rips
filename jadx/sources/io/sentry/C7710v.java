package io.sentry;

import io.sentry.util.AbstractC7706w;
import java.net.URI;

/* JADX INFO: renamed from: io.sentry.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7710v {

    /* JADX INFO: renamed from: a */
    private final String f29861a;

    /* JADX INFO: renamed from: b */
    private final String f29862b;

    /* JADX INFO: renamed from: c */
    private final String f29863c;

    /* JADX INFO: renamed from: d */
    private final String f29864d;

    /* JADX INFO: renamed from: e */
    private final URI f29865e;

    C7710v(String str) {
        try {
            AbstractC7706w.m33458c(str, "The DSN is required.");
            URI uriNormalize = new URI(str).normalize();
            String scheme = uriNormalize.getScheme();
            if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                throw new IllegalArgumentException("Invalid DSN scheme: " + scheme);
            }
            String userInfo = uriNormalize.getUserInfo();
            if (userInfo == null || userInfo.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            String[] strArrSplit = userInfo.split(":", -1);
            String str2 = strArrSplit[0];
            this.f29864d = str2;
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            this.f29863c = strArrSplit.length > 1 ? strArrSplit[1] : null;
            String path = uriNormalize.getPath();
            path = path.endsWith("/") ? path.substring(0, path.length() - 1) : path;
            int iLastIndexOf = path.lastIndexOf("/") + 1;
            String strSubstring = path.substring(0, iLastIndexOf);
            if (!strSubstring.endsWith("/")) {
                strSubstring = strSubstring + "/";
            }
            this.f29862b = strSubstring;
            String strSubstring2 = path.substring(iLastIndexOf);
            this.f29861a = strSubstring2;
            if (strSubstring2.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            String str3 = strSubstring;
            this.f29865e = new URI(scheme, null, uriNormalize.getHost(), uriNormalize.getPort(), str3 + "api/" + strSubstring2, null, null);
        } catch (Throwable th) {
            throw new IllegalArgumentException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m33468a() {
        return this.f29864d;
    }

    /* JADX INFO: renamed from: b */
    public String m33469b() {
        return this.f29863c;
    }

    /* JADX INFO: renamed from: c */
    URI m33470c() {
        return this.f29865e;
    }
}
