package io.sentry;

import java.io.File;

/* JADX INFO: renamed from: io.sentry.W1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7027W1 {
    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m30786b(ILogger iLogger, String str, AbstractC7630t abstractC7630t, File file) {
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        iLogger.mo30530c(enumC7422f3, "Started processing cached files from %s", str);
        abstractC7630t.mo30250d(file);
        iLogger.mo30530c(enumC7422f3, "Finished processing cached files from %s", str);
    }

    /* JADX INFO: renamed from: a */
    default InterfaceC7011T1 m30787a(final AbstractC7630t abstractC7630t, final String str, final ILogger iLogger) {
        final File file = new File(str);
        return new InterfaceC7011T1() { // from class: io.sentry.V1
            @Override // io.sentry.InterfaceC7011T1
            /* JADX INFO: renamed from: a */
            public final void mo30685a() {
                InterfaceC7027W1.m30786b(iLogger, str, abstractC7630t, file);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    InterfaceC7011T1 mo30788c(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3);

    /* JADX INFO: renamed from: d */
    default boolean m30789d(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.mo30530c(EnumC7422f3.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }
}
