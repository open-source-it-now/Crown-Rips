package io.sentry;

import io.sentry.util.AbstractC7706w;
import java.net.URI;
import java.util.HashMap;

/* JADX INFO: renamed from: io.sentry.C1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6927C1 {

    /* JADX INFO: renamed from: a */
    private final C7710v f27500a;

    /* JADX INFO: renamed from: b */
    private final String f27501b;

    public C6927C1(C7725w3 c7725w3) {
        AbstractC7706w.m33458c(c7725w3, "options is required");
        this.f27500a = c7725w3.retrieveParsedDsn();
        this.f27501b = c7725w3.getSentryClientName();
    }

    /* JADX INFO: renamed from: a */
    public C6922B1 m30269a() {
        String str;
        URI uriM33470c = this.f27500a.m33470c();
        String string = uriM33470c.resolve(uriM33470c.getPath() + "/envelope/").toString();
        String strM33468a = this.f27500a.m33468a();
        String strM33469b = this.f27500a.m33469b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Sentry sentry_version=7,sentry_client=");
        sb2.append(this.f27501b);
        sb2.append(",sentry_key=");
        sb2.append(strM33468a);
        if (strM33469b == null || strM33469b.length() <= 0) {
            str = "";
        } else {
            str = ",sentry_secret=" + strM33469b;
        }
        sb2.append(str);
        String string2 = sb2.toString();
        HashMap map = new HashMap();
        map.put("User-Agent", this.f27501b);
        map.put("X-Sentry-Auth", string2);
        return new C6922B1(string, map);
    }
}
