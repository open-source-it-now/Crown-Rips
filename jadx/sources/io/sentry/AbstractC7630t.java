package io.sentry;

import io.sentry.hints.InterfaceC7444e;
import io.sentry.hints.InterfaceC7446g;
import io.sentry.hints.InterfaceC7448i;
import io.sentry.hints.InterfaceC7451l;
import io.sentry.hints.InterfaceC7456q;
import io.sentry.transport.C7662z;
import io.sentry.util.AbstractC7689l;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC7630t {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7046a0 f29752a;

    /* JADX INFO: renamed from: b */
    private final ILogger f29753b;

    /* JADX INFO: renamed from: c */
    private final long f29754c;

    /* JADX INFO: renamed from: d */
    private final Queue f29755d;

    /* JADX INFO: renamed from: io.sentry.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements InterfaceC7444e, InterfaceC7451l, InterfaceC7456q, InterfaceC7448i, InterfaceC7446g {

        /* JADX INFO: renamed from: a */
        boolean f29756a = false;

        /* JADX INFO: renamed from: b */
        boolean f29757b = false;

        /* JADX INFO: renamed from: c */
        private final CountDownLatch f29758c = new CountDownLatch(1);

        /* JADX INFO: renamed from: d */
        private final long f29759d;

        /* JADX INFO: renamed from: e */
        private final ILogger f29760e;

        /* JADX INFO: renamed from: f */
        private final String f29761f;

        /* JADX INFO: renamed from: g */
        private final Queue f29762g;

        public a(long j10, ILogger iLogger, String str, Queue queue) {
            this.f29759d = j10;
            this.f29761f = str;
            this.f29762g = queue;
            this.f29760e = iLogger;
        }

        @Override // io.sentry.hints.InterfaceC7451l
        /* JADX INFO: renamed from: a */
        public boolean mo31481a() {
            return this.f29756a;
        }

        @Override // io.sentry.hints.InterfaceC7456q
        /* JADX INFO: renamed from: b */
        public void mo31482b(boolean z10) {
            this.f29757b = z10;
            this.f29758c.countDown();
        }

        @Override // io.sentry.hints.InterfaceC7451l
        /* JADX INFO: renamed from: c */
        public void mo31483c(boolean z10) {
            this.f29756a = z10;
        }

        @Override // io.sentry.hints.InterfaceC7446g
        /* JADX INFO: renamed from: d */
        public void mo32272d() {
            this.f29762g.add(this.f29761f);
        }

        @Override // io.sentry.hints.InterfaceC7448i
        /* JADX INFO: renamed from: e */
        public boolean mo31484e() {
            try {
                return this.f29758c.await(this.f29759d, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                this.f29760e.mo30529b(EnumC7422f3.ERROR, "Exception while awaiting on lock.", e10);
                return false;
            }
        }

        @Override // io.sentry.hints.InterfaceC7456q
        /* JADX INFO: renamed from: f */
        public boolean mo31485f() {
            return this.f29757b;
        }
    }

    AbstractC7630t(InterfaceC7046a0 interfaceC7046a0, ILogger iLogger, long j10, int i10) {
        this.f29752a = interfaceC7046a0;
        this.f29753b = iLogger;
        this.f29754c = j10;
        this.f29755d = C7050a4.m30848d(new C7418f(i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: c */
    public abstract boolean mo30249c(String str);

    /* JADX INFO: renamed from: d */
    public void mo30250d(File file) {
        try {
            ILogger iLogger = this.f29753b;
            EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
            iLogger.mo30530c(enumC7422f3, "Processing dir. %s", file.getAbsolutePath());
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: io.sentry.s
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return this.f29745a.mo30249c(str);
                }
            });
            if (fileArrListFiles == null) {
                this.f29753b.mo30530c(EnumC7422f3.ERROR, "Cache dir %s is null or is not a directory.", file.getAbsolutePath());
                return;
            }
            this.f29753b.mo30530c(enumC7422f3, "Processing %d items from cache dir %s", Integer.valueOf(fileArrListFiles.length), file.getAbsolutePath());
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String absolutePath = file2.getAbsolutePath();
                    if (this.f29755d.contains(absolutePath)) {
                        this.f29753b.mo30530c(EnumC7422f3.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                    } else {
                        C7662z c7662zMo30553d = this.f29752a.mo30553d();
                        if (c7662zMo30553d != null && c7662zMo30553d.m33321A(EnumC7482k.All)) {
                            this.f29753b.mo30530c(EnumC7422f3.INFO, "DirectoryProcessor, rate limiting active.", new Object[0]);
                            return;
                        } else {
                            this.f29753b.mo30530c(EnumC7422f3.DEBUG, "Processing file: %s", absolutePath);
                            mo30251e(file2, AbstractC7689l.m33394c(new a(this.f29754c, this.f29753b, absolutePath, this.f29755d)));
                            Thread.sleep(100L);
                        }
                    }
                } else {
                    this.f29753b.mo30530c(EnumC7422f3.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                }
            }
        } catch (Throwable th) {
            this.f29753b.mo30528a(EnumC7422f3.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo30251e(File file, C6950H c6950h);
}
