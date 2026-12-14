package io.sentry.android.core;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import io.sentry.AbstractC7487l;
import io.sentry.C6950H;
import io.sentry.C7023V2;
import io.sentry.C7346b;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7527p0;
import io.sentry.android.core.cache.C7129f;
import io.sentry.android.core.internal.threaddump.C7156b;
import io.sentry.android.core.internal.threaddump.C7157c;
import io.sentry.hints.AbstractC7443d;
import io.sentry.hints.InterfaceC7440a;
import io.sentry.hints.InterfaceC7442c;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7560m;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7649m;
import io.sentry.transport.InterfaceC7651o;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class AnrV2Integration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private final Context f27867a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7651o f27868b;

    /* JADX INFO: renamed from: c */
    private SentryAndroidOptions f27869c;

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C7055b implements RunnableC7131d0.a {

        /* JADX INFO: renamed from: a */
        private final SentryAndroidOptions f27873a;

        C7055b(SentryAndroidOptions sentryAndroidOptions) {
            this.f27873a = sentryAndroidOptions;
        }

        /* JADX INFO: renamed from: f */
        private byte[] m30898f(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                while (true) {
                    int i10 = inputStream.read(bArr, 0, UserVerificationMethods.USER_VERIFY_ALL);
                    if (i10 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: g */
        private C7056c m30899g(ApplicationExitInfo applicationExitInfo, boolean z10) {
            try {
                InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
                try {
                    if (traceInputStream == null) {
                        C7056c c7056c = new C7056c(C7056c.a.NO_DUMP);
                        if (traceInputStream == null) {
                            return c7056c;
                        }
                        traceInputStream.close();
                        return c7056c;
                    }
                    byte[] bArrM30898f = m30898f(traceInputStream);
                    traceInputStream.close();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArrM30898f)));
                        try {
                            C7156b c7156bM31201c = C7156b.m31201c(bufferedReader);
                            C7157c c7157c = new C7157c(this.f27873a, z10);
                            c7157c.m31214h(c7156bM31201c);
                            List listM31213e = c7157c.m31213e();
                            List listM31212b = c7157c.m31212b();
                            if (listM31213e.isEmpty()) {
                                C7056c c7056c2 = new C7056c(C7056c.a.NO_DUMP);
                                bufferedReader.close();
                                return c7056c2;
                            }
                            C7056c c7056c3 = new C7056c(C7056c.a.DUMP, bArrM30898f, listM31213e, listM31212b);
                            bufferedReader.close();
                            return c7056c3;
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        this.f27873a.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to parse ANR thread dump", th3);
                        return new C7056c(C7056c.a.ERROR, bArrM30898f);
                    }
                } catch (Throwable th4) {
                    if (traceInputStream != null) {
                        try {
                            traceInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                this.f27873a.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to read ANR thread dump", th6);
                return new C7056c(C7056c.a.NO_DUMP);
            }
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: a */
        public int mo30900a() {
            return 6;
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: b */
        public Long mo30901b() {
            return C7129f.m31121R(this.f27873a);
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: c */
        public String mo30902c() {
            return "ANR";
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: d */
        public boolean mo30903d() {
            return this.f27873a.isReportHistoricalAnrs();
        }

        @Override // io.sentry.android.core.RunnableC7131d0.a
        /* JADX INFO: renamed from: e */
        public RunnableC7131d0.b mo30904e(ApplicationExitInfo applicationExitInfo, boolean z10) {
            byte[] bArr;
            long timestamp = applicationExitInfo.getTimestamp();
            boolean z11 = applicationExitInfo.getImportance() != 100;
            C7056c c7056cM30899g = m30899g(applicationExitInfo, z11);
            if (c7056cM30899g.f27874a == C7056c.a.NO_DUMP) {
                this.f27873a.getLogger().mo30530c(EnumC7422f3.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
                return null;
            }
            C7054a c7054a = new C7054a(this.f27873a.getFlushTimeoutMillis(), this.f27873a.getLogger(), timestamp, z10, z11);
            C6950H c6950hM33394c = AbstractC7689l.m33394c(c7054a);
            C7023V2 c7023v2 = new C7023V2();
            C7056c.a aVar = c7056cM30899g.f27874a;
            if (aVar == C7056c.a.ERROR) {
                C7560m c7560m = new C7560m();
                c7560m.m32855f("Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.");
                c7023v2.m30761D0(c7560m);
            } else if (aVar == C7056c.a.DUMP) {
                c7023v2.m30763F0(c7056cM30899g.f27876c);
                if (c7056cM30899g.f27877d != null) {
                    C7551d c7551d = new C7551d();
                    c7551d.m32720e(c7056cM30899g.f27877d);
                    c7023v2.m32366T(c7551d);
                }
            }
            c7023v2.m30760C0(EnumC7422f3.FATAL);
            c7023v2.m30764G0(AbstractC7487l.m32408e(timestamp));
            if (this.f27873a.isAttachAnrThreadDump() && (bArr = c7056cM30899g.f27875b) != null) {
                c6950hM33394c.m30450n(C7346b.m31887b(bArr));
            }
            return new RunnableC7131d0.b(c7023v2, c6950hM33394c, c7054a);
        }
    }

    public AnrV2Integration(Context context) {
        this(context, C7649m.m33294b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f27869c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27869c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f27869c.isAnrEnabled()));
        if (this.f27869c.getCacheDirPath() == null) {
            this.f27869c.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f27869c.isAnrEnabled()) {
            try {
                InterfaceC7405d0 executorService = c7725w3.getExecutorService();
                Context context = this.f27867a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f27869c;
                executorService.submit(new RunnableC7131d0(context, interfaceC7046a0, sentryAndroidOptions2, this.f27868b, new C7055b(sentryAndroidOptions2)));
            } catch (Throwable th) {
                c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to start ANR processor.", th);
            }
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "AnrV2Integration installed.", new Object[0]);
            AbstractC7691n.m33412a("AnrV2");
        }
    }

    AnrV2Integration(Context context, InterfaceC7651o interfaceC7651o) {
        this.f27867a = AbstractC7205k0.m31348g(context);
        this.f27868b = interfaceC7651o;
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7056c {

        /* JADX INFO: renamed from: a */
        final a f27874a;

        /* JADX INFO: renamed from: b */
        final byte[] f27875b;

        /* JADX INFO: renamed from: c */
        final List f27876c;

        /* JADX INFO: renamed from: d */
        final List f27877d;

        /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        enum a {
            DUMP,
            NO_DUMP,
            ERROR
        }

        C7056c(a aVar) {
            this.f27874a = aVar;
            this.f27875b = null;
            this.f27876c = null;
            this.f27877d = null;
        }

        C7056c(a aVar, byte[] bArr) {
            this.f27874a = aVar;
            this.f27875b = bArr;
            this.f27876c = null;
            this.f27877d = null;
        }

        C7056c(a aVar, byte[] bArr, List list, List list2) {
            this.f27874a = aVar;
            this.f27875b = bArr;
            this.f27876c = list;
            this.f27877d = list2;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.AnrV2Integration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C7054a extends AbstractC7443d implements InterfaceC7442c, InterfaceC7440a {

        /* JADX INFO: renamed from: d */
        private final long f27870d;

        /* JADX INFO: renamed from: e */
        private final boolean f27871e;

        /* JADX INFO: renamed from: f */
        private final boolean f27872f;

        public C7054a(long j10, ILogger iLogger, long j11, boolean z10, boolean z11) {
            super(j10, iLogger);
            this.f27870d = j11;
            this.f27871e = z10;
            this.f27872f = z11;
        }

        @Override // io.sentry.hints.InterfaceC7440a
        /* JADX INFO: renamed from: a */
        public Long mo30894a() {
            return Long.valueOf(this.f27870d);
        }

        @Override // io.sentry.hints.InterfaceC7442c
        /* JADX INFO: renamed from: b */
        public boolean mo30897b() {
            return this.f27871e;
        }

        @Override // io.sentry.hints.InterfaceC7440a
        /* JADX INFO: renamed from: d */
        public boolean mo30895d() {
            return false;
        }

        @Override // io.sentry.hints.InterfaceC7445f
        /* JADX INFO: renamed from: f */
        public boolean mo30744f(C7574x c7574x) {
            return true;
        }

        @Override // io.sentry.hints.InterfaceC7440a
        /* JADX INFO: renamed from: g */
        public String mo30896g() {
            return this.f27872f ? "anr_background" : "anr_foreground";
        }

        @Override // io.sentry.hints.InterfaceC7445f
        /* JADX INFO: renamed from: h */
        public void mo30745h(C7574x c7574x) {
        }
    }
}
