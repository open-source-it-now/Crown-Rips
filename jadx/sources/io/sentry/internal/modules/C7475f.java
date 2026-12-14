package io.sentry.internal.modules;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7679b;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7475f extends AbstractC7473d {

    /* JADX INFO: renamed from: e */
    private final ClassLoader f29206e;

    public C7475f(ILogger iLogger) {
        this(iLogger, C7475f.class.getClassLoader());
    }

    @Override // io.sentry.internal.modules.AbstractC7473d
    /* JADX INFO: renamed from: b */
    protected Map mo31200b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream resourceAsStream = this.f29206e.getResourceAsStream("sentry-external-modules.txt");
            try {
                if (resourceAsStream != null) {
                    Map mapM32297c = m32297c(resourceAsStream);
                    resourceAsStream.close();
                    return mapM32297c;
                }
                this.f29202a.mo30530c(EnumC7422f3.INFO, "%s file was not found.", "sentry-external-modules.txt");
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                    return treeMap;
                }
                return treeMap;
            } catch (Throwable th) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f29202a.mo30529b(EnumC7422f3.INFO, "Access to resources failed.", e10);
        } catch (SecurityException e11) {
            this.f29202a.mo30529b(EnumC7422f3.INFO, "Access to resources denied.", e11);
        }
    }

    C7475f(ILogger iLogger, ClassLoader classLoader) {
        super(iLogger);
        this.f29206e = AbstractC7679b.m33361a(classLoader);
    }
}
