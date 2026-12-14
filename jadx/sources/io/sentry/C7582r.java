package io.sentry;

import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7582r implements ILogger {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f29585a;

    /* JADX INFO: renamed from: b */
    private final ILogger f29586b;

    public C7582r(C7725w3 c7725w3, ILogger iLogger) {
        this.f29585a = (C7725w3) AbstractC7706w.m33458c(c7725w3, "SentryOptions is required.");
        this.f29586b = iLogger;
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: a */
    public void mo30528a(EnumC7422f3 enumC7422f3, Throwable th, String str, Object... objArr) {
        if (this.f29586b == null || !mo30531d(enumC7422f3)) {
            return;
        }
        this.f29586b.mo30528a(enumC7422f3, th, str, objArr);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: b */
    public void mo30529b(EnumC7422f3 enumC7422f3, String str, Throwable th) {
        if (this.f29586b == null || !mo30531d(enumC7422f3)) {
            return;
        }
        this.f29586b.mo30529b(enumC7422f3, str, th);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: c */
    public void mo30530c(EnumC7422f3 enumC7422f3, String str, Object... objArr) {
        if (this.f29586b == null || !mo30531d(enumC7422f3)) {
            return;
        }
        this.f29586b.mo30530c(enumC7422f3, str, objArr);
    }

    @Override // io.sentry.ILogger
    /* JADX INFO: renamed from: d */
    public boolean mo30531d(EnumC7422f3 enumC7422f3) {
        return enumC7422f3 != null && this.f29585a.isDebug() && enumC7422f3.ordinal() >= this.f29585a.getDiagnosticLevel().ordinal();
    }
}
