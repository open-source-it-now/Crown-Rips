package io.sentry;

import io.sentry.util.AbstractC7668A;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.d4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7409d4 {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f29076a;

    public C7409d4(C7725w3 c7725w3) {
        this.f29076a = (C7725w3) AbstractC7706w.m33458c(c7725w3, "options are required");
    }

    /* JADX INFO: renamed from: b */
    private boolean m32088b(Double d10, Double d11) {
        return d10.doubleValue() >= d11.doubleValue();
    }

    /* JADX INFO: renamed from: a */
    public C7415e4 m32089a(C6932D1 c6932d1) {
        Double dM30288a = c6932d1.m30288a();
        C7415e4 c7415e4M30648l = c6932d1.m30289b().m30648l();
        if (c7415e4M30648l != null) {
            return AbstractC7668A.m33327a(c7415e4M30648l);
        }
        this.f29076a.getProfilesSampler();
        Double profilesSampleRate = this.f29076a.getProfilesSampleRate();
        Boolean boolValueOf = Boolean.valueOf(profilesSampleRate != null && m32088b(profilesSampleRate, dM30288a));
        this.f29076a.getTracesSampler();
        C7415e4 c7415e4M32150z = c6932d1.m30289b().m32150z();
        if (c7415e4M32150z != null) {
            return AbstractC7668A.m33327a(c7415e4M32150z);
        }
        Double tracesSampleRate = this.f29076a.getTracesSampleRate();
        Double dValueOf = tracesSampleRate == null ? null : Double.valueOf(tracesSampleRate.doubleValue() / Math.pow(2.0d, this.f29076a.getBackpressureMonitor().mo31902a()));
        if (dValueOf != null) {
            return new C7415e4(Boolean.valueOf(m32088b(dValueOf, dM30288a)), dValueOf, dM30288a, boolValueOf, profilesSampleRate);
        }
        Boolean bool = Boolean.FALSE;
        return new C7415e4(bool, null, dM30288a, bool, null);
    }

    /* JADX INFO: renamed from: c */
    public boolean m32090c(double d10) {
        Double profileSessionSampleRate = this.f29076a.getProfileSessionSampleRate();
        return profileSessionSampleRate != null && m32088b(profileSessionSampleRate, Double.valueOf(d10));
    }
}
