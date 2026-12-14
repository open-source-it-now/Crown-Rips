package io.sentry.config;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7679b;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7396b {

    /* JADX INFO: renamed from: a */
    private final String f29049a;

    /* JADX INFO: renamed from: b */
    private final ClassLoader f29050b;

    /* JADX INFO: renamed from: c */
    private final ILogger f29051c;

    public C7396b(String str, ClassLoader classLoader, ILogger iLogger) {
        this.f29049a = str;
        this.f29050b = AbstractC7679b.m33361a(classLoader);
        this.f29051c = iLogger;
    }

    /* JADX INFO: renamed from: a */
    public Properties m32034a() {
        try {
            InputStream resourceAsStream = this.f29050b.getResourceAsStream(this.f29049a);
            if (resourceAsStream == null) {
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return null;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    bufferedInputStream.close();
                    resourceAsStream.close();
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
                try {
                    resourceAsStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e10) {
            this.f29051c.mo30528a(EnumC7422f3.ERROR, e10, "Failed to load Sentry configuration from classpath resource: %s", this.f29049a);
            return null;
        }
    }

    public C7396b(ILogger iLogger) {
        this("sentry.properties", C7396b.class.getClassLoader(), iLogger);
    }
}
