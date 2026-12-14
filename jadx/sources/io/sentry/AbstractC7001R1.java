package io.sentry;

import io.sentry.util.AbstractC7708y;
import io.sentry.util.C7699s;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: io.sentry.R1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7001R1 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC7347b0 m30662a(C7699s c7699s, ILogger iLogger) {
        InterfaceC7347b0 interfaceC7347b0M30663b = m30663b(c7699s, iLogger);
        interfaceC7347b0M30663b.mo30784a();
        return interfaceC7347b0M30663b;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC7347b0 m30663b(C7699s c7699s, ILogger iLogger) {
        Class clsM33428g;
        if (AbstractC7708y.m33463c() && c7699s.m33424c("io.sentry.opentelemetry.OtelContextScopesStorage", iLogger) && (clsM33428g = c7699s.m33428g("io.sentry.opentelemetry.OtelContextScopesStorage", iLogger)) != null) {
            try {
                Object objNewInstance = clsM33428g.getDeclaredConstructor(null).newInstance(null);
                if (objNewInstance != null && (objNewInstance instanceof InterfaceC7347b0)) {
                    return (InterfaceC7347b0) objNewInstance;
                }
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        return new C7520o();
    }
}
