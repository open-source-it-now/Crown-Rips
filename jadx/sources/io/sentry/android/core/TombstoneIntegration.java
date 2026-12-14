package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.AbstractC7487l;
import io.sentry.C7023V2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.cache.C7129f;
import io.sentry.android.core.internal.tombstone.C7158a;
import io.sentry.hints.AbstractC7443d;
import io.sentry.hints.InterfaceC7442c;
import io.sentry.hints.InterfaceC7449j;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7649m;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import java.io.Closeable;
import java.io.InputStream;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class TombstoneIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private final Context f28047a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7651o f28048b;

    /* JADX INFO: renamed from: c */
    private SentryAndroidOptions f28049c;

    /* JADX INFO: renamed from: io.sentry.android.core.TombstoneIntegration$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C7104b implements RunnableC7131d0.a {

        /* JADX INFO: renamed from: a */
        private final SentryAndroidOptions f28052a;

        public C7104b(SentryAndroidOptions sentryAndroidOptions) {
            this.f28052a = sentryAndroidOptions;
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: a */
        public int mo30900a() {
            return 5;
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: b */
        public Long mo30901b() {
            return C7129f.m31123T(this.f28052a);
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: c */
        public String mo30902c() {
            return "Tombstone";
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: d */
        public boolean mo30903d() {
            return this.f28052a.isReportHistoricalTombstones();
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: e */
        public RunnableC7131d0.b mo30904e(ApplicationExitInfo applicationExitInfo, boolean z10) {
            try {
                InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                if (traceInputStream == null) {
                    this.f28052a.getLogger().mo30530c(EnumC7422f3.WARNING, "No tombstone InputStream available for ApplicationExitInfo from %s", DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(applicationExitInfo.getTimestamp())));
                    return null;
                }
                C7158a c7158a = new C7158a(traceInputStream);
                try {
                    C7023V2 c7023v2M31221p = c7158a.m31221p();
                    c7158a.close();
                    long timestamp = applicationExitInfo.getTimestamp();
                    c7023v2M31221p.m30764G0(AbstractC7487l.m32408e(timestamp));
                    C7103a c7103a = new C7103a(this.f28052a.getFlushTimeoutMillis(), this.f28052a.getLogger(), timestamp, z10);
                    return new RunnableC7131d0.b(c7023v2M31221p, AbstractC7689l.m33394c(c7103a), c7103a);
                } catch (Throwable th) {
                    try {
                        c7158a.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                this.f28052a.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to parse tombstone from %s: %s", DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(applicationExitInfo.getTimestamp())), th3.getMessage());
                return null;
            }
        }
    }

    public TombstoneIntegration(Context context) {
        this(context, C7649m.m33294b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f28049c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "TombstoneIntegration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f28049c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "TombstoneIntegration enabled: %s", Boolean.valueOf(this.f28049c.isTombstoneEnabled()));
        if (this.f28049c.isTombstoneEnabled()) {
            if (this.f28049c.getCacheDirPath() == null) {
                this.f28049c.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, unable to process Tombstones", new Object[0]);
                return;
            }
            try {
                InterfaceC7405d0 executorService = c7725w3.getExecutorService();
                Context context = this.f28047a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f28049c;
                executorService.submit(new RunnableC7131d0(context, interfaceC7046a0, sentryAndroidOptions2, this.f28048b, new C7104b(sentryAndroidOptions2)));
            } catch (Throwable th) {
                c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to start tombstone processor.", th);
            }
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "TombstoneIntegration installed.", new Object[0]);
            AbstractC7691n.m33412a("Tombstone");
        }
    }

    TombstoneIntegration(Context context, InterfaceC7651o interfaceC7651o) {
        this.f28047a = AbstractC7205k0.m31348g(context);
        this.f28048b = interfaceC7651o;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.TombstoneIntegration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C7103a extends AbstractC7443d implements InterfaceC7442c, InterfaceC7449j {

        /* JADX INFO: renamed from: d */
        private final long f28050d;

        /* JADX INFO: renamed from: e */
        private final boolean f28051e;

        public C7103a(long j10, ILogger iLogger, long j11, boolean z10) {
            super(j10, iLogger);
            this.f28050d = j11;
            this.f28051e = z10;
        }

        @Override // io.sentry.hints.InterfaceC7449j
        /* JADX INFO: renamed from: a */
        public Long mo31036a() {
            return Long.valueOf(this.f28050d);
        }

        @Override // io.sentry.hints.InterfaceC7442c
        /* JADX INFO: renamed from: b */
        public boolean mo30897b() {
            return this.f28051e;
        }

        @Override // io.sentry.hints.InterfaceC7445f
        /* JADX INFO: renamed from: f */
        public boolean mo30744f(C7574x c7574x) {
            return true;
        }

        @Override // io.sentry.hints.InterfaceC7445f
        /* JADX INFO: renamed from: h */
        public void mo30745h(C7574x c7574x) {
        }
    }
}
