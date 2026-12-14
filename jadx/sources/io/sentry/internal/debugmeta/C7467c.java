package io.sentry.internal.debugmeta;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7679b;
import io.sentry.util.AbstractC7681d;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.internal.debugmeta.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7467c implements InterfaceC7465a {

    /* JADX INFO: renamed from: a */
    private final ILogger f29188a;

    /* JADX INFO: renamed from: b */
    private final ClassLoader f29189b;

    public C7467c(ILogger iLogger) {
        this(iLogger, C7467c.class.getClassLoader());
    }

    @Override // io.sentry.internal.debugmeta.InterfaceC7465a
    /* JADX INFO: renamed from: a */
    public List mo31161a() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f29189b.getResources(AbstractC7681d.f29835a);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                try {
                    InputStream inputStreamOpenStream = urlNextElement.openStream();
                    try {
                        Properties properties = new Properties();
                        properties.load(inputStreamOpenStream);
                        arrayList.add(properties);
                        this.f29188a.mo30530c(EnumC7422f3.INFO, "Debug Meta Data Properties loaded from %s", urlNextElement);
                        if (inputStreamOpenStream != null) {
                            inputStreamOpenStream.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpenStream != null) {
                            try {
                                inputStreamOpenStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (RuntimeException e10) {
                    this.f29188a.mo30528a(EnumC7422f3.ERROR, e10, "%s file is malformed.", urlNextElement);
                }
            }
        } catch (IOException e11) {
            this.f29188a.mo30528a(EnumC7422f3.ERROR, e11, "Failed to load %s", AbstractC7681d.f29835a);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        this.f29188a.mo30530c(EnumC7422f3.INFO, "No %s file was found.", AbstractC7681d.f29835a);
        return null;
    }

    C7467c(ILogger iLogger, ClassLoader classLoader) {
        this.f29188a = iLogger;
        this.f29189b = AbstractC7679b.m33361a(classLoader);
    }
}
