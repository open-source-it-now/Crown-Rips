package io.sentry.config;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7399e {

    /* JADX INFO: renamed from: a */
    private final String f29053a;

    /* JADX INFO: renamed from: b */
    private final ILogger f29054b;

    /* JADX INFO: renamed from: c */
    private boolean f29055c;

    public C7399e(String str, ILogger iLogger) {
        this(str, iLogger, true);
    }

    /* JADX INFO: renamed from: a */
    public Properties m32036a() {
        try {
            File file = new File(this.f29053a.trim());
            if (!file.isFile() || !file.canRead()) {
                if (file.isFile()) {
                    if (!file.canRead()) {
                        this.f29054b.mo30530c(EnumC7422f3.ERROR, "Failed to load Sentry configuration since it is not readable: %s", this.f29053a);
                    }
                } else if (this.f29055c) {
                    this.f29054b.mo30530c(EnumC7422f3.ERROR, "Failed to load Sentry configuration since it is not a file or does not exist: %s", this.f29053a);
                }
                return null;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                bufferedInputStream.close();
                return properties;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f29054b.mo30528a(EnumC7422f3.ERROR, th3, "Failed to load Sentry configuration from file: %s", this.f29053a);
            return null;
        }
    }

    public C7399e(String str, ILogger iLogger, boolean z10) {
        this.f29053a = str;
        this.f29054b = iLogger;
        this.f29055c = z10;
    }
}
