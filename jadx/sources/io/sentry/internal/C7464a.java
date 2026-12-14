package io.sentry.internal;

import io.sentry.C7408d3;
import io.sentry.InterfaceC7411e0;
import io.sentry.util.C7678a;
import java.io.IOException;
import java.net.URL;
import java.util.Enumeration;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

/* JADX INFO: renamed from: io.sentry.internal.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7464a {

    /* JADX INFO: renamed from: d */
    private static volatile C7464a f29180d;

    /* JADX INFO: renamed from: e */
    private static final C7678a f29181e = new C7678a();

    /* JADX INFO: renamed from: a */
    private volatile boolean f29182a = false;

    /* JADX INFO: renamed from: b */
    private final a f29183b = new a();

    /* JADX INFO: renamed from: c */
    private C7678a f29184c = new C7678a();

    /* JADX INFO: renamed from: io.sentry.internal.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private volatile String f29185a;

        /* JADX INFO: renamed from: b */
        private volatile String f29186b;
    }

    private C7464a() {
    }

    /* JADX INFO: renamed from: a */
    public static C7464a m32280a() {
        if (f29180d == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = f29181e.m33360a();
            try {
                if (f29180d == null) {
                    f29180d = new C7464a();
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a != null) {
                    try {
                        interfaceC7411e0M33360a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return f29180d;
    }

    /* JADX INFO: renamed from: b */
    public void m32281b() {
        if (this.f29182a) {
            return;
        }
        try {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29184c.m33360a();
            try {
                if (this.f29182a) {
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                    }
                    this.f29182a = true;
                    return;
                }
                Enumeration<URL> resources = ClassLoader.getSystemClassLoader().getResources("META-INF/MANIFEST.MF");
                while (resources.hasMoreElements()) {
                    try {
                        Attributes mainAttributes = new Manifest(resources.nextElement().openStream()).getMainAttributes();
                        if (mainAttributes != null) {
                            String value = mainAttributes.getValue("Sentry-Opentelemetry-SDK-Name");
                            String value2 = mainAttributes.getValue("Implementation-Version");
                            String value3 = mainAttributes.getValue("Sentry-SDK-Name");
                            String value4 = mainAttributes.getValue("Sentry-SDK-Package-Name");
                            if (value != null && value2 != null) {
                                this.f29183b.f29185a = value;
                                this.f29183b.f29186b = value2;
                                String value5 = mainAttributes.getValue("Sentry-Opentelemetry-Version-Name");
                                if (value5 != null) {
                                    C7408d3.m32082d().m32084b("maven:io.opentelemetry:opentelemetry-sdk", value5);
                                    C7408d3.m32082d().m32083a("OpenTelemetry");
                                }
                                String value6 = mainAttributes.getValue("Sentry-Opentelemetry-Javaagent-Version-Name");
                                if (value6 != null) {
                                    C7408d3.m32082d().m32084b("maven:io.opentelemetry.javaagent:opentelemetry-javaagent", value6);
                                    C7408d3.m32082d().m32083a("OpenTelemetry-Agent");
                                }
                                if (value.equals("sentry.java.opentelemetry.agentless")) {
                                    C7408d3.m32082d().m32083a("OpenTelemetry-Agentless");
                                }
                                if (value.equals("sentry.java.opentelemetry.agentless-spring")) {
                                    C7408d3.m32082d().m32083a("OpenTelemetry-Agentless-Spring");
                                }
                            }
                            if (value3 != null && value2 != null && value4 != null && value3.startsWith("sentry.java")) {
                                C7408d3.m32082d().m32084b(value4, value2);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                this.f29182a = true;
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a != null) {
                    try {
                        interfaceC7411e0M33360a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            this.f29182a = true;
            throw th3;
        }
        this.f29182a = true;
    }
}
