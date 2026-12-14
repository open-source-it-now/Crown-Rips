package io.sentry.util;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;

/* JADX INFO: renamed from: io.sentry.util.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7699s {
    /* JADX INFO: renamed from: c */
    public boolean m33424c(String str, ILogger iLogger) {
        return m33428g(str, iLogger) != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m33425d(String str, C7725w3 c7725w3) {
        return m33424c(str, c7725w3 != null ? c7725w3.getLogger() : null);
    }

    /* JADX INFO: renamed from: e */
    public C7694p m33426e(final String str, final ILogger iLogger) {
        return new C7694p(new C7694p.a() { // from class: io.sentry.util.r
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return Boolean.valueOf(this.f29845a.m33424c(str, iLogger));
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public C7694p m33427f(final String str, final C7725w3 c7725w3) {
        return new C7694p(new C7694p.a() { // from class: io.sentry.util.q
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return Boolean.valueOf(this.f29842a.m33425d(str, c7725w3));
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public Class m33428g(String str, ILogger iLogger) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30530c(EnumC7422f3.INFO, "Class not available: " + str, new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e10) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed to load (UnsatisfiedLinkError) " + str, e10);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed to initialize " + str, th);
            return null;
        }
    }
}
