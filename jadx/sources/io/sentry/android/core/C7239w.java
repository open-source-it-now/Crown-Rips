package io.sentry.android.core;

import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import io.sentry.C7528p1;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7025W;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.AbstractC7706w;
import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.android.core.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7239w implements InterfaceC7025W {

    /* JADX INFO: renamed from: h */
    private final ILogger f28468h;

    /* JADX INFO: renamed from: a */
    private long f28461a = 0;

    /* JADX INFO: renamed from: b */
    private long f28462b = 0;

    /* JADX INFO: renamed from: c */
    private long f28463c = 1;

    /* JADX INFO: renamed from: d */
    private long f28464d = 1;

    /* JADX INFO: renamed from: e */
    private final long f28465e = 1000000000;

    /* JADX INFO: renamed from: f */
    private double f28466f = 1.0E9d / 1;

    /* JADX INFO: renamed from: g */
    private final File f28467g = new File("/proc/self/stat");

    /* JADX INFO: renamed from: i */
    private boolean f28469i = false;

    /* JADX INFO: renamed from: j */
    private final Pattern f28470j = Pattern.compile("[\n\t\r ]");

    public C7239w(ILogger iLogger) {
        this.f28468h = (ILogger) AbstractC7706w.m33458c(iLogger, "Logger is required.");
    }

    /* JADX INFO: renamed from: d */
    private long m31480d() {
        String strM33391c;
        try {
            strM33391c = AbstractC7686i.m33391c(this.f28467g);
        } catch (IOException e10) {
            this.f28469i = false;
            this.f28468h.mo30529b(EnumC7422f3.WARNING, "Unable to read /proc/self/stat file. Disabling cpu collection.", e10);
            strM33391c = null;
        }
        if (strM33391c != null) {
            String[] strArrSplit = this.f28470j.split(strM33391c.trim());
            try {
                return (long) ((Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16])) * this.f28466f);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e11) {
                this.f28468h.mo30529b(EnumC7422f3.ERROR, "Error parsing /proc/self/stat file.", e11);
            }
        }
        return 0L;
    }

    @Override // io.sentry.InterfaceC7025W
    /* JADX INFO: renamed from: c */
    public void mo30781c(C7528p1 c7528p1) {
        if (this.f28469i) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long j10 = jElapsedRealtimeNanos - this.f28461a;
            this.f28461a = jElapsedRealtimeNanos;
            long jM31480d = m31480d();
            long j11 = jM31480d - this.f28462b;
            this.f28462b = jM31480d;
            c7528p1.m32517e(Double.valueOf(((j11 / j10) / this.f28464d) * 100.0d));
        }
    }

    @Override // io.sentry.InterfaceC7025W
    /* JADX INFO: renamed from: e */
    public void mo30782e() {
        this.f28469i = true;
        this.f28463c = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.f28464d = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f28466f = 1.0E9d / this.f28463c;
        this.f28462b = m31480d();
    }
}
