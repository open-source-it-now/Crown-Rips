package io.sentry.clientreport;

import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.clientreport.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7388d {

    /* JADX INFO: renamed from: a */
    private final String f29039a;

    /* JADX INFO: renamed from: b */
    private final String f29040b;

    C7388d(String str, String str2) {
        this.f29039a = str;
        this.f29040b = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m32016a() {
        return this.f29040b;
    }

    /* JADX INFO: renamed from: b */
    public String m32017b() {
        return this.f29039a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7388d)) {
            return false;
        }
        C7388d c7388d = (C7388d) obj;
        return AbstractC7706w.m33456a(m32017b(), c7388d.m32017b()) && AbstractC7706w.m33456a(m32016a(), c7388d.m32016a());
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(m32017b(), m32016a());
    }
}
