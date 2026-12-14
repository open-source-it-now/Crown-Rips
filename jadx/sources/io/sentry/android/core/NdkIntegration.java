package io.sentry.android.core;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7527p0;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class NdkIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private final Class f27957a;

    /* JADX INFO: renamed from: b */
    private SentryAndroidOptions f27958b;

    public NdkIntegration(Class cls) {
        this.f27957a = cls;
    }

    /* JADX INFO: renamed from: c */
    private void m30996c(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f27958b;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class cls = this.f27957a;
        try {
            if (cls != null) {
                cls.getMethod("close", null).invoke(null, null);
                this.f27958b.getLogger().mo30530c(EnumC7422f3.DEBUG, "NdkIntegration removed.", new Object[0]);
            }
        } catch (NoSuchMethodException e10) {
            this.f27958b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to invoke the SentryNdk.close method.", e10);
        } catch (Throwable th) {
            this.f27958b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to close SentryNdk.", th);
        } finally {
            m30996c(this.f27958b);
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public final void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27958b = sentryAndroidOptions;
        boolean zIsEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f27958b.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "NdkIntegration enabled: %s", Boolean.valueOf(zIsEnableNdk));
        if (!zIsEnableNdk || this.f27957a == null) {
            m30996c(this.f27958b);
            return;
        }
        if (this.f27958b.getCacheDirPath() == null) {
            this.f27958b.getLogger().mo30530c(EnumC7422f3.ERROR, "No cache dir path is defined in options.", new Object[0]);
            m30996c(this.f27958b);
            return;
        }
        try {
            this.f27957a.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f27958b);
            this.f27958b.getLogger().mo30530c(enumC7422f3, "NdkIntegration installed.", new Object[0]);
            AbstractC7691n.m33412a("Ndk");
        } catch (NoSuchMethodException e10) {
            m30996c(this.f27958b);
            this.f27958b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to invoke the SentryNdk.init method.", e10);
        } catch (Throwable th) {
            m30996c(this.f27958b);
            this.f27958b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to initialize SentryNdk.", th);
        }
    }
}
