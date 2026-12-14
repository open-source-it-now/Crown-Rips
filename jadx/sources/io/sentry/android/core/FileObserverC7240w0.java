package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.C6950H;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6995Q;
import io.sentry.hints.InterfaceC7441b;
import io.sentry.hints.InterfaceC7444e;
import io.sentry.hints.InterfaceC7448i;
import io.sentry.hints.InterfaceC7450k;
import io.sentry.hints.InterfaceC7451l;
import io.sentry.hints.InterfaceC7456q;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.w0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class FileObserverC7240w0 extends FileObserver {

    /* JADX INFO: renamed from: a */
    private final String f28471a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6995Q f28472b;

    /* JADX INFO: renamed from: c */
    private final ILogger f28473c;

    /* JADX INFO: renamed from: d */
    private final long f28474d;

    /* JADX INFO: renamed from: io.sentry.android.core.w0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements InterfaceC7444e, InterfaceC7451l, InterfaceC7456q, InterfaceC7448i, InterfaceC7441b, InterfaceC7450k {

        /* JADX INFO: renamed from: a */
        boolean f28475a;

        /* JADX INFO: renamed from: b */
        boolean f28476b;

        /* JADX INFO: renamed from: c */
        private CountDownLatch f28477c;

        /* JADX INFO: renamed from: d */
        private final long f28478d;

        /* JADX INFO: renamed from: e */
        private final ILogger f28479e;

        public a(long j10, ILogger iLogger) {
            reset();
            this.f28478d = j10;
            this.f28479e = (ILogger) AbstractC7706w.m33458c(iLogger, "ILogger is required.");
        }

        @Override // io.sentry.hints.InterfaceC7451l
        /* JADX INFO: renamed from: a */
        public boolean mo31481a() {
            return this.f28475a;
        }

        @Override // io.sentry.hints.InterfaceC7456q
        /* JADX INFO: renamed from: b */
        public void mo31482b(boolean z10) {
            this.f28476b = z10;
            this.f28477c.countDown();
        }

        @Override // io.sentry.hints.InterfaceC7451l
        /* JADX INFO: renamed from: c */
        public void mo31483c(boolean z10) {
            this.f28475a = z10;
        }

        @Override // io.sentry.hints.InterfaceC7448i
        /* JADX INFO: renamed from: e */
        public boolean mo31484e() {
            try {
                return this.f28477c.await(this.f28478d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                this.f28479e.mo30529b(EnumC7422f3.ERROR, "Exception while awaiting on lock.", e10);
                return false;
            }
        }

        @Override // io.sentry.hints.InterfaceC7456q
        /* JADX INFO: renamed from: f */
        public boolean mo31485f() {
            return this.f28476b;
        }

        @Override // io.sentry.hints.InterfaceC7450k
        public void reset() {
            this.f28477c = new CountDownLatch(1);
            this.f28475a = false;
            this.f28476b = false;
        }
    }

    FileObserverC7240w0(String str, InterfaceC6995Q interfaceC6995Q, ILogger iLogger, long j10) {
        super(str);
        this.f28471a = str;
        this.f28472b = (InterfaceC6995Q) AbstractC7706w.m33458c(interfaceC6995Q, "Envelope sender is required.");
        this.f28473c = (ILogger) AbstractC7706w.m33458c(iLogger, "Logger is required.");
        this.f28474d = j10;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i10, String str) {
        if (str == null || i10 != 8) {
            return;
        }
        this.f28473c.mo30530c(EnumC7422f3.DEBUG, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", Integer.valueOf(i10), this.f28471a, str);
        C6950H c6950hM33394c = AbstractC7689l.m33394c(new a(this.f28474d, this.f28473c));
        this.f28472b.mo30248a(this.f28471a + File.separator + str, c6950hM33394c);
    }
}
